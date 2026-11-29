# WAVORA

**WAVORA** is a free, open-source Android music player focused on a premium listening
experience. It is built with Kotlin and Jetpack Compose and keeps the music library and
playback controls on the device.

## Confirmed feature set

| Feature | WAVORA implementation |
|---|---|
| Premium Liquid Glass UI | Compose glass surfaces, blur/frosted chrome and adaptive fallbacks |
| Lossless audio playback | Local lossless formats and bit-perfect/passthrough paths where the source, decoder, Android version and output device permit |
| Online music streaming | Open-source provider integrations; availability depends on the provider and its terms |
| Album artwork and artist information | Artwork, artist/album metadata and song information screens |
| Search and music library | Online search plus local library browsing |
| Playlists and queue | Playlist creation, editing, queue and playback controls |
| Bluetooth earbuds | Android media routing and Bluetooth media controls |
| Spatial audio | Optional spatial processing and device-compatible output paths |
| Dolby Atmos | Passthrough/codec compatibility only when the source, decoder, Android device and output support it; WAVORA does not manufacture Atmos from stereo |
| Background playback | Media playback service, media session, notification and lock-screen controls |
| Dark theme | Dark appearance and theme customization |
| GitHub Actions APK | Automated Universal FOSS debug APK build and downloadable workflow artifact |

### Free and open-source

- No paid subscription is required to use the core player.
- The project is distributed under the license in [`LICENSE`](LICENSE).
- Online providers are integrations, not a guarantee that every catalog or stream is always available.
- Optional integrations may require user-supplied credentials. They are not required for local playback.

## Build the APK with GitHub Actions

1. Push this repository to GitHub.
2. Open **Actions**.
3. Select **WAVORA Android APK**.
4. Run the workflow with **Run workflow**, or push a commit.
5. Open the completed run and download the `wavora-universal-foss-debug` artifact.

The workflow uses JDK 21 and builds the `universalFossDebug` variant. The APK is a debug build intended for testing, not a Play Store release.

## Build locally

Requirements: JDK 21, Android SDK/NDK versions configured by the project, and network access for Gradle dependencies.

```bash
chmod +x gradlew
./gradlew assembleUniversalFossDebug
```

The APK is written under:

```text
app/build/outputs/apk/universalFoss/debug/
```

## Project notes

The original Kotlin namespace and Android application ID are intentionally retained for
now to avoid breaking existing internal references, integrations, and app data. The
launcher display name and Gradle project identity are WAVORA.

Before publishing a release, review provider terms, permissions, signing configuration,
and codec support on the target devices. Lossless, spatial and Atmos behavior depends on
the actual audio source and hardware path.
