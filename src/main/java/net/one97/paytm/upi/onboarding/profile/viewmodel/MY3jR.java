package net.one97.paytm.upi.onboarding.profile.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.setmpin.usecases.UpiPluginChangePinUseCase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final UpiPluginChangePinUseCase aXYSYCVY;

    public MY3jR(UpiPluginChangePinUseCase changePinUseCase) {
        Intrinsics.checkNotNullParameter(changePinUseCase, "changePinUseCase");
        this.aXYSYCVY = changePinUseCase;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiSetMPINViewModel(this.aXYSYCVY);
    }
}
