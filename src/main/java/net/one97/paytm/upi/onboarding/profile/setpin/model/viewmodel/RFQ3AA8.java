package net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements KpPYc30.RFQ3AA8 {
    public final net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR aXYSYCVY;

    public RFQ3AA8(net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR setMPinOptionUseCases) {
        Intrinsics.checkNotNullParameter(setMPinOptionUseCases, "setMPinOptionUseCases");
        this.aXYSYCVY = setMPinOptionUseCases;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiSetMPinOptionViewModel(this.aXYSYCVY);
    }
}
