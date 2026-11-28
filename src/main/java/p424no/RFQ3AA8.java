package p424no;

import Lk.MY3jR;
import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.upi.onboarding.setdefaultbank.viewmodel.UpiSetPrimaryBankViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;
    public final String eLbhX59K;
    public final N1vNRFSd ivfTYNl;
    public final MY3jR zDWsfFRp;

    public RFQ3AA8(Application application, String source, MY3jR upiPluginSetPrimaryBankRepository, N1vNRFSd upiPluginCommonRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(upiPluginSetPrimaryBankRepository, "upiPluginSetPrimaryBankRepository");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        this.aXYSYCVY = application;
        this.eLbhX59K = source;
        this.zDWsfFRp = upiPluginSetPrimaryBankRepository;
        this.ivfTYNl = upiPluginCommonRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiSetPrimaryBankViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }
}
