package p147eo;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.upi.onboarding.profile.viewmodel.UpiStartMpinViewModel;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final N1vNRFSd aXYSYCVY;
    public final W7Cnq5 eLbhX59K;

    public MY3jR(N1vNRFSd upiPluginCommonRepository, W7Cnq5 npciServices) {
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(npciServices, "npciServices");
        this.aXYSYCVY = upiPluginCommonRepository;
        this.eLbhX59K = npciServices;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiStartMpinViewModel(this.aXYSYCVY, this.eLbhX59K);
    }
}
