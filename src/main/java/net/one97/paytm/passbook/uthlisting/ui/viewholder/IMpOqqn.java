package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.common.compose.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IMpOqqn extends RecyclerView.GMtmhHQ {
    public final FjjWA4N gmzPK;
    public final ComposeView njNibPNp;
    public final FjjWA4N vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = ComposeView.gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ IMpOqqn njNibPNp;

            public MY3jR(IMpOqqn iMpOqqn) {
                this.njNibPNp = iMpOqqn;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1462395119, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ShimmerViewHolder.bind.<anonymous>.<anonymous> (ShimmerViewHolder.kt:53)");
                }
                CWlPQz9u.zDWsfFRp(null, ((Boolean) this.njNibPNp.vo5p9AUA.getValue()).booleanValue(), ((Boolean) this.njNibPNp.gmzPK.getValue()).booleanValue(), sFMiYa, 0, 1);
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

        public AAnYcst() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-794402189, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.ShimmerViewHolder.bind.<anonymous> (ShimmerViewHolder.kt:52)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1462395119, true, new MY3jR(IMpOqqn.this), sFMiYa, 54), sFMiYa, 6);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IMpOqqn eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.uth_shimmer_revamp_layout, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new IMpOqqn(viewInflate);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.njNibPNp = (ComposeView) itemView.findViewById(net.one97.paytm.passbook.U080F.revampShimmerComposeView);
        Boolean bool = Boolean.FALSE;
        this.vo5p9AUA = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.gmzPK = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }

    public final void sMxPLer(boolean z10, boolean z11) {
        this.vo5p9AUA.setValue(Boolean.valueOf(z10));
        this.gmzPK.setValue(Boolean.valueOf(z11));
        ComposeView composeView = this.njNibPNp;
        if (composeView == null || composeView.getHasComposition()) {
            return;
        }
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-794402189, true, new AAnYcst()));
    }
}
