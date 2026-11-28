package p269io;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.upi.onboarding.profile.adhaar.presentation.UpiSetMPinResultViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final HicDZW aXYSYCVY;

    public MY3jR(HicDZW mUpiProfileRepository) {
        Intrinsics.checkNotNullParameter(mUpiProfileRepository, "mUpiProfileRepository");
        this.aXYSYCVY = mUpiProfileRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiSetMPinResultViewModel(this.aXYSYCVY);
    }
}
