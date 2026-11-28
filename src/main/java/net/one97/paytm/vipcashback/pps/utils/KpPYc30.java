package net.one97.paytm.vipcashback.pps.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.vipcashback.pps.view.PPSCustomScratchableRelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class KpPYc30 implements L1.XbU7b.RFQ3AA8 {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final int zPJpxWz = 8;
    public final ScratchCardData aXYSYCVY;
    public L1.XbU7b dUI84;
    public final boolean eLbhX59K;
    public final Context eszJ2B0a;
    public final Function1 ivfTYNl;
    public boolean oZ7qYn;
    public View osx7Pl0E;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView aXYSYCVY;

        public RFQ3AA8(ImageView imageView) {
            this.aXYSYCVY = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (KpPYc30.this.uYRSwDm() || !KpPYc30.this.yxejkub()) {
                ImageView imageView = this.aXYSYCVY;
                Intrinsics.checkNotNull(bitmap);
                imageView.setImageBitmap(bitmap);
            } else {
                KpPYc30.this.oZ7qYn();
            }
            OhhnIqrf.MY3jR mY3jR = OhhnIqrf.njNibPNp;
            Context contextQ1ORKN = KpPYc30.this.q1ORKN();
            View view = KpPYc30.this.osx7Pl0E;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            OhhnIqrf.MY3jR.pXVfQS(mY3jR, contextQ1ORKN, view, KpPYc30.this.qLLw0g(), false, null, 8, null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            String str = KpPYc30.this.qLLw0g().scratch_card_image;
        }
    }

    public KpPYc30(Context mContext, ScratchCardData mCardInfo, boolean z10, boolean z11, Function1 function1) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = mCardInfo;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = function1;
    }

    public static final void jAM6dcNA(L1.XbU7b xbU7b) {
        if (xbU7b != null) {
            xbU7b.oyaOvpOs();
        }
    }

    private final void mTWLV(final L1.XbU7b xbU7b) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        if (this.oZ7qYn) {
            return;
        }
        this.oZ7qYn = true;
        Function1 function1 = this.ivfTYNl;
        if (function1 != null) {
            function1.invoke(this.aXYSYCVY);
        }
        View view = this.osx7Pl0E;
        if (view != null) {
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.handAnimation);
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            View view3 = this.osx7Pl0E;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view3 = null;
            }
            int i10 = Mp.W7Cnq5.v4SparkleLottieAnimation;
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view3.findViewById(i10);
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setProgress(0.0f);
            }
            View view4 = this.osx7Pl0E;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view4 = null;
            }
            view4.findViewById(Mp.W7Cnq5.v4_locked_timer).setVisibility(8);
            View view5 = this.osx7Pl0E;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
            } else {
                view2 = view5;
            }
            LottieAnimationView lottieAnimationView3 = (LottieAnimationView) view2.findViewById(i10);
            if (lottieAnimationView3 != null && (viewPropertyAnimatorAnimate = lottieAnimationView3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(1600L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.IJQvNt
                @Override // java.lang.Runnable
                public final void run() {
                    KpPYc30.rJCQt16(this.njNibPNp);
                }
            })) != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
        if (xbU7b != null) {
            xbU7b.oZ7qYn();
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.D4KLUvX
            @Override // java.lang.Runnable
            public final void run() {
                KpPYc30.jAM6dcNA(xbU7b);
            }
        }, 100L);
    }

    public static final void rJCQt16(KpPYc30 kpPYc30) {
        View view = kpPYc30.osx7Pl0E;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        int i10 = Mp.W7Cnq5.v4SparkleLottieAnimation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(i10);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        View view3 = kpPYc30.osx7Pl0E;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view3;
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view2.findViewById(i10);
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAlpha(1.0f);
        }
    }

    public static final void rjljd6i(final KpPYc30 kpPYc30) {
        View view = kpPYc30.osx7Pl0E;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.isccRoot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        float fFDw2PHn = n1vNRFSd.fDw2PHn() != 0 ? n1vNRFSd.fDw2PHn() / 100 : 0.0f;
        int i10 = Mp.W7Cnq5.v4scratch_view;
        L1.XbU7b xbU7bZ3luKc = L1.XbU7b.uTIfLNK0(constraintLayout, i10).egsKh(fFDw2PHn).ceTXybVl(kpPYc30.eszJ2B0a, 30).wtGiK9b(true).jdF33N(true).z3luKc(kpPYc30);
        View view3 = kpPYc30.osx7Pl0E;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        xbU7bZ3luKc.gA0EO(view3.findViewById(Mp.W7Cnq5.cardview_scratch_card_after_rootview));
        xbU7bZ3luKc.dUI84();
        kpPYc30.dUI84 = xbU7bZ3luKc;
        View view4 = kpPYc30.osx7Pl0E;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view4;
        }
        PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) view2.findViewById(i10);
        if (pPSCustomScratchableRelativeLayout != null) {
            net.one97.paytm.vipcashback.utils.IMpOqqn iMpOqqn = net.one97.paytm.vipcashback.utils.IMpOqqn.eszJ2B0a;
            String string = kpPYc30.eszJ2B0a.getString(Mp.HicDZW.accessibility_reveal_scratch_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iMpOqqn.eLbhX59K(pPSCustomScratchableRelativeLayout, string, new Function0() { // from class: net.one97.paytm.vipcashback.pps.utils.CuakH3s9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return KpPYc30.zPJpxWz(this.njNibPNp);
                }
            });
        }
    }

    private final void rtsRj() {
        mTWLV(this.dUI84);
        View view = this.osx7Pl0E;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            view.announceForAccessibility(this.eszJ2B0a.getString(Mp.HicDZW.accessibility_scratch_card_revealed));
        }
    }

    public static final Unit zPJpxWz(KpPYc30 kpPYc30) {
        kpPYc30.rtsRj();
        return Unit.INSTANCE;
    }

    @Override // L1.XbU7b.RFQ3AA8
    public void aXYSYCVY(L1.XbU7b xbU7b) {
        mTWLV(xbU7b);
    }

    public final void oZ7qYn() {
        if (!this.aXYSYCVY.luckyDraw.booleanValue()) {
            View view = this.osx7Pl0E;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.handAnimation);
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("hand_gesture.json");
                lottieAnimationView.playAnimation();
            }
        }
        new Handler().post(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.Q5YIo
            @Override // java.lang.Runnable
            public final void run() {
                KpPYc30.rjljd6i(this.njNibPNp);
            }
        });
    }

    public final Context q1ORKN() {
        return this.eszJ2B0a;
    }

    public final ScratchCardData qLLw0g() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    public final View uTIfLNK0() {
        String str;
        View view;
        View view2;
        View viewInflate = LayoutInflater.from(this.eszJ2B0a).inflate(Mp.GU39Hcg.v4_scratch_card, (ViewGroup) null, false);
        this.osx7Pl0E = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            viewInflate = null;
        }
        PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) viewInflate.findViewById(Mp.W7Cnq5.v4scratch_view);
        ScratchCardData scratchCardData = this.aXYSYCVY;
        if (scratchCardData.isScratchCard) {
            boolean z10 = scratchCardData.isCardScratched;
            if (z10 && !scratchCardData.isCardViewed) {
                OhhnIqrf.MY3jR mY3jR = OhhnIqrf.njNibPNp;
                Context context = this.eszJ2B0a;
                View view3 = this.osx7Pl0E;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view2 = null;
                } else {
                    view2 = view3;
                }
                OhhnIqrf.MY3jR.pXVfQS(mY3jR, context, view2, this.aXYSYCVY, false, null, 8, null);
            } else if (z10 && scratchCardData.isCardViewed) {
                OhhnIqrf.MY3jR mY3jR2 = OhhnIqrf.njNibPNp;
                Context context2 = this.eszJ2B0a;
                View view4 = this.osx7Pl0E;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view = null;
                } else {
                    view = view4;
                }
                OhhnIqrf.MY3jR.pXVfQS(mY3jR2, context2, view, this.aXYSYCVY, false, null, 8, null);
            } else {
                pPSCustomScratchableRelativeLayout.setVisibility(0);
                pPSCustomScratchableRelativeLayout.setContentDescription(this.eszJ2B0a.getString(Mp.HicDZW.accessibility_scratch_cards));
                View view5 = this.osx7Pl0E;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view5 = null;
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) view5.findViewById(Mp.W7Cnq5.v4SparkleLottieAnimation);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("v4_sparkle_animation.json");
                    lottieAnimationView.playAnimation();
                }
                View view6 = this.osx7Pl0E;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view6 = null;
                }
                View viewFindViewById = view6.findViewById(Mp.W7Cnq5.v4scratch_image);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById;
                if (this.aXYSYCVY.luckyDraw.booleanValue()) {
                    View view7 = this.osx7Pl0E;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view7 = null;
                    }
                    View viewFindViewById2 = view7.findViewById(Mp.W7Cnq5.handAnimation);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    LzHtV.MY3jR mY3jR3 = LzHtV.eszJ2B0a;
                    View view8 = this.osx7Pl0E;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view8 = null;
                    }
                    mY3jR3.q1ORKN(view8, this.aXYSYCVY);
                    View view9 = this.osx7Pl0E;
                    if (view9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view9 = null;
                    }
                    mY3jR3.uTIfLNK0(view9, this.aXYSYCVY);
                }
                ScratchCardData scratchCardData2 = this.aXYSYCVY;
                if (scratchCardData2.showExpiryTimer && (str = scratchCardData2.expireAt) != null && str.length() != 0) {
                    LzHtV.MY3jR mY3jR4 = LzHtV.eszJ2B0a;
                    View view10 = this.osx7Pl0E;
                    if (view10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view10 = null;
                    }
                    mY3jR4.uYRSwDm(view10, this.aXYSYCVY);
                }
                ImageView imageView2 = !this.zDWsfFRp ? imageView : null;
                if (Build.VERSION.SDK_INT < 26) {
                    LzHtV.MY3jR mY3jR5 = LzHtV.eszJ2B0a;
                    if (mY3jR5.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aXYSYCVY(), this.aXYSYCVY.scratch_card_image, null, 2, null).pv6OM(mY3jR5.osx7Pl0E(this.eszJ2B0a.getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_height)), mY3jR5.osx7Pl0E(this.eszJ2B0a.getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)).gbFHS2(imageView2, new AAnYcst(imageView));
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)).sgCXktTD(B7.JQAVH.HIGH), this.aXYSYCVY.scratch_card_image, null, 2, null).aXYSYCVY().gbFHS2(imageView2, new RFQ3AA8(imageView));
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)).sgCXktTD(B7.JQAVH.HIGH), this.aXYSYCVY.scratch_card_image, null, 2, null).aXYSYCVY().gbFHS2(imageView2, new RFQ3AA8(imageView));
                }
            }
        }
        View view11 = this.osx7Pl0E;
        if (view11 != null) {
            return view11;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final boolean uYRSwDm() {
        return this.zDWsfFRp;
    }

    public final boolean yxejkub() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView aXYSYCVY;

        public AAnYcst(ImageView imageView) {
            this.aXYSYCVY = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (KpPYc30.this.uYRSwDm() || !KpPYc30.this.yxejkub()) {
                ImageView imageView = this.aXYSYCVY;
                Intrinsics.checkNotNull(bitmap);
                imageView.setImageBitmap(bitmap);
            } else {
                KpPYc30.this.oZ7qYn();
            }
            OhhnIqrf.MY3jR mY3jR = OhhnIqrf.njNibPNp;
            Context contextQ1ORKN = KpPYc30.this.q1ORKN();
            View view = KpPYc30.this.osx7Pl0E;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            OhhnIqrf.MY3jR.pXVfQS(mY3jR, contextQ1ORKN, view, KpPYc30.this.qLLw0g(), false, null, 8, null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    @Override // L1.XbU7b.RFQ3AA8
    public void eszJ2B0a(L1.XbU7b xbU7b, float f10) {
    }
}
