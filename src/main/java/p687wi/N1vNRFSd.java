package p687wi;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final int aXYSYCVY = Lx1jI.bsO5Vo(81);
    public static final int eLbhX59K = Lx1jI.bsO5Vo(48);
    public static final int zDWsfFRp = Lx1jI.bsO5Vo(85);
    public static final int ivfTYNl = Lx1jI.bsO5Vo(64);
    public static final float osx7Pl0E = Lx1jI.bsO5Vo(85);
    public static final float dUI84 = Lx1jI.bsO5Vo(64);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends View {
        public final float gmzPK;
        public float njNibPNp;
        public final Paint vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.njNibPNp = -1.5f;
            this.vo5p9AUA = new Paint(1);
            this.gmzPK = Lx1jI.bsO5Vo(2);
        }

        public final void eszJ2B0a(float f10) {
            this.njNibPNp = f10;
            invalidate();
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            this.vo5p9AUA.setShader(new LinearGradient(0.0f, 0.0f, width, height, new int[]{0, Color.argb(178, 255, 255, 255), 0}, new float[]{0.3f, 0.5f, 0.7f}, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, width, height);
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            canvas.rotate(20.0f, f10, f11);
            canvas.scale(2.0f, 2.0f, f10, f11);
            canvas.translate(this.njNibPNp * width, 0.0f);
            float f12 = this.gmzPK;
            canvas.drawRoundRect(0.0f, 0.0f, width, height, f12, f12, this.vo5p9AUA);
            canvas.restore();
        }
    }

    public static final void oZ7qYn(MY3jR mY3jR, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        mY3jR.eszJ2B0a(((Float) animatedValue).floatValue());
    }

    public static final void qLLw0g(float f10, float f11, float f12, float f13, ImageView imageView, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f14 = f10 + ((f11 - f10) * fFloatValue);
        float f15 = f12 + ((f13 - f12) * fFloatValue);
        float f16 = fFloatValue < 0.3f ? 1.0f : 1.0f - ((fFloatValue - 0.3f) * 0.8f);
        imageView.setTranslationX(f14 - (ivfTYNl / 2.0f));
        imageView.setTranslationY(f15 - (zDWsfFRp / 2.0f));
        imageView.setScaleX(f16);
        imageView.setScaleY(f16);
        imageView.setAlpha(1.0f - (fFloatValue * 0.3f));
    }

    public static final void rjljd6i(ImageView imageView, MY3jR mY3jR, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i10 = zDWsfFRp;
        imageView.setTranslationY(i10 * fFloatValue);
        mY3jR.setTranslationY(fFloatValue * i10);
    }

    public final void dUI84(Context context, String imageUrl, RectF cardBounds) {
        int i10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(cardBounds, "cardBounds");
        Activity activityOsx7Pl0E = osx7Pl0E(context);
        if (activityOsx7Pl0E == null) {
            return;
        }
        p687wi.MY3jR mY3jR = p687wi.MY3jR.eszJ2B0a;
        if (mY3jR.aXYSYCVY() == null) {
            mY3jR.ivfTYNl(Lx1jI.qTUhfZ(activityOsx7Pl0E) - osx7Pl0E, dUI84);
        }
        Pair pairAXYSYCVY = mY3jR.aXYSYCVY();
        Lx1jI.qTUhfZ(activityOsx7Pl0E);
        Objects.toString(pairAXYSYCVY);
        Pair pairAXYSYCVY2 = mY3jR.aXYSYCVY();
        if (pairAXYSYCVY2 == null) {
            return;
        }
        View decorView = activityOsx7Pl0E.getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroupOverlay overlay = ((ViewGroup) decorView).getOverlay();
        int i11 = eLbhX59K;
        if (i11 <= 0 || (i10 = aXYSYCVY) <= 0) {
            return;
        }
        float fCenterX = cardBounds.centerX();
        int i12 = ivfTYNl;
        float f10 = cardBounds.top;
        int i13 = zDWsfFRp;
        float f11 = f10 - i13;
        FrameLayout frameLayout = new FrameLayout(activityOsx7Pl0E);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(i12, i13));
        frameLayout.setTranslationX(fCenterX - (i12 / 2));
        frameLayout.setTranslationY(f11);
        final ImageView imageView = new ImageView(activityOsx7Pl0E);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i10);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setRotation(-13.0f);
        final MY3jR mY3jR2 = new MY3jR(activityOsx7Pl0E);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i11, i10);
        layoutParams2.gravity = 17;
        mY3jR2.setLayoutParams(layoutParams2);
        mY3jR2.setRotation(-13.0f);
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(activityOsx7Pl0E), imageUrl, null, 2, null), imageView, null, 2, null);
        frameLayout.addView(imageView);
        frameLayout.addView(mY3jR2);
        overlay.add(frameLayout);
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
        frameLayout.layout(0, 0, i12, i13);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-1.5f, 1.5f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wi.AAnYcst
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                N1vNRFSd.oZ7qYn(mY3jR2, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.33f);
        valueAnimatorOfFloat2.setDuration(1000L);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wi.RFQ3AA8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                N1vNRFSd.rjljd6i(imageView, mY3jR2, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        valueAnimatorOfFloat2.addListener(new AAnYcst(f11, overlay, frameLayout, imageView, cardBounds, pairAXYSYCVY2));
        valueAnimatorOfFloat2.start();
    }

    public final Activity osx7Pl0E(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public final void zPJpxWz(ViewGroupOverlay viewGroupOverlay, final ImageView imageView, final float f10, final float f11, final float f12, final float f13) {
        imageView.setTranslationX(f10 - (ivfTYNl / 2.0f));
        imageView.setTranslationY(f11 - (zDWsfFRp / 2.0f));
        viewGroupOverlay.add(imageView);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(650L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wi.LNd998w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                N1vNRFSd.qLLw0g(f10, f12, f11, f13, imageView, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new RFQ3AA8(viewGroupOverlay, imageView));
        valueAnimatorOfFloat.start();
        p687wi.MY3jR.eszJ2B0a.eLbhX59K();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Animator.AnimatorListener {
        public final /* synthetic */ ViewGroupOverlay aXYSYCVY;
        public final /* synthetic */ FrameLayout eLbhX59K;
        public final /* synthetic */ float eszJ2B0a;
        public final /* synthetic */ RectF ivfTYNl;
        public final /* synthetic */ Pair osx7Pl0E;
        public final /* synthetic */ ImageView zDWsfFRp;

        public AAnYcst(float f10, ViewGroupOverlay viewGroupOverlay, FrameLayout frameLayout, ImageView imageView, RectF rectF, Pair pair) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = viewGroupOverlay;
            this.eLbhX59K = frameLayout;
            this.zDWsfFRp = imageView;
            this.ivfTYNl = rectF;
            this.osx7Pl0E = pair;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            float f10 = this.eszJ2B0a + (N1vNRFSd.zDWsfFRp * 0.33f) + (N1vNRFSd.zDWsfFRp / 2.0f);
            this.aXYSYCVY.remove(this.eLbhX59K);
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            Intrinsics.checkNotNull(this.aXYSYCVY);
            n1vNRFSd.zPJpxWz(this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl.centerX(), f10, ((Number) this.osx7Pl0E.getFirst()).floatValue(), ((Number) this.osx7Pl0E.getSecond()).floatValue());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Animator.AnimatorListener {
        public final /* synthetic */ ImageView aXYSYCVY;
        public final /* synthetic */ ViewGroupOverlay eszJ2B0a;

        public RFQ3AA8(ViewGroupOverlay viewGroupOverlay, ImageView imageView) {
            this.eszJ2B0a = viewGroupOverlay;
            this.aXYSYCVY = imageView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.remove(this.aXYSYCVY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
