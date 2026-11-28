package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum N1vNRFSd {
    ACTIVE("ACTIVE"),
    EXPIRED("EXPIRED"),
    PAUSED("PAUSED"),
    CANCELLED("CANCELLED"),
    DECLINED(com.paytm.android.chat.bean.jsonbean.VVpVRy.UPI_STATUS_DECLINED),
    COMPLETED("COMPLETED"),
    DEEMED("DEEMED"),
    FAILED_CREATE("FAILED_CREATE"),
    PENDING_CREATE("PENDING_CREATE"),
    PENDING_UPDATE("PENDING_UPDATE"),
    PENDING_CANCELLATION("PENDING_CANCELLATION"),
    PENDING_DECLINE("PENDING_DECLINE"),
    PENDING_EXECUTE("PENDING_EXECUTE"),
    FAILED_EXECUTION_ACTIVE("FAILED_EXECUTION_ACTIVE"),
    FAILED_EXECUTION_EXPIRED("FAILED_EXECUTION_EXPIRED"),
    SUCCESS_UPDATE_ACTIVE("SUCCESS_UPDATE_ACTIVE"),
    FAILED_UPDATE_ACTIVE("FAILED_UPDATE_ACTIVE"),
    FAILED_REVOKE_ACTIVE("FAILED_REVOKE_ACTIVE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String status;

    N1vNRFSd(String str) {
        this.status = str;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }
}
