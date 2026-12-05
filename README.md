# Kairozen VPN

**Premium Android VPN client** for Cambodia — real Xray-core (VLESS/VMess), Jetpack Compose, Clean Architecture, Cambodian SIM detection (Cellcard / Metfone / Smart), production-oriented VpnService.

> Not a UI mockup. Xray engine via [2dust/AndroidLibXrayLite](https://github.com/2dust/AndroidLibXrayLite). Download `libv2ray.aar` yourself. No fake connection state.

## Package layout

```
com.kairozen.vpn/
├── MainActivity.kt              # Bottom nav + VPN prepare flow
├── KairozenApp.kt
├── data/
│   ├── local/ProfileStore.kt    # DataStore profiles
│   └── parser/ShareLinkParser.kt
├── domain/model/Models.kt       # VpnProfile, SimInfo, HomeUiState, states
├── ui/
│   ├── home/HomeScreen.kt
│   ├── servers/ServersScreen.kt
│   ├── configs/ConfigsScreen.kt
│   ├── settings/SettingsScreen.kt
│   └── theme/
├── util/SimManager.kt           # Dual-SIM + carrier detect
└── vpn/
    ├── KairozenVpnService.kt    # Real VpnService + TUN
    ├── XrayEngine.kt            # LibXrayEngine interface + stub
    └── XrayCoreBridge.kt        # AAR integration notes
```

## Quick start

1. Download latest `libv2ray.aar` from https://github.com/2dust/AndroidLibXrayLite/releases
2. Place it at `app/libs/libv2ray.aar`
3. Open in Android Studio → Sync → Run

Without the AAR the app builds and runs, but Connect shows a clear error (never pretends to be connected).

## Build APK (local)

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

## Build APK (GitHub Actions)

Push to `main` or run workflow **Android CI** → download artifact **KairozenVPN-debug**.

## License

MIT (app code). Xray-core / AndroidLibXrayLite keep their own licenses.
