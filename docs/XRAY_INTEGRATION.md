# Xray / AndroidLibXrayLite integration

Kairozen VPN uses a **real** Xray-core TUN path. There is no simulated "connected" state.

## 1. Obtain the AAR

1. Go to https://github.com/2dust/AndroidLibXrayLite/releases
2. Download the latest `libv2ray.aar` (or build from source with gomobile).
3. Place the file at `app/libs/libv2ray.aar`

## 2. Wire the real API

In `LibXrayEngine` / `XrayCoreBridge`, replace the stubs with real `Libv2ray.initCoreEnv` + `newCoreController` + `startLoop(config, tunFd)`.

Outbound sockets must call `VpnService.protect(fd)`.

## 3. Honest connection state

- `Connected` is set **only** after the engine reports successful start.
- If the AAR is missing, UI shows a clear message — never invent connected state.

## 4. License

AndroidLibXrayLite and Xray-core have their own licenses. App Kotlin code is MIT.
