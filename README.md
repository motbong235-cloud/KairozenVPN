# Kairozen VPN

**Premium Android VPN client** for Cambodia — real Xray-core (VLESS/VMess), Jetpack Compose, Clean Architecture + MVVM, Cambodian SIM detection (Cellcard / Metfone / Smart), production-oriented VpnService.

> Not a UI mockup. Xray engine via [2dust/AndroidLibXrayLite](https://github.com/2dust/AndroidLibXrayLite). Download `libv2ray.aar` yourself. No fake connection state.

## Quick start

1. Download latest `libv2ray.aar` from https://github.com/2dust/AndroidLibXrayLite/releases
2. Place it in `app/libs/libv2ray.aar`
3. Open in Android Studio → Sync → Run

## Key integration (real)

```kotlin
// KairozenVpnService extends VpnService
val pfd = Builder().setSession("Kairozen").addAddress("10.8.0.2", 32)
    .addRoute("0.0.0.0", 0).addDnsServer("1.1.1.1").establish()
val fd = pfd.fd
Libv2ray.initCoreEnv(filesDir.absolutePath, "")
val ctrl = Libv2ray.newCoreController(callback)
ctrl.startLoop(xrayJson, fd)   // sets xray.tun.fd
```

See `app/src/main/java/com/kairozen/vpn/vpn/XrayCoreBridge.kt` and `KairozenVpnService.kt`.

## Features

- Real Xray-core (VLESS / VMess + TUN)
- Foreground VpnService + notification
- Dual-SIM Cambodian carrier detection
- Premium dark navy theme (Material 3)
- Hilt + Clean Architecture + Compose Navigation
- Encrypted storage ready
- minSdk 26, targetSdk 35

## License

MIT (app code). Xray-core / AndroidLibXrayLite keep their own licenses.
