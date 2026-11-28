package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.XbU7b;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Carousel extends MotionHelper {
    public int aunfN;
    public int c7YX1WU9;
    public int cOkM2;
    public float egwiL;
    public int gzG2nSGx;
    public int hPPIn;
    public int jac3rpKK;
    public int kEFka3;
    public int lw3QOa;
    public float lxTJQA;
    public int nhkrxQ;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public int tEbMphw;
    public Runnable tsE7SX;
    public int unpHX;
    public int vzUOf;
    public final ArrayList xnFvJEz;
    public MotionLayout ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.ytgMq.setProgress(0.0f);
            Carousel.this.ceTXybVl();
            Carousel.z3luKc(Carousel.this);
            int unused = Carousel.this.sRtu3PUY;
            throw null;
        }
    }

    public Carousel(Context context) {
        super(context);
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.lw3QOa = -1;
        this.qLTwSRg = false;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        this.gzG2nSGx = -1;
        this.aunfN = -1;
        this.lxTJQA = 0.9f;
        this.c7YX1WU9 = 0;
        this.unpHX = 4;
        this.jac3rpKK = 1;
        this.egwiL = 2.0f;
        this.hPPIn = -1;
        this.tEbMphw = 200;
        this.vzUOf = -1;
        this.tsE7SX = new MY3jR();
    }

    public static /* synthetic */ AAnYcst z3luKc(Carousel carousel) {
        carousel.getClass();
        return null;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.Lx1jI
    public void aXYSYCVY(MotionLayout motionLayout, int i10) {
        int i11 = this.sRtu3PUY;
        this.cOkM2 = i11;
        if (i10 == this.aunfN) {
            this.sRtu3PUY = i11 + 1;
        } else if (i10 == this.gzG2nSGx) {
            this.sRtu3PUY = i11 - 1;
        }
        if (!this.qLTwSRg) {
            throw null;
        }
        throw null;
    }

    public final void egsKh(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.Carousel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.Carousel_carousel_firstView) {
                    this.lw3QOa = typedArrayObtainStyledAttributes.getResourceId(index, this.lw3QOa);
                } else if (index == XbU7b.Carousel_carousel_backwardTransition) {
                    this.kEFka3 = typedArrayObtainStyledAttributes.getResourceId(index, this.kEFka3);
                } else if (index == XbU7b.Carousel_carousel_forwardTransition) {
                    this.nhkrxQ = typedArrayObtainStyledAttributes.getResourceId(index, this.nhkrxQ);
                } else if (index == XbU7b.Carousel_carousel_emptyViewsBehavior) {
                    this.unpHX = typedArrayObtainStyledAttributes.getInt(index, this.unpHX);
                } else if (index == XbU7b.Carousel_carousel_previousState) {
                    this.gzG2nSGx = typedArrayObtainStyledAttributes.getResourceId(index, this.gzG2nSGx);
                } else if (index == XbU7b.Carousel_carousel_nextState) {
                    this.aunfN = typedArrayObtainStyledAttributes.getResourceId(index, this.aunfN);
                } else if (index == XbU7b.Carousel_carousel_touchUp_dampeningFactor) {
                    this.lxTJQA = typedArrayObtainStyledAttributes.getFloat(index, this.lxTJQA);
                } else if (index == XbU7b.Carousel_carousel_touchUpMode) {
                    this.jac3rpKK = typedArrayObtainStyledAttributes.getInt(index, this.jac3rpKK);
                } else if (index == XbU7b.Carousel_carousel_touchUp_velocityThreshold) {
                    this.egwiL = typedArrayObtainStyledAttributes.getFloat(index, this.egwiL);
                } else if (index == XbU7b.Carousel_carousel_infinite) {
                    this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(index, this.qLTwSRg);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.Lx1jI
    public void eszJ2B0a(MotionLayout motionLayout, int i10, int i11, float f10) {
        this.vzUOf = i10;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.sRtu3PUY;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                int i11 = this.njNibPNp[i10];
                View viewById = motionLayout.getViewById(i11);
                if (this.lw3QOa == i11) {
                    this.c7YX1WU9 = i10;
                }
                this.xnFvJEz.add(viewById);
            }
            this.ytgMq = motionLayout;
            if (this.jac3rpKK == 2) {
                androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcstBzHsCEa = motionLayout.bzHsCEa(this.nhkrxQ);
                if (aAnYcstBzHsCEa != null) {
                    aAnYcstBzHsCEa.z3luKc(5);
                }
                androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcstBzHsCEa2 = this.ytgMq.bzHsCEa(this.kEFka3);
                if (aAnYcstBzHsCEa2 != null) {
                    aAnYcstBzHsCEa2.z3luKc(5);
                }
            }
            ceTXybVl();
        }
    }

    public final void ceTXybVl() {
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.lw3QOa = -1;
        this.qLTwSRg = false;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        this.gzG2nSGx = -1;
        this.aunfN = -1;
        this.lxTJQA = 0.9f;
        this.c7YX1WU9 = 0;
        this.unpHX = 4;
        this.jac3rpKK = 1;
        this.egwiL = 2.0f;
        this.hPPIn = -1;
        this.tEbMphw = 200;
        this.vzUOf = -1;
        this.tsE7SX = new MY3jR();
        egsKh(context, attributeSet);
    }

    public void setAdapter(AAnYcst aAnYcst) {
    }

    public Carousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.lw3QOa = -1;
        this.qLTwSRg = false;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        this.gzG2nSGx = -1;
        this.aunfN = -1;
        this.lxTJQA = 0.9f;
        this.c7YX1WU9 = 0;
        this.unpHX = 4;
        this.jac3rpKK = 1;
        this.egwiL = 2.0f;
        this.hPPIn = -1;
        this.tEbMphw = 200;
        this.vzUOf = -1;
        this.tsE7SX = new MY3jR();
        egsKh(context, attributeSet);
    }
}
