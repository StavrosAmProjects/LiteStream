package androidx.work

import android.content.Context
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

enum class NetworkType { NOT_REQUIRED, CONNECTED }

class Constraints private constructor() {
    class Builder {
        fun setRequiredNetworkType(@Suppress("UNUSED_PARAMETER") t: NetworkType) = this
        fun build() = Constraints()
    }
}

enum class ExistingPeriodicWorkPolicy { KEEP, UPDATE, REPLACE, CANCEL_AND_REENQUEUE }

class WorkerParameters

abstract class ListenableWorker(val applicationContext: Context, @Suppress("unused") val workerParams: WorkerParameters) {
    sealed class Result {
        object Success : Result()
        object Failure : Result()
        object Retry : Result()
        companion object {
            @JvmStatic fun success(): Result = Success
            @JvmStatic fun failure(): Result = Failure
            @JvmStatic fun retry(): Result = Retry
        }
    }
}

abstract class CoroutineWorker(ctx: Context, params: WorkerParameters) : ListenableWorker(ctx, params) {
    abstract suspend fun doWork(): Result
}

class PeriodicWorkRequest private constructor(val workerClass: Class<out ListenableWorker>, val intervalMs: Long) {
    class Builder(private val cls: Class<out ListenableWorker>, interval: Long, unit: TimeUnit) {
        private val ms = unit.toMillis(interval)
        fun setConstraints(@Suppress("UNUSED_PARAMETER") c: Constraints) = this
        fun build() = PeriodicWorkRequest(cls, ms)
    }
}

@Suppress("FunctionName")
inline fun <reified W : ListenableWorker> PeriodicWorkRequestBuilder(repeatInterval: Long, repeatIntervalTimeUnit: TimeUnit): PeriodicWorkRequest.Builder =
    PeriodicWorkRequest.Builder(W::class.java, repeatInterval, repeatIntervalTimeUnit)

/** Runs periodic workers in-process while the app is open (first run 30 s after start, then every interval). */
class WorkManager private constructor(private val ctx: Context) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val jobs = ConcurrentHashMap<String, Job>()

    fun enqueueUniquePeriodicWork(name: String, policy: ExistingPeriodicWorkPolicy, req: PeriodicWorkRequest) {
        val existing = jobs[name]
        if (policy == ExistingPeriodicWorkPolicy.KEEP && existing?.isActive == true) return
        existing?.cancel()
        jobs[name] = scope.launch {
            delay(30_000)
            while (isActive) {
                runCatching {
                    val w = req.workerClass.getConstructor(Context::class.java, WorkerParameters::class.java).newInstance(ctx, WorkerParameters())
                    (w as? CoroutineWorker)?.doWork()
                }
                delay(req.intervalMs)
            }
        }
    }

    fun cancelUniqueWork(name: String) { jobs.remove(name)?.cancel() }

    companion object {
        private val instance = ConcurrentHashMap<Context, WorkManager>()
        @JvmStatic fun getInstance(c: Context): WorkManager = instance.getOrPut(c.applicationContext) { WorkManager(c.applicationContext) }
    }
}
