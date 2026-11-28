package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import Jg.UthFilterValue;
import Jg.UthSearchFilterMetaDataModel;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 extends RecyclerView.GMtmhHQ {
    public final Lazy gmzPK;
    public final p418ni.MY3jR.InterfaceC2132MY3jR njNibPNp;
    public final ComposeView vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Jg4Z0Io9 gmzPK;
        public final /* synthetic */ Mg.JmXmcSi njNibPNp;
        public final /* synthetic */ Mg.XbU7b vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Jg4Z0Io9 gmzPK;
            public final /* synthetic */ Mg.JmXmcSi njNibPNp;
            public final /* synthetic */ Mg.XbU7b vo5p9AUA;

            public MY3jR(Mg.JmXmcSi jmXmcSi, Mg.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9) {
                this.njNibPNp = jmXmcSi;
                this.vo5p9AUA = xbU7b;
                this.gmzPK = jg4Z0Io9;
            }

            public static final Unit dUI84(Mg.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9) {
                p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR;
                UthSearchFilterMetaDataModel metaDataModel = xbU7b.getMetaDataModel();
                if (metaDataModel != null && (interfaceC2132MY3jR = jg4Z0Io9.njNibPNp) != null) {
                    interfaceC2132MY3jR.handleOnFilterMetaDataClicked(metaDataModel);
                }
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(Jg4Z0Io9 jg4Z0Io9) {
                p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR = jg4Z0Io9.njNibPNp;
                if (interfaceC2132MY3jR != null) {
                    interfaceC2132MY3jR.handleDownloadClick(jg4Z0Io9.mK94T());
                }
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Mg.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9) {
                p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR;
                UthSearchFilterMetaDataModel metaDataModel = xbU7b.getMetaDataModel();
                if (metaDataModel != null && (interfaceC2132MY3jR = jg4Z0Io9.njNibPNp) != null) {
                    interfaceC2132MY3jR.handleOnSearchClicked(metaDataModel, "uth_search_icon_clicked");
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(Jg4Z0Io9 jg4Z0Io9) {
                p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR = jg4Z0Io9.njNibPNp;
                if (interfaceC2132MY3jR != null) {
                    interfaceC2132MY3jR.onRetryClicked();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                ivfTYNl((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-626220354, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.RootHeaderViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (RootHeaderViewHolder.kt:50)");
                }
                String string = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getString(net.one97.paytm.passbook.Gyx10a.passbook_pass_payment_history);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String subHeaderText = ((Mg.XbU7b) this.njNibPNp).getSubHeaderText();
                boolean zIsDownloadCtaVisible = ((Mg.XbU7b) this.njNibPNp).isDownloadCtaVisible();
                Mg.JQAVH refreshStripState = this.vo5p9AUA.getRefreshStripState();
                boolean zIsTransactionVisible = ((Mg.XbU7b) this.njNibPNp).isTransactionVisible();
                net.one97.paytm.passbook.v2.util.AAnYcst accountFilters = this.vo5p9AUA.getAccountFilters();
                Function1<UthFilterValue, Unit> onQuickFilterClick = this.vo5p9AUA.getOnQuickFilterClick();
                sFMiYa.rJCQt16(1011444054);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.gmzPK);
                final Mg.XbU7b xbU7b = this.vo5p9AUA;
                final Jg4Z0Io9 jg4Z0Io9 = this.gmzPK;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Jg4Z0Io9.AAnYcst.MY3jR.osx7Pl0E(xbU7b, jg4Z0Io9);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1011452293);
                boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.gmzPK);
                final Mg.XbU7b xbU7b2 = this.vo5p9AUA;
                final Jg4Z0Io9 jg4Z0Io10 = this.gmzPK;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.H8UuVVi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Jg4Z0Io9.AAnYcst.MY3jR.dUI84(xbU7b2, jg4Z0Io10);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                Function0 function1 = (Function0) objSgXstV2;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1011459992);
                boolean zANB31q3 = sFMiYa.aNB31q(this.gmzPK);
                final Jg4Z0Io9 jg4Z0Io11 = this.gmzPK;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.LksRT6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Jg4Z0Io9.AAnYcst.MY3jR.oZ7qYn(jg4Z0Io11);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function0 function2 = (Function0) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1011467206);
                boolean zANB31q4 = sFMiYa.aNB31q(this.gmzPK);
                final Jg4Z0Io9 jg4Z0Io12 = this.gmzPK;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.RkdvoZ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Jg4Z0Io9.AAnYcst.MY3jR.rjljd6i(jg4Z0Io12);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.v3.uth.ui.JQAVH.zPJpxWz(string, subHeaderText, zIsDownloadCtaVisible, function0, function1, function2, refreshStripState, accountFilters, (Function0) objSgXstV4, zIsTransactionVisible, onQuickFilterClick, sFMiYa, 0, 0, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public AAnYcst(Mg.JmXmcSi jmXmcSi, Mg.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9) {
            this.njNibPNp = jmXmcSi;
            this.vo5p9AUA = xbU7b;
            this.gmzPK = jg4Z0Io9;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1394630210, i10, -1, "net.one97.paytm.passbook.uthlisting.ui.viewholder.RootHeaderViewHolder.bind.<anonymous>.<anonymous> (RootHeaderViewHolder.kt:49)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-626220354, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK), sFMiYa, 54), sFMiYa, 6);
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

        public final Jg4Z0Io9 eszJ2B0a(LayoutInflater layoutInflater, ViewGroup viewGroupParent, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
            Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
            Intrinsics.checkNotNullParameter(viewGroupParent, "viewGroupParent");
            View viewInflate = layoutInflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_payment_history_root_header, viewGroupParent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new Jg4Z0Io9(viewInflate, interfaceC2132MY3jR);
        }

        public MY3jR() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(View holderView, p418ni.MY3jR.InterfaceC2132MY3jR interfaceC2132MY3jR) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.njNibPNp = interfaceC2132MY3jR;
        View viewFindViewById = holderView.findViewById(net.one97.paytm.passbook.U080F.compose_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.vo5p9AUA = (ComposeView) viewFindViewById;
        this.gmzPK = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthlisting.ui.viewholder.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Jg4Z0Io9.eImdmIyv();
            }
        });
    }

    public static final String eImdmIyv() {
        return GTMLoader.eszJ2B0a.mK94T();
    }

    public final void c1pvtY(Mg.JmXmcSi uthItem, String sourceScreen) {
        Intrinsics.checkNotNullParameter(uthItem, "uthItem");
        Intrinsics.checkNotNullParameter(sourceScreen, "sourceScreen");
        Mg.XbU7b xbU7b = uthItem instanceof Mg.XbU7b ? (Mg.XbU7b) uthItem : null;
        if (xbU7b != null) {
            this.vo5p9AUA.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1394630210, true, new AAnYcst(uthItem, xbU7b, this)));
        }
    }

    public final String mK94T() {
        return (String) this.gmzPK.getValue();
    }
}
