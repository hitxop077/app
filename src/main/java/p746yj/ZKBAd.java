package p746yj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum ZKBAd {
    UPI_POLLING_TYPE_MISMATCH_ERROR("-101", "Something went wrong please try again"),
    UPI_POLLING_EXHAUSTED_ERROR("-102", "Something went wrong please try again"),
    UPI_POLLING_NETWORK_ERROR("-103", "Something went wrong please try again"),
    UPI_POLLING_STOPPED_MANUALLY("-105", "Something went wrong please try again"),
    UPI_POLLING_MAX_RETRY_0("-104", "Something went wrong please try again");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String errorCode;
    private final String errorMessage;

    ZKBAd(String str, String str2) {
        this.errorCode = str;
        this.errorMessage = str2;
    }

    public static EnumEntries<ZKBAd> getEntries() {
        return $ENTRIES;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}
