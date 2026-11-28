package net.one97.paytm.postpaymentsdk.view.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintSDK;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010'R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/fragments/LNd998w;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getTheme", "()I", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/widget/FrameLayout;", "oXxpXY", "(Landroid/widget/FrameLayout;)V", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "bottomSheet", "kizXFy", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;Landroid/view/View;)V", "tGEOvI2", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "zECWbFJ", "zQo6G", "Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "njNibPNp", "Lnet/one97/paytm/postpaymentsdk/model/InternationalTxnDetails;", "intTxnDetails", "vo5p9AUA", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public InternationalTxnDetails intTxnDetails;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View gmzPK;
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        public AAnYcst(View view, LNd998w lNd998w, View view2) {
            this.njNibPNp = view;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = view2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewPropertyAnimator viewPropertyAnimatorTranslationY;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorAlpha;
            ViewPropertyAnimator duration2;
            ViewPropertyAnimator interpolator2;
            if (this.njNibPNp.getHeight() <= 0) {
                return true;
            }
            this.njNibPNp.getViewTreeObserver().removeOnPreDrawListener(this);
            if (!this.vo5p9AUA.isAdded()) {
                return true;
            }
            float height = this.njNibPNp.getHeight();
            this.njNibPNp.setAlpha(1.0f);
            this.njNibPNp.setTranslationY(height);
            View view = this.gmzPK;
            if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (interpolator2 = duration2.setInterpolator(new DecelerateInterpolator())) != null) {
                interpolator2.start();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.njNibPNp.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate2.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null) {
                interpolator.start();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.fragments.LNd998w$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a(InternationalTxnDetails intTxnDetails) {
            Intrinsics.checkNotNullParameter(intTxnDetails, "intTxnDetails");
            LNd998w lNd998w = new LNd998w();
            Bundle bundle = new Bundle();
            bundle.putParcelable("INT_TXN_DETAILS", intTxnDetails);
            lNd998w.setArguments(bundle);
            return lNd998w;
        }

        public Companion() {
        }
    }

    public static final Unit ncaY0ovd(LNd998w lNd998w) {
        if (lNd998w.isAdded()) {
            lNd998w.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static final void oBgel(LNd998w lNd998w, FrameLayout frameLayout) {
        Fragment fragmentIQPti;
        View view;
        if (!lNd998w.isAdded() || (fragmentIQPti = lNd998w.getChildFragmentManager().iQPti("pps_conversion_details_sprint_embed")) == null || (view = fragmentIQPti.getView()) == null) {
            return;
        }
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        frameLayout.requestLayout();
    }

    public static final void yhZm6(LNd998w lNd998w, BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        if (lNd998w.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            BottomSheetDialog bottomSheetDialog2 = (BottomSheetDialog) dialogInterface;
            lNd998w.zQo6G(bottomSheetDialog2);
            View viewFindViewById = bottomSheetDialog2.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
            FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout == null) {
                return;
            }
            Context context = lNd998w.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Sk.AAnYcst.transparent));
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.height = -2;
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setFitToContents(true);
            bottomSheetBehaviorFrom.setHideable(true);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setDraggable(false);
            lNd998w.tGEOvI2(bottomSheetDialog2);
            lNd998w.kizXFy(bottomSheetDialog2, frameLayout);
            bottomSheetDialog.setCanceledOnTouchOutside(true);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return Sk.HicDZW.Theme_ConversionDetailsBottomSheet;
    }

    public final void kizXFy(BottomSheetDialog bottomSheetDialog, View bottomSheet) {
        View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(0.0f);
        }
        bottomSheet.setAlpha(0.0f);
        bottomSheet.getViewTreeObserver().addOnPreDrawListener(new AAnYcst(bottomSheet, this, viewFindViewById));
    }

    public final void oXxpXY(final FrameLayout container) {
        container.post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.oBgel(this.njNibPNp, container);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.intTxnDetails = arguments != null ? (InternationalTxnDetails) arguments.getParcelable("INT_TXN_DETAILS") : null;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
        zECWbFJ(bottomSheetDialog);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.AAnYcst
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LNd998w.yhZm6(this.eszJ2B0a, bottomSheetDialog, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.intTxnDetails == null || !SprintSDK.INSTANCE.isInitialized()) {
            dismissAllowingStateLoss();
            return new FrameLayout(requireContext());
        }
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setId(Sk.N1vNRFSd.pps_conversion_details_sprint_container);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return frameLayout;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        net.one97.paytm.postpaymentsdk.sprint.NUIvmoc.eszJ2B0a.eLbhX59K(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((PostPaymentEventSharedViewModel) new androidx.lifecycle.KpPYc30(activity).eszJ2B0a(PostPaymentEventSharedViewModel.class)).onConversionDetailsSheetDismissed$PaytmPps_release();
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InternationalTxnDetails internationalTxnDetails = this.intTxnDetails;
        if (internationalTxnDetails != null && SprintSDK.INSTANCE.isInitialized()) {
            net.one97.paytm.postpaymentsdk.sprint.NUIvmoc.eszJ2B0a.eLbhX59K(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LNd998w.ncaY0ovd(this.njNibPNp);
                }
            });
            net.one97.paytm.postpaymentsdk.sprint.Gyx10a gyx10a = net.one97.paytm.postpaymentsdk.sprint.Gyx10a.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            SprintModelParcelable sprintModelParcelableEszJ2B0a = gyx10a.eszJ2B0a(contextRequireContext, internationalTxnDetails);
            FrameLayout frameLayout = (FrameLayout) view;
            if (getChildFragmentManager().iQPti("pps_conversion_details_sprint_embed") == null) {
                getChildFragmentManager().rtsRj().c1pvtY(0, 0, 0, 0).n84TFkA9(frameLayout.getId(), net.one97.paytm.postpaymentsdk.sprint.O5Z56VT6.INSTANCE.eszJ2B0a(sprintModelParcelableEszJ2B0a), "pps_conversion_details_sprint_embed").qLLw0g();
                getChildFragmentManager().qCP0O();
            }
            oXxpXY(frameLayout);
        }
    }

    public final void tGEOvI2(BottomSheetDialog bottomSheetDialog) {
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, Sk.AAnYcst.pps_bottom_sheet_overlay_strong);
        View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(iELbhX59K);
        }
    }

    public final void zECWbFJ(BottomSheetDialog dialog) {
        Context context;
        Window window = dialog.getWindow();
        if (window == null || (context = getContext()) == null) {
            return;
        }
        window.setNavigationBarColor(p205gl.O5Z56VT6.eszJ2B0a.ydGaB1bU(context));
        if (Build.VERSION.SDK_INT >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
    }

    public final void zQo6G(BottomSheetDialog dialog) {
        View decorView;
        zECWbFJ(dialog);
        Window window = dialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        boolean zFIz14cTt = p205gl.O5Z56VT6.eszJ2B0a.fIz14cTt();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            WindowInsetsController windowInsetsController = decorView.getWindowInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.setSystemBarsAppearance(zFIz14cTt ? 16 : 0, 16);
                return;
            }
            return;
        }
        if (i10 >= 27) {
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(zFIz14cTt ? systemUiVisibility | 16 : systemUiVisibility & (-17));
        }
    }
}
