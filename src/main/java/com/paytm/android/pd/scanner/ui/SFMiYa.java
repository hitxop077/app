package com.paytm.android.pd.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa {
    public static final RFQ3AA8 eLbhX59K = new RFQ3AA8(null);
    public static final int zDWsfFRp = 8;
    public final boolean aXYSYCVY;
    public final Am.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BORDER,
        PRE_SCATTER,
        SCATTER_BURST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.BORDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.PRE_SCATTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.SCATTER_BURST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        START,
        END,
        REVOKED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AnimatorListenerAdapter {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ LottieAnimationView eLbhX59K;
        public boolean eszJ2B0a;

        public N1vNRFSd(Function1 function1, LottieAnimationView lottieAnimationView) {
            this.aXYSYCVY = function1;
            this.eLbhX59K = lottieAnimationView;
        }

        public final void eszJ2B0a() {
            if (this.eszJ2B0a) {
                return;
            }
            this.eszJ2B0a = true;
            this.aXYSYCVY.invoke(MY3jR.END);
            this.eLbhX59K.setOnTouchListener(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.aXYSYCVY.invoke(MY3jR.START);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ LottieAnimationView eLbhX59K;
        public boolean eszJ2B0a;

        public XbU7b(Function1 function1, LottieAnimationView lottieAnimationView) {
            this.aXYSYCVY = function1;
            this.eLbhX59K = lottieAnimationView;
        }

        public final void eszJ2B0a() {
            if (this.eszJ2B0a) {
                return;
            }
            this.eszJ2B0a = true;
            this.aXYSYCVY.invoke(MY3jR.END);
            this.eLbhX59K.setOnTouchListener(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.aXYSYCVY.invoke(MY3jR.START);
        }
    }

    public SFMiYa(Am.LNd998w lNd998w, boolean z10) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = z10;
    }

    public static final void jAM6dcNA(Throwable th2) {
        th2.getMessage();
    }

    public static final void mTWLV(Ref.BooleanRef booleanRef, Function1 function1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (animation.getAnimatedFraction() < 0.9f || booleanRef.element) {
            return;
        }
        function1.invoke(MY3jR.REVOKED);
        booleanRef.element = true;
    }

    public static final void qLLw0g(SFMiYa sFMiYa, com.airbnb.lottie.HicDZW hicDZW) {
        float fZDWsfFRp = hicDZW.zDWsfFRp();
        Am.LNd998w lNd998w = sFMiYa.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.m8rcW6(Am.XbU7b.BORDER_ANIMATION_TIME, (long) fZDWsfFRp);
        }
    }

    public static final void rJCQt16(SFMiYa sFMiYa, com.airbnb.lottie.HicDZW hicDZW) {
        float fZDWsfFRp = hicDZW.zDWsfFRp();
        Am.LNd998w lNd998w = sFMiYa.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.m8rcW6(Am.XbU7b.QR_BURST_ANIMATION_TIME, (long) fZDWsfFRp);
        }
    }

    public static final boolean uTIfLNK0(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final boolean yxejkub(View view, MotionEvent motionEvent) {
        return true;
    }

    public final void dUI84(LottieAnimationView animationView, View view) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.cancelAnimation();
        animationView.setVisibility(8);
        animationView.removeAllAnimatorListeners();
        animationView.removeAllUpdateListeners();
        animationView.setOnTouchListener(null);
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void oZ7qYn(LottieAnimationView animationView) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.setVisibility(8);
    }

    public final void q1ORKN(LottieAnimationView lottieAnimationView, int i10, Function1 function1) {
        lottieAnimationView.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.scanner.ui.Bv3FS
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SFMiYa.uTIfLNK0(view, motionEvent);
            }
        });
        lottieAnimationView.setAnimation(i10);
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.addAnimatorListener(new N1vNRFSd(function1, lottieAnimationView));
        lottieAnimationView.playAnimation();
    }

    public final void rjljd6i(LottieAnimationView animationView, AAnYcst animationType, Integer num, Integer num2, View view, boolean z10, Function1 onEvent) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Objects.toString(animationType);
        animationView.clearAnimation();
        animationView.removeAllAnimatorListeners();
        animationView.removeAllUpdateListeners();
        animationView.setVisibility(0);
        if (view != null) {
            view.setVisibility(0);
        }
        int i10 = LNd998w.eszJ2B0a[animationType.ordinal()];
        if (i10 == 1) {
            zPJpxWz(animationView, onEvent);
            return;
        }
        if (i10 == 2) {
            if (num2 != null) {
                q1ORKN(animationView, num2.intValue(), onEvent);
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (num != null) {
                uYRSwDm(animationView, view, z10, num.intValue(), onEvent);
            }
        }
    }

    public final void rtsRj(LottieAnimationView animationView, View view) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        animationView.cancelAnimation();
        animationView.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void uYRSwDm(LottieAnimationView lottieAnimationView, View view, boolean z10, int i10, final Function1 function1) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        lottieAnimationView.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.scanner.ui.GU39Hcg
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return SFMiYa.yxejkub(view2, motionEvent);
            }
        });
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation(i10);
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.addAnimatorListener(new XbU7b(function1, lottieAnimationView));
        lottieAnimationView.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.HicDZW
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SFMiYa.mTWLV(booleanRef, function1, valueAnimator);
            }
        });
        lottieAnimationView.addLottieOnCompositionLoadedListener(new com.airbnb.lottie.BgOcqi() { // from class: com.paytm.android.pd.scanner.ui.JQAVH
            @Override // com.airbnb.lottie.BgOcqi
            public final void nuVNgEgU(com.airbnb.lottie.HicDZW hicDZW) {
                SFMiYa.rJCQt16(this.njNibPNp, hicDZW);
            }
        });
        lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: com.paytm.android.pd.scanner.ui.Lx1jI
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                SFMiYa.jAM6dcNA((Throwable) obj);
            }
        });
        lottieAnimationView.playAnimation();
    }

    public final void zPJpxWz(LottieAnimationView lottieAnimationView, Function1 function1) {
        lottieAnimationView.setAnimation(this.aXYSYCVY ? p760z3.U080F.diwali_border_scan : p760z3.U080F.border_scanning);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.addLottieOnCompositionLoadedListener(new com.airbnb.lottie.BgOcqi() { // from class: com.paytm.android.pd.scanner.ui.VVpVRy
            @Override // com.airbnb.lottie.BgOcqi
            public final void nuVNgEgU(com.airbnb.lottie.HicDZW hicDZW) {
                SFMiYa.qLLw0g(this.njNibPNp, hicDZW);
            }
        });
        lottieAnimationView.playAnimation();
    }
}
