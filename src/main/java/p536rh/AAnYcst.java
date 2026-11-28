package p536rh;

import Mg.JmXmcSi;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = 8;
    public final TextView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(VI3TfJlk.item_accounts_loading_error, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(viewInflate, interfaceC1792MY3jR instanceof p506qh.MY3jR ? (p506qh.MY3jR) interfaceC1792MY3jR : null);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View holderView, final p506qh.MY3jR mY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        View viewFindViewById = holderView.findViewById(U080F.error_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.vo5p9AUA = (TextView) viewFindViewById;
        ((TextView) holderView.findViewById(U080F.btn_retry)).setOnClickListener(new View.OnClickListener() { // from class: rh.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.c1pvtY(mY3jR, view);
            }
        });
    }

    public static final void c1pvtY(p506qh.MY3jR mY3jR, View view) {
        if (mY3jR != null) {
            mY3jR.ivfTYNl();
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR
    public void bsO5Vo(JmXmcSi uthItem) {
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        Mg.AAnYcst aAnYcst = uthItem instanceof Mg.AAnYcst ? (Mg.AAnYcst) uthItem : null;
        if (aAnYcst != null) {
            TextView textView = this.vo5p9AUA;
            String errorMessage = aAnYcst.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = this.itemView.getContext().getString(Gyx10a.passbook_pb_ac_loading_error);
                Intrinsics.checkNotNullExpressionValue(errorMessage, "getString(...)");
            }
            textView.setText(errorMessage);
        }
    }
}
