package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/MTIntent;", "", "<init>", "(Ljava/lang/String;I)V", "P2B", SDKConstants.P2M, "P2P", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MTIntent {
    P2B,
    P2M,
    P2P;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MTIntent> getEntries() {
        return $ENTRIES;
    }
}
