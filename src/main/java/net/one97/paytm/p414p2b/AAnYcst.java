package net.one97.paytm.p414p2b;

import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements PBServiceDelegate {
    public static final int $stable = 8;
    private final com.paytmbank.walletnew.utilitycommon.PBServiceDelegate delegate;

    public AAnYcst(com.paytmbank.walletnew.utilitycommon.PBServiceDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onBankPasscodeBackPressed() {
        this.delegate.onBankPasscodeBackPressed();
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onError(boolean z10, PBFailure pBFailure) {
        this.delegate.onError(MY3jR.eszJ2B0a(pBFailure));
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onSuccess(PBSucess pBSucess) {
        this.delegate.onSuccess();
    }
}
