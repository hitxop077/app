package com.paytmbank.ppssdk.widget;

import M8.A1EmNsWL;
import M8.ZIAa4n;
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
import com.paytmbank.ppssdk.widget.BankPPSShimmerTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\rJ\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSShimmerTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "setTextColor", "(I)V", "Landroid/content/res/ColorStateList;", "colors", "(Landroid/content/res/ColorStateList;)V", "", "gradientX", "setGradientX", "(F)V", "getGradientX", "()F", "primaryColor", "setPrimaryColor", "reflectionColor", "setReflectionColor", "njNibPNp", "Landroid/content/Context;", "getC", "()Landroid/content/Context;", "vo5p9AUA", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSShimmerTextView extends AppCompatTextView {
    public final Matrix ca3iT;
    public float dNE3s;
    public int fdmP9GD;
    public final int gmzPK;
    public ObjectAnimator i2VlO;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context c;
    public boolean pz7TsV;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AttributeSet attrs;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public final long zYD7SXW6;
    public LinearGradient zigsCJW;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSShimmerTextView(Context c10) {
        this(c10, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    public static final void oZ7qYn(BankPPSShimmerTextView bankPPSShimmerTextView) {
        if (bankPPSShimmerTextView.vskcqLTQ) {
            return;
        }
        float f10 = -bankPPSShimmerTextView.getWidth();
        int i10 = bankPPSShimmerTextView.fdmP9GD;
        bankPPSShimmerTextView.zigsCJW = new LinearGradient(f10, 0.0f, 0.0f, 0.0f, new int[]{i10, bankPPSShimmerTextView.xINpNt2d, i10}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        bankPPSShimmerTextView.getPaint().setShader(bankPPSShimmerTextView.zigsCJW);
        bankPPSShimmerTextView.pz7TsV = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bankPPSShimmerTextView, "gradientX", 0.0f, bankPPSShimmerTextView.getWidth());
        bankPPSShimmerTextView.i2VlO = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(bankPPSShimmerTextView.gmzPK);
        }
        ObjectAnimator objectAnimator = bankPPSShimmerTextView.i2VlO;
        if (objectAnimator != null) {
            objectAnimator.setDuration(bankPPSShimmerTextView.zYD7SXW6);
        }
        ObjectAnimator objectAnimator2 = bankPPSShimmerTextView.i2VlO;
        if (objectAnimator2 != null) {
            objectAnimator2.setStartDelay(0L);
        }
        ObjectAnimator objectAnimator3 = bankPPSShimmerTextView.i2VlO;
        if (objectAnimator3 != null) {
            objectAnimator3.addListener(new ZIAa4n(bankPPSShimmerTextView));
        }
        ObjectAnimator objectAnimator4 = bankPPSShimmerTextView.i2VlO;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    public final void dUI84() {
        this.vskcqLTQ = true;
        ObjectAnimator objectAnimator = this.i2VlO;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.i2VlO = null;
        }
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final Context getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getGradientX, reason: from getter */
    public final float getDNE3s() {
        return this.dNE3s;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dUI84();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Matrix matrix = null;
        if (this.pz7TsV) {
            if (getPaint().getShader() == null) {
                getPaint().setShader(this.zigsCJW);
            }
            Matrix matrix2 = this.ca3iT;
            if (matrix2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearGradientMatrix");
                matrix2 = null;
            }
            matrix2.setTranslate(2 * this.dNE3s, 0.0f);
            LinearGradient linearGradient = this.zigsCJW;
            if (linearGradient != null) {
                Matrix matrix3 = this.ca3iT;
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

    public final void rjljd6i() {
        ObjectAnimator objectAnimator = this.i2VlO;
        if (objectAnimator != null ? objectAnimator.isRunning() : false) {
            return;
        }
        this.vskcqLTQ = false;
        post(new Runnable() { // from class: R8.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                BankPPSShimmerTextView.oZ7qYn(this.njNibPNp);
            }
        });
    }

    public final void setGradientX(float gradientX) {
        this.dNE3s = gradientX;
        invalidate();
    }

    public final void setPrimaryColor(int primaryColor) {
        this.fdmP9GD = primaryColor;
    }

    public final void setReflectionColor(int reflectionColor) {
        this.xINpNt2d = reflectionColor;
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        setPrimaryColor(getCurrentTextColor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSShimmerTextView(Context c10, AttributeSet attributeSet) {
        this(c10, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(c10, "c");
    }

    public /* synthetic */ BankPPSShimmerTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(colors);
        setPrimaryColor(getCurrentTextColor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSShimmerTextView(Context c10, AttributeSet attributeSet, int i10) {
        super(c10, attributeSet, i10);
        Intrinsics.checkNotNullParameter(c10, "c");
        this.c = c10;
        this.attrs = attributeSet;
        this.gmzPK = -1;
        this.zYD7SXW6 = 1000L;
        this.xINpNt2d = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = c10.obtainStyledAttributes(attributeSet, A1EmNsWL.BankPPSShimmerTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                try {
                    this.xINpNt2d = typedArrayObtainStyledAttributes.getColor(A1EmNsWL.BankPPSShimmerTextView_bankPPSreflectionColor, -1);
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Exception e10) {
                    e10.printStackTrace();
                    typedArrayObtainStyledAttributes.recycle();
                }
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.ca3iT = new Matrix();
        setPrimaryColor(getCurrentTextColor());
    }
}
