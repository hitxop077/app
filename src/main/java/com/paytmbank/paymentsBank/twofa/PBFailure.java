package com.paytmbank.paymentsBank.twofa;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBFailure;", "", "dataBindingError", "", "networkCustomError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "VALIDATE_PASSCODE_FAILURE", "SET_PASSCODE_FAILURE", "DEVICE_BINDING_FAILURE", "getDataBindingError", "()Ljava/lang/String;", "setDataBindingError", "(Ljava/lang/String;)V", "getNetworkCustomError", "()Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "setNetworkCustomError", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PBFailure {
    VALIDATE_PASSCODE_FAILURE(null, null),
    SET_PASSCODE_FAILURE(null, null),
    DEVICE_BINDING_FAILURE(null, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private String dataBindingError;
    private PBNetworkCustomError networkCustomError;

    PBFailure(String str, PBNetworkCustomError pBNetworkCustomError) {
        this.dataBindingError = str;
        this.networkCustomError = pBNetworkCustomError;
    }

    public static EnumEntries<PBFailure> getEntries() {
        return $ENTRIES;
    }

    public final String getDataBindingError() {
        return this.dataBindingError;
    }

    public final PBNetworkCustomError getNetworkCustomError() {
        return this.networkCustomError;
    }

    public final void setDataBindingError(String str) {
        this.dataBindingError = str;
    }

    public final void setNetworkCustomError(PBNetworkCustomError pBNetworkCustomError) {
        this.networkCustomError = pBNetworkCustomError;
    }
}
