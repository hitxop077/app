package net.one97.paytm.vipcashback.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/LNd998w;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initUI", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mRootView", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mRootView;

    private final void initUI() {
        View view = this.mRootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvFeedbackTitle)).setText(getString(Mp.HicDZW.cashback_feedback_received_title));
        View view3 = this.mRootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        ((AppCompatTextView) view3.findViewById(Mp.W7Cnq5.tvFeedbackSubTitle)).setText(getString(Mp.HicDZW.cashback_feedback_received_subtitle));
        View view4 = this.mRootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) view4.findViewById(Mp.W7Cnq5.feedbackTopIcon);
        appCompatImageView.setImageResource(Mp.XbU7b.success_themed);
        appCompatImageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatImageView.getContext(), Mp.LNd998w.icon_light_low_emphasis));
        View view5 = this.mRootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view2 = view5;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view2.findViewById(Mp.W7Cnq5.feedbackLayout);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        constraintLayout.setBackground(companion.oqgjooY(contextRequireContext, Mp.LNd998w.white, 30.0f, 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wPmIc(Dialog dialog) {
        FrameLayout frameLayout = (FrameLayout) dialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setDraggable(false);
            bottomSheetBehaviorFrom.setPeekHeight(0);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(true);
        setStyle(0, Mp.JQAVH.EditableBottomSheetStyle);
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(final Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        super.setupDialog(dialog, style);
        lNd998w.eLbhX59K(dialog);
        View view = null;
        View viewInflate = View.inflate(getContext(), Mp.GU39Hcg.fragment_deal_feedback_bottom_sheet, null);
        this.mRootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewInflate = null;
        }
        dialog.setContentView(viewInflate);
        initUI();
        View view2 = this.mRootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view2;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.vipcashback.fragment.RFQ3AA8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                LNd998w.wPmIc(dialog);
            }
        });
    }
}
