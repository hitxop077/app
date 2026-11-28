package net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import p448oj.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final N1vNRFSd aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final p420nk.MY3jR zDWsfFRp;

    public MY3jR(N1vNRFSd mCommonRepository, RFQ3AA8 mPluginMBLRepository, p420nk.MY3jR mMapperSeedingRepository) {
        Intrinsics.checkNotNullParameter(mCommonRepository, "mCommonRepository");
        Intrinsics.checkNotNullParameter(mPluginMBLRepository, "mPluginMBLRepository");
        Intrinsics.checkNotNullParameter(mMapperSeedingRepository, "mMapperSeedingRepository");
        this.aXYSYCVY = mCommonRepository;
        this.eLbhX59K = mPluginMBLRepository;
        this.zDWsfFRp = mMapperSeedingRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new FetchBankAccountsViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
