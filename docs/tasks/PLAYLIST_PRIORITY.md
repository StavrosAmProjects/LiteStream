# Ranked startup and light merging

Status: implemented in the development working copy; build and TV validation pending.

- Settings > Playlists has Move up/Move down. After the first ranking change, #1 is the startup primary. Existing users retain their previous startup playlist until they choose a rank.
- The primary catalogue is presented before any merged sources. Previously selected secondary sources load sequentially on a lower-priority dispatcher after a short delay and an idle check.
- Choosing an individual subscription in Live TV clears merged sources from memory. "Merged favourites" reads secondary catalogues one at a time and retains only saved favourite entries from those sources. "All playlists" requests the full secondary catalogues. The active source remains fully available in both views.
- Memory guards stop adding further sources when the heap is tight; a failed merge reports an error and keeps the primary source usable. This is a containment measure, not proof that every provider size fits the device. Initial parsing of a secondary source can still use substantial temporary memory.

Verification: run `PlaylistPriorityLogicTest`, full JVM suite, debug build, and a TV test with three real subscriptions. Test cold start, switch to #2 and #3, restart to #1, merged favourites, all playlists, a removed favourite, a failing provider, and low-memory behavior. No credentials or provider data should be recorded in test output.
