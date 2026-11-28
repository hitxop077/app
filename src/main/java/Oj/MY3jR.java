package Oj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum MY3jR {
    SYSTEM_TXN_ERROR("SYSTEM_TXN_ERROR"),
    SYSTEM_CL_ERROR("SYSTEM_CL_ERROR"),
    SYSTEM_PTL("SYSTEM_POST_SELECTION"),
    SYSTEM_BIOMETRICS_CHANGED("SYSTEM_BIOMETRICS_CHANGED"),
    SYSTEM_DEVICE_BIOAUTH_DETECTION_ERROR("SYSTEM_DEVICE_BIOAUTH_DETECTION_ERROR"),
    SYSTEM_DEREGISTER_AUTO_PROFILE("SYSTEM_DEREGISTER_AUTO_PROFILE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    MY3jR(String str) {
        this.value = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
