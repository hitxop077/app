package p145em;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p175fm.AAnYcst;
import p298jm.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements KpPYc30.RFQ3AA8 {
    public final boolean aXYSYCVY;
    public final CJRRechargeCart eLbhX59K;
    public final HicDZW ivfTYNl;
    public final AAnYcst zDWsfFRp;

    public MY3jR(boolean z10, CJRRechargeCart cJRRechargeCart, AAnYcst dataRepository, HicDZW layoutRespository) {
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        Intrinsics.checkNotNullParameter(layoutRespository, "layoutRespository");
        this.aXYSYCVY = z10;
        this.eLbhX59K = cJRRechargeCart;
        this.zDWsfFRp = dataRepository;
        this.ivfTYNl = layoutRespository;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new CJROrderSummaryViewModel(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }
}
