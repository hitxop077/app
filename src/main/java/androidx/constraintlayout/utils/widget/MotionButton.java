package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionButton extends AppCompatButton {
    public Path fdmP9GD;
    public RectF pz7TsV;
    public ViewOutlineProvider vskcqLTQ;
    public float xINpNt2d;
    public float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ViewOutlineProvider {
        public AAnYcst() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.xINpNt2d);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = MotionButton.this.getWidth();
            int height = MotionButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionButton.this.zYD7SXW6) / 2.0f);
        }
    }

    public MotionButton(Context context) {
        super(context);
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = Float.NaN;
        eLbhX59K(context, null);
    }

    private void eLbhX59K(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == XbU7b.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.xINpNt2d;
    }

    public float getRoundPercent() {
        return this.zYD7SXW6;
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.xINpNt2d = f10;
            float f11 = this.zYD7SXW6;
            this.zYD7SXW6 = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.xINpNt2d != f10;
        this.xINpNt2d = f10;
        if (f10 != 0.0f) {
            if (this.fdmP9GD == null) {
                this.fdmP9GD = new Path();
            }
            if (this.pz7TsV == null) {
                this.pz7TsV = new RectF();
            }
            if (this.vskcqLTQ == null) {
                AAnYcst aAnYcst = new AAnYcst();
                this.vskcqLTQ = aAnYcst;
                setOutlineProvider(aAnYcst);
            }
            setClipToOutline(true);
            this.pz7TsV.set(0.0f, 0.0f, getWidth(), getHeight());
            this.fdmP9GD.reset();
            Path path = this.fdmP9GD;
            RectF rectF = this.pz7TsV;
            float f12 = this.xINpNt2d;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.zYD7SXW6 != f10;
        this.zYD7SXW6 = f10;
        if (f10 != 0.0f) {
            if (this.fdmP9GD == null) {
                this.fdmP9GD = new Path();
            }
            if (this.pz7TsV == null) {
                this.pz7TsV = new RectF();
            }
            if (this.vskcqLTQ == null) {
                MY3jR mY3jR = new MY3jR();
                this.vskcqLTQ = mY3jR;
                setOutlineProvider(mY3jR);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.zYD7SXW6) / 2.0f;
            this.pz7TsV.set(0.0f, 0.0f, width, height);
            this.fdmP9GD.reset();
            this.fdmP9GD.addRoundRect(this.pz7TsV, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = Float.NaN;
        eLbhX59K(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = Float.NaN;
        eLbhX59K(context, attributeSet);
    }
}
