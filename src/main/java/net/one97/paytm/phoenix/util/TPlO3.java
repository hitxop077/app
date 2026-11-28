package net.one97.paytm.phoenix.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum TPlO3 {
    PULSE_STATUS("phoenix_debug_setting_pulse_status"),
    HAWKEYE_STATUS("phoenix_debug_setting_hawkeye_status"),
    CLEAR_CACHE_STATUS("phoenix_debug_setting_clear_webview_cache_status"),
    VERSIONING_WARNING_STATUS("phoenix_debug_setting_versioning_status"),
    BACKEND_CONFIG_STATUS("phoenix_debug_setting_backend_config_status"),
    CONSOLE_LOGS_STATUS("phoenix_debug_setting_console_logs_status"),
    UNBLOCK_BRIDGES_STATUS("phoenix_debug_setting_unblock_bridges_status"),
    HIDE_LIGHTHOUSE_ERROR_STATUS("phoenix_debug_setting_hide_lighthouse_error_status"),
    PHOENIX_DARK_MODE_ENABLED("phoenix_dark_mode_enabled"),
    FRAGMENT_DEFERRED_FLOW_ENABLED("fragment_deferred_flow_enabled"),
    WEB_VIEW_ALLOWED_ORIGINS("web_view_allowed_origins"),
    PHOENIX_DNS_PREFETCH_ENABLED("phoenix_dns_prefetch_enabled");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String sharedPrefKey;

    TPlO3(String str) {
        this.sharedPrefKey = str;
    }

    public static EnumEntries<TPlO3> getEntries() {
        return $ENTRIES;
    }

    public final String getSharedPrefKey() {
        return this.sharedPrefKey;
    }
}
