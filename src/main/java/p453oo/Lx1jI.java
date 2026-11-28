package p453oo;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.onboarding.upibankaddonboarding.UpiBankAccountAddedViewModel;
import p630uk.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI implements KpPYc30.RFQ3AA8 {
    public final AAnYcst aXYSYCVY;

    public Lx1jI(AAnYcst upiRegistrationRepository) {
        Intrinsics.checkNotNullParameter(upiRegistrationRepository, "upiRegistrationRepository");
        this.aXYSYCVY = upiRegistrationRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiBankAccountAddedViewModel(this.aXYSYCVY);
    }
}
