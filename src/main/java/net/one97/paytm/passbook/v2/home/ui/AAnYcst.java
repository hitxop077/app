package net.one97.paytm.passbook.v2.home.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/paytm/passbook/v2/home/ui/AAnYcst;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "", "getTheme", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lnet/one97/paytm/passbook/common/compose/H8UuVVi;", "njNibPNp", "Lnet/one97/paytm/passbook/common/compose/H8UuVVi;", "errorState", "Lkotlin/Function1;", "Lnet/one97/paytm/passbook/common/compose/RFQ3AA8;", "vo5p9AUA", "Lkotlin/jvm/functions/Function1;", "onEvent", "gmzPK", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.passbook.common.compose.H8UuVVi errorState;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Function1 onEvent;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1797AAnYcst implements Function2 {
        public final /* synthetic */ net.one97.paytm.passbook.common.compose.H8UuVVi njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ net.one97.paytm.passbook.common.compose.H8UuVVi njNibPNp;
            public final /* synthetic */ AAnYcst vo5p9AUA;

            public MY3jR(net.one97.paytm.passbook.common.compose.H8UuVVi h8UuVVi, AAnYcst aAnYcst) {
                this.njNibPNp = h8UuVVi;
                this.vo5p9AUA = aAnYcst;
            }

            public static final Unit eLbhX59K(AAnYcst aAnYcst, net.one97.paytm.passbook.common.compose.RFQ3AA8 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Function1 function1 = aAnYcst.onEvent;
                if (function1 != null) {
                    function1.invoke(event);
                }
                aAnYcst.dismissAllowingStateLoss();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-832417567, i10, -1, "net.one97.paytm.passbook.v2.home.ui.ErrorBottomSheetFragment.onViewCreated.<anonymous>.<anonymous> (ErrorBottomSheetFragment.kt:52)");
                }
                net.one97.paytm.passbook.common.compose.H8UuVVi h8UuVVi = this.njNibPNp;
                sFMiYa.rJCQt16(1869121123);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA);
                final AAnYcst aAnYcst = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AAnYcst.C1797AAnYcst.MY3jR.eLbhX59K(aAnYcst, (net.one97.paytm.passbook.common.compose.RFQ3AA8) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.common.compose.XR9Xco.dUI84(h8UuVVi, (Function1) objSgXstV, sFMiYa, 0, 0);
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

        public C1797AAnYcst(net.one97.paytm.passbook.common.compose.H8UuVVi h8UuVVi, AAnYcst aAnYcst) {
            this.njNibPNp = h8UuVVi;
            this.vo5p9AUA = aAnYcst;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1904568611, i10, -1, "net.one97.paytm.passbook.v2.home.ui.ErrorBottomSheetFragment.onViewCreated.<anonymous> (ErrorBottomSheetFragment.kt:51)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-832417567, true, new MY3jR(this.njNibPNp, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 6);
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

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, net.one97.paytm.passbook.common.compose.H8UuVVi errorState, Function1 onEvent) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(errorState, "errorState");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            if (fragmentManager.iQPti("ErrorBottomSheetFragment") != null) {
                return;
            }
            AAnYcst aAnYcst = new AAnYcst();
            aAnYcst.errorState = errorState;
            aAnYcst.onEvent = onEvent;
            aAnYcst.show(fragmentManager, "ErrorBottomSheetFragment");
        }

        public Companion() {
        }
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.layout_compose_bs, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.onEvent = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        net.one97.paytm.passbook.common.compose.H8UuVVi h8UuVVi = this.errorState;
        if (h8UuVVi == null) {
            dismissAllowingStateLoss();
            return;
        }
        ComposeView composeView = (ComposeView) view.findViewById(net.one97.paytm.passbook.U080F.compose_view);
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1904568611, true, new C1797AAnYcst(h8UuVVi, this)));
        }
    }
}
