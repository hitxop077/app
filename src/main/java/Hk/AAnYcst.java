package Hk;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginZeroAccountCautionViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final Ak.MY3jR aXYSYCVY;

    public AAnYcst(Ak.MY3jR upiPluginSelectBankRepository) {
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        this.aXYSYCVY = upiPluginSelectBankRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiPluginZeroAccountCautionViewModel(this.aXYSYCVY);
    }
}
