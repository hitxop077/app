package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionTelltales extends MockView {
    public MotionLayout bBHqyf;
    public Matrix cOkM2;
    public Paint ca3iT;
    public float lw3QOa;
    public int sRtu3PUY;
    public float[] xnFvJEz;
    public int ytgMq;

    public MotionTelltales(Context context) {
        super(context);
        this.ca3iT = new Paint();
        this.xnFvJEz = new float[2];
        this.cOkM2 = new Matrix();
        this.sRtu3PUY = 0;
        this.ytgMq = -65281;
        this.lw3QOa = 0.25f;
        eszJ2B0a(context, null);
    }

    public final void eszJ2B0a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.MotionTelltales_telltales_tailColor) {
                    this.ytgMq = typedArrayObtainStyledAttributes.getColor(index, this.ytgMq);
                } else if (index == XbU7b.MotionTelltales_telltales_velocityMode) {
                    this.sRtu3PUY = typedArrayObtainStyledAttributes.getInt(index, this.sRtu3PUY);
                } else if (index == XbU7b.MotionTelltales_telltales_tailScale) {
                    this.lw3QOa = typedArrayObtainStyledAttributes.getFloat(index, this.lw3QOa);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.ca3iT.setColor(this.ytgMq);
        this.ca3iT.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.cOkM2);
        if (this.bBHqyf == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.bBHqyf = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i10 = 0; i10 < 5; i10++) {
            float f10 = fArr[i10];
            for (int i11 = 0; i11 < 5; i11++) {
                float f11 = fArr[i11];
                this.bBHqyf.jNLC3lHE(this, f11, f10, this.xnFvJEz, this.sRtu3PUY);
                this.cOkM2.mapVectors(this.xnFvJEz);
                float f12 = width * f11;
                float f13 = height * f10;
                float[] fArr2 = this.xnFvJEz;
                float f14 = fArr2[0];
                float f15 = this.lw3QOa;
                float f16 = f13 - (fArr2[1] * f15);
                this.cOkM2.mapVectors(fArr2);
                canvas.drawLine(f12, f13, f12 - (f14 * f15), f16, this.ca3iT);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.fdmP9GD = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ca3iT = new Paint();
        this.xnFvJEz = new float[2];
        this.cOkM2 = new Matrix();
        this.sRtu3PUY = 0;
        this.ytgMq = -65281;
        this.lw3QOa = 0.25f;
        eszJ2B0a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.ca3iT = new Paint();
        this.xnFvJEz = new float[2];
        this.cOkM2 = new Matrix();
        this.sRtu3PUY = 0;
        this.ytgMq = -65281;
        this.lw3QOa = 0.25f;
        eszJ2B0a(context, attributeSet);
    }
}
