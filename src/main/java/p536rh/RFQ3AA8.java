package p536rh;

import Mg.JmXmcSi;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.UvR31Td;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR {
    public final RecyclerView gmzPK;
    public final net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR vo5p9AUA;
    public int zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(VI3TfJlk.item_pb_banner, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new RFQ3AA8(viewInflate, interfaceC1792MY3jR);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: rh.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2222RFQ3AA8 implements AAnYcst {
        public C2222RFQ3AA8() {
        }

        @Override // rh.RFQ3AA8.AAnYcst
        public void eszJ2B0a() {
            if (RFQ3AA8.this.sMxPLer() instanceof p506qh.MY3jR) {
                ((p506qh.MY3jR) RFQ3AA8.this.sMxPLer()).zDWsfFRp();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(View holderView, net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.vo5p9AUA = interfaceC1792MY3jR;
        View viewFindViewById = holderView.findViewById(U080F.rv_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.gmzPK = (RecyclerView) viewFindViewById;
        this.zYD7SXW6 = -1;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR
    public void bsO5Vo(JmXmcSi uthItem) {
        FragmentActivity fragmentActivityRjljd6i;
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR = this.vo5p9AUA;
        if ((interfaceC1792MY3jR != null ? interfaceC1792MY3jR.rjljd6i() : null) == null) {
            return;
        }
        Mg.MY3jR mY3jR = uthItem instanceof Mg.MY3jR ? (Mg.MY3jR) uthItem : null;
        if (mY3jR == null || this.zYD7SXW6 == mY3jR.getLayoutType()) {
            return;
        }
        Integer bgColorRes = mY3jR.getBgColorRes();
        if (bgColorRes != null) {
            int iIntValue = bgColorRes.intValue();
            RecyclerView recyclerView = this.gmzPK;
            net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR2 = this.vo5p9AUA;
            recyclerView.setBackgroundColor((interfaceC1792MY3jR2 == null || (fragmentActivityRjljd6i = interfaceC1792MY3jR2.rjljd6i()) == null) ? 0 : UvR31Td.dUI84(fragmentActivityRjljd6i, iIntValue));
        } else {
            Integer bgDrawable = mY3jR.getBgDrawable();
            if (bgDrawable != null) {
                this.gmzPK.setBackground(GU39Hcg.ivfTYNl(this.itemView.getContext().getResources(), bgDrawable.intValue(), null));
            }
        }
        net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
        net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR3 = this.vo5p9AUA;
        FragmentActivity fragmentActivityRjljd6i2 = interfaceC1792MY3jR3 != null ? interfaceC1792MY3jR3.rjljd6i() : null;
        String url = mY3jR.getUrl();
        WeakReference weakReference = new WeakReference(this.gmzPK);
        net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR4 = this.vo5p9AUA;
        net.one97.paytm.passbook.MY3jR.C1718MY3jR.aXYSYCVY(mY3jRAXYSYCVY, fragmentActivityRjljd6i2, url, weakReference, interfaceC1792MY3jR4 != null ? interfaceC1792MY3jR4.rjljd6i() : null, new C2222RFQ3AA8(), null, 32, null);
        this.zYD7SXW6 = mY3jR.getLayoutType();
    }

    public final net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR sMxPLer() {
        return this.vo5p9AUA;
    }
}
