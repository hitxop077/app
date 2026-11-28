package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SdkException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/HawkEyeErrorOrigin;", "", "origin", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getOrigin", "()Ljava/lang/String;", "LOCAL_ERROR", SdkException.NETWORK_ERROR, SDKConstants.API_ERROR, "LOG_DATA", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum HawkEyeErrorOrigin {
    LOCAL_ERROR("local_error"),
    NETWORK_ERROR("network_error"),
    API_ERROR("api_error"),
    LOG_DATA("log_data");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String origin;

    HawkEyeErrorOrigin(String str) {
        this.origin = str;
    }

    public static EnumEntries<HawkEyeErrorOrigin> getEntries() {
        return $ENTRIES;
    }

    public final String getOrigin() {
        return this.origin;
    }
}
