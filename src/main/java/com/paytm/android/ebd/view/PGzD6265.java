package com.paytm.android.ebd.view;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.SpannableString;
import android.text.method.ScrollingMovementMethod;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.viewmodel.EBDAnalyticsViewModel;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import com.paytm.android.pd.databinding.EbdCopyPasteBottomSheetBinding;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 [2\u00020\u0001:\u0002\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b\"\u0010#J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020(2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020(¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u0003R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y¨\u0006^"}, d2 = {"Lcom/paytm/android/ebd/view/PGzD6265;", "Lsd/W7Cnq5;", "<init>", "()V", "", "k5jtefQd", "xdu68", "verQq", "Lcom/paytm/android/ebd/ui/EBDTextInputLayout;", SFConstants.VIEW, "dtqdTx", "(Lcom/paytm/android/ebd/ui/EBDTextInputLayout;)V", "Lcom/google/android/material/textfield/TextInputLayout;", "yhZm6", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "", "customMessage", "eYV4OT", "(Ljava/lang/String;)V", "Lcom/paytm/android/ebd/view/PGzD6265$AAnYcst;", "callback", "", "isAuto", "rVUZ0kT", "(Lcom/paytm/android/ebd/view/PGzD6265$AAnYcst;Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "copiedString", "Landroid/text/SpannableString;", "kizXFy", "(Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "awwDYus", "(Landroid/view/View;)V", "onResume", "onPause", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "njNibPNp", "Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "nZA6mbkU", "()Landroidx/lifecycle/KpPYc30$RFQ3AA8;", "setViewModelFactory", "(Landroidx/lifecycle/KpPYc30$RFQ3AA8;)V", "viewModelFactory", "LO3/RFQ3AA8;", "vo5p9AUA", "LO3/RFQ3AA8;", "ncaY0ovd", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "Lcom/paytm/android/pd/databinding/EbdCopyPasteBottomSheetBinding;", "gmzPK", "Lcom/paytm/android/pd/databinding/EbdCopyPasteBottomSheetBinding;", "binding", "zYD7SXW6", "Lcom/paytm/android/ebd/view/PGzD6265$AAnYcst;", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel;", "xINpNt2d", "Lcom/paytm/android/ebd/viewmodel/EBDAnalyticsViewModel;", "analyticsViewModel", "fdmP9GD", "Z", "Lcom/paytm/android/ebd/viewmodel/EBDViewModel;", "vskcqLTQ", "Lkotlin/Lazy;", "eKMa02P", "()Lcom/paytm/android/ebd/viewmodel/EBDViewModel;", "viewModel", "pz7TsV", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGzD6265 extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isAuto;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public EbdCopyPasteBottomSheetBinding binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public androidx.lifecycle.KpPYc30.RFQ3AA8 viewModelFactory;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy viewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(EBDViewModel.class), new N1vNRFSd(this), new XbU7b(null, this), new Function0() { // from class: com.paytm.android.ebd.view.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PGzD6265.aDAs2Wj(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public EBDAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AAnYcst callback;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(boolean z10);

        void eLbhX59K(boolean z10);

        void eszJ2B0a(boolean z10);

        void ivfTYNl();

        void zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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

    /* JADX INFO: renamed from: com.paytm.android.ebd.view.PGzD6265$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PGzD6265 eszJ2B0a() {
            return new PGzD6265();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 aDAs2Wj(PGzD6265 pGzD6265) {
        return pGzD6265.nZA6mbkU();
    }

    public static final void bPMWP(PGzD6265 pGzD6265, View view) {
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = pGzD6265.binding;
        if (ebdCopyPasteBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding = null;
        }
        EBDTextInputLayout ptilCopyPaste = ebdCopyPasteBottomSheetBinding.ptilCopyPaste;
        Intrinsics.checkNotNullExpressionValue(ptilCopyPaste, "ptilCopyPaste");
        pGzD6265.awwDYus(ptilCopyPaste);
        pGzD6265.dismiss();
    }

    public static final void cHqesYC(PGzD6265 pGzD6265, View view) {
        pGzD6265.eKMa02P().getCopiedTextBs().setValue(com.paytm.android.ebd.utils.HicDZW.eImdmIyv(pGzD6265.getActivity()));
        com.paytm.android.ebd.utils.HicDZW.oyaOvpOs(String.valueOf(pGzD6265.eKMa02P().getCopiedTextBs().getValue()));
        com.paytm.android.ebd.utils.HicDZW.c1pvtY(String.valueOf(pGzD6265.eKMa02P().getCopiedTextBs().getValue()));
        EBDAnalyticsViewModel eBDAnalyticsViewModel = pGzD6265.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.pYrsb(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.ueK9oLv());
        }
    }

    private final void dtqdTx(EBDTextInputLayout view) {
        com.paytm.android.ebd.utils.HicDZW.rrOpSI(view != null ? view.getEditText() : null, getActivity());
    }

    private final EBDViewModel eKMa02P() {
        return (EBDViewModel) this.viewModel.getValue();
    }

    private final void eYV4OT(String customMessage) {
        Context context = getContext();
        if (context != null) {
            O3.RFQ3AA8.MY3jR.aXYSYCVY(ncaY0ovd(), context, customMessage, "mt_p2p_ebd_bank_copy_paste_bottomsheet", "new_ebd_flow", null, 16, null);
        }
    }

    public static final Unit l67YuttP(PGzD6265 pGzD6265, String str) {
        pGzD6265.eKMa02P().getShowPaste().setValue(Boolean.valueOf(str == null || StringsKt.isBlank(str)));
        pGzD6265.eKMa02P().getShowNoBankError().setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final void oTNo2(PGzD6265 pGzD6265, View view, boolean z10) {
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = pGzD6265.binding;
        if (ebdCopyPasteBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding = null;
        }
        EBDTextInputLayout ptilCopyPaste = ebdCopyPasteBottomSheetBinding.ptilCopyPaste;
        Intrinsics.checkNotNullExpressionValue(ptilCopyPaste, "ptilCopyPaste");
        pGzD6265.awwDYus(ptilCopyPaste);
    }

    public static final void sxFvHXY(PGzD6265 pGzD6265, DialogInterface dialogInterface) {
        if (pGzD6265.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(p760z3.Bv3FS.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                frameLayout.setBackgroundColor(pGzD6265.getResources().getColor(p760z3.HicDZW.transparent));
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setPeekHeight(200);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(false);
            }
        }
    }

    private final void xdu68() {
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = this.binding;
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding2 = null;
        if (ebdCopyPasteBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding = null;
        }
        ebdCopyPasteBottomSheetBinding.pasteButton.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGzD6265.cHqesYC(this.njNibPNp, view);
            }
        });
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding3 = this.binding;
        if (ebdCopyPasteBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding3 = null;
        }
        ebdCopyPasteBottomSheetBinding3.proceedButton.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGzD6265.y2LsG(this.njNibPNp, view);
            }
        });
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding4 = this.binding;
        if (ebdCopyPasteBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ebdCopyPasteBottomSheetBinding2 = ebdCopyPasteBottomSheetBinding4;
        }
        ebdCopyPasteBottomSheetBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.ebd.view.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGzD6265.bPMWP(this.njNibPNp, view);
            }
        });
    }

    public static final void y2LsG(PGzD6265 pGzD6265, View view) {
        String strOyaOvpOs = com.paytm.android.ebd.utils.HicDZW.oyaOvpOs(String.valueOf(pGzD6265.eKMa02P().getCopiedTextBs().getValue()));
        String strC1pvtY = com.paytm.android.ebd.utils.HicDZW.c1pvtY(String.valueOf(pGzD6265.eKMa02P().getCopiedTextBs().getValue()));
        AAnYcst aAnYcst = null;
        if (Intrinsics.areEqual(strOyaOvpOs, strC1pvtY) || (!StringsKt.isBlank(strC1pvtY) && StringsKt.contains$default((CharSequence) strOyaOvpOs, (CharSequence) strC1pvtY, false, 2, (Object) null))) {
            strOyaOvpOs = "";
        }
        pGzD6265.eKMa02P().getAccNoCopyPaste().setValue(strOyaOvpOs);
        pGzD6265.eKMa02P().getIfscCopyPaste().setValue(strC1pvtY);
        if (!StringsKt.isBlank(strOyaOvpOs) && !StringsKt.isBlank(strC1pvtY)) {
            AAnYcst aAnYcst2 = pGzD6265.callback;
            if (aAnYcst2 != null) {
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                    aAnYcst2 = null;
                }
                aAnYcst2.eLbhX59K(pGzD6265.isAuto);
            } else {
                pGzD6265.eYV4OT("callback not initialized, no action on bottomsheet");
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel != null) {
                eBDAnalyticsViewModel.znIff(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iqeJCB());
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel2 = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel2 != null) {
                eBDAnalyticsViewModel2.nTsRtF9(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.iqeJCB());
            }
        } else if (!StringsKt.isBlank(strOyaOvpOs)) {
            AAnYcst aAnYcst3 = pGzD6265.callback;
            if (aAnYcst3 != null) {
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                    aAnYcst3 = null;
                }
                aAnYcst3.aXYSYCVY(pGzD6265.isAuto);
            } else {
                pGzD6265.eYV4OT("callback not initialized, no action on bottomsheet");
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel3 = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel3 != null) {
                eBDAnalyticsViewModel3.znIff(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.pe41HzYS());
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel4 = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel4 != null) {
                eBDAnalyticsViewModel4.nTsRtF9(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.pe41HzYS());
            }
        } else {
            if (StringsKt.isBlank(strC1pvtY)) {
                pGzD6265.eKMa02P().getShowNoBankError().setValue(Boolean.TRUE);
                EBDAnalyticsViewModel eBDAnalyticsViewModel5 = pGzD6265.analyticsViewModel;
                if (eBDAnalyticsViewModel5 != null) {
                    eBDAnalyticsViewModel5.znIff(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.tF6en9aP());
                }
                EBDAnalyticsViewModel eBDAnalyticsViewModel6 = pGzD6265.analyticsViewModel;
                if (eBDAnalyticsViewModel6 != null) {
                    eBDAnalyticsViewModel6.nTsRtF9(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.tF6en9aP());
                    return;
                }
                return;
            }
            AAnYcst aAnYcst4 = pGzD6265.callback;
            if (aAnYcst4 != null) {
                if (aAnYcst4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                    aAnYcst4 = null;
                }
                aAnYcst4.eszJ2B0a(pGzD6265.isAuto);
            } else {
                pGzD6265.eYV4OT("callback not initialized, no action on bottomsheet");
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel7 = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel7 != null) {
                eBDAnalyticsViewModel7.znIff(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.yRR2N());
            }
            EBDAnalyticsViewModel eBDAnalyticsViewModel8 = pGzD6265.analyticsViewModel;
            if (eBDAnalyticsViewModel8 != null) {
                eBDAnalyticsViewModel8.nTsRtF9(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.yRR2N());
            }
        }
        pGzD6265.eKMa02P().getShowCopiedTextBox().setValue(Boolean.TRUE);
        androidx.lifecycle.AfGFIA copiedTextFormatted = pGzD6265.eKMa02P().getCopiedTextFormatted();
        String str = (String) pGzD6265.eKMa02P().getCopiedTextBs().getValue();
        copiedTextFormatted.setValue(str != null ? pGzD6265.kizXFy(str) : null);
        AAnYcst aAnYcst5 = pGzD6265.callback;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
        } else {
            aAnYcst = aAnYcst5;
        }
        aAnYcst.zDWsfFRp();
        pGzD6265.dismiss();
    }

    private final void yhZm6(TextInputLayout view) {
        if (view == null || !view.hasFocus()) {
            return;
        }
        view.clearFocus();
    }

    public final void awwDYus(View view) {
        View viewFindViewById;
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(3);
        }
        Context context = getContext();
        IBinder windowToken = null;
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        IBinder windowToken2 = view.getWindowToken();
        if (windowToken2 == null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (viewFindViewById = activity2.findViewById(R.id.content)) != null) {
                windowToken = viewFindViewById.getWindowToken();
            }
        } else {
            windowToken = windowToken2;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 2);
    }

    public final void k5jtefQd() {
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = this.binding;
        if (ebdCopyPasteBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding = null;
        }
        ebdCopyPasteBottomSheetBinding.ptilCopyPaste.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.ebd.view.JmXmcSi
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                PGzD6265.oTNo2(this.njNibPNp, view, z10);
            }
        });
    }

    public final SpannableString kizXFy(String copiedString) {
        String str;
        int iIndexOf$default;
        int length;
        int iIndexOf$default2;
        int length2;
        Intrinsics.checkNotNullParameter(copiedString, "copiedString");
        if (copiedString.length() == 0) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(copiedString);
        String str2 = (String) eKMa02P().getAccNoCopyPaste().getValue();
        if (str2 != null) {
            str = copiedString;
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
            length = str2.length() + iIndexOf$default;
        } else {
            str = copiedString;
            iIndexOf$default = -1;
            length = -1;
        }
        String str3 = (String) eKMa02P().getIfscCopyPaste().getValue();
        if (str3 != null) {
            iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null);
            length2 = str3.length() + iIndexOf$default2;
        } else {
            iIndexOf$default2 = -1;
            length2 = -1;
        }
        if (iIndexOf$default != -1) {
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 18);
        }
        if (iIndexOf$default2 != -1) {
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default2, length2, 18);
        }
        return spannableString;
    }

    public final androidx.lifecycle.KpPYc30.RFQ3AA8 nZA6mbkU() {
        androidx.lifecycle.KpPYc30.RFQ3AA8 rfq3aa8 = this.viewModelFactory;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final O3.RFQ3AA8 ncaY0ovd() {
        O3.RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        p760z3.RFQ3AA8.eszJ2B0a().jAM6dcNA(this);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, p760z3.Gyx10a.EBDBottomSheetDialogStyle);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.android.ebd.view.Jg4Z0Io9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PGzD6265.sxFvHXY(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p760z3.VVpVRy.ebd_copy_paste_bottom_sheet, container, false);
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBindingBind = EbdCopyPasteBottomSheetBinding.bind(viewInflate);
        this.binding = ebdCopyPasteBottomSheetBindingBind;
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = null;
        if (ebdCopyPasteBottomSheetBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBindingBind = null;
        }
        ebdCopyPasteBottomSheetBindingBind.setLifecycleOwner(getViewLifecycleOwner());
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding2 = this.binding;
        if (ebdCopyPasteBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding2 = null;
        }
        ebdCopyPasteBottomSheetBinding2.setViewModel(eKMa02P());
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding3 = this.binding;
        if (ebdCopyPasteBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding3 = null;
        }
        ebdCopyPasteBottomSheetBinding3.ptietCopyPaste.setMovementMethod(new ScrollingMovementMethod());
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding4 = this.binding;
        if (ebdCopyPasteBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ebdCopyPasteBottomSheetBinding = ebdCopyPasteBottomSheetBinding4;
        }
        ebdCopyPasteBottomSheetBinding.ptietCopyPaste.setOnCutCopyPasteListener(new RFQ3AA8());
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EBDAnalyticsViewModel eBDAnalyticsViewModel = this.analyticsViewModel;
        if (eBDAnalyticsViewModel != null) {
            eBDAnalyticsViewModel.t6NhO2();
        }
        AAnYcst aAnYcst = this.callback;
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = null;
        if (aAnYcst != null) {
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                aAnYcst = null;
            }
            aAnYcst.ivfTYNl();
        }
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding2 = this.binding;
        if (ebdCopyPasteBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding2 = null;
        }
        EBDTextInputLayout ptilCopyPaste = ebdCopyPasteBottomSheetBinding2.ptilCopyPaste;
        Intrinsics.checkNotNullExpressionValue(ptilCopyPaste, "ptilCopyPaste");
        awwDYus(ptilCopyPaste);
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding3 = this.binding;
        if (ebdCopyPasteBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            ebdCopyPasteBottomSheetBinding = ebdCopyPasteBottomSheetBinding3;
        }
        yhZm6(ebdCopyPasteBottomSheetBinding.ptilCopyPaste);
        super.onDismiss(dialog);
        androidx.fragment.app.H8UuVVi.eszJ2B0a(this, "MtEBDConfirmBottomSheetFragmentResultAPI", p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("clickedOn", "dismiss_copy_paste")));
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        EBDViewModel eBDViewModelEKMa02P = eKMa02P();
        EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = this.binding;
        if (ebdCopyPasteBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            ebdCopyPasteBottomSheetBinding = null;
        }
        eBDViewModelEKMa02P.bJqVw(ebdCopyPasteBottomSheetBinding.ptietCopyPaste.hasFocus());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (eKMa02P().getHadFocusOnPause()) {
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = this.binding;
            if (ebdCopyPasteBottomSheetBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding = null;
            }
            dtqdTx(ebdCopyPasteBottomSheetBinding.ptilCopyPaste);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        xdu68();
        verQq();
        k5jtefQd();
        if (this.isAuto) {
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding = this.binding;
            if (ebdCopyPasteBottomSheetBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding = null;
            }
            ebdCopyPasteBottomSheetBinding.title.setText(getString(p760z3.VI3TfJlk.mt_ebd_copy_and_paste_bank_details_detected));
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding2 = this.binding;
            if (ebdCopyPasteBottomSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding2 = null;
            }
            ebdCopyPasteBottomSheetBinding2.message.setText(getString(p760z3.VI3TfJlk.mt_ebd_automatic_clipboard_detected_message));
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding3 = this.binding;
            if (ebdCopyPasteBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding3 = null;
            }
            ebdCopyPasteBottomSheetBinding3.proceedButton.setText(getString(p760z3.VI3TfJlk.mt_ebd_bottomsheet_auto_detected_cta));
        } else {
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding4 = this.binding;
            if (ebdCopyPasteBottomSheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding4 = null;
            }
            ebdCopyPasteBottomSheetBinding4.title.setText(getString(p760z3.VI3TfJlk.mt_ebd_copy_and_paste_bank_details));
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding5 = this.binding;
            if (ebdCopyPasteBottomSheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding5 = null;
            }
            ebdCopyPasteBottomSheetBinding5.message.setText(getString(p760z3.VI3TfJlk.mt_ebd_copy_paste_bottomsheet_default_subtitle));
            EbdCopyPasteBottomSheetBinding ebdCopyPasteBottomSheetBinding6 = this.binding;
            if (ebdCopyPasteBottomSheetBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                ebdCopyPasteBottomSheetBinding6 = null;
            }
            ebdCopyPasteBottomSheetBinding6.proceedButton.setText(getString(p760z3.VI3TfJlk.mt_ebd_bottomsheet_proceed));
        }
        eKMa02P().bJqVw(false);
        Fragment parentFragment = getParentFragment();
        this.analyticsViewModel = parentFragment != null ? (EBDAnalyticsViewModel) new androidx.lifecycle.KpPYc30(parentFragment).eszJ2B0a(EBDAnalyticsViewModel.class) : null;
    }

    public final void rVUZ0kT(AAnYcst callback, boolean isAuto) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.isAuto = isAuto;
    }

    public final void verQq() {
        eKMa02P().getCopiedTextBs().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: com.paytm.android.ebd.view.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PGzD6265.l67YuttP(this.njNibPNp, (String) obj);
            }
        }));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements EBDTextInputEditText.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // com.paytm.android.ebd.ui.EBDTextInputEditText.AAnYcst
        public void eLbhX59K() {
            EBDAnalyticsViewModel eBDAnalyticsViewModel = PGzD6265.this.analyticsViewModel;
            if (eBDAnalyticsViewModel != null) {
                eBDAnalyticsViewModel.pYrsb(com.paytm.android.ebd.utils.BcXKTU.eszJ2B0a.vY04b());
            }
        }

        @Override // com.paytm.android.ebd.ui.EBDTextInputEditText.AAnYcst
        public void aXYSYCVY() {
        }

        @Override // com.paytm.android.ebd.ui.EBDTextInputEditText.AAnYcst
        public void eszJ2B0a() {
        }
    }
}
