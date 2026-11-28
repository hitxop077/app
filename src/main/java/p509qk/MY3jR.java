package p509qk;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.mpinForTransaction.viewmodel.StartMpinForTransactionViewModel;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final HicDZW aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final W7Cnq5 zDWsfFRp;

    public MY3jR(HicDZW upiProfileRepository, N1vNRFSd upiPluginCommonRepository, W7Cnq5 npciServices) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(npciServices, "npciServices");
        this.aXYSYCVY = upiProfileRepository;
        this.eLbhX59K = upiPluginCommonRepository;
        this.zDWsfFRp = npciServices;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new StartMpinForTransactionViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
