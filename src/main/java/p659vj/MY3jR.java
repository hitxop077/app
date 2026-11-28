package p659vj;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginFetchBankDataViewModel;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.selectbank.usecase.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public RFQ3AA8 aXYSYCVY;
    public final N1vNRFSd eLbhX59K;

    public MY3jR(RFQ3AA8 upiPluginFetchBanksUseCase, N1vNRFSd upiPluginCommonRepository) {
        Intrinsics.checkNotNullParameter(upiPluginFetchBanksUseCase, "upiPluginFetchBanksUseCase");
        Intrinsics.checkNotNullParameter(upiPluginCommonRepository, "upiPluginCommonRepository");
        this.aXYSYCVY = upiPluginFetchBanksUseCase;
        this.eLbhX59K = upiPluginCommonRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new UpiPluginFetchBankDataViewModel(this.aXYSYCVY, this.eLbhX59K);
    }
}
