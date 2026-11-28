package Vk;

import Sk.N1vNRFSd;
import Sk.XbU7b;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.util.IMpOqqn;
import net.one97.paytm.postpaymentsdk.util.Jg4Z0Io9;
import net.one97.paytm.postpaymentsdk.util.LottiePlayer;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static LottiePlayer aXYSYCVY;
    public static boolean eLbhX59K;
    public static boolean zDWsfFRp;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static String ivfTYNl = "";
    public static String osx7Pl0E = "";
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Animator.AnimatorListener {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public MY3jR(Activity activity, Function0 function0, View view) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = function0;
            this.eLbhX59K = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            AAnYcst.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            AAnYcst.eszJ2B0a.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            AAnYcst.eszJ2B0a.osx7Pl0E(this.eszJ2B0a);
        }
    }

    public static final void zPJpxWz(View view, Activity activity, LottiePlayer lottiePlayer, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (((Float) animatedValue).floatValue() * 100);
        if (view != null && iFloatValue >= Wk.MY3jR.eszJ2B0a.ajI4U() && !lottiePlayer.getAnimated()) {
            lottiePlayer.moveCenterToLocation(view, 100L);
        }
        eszJ2B0a.dUI84(iFloatValue, activity);
    }

    public final void dUI84(int i10, Activity activity) {
        if (i10 >= q1ORKN()) {
            if (zDWsfFRp) {
                return;
            }
            zDWsfFRp(activity);
        } else {
            if (eLbhX59K) {
                return;
            }
            ivfTYNl(activity);
        }
    }

    public final void ivfTYNl(Activity activity) {
        if (activity != null) {
            IMpOqqn.zDWsfFRp(IMpOqqn.eszJ2B0a, activity, PGzD6265.SuccessAnimation, activity, null, 8, null);
            O5Z56VT6.ouycaSm(O5Z56VT6.eszJ2B0a, activity, fc6oya3h.RFQ3AA8.eLbhX59K(activity, Sk.AAnYcst.success_lottie_full_screen_bg_color), null, 4, null);
            eLbhX59K = true;
            zDWsfFRp = false;
        }
    }

    public final void oZ7qYn(Activity activity, float f10, float f11, Function0 function0, View view) throws wndzh.MY3jR {
        LottiePlayer lottiePlayer;
        if (activity != null) {
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            String strOyaOvpOs = mY3jR.oyaOvpOs();
            if (!mY3jR.qLLw0g(activity, strOyaOvpOs)) {
                RFQ3AA8.aXYSYCVY(activity, "success animation file not exist", ivfTYNl, osx7Pl0E);
                eszJ2B0a.uTIfLNK0(activity, function0, view);
                return;
            }
            String strUYRSwDm = mY3jR.uYRSwDm(activity, strOyaOvpOs);
            if (TextUtils.isEmpty(strUYRSwDm) || (lottiePlayer = aXYSYCVY) == null) {
                return;
            }
            try {
                lottiePlayer.setTranslateFromProgress(Wk.MY3jR.eszJ2B0a.ajI4U());
                lottiePlayer.setAnimationFromJson(strUYRSwDm, null);
                lottiePlayer.setMinAndMaxProgress(f10, f11);
                lottiePlayer.playAnimation();
            } catch (Exception e10) {
                eszJ2B0a.uTIfLNK0(activity, function0, view);
                String message = e10.getMessage();
                if (message != null) {
                    RFQ3AA8.aXYSYCVY(activity, message, ivfTYNl, osx7Pl0E);
                }
            }
        }
    }

    public final void osx7Pl0E(Activity activity) {
        eLbhX59K = false;
        zDWsfFRp = false;
        ivfTYNl(activity);
    }

    public final int q1ORKN() {
        return Wk.MY3jR.eszJ2B0a.ajI4U();
    }

    public final void qLLw0g(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        activity.getWindowManager().removeView(view);
    }

    public final void rjljd6i(final Activity activity, final View view, View view2, Function0 function0) throws wndzh.MY3jR {
        osx7Pl0E(activity);
        oZ7qYn(activity, 0.0f, 1.0f, function0, view2);
        final LottiePlayer lottiePlayer = aXYSYCVY;
        if (lottiePlayer != null) {
            lottiePlayer.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Vk.MY3jR
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AAnYcst.zPJpxWz(view, activity, lottiePlayer, valueAnimator);
                }
            });
            lottiePlayer.addAnimatorListener(new MY3jR(activity, function0, view2));
        }
    }

    public final void startAnimation(Activity activity, View view, String screenName, String flow, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ivfTYNl = screenName;
        osx7Pl0E = flow;
        if (activity != null) {
            View viewInflate = activity.getLayoutInflater().inflate(XbU7b.layout_success_animation, (ViewGroup) null);
            aXYSYCVY = viewInflate != null ? (LottiePlayer) viewInflate.findViewById(N1vNRFSd.lottieView) : null;
            activity.getWindow().getWindowManager().addView(viewInflate, new WindowManager.LayoutParams(-2, -2, 2, 256, -3));
            eszJ2B0a.rjljd6i(activity, view, viewInflate, callback);
        }
    }

    public final void uTIfLNK0(Activity activity, Function0 function0, View view) {
        aXYSYCVY = null;
        function0.invoke();
        qLLw0g(activity, view);
        zDWsfFRp(activity);
    }

    public final void zDWsfFRp(Activity activity) {
        if (activity != null) {
            IMpOqqn.eszJ2B0a.eLbhX59K(activity, PGzD6265.PrimaryCard, activity, Jg4Z0Io9.V1);
            O5Z56VT6.ouycaSm(O5Z56VT6.eszJ2B0a, activity, p205gl.O5Z56VT6.eszJ2B0a.myMyVU(activity), null, 4, null);
            eLbhX59K = false;
            zDWsfFRp = true;
        }
    }
}
