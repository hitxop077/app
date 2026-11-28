package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/HawkEyeErrorCode;", "", "errorCode", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", SDKConstants.API_ERROR, "NO_NETWORK", "TIME_OUT", "DECODING_FAILED", "VALIDATION_FAILED", "VALUE_MISSING", "PARSING_FAILED", "CONFIGURATION_ISSUE", "BACKEND_VALUE_MISSING", "NO_ERROR_JUST_LOG_DATA", "INVALID_BACKEND_RESPONSE", "CACHE_DATA_MISSING", "NO_KYC_CACHE", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum HawkEyeErrorCode {
    API_ERROR("10001"),
    NO_NETWORK("10002"),
    TIME_OUT("10003"),
    DECODING_FAILED("10004"),
    VALIDATION_FAILED("10005"),
    VALUE_MISSING("10006"),
    PARSING_FAILED("10007"),
    CONFIGURATION_ISSUE("10008"),
    BACKEND_VALUE_MISSING("10009"),
    NO_ERROR_JUST_LOG_DATA("10010"),
    INVALID_BACKEND_RESPONSE("10011"),
    CACHE_DATA_MISSING("10012"),
    NO_KYC_CACHE("10014");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String errorCode;

    HawkEyeErrorCode(String str) {
        this.errorCode = str;
    }

    public static EnumEntries<HawkEyeErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }
}
