package net.one97.paytm.oauth.fragment;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J/\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lnet/one97/paytm/oauth/fragment/N1vNRFSd;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStop", "", "isBottomSheet", "isError", "", "message", "k1LND7E1", "(ZZLjava/lang/String;)V", "catQJwg", "njNibPNp", "Ljava/lang/String;", "previousScreen", "Landroid/view/View;", "vo5p9AUA", "Landroid/view/View;", "snackBarView", "Landroid/view/animation/Animation;", "gmzPK", "Landroid/view/animation/Animation;", "slideInTop", "zYD7SXW6", "slideOutTop", "Landroid/os/Handler;", "xINpNt2d", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "fdmP9GD", "Ljava/lang/Runnable;", "otpHideRunnable", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class N1vNRFSd extends p562sd.HicDZW {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Animation slideInTop;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String previousScreen;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View snackBarView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Animation slideOutTop;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Handler handler = new Handler();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Runnable otpHideRunnable = new Runnable() { // from class: net.one97.paytm.oauth.fragment.LNd998w
        @Override // java.lang.Runnable
        public final void run() {
            N1vNRFSd.fNlKEW8(this.njNibPNp);
        }
    };

    public static final void fNlKEW8(N1vNRFSd n1vNRFSd) {
        View view = n1vNRFSd.snackBarView;
        if (view != null) {
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view = null;
            }
            if (view.isShown()) {
                View view3 = n1vNRFSd.snackBarView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                    view3 = null;
                }
                view3.startAnimation(n1vNRFSd.slideOutTop);
                View view4 = n1vNRFSd.snackBarView;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                } else {
                    view2 = view4;
                }
                view2.setVisibility(8);
            }
        }
    }

    public static /* synthetic */ void mEx3H(N1vNRFSd n1vNRFSd, boolean z10, boolean z11, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTopSnackBarView");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        n1vNRFSd.k1LND7E1(z10, z11, str);
    }

    public final void catQJwg() {
        View view = null;
        this.handler.removeCallbacksAndMessages(null);
        View view2 = this.snackBarView;
        if (view2 != null) {
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            } else {
                view = view2;
            }
            view.setVisibility(8);
        }
    }

    public final void k1LND7E1(boolean isBottomSheet, boolean isError, String message) {
        Window window;
        View decorView;
        View view = null;
        if (this.snackBarView == null) {
            this.snackBarView = getLayoutInflater().inflate(p261ig.Gyx10a.layout_top_snack_bar, (ViewGroup) null, false);
            if (isBottomSheet) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                float dimensionPixelSize = requireContext().getResources().getDimensionPixelSize(p261ig.SFMiYa.dimen_8dp);
                gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f});
                View view2 = this.snackBarView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                    view2 = null;
                }
                view2.setBackground(gradientDrawable);
                View view3 = getView();
                ViewParent parent = view3 != null ? view3.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    View view4 = this.snackBarView;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                        view4 = null;
                    }
                    viewGroup.addView(view4, -1, requireContext().getResources().getDimensionPixelSize(p261ig.SFMiYa.dimen_45dp));
                }
            } else {
                FragmentActivity activity = getActivity();
                ViewGroup viewGroup2 = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : (ViewGroup) decorView.findViewById(R.id.content);
                if (viewGroup2 != null) {
                    View view5 = this.snackBarView;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                        view5 = null;
                    }
                    viewGroup2.addView(view5, -1, requireContext().getResources().getDimensionPixelSize(p261ig.SFMiYa.dimen_45dp));
                }
            }
        }
        View view6 = this.snackBarView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view6 = null;
        }
        if (view6.isShown()) {
            catQJwg();
        }
        int i10 = isError ? p261ig.VVpVRy.color_fd5154 : p261ig.VVpVRy.color_21c17a;
        View view7 = this.snackBarView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view7 = null;
        }
        Drawable background = view7.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
        } else if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background).setColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
        }
        if (TextUtils.isEmpty(message)) {
            View view8 = this.snackBarView;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view8 = null;
            }
            ((TextView) view8).setText(getString(p261ig.NUIvmoc.lbl_otp_sent));
        } else {
            View view9 = this.snackBarView;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
                view9 = null;
            }
            ((TextView) view9).setText(message);
        }
        View view10 = this.snackBarView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            view10 = null;
        }
        view10.setVisibility(0);
        Animation animation = this.slideInTop;
        if (animation != null) {
            View view11 = this.snackBarView;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snackBarView");
            } else {
                view = view11;
            }
            view.startAnimation(animation);
        }
        this.handler.postDelayed(this.otpHideRunnable, 4000L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.previousScreen = arguments != null ? arguments.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        this.slideInTop = AnimationUtils.loadAnimation(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.Lx1jI.slide_in_top);
        this.slideOutTop = AnimationUtils.loadAnimation(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.Lx1jI.slide_out_top);
        if (TextUtils.isEmpty(this.previousScreen)) {
            Bundle extras = requireActivity().getIntent().getExtras();
            this.previousScreen = extras != null ? extras.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        catQJwg();
        super.onStop();
    }
}
