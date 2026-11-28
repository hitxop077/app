package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GMtmhHQ extends RecyclerView.GMtmhHQ {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = ComposeView.gmzPK;
    public final AAnYcst njNibPNp;
    public final ComposeView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GMtmhHQ eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.item_uth_error, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new GMtmhHQ(viewInflate, aAnYcst);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {
        public final /* synthetic */ p744yh.MY3jR njNibPNp;
        public final /* synthetic */ GMtmhHQ vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ p744yh.MY3jR njNibPNp;
            public final /* synthetic */ GMtmhHQ vo5p9AUA;

            public MY3jR(p744yh.MY3jR mY3jR, GMtmhHQ gMtmhHQ) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = gMtmhHQ;
            }

            public static final Unit eLbhX59K(GMtmhHQ gMtmhHQ) {
                AAnYcst aAnYcst = gMtmhHQ.njNibPNp;
                if (aAnYcst != null) {
                    aAnYcst.eszJ2B0a();
                }
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-619136347, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.UTHErrorViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (UTHErrorViewHolder.kt:53)");
                }
                p744yh.MY3jR mY3jR = this.njNibPNp;
                sFMiYa.rJCQt16(1324718504);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                final GMtmhHQ gMtmhHQ = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.ZKBAd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GMtmhHQ.RFQ3AA8.MY3jR.eLbhX59K(gMtmhHQ);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(mY3jR, null, (Function0) objSgXstV, sFMiYa, 0, 2);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(p744yh.MY3jR mY3jR, GMtmhHQ gMtmhHQ) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = gMtmhHQ;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(73839265, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.UTHErrorViewHolder.bind.<anonymous>.<anonymous> (UTHErrorViewHolder.kt:52)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-619136347, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GMtmhHQ(View itemView, AAnYcst aAnYcst) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = aAnYcst;
        View viewFindViewById = itemView.findViewById(net.one97.paytm.passbook.U080F.error_compose_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.vo5p9AUA = (ComposeView) viewFindViewById;
    }

    public final void bsO5Vo(Mg.JmXmcSi uthItem) {
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        p447oi.W7Cnq5 w7Cnq5 = p447oi.W7Cnq5.eszJ2B0a;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        p447oi.W7Cnq5.zDWsfFRp(w7Cnq5, itemView, 0, 2, null);
        p744yh.MY3jR mY3jR = uthItem instanceof p744yh.MY3jR ? (p744yh.MY3jR) uthItem : null;
        if (mY3jR != null) {
            this.vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(73839265, true, new RFQ3AA8(mY3jR, this)));
        }
    }
}
