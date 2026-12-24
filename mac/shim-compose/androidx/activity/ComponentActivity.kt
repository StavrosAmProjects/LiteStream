package androidx.activity

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry

/** The app's Activity-like object: LocalContext returns one, and the window drives its lifecycle (minimise = pause). */
open class ComponentActivity : android.app.Activity(), LifecycleOwner {
    private val registry = LifecycleRegistry(this)
    override val lifecycle: Lifecycle get() = registry
    fun dispatch(event: Lifecycle.Event) { registry.handleLifecycleEvent(event) }
}
