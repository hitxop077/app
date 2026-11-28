package p274it.sephiroth.android.library.imagezoom;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ImageViewTouch extends ImageViewTouchBase {
    public GestureDetector c7YX1WU9;
    public int egwiL;
    public GestureDetector.OnGestureListener hPPIn;
    public float jac3rpKK;
    public ScaleGestureDetector lxTJQA;
    public boolean rNBr2J6;
    public ScaleGestureDetector.OnScaleGestureListener tEbMphw;
    public boolean tsE7SX;
    public int unpHX;
    public boolean vzUOf;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public boolean eszJ2B0a = false;

        public LNd998w() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan() - scaleGestureDetector.getPreviousSpan();
            float scale = ImageViewTouch.this.getScale() * scaleGestureDetector.getScaleFactor();
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.tsE7SX) {
                boolean z10 = this.eszJ2B0a;
                if (z10 && currentSpan != 0.0f) {
                    imageViewTouch.vskcqLTQ = true;
                    ImageViewTouch.this.nyeBEo(Math.min(imageViewTouch.getMaxScale(), Math.max(scale, ImageViewTouch.this.getMinScale() - 0.1f)), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                    ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                    imageViewTouch2.egwiL = 1;
                    imageViewTouch2.invalidate();
                    return true;
                }
                if (!z10) {
                    this.eszJ2B0a = true;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GestureDetector.SimpleOnGestureListener {
        public MY3jR() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean z10 = ImageViewTouch.this.vzUOf;
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.vzUOf) {
                imageViewTouch.vskcqLTQ = true;
                float scale = imageViewTouch.getScale();
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                ImageViewTouch.this.wtGiK9b(Math.min(ImageViewTouch.this.getMaxScale(), Math.max(imageViewTouch2.fk0tr(scale, imageViewTouch2.getMaxScale()), ImageViewTouch.this.getMinScale())), motionEvent.getX(), motionEvent.getY(), 200.0f);
                ImageViewTouch.this.invalidate();
            }
            ImageViewTouch.gA0EO(ImageViewTouch.this);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return ImageViewTouch.this.z3luKc(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (ImageViewTouch.this.rNBr2J6 && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.lxTJQA.isInProgress() && ImageViewTouch.this.getScale() != 1.0f) {
                return ImageViewTouch.this.egsKh(motionEvent, motionEvent2, f10, f11);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (!ImageViewTouch.this.isLongClickable() || ImageViewTouch.this.lxTJQA.isInProgress()) {
                return;
            }
            ImageViewTouch.this.setPressed(true);
            ImageViewTouch.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (ImageViewTouch.this.rNBr2J6 && motionEvent != null && motionEvent2 != null && motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1 && !ImageViewTouch.this.lxTJQA.isInProgress()) {
                return ImageViewTouch.this.ceTXybVl(motionEvent, motionEvent2, f10, f11);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            ImageViewTouch.jdF33N(ImageViewTouch.this);
            return ImageViewTouch.this.d3penA(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return ImageViewTouch.this.f4bPf(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public ImageViewTouch(Context context) {
        super(context);
        this.vzUOf = true;
        this.tsE7SX = true;
        this.rNBr2J6 = true;
    }

    public static /* synthetic */ AAnYcst gA0EO(ImageViewTouch imageViewTouch) {
        imageViewTouch.getClass();
        return null;
    }

    public static /* synthetic */ RFQ3AA8 jdF33N(ImageViewTouch imageViewTouch) {
        imageViewTouch.getClass();
        return null;
    }

    public boolean ceTXybVl(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (getScale() == 1.0f) {
            return false;
        }
        this.vskcqLTQ = true;
        sMxPLer(-f10, -f11);
        invalidate();
        return true;
    }

    public boolean d3penA(MotionEvent motionEvent) {
        return true;
    }

    public boolean egsKh(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = motionEvent2.getX() - motionEvent.getX();
        float y10 = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(f10) <= 800.0f && Math.abs(f11) <= 800.0f) {
            return false;
        }
        this.vskcqLTQ = true;
        c1pvtY(x10 / 2.0f, y10 / 2.0f, 300.0d);
        invalidate();
        return true;
    }

    @Override // p274it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    public void eszJ2B0a(Drawable drawable, Matrix matrix, float f10, float f11) {
        super.eszJ2B0a(drawable, matrix, f10, f11);
        this.jac3rpKK = getMaxScale() / 3.0f;
    }

    public boolean f4bPf(MotionEvent motionEvent) {
        return true;
    }

    public float fk0tr(float f10, float f11) {
        if (this.egwiL != 1) {
            this.egwiL = 1;
            return 1.0f;
        }
        float f12 = this.jac3rpKK;
        if ((2.0f * f12) + f10 <= f11) {
            return f10 + f12;
        }
        this.egwiL = -1;
        return f11;
    }

    public boolean getDoubleTapEnabled() {
        return this.vzUOf;
    }

    public GestureDetector.OnGestureListener getGestureListener() {
        return new MY3jR();
    }

    public ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new LNd998w();
    }

    public boolean myMyVU(MotionEvent motionEvent) {
        if (getScale() >= getMinScale()) {
            return true;
        }
        eTQUrp(getMinScale(), 50.0f);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.lxTJQA.onTouchEvent(motionEvent);
        if (!this.lxTJQA.isInProgress()) {
            this.c7YX1WU9.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getAction() & 255) != 1) {
            return true;
        }
        return myMyVU(motionEvent);
    }

    @Override // p274it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    public void rtsRj(float f10) {
        if (f10 < getMinScale()) {
            eTQUrp(getMinScale(), 50.0f);
        }
    }

    public void setDoubleTapEnabled(boolean z10) {
        this.vzUOf = z10;
    }

    public void setScaleEnabled(boolean z10) {
        this.tsE7SX = z10;
    }

    public void setScrollEnabled(boolean z10) {
        this.rNBr2J6 = z10;
    }

    @Override // p274it.sephiroth.android.library.imagezoom.ImageViewTouchBase
    public void uYRSwDm(Context context, AttributeSet attributeSet, int i10) {
        super.uYRSwDm(context, attributeSet, i10);
        this.unpHX = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.hPPIn = getGestureListener();
        this.tEbMphw = getScaleListener();
        this.lxTJQA = new ScaleGestureDetector(getContext(), this.tEbMphw);
        this.c7YX1WU9 = new GestureDetector(getContext(), this.hPPIn, null, true);
        this.egwiL = 1;
    }

    public boolean z3luKc(MotionEvent motionEvent) {
        return true;
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vzUOf = true;
        this.tsE7SX = true;
        this.rNBr2J6 = true;
    }

    public void setDoubleTapListener(AAnYcst aAnYcst) {
    }

    public void setSingleTapListener(RFQ3AA8 rfq3aa8) {
    }
}
