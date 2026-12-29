# T-074: Stable and development branch alignment

## Goal

Set `Litestream-Development` as the active LiteStream TV work branch and `LitestreamTV_Stable` as its stable counterpart. Align their initial tips exactly, without merging, and preserve the previous stable tip under an archive ref. Keep upstream `main` and the separate `LiteStream_Mac` product untouched.

## Affected files

- `CLAUDE.md` — record the authoritative branch roles and sync rule for future sessions.
- `docs/RELEASE.md` — record the same branch roles alongside release procedure.
- `docs/tasks/WORK_STATE.md` — record current alignment status.
- Remote branch refs — fast-forward Development to its current local tip; preserve the existing `LitestreamTV` tip as `LitestreamTV_PreSync_2026-12-29`; create `LitestreamTV_Stable` at the Development tip.

## Acceptance criteria

- `main` remains upstream IPVIO and unchanged.
- `LiteStream_Mac` remains unchanged.
- `Litestream-Development` and `LitestreamTV_Stable` point to the same commit after the initial sync.
- The old stable branch tip remains reachable under an archive branch.
- No merge commit or force-push is used.
- Future work remains on `Litestream-Development`; stable is updated only when requested after validation.

## Risks and documentation

The two product branches have diverged. The stable-only `HomeCountryShortcuts.remove` change is present in the current Development tree. Renaming is handled by preserving the old stable ref as `LitestreamTV_PreSync_2026-12-29` before creating the exact synced stable ref.

## Validation and status

- Before alignment, the remote had `main`, `LiteStream_Mac`, `Litestream-Development`, and `LitestreamTV`.
- At the initial comparison, Development was four commits ahead of its remote. Stable and Development had a common base, with one stable-only commit and 21 development-side commits. The stable-only `HomeCountryShortcuts.remove` change was present in the Development tree.
- Full unit suite has three known failures recorded in T-073; debug build succeeded.
- Updated Development to `575710b4`; renamed the old stable ref to `LitestreamTV_PreSync_2026-12-29`; created `LitestreamTV_Stable` at the exact same `575710b4` commit. The update was atomic and used no merge or force-push.
- Confirmed `main` remains `87b30707` and `LiteStream_Mac` remains `a8d0dbb8`.

Status: complete.
