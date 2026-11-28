package p659vj;

import Ak.MY3jR;
import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginNoBankAccountViewModel;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final MY3jR aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final Application zDWsfFRp;

    public AAnYcst(MY3jR upiPluginSelectBankRepository, N1vNRFSd upiPluginCommonRepository, Application context) {
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = upiPluginSelectBankRepository;
        this.eLbhX59K = upiPluginCommonRepository;
        this.zDWsfFRp = context;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiPluginNoBankAccountViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
