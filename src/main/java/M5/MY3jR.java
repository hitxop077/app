package M5;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum MY3jR {
    NETWORK_VPN,
    NETWORK_PROXY,
    NETWORK_SECURE_WIFI,
    MALICIOUS_CERTIFICATE,
    ACTIVE_SCREEN_RECORDING,
    DEVELOPER_OPTIONS,
    USB_DEBUGGING,
    ACTIVE_CALL,
    FRIDA_DETECTION,
    ROOT_DETECTION,
    EMULATOR_DETECTION,
    SMS_APP_FOUND,
    ACCESSIBILITY_APP,
    ACTIVE_USB_DEBUGGING;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }
}
