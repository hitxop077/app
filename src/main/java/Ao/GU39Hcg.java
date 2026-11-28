package Ao;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.deeplink.DeeplinkResolverViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg implements KpPYc30.RFQ3AA8 {
    public final net.one97.paytm.pluginupi.common.repository.HicDZW aXYSYCVY;

    public GU39Hcg(net.one97.paytm.pluginupi.common.repository.HicDZW upiProfileRepository) {
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        this.aXYSYCVY = upiProfileRepository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new DeeplinkResolverViewModel(this.aXYSYCVY);
    }
}
