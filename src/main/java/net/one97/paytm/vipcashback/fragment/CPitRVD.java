package net.one97.paytm.vipcashback.fragment;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.vipcashback.view.CircularProgressRingView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/CPitRVD;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initUI", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroyView", "kizXFy", "(Landroid/app/Dialog;)V", "", "zECWbFJ", "()J", "nZA6mbkU", "yhZm6", "", "logoUrl", "zQo6G", "(Ljava/lang/String;)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "rootView", "Landroid/animation/ValueAnimator;", "vo5p9AUA", "Landroid/animation/ValueAnimator;", "progressAnimator", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "gmzPK", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "scratchCardData", "Landroid/os/Handler;", "zYD7SXW6", "Landroid/os/Handler;", "autoDismissHandler", "", "xINpNt2d", "Z", "isAutoDismissed", "fdmP9GD", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CPitRVD extends p562sd.W7Cnq5 {
    public static ScratchCardData pz7TsV;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ScratchCardData scratchCardData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ValueAnimator progressAnimator;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isAutoDismissed;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Handler autoDismissHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.activity.ZKBAd {
        public AAnYcst() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            CPitRVD.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.CPitRVD$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CPitRVD eszJ2B0a(ScratchCardData scratchCardData) {
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            CPitRVD.pz7TsV = scratchCardData;
            return new CPitRVD();
        }

        public Companion() {
        }
    }

    public static final void awwDYus(CircularProgressRingView circularProgressRingView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        circularProgressRingView.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void eKMa02P(Dialog dialog) {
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

    private final void initUI() {
        ScratchCardData scratchCardData = this.scratchCardData;
        if (scratchCardData == null) {
            return;
        }
        float f10 = 24 * getResources().getDisplayMetrics().density;
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f});
        view.setBackground(gradientDrawable);
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        ImageView imageView = (ImageView) view2.findViewById(Mp.W7Cnq5.ivClose);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.parseColor("#80808080"));
        imageView.setBackground(gradientDrawable2);
        imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.FtRxP0tp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                CPitRVD.tGEOvI2(this.njNibPNp, view3);
            }
        });
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        ((TextView) view3.findViewById(Mp.W7Cnq5.tvRedirectionTitle)).setText(getString(Mp.HicDZW.criteo_redirection_title_text));
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        TextView textView = (TextView) view4.findViewById(Mp.W7Cnq5.tvRedirectionSubtitle);
        ScratchCardData scratchCardData2 = this.scratchCardData;
        String str = scratchCardData2 != null ? scratchCardData2.redirectionScreenText : null;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        String str2 = scratchCardData.redirectionScreenLogo;
        zQo6G(str2 != null ? str2 : "");
        nZA6mbkU();
        yhZm6();
    }

    public static final void ncaY0ovd(CPitRVD cPitRVD) {
        if (!cPitRVD.isAdded() || cPitRVD.isStateSaved()) {
            return;
        }
        cPitRVD.isAutoDismissed = true;
        cPitRVD.dismiss();
    }

    public static final void tGEOvI2(CPitRVD cPitRVD, View view) {
        cPitRVD.dismiss();
    }

    public final void kizXFy(final Dialog dialog) {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.paytm.vipcashback.fragment.PNhZ1c
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                CPitRVD.eKMa02P(dialog);
            }
        });
    }

    public final void nZA6mbkU() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        final CircularProgressRingView circularProgressRingView = (CircularProgressRingView) view.findViewById(Mp.W7Cnq5.circularProgressRing);
        circularProgressRingView.setProgress(0.0f);
        long jZECWbFJ = zECWbFJ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(jZECWbFJ);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.fragment.ROakya
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CPitRVD.awwDYus(circularProgressRingView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        this.progressAnimator = valueAnimatorOfFloat;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.scratchCardData = pz7TsV;
        pz7TsV = null;
        setCancelable(false);
        setStyle(0, Mp.JQAVH.TransparentBottomSheetDialog);
        requireActivity().getOnBackPressedDispatcher().rjljd6i(this, new AAnYcst());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.autoDismissHandler.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.progressAnimator = null;
        this.scratchCardData = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isAutoDismissed) {
            ScratchCardData scratchCardData = this.scratchCardData;
            String str = scratchCardData != null ? scratchCardData.redemptionCtaWebLink : null;
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            try {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        super.setupDialog(dialog, style);
        lNd998w.eLbhX59K(dialog);
        View view = null;
        View viewInflate = View.inflate(getContext(), Mp.GU39Hcg.fragment_redirection_bottom_sheet, null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = viewInflate;
        }
        dialog.setContentView(view);
        kizXFy(dialog);
        initUI();
    }

    public final void yhZm6() {
        this.autoDismissHandler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.VaiTyLF
            @Override // java.lang.Runnable
            public final void run() {
                CPitRVD.ncaY0ovd(this.njNibPNp);
            }
        }, zECWbFJ());
    }

    public final long zECWbFJ() {
        return Tp.N1vNRFSd.eszJ2B0a.d3penA() * 1000;
    }

    public final void zQo6G(String logoUrl) {
        if (logoUrl.length() == 0) {
            return;
        }
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(Mp.W7Cnq5.ivBrandLogo);
        Context context = getContext();
        if (context != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).oZ7qYn();
            ScratchCardData scratchCardData = this.scratchCardData;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jROZ7qYn, scratchCardData != null ? scratchCardData.redirectionScreenLogo : null, null, 2, null), shapeableImageView, null, 2, null);
        }
    }
}
