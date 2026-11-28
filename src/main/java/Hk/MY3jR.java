package Hk;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.selectbank.usecase.N1vNRFSd;
import net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginBankLAPViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public RFQ3AA8 aXYSYCVY;
    public N1vNRFSd eLbhX59K;
    public final Ak.MY3jR zDWsfFRp;

    public MY3jR(RFQ3AA8 upiPluginFetchBanksUseCase, N1vNRFSd upiPluginFetchIfscDetailsUseCase, Ak.MY3jR upiPluginSelectBankRepository) {
        Intrinsics.checkNotNullParameter(upiPluginFetchBanksUseCase, "upiPluginFetchBanksUseCase");
        Intrinsics.checkNotNullParameter(upiPluginFetchIfscDetailsUseCase, "upiPluginFetchIfscDetailsUseCase");
        Intrinsics.checkNotNullParameter(upiPluginSelectBankRepository, "upiPluginSelectBankRepository");
        this.aXYSYCVY = upiPluginFetchBanksUseCase;
        this.eLbhX59K = upiPluginFetchIfscDetailsUseCase;
        this.zDWsfFRp = upiPluginSelectBankRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiPluginBankLAPViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
