package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.XbU7b;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public float jAM6dcNA;
    public final MotionLayout oyaOvpOs;
    public float rtsRj;
    public static final float[][] z3luKc = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    public static final float[][] egsKh = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    public int eszJ2B0a = 0;
    public int aXYSYCVY = 0;
    public int eLbhX59K = 0;
    public int zDWsfFRp = -1;
    public int ivfTYNl = -1;
    public int osx7Pl0E = -1;
    public float dUI84 = 0.5f;
    public float oZ7qYn = 0.5f;
    public float rjljd6i = 0.5f;
    public float zPJpxWz = 0.5f;
    public int qLLw0g = -1;
    public boolean q1ORKN = false;
    public float uTIfLNK0 = 0.0f;
    public float uYRSwDm = 1.0f;
    public boolean yxejkub = false;
    public float[] mTWLV = new float[2];
    public int[] rJCQt16 = new int[2];
    public float n84TFkA9 = 4.0f;
    public float bsO5Vo = 1.2f;
    public boolean sMxPLer = true;
    public float c1pvtY = 1.0f;
    public int eImdmIyv = 0;
    public float mK94T = 10.0f;
    public float eTQUrp = 10.0f;
    public float nyeBEo = 1.0f;
    public float wtGiK9b = Float.NaN;
    public float jdF33N = Float.NaN;
    public int gA0EO = 0;
    public int fk0tr = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnTouchListener {
        public MY3jR(AAnYcst aAnYcst) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    public AAnYcst(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.oyaOvpOs = motionLayout;
        eLbhX59K(context, Xml.asAttributeSet(xmlPullParser));
    }

    public final void aXYSYCVY(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index == XbU7b.OnSwipe_touchAnchorId) {
                this.zDWsfFRp = typedArray.getResourceId(index, this.zDWsfFRp);
            } else if (index == XbU7b.OnSwipe_touchAnchorSide) {
                int i11 = typedArray.getInt(index, this.eszJ2B0a);
                this.eszJ2B0a = i11;
                float[] fArr = z3luKc[i11];
                this.oZ7qYn = fArr[0];
                this.dUI84 = fArr[1];
            } else if (index == XbU7b.OnSwipe_dragDirection) {
                int i12 = typedArray.getInt(index, this.aXYSYCVY);
                this.aXYSYCVY = i12;
                float[][] fArr2 = egsKh;
                if (i12 < fArr2.length) {
                    float[] fArr3 = fArr2[i12];
                    this.uTIfLNK0 = fArr3[0];
                    this.uYRSwDm = fArr3[1];
                } else {
                    this.uYRSwDm = Float.NaN;
                    this.uTIfLNK0 = Float.NaN;
                    this.q1ORKN = true;
                }
            } else if (index == XbU7b.OnSwipe_maxVelocity) {
                this.n84TFkA9 = typedArray.getFloat(index, this.n84TFkA9);
            } else if (index == XbU7b.OnSwipe_maxAcceleration) {
                this.bsO5Vo = typedArray.getFloat(index, this.bsO5Vo);
            } else if (index == XbU7b.OnSwipe_moveWhenScrollAtTop) {
                this.sMxPLer = typedArray.getBoolean(index, this.sMxPLer);
            } else if (index == XbU7b.OnSwipe_dragScale) {
                this.c1pvtY = typedArray.getFloat(index, this.c1pvtY);
            } else if (index == XbU7b.OnSwipe_dragThreshold) {
                this.mK94T = typedArray.getFloat(index, this.mK94T);
            } else if (index == XbU7b.OnSwipe_touchRegionId) {
                this.ivfTYNl = typedArray.getResourceId(index, this.ivfTYNl);
            } else if (index == XbU7b.OnSwipe_onTouchUp) {
                this.eLbhX59K = typedArray.getInt(index, this.eLbhX59K);
            } else if (index == XbU7b.OnSwipe_nestedScrollFlags) {
                this.eImdmIyv = typedArray.getInteger(index, 0);
            } else if (index == XbU7b.OnSwipe_limitBoundsTo) {
                this.osx7Pl0E = typedArray.getResourceId(index, 0);
            } else if (index == XbU7b.OnSwipe_rotationCenterId) {
                this.qLLw0g = typedArray.getResourceId(index, this.qLLw0g);
            } else if (index == XbU7b.OnSwipe_springDamping) {
                this.eTQUrp = typedArray.getFloat(index, this.eTQUrp);
            } else if (index == XbU7b.OnSwipe_springMass) {
                this.nyeBEo = typedArray.getFloat(index, this.nyeBEo);
            } else if (index == XbU7b.OnSwipe_springStiffness) {
                this.wtGiK9b = typedArray.getFloat(index, this.wtGiK9b);
            } else if (index == XbU7b.OnSwipe_springStopThreshold) {
                this.jdF33N = typedArray.getFloat(index, this.jdF33N);
            } else if (index == XbU7b.OnSwipe_springBoundary) {
                this.gA0EO = typedArray.getInt(index, this.gA0EO);
            } else if (index == XbU7b.OnSwipe_autoCompleteMode) {
                this.fk0tr = typedArray.getInt(index, this.fk0tr);
            }
        }
    }

    public void bsO5Vo(float f10, float f11) {
        this.yxejkub = false;
        float progress = this.oyaOvpOs.getProgress();
        this.oyaOvpOs.hOK23P5(this.zDWsfFRp, progress, this.oZ7qYn, this.dUI84, this.mTWLV);
        float f12 = this.uTIfLNK0;
        float[] fArr = this.mTWLV;
        float f13 = f12 != 0.0f ? (f10 * f12) / fArr[0] : (f11 * this.uYRSwDm) / fArr[1];
        if (!Float.isNaN(f13)) {
            progress += f13 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z10 = progress != 1.0f;
            int i10 = this.eLbhX59K;
            if ((i10 != 3) && z10) {
                this.oyaOvpOs.oFBLnx7(i10, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f13);
            }
        }
    }

    public void c1pvtY(boolean z10) {
        if (z10) {
            float[][] fArr = egsKh;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = z3luKc;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = egsKh;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = z3luKc;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = z3luKc[this.eszJ2B0a];
        this.oZ7qYn = fArr5[0];
        this.dUI84 = fArr5[1];
        int i10 = this.aXYSYCVY;
        float[][] fArr6 = egsKh;
        if (i10 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i10];
        this.uTIfLNK0 = fArr7[0];
        this.uYRSwDm = fArr7[1];
    }

    public float dUI84() {
        return this.bsO5Vo;
    }

    public void eImdmIyv(int i10) {
        this.eLbhX59K = i10;
    }

    public final void eLbhX59K(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.OnSwipe);
        aXYSYCVY(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void eTQUrp() {
        View viewFindViewById;
        int i10 = this.zDWsfFRp;
        if (i10 != -1) {
            viewFindViewById = this.oyaOvpOs.findViewById(i10);
            if (viewFindViewById == null) {
                etmafb.MY3jR.eLbhX59K(this.oyaOvpOs.getContext(), this.zDWsfFRp);
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new MY3jR(this));
            nestedScrollView.setOnScrollChangeListener(new C0569AAnYcst(this));
        }
    }

    public float eszJ2B0a(float f10, float f11) {
        return (f10 * this.uTIfLNK0) + (f11 * this.uYRSwDm);
    }

    public int ivfTYNl() {
        return this.eImdmIyv;
    }

    public boolean jAM6dcNA() {
        return this.yxejkub;
    }

    public void mK94T(float f10, float f11) {
        this.jAM6dcNA = f10;
        this.rtsRj = f11;
        this.yxejkub = false;
    }

    public RectF mTWLV(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.ivfTYNl;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public void n84TFkA9(float f10, float f11) {
        float progress = this.oyaOvpOs.getProgress();
        if (!this.yxejkub) {
            this.yxejkub = true;
            this.oyaOvpOs.setProgress(progress);
        }
        this.oyaOvpOs.hOK23P5(this.zDWsfFRp, progress, this.oZ7qYn, this.dUI84, this.mTWLV);
        float f12 = this.uTIfLNK0;
        float[] fArr = this.mTWLV;
        if (Math.abs((f12 * fArr[0]) + (this.uYRSwDm * fArr[1])) < 0.01d) {
            float[] fArr2 = this.mTWLV;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f13 = this.uTIfLNK0;
        float fMax = Math.max(Math.min(progress + (f13 != 0.0f ? (f10 * f13) / this.mTWLV[0] : (f11 * this.uYRSwDm) / this.mTWLV[1]), 1.0f), 0.0f);
        if (fMax != this.oyaOvpOs.getProgress()) {
            this.oyaOvpOs.setProgress(fMax);
        }
    }

    public float oZ7qYn() {
        return this.n84TFkA9;
    }

    public RectF osx7Pl0E(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.osx7Pl0E;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x026f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0289  */
    /* JADX WARN: Code duplicated, block: B:63:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b4  */
    public void oyaOvpOs(MotionEvent motionEvent, MotionLayout.GU39Hcg gU39Hcg, int i10, androidx.constraintlayout.motion.widget.MY3jR mY3jR) {
        float left;
        float f10;
        int top;
        int bottom;
        int i11;
        float degrees;
        float f11;
        int i12;
        float f12;
        gU39Hcg.aXYSYCVY(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jAM6dcNA = motionEvent.getRawX();
            this.rtsRj = motionEvent.getRawY();
            this.yxejkub = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.oyaOvpOs.getWidth() / 2.0f;
            float height = this.oyaOvpOs.getHeight() / 2.0f;
            int i13 = this.qLLw0g;
            if (i13 != -1) {
                View viewFindViewById = this.oyaOvpOs.findViewById(i13);
                this.oyaOvpOs.getLocationOnScreen(this.rJCQt16);
                float left2 = this.rJCQt16[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.rJCQt16[1];
                width = left2;
            } else {
                int i14 = this.zDWsfFRp;
                if (i14 != -1) {
                    View viewFindViewById2 = this.oyaOvpOs.findViewById(this.oyaOvpOs.gOqrBax(i14).oZ7qYn());
                    if (viewFindViewById2 != null) {
                        this.oyaOvpOs.getLocationOnScreen(this.rJCQt16);
                        width = this.rJCQt16[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.rJCQt16[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.rtsRj - height, this.jAM6dcNA - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.yxejkub) {
                float progress = this.oyaOvpOs.getProgress();
                if (!this.yxejkub) {
                    this.yxejkub = true;
                    this.oyaOvpOs.setProgress(progress);
                }
                int i15 = this.zDWsfFRp;
                if (i15 != -1) {
                    f12 = progress;
                    this.oyaOvpOs.hOK23P5(i15, f12, this.oZ7qYn, this.dUI84, this.mTWLV);
                    float[] fArr = this.mTWLV;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f12 = progress;
                    this.mTWLV[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f12 + ((fAtan2 * this.c1pvtY) / this.mTWLV[1]), 1.0f), 0.0f);
                float progress2 = this.oyaOvpOs.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.oyaOvpOs.aNB31q(progress2 == 0.0f);
                    }
                    this.oyaOvpOs.setProgress(fMax);
                    gU39Hcg.zDWsfFRp(1000);
                    float fIvfTYNl = gU39Hcg.ivfTYNl();
                    double dELbhX59K = gU39Hcg.eLbhX59K();
                    double d10 = fIvfTYNl;
                    this.oyaOvpOs.zYD7SXW6 = (float) Math.toDegrees((float) ((Math.hypot(dELbhX59K, d10) * Math.sin(Math.atan2(dELbhX59K, d10) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.oyaOvpOs.zYD7SXW6 = 0.0f;
                }
                this.jAM6dcNA = motionEvent.getRawX();
                this.rtsRj = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.yxejkub = false;
        gU39Hcg.zDWsfFRp(16);
        float fIvfTYNl2 = gU39Hcg.ivfTYNl();
        float fELbhX59K = gU39Hcg.eLbhX59K();
        float progress3 = this.oyaOvpOs.getProgress();
        float width2 = this.oyaOvpOs.getWidth() / 2.0f;
        float height2 = this.oyaOvpOs.getHeight() / 2.0f;
        int i16 = this.qLLw0g;
        if (i16 == -1) {
            int i17 = this.zDWsfFRp;
            if (i17 != -1) {
                View viewFindViewById3 = this.oyaOvpOs.findViewById(this.oyaOvpOs.gOqrBax(i17).oZ7qYn());
                this.oyaOvpOs.getLocationOnScreen(this.rJCQt16);
                left = this.rJCQt16[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f10 = this.rJCQt16[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i11 = this.zDWsfFRp;
            if (i11 != -1) {
                this.oyaOvpOs.hOK23P5(i11, progress3, this.oZ7qYn, this.dUI84, this.mTWLV);
                float[] fArr2 = this.mTWLV;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.mTWLV[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fELbhX59K + rawY2, fIvfTYNl2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f11 = progress3;
            } else {
                f11 = (((degrees * 3.0f) * this.c1pvtY) / this.mTWLV[1]) + progress3;
            }
            if (f11 != 0.0f || f11 == 1.0f || (i12 = this.eLbhX59K) == 3) {
                if (0.0f < f11 || 1.0f <= f11) {
                    this.oyaOvpOs.setState(MotionLayout.Bv3FS.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.c1pvtY) / this.mTWLV[1];
            float f13 = ((double) f11) < 0.5d ? 0.0f : 1.0f;
            if (i12 == 6) {
                if (progress3 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.eLbhX59K == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.oyaOvpOs.oFBLnx7(this.eLbhX59K, f13, fAbs * 3.0f);
            if (0.0f >= progress3 || 1.0f <= progress3) {
                this.oyaOvpOs.setState(MotionLayout.Bv3FS.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.oyaOvpOs.findViewById(i16);
        this.oyaOvpOs.getLocationOnScreen(this.rJCQt16);
        left = this.rJCQt16[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f10 = this.rJCQt16[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f14 = left;
        height2 = ((top + bottom) / 2.0f) + f10;
        width2 = f14;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i11 = this.zDWsfFRp;
        if (i11 != -1) {
            this.oyaOvpOs.hOK23P5(i11, progress3, this.oZ7qYn, this.dUI84, this.mTWLV);
            float[] fArr3 = this.mTWLV;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.mTWLV[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fELbhX59K + rawY3, fIvfTYNl2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f11 = (((degrees * 3.0f) * this.c1pvtY) / this.mTWLV[1]) + progress3;
        } else {
            f11 = progress3;
        }
        if (f11 != 0.0f) {
        }
        if (0.0f < f11) {
        }
        this.oyaOvpOs.setState(MotionLayout.Bv3FS.FINISHED);
    }

    public float q1ORKN() {
        return this.eTQUrp;
    }

    public int qLLw0g() {
        return this.gA0EO;
    }

    public int rJCQt16() {
        return this.ivfTYNl;
    }

    public boolean rjljd6i() {
        return this.sMxPLer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void rtsRj(MotionEvent motionEvent, MotionLayout.GU39Hcg gU39Hcg, int i10, androidx.constraintlayout.motion.widget.MY3jR mY3jR) {
        char c10;
        int i11;
        char c11;
        float f10;
        char c12;
        if (this.q1ORKN) {
            oyaOvpOs(motionEvent, gU39Hcg, i10, mY3jR);
            return;
        }
        gU39Hcg.aXYSYCVY(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jAM6dcNA = motionEvent.getRawX();
            this.rtsRj = motionEvent.getRawY();
            this.yxejkub = false;
            return;
        }
        if (action == 1) {
            this.yxejkub = false;
            gU39Hcg.zDWsfFRp(1000);
            float fIvfTYNl = gU39Hcg.ivfTYNl();
            float fELbhX59K = gU39Hcg.eLbhX59K();
            float progress = this.oyaOvpOs.getProgress();
            int i12 = this.zDWsfFRp;
            if (i12 != -1) {
                this.oyaOvpOs.hOK23P5(i12, progress, this.oZ7qYn, this.dUI84, this.mTWLV);
                c10 = 0;
            } else {
                float fMin = Math.min(this.oyaOvpOs.getWidth(), this.oyaOvpOs.getHeight());
                float[] fArr = this.mTWLV;
                fArr[1] = this.uYRSwDm * fMin;
                c10 = 0;
                fArr[0] = fMin * this.uTIfLNK0;
            }
            float f11 = this.uTIfLNK0;
            float[] fArr2 = this.mTWLV;
            float fAbs = f11 != 0.0f ? fIvfTYNl / fArr2[c10] : fELbhX59K / fArr2[1];
            float f12 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f12 == 0.0f || f12 == 1.0f || (i11 = this.eLbhX59K) == 3) {
                if (0.0f >= f12 || 1.0f <= f12) {
                    this.oyaOvpOs.setState(MotionLayout.Bv3FS.FINISHED);
                    return;
                }
                return;
            }
            float f13 = ((double) f12) < 0.5d ? 0.0f : 1.0f;
            if (i11 == 6) {
                if (progress + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.eLbhX59K == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.oyaOvpOs.oFBLnx7(this.eLbhX59K, f13, fAbs);
            if (0.0f >= progress || 1.0f <= progress) {
                this.oyaOvpOs.setState(MotionLayout.Bv3FS.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.rtsRj;
        float rawX = motionEvent.getRawX() - this.jAM6dcNA;
        if (Math.abs((this.uTIfLNK0 * rawX) + (this.uYRSwDm * rawY)) > this.mK94T || this.yxejkub) {
            float progress2 = this.oyaOvpOs.getProgress();
            if (!this.yxejkub) {
                this.yxejkub = true;
                this.oyaOvpOs.setProgress(progress2);
            }
            int i13 = this.zDWsfFRp;
            if (i13 != -1) {
                c11 = 1;
                c12 = 0;
                f10 = progress2;
                this.oyaOvpOs.hOK23P5(i13, f10, this.oZ7qYn, this.dUI84, this.mTWLV);
            } else {
                c11 = 1;
                f10 = progress2;
                c12 = 0;
                float fMin2 = Math.min(this.oyaOvpOs.getWidth(), this.oyaOvpOs.getHeight());
                float[] fArr3 = this.mTWLV;
                fArr3[1] = this.uYRSwDm * fMin2;
                fArr3[0] = fMin2 * this.uTIfLNK0;
            }
            float f14 = this.uTIfLNK0;
            float[] fArr4 = this.mTWLV;
            if (Math.abs(((f14 * fArr4[c12]) + (this.uYRSwDm * fArr4[c11])) * this.c1pvtY) < 0.01d) {
                float[] fArr5 = this.mTWLV;
                fArr5[c12] = 0.01f;
                fArr5[c11] = 0.01f;
            }
            float fMax = Math.max(Math.min(f10 + (this.uTIfLNK0 != 0.0f ? rawX / this.mTWLV[c12] : rawY / this.mTWLV[c11]), 1.0f), 0.0f);
            if (this.eLbhX59K == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.eLbhX59K == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.oyaOvpOs.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.oyaOvpOs.aNB31q(progress3 == 0.0f ? c11 : c12);
                }
                this.oyaOvpOs.setProgress(fMax);
                gU39Hcg.zDWsfFRp(1000);
                this.oyaOvpOs.zYD7SXW6 = this.uTIfLNK0 != 0.0f ? gU39Hcg.ivfTYNl() / this.mTWLV[c12] : gU39Hcg.eLbhX59K() / this.mTWLV[c11];
            } else {
                this.oyaOvpOs.zYD7SXW6 = 0.0f;
            }
            this.jAM6dcNA = motionEvent.getRawX();
            this.rtsRj = motionEvent.getRawY();
        }
    }

    public void sMxPLer(float f10, float f11) {
        this.jAM6dcNA = f10;
        this.rtsRj = f11;
    }

    public String toString() {
        if (Float.isNaN(this.uTIfLNK0)) {
            return "rotation";
        }
        return this.uTIfLNK0 + " , " + this.uYRSwDm;
    }

    public float uTIfLNK0() {
        return this.nyeBEo;
    }

    public float uYRSwDm() {
        return this.wtGiK9b;
    }

    public float yxejkub() {
        return this.jdF33N;
    }

    public int zDWsfFRp() {
        return this.fk0tr;
    }

    public float zPJpxWz(float f10, float f11) {
        this.oyaOvpOs.hOK23P5(this.zDWsfFRp, this.oyaOvpOs.getProgress(), this.oZ7qYn, this.dUI84, this.mTWLV);
        float f12 = this.uTIfLNK0;
        if (f12 != 0.0f) {
            float[] fArr = this.mTWLV;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f10 * f12) / fArr[0];
        }
        float[] fArr2 = this.mTWLV;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f11 * this.uYRSwDm) / fArr2[1];
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0569AAnYcst implements NestedScrollView.N1vNRFSd {
        public C0569AAnYcst(AAnYcst aAnYcst) {
        }

        @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
        public void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        }
    }
}
