package net.one97.paytm.passbook.v2.home.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW extends net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR {
    public static final MY3jR gmzPK = new MY3jR(null);
    public static final int zYD7SXW6 = ComposeView.gmzPK;
    public final ComposeView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ VVpVRy njNibPNp;

        public AAnYcst(VVpVRy vVpVRy) {
            this.njNibPNp = vVpVRy;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(361824201, i10, -1, "net.one97.paytm.passbook.v2.home.ui.PBAccountsHolderV2.bind.<anonymous>.<anonymous> (PBAccountsHolderV2.kt:34)");
            }
            GU39Hcg.dUI84(this.njNibPNp, sFMiYa, 0);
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

        public final HicDZW eszJ2B0a(LayoutInflater layoutInflater, ViewGroup parent, net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.item_pb_accounts_holder_v2, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new HicDZW(viewInflate, interfaceC1792MY3jR instanceof p506qh.MY3jR ? (p506qh.MY3jR) interfaceC1792MY3jR : null);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(View view, p506qh.MY3jR mY3jR) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.compose_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.vo5p9AUA = (ComposeView) viewFindViewById;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR
    public void bsO5Vo(Mg.JmXmcSi uthItem) {
        VVpVRy accountState;
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        p716xi.AAnYcst aAnYcst = uthItem instanceof p716xi.AAnYcst ? (p716xi.AAnYcst) uthItem : null;
        if (aAnYcst == null || (accountState = aAnYcst.getAccountState()) == null) {
            return;
        }
        this.vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(361824201, true, new AAnYcst(accountState)));
    }
}
