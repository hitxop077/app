package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryActivity;
import net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryV2Activity;
import net.one97.paytm.passbook.utility.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class VI3TfJlk extends RecyclerView.GMtmhHQ {
    public final ComposeView gmzPK;
    public final View njNibPNp;
    public final p418ni.MY3jR.InterfaceC2132MY3jR vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ Mg.W7Cnq5 njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ VI3TfJlk zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ Mg.W7Cnq5 njNibPNp;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ VI3TfJlk zYD7SXW6;

            public MY3jR(Mg.W7Cnq5 w7Cnq5, boolean z10, boolean z11, VI3TfJlk vI3TfJlk) {
                this.njNibPNp = w7Cnq5;
                this.vo5p9AUA = z10;
                this.gmzPK = z11;
                this.zYD7SXW6 = vI3TfJlk;
            }

            public static final Unit eLbhX59K(Mg.W7Cnq5 w7Cnq5, VI3TfJlk vI3TfJlk) {
                FragmentActivity containerActivity;
                Mg.H8UuVVi spendSummaryState = w7Cnq5.getSpendSummaryState();
                if (spendSummaryState instanceof Mg.H8UuVVi.RFQ3AA8) {
                    p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR = vI3TfJlk.vo5p9AUA;
                    if (interfaceC2132MY3jR != null && (containerActivity = interfaceC2132MY3jR.getContainerActivity()) != null) {
                        p355lh.N1vNRFSd.eszJ2B0a.q1ORKN(lh.N1vNRFSd.MY3jR.MonthlySpend);
                        Intent intent = new Intent(containerActivity, (Class<?>) (new Bh.MY3jR(new Ch.MY3jR()).aXYSYCVY("SpendAnalyticsRevampV2") ? UserTagSummaryV2Activity.class : UserTagSummaryActivity.class));
                        intent.putExtra("selectedMonth", w7Cnq5.getTxnTimemillis());
                        intent.putExtra("source", "month_tab_in_listing");
                        containerActivity.startActivity(intent);
                        net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(containerActivity, "uth_monthly_spends_in_listing_details_clicked", CollectionsKt.arrayListOf(BgOcqi.eszJ2B0a.zDWsfFRp(), w7Cnq5.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) w7Cnq5.getSpendSummaryState()).eLbhX59K().eszJ2B0a().zDWsfFRp()));
                    }
                } else if ((spendSummaryState instanceof Mg.H8UuVVi.MY3jR) && ((Mg.H8UuVVi.MY3jR) w7Cnq5.getSpendSummaryState()).zDWsfFRp()) {
                    p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR2 = vI3TfJlk.vo5p9AUA;
                    if (interfaceC2132MY3jR2 != null) {
                        interfaceC2132MY3jR2.handleSpendMoneyRefresh(w7Cnq5.getTxnDate());
                    }
                    net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(vI3TfJlk.sMxPLer().getContext(), "uth_monthly_spends_in_listing_refresh_clicked", CollectionsKt.arrayListOf(BgOcqi.eszJ2B0a.zDWsfFRp(), w7Cnq5.getTxnDate(), "money spent"));
                }
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701474663, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.HeaderViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HeaderViewHolder.kt:63)");
                }
                Mg.W7Cnq5 w7Cnq5 = this.njNibPNp;
                boolean z10 = this.vo5p9AUA;
                boolean z11 = this.gmzPK;
                sFMiYa.rJCQt16(1017432901);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.aNB31q(this.zYD7SXW6);
                final Mg.W7Cnq5 w7Cnq6 = this.njNibPNp;
                final VI3TfJlk vI3TfJlk = this.zYD7SXW6;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VI3TfJlk.AAnYcst.MY3jR.eLbhX59K(w7Cnq6, vI3TfJlk);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                p447oi.H8UuVVi.wtGiK9b(w7Cnq5, null, z10, z11, (Function0) objSgXstV, sFMiYa, 0, 2);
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

        public AAnYcst(Mg.W7Cnq5 w7Cnq5, boolean z10, boolean z11, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = w7Cnq5;
            this.vo5p9AUA = z10;
            this.gmzPK = z11;
            this.zYD7SXW6 = vI3TfJlk;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1277622115, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.HeaderViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (HeaderViewHolder.kt:62)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1701474663, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), sFMiYa, 54), sFMiYa, 6);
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

        public final VI3TfJlk eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_white_header_layout, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new VI3TfJlk(viewInflate, interfaceC2132MY3jR);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(View holderView, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.njNibPNp = holderView;
        this.vo5p9AUA = interfaceC2132MY3jR;
        this.gmzPK = (ComposeView) holderView.findViewById(net.one97.paytm.passbook.U080F.passWhiteHeaderLayout);
    }

    public final void bsO5Vo(Mg.JmXmcSi item, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(item, "item");
        Mg.W7Cnq5 w7Cnq5 = item instanceof Mg.W7Cnq5 ? (Mg.W7Cnq5) item : null;
        if (w7Cnq5 != null) {
            String.valueOf(w7Cnq5.getSpendSummaryState());
            ComposeView composeView = this.gmzPK;
            if (composeView != null) {
                composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1277622115, true, new AAnYcst(w7Cnq5, z11, z10, this)));
            }
        }
    }

    public final View sMxPLer() {
        return this.njNibPNp;
    }
}
