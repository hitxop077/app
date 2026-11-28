package net.one97.paytm.postpaymentsdk.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\fJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0012J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0012J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\fJ\u000f\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010=R\u0016\u0010C\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010=R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/PostPaymentShimmerTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "qLLw0g", "()V", "", "q1ORKN", "()Z", "color", "setTextColor", "(I)V", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "uTIfLNK0", "()I", "yxejkub", "", "gradientX", "setGradientX", "(F)V", "getGradientX", "()F", "primaryColor", "setPrimaryColor", "reflectionColor", "setReflectionColor", "zPJpxWz", "onDetachedFromWindow", "uYRSwDm", "njNibPNp", "Landroid/content/Context;", "getC", "()Landroid/content/Context;", "vo5p9AUA", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "gmzPK", "I", "repeatCount", "", "zYD7SXW6", "J", "duration", "xINpNt2d", "startDelay", "fdmP9GD", "vskcqLTQ", "Z", "useCustomReflectionColor", "pz7TsV", "dNE3s", "isCancelled", "i2VlO", "isShimmering", "zigsCJW", "F", "Landroid/animation/ObjectAnimator;", "ca3iT", "Landroid/animation/ObjectAnimator;", "animator", "Landroid/graphics/LinearGradient;", "bBHqyf", "Landroid/graphics/LinearGradient;", "linearGradient", "Landroid/graphics/Matrix;", "xnFvJEz", "Landroid/graphics/Matrix;", "linearGradientMatrix", "cOkM2", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentShimmerTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LinearGradient linearGradient;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ObjectAnimator animator;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isCancelled;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int reflectionColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int repeatCount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isShimmering;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context c;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int primaryColor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean useCustomReflectionColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public long startDelay;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Matrix linearGradientMatrix;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public long duration;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float gradientX;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Animator.AnimatorListener {
        public AAnYcst() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            PostPaymentShimmerTextView.this.isShimmering = false;
            PostPaymentShimmerTextView.this.postInvalidateOnAnimation();
            PostPaymentShimmerTextView.this.animator = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PostPaymentShimmerTextView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a(int i10) {
            return (((((double) ((i10 >> 16) & 255)) * 0.299d) + (((double) ((i10 >> 8) & 255)) * 0.587d)) + (((double) (i10 & 255)) * 0.114d)) / 255.0d > 0.5d ? -9737365 : -1;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShimmerTextView(Context c10) {
        this(c10, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    public static final void mTWLV(PostPaymentShimmerTextView postPaymentShimmerTextView) {
        if (postPaymentShimmerTextView.isCancelled) {
            return;
        }
        postPaymentShimmerTextView.uYRSwDm();
        postPaymentShimmerTextView.isShimmering = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(postPaymentShimmerTextView, "gradientX", 0.0f, postPaymentShimmerTextView.getWidth());
        postPaymentShimmerTextView.animator = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(postPaymentShimmerTextView.repeatCount);
        }
        ObjectAnimator objectAnimator = postPaymentShimmerTextView.animator;
        if (objectAnimator != null) {
            objectAnimator.setDuration(postPaymentShimmerTextView.duration);
        }
        ObjectAnimator objectAnimator2 = postPaymentShimmerTextView.animator;
        if (objectAnimator2 != null) {
            objectAnimator2.setStartDelay(postPaymentShimmerTextView.startDelay);
        }
        ObjectAnimator objectAnimator3 = postPaymentShimmerTextView.animator;
        if (objectAnimator3 != null) {
            objectAnimator3.addListener(postPaymentShimmerTextView.new AAnYcst());
        }
        ObjectAnimator objectAnimator4 = postPaymentShimmerTextView.animator;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    private final boolean q1ORKN() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            return objectAnimator.isRunning();
        }
        return false;
    }

    private final void qLLw0g() {
        AttributeSet attributeSet = this.attrs;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.c.obtainStyledAttributes(attributeSet, Sk.JQAVH.ShimmerTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                int i10 = Sk.JQAVH.ShimmerTextView_reflectionColor;
                if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                    this.reflectionColor = typedArrayObtainStyledAttributes.getColor(i10, -1);
                    this.useCustomReflectionColor = true;
                }
            } catch (Exception unused) {
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.linearGradientMatrix = new Matrix();
        setPrimaryColor(getCurrentTextColor());
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final Context getC() {
        return this.c;
    }

    public final float getGradientX() {
        return this.gradientX;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zPJpxWz();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Matrix matrix = null;
        if (this.isShimmering) {
            if (getPaint().getShader() == null) {
                getPaint().setShader(this.linearGradient);
            }
            Matrix matrix2 = this.linearGradientMatrix;
            if (matrix2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearGradientMatrix");
                matrix2 = null;
            }
            matrix2.setTranslate(2 * this.gradientX, 0.0f);
            LinearGradient linearGradient = this.linearGradient;
            if (linearGradient != null) {
                Matrix matrix3 = this.linearGradientMatrix;
                if (matrix3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearGradientMatrix");
                } else {
                    matrix = matrix3;
                }
                linearGradient.setLocalMatrix(matrix);
            }
        } else {
            getPaint().setShader(null);
        }
        super.onDraw(canvas);
    }

    public final void setGradientX(float gradientX) {
        this.gradientX = gradientX;
        invalidate();
    }

    public final void setPrimaryColor(int primaryColor) {
        this.primaryColor = primaryColor;
        if (this.isShimmering) {
            uYRSwDm();
        }
    }

    public final void setReflectionColor(int reflectionColor) {
        this.reflectionColor = reflectionColor;
        this.useCustomReflectionColor = true;
        if (this.isShimmering) {
            uYRSwDm();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        setPrimaryColor(getCurrentTextColor());
    }

    public final int uTIfLNK0() {
        return this.useCustomReflectionColor ? this.reflectionColor : INSTANCE.eszJ2B0a(this.primaryColor);
    }

    public final void uYRSwDm() {
        int iUTIfLNK0 = uTIfLNK0();
        float f10 = -getWidth();
        int i10 = this.primaryColor;
        this.linearGradient = new LinearGradient(f10, 0.0f, 0.0f, 0.0f, new int[]{i10, iUTIfLNK0, i10}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        getPaint().setShader(this.linearGradient);
    }

    public final void yxejkub() {
        if (q1ORKN()) {
            return;
        }
        this.isCancelled = false;
        post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.MHwrO
            @Override // java.lang.Runnable
            public final void run() {
                PostPaymentShimmerTextView.mTWLV(this.njNibPNp);
            }
        });
    }

    public final void zPJpxWz() {
        this.isCancelled = true;
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.animator = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShimmerTextView(Context c10, AttributeSet attributeSet) {
        this(c10, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    public /* synthetic */ PostPaymentShimmerTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(colors);
        setPrimaryColor(getCurrentTextColor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPaymentShimmerTextView(Context c10, AttributeSet attributeSet, int i10) {
        super(c10, attributeSet, i10);
        Intrinsics.checkNotNullParameter(c10, "c");
        this.c = c10;
        this.attrs = attributeSet;
        this.repeatCount = -1;
        this.duration = 1000L;
        this.startDelay = 0L;
        this.reflectionColor = -1;
        qLLw0g();
    }
}
