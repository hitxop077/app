package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "", "passcodeStatus", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPasscodeStatus", "()Ljava/lang/String;", "PASSCODE_SET", "PASSCODE_NOT_SET", "PASSCODE_SET_UNKNOWN", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WalletPasscodeSetStatus {
    PASSCODE_SET(CJRConstants.KEY_ACTION_SET),
    PASSCODE_NOT_SET("notset"),
    PASSCODE_SET_UNKNOWN(SDKConstants.UNKNOWN);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String passcodeStatus;

    WalletPasscodeSetStatus(String str) {
        this.passcodeStatus = str;
    }

    public static EnumEntries<WalletPasscodeSetStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getPasscodeStatus() {
        return this.passcodeStatus;
    }
}
