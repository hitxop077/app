package net.one97.paytm.moneytransfer.eas_revamp.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.PreSelectionAlertUiModel;
import net.one97.paytm.moneytransfer.eas_revamp.components.HUx1xD;
import net.one97.paytm.moneytransfer.eas_revamp.components.LoWAB;
import net.one97.paytm.moneytransfer.eas_revamp.viewmodel.PreSelectionComposeVM;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"¨\u0006(²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010&8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/ui/MCUSO;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;", "button", "kizXFy", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;)V", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "njNibPNp", "Lkotlin/Lazy;", "tGEOvI2", "()Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "uiModel", "Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/PreSelectionComposeVM;", "vo5p9AUA", "zQo6G", "()Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/PreSelectionComposeVM;", "viewModel", "gmzPK", "MY3jR", "", "timerValue", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MCUSO extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy uiModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.OhhnIqrf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MCUSO.eKMa02P(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ ComposeView vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ MCUSO njNibPNp;
            public final /* synthetic */ ComposeView vo5p9AUA;

            public MY3jR(MCUSO mcuso, ComposeView composeView) {
                this.njNibPNp = mcuso;
                this.vo5p9AUA = composeView;
            }

            public static final Unit dUI84(MCUSO mcuso, AlertBottomSheetButton button) {
                Intrinsics.checkNotNullParameter(button, "button");
                mcuso.kizXFy(button);
                return Unit.INSTANCE;
            }

            public static final void ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
                fjjWA4N.setValue(str);
            }

            public static final Unit osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
                ivfTYNl(fjjWA4N, str);
                return Unit.INSTANCE;
            }

            public static final String zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (String) fjjWA4N.getValue();
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(988880967, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.PreSelectionComposeSheetFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (PreSelectionComposeSheetFragment.kt:49)");
                }
                PreSelectionAlertUiModel preSelectionAlertUiModelTGEOvI2 = this.njNibPNp.tGEOvI2();
                Unit unit = null;
                if (preSelectionAlertUiModelTGEOvI2 != null) {
                    final MCUSO mcuso = this.njNibPNp;
                    ComposeView composeView = this.vo5p9AUA;
                    mcuso.zQo6G().pRC4y(preSelectionAlertUiModelTGEOvI2);
                    sFMiYa.rJCQt16(89229454);
                    Object objSgXstV = sFMiYa.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYa.uYRSwDm();
                    androidx.lifecycle.ZKBAd zKBAd = mcuso.zQo6G().get_fragmentBankHealthRefreshTimer();
                    androidx.lifecycle.RkdvoZ viewLifecycleOwner = mcuso.getViewLifecycleOwner();
                    sFMiYa.rJCQt16(89233911);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        Object rfq3aa8 = new RFQ3AA8(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.HUwff
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MCUSO.AAnYcst.MY3jR.osx7Pl0E(fjjWA4N, (String) obj);
                            }
                        });
                        sFMiYa.z3luKc(rfq3aa8);
                        objSgXstV2 = rfq3aa8;
                    }
                    sFMiYa.uYRSwDm();
                    zKBAd.observe(viewLifecycleOwner, (androidx.lifecycle.RNKsLmd) objSgXstV2);
                    sFMiYa.rJCQt16(89241291);
                    boolean zANB31q = sFMiYa.aNB31q(mcuso);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.LzHtV
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MCUSO.AAnYcst.MY3jR.dUI84(mcuso, (AlertBottomSheetButton) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    String strZDWsfFRp = zDWsfFRp(fjjWA4N);
                    net.one97.paytm.upi.common.util.U080F u080f = net.one97.paytm.upi.common.util.U080F.eszJ2B0a;
                    Context context = composeView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LoWAB.c1pvtY(preSelectionAlertUiModelTGEOvI2, (Function1) objSgXstV3, strZDWsfFRp, u080f.oZ7qYn("eas_bottomsheet", context), sFMiYa, 0, 0);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    this.njNibPNp.dismissAllowingStateLoss();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(ComposeView composeView) {
            this.vo5p9AUA = composeView;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1436028230, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.PreSelectionComposeSheetFragment.onCreateView.<anonymous>.<anonymous> (PreSelectionComposeSheetFragment.kt:48)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            HUx1xD.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(988880967, true, new MY3jR(MCUSO.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 48, 0);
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
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Fragment fragment, Lazy lazy) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
            androidx.lifecycle.KpPYc30.RFQ3AA8 defaultViewModelProviderFactory;
            androidx.lifecycle.VaiTyLF vaiTyLFELbhX59K = androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate);
            androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
            return (sFMiYa == null || (defaultViewModelProviderFactory = sFMiYa.getDefaultViewModelProviderFactory()) == null) ? this.$this_viewModels.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.MCUSO$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MCUSO eszJ2B0a(PreSelectionAlertUiModel preSelectionAlertUiModel) {
            MCUSO mcuso = new MCUSO();
            Bundle bundle = new Bundle();
            bundle.putParcelable("preselection_ui_model", preSelectionAlertUiModel);
            mcuso.setArguments(bundle);
            return mcuso;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.VaiTyLF invoke() {
            return (androidx.lifecycle.VaiTyLF) this.$ownerProducer.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
                return mY3jR;
            }
            androidx.lifecycle.VaiTyLF vaiTyLFELbhX59K = androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate);
            androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
            return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
        }
    }

    public MCUSO() {
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new N1vNRFSd(new LNd998w(this)));
        this.viewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(PreSelectionComposeVM.class), new XbU7b(lazy), new W7Cnq5(null, lazy), new GU39Hcg(this, lazy));
    }

    public static final PreSelectionAlertUiModel eKMa02P(MCUSO mcuso) {
        Bundle arguments = mcuso.getArguments();
        if (arguments != null) {
            return (PreSelectionAlertUiModel) arguments.getParcelable("preselection_ui_model");
        }
        return null;
    }

    public static final boolean ncaY0ovd(boolean z10, MCUSO mcuso, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (z10) {
            mcuso.kizXFy(new AlertBottomSheetButton("Go back", "template_blue", "dismiss_and_pop", null, null, 24, null));
        }
        mcuso.dismissAllowingStateLoss();
        return true;
    }

    public static final void yhZm6(MCUSO mcuso, boolean z10, DialogInterface dialogInterface) {
        if (mcuso.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
            FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(mcuso.getResources().getColor(net.one97.paytm.moneytransfer.VI3TfJlk.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                if (z10) {
                    bottomSheetBehaviorFrom.setDraggable(false);
                    bottomSheetDialog.setCanceledOnTouchOutside(false);
                }
            }
        }
    }

    public final void kizXFy(AlertBottomSheetButton button) {
        String type;
        Bundle bundle = new Bundle();
        bundle.putParcelable("preselection_cta_data", button);
        bundle.putString("clickedOn", "preselection_cta_handling");
        PreSelectionAlertUiModel preSelectionAlertUiModelTGEOvI2 = tGEOvI2();
        if (preSelectionAlertUiModelTGEOvI2 == null || (type = preSelectionAlertUiModelTGEOvI2.getErrorCode()) == null) {
            PreSelectionAlertUiModel preSelectionAlertUiModelTGEOvI3 = tGEOvI2();
            type = preSelectionAlertUiModelTGEOvI3 != null ? preSelectionAlertUiModelTGEOvI3.getType() : null;
        }
        bundle.putString("preselection_bottom_sheet_type", type);
        Unit unit = Unit.INSTANCE;
        androidx.fragment.app.H8UuVVi.eszJ2B0a(this, "alertBottomSheetResultApi", bundle);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        PreSelectionAlertUiModel preSelectionAlertUiModelTGEOvI2 = tGEOvI2();
        final boolean z10 = !Intrinsics.areEqual(preSelectionAlertUiModelTGEOvI2 != null ? preSelectionAlertUiModelTGEOvI2.getType() : null, "UPI_ONBOARDING");
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.FjjWA4N
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MCUSO.yhZm6(this.eszJ2B0a, z10, dialogInterface);
            }
        });
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Ctz0A
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return MCUSO.ncaY0ovd(z10, this, dialogInterface, i10, keyEvent);
            }
        });
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            Context contextRequireContext = requireContext();
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            Intrinsics.checkNotNull(contextRequireContext);
            window.setNavigationBarColor(contextRequireContext.getColor(o5z56vt6.jG8vLKI(contextRequireContext, Kc.AAnYcst.surface3)));
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1436028230, true, new AAnYcst(composeView)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        zQo6G().get_fragmentBankHealthRefreshTimer().removeObservers(getViewLifecycleOwner());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    public final PreSelectionAlertUiModel tGEOvI2() {
        return (PreSelectionAlertUiModel) this.uiModel.getValue();
    }

    public final PreSelectionComposeVM zQo6G() {
        return (PreSelectionComposeVM) this.viewModel.getValue();
    }
}
