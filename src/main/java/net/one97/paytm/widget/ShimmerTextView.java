package net.one97.paytm.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.text.Layout;
import android.util.AttributeSet;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u000fJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\nH\u0014¢\u0006\u0004\b\"\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010,R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lnet/one97/paytm/widget/ShimmerTextView;", "Lnet/one97/paytm/widget/AccurateWidthTextView;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "yxejkub", "()V", "color", "setTextColor", "(I)V", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "gradientX", "setGradientX", "(F)V", "getGradientX", "()F", "primaryColor", "setPrimaryColor", "reflectionColor", "setReflectionColor", "uYRSwDm", "onDetachedFromWindow", "vo5p9AUA", "Landroid/content/Context;", "getC", "()Landroid/content/Context;", "gmzPK", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "zYD7SXW6", "I", "repeatCount", "", "xINpNt2d", "J", "duration", "fdmP9GD", "startDelay", "vskcqLTQ", "pz7TsV", "", "dNE3s", "Z", "isCancelled", "i2VlO", "isShimmering", "zigsCJW", "F", "Landroid/animation/ObjectAnimator;", "ca3iT", "Landroid/animation/ObjectAnimator;", "animator", "Landroid/graphics/LinearGradient;", "bBHqyf", "Landroid/graphics/LinearGradient;", "linearGradient", "Landroid/graphics/Matrix;", "xnFvJEz", "Landroid/graphics/Matrix;", "linearGradientMatrix", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShimmerTextView extends AccurateWidthTextView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LinearGradient linearGradient;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ObjectAnimator animator;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isCancelled;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public long startDelay;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AttributeSet attrs;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isShimmering;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int primaryColor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Context c;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int reflectionColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public long duration;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Matrix linearGradientMatrix;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int repeatCount;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float gradientX;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JmXmcSi.values().length];
            try {
                iArr[JmXmcSi.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JmXmcSi.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context c10) {
        this(c10, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    public static final Unit mTWLV(ShimmerTextView shimmerTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(ShimmerTextView shimmerTextView, Canvas it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        super.onDraw(it2);
        return Unit.INSTANCE;
    }

    private final void yxejkub() {
        AttributeSet attributeSet = this.attrs;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.c.obtainStyledAttributes(attributeSet, R.styleable.ShimmerTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                try {
                    this.reflectionColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ShimmerTextView_reflectionColor, -1);
                } catch (Exception e10) {
                    if (e10.getMessage() == null) {
                        e10.getLocalizedMessage();
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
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
        uYRSwDm();
    }

    public final void setGradientX(float gradientX) {
        this.gradientX = gradientX;
        invalidate();
    }

    public final void setPrimaryColor(int primaryColor) {
        this.primaryColor = primaryColor;
    }

    public final void setReflectionColor(int reflectionColor) {
        this.reflectionColor = reflectionColor;
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        setPrimaryColor(getCurrentTextColor());
    }

    public final void uYRSwDm() {
        this.isCancelled = true;
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.cancel();
            this.animator = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context c10, AttributeSet attributeSet) {
        this(c10, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    @Override // net.one97.paytm.widget.AccurateWidthTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, tqdchUKWAvwgVj.yKuKxk);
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
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            super.onDraw(canvas);
            return;
        }
        Layout layout = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        JmXmcSi jmXmcSiEszJ2B0a = RFQ3AA8.eszJ2B0a(layout);
        if (jmXmcSiEszJ2B0a == JmXmcSi.MIXED) {
            super.onDraw(canvas);
            return;
        }
        int width = getLayout().getWidth();
        Layout layout2 = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
        int iCeil = (int) Math.ceil(getMaxLineWidth(layout2));
        if (width == iCeil) {
            super.onDraw(canvas);
            return;
        }
        int i10 = MY3jR.eszJ2B0a[jmXmcSiEszJ2B0a.ordinal()];
        if (i10 == 1) {
            rjljd6i(canvas, (width - iCeil) * (-1), new Function1() { // from class: net.one97.paytm.widget.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShimmerTextView.mTWLV(this.njNibPNp, (Canvas) obj);
                }
            });
        } else if (i10 != 2) {
            super.onDraw(canvas);
        } else {
            rjljd6i(canvas, ((width - iCeil) * (-1)) / 2, new Function1() { // from class: net.one97.paytm.widget.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShimmerTextView.rJCQt16(this.njNibPNp, (Canvas) obj);
                }
            });
        }
    }

    public /* synthetic */ ShimmerTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(colors);
        setPrimaryColor(getCurrentTextColor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerTextView(Context c10, AttributeSet attributeSet, int i10) {
        super(c10, attributeSet, i10);
        Intrinsics.checkNotNullParameter(c10, "c");
        this.c = c10;
        this.attrs = attributeSet;
        this.repeatCount = -1;
        this.duration = 1000L;
        this.startDelay = 0L;
        this.reflectionColor = -1;
        yxejkub();
    }
}
