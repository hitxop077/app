package l3ox0gl;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.B7egvu;
import java.util.Arrays;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public static final Interpolator c1pvtY = new MY3jR();
    public int aXYSYCVY;
    public final ViewGroup bsO5Vo;
    public float[] dUI84;
    public int eszJ2B0a;
    public float[] ivfTYNl;
    public OverScroller jAM6dcNA;
    public final int mTWLV;
    public boolean n84TFkA9;
    public int[] oZ7qYn;
    public float[] osx7Pl0E;
    public View oyaOvpOs;
    public VelocityTracker q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public int[] rjljd6i;
    public final AbstractC1538RFQ3AA8 rtsRj;
    public float uTIfLNK0;
    public float uYRSwDm;
    public int yxejkub;
    public float[] zDWsfFRp;
    public int[] zPJpxWz;
    public int eLbhX59K = -1;
    public final Runnable sMxPLer = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.myMyVU(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public RFQ3AA8(Context context, ViewGroup viewGroup, AbstractC1538RFQ3AA8 abstractC1538RFQ3AA8) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC1538RFQ3AA8 == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.bsO5Vo = viewGroup;
        this.rtsRj = abstractC1538RFQ3AA8;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTWLV = i10;
        this.yxejkub = i10;
        this.aXYSYCVY = viewConfiguration.getScaledTouchSlop();
        this.uTIfLNK0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.uYRSwDm = viewConfiguration.getScaledMinimumFlingVelocity();
        this.jAM6dcNA = new OverScroller(context, c1pvtY);
    }

    public static RFQ3AA8 mTWLV(ViewGroup viewGroup, AbstractC1538RFQ3AA8 abstractC1538RFQ3AA8) {
        return new RFQ3AA8(viewGroup.getContext(), viewGroup, abstractC1538RFQ3AA8);
    }

    public static RFQ3AA8 yxejkub(ViewGroup viewGroup, float f10, AbstractC1538RFQ3AA8 abstractC1538RFQ3AA8) {
        RFQ3AA8 rfq3aa8MTWLV = mTWLV(viewGroup, abstractC1538RFQ3AA8);
        rfq3aa8MTWLV.aXYSYCVY = (int) (rfq3aa8MTWLV.aXYSYCVY * (1.0f / f10));
        return rfq3aa8MTWLV;
    }

    public void aNB31q(float f10) {
        this.uYRSwDm = f10;
    }

    public void aXYSYCVY() {
        this.eLbhX59K = -1;
        zPJpxWz();
        VelocityTracker velocityTracker = this.q1ORKN;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.q1ORKN = null;
        }
    }

    public final boolean bsO5Vo(int i10, int i11, int i12, int i13) {
        int left = this.oyaOvpOs.getLeft();
        int top = this.oyaOvpOs.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.jAM6dcNA.abortAnimation();
            myMyVU(0);
            return false;
        }
        this.jAM6dcNA.startScroll(left, top, i14, i15, uTIfLNK0(this.oyaOvpOs, i14, i15, i12, i13));
        myMyVU(2);
        return true;
    }

    public int c1pvtY() {
        return this.mTWLV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [l3ox0gl.RFQ3AA8$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v2 */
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
    public final void ceTXybVl(float f10, float f11, int i10) {
        boolean zZDWsfFRp = zDWsfFRp(f10, f11, i10, 1);
        ?? r10 = zZDWsfFRp;
        if (zDWsfFRp(f11, f10, i10, 4)) {
            r10 = (zZDWsfFRp ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (zDWsfFRp(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (zDWsfFRp(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.rjljd6i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.rtsRj.osx7Pl0E(r12, i10);
        }
    }

    public final void d3penA(float f10, float f11, int i10) {
        oyaOvpOs(i10);
        float[] fArr = this.zDWsfFRp;
        this.osx7Pl0E[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.ivfTYNl;
        this.dUI84[i10] = f11;
        fArr2[i10] = f11;
        this.oZ7qYn[i10] = mK94T((int) f10, (int) f11);
        this.qLLw0g |= 1 << i10;
    }

    public final boolean dUI84(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.rtsRj.zDWsfFRp(view) > 0;
        boolean z11 = this.rtsRj.ivfTYNl(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.aXYSYCVY;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.aXYSYCVY);
        }
        return z11 && Math.abs(f11) > ((float) this.aXYSYCVY);
    }

    public int eImdmIyv() {
        return this.yxejkub;
    }

    public void eLbhX59K(View view, int i10) {
        if (view.getParent() == this.bsO5Vo) {
            this.oyaOvpOs = view;
            this.eLbhX59K = i10;
            this.rtsRj.rjljd6i(view, i10);
            myMyVU(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.bsO5Vo + ")");
    }

    public int eTQUrp() {
        return this.aXYSYCVY;
    }

    public final void egsKh() {
        this.q1ORKN.computeCurrentVelocity(1000, this.uTIfLNK0);
        rJCQt16(oZ7qYn(this.q1ORKN.getXVelocity(this.eLbhX59K), this.uYRSwDm, this.uTIfLNK0), oZ7qYn(this.q1ORKN.getYVelocity(this.eLbhX59K), this.uYRSwDm, this.uTIfLNK0));
    }

    public void eszJ2B0a() {
        aXYSYCVY();
        if (this.eszJ2B0a == 2) {
            int currX = this.jAM6dcNA.getCurrX();
            int currY = this.jAM6dcNA.getCurrY();
            this.jAM6dcNA.abortAnimation();
            int currX2 = this.jAM6dcNA.getCurrX();
            int currY2 = this.jAM6dcNA.getCurrY();
            this.rtsRj.qLLw0g(this.oyaOvpOs, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        myMyVU(0);
    }

    public final void f4bPf(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (gA0EO(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.osx7Pl0E[pointerId] = x10;
                this.dUI84[pointerId] = y10;
            }
        }
    }

    public boolean fIz14cTt(int i10, int i11) {
        if (this.n84TFkA9) {
            return bsO5Vo(i10, i11, (int) this.q1ORKN.getXVelocity(this.eLbhX59K), (int) this.q1ORKN.getYVelocity(this.eLbhX59K));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean fk0tr(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public final boolean gA0EO(int i10) {
        return jdF33N(i10);
    }

    public boolean ivfTYNl(int i10) {
        int length = this.zDWsfFRp.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (osx7Pl0E(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public final float jAM6dcNA(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    public boolean jdF33N(int i10) {
        return ((1 << i10) & this.qLLw0g) != 0;
    }

    public boolean m7KrVcu(View view, int i10, int i11) {
        this.oyaOvpOs = view;
        this.eLbhX59K = -1;
        boolean zBsO5Vo = bsO5Vo(i10, i11, 0, 0);
        if (!zBsO5Vo && this.eszJ2B0a == 0 && this.oyaOvpOs != null) {
            this.oyaOvpOs = null;
        }
        return zBsO5Vo;
    }

    public final int mK94T(int i10, int i11) {
        int i12 = i10 < this.bsO5Vo.getLeft() + this.yxejkub ? 1 : 0;
        if (i11 < this.bsO5Vo.getTop() + this.yxejkub) {
            i12 |= 4;
        }
        if (i10 > this.bsO5Vo.getRight() - this.yxejkub) {
            i12 |= 2;
        }
        return i11 > this.bsO5Vo.getBottom() - this.yxejkub ? i12 | 8 : i12;
    }

    public void myMyVU(int i10) {
        this.bsO5Vo.removeCallbacks(this.sMxPLer);
        if (this.eszJ2B0a != i10) {
            this.eszJ2B0a = i10;
            this.rtsRj.zPJpxWz(i10);
            if (this.eszJ2B0a == 0) {
                this.oyaOvpOs = null;
            }
        }
    }

    public View n84TFkA9(int i10, int i11) {
        for (int childCount = this.bsO5Vo.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.bsO5Vo.getChildAt(this.rtsRj.eLbhX59K(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int nyeBEo() {
        return this.eszJ2B0a;
    }

    public final float oZ7qYn(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    public boolean osx7Pl0E(int i10, int i11) {
        if (!jdF33N(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.osx7Pl0E[i11] - this.zDWsfFRp[i11];
        float f11 = this.dUI84[i11] - this.ivfTYNl[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.aXYSYCVY;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.aXYSYCVY);
        }
        return z11 && Math.abs(f11) > ((float) this.aXYSYCVY);
    }

    public final void oyaOvpOs(int i10) {
        float[] fArr = this.zDWsfFRp;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.ivfTYNl;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.osx7Pl0E;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.dUI84;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.oZ7qYn;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.rjljd6i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.zPJpxWz;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.zDWsfFRp = fArr2;
            this.ivfTYNl = fArr3;
            this.osx7Pl0E = fArr4;
            this.dUI84 = fArr5;
            this.oZ7qYn = iArr;
            this.rjljd6i = iArr2;
            this.zPJpxWz = iArr3;
        }
    }

    public final int q1ORKN(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.bsO5Vo.getWidth();
        float f10 = width / 2;
        float fJAM6dcNA = f10 + (jAM6dcNA(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fJAM6dcNA / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
    }

    public final void qLLw0g(int i10) {
        if (this.zDWsfFRp == null || !jdF33N(i10)) {
            return;
        }
        this.zDWsfFRp[i10] = 0.0f;
        this.ivfTYNl[i10] = 0.0f;
        this.osx7Pl0E[i10] = 0.0f;
        this.dUI84[i10] = 0.0f;
        this.oZ7qYn[i10] = 0;
        this.rjljd6i[i10] = 0;
        this.zPJpxWz[i10] = 0;
        this.qLLw0g = (~(1 << i10)) & this.qLLw0g;
    }

    public final void rJCQt16(float f10, float f11) {
        this.n84TFkA9 = true;
        this.rtsRj.q1ORKN(this.oyaOvpOs, f10, f11);
        this.n84TFkA9 = false;
        if (this.eszJ2B0a == 1) {
            myMyVU(0);
        }
    }

    public final int rjljd6i(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    public boolean rrOpSI(View view, int i10) {
        if (view == this.oyaOvpOs && this.eLbhX59K == i10) {
            return true;
        }
        if (view == null || !this.rtsRj.uTIfLNK0(view, i10)) {
            return false;
        }
        this.eLbhX59K = i10;
        eLbhX59K(view, i10);
        return true;
    }

    public final void rtsRj(int i10, int i11, int i12, int i13) {
        int left = this.oyaOvpOs.getLeft();
        int top = this.oyaOvpOs.getTop();
        if (i12 != 0) {
            i10 = this.rtsRj.eszJ2B0a(this.oyaOvpOs, i10, i12);
            B7egvu.wZvYQ(this.oyaOvpOs, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.rtsRj.aXYSYCVY(this.oyaOvpOs, i11, i13);
            B7egvu.akPTh9t(this.oyaOvpOs, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.rtsRj.qLLw0g(this.oyaOvpOs, i14, i15, i14 - left, i15 - top);
    }

    public View sMxPLer() {
        return this.oyaOvpOs;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean sVizei(MotionEvent motionEvent) {
        View viewN84TFkA9;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            aXYSYCVY();
        }
        if (this.q1ORKN == null) {
            this.q1ORKN = VelocityTracker.obtain();
        }
        this.q1ORKN.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            d3penA(x10, y10, pointerId);
            View viewN84TFkA10 = n84TFkA9((int) x10, (int) y10);
            if (viewN84TFkA10 == this.oyaOvpOs && this.eszJ2B0a == 2) {
                rrOpSI(viewN84TFkA10, pointerId);
            }
            int i10 = this.oZ7qYn[pointerId];
            int i11 = this.rJCQt16;
            if ((i10 & i11) != 0) {
                this.rtsRj.oZ7qYn(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            aXYSYCVY();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                aXYSYCVY();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                d3penA(x11, y11, pointerId2);
                int i12 = this.eszJ2B0a;
                if (i12 == 0) {
                    int i13 = this.oZ7qYn[pointerId2];
                    int i14 = this.rJCQt16;
                    if ((i13 & i14) != 0) {
                        this.rtsRj.oZ7qYn(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewN84TFkA9 = n84TFkA9((int) x11, (int) y11)) == this.oyaOvpOs) {
                    rrOpSI(viewN84TFkA9, pointerId2);
                }
            } else if (actionMasked == 6) {
                qLLw0g(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.zDWsfFRp != null && this.ivfTYNl != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (gA0EO(pointerId3)) {
                    float x12 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x12 - this.zDWsfFRp[pointerId3];
                    float f11 = y12 - this.ivfTYNl[pointerId3];
                    View viewN84TFkA11 = n84TFkA9((int) x12, (int) y12);
                    boolean z10 = viewN84TFkA11 != null && dUI84(viewN84TFkA11, f10, f11);
                    if (!z10) {
                        ceTXybVl(f10, f11, pointerId3);
                        if (this.eszJ2B0a != 1) {
                            break;
                        }
                    } else {
                        int left = viewN84TFkA11.getLeft();
                        int i16 = (int) f10;
                        int iEszJ2B0a = this.rtsRj.eszJ2B0a(viewN84TFkA11, left + i16, i16);
                        int top = viewN84TFkA11.getTop();
                        int i17 = (int) f11;
                        int iAXYSYCVY = this.rtsRj.aXYSYCVY(viewN84TFkA11, top + i17, i17);
                        int iZDWsfFRp = this.rtsRj.zDWsfFRp(viewN84TFkA11);
                        int iIvfTYNl = this.rtsRj.ivfTYNl(viewN84TFkA11);
                        if ((iZDWsfFRp == 0 || (iZDWsfFRp > 0 && iEszJ2B0a == left)) && (iIvfTYNl == 0 || (iIvfTYNl > 0 && iAXYSYCVY == top))) {
                            break;
                        }
                        ceTXybVl(f10, f11, pointerId3);
                        if (this.eszJ2B0a != 1 || (z10 && rrOpSI(viewN84TFkA11, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            f4bPf(motionEvent);
        }
        return this.eszJ2B0a == 1;
    }

    public void sgXstV(int i10) {
        this.yxejkub = i10;
    }

    public final int uTIfLNK0(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iRjljd6i = rjljd6i(i12, (int) this.uYRSwDm, (int) this.uTIfLNK0);
        int iRjljd6i2 = rjljd6i(i13, (int) this.uYRSwDm, (int) this.uTIfLNK0);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iRjljd6i);
        int iAbs4 = Math.abs(iRjljd6i2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iRjljd6i != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iRjljd6i2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((q1ORKN(i10, iRjljd6i, this.rtsRj.zDWsfFRp(view)) * f14) + (q1ORKN(i11, iRjljd6i2, this.rtsRj.ivfTYNl(view)) * (f12 / f13)));
    }

    public boolean uYRSwDm(boolean z10) {
        if (this.eszJ2B0a == 2) {
            boolean zComputeScrollOffset = this.jAM6dcNA.computeScrollOffset();
            int currX = this.jAM6dcNA.getCurrX();
            int currY = this.jAM6dcNA.getCurrY();
            int left = currX - this.oyaOvpOs.getLeft();
            int top = currY - this.oyaOvpOs.getTop();
            if (left != 0) {
                B7egvu.wZvYQ(this.oyaOvpOs, left);
            }
            if (top != 0) {
                B7egvu.akPTh9t(this.oyaOvpOs, top);
            }
            if (left != 0 || top != 0) {
                this.rtsRj.qLLw0g(this.oyaOvpOs, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.jAM6dcNA.getFinalX() && currY == this.jAM6dcNA.getFinalY()) {
                this.jAM6dcNA.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.bsO5Vo.post(this.sMxPLer);
                } else {
                    myMyVU(0);
                }
            }
        }
        return this.eszJ2B0a == 2;
    }

    public boolean wtGiK9b(int i10, int i11) {
        return fk0tr(this.oyaOvpOs, i10, i11);
    }

    public void ydGaB1bU(int i10) {
        this.rJCQt16 = i10;
    }

    public void z3luKc(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            aXYSYCVY();
        }
        if (this.q1ORKN == null) {
            this.q1ORKN = VelocityTracker.obtain();
        }
        this.q1ORKN.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewN84TFkA9 = n84TFkA9((int) x10, (int) y10);
            d3penA(x10, y10, pointerId);
            rrOpSI(viewN84TFkA9, pointerId);
            int i12 = this.oZ7qYn[pointerId];
            int i13 = this.rJCQt16;
            if ((i12 & i13) != 0) {
                this.rtsRj.oZ7qYn(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.eszJ2B0a == 1) {
                egsKh();
            }
            aXYSYCVY();
            return;
        }
        if (actionMasked == 2) {
            if (this.eszJ2B0a == 1) {
                if (gA0EO(this.eLbhX59K)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.eLbhX59K);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.osx7Pl0E;
                    int i14 = this.eLbhX59K;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.dUI84[i14]);
                    rtsRj(this.oyaOvpOs.getLeft() + i15, this.oyaOvpOs.getTop() + i16, i15, i16);
                    f4bPf(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (gA0EO(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.zDWsfFRp[pointerId2];
                    float f11 = y12 - this.ivfTYNl[pointerId2];
                    ceTXybVl(f10, f11, pointerId2);
                    if (this.eszJ2B0a != 1) {
                        View viewN84TFkA10 = n84TFkA9((int) x12, (int) y12);
                        if (dUI84(viewN84TFkA10, f10, f11) && rrOpSI(viewN84TFkA10, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            f4bPf(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.eszJ2B0a == 1) {
                rJCQt16(0.0f, 0.0f);
            }
            aXYSYCVY();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            d3penA(x13, y13, pointerId3);
            if (this.eszJ2B0a != 0) {
                if (wtGiK9b((int) x13, (int) y13)) {
                    rrOpSI(this.oyaOvpOs, pointerId3);
                    return;
                }
                return;
            } else {
                rrOpSI(n84TFkA9((int) x13, (int) y13), pointerId3);
                int i17 = this.oZ7qYn[pointerId3];
                int i18 = this.rJCQt16;
                if ((i17 & i18) != 0) {
                    this.rtsRj.oZ7qYn(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.eszJ2B0a == 1 && pointerId4 == this.eLbhX59K) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.eLbhX59K) {
                    View viewN84TFkA11 = n84TFkA9((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.oyaOvpOs;
                    if (viewN84TFkA11 == view && rrOpSI(view, pointerId5)) {
                        i10 = this.eLbhX59K;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                egsKh();
            }
        }
        qLLw0g(pointerId4);
    }

    public final boolean zDWsfFRp(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.oZ7qYn[i10] & i11) == i11 && (this.rJCQt16 & i11) != 0 && (this.zPJpxWz[i10] & i11) != i11 && (this.rjljd6i[i10] & i11) != i11) {
            int i12 = this.aXYSYCVY;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.rtsRj.dUI84(i11)) {
                    int[] iArr = this.zPJpxWz;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.rjljd6i[i10] & i11) == 0 && fAbs > this.aXYSYCVY) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void zPJpxWz() {
        float[] fArr = this.zDWsfFRp;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.ivfTYNl, 0.0f);
        Arrays.fill(this.osx7Pl0E, 0.0f);
        Arrays.fill(this.dUI84, 0.0f);
        Arrays.fill(this.oZ7qYn, 0);
        Arrays.fill(this.rjljd6i, 0);
        Arrays.fill(this.zPJpxWz, 0);
        this.qLLw0g = 0;
    }

    /* JADX INFO: renamed from: l3ox0gl.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC1538RFQ3AA8 {
        public abstract int aXYSYCVY(View view, int i10, int i11);

        public boolean dUI84(int i10) {
            return false;
        }

        public abstract int eszJ2B0a(View view, int i10, int i11);

        public int ivfTYNl(View view) {
            return 0;
        }

        public abstract void q1ORKN(View view, float f10, float f11);

        public abstract boolean uTIfLNK0(View view, int i10);

        public int zDWsfFRp(View view) {
            return 0;
        }

        public int eLbhX59K(int i10) {
            return i10;
        }

        public void zPJpxWz(int i10) {
        }

        public void oZ7qYn(int i10, int i11) {
        }

        public void osx7Pl0E(int i10, int i11) {
        }

        public void rjljd6i(View view, int i10) {
        }

        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
        }
    }
}
