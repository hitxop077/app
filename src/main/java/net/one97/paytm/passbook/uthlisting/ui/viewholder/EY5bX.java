package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class EY5bX extends RecyclerView.GMtmhHQ {
    public final ComposeView njNibPNp;
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public static final int gmzPK = ComposeView.gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EY5bX eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.item_uth_no_transactions_v2, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new EY5bX(viewInflate);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY5bX(View holderView) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.njNibPNp = (ComposeView) holderView.findViewById(net.one97.paytm.passbook.U080F.rlNoDataCompose);
    }

    public final void bind() {
        p447oi.W7Cnq5 w7Cnq5 = p447oi.W7Cnq5.eszJ2B0a;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        w7Cnq5.eLbhX59K(itemView, this.itemView.getResources().getDimensionPixelSize(net.one97.paytm.passbook.VVpVRy.dimen_16dp));
        ComposeView composeView = this.njNibPNp;
        if (composeView != null) {
            composeView.setContent(AAnYcst.eszJ2B0a.aXYSYCVY());
        }
    }
}
