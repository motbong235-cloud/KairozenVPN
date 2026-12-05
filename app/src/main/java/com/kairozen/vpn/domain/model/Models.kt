package com.kairozen.vpn.domain.model

enum class VpnConnectionState {
    Disconnected,
    Connecting,
    Connected,
    Reconnecting,
    Error
}

enum class ProxyProtocol { VLESS, VMESS, UNKNOWN }

data class VpnProfile(
    val id: String,
    val name: String,
    val protocol: ProxyProtocol,
    val rawLink: String,
    /** Full Xray JSON config. Never log secrets. */
    val xrayConfigJson: String,
    val serverHost: String,
    val serverPort: Int,
    val remark: String = name,
    val isFavorite: Boolean = false,
)

data class SimInfo(
    val subscriptionId: Int,
    val slotIndex: Int,
    val carrierName: String,
    val displayName: String,
    val isCellcard: Boolean,
    val isMetfone: Boolean,
    val isSmart: Boolean,
    val isDefaultData: Boolean,
    val networkTypeLabel: String,
)

data class TrafficStats(
    val downloadBytesPerSec: Long? = null,
    val uploadBytesPerSec: Long? = null,
    val totalDownloadBytes: Long = 0,
    val totalUploadBytes: Long = 0,
    val connectedDurationMs: Long = 0,
    val latencyMs: Long? = null,
)

data class HomeUiState(
    val connectionState: VpnConnectionState = VpnConnectionState.Disconnected,
    val selectedProfile: VpnProfile? = null,
    val selectedSim: SimInfo? = null,
    val publicIp: String? = null,
    val traffic: TrafficStats = TrafficStats(),
    val errorMessage: String? = null,
    val engineReady: Boolean = false,
    val versionName: String = "0.1.0",
)
