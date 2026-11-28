package com.paytmbank.walletnew.utilitycommon;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/HawkEyeFlowType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "WALLET_LANDING", "P2B", "AUTOMATIC_ADD_MONEY", "WALLET_POST_TXN", "KYC_CACHE", "THIRD_PARTY_APP", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum HawkEyeFlowType {
    WALLET_LANDING("walletLanding"),
    P2B("p2b"),
    AUTOMATIC_ADD_MONEY(AddMoneyDeepLinkConstant.TAB_AUTOMATIC_ADD_MONEY),
    WALLET_POST_TXN("wallet_post_txn"),
    KYC_CACHE("kyc_cache"),
    THIRD_PARTY_APP("thirdpartyapp");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    HawkEyeFlowType(String str) {
        this.type = str;
    }

    public static EnumEntries<HawkEyeFlowType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
