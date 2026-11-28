package com.paytmbank.paymentsBank.twofa;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBServiceDelegate;", "Ljava/io/Serializable;", "onSuccess", "", "pbSuccess", "Lcom/paytmbank/paymentsBank/twofa/PBSucess;", "onError", "isUserCancelled", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytmbank/paymentsBank/twofa/PBFailure;", "onBankPasscodeBackPressed", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PBServiceDelegate extends Serializable {
    void onBankPasscodeBackPressed();

    void onError(boolean isUserCancelled, PBFailure error);

    void onSuccess(PBSucess pbSuccess);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void eszJ2B0a(PBServiceDelegate pBServiceDelegate) {
        }
    }
}
