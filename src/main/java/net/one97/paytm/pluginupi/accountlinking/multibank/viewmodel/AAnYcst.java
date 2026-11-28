package net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final N1vNRFSd aXYSYCVY;
    public final Ak.MY3jR eLbhX59K;

    public AAnYcst(N1vNRFSd mCommonRepository, Ak.MY3jR mSelectBankRepository) {
        Intrinsics.checkNotNullParameter(mCommonRepository, "mCommonRepository");
        Intrinsics.checkNotNullParameter(mSelectBankRepository, "mSelectBankRepository");
        this.aXYSYCVY = mCommonRepository;
        this.eLbhX59K = mSelectBankRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UPIBenefitsViewModel(this.aXYSYCVY, this.eLbhX59K);
    }
}
