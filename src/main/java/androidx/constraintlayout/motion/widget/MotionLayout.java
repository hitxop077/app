package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.Qq2TyU2J;
import etmafb.SFMiYa;
import etmafb.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionLayout extends ConstraintLayout implements Qq2TyU2J {
    public static boolean cb8NZGY;
    public float aunfN;
    public W7Cnq5 b1ifR025;
    public float bBHqyf;
    public XbU7b c7YX1WU9;
    public float cOkM2;
    public Matrix cVvgdo;
    public int cYUiV;
    public long ca3iT;
    public ArrayList d2pAT;
    public int dNE3s;
    public ArrayList dUMDR3;
    public int e6J7pX;
    public N1vNRFSd egwiL;
    public int fUgw8K;
    public int fdmP9GD;
    public int fhDfH;
    public JQAVH fuOP47Cb;
    public boolean gCEutX;
    public int gWHlGdCk;
    public Interpolator gmzPK;
    public float gzG2nSGx;
    public etmafb.AAnYcst hPPIn;
    public boolean i2VlO;
    public float iAc5tE;
    public ArrayList iKLSkMU1;
    public int iSYsk6K;
    public int[] j22Ow9vN;
    public int jG3Kcwxd;
    public boolean jLPNJQ;
    public lmnzse.AAnYcst jac3rpKK;
    public float jjhZYMmG;
    public boolean kEFka3;
    public float kTQyJgB;
    public boolean lMYBjm1Z;
    public boolean lw3QOa;
    public int lxTJQA;
    public Rect mMP995;
    public boolean mmRtg;
    public boolean n9X1Hwmn;
    public Lx1jI nhkrxQ;
    public androidx.constraintlayout.motion.widget.MY3jR njNibPNp;
    public int p6iT88D;
    public float pJRO5;
    public float pLwVUFgf;
    public ArrayList pl7gz;
    public int pz7TsV;
    public int qIFPdAS;
    public boolean qLTwSRg;
    public Bv3FS qOG2riO;
    public boolean qfNLGfG;
    public long rIHX3;
    public int rNBr2J6;
    public float rVVCuD;
    public Runnable rpQQ1bZ;
    public long sRtu3PUY;
    public gyka8qtx.LNd998w t6vEnjR;
    public boolean tEbMphw;
    public int tsE7SX;
    public boolean unpHX;
    public CopyOnWriteArrayList utI2b6;
    public boolean v5dmPkk;
    public int v89owQ;
    public View vdTItb1;
    public Interpolator vo5p9AUA;
    public int vskcqLTQ;
    public HashMap vuQglJb;
    public int vzUOf;
    public int w8CBmK;
    public int wF4dOnYr;
    public RectF x1WJE9FH;
    public boolean x7Pg0Y;
    public long xDFeab8G;
    public int xINpNt2d;
    public int xKNXp;
    public float xnFvJEz;
    public int yTL1Gt;
    public float ytgMq;
    public float zYD7SXW6;
    public HashMap zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ View njNibPNp;

        public AAnYcst(MotionLayout motionLayout, View view) {
            this.njNibPNp = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Bv3FS {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
        void aXYSYCVY(MotionEvent motionEvent);

        float eLbhX59K();

        void eszJ2B0a();

        float ivfTYNl();

        void zDWsfFRp(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW implements GU39Hcg {
        public static HicDZW aXYSYCVY = new HicDZW();
        public VelocityTracker eszJ2B0a;

        public static HicDZW osx7Pl0E() {
            aXYSYCVY.eszJ2B0a = VelocityTracker.obtain();
            return aXYSYCVY;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.GU39Hcg
        public void aXYSYCVY(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.eszJ2B0a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.GU39Hcg
        public float eLbhX59K() {
            VelocityTracker velocityTracker = this.eszJ2B0a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.GU39Hcg
        public void eszJ2B0a() {
            VelocityTracker velocityTracker = this.eszJ2B0a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.eszJ2B0a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.GU39Hcg
        public float ivfTYNl() {
            VelocityTracker velocityTracker = this.eszJ2B0a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.GU39Hcg
        public void zDWsfFRp(int i10) {
            VelocityTracker velocityTracker = this.eszJ2B0a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH {
        public float eszJ2B0a = Float.NaN;
        public float aXYSYCVY = Float.NaN;
        public int eLbhX59K = -1;
        public int zDWsfFRp = -1;
        public final String ivfTYNl = "motion.progress";
        public final String osx7Pl0E = "motion.velocity";
        public final String dUI84 = "motion.StartState";
        public final String oZ7qYn = "motion.EndState";

        public JQAVH() {
        }

        public Bundle aXYSYCVY() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.eszJ2B0a);
            bundle.putFloat("motion.velocity", this.aXYSYCVY);
            bundle.putInt("motion.StartState", this.eLbhX59K);
            bundle.putInt("motion.EndState", this.zDWsfFRp);
            return bundle;
        }

        public void dUI84(Bundle bundle) {
            this.eszJ2B0a = bundle.getFloat("motion.progress");
            this.aXYSYCVY = bundle.getFloat("motion.velocity");
            this.eLbhX59K = bundle.getInt("motion.StartState");
            this.zDWsfFRp = bundle.getInt("motion.EndState");
        }

        public void eLbhX59K() {
            this.zDWsfFRp = MotionLayout.this.vskcqLTQ;
            this.eLbhX59K = MotionLayout.this.xINpNt2d;
            this.aXYSYCVY = MotionLayout.this.getVelocity();
            this.eszJ2B0a = MotionLayout.this.getProgress();
        }

        public void eszJ2B0a() {
            int i10 = this.eLbhX59K;
            if (i10 != -1 || this.zDWsfFRp != -1) {
                if (i10 == -1) {
                    MotionLayout.this.qCP0O(this.zDWsfFRp);
                } else {
                    int i11 = this.zDWsfFRp;
                    if (i11 == -1) {
                        MotionLayout.this.setState(i10, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i10, i11);
                    }
                }
                MotionLayout.this.setState(Bv3FS.SETUP);
            }
            if (Float.isNaN(this.aXYSYCVY)) {
                if (Float.isNaN(this.eszJ2B0a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.eszJ2B0a);
            } else {
                MotionLayout.this.setProgress(this.eszJ2B0a, this.aXYSYCVY);
                this.eszJ2B0a = Float.NaN;
                this.aXYSYCVY = Float.NaN;
                this.eLbhX59K = -1;
                this.zDWsfFRp = -1;
            }
        }

        public void ivfTYNl(float f10) {
            this.eszJ2B0a = f10;
        }

        public void oZ7qYn(float f10) {
            this.aXYSYCVY = f10;
        }

        public void osx7Pl0E(int i10) {
            this.eLbhX59K = i10;
        }

        public void zDWsfFRp(int i10) {
            this.zDWsfFRp = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Bv3FS.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Bv3FS.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Bv3FS.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Bv3FS.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Lx1jI {
        void aXYSYCVY(MotionLayout motionLayout, int i10);

        void eLbhX59K(MotionLayout motionLayout, int i10, int i11);

        void eszJ2B0a(MotionLayout motionLayout, int i10, int i11, float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.fuOP47Cb.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends SFMiYa {
        public float eLbhX59K;
        public float eszJ2B0a = 0.0f;
        public float aXYSYCVY = 0.0f;

        public N1vNRFSd() {
        }

        public void aXYSYCVY(float f10, float f11, float f12) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
        }

        @Override // etmafb.SFMiYa
        public float eszJ2B0a() {
            return MotionLayout.this.zYD7SXW6;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11;
            float f12;
            float f13 = this.eszJ2B0a;
            if (f13 > 0.0f) {
                float f14 = this.eLbhX59K;
                if (f13 / f14 < f10) {
                    f10 = f13 / f14;
                }
                MotionLayout.this.zYD7SXW6 = f13 - (f14 * f10);
                f11 = (f13 * f10) - (((f14 * f10) * f10) / 2.0f);
                f12 = this.aXYSYCVY;
            } else {
                float f15 = this.eLbhX59K;
                if ((-f13) / f15 < f10) {
                    f10 = (-f13) / f15;
                }
                MotionLayout.this.zYD7SXW6 = (f15 * f10) + f13;
                f11 = (f13 * f10) + (((f15 * f10) * f10) / 2.0f);
                f12 = this.aXYSYCVY;
            }
            return f11 + f12;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.fuOP47Cb.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 {
        public int ivfTYNl;
        public int osx7Pl0E;
        public nxhfvpq.XbU7b eszJ2B0a = new nxhfvpq.XbU7b();
        public nxhfvpq.XbU7b aXYSYCVY = new nxhfvpq.XbU7b();
        public androidx.constraintlayout.widget.RFQ3AA8 eLbhX59K = null;
        public androidx.constraintlayout.widget.RFQ3AA8 zDWsfFRp = null;

        public W7Cnq5() {
        }

        public final void aXYSYCVY(int i10, int i11) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.fdmP9GD == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                nxhfvpq.XbU7b xbU7b = this.aXYSYCVY;
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
                motionLayout2.resolveSystem(xbU7b, optimizationLevel, (rfq3aa8 == null || rfq3aa8.zDWsfFRp == 0) ? i10 : i11, (rfq3aa8 == null || rfq3aa8.zDWsfFRp == 0) ? i11 : i10);
                androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9 = this.eLbhX59K;
                if (rfq3aa9 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    nxhfvpq.XbU7b xbU7b2 = this.eszJ2B0a;
                    int i12 = rfq3aa9.zDWsfFRp;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.resolveSystem(xbU7b2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa10 = this.eLbhX59K;
            if (rfq3aa10 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                nxhfvpq.XbU7b xbU7b3 = this.eszJ2B0a;
                int i14 = rfq3aa10.zDWsfFRp;
                motionLayout4.resolveSystem(xbU7b3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            nxhfvpq.XbU7b xbU7b4 = this.aXYSYCVY;
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa11 = this.zDWsfFRp;
            int i15 = (rfq3aa11 == null || rfq3aa11.zDWsfFRp == 0) ? i10 : i11;
            if (rfq3aa11 == null || rfq3aa11.zDWsfFRp == 0) {
                i10 = i11;
            }
            motionLayout5.resolveSystem(xbU7b4, optimizationLevel, i15, i10);
        }

        public void dUI84(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.cYUiV = mode;
            motionLayout.v89owQ = mode2;
            motionLayout.getOptimizationLevel();
            aXYSYCVY(i10, i11);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                aXYSYCVY(i10, i11);
                MotionLayout.this.fhDfH = this.eszJ2B0a.akPTh9t();
                MotionLayout.this.xKNXp = this.eszJ2B0a.mK94T();
                MotionLayout.this.w8CBmK = this.aXYSYCVY.akPTh9t();
                MotionLayout.this.yTL1Gt = this.aXYSYCVY.mK94T();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.lMYBjm1Z = (motionLayout2.fhDfH == motionLayout2.w8CBmK && motionLayout2.xKNXp == motionLayout2.yTL1Gt) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.fhDfH;
            int i13 = motionLayout3.xKNXp;
            int i14 = motionLayout3.cYUiV;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) (i12 + (motionLayout3.pJRO5 * (motionLayout3.w8CBmK - i12)));
            }
            int i15 = i12;
            int i16 = motionLayout3.v89owQ;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) (i13 + (motionLayout3.pJRO5 * (motionLayout3.yTL1Gt - i13)));
            }
            MotionLayout.this.resolveMeasuredDimension(i10, i11, i15, i13, this.eszJ2B0a.xaBTL6e() || this.aXYSYCVY.xaBTL6e(), this.eszJ2B0a.zY0gbzI() || this.aXYSYCVY.zY0gbzI());
        }

        public void eLbhX59K(nxhfvpq.XbU7b xbU7b, nxhfvpq.XbU7b xbU7b2) {
            nxhfvpq.N1vNRFSd jqavh;
            ArrayList<nxhfvpq.N1vNRFSd> arrayListOwktvLvb = xbU7b.owktvLvb();
            HashMap map = new HashMap();
            map.put(xbU7b, xbU7b2);
            xbU7b2.owktvLvb().clear();
            xbU7b2.uYRSwDm(xbU7b, map);
            for (nxhfvpq.N1vNRFSd n1vNRFSd : arrayListOwktvLvb) {
                if (n1vNRFSd instanceof nxhfvpq.MY3jR) {
                    jqavh = new nxhfvpq.MY3jR();
                } else if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
                    jqavh = new nxhfvpq.GU39Hcg();
                } else if (n1vNRFSd instanceof nxhfvpq.W7Cnq5) {
                    jqavh = new nxhfvpq.W7Cnq5();
                } else if (n1vNRFSd instanceof nxhfvpq.Bv3FS) {
                    jqavh = new nxhfvpq.Bv3FS();
                } else {
                    jqavh = n1vNRFSd instanceof nxhfvpq.HicDZW ? new nxhfvpq.JQAVH() : new nxhfvpq.N1vNRFSd();
                }
                xbU7b2.eLbhX59K(jqavh);
                map.put(n1vNRFSd, jqavh);
            }
            for (nxhfvpq.N1vNRFSd n1vNRFSd2 : arrayListOwktvLvb) {
                ((nxhfvpq.N1vNRFSd) map.get(n1vNRFSd2)).uYRSwDm(n1vNRFSd2, map);
            }
        }

        public void eszJ2B0a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.zigsCJW.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = MotionLayout.this.getChildAt(i10);
                VVpVRy vVpVRy = new VVpVRy(childAt);
                int id2 = childAt.getId();
                iArr[i10] = id2;
                sparseArray.put(id2, vVpVRy);
                MotionLayout.this.zigsCJW.put(childAt, vVpVRy);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = MotionLayout.this.getChildAt(i11);
                VVpVRy vVpVRy2 = (VVpVRy) MotionLayout.this.zigsCJW.get(childAt2);
                if (vVpVRy2 != null) {
                    if (this.eLbhX59K != null) {
                        nxhfvpq.N1vNRFSd n1vNRFSdZDWsfFRp = zDWsfFRp(this.eszJ2B0a, childAt2);
                        if (n1vNRFSdZDWsfFRp != null) {
                            vVpVRy2.fk0tr(MotionLayout.this.zlPyDfl(n1vNRFSdZDWsfFRp), this.eLbhX59K, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.lxTJQA != 0) {
                            etmafb.MY3jR.aXYSYCVY();
                            etmafb.MY3jR.zDWsfFRp(childAt2);
                            childAt2.getClass();
                        }
                    } else if (MotionLayout.this.n9X1Hwmn) {
                        android.support.v4.media.MY3jR.eszJ2B0a(MotionLayout.this.vuQglJb.get(childAt2));
                        MotionLayout motionLayout = MotionLayout.this;
                        vVpVRy2.z3luKc(null, childAt2, motionLayout.fUgw8K, motionLayout.iSYsk6K, MotionLayout.this.p6iT88D);
                    }
                    if (this.zDWsfFRp != null) {
                        nxhfvpq.N1vNRFSd n1vNRFSdZDWsfFRp2 = zDWsfFRp(this.aXYSYCVY, childAt2);
                        if (n1vNRFSdZDWsfFRp2 != null) {
                            vVpVRy2.wtGiK9b(MotionLayout.this.zlPyDfl(n1vNRFSdZDWsfFRp2), this.zDWsfFRp, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.lxTJQA != 0) {
                            etmafb.MY3jR.aXYSYCVY();
                            etmafb.MY3jR.zDWsfFRp(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                VVpVRy vVpVRy3 = (VVpVRy) sparseArray.get(iArr[i12]);
                int iOZ7qYn = vVpVRy3.oZ7qYn();
                if (iOZ7qYn != -1) {
                    vVpVRy3.d3penA((VVpVRy) sparseArray.get(iOZ7qYn));
                }
            }
        }

        public void ivfTYNl(nxhfvpq.XbU7b xbU7b, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa9) {
            this.eLbhX59K = rfq3aa8;
            this.zDWsfFRp = rfq3aa9;
            this.eszJ2B0a = new nxhfvpq.XbU7b();
            this.aXYSYCVY = new nxhfvpq.XbU7b();
            this.eszJ2B0a.rOicYIrx(((ConstraintLayout) MotionLayout.this).mLayoutWidget.pYrsb());
            this.aXYSYCVY.rOicYIrx(((ConstraintLayout) MotionLayout.this).mLayoutWidget.pYrsb());
            this.eszJ2B0a.hykDcAq();
            this.aXYSYCVY.hykDcAq();
            eLbhX59K(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.eszJ2B0a);
            eLbhX59K(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.aXYSYCVY);
            if (MotionLayout.this.cOkM2 > 0.5d) {
                if (rfq3aa8 != null) {
                    zPJpxWz(this.eszJ2B0a, rfq3aa8);
                }
                zPJpxWz(this.aXYSYCVY, rfq3aa9);
            } else {
                zPJpxWz(this.aXYSYCVY, rfq3aa9);
                if (rfq3aa8 != null) {
                    zPJpxWz(this.eszJ2B0a, rfq3aa8);
                }
            }
            this.eszJ2B0a.aaT6EaG(MotionLayout.this.isRtl());
            this.eszJ2B0a.hOufK();
            this.aXYSYCVY.aaT6EaG(MotionLayout.this.isRtl());
            this.aXYSYCVY.hOufK();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    nxhfvpq.XbU7b xbU7b2 = this.eszJ2B0a;
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    xbU7b2.rxiMtKDl(aAnYcst);
                    this.aXYSYCVY.rxiMtKDl(aAnYcst);
                }
                if (layoutParams.height == -2) {
                    nxhfvpq.XbU7b xbU7b3 = this.eszJ2B0a;
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    xbU7b3.iQJlO(aAnYcst2);
                    this.aXYSYCVY.iQJlO(aAnYcst2);
                }
            }
        }

        public void oZ7qYn() {
            dUI84(MotionLayout.this.pz7TsV, MotionLayout.this.dNE3s);
            MotionLayout.this.baBvqf();
        }

        public boolean osx7Pl0E(int i10, int i11) {
            return (i10 == this.ivfTYNl && i11 == this.osx7Pl0E) ? false : true;
        }

        public void rjljd6i(int i10, int i11) {
            this.ivfTYNl = i10;
            this.osx7Pl0E = i11;
        }

        public nxhfvpq.N1vNRFSd zDWsfFRp(nxhfvpq.XbU7b xbU7b, View view) {
            if (xbU7b.n84TFkA9() == view) {
                return xbU7b;
            }
            ArrayList arrayListOwktvLvb = xbU7b.owktvLvb();
            int size = arrayListOwktvLvb.size();
            for (int i10 = 0; i10 < size; i10++) {
                nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i10);
                if (n1vNRFSd.n84TFkA9() == view) {
                    return n1vNRFSd;
                }
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void zPJpxWz(nxhfvpq.XbU7b xbU7b, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8) {
            SparseArray sparseArray = new SparseArray();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, xbU7b);
            sparseArray.put(MotionLayout.this.getId(), xbU7b);
            if (rfq3aa8 != null && rfq3aa8.zDWsfFRp != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.aXYSYCVY, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            for (nxhfvpq.N1vNRFSd n1vNRFSd : xbU7b.owktvLvb()) {
                n1vNRFSd.gGesuy64(true);
                sparseArray.put(((View) n1vNRFSd.n84TFkA9()).getId(), n1vNRFSd);
            }
            for (nxhfvpq.N1vNRFSd n1vNRFSd2 : xbU7b.owktvLvb()) {
                View view = (View) n1vNRFSd2.n84TFkA9();
                rfq3aa8.q1ORKN(view.getId(), layoutParams);
                n1vNRFSd2.tF6en9aP(rfq3aa8.z3luKc(view.getId()));
                n1vNRFSd2.tV9jQB5(rfq3aa8.nyeBEo(view.getId()));
                if (view instanceof ConstraintHelper) {
                    rfq3aa8.zPJpxWz((ConstraintHelper) view, n1vNRFSd2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).bsO5Vo();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, n1vNRFSd2, layoutParams, sparseArray);
                if (rfq3aa8.fk0tr(view.getId()) == 1) {
                    n1vNRFSd2.yRR2N(view.getVisibility());
                } else {
                    n1vNRFSd2.yRR2N(rfq3aa8.gA0EO(view.getId()));
                }
            }
            for (nxhfvpq.N1vNRFSd n1vNRFSd3 : xbU7b.owktvLvb()) {
                if (n1vNRFSd3 instanceof nxhfvpq.VVpVRy) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) n1vNRFSd3.n84TFkA9();
                    nxhfvpq.HicDZW hicDZW = (nxhfvpq.HicDZW) n1vNRFSd3;
                    constraintHelper.n84TFkA9(xbU7b, hicDZW, sparseArray);
                    ((nxhfvpq.VVpVRy) hicDZW).hykDcAq();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b {
        public int[] aXYSYCVY;
        public Paint dUI84;
        public float[] eLbhX59K;
        public float[] eszJ2B0a;
        public Paint ivfTYNl;
        public DashPathEffect mTWLV;
        public Paint oZ7qYn;
        public Paint osx7Pl0E;
        public int oyaOvpOs;
        public int rJCQt16;
        public Paint rjljd6i;
        public Path zDWsfFRp;
        public float[] zPJpxWz;
        public final int qLLw0g = -21965;
        public final int q1ORKN = -2067046;
        public final int uTIfLNK0 = -13391360;
        public final int uYRSwDm = 1996488704;
        public final int yxejkub = 10;
        public Rect jAM6dcNA = new Rect();
        public boolean rtsRj = false;

        public XbU7b() {
            this.oyaOvpOs = 1;
            Paint paint = new Paint();
            this.ivfTYNl = paint;
            paint.setAntiAlias(true);
            this.ivfTYNl.setColor(-21965);
            this.ivfTYNl.setStrokeWidth(2.0f);
            Paint paint2 = this.ivfTYNl;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.osx7Pl0E = paint3;
            paint3.setAntiAlias(true);
            this.osx7Pl0E.setColor(-2067046);
            this.osx7Pl0E.setStrokeWidth(2.0f);
            this.osx7Pl0E.setStyle(style);
            Paint paint4 = new Paint();
            this.dUI84 = paint4;
            paint4.setAntiAlias(true);
            this.dUI84.setColor(-13391360);
            this.dUI84.setStrokeWidth(2.0f);
            this.dUI84.setStyle(style);
            Paint paint5 = new Paint();
            this.oZ7qYn = paint5;
            paint5.setAntiAlias(true);
            this.oZ7qYn.setColor(-13391360);
            this.oZ7qYn.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.zPJpxWz = new float[8];
            Paint paint6 = new Paint();
            this.rjljd6i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.mTWLV = dashPathEffect;
            this.dUI84.setPathEffect(dashPathEffect);
            this.eLbhX59K = new float[100];
            this.aXYSYCVY = new int[50];
            if (this.rtsRj) {
                this.ivfTYNl.setStrokeWidth(8.0f);
                this.rjljd6i.setStrokeWidth(8.0f);
                this.osx7Pl0E.setStrokeWidth(8.0f);
                this.oyaOvpOs = 4;
            }
        }

        public void aXYSYCVY(Canvas canvas, int i10, int i11, VVpVRy vVpVRy) {
            if (i10 == 4) {
                zDWsfFRp(canvas);
            }
            if (i10 == 2) {
                dUI84(canvas);
            }
            if (i10 == 3) {
                ivfTYNl(canvas);
            }
            eLbhX59K(canvas);
            qLLw0g(canvas, i10, i11, vVpVRy);
        }

        public final void dUI84(Canvas canvas) {
            float[] fArr = this.eszJ2B0a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.dUI84);
        }

        public final void eLbhX59K(Canvas canvas) {
            canvas.drawLines(this.eszJ2B0a, this.ivfTYNl);
        }

        public void eszJ2B0a(Canvas canvas, HashMap map, int i10, int i11) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.vskcqLTQ) + p497q7.SFMiYa.COLON + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.oZ7qYn);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.ivfTYNl);
            }
            for (VVpVRy vVpVRy : map.values()) {
                int iUTIfLNK0 = vVpVRy.uTIfLNK0();
                if (i11 > 0 && iUTIfLNK0 == 0) {
                    iUTIfLNK0 = 1;
                }
                if (iUTIfLNK0 != 0) {
                    this.rJCQt16 = vVpVRy.eLbhX59K(this.eLbhX59K, this.aXYSYCVY);
                    if (iUTIfLNK0 >= 1) {
                        int i12 = i10 / 16;
                        float[] fArr = this.eszJ2B0a;
                        if (fArr == null || fArr.length != i12 * 2) {
                            this.eszJ2B0a = new float[i12 * 2];
                            this.zDWsfFRp = new Path();
                        }
                        int i13 = this.oyaOvpOs;
                        canvas.translate(i13, i13);
                        this.ivfTYNl.setColor(1996488704);
                        this.rjljd6i.setColor(1996488704);
                        this.osx7Pl0E.setColor(1996488704);
                        this.dUI84.setColor(1996488704);
                        vVpVRy.zDWsfFRp(this.eszJ2B0a, i12);
                        aXYSYCVY(canvas, iUTIfLNK0, this.rJCQt16, vVpVRy);
                        this.ivfTYNl.setColor(-21965);
                        this.osx7Pl0E.setColor(-2067046);
                        this.rjljd6i.setColor(-2067046);
                        this.dUI84.setColor(-13391360);
                        int i14 = this.oyaOvpOs;
                        canvas.translate(-i14, -i14);
                        aXYSYCVY(canvas, iUTIfLNK0, this.rJCQt16, vVpVRy);
                        if (iUTIfLNK0 == 5) {
                            zPJpxWz(canvas, vVpVRy);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public final void ivfTYNl(Canvas canvas) {
            float[] fArr = this.eszJ2B0a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.dUI84);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.dUI84);
        }

        public final void oZ7qYn(Canvas canvas, float f10, float f11) {
            float[] fArr = this.eszJ2B0a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            q1ORKN(str, this.oZ7qYn);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.jAM6dcNA.width() / 2), -20.0f, this.oZ7qYn);
            canvas.drawLine(f10, f11, f19, f20, this.dUI84);
        }

        public final void osx7Pl0E(Canvas canvas, float f10, float f11) {
            float[] fArr = this.eszJ2B0a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            q1ORKN(str, this.oZ7qYn);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.jAM6dcNA.width() / 2)) + fMin, f11 - 20.0f, this.oZ7qYn);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.dUI84);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            q1ORKN(str2, this.oZ7qYn);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.jAM6dcNA.height() / 2)), this.oZ7qYn);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.dUI84);
        }

        public void q1ORKN(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.jAM6dcNA);
        }

        public final void qLLw0g(Canvas canvas, int i10, int i11, VVpVRy vVpVRy) {
            int width;
            int height;
            View view = vVpVRy.aXYSYCVY;
            if (view != null) {
                width = view.getWidth();
                height = vVpVRy.aXYSYCVY.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i12 = 1; i12 < i11 - 1; i12++) {
                if (i10 != 4 || this.aXYSYCVY[i12 - 1] != 0) {
                    float[] fArr = this.eLbhX59K;
                    int i13 = i12 * 2;
                    float f10 = fArr[i13];
                    float f11 = fArr[i13 + 1];
                    this.zDWsfFRp.reset();
                    this.zDWsfFRp.moveTo(f10, f11 + 10.0f);
                    this.zDWsfFRp.lineTo(f10 + 10.0f, f11);
                    this.zDWsfFRp.lineTo(f10, f11 - 10.0f);
                    this.zDWsfFRp.lineTo(f10 - 10.0f, f11);
                    this.zDWsfFRp.close();
                    int i14 = i12 - 1;
                    vVpVRy.rJCQt16(i14);
                    if (i10 == 4) {
                        int i15 = this.aXYSYCVY[i14];
                        if (i15 == 1) {
                            oZ7qYn(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 0) {
                            osx7Pl0E(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 2) {
                            rjljd6i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.zDWsfFRp, this.rjljd6i);
                    }
                    if (i10 == 2) {
                        oZ7qYn(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 3) {
                        osx7Pl0E(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 6) {
                        rjljd6i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.zDWsfFRp, this.rjljd6i);
                }
            }
            float[] fArr2 = this.eszJ2B0a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.osx7Pl0E);
                float[] fArr3 = this.eszJ2B0a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.osx7Pl0E);
            }
        }

        public final void rjljd6i(Canvas canvas, float f10, float f11, int i10, int i11) {
            String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i10))) + 0.5d)) / 100.0f);
            q1ORKN(str, this.oZ7qYn);
            canvas.drawText(str, ((f10 / 2.0f) - (this.jAM6dcNA.width() / 2)) + 0.0f, f11 - 20.0f, this.oZ7qYn);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.dUI84);
            String str2 = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i11))) + 0.5d)) / 100.0f);
            q1ORKN(str2, this.oZ7qYn);
            canvas.drawText(str2, 5.0f + f10, 0.0f - ((f11 / 2.0f) - (this.jAM6dcNA.height() / 2)), this.oZ7qYn);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.dUI84);
        }

        public final void zDWsfFRp(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.rJCQt16; i10++) {
                int i11 = this.aXYSYCVY[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                dUI84(canvas);
            }
            if (z11) {
                ivfTYNl(canvas);
            }
        }

        public final void zPJpxWz(Canvas canvas, VVpVRy vVpVRy) {
            this.zDWsfFRp.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                vVpVRy.ivfTYNl(i10 / 50, this.zPJpxWz, 0);
                Path path = this.zDWsfFRp;
                float[] fArr = this.zPJpxWz;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.zDWsfFRp;
                float[] fArr2 = this.zPJpxWz;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.zDWsfFRp;
                float[] fArr3 = this.zPJpxWz;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.zDWsfFRp;
                float[] fArr4 = this.zPJpxWz;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.zDWsfFRp.close();
            }
            this.ivfTYNl.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.zDWsfFRp, this.ivfTYNl);
            canvas.translate(-2.0f, -2.0f);
            this.ivfTYNl.setColor(-65536);
            canvas.drawPath(this.zDWsfFRp, this.ivfTYNl);
        }
    }

    public MotionLayout(Context context) {
        super(context);
        this.gmzPK = null;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = -1;
        this.fdmP9GD = -1;
        this.vskcqLTQ = -1;
        this.pz7TsV = 0;
        this.dNE3s = 0;
        this.i2VlO = true;
        this.zigsCJW = new HashMap();
        this.ca3iT = 0L;
        this.bBHqyf = 1.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0.0f;
        this.ytgMq = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.lxTJQA = 0;
        this.unpHX = false;
        this.jac3rpKK = new lmnzse.AAnYcst();
        this.egwiL = new N1vNRFSd();
        this.tEbMphw = true;
        this.mmRtg = false;
        this.qfNLGfG = false;
        this.iKLSkMU1 = null;
        this.pl7gz = null;
        this.dUMDR3 = null;
        this.utI2b6 = null;
        this.qIFPdAS = 0;
        this.rIHX3 = -1L;
        this.rVVCuD = 0.0f;
        this.jG3Kcwxd = 0;
        this.pLwVUFgf = 0.0f;
        this.x7Pg0Y = false;
        this.lMYBjm1Z = false;
        this.t6vEnjR = new gyka8qtx.LNd998w();
        this.gCEutX = false;
        this.rpQQ1bZ = null;
        this.j22Ow9vN = null;
        this.e6J7pX = 0;
        this.n9X1Hwmn = false;
        this.fUgw8K = 0;
        this.vuQglJb = new HashMap();
        this.mMP995 = new Rect();
        this.v5dmPkk = false;
        this.qOG2riO = Bv3FS.UNDEFINED;
        this.b1ifR025 = new W7Cnq5();
        this.jLPNJQ = false;
        this.x1WJE9FH = new RectF();
        this.vdTItb1 = null;
        this.cVvgdo = null;
        this.d2pAT = new ArrayList();
        wZvYQ(null);
    }

    private void wZvYQ(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR;
        cb8NZGY = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.XbU7b.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_layoutDescription) {
                    this.njNibPNp = new androidx.constraintlayout.motion.widget.MY3jR(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_currentState) {
                    this.fdmP9GD = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_motionProgress) {
                    this.ytgMq = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.qLTwSRg = true;
                } else if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_applyMotionScene) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_showPaths) {
                    if (this.lxTJQA == 0) {
                        this.lxTJQA = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == androidx.constraintlayout.widget.XbU7b.MotionLayout_motionDebug) {
                    this.lxTJQA = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.njNibPNp = null;
            }
        }
        if (this.lxTJQA != 0) {
            d3penA();
        }
        if (this.fdmP9GD != -1 || (mY3jR = this.njNibPNp) == null) {
            return;
        }
        this.fdmP9GD = mY3jR.fk0tr();
        this.xINpNt2d = this.njNibPNp.fk0tr();
        this.vskcqLTQ = this.njNibPNp.rJCQt16();
    }

    public static boolean zgyCN88q(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < 0.0f;
    }

    public void aNB31q(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(getChildAt(i10));
            if (vVpVRy != null) {
                vVpVRy.osx7Pl0E(z10);
            }
        }
    }

    public void ajI4U(int i10, int i11, int i12, int i13) {
        androidx.constraintlayout.widget.GU39Hcg gU39Hcg;
        int iEszJ2B0a;
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null && (gU39Hcg = mY3jR.aXYSYCVY) != null && (iEszJ2B0a = gU39Hcg.eszJ2B0a(this.fdmP9GD, i10, i11, i12)) != -1) {
            i10 = iEszJ2B0a;
        }
        int i14 = this.fdmP9GD;
        if (i14 == i10) {
            return;
        }
        if (this.xINpNt2d == i10) {
            z3luKc(0.0f);
            if (i13 > 0) {
                this.bBHqyf = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.vskcqLTQ == i10) {
            z3luKc(1.0f);
            if (i13 > 0) {
                this.bBHqyf = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.vskcqLTQ = i10;
        if (i14 != -1) {
            setTransition(i14, i10);
            z3luKc(1.0f);
            this.cOkM2 = 0.0f;
            gbFHS2();
            if (i13 > 0) {
                this.bBHqyf = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.unpHX = false;
        this.ytgMq = 1.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0.0f;
        this.sRtu3PUY = getNanoTime();
        this.ca3iT = getNanoTime();
        this.lw3QOa = false;
        this.vo5p9AUA = null;
        if (i13 == -1) {
            this.bBHqyf = this.njNibPNp.mTWLV() / 1000.0f;
        }
        this.xINpNt2d = -1;
        this.njNibPNp.jNLC3lHE(-1, this.vskcqLTQ);
        SparseArray sparseArray = new SparseArray();
        if (i13 == 0) {
            this.bBHqyf = this.njNibPNp.mTWLV() / 1000.0f;
        } else if (i13 > 0) {
            this.bBHqyf = i13 / 1000.0f;
        }
        int childCount = getChildCount();
        this.zigsCJW.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.zigsCJW.put(childAt, new VVpVRy(childAt));
            sparseArray.put(childAt.getId(), (VVpVRy) this.zigsCJW.get(childAt));
        }
        this.qLTwSRg = true;
        this.b1ifR025.ivfTYNl(this.mLayoutWidget, null, this.njNibPNp.q1ORKN(i10));
        pXVfQS();
        this.b1ifR025.eszJ2B0a();
        ydGaB1bU();
        int width = getWidth();
        int height = getHeight();
        if (this.dUMDR3 != null) {
            for (int i16 = 0; i16 < childCount; i16++) {
                VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(getChildAt(i16));
                if (vVpVRy != null) {
                    this.njNibPNp.oyaOvpOs(vVpVRy);
                }
            }
            Iterator it2 = this.dUMDR3.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).wtGiK9b(this, this.zigsCJW);
            }
            for (int i17 = 0; i17 < childCount; i17++) {
                VVpVRy vVpVRy2 = (VVpVRy) this.zigsCJW.get(getChildAt(i17));
                if (vVpVRy2 != null) {
                    vVpVRy2.ceTXybVl(width, height, this.bBHqyf, getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < childCount; i18++) {
                VVpVRy vVpVRy3 = (VVpVRy) this.zigsCJW.get(getChildAt(i18));
                if (vVpVRy3 != null) {
                    this.njNibPNp.oyaOvpOs(vVpVRy3);
                    vVpVRy3.ceTXybVl(width, height, this.bBHqyf, getNanoTime());
                }
            }
        }
        float fGA0EO = this.njNibPNp.gA0EO();
        if (fGA0EO != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i19 = 0; i19 < childCount; i19++) {
                VVpVRy vVpVRy4 = (VVpVRy) this.zigsCJW.get(getChildAt(i19));
                float fYxejkub = vVpVRy4.yxejkub() + vVpVRy4.uYRSwDm();
                fMin = Math.min(fMin, fYxejkub);
                fMax = Math.max(fMax, fYxejkub);
            }
            for (int i20 = 0; i20 < childCount; i20++) {
                VVpVRy vVpVRy5 = (VVpVRy) this.zigsCJW.get(getChildAt(i20));
                float fUYRSwDm = vVpVRy5.uYRSwDm();
                float fYxejkub2 = vVpVRy5.yxejkub();
                vVpVRy5.yxejkub = 1.0f / (1.0f - fGA0EO);
                vVpVRy5.uYRSwDm = fGA0EO - ((((fUYRSwDm + fYxejkub2) - fMin) * fGA0EO) / (fMax - fMin));
            }
        }
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0.0f;
        this.qLTwSRg = true;
        invalidate();
    }

    public boolean akPTh9t() {
        return this.i2VlO;
    }

    public final void baBvqf() {
        int childCount = getChildCount();
        this.b1ifR025.eszJ2B0a();
        this.qLTwSRg = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), (VVpVRy) this.zigsCJW.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iZPJpxWz = this.njNibPNp.zPJpxWz();
        if (iZPJpxWz != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(getChildAt(i12));
                if (vVpVRy != null) {
                    vVpVRy.jdF33N(iZPJpxWz);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.zigsCJW.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            VVpVRy vVpVRy2 = (VVpVRy) this.zigsCJW.get(getChildAt(i14));
            if (vVpVRy2.oZ7qYn() != -1) {
                sparseBooleanArray.put(vVpVRy2.oZ7qYn(), true);
                iArr[i13] = vVpVRy2.oZ7qYn();
                i13++;
            }
        }
        if (this.dUMDR3 != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                VVpVRy vVpVRy3 = (VVpVRy) this.zigsCJW.get(findViewById(iArr[i15]));
                if (vVpVRy3 != null) {
                    this.njNibPNp.oyaOvpOs(vVpVRy3);
                }
            }
            Iterator it2 = this.dUMDR3.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).wtGiK9b(this, this.zigsCJW);
            }
            for (int i16 = 0; i16 < i13; i16++) {
                VVpVRy vVpVRy4 = (VVpVRy) this.zigsCJW.get(findViewById(iArr[i16]));
                if (vVpVRy4 != null) {
                    vVpVRy4.ceTXybVl(width, height, this.bBHqyf, getNanoTime());
                }
            }
        } else {
            for (int i17 = 0; i17 < i13; i17++) {
                VVpVRy vVpVRy5 = (VVpVRy) this.zigsCJW.get(findViewById(iArr[i17]));
                if (vVpVRy5 != null) {
                    this.njNibPNp.oyaOvpOs(vVpVRy5);
                    vVpVRy5.ceTXybVl(width, height, this.bBHqyf, getNanoTime());
                }
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            VVpVRy vVpVRy6 = (VVpVRy) this.zigsCJW.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && vVpVRy6 != null) {
                this.njNibPNp.oyaOvpOs(vVpVRy6);
                vVpVRy6.ceTXybVl(width, height, this.bBHqyf, getNanoTime());
            }
        }
        float fGA0EO = this.njNibPNp.gA0EO();
        if (fGA0EO != 0.0f) {
            boolean z10 = ((double) fGA0EO) < 0.0d;
            float fAbs = Math.abs(fGA0EO);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i19 = 0; i19 < childCount; i19++) {
                VVpVRy vVpVRy7 = (VVpVRy) this.zigsCJW.get(getChildAt(i19));
                if (!Float.isNaN(vVpVRy7.uTIfLNK0)) {
                    for (int i20 = 0; i20 < childCount; i20++) {
                        VVpVRy vVpVRy8 = (VVpVRy) this.zigsCJW.get(getChildAt(i20));
                        if (!Float.isNaN(vVpVRy8.uTIfLNK0)) {
                            fMin = Math.min(fMin, vVpVRy8.uTIfLNK0);
                            fMax = Math.max(fMax, vVpVRy8.uTIfLNK0);
                        }
                    }
                    while (i10 < childCount) {
                        VVpVRy vVpVRy9 = (VVpVRy) this.zigsCJW.get(getChildAt(i10));
                        if (!Float.isNaN(vVpVRy9.uTIfLNK0)) {
                            vVpVRy9.yxejkub = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                vVpVRy9.uYRSwDm = fAbs - (((fMax - vVpVRy9.uTIfLNK0) / (fMax - fMin)) * fAbs);
                            } else {
                                vVpVRy9.uYRSwDm = fAbs - (((vVpVRy9.uTIfLNK0 - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i10++;
                    }
                    return;
                }
                float fUYRSwDm = vVpVRy7.uYRSwDm();
                float fYxejkub = vVpVRy7.yxejkub();
                float f10 = z10 ? fYxejkub - fUYRSwDm : fYxejkub + fUYRSwDm;
                fMin2 = Math.min(fMin2, f10);
                fMax2 = Math.max(fMax2, f10);
            }
            while (i10 < childCount) {
                VVpVRy vVpVRy10 = (VVpVRy) this.zigsCJW.get(getChildAt(i10));
                float fUYRSwDm2 = vVpVRy10.uYRSwDm();
                float fYxejkub2 = vVpVRy10.yxejkub();
                float f11 = z10 ? fYxejkub2 - fUYRSwDm2 : fYxejkub2 + fUYRSwDm2;
                vVpVRy10.yxejkub = 1.0f / (1.0f - fAbs);
                vVpVRy10.uYRSwDm = fAbs - (((f11 - fMin2) * fAbs) / (fMax2 - fMin2));
                i10++;
            }
        }
    }

    public androidx.constraintlayout.motion.widget.MY3jR.AAnYcst bzHsCEa(int i10) {
        return this.njNibPNp.z3luKc(i10);
    }

    public final boolean ceTXybVl(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f10, f11);
        if (this.cVvgdo == null) {
            this.cVvgdo = new Matrix();
        }
        matrix.invert(this.cVvgdo);
        motionEventObtain.transform(this.cVvgdo);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    public void cn2fu() {
        z3luKc(0.0f);
    }

    public final void d3penA() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return;
        }
        int iFk0tr = mY3jR.fk0tr();
        androidx.constraintlayout.motion.widget.MY3jR mY3jR2 = this.njNibPNp;
        f4bPf(iFk0tr, mY3jR2.q1ORKN(mY3jR2.fk0tr()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst : this.njNibPNp.yxejkub()) {
            androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst2 = this.njNibPNp.eLbhX59K;
            myMyVU(aAnYcst);
            int iETQUrp = aAnYcst.eTQUrp();
            int iEImdmIyv = aAnYcst.eImdmIyv();
            etmafb.MY3jR.eLbhX59K(getContext(), iETQUrp);
            etmafb.MY3jR.eLbhX59K(getContext(), iEImdmIyv);
            sparseIntArray.get(iETQUrp);
            sparseIntArray2.get(iEImdmIyv);
            sparseIntArray.put(iETQUrp, iEImdmIyv);
            sparseIntArray2.put(iEImdmIyv, iETQUrp);
            this.njNibPNp.q1ORKN(iETQUrp);
            this.njNibPNp.q1ORKN(iEImdmIyv);
        }
    }

    public final void dhljW() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.nhkrxQ == null && ((copyOnWriteArrayList = this.utI2b6) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.x7Pg0Y = false;
        for (Integer num : this.d2pAT) {
            Lx1jI lx1jI = this.nhkrxQ;
            if (lx1jI != null) {
                lx1jI.aXYSYCVY(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.utI2b6;
            if (copyOnWriteArrayList2 != null) {
                Iterator it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    ((Lx1jI) it2.next()).aXYSYCVY(this, num.intValue());
                }
            }
        }
        this.d2pAT.clear();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        androidx.constraintlayout.motion.widget.LNd998w lNd998w;
        ArrayList arrayList = this.dUMDR3;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).nyeBEo(canvas);
            }
        }
        fIz14cTt(false);
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null && (lNd998w = mY3jR.rtsRj) != null) {
            lNd998w.eLbhX59K();
        }
        super.dispatchDraw(canvas);
        if (this.njNibPNp == null) {
            return;
        }
        if ((this.lxTJQA & 1) == 1 && !isInEditMode()) {
            this.qIFPdAS++;
            long nanoTime = getNanoTime();
            long j10 = this.rIHX3;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.rVVCuD = ((int) ((this.qIFPdAS / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.qIFPdAS = 0;
                    this.rIHX3 = nanoTime;
                }
            } else {
                this.rIHX3 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.rVVCuD + " fps " + etmafb.MY3jR.ivfTYNl(this, this.xINpNt2d) + " -> ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(etmafb.MY3jR.ivfTYNl(this, this.vskcqLTQ));
            sb2.append(" (progress: ");
            sb2.append(progress);
            sb2.append(" ) state=");
            int i10 = this.fdmP9GD;
            sb2.append(i10 == -1 ? "undefined" : etmafb.MY3jR.ivfTYNl(this, i10));
            String string = sb2.toString();
            paint.setColor(p497q7.SFMiYa.QR_KEY_BLACK);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.lxTJQA > 1) {
            if (this.c7YX1WU9 == null) {
                this.c7YX1WU9 = new XbU7b();
            }
            this.c7YX1WU9.eszJ2B0a(canvas, this.zigsCJW, this.njNibPNp.mTWLV(), this.lxTJQA);
        }
        ArrayList arrayList2 = this.dUMDR3;
        if (arrayList2 != null) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((MotionHelper) it3.next()).eTQUrp(canvas);
            }
        }
    }

    public void e13FQ6(int i10, int i11, int i12) {
        ajI4U(i10, i11, i12, -1);
    }

    public boolean egsKh(int i10, VVpVRy vVpVRy) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            return mY3jR.dUI84(i10, vVpVRy);
        }
        return false;
    }

    public final void f4bPf(int i10, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8) {
        etmafb.MY3jR.eLbhX59K(getContext(), i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (rfq3aa8.eTQUrp(childAt.getId()) == null) {
                etmafb.MY3jR.zDWsfFRp(childAt);
            }
        }
        int[] iArrWtGiK9b = rfq3aa8.wtGiK9b();
        for (int i12 = 0; i12 < iArrWtGiK9b.length; i12++) {
            int i13 = iArrWtGiK9b[i12];
            etmafb.MY3jR.eLbhX59K(getContext(), i13);
            findViewById(iArrWtGiK9b[i12]);
            rfq3aa8.nyeBEo(i13);
            rfq3aa8.z3luKc(i13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:180:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
  0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public void fIz14cTt(boolean z10) {
        boolean z11;
        char c10;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i10;
        int i11;
        int i12;
        int i13;
        View childAt;
        VVpVRy vVpVRy;
        boolean z12;
        if (this.sRtu3PUY == -1) {
            this.sRtu3PUY = getNanoTime();
        }
        float f10 = this.cOkM2;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.fdmP9GD = -1;
        }
        boolean z13 = false;
        if (this.qfNLGfG || (this.qLTwSRg && (z10 || this.ytgMq != f10))) {
            float fSignum = Math.signum(this.ytgMq - f10);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.vo5p9AUA;
            float f11 = !(interpolator3 instanceof SFMiYa) ? (((nanoTime2 - this.sRtu3PUY) * fSignum) * 1.0E-9f) / this.bBHqyf : 0.0f;
            float f12 = this.cOkM2 + f11;
            if (this.lw3QOa) {
                f12 = this.ytgMq;
            }
            if ((fSignum <= 0.0f || f12 < this.ytgMq) && (fSignum > 0.0f || f12 > this.ytgMq)) {
                z11 = false;
            } else {
                f12 = this.ytgMq;
                this.qLTwSRg = false;
                z11 = true;
            }
            this.cOkM2 = f12;
            this.xnFvJEz = f12;
            this.sRtu3PUY = nanoTime2;
            if (interpolator3 == null || z11) {
                this.zYD7SXW6 = f11;
            } else {
                if (this.unpHX) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.ca3iT) * 1.0E-9f);
                    Interpolator interpolator4 = this.vo5p9AUA;
                    lmnzse.AAnYcst aAnYcst = this.jac3rpKK;
                    c10 = interpolator4 == aAnYcst ? aAnYcst.eLbhX59K() ? (char) 2 : (char) 1 : (char) 0;
                    this.cOkM2 = interpolation2;
                    this.sRtu3PUY = nanoTime2;
                    Interpolator interpolator5 = this.vo5p9AUA;
                    if (interpolator5 instanceof SFMiYa) {
                        float fEszJ2B0a = ((SFMiYa) interpolator5).eszJ2B0a();
                        this.zYD7SXW6 = fEszJ2B0a;
                        if (Math.abs(fEszJ2B0a) * this.bBHqyf <= 1.0E-5f && c10 == 2) {
                            this.qLTwSRg = false;
                        }
                        if (fEszJ2B0a > 0.0f && interpolation2 >= 1.0f) {
                            this.cOkM2 = 1.0f;
                            this.qLTwSRg = false;
                            interpolation2 = 1.0f;
                        }
                        if (fEszJ2B0a >= 0.0f || interpolation2 > 0.0f) {
                            f12 = interpolation2;
                        } else {
                            this.cOkM2 = 0.0f;
                            this.qLTwSRg = false;
                            f12 = 0.0f;
                        }
                    } else {
                        f12 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f12);
                    Interpolator interpolator6 = this.vo5p9AUA;
                    if (interpolator6 instanceof SFMiYa) {
                        this.zYD7SXW6 = ((SFMiYa) interpolator6).eszJ2B0a();
                    } else {
                        this.zYD7SXW6 = ((interpolator6.getInterpolation(f12 + f11) - interpolation3) * fSignum) / f11;
                    }
                    f12 = interpolation3;
                }
                if (Math.abs(this.zYD7SXW6) > 1.0E-5f) {
                    setState(Bv3FS.MOVING);
                }
                if (c10 != 1) {
                    if ((fSignum <= 0.0f && f12 >= this.ytgMq) || (fSignum <= 0.0f && f12 <= this.ytgMq)) {
                        f12 = this.ytgMq;
                        this.qLTwSRg = false;
                    }
                    if (f12 < 1.0f || f12 <= 0.0f) {
                        this.qLTwSRg = false;
                        setState(Bv3FS.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.qfNLGfG = false;
                nanoTime = getNanoTime();
                this.pJRO5 = f12;
                interpolator = this.gmzPK;
                if (interpolator == null) {
                    interpolation = f12;
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                }
                interpolator2 = this.gmzPK;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.bBHqyf) + f12);
                    this.zYD7SXW6 = interpolation4;
                    this.zYD7SXW6 = interpolation4 - this.gmzPK.getInterpolation(f12);
                }
                for (i10 = 0; i10 < childCount; i10++) {
                    childAt = getChildAt(i10);
                    vVpVRy = (VVpVRy) this.zigsCJW.get(childAt);
                    if (vVpVRy != null) {
                        this.qfNLGfG |= vVpVRy.c1pvtY(childAt, interpolation, nanoTime, this.t6vEnjR);
                    }
                }
                boolean z14 = (fSignum <= 0.0f && f12 >= this.ytgMq) || (fSignum <= 0.0f && f12 <= this.ytgMq);
                if (!this.qfNLGfG && !this.qLTwSRg && z14) {
                    setState(Bv3FS.FINISHED);
                }
                if (this.lMYBjm1Z) {
                    requestLayout();
                }
                this.qfNLGfG = (!z14) | this.qfNLGfG;
                if (f12 <= 0.0f && (i13 = this.xINpNt2d) != -1 && this.fdmP9GD != i13) {
                    this.fdmP9GD = i13;
                    this.njNibPNp.q1ORKN(i13).dUI84(this);
                    setState(Bv3FS.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                    i11 = this.fdmP9GD;
                    i12 = this.vskcqLTQ;
                    if (i11 != i12) {
                        this.fdmP9GD = i12;
                        this.njNibPNp.q1ORKN(i12).dUI84(this);
                        setState(Bv3FS.FINISHED);
                        z13 = true;
                    }
                }
                if (!this.qfNLGfG || this.qLTwSRg) {
                    invalidate();
                } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                    setState(Bv3FS.FINISHED);
                }
                if (!this.qfNLGfG && !this.qLTwSRg && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                    htsFy();
                }
            }
            c10 = 0;
            if (Math.abs(this.zYD7SXW6) > 1.0E-5f) {
                setState(Bv3FS.MOVING);
            }
            if (c10 != 1) {
                if (fSignum <= 0.0f) {
                    f12 = this.ytgMq;
                    this.qLTwSRg = false;
                } else {
                    f12 = this.ytgMq;
                    this.qLTwSRg = false;
                }
                if (f12 < 1.0f) {
                    this.qLTwSRg = false;
                    setState(Bv3FS.FINISHED);
                } else {
                    this.qLTwSRg = false;
                    setState(Bv3FS.FINISHED);
                }
            }
            childCount = getChildCount();
            this.qfNLGfG = false;
            nanoTime = getNanoTime();
            this.pJRO5 = f12;
            interpolator = this.gmzPK;
            if (interpolator == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator.getInterpolation(f12);
            }
            interpolator2 = this.gmzPK;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.bBHqyf) + f12);
                this.zYD7SXW6 = interpolation5;
                this.zYD7SXW6 = interpolation5 - this.gmzPK.getInterpolation(f12);
            }
            while (i10 < childCount) {
                childAt = getChildAt(i10);
                vVpVRy = (VVpVRy) this.zigsCJW.get(childAt);
                if (vVpVRy != null) {
                    this.qfNLGfG |= vVpVRy.c1pvtY(childAt, interpolation, nanoTime, this.t6vEnjR);
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.qfNLGfG) {
                setState(Bv3FS.FINISHED);
            }
            if (this.lMYBjm1Z) {
                requestLayout();
            }
            this.qfNLGfG = (!z14) | this.qfNLGfG;
            if (f12 <= 0.0f) {
                this.fdmP9GD = i13;
                this.njNibPNp.q1ORKN(i13).dUI84(this);
                setState(Bv3FS.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                i11 = this.fdmP9GD;
                i12 = this.vskcqLTQ;
                if (i11 != i12) {
                    this.fdmP9GD = i12;
                    this.njNibPNp.q1ORKN(i12).dUI84(this);
                    setState(Bv3FS.FINISHED);
                    z13 = true;
                }
            }
            if (this.qfNLGfG) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.qfNLGfG) {
                htsFy();
            }
        }
        float f13 = this.cOkM2;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.fdmP9GD;
                int i15 = this.xINpNt2d;
                z12 = i14 == i15 ? z13 : true;
                this.fdmP9GD = i15;
            }
            this.jLPNJQ |= z13;
            if (z13 && !this.gCEutX) {
                requestLayout();
            }
            this.xnFvJEz = this.cOkM2;
        }
        int i16 = this.fdmP9GD;
        int i17 = this.vskcqLTQ;
        z12 = i16 == i17 ? z13 : true;
        this.fdmP9GD = i17;
        z13 = z12;
        this.jLPNJQ |= z13;
        if (z13) {
            requestLayout();
        }
        this.xnFvJEz = this.cOkM2;
    }

    public VVpVRy gOqrBax(int i10) {
        return (VVpVRy) this.zigsCJW.get(findViewById(i10));
    }

    public void gbFHS2() {
        z3luKc(1.0f);
        this.rpQQ1bZ = null;
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return null;
        }
        return mY3jR.uYRSwDm();
    }

    public int getCurrentState() {
        return this.fdmP9GD;
    }

    public ArrayList<androidx.constraintlayout.motion.widget.MY3jR.AAnYcst> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return null;
        }
        return mY3jR.yxejkub();
    }

    public etmafb.AAnYcst getDesignTool() {
        if (this.hPPIn == null) {
            this.hPPIn = new etmafb.AAnYcst(this);
        }
        return this.hPPIn;
    }

    public int getEndState() {
        return this.vskcqLTQ;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.cOkM2;
    }

    public androidx.constraintlayout.motion.widget.MY3jR getScene() {
        return this.njNibPNp;
    }

    public int getStartState() {
        return this.xINpNt2d;
    }

    public float getTargetPosition() {
        return this.ytgMq;
    }

    public Bundle getTransitionState() {
        if (this.fuOP47Cb == null) {
            this.fuOP47Cb = new JQAVH();
        }
        this.fuOP47Cb.eLbhX59K();
        return this.fuOP47Cb.aXYSYCVY();
    }

    public long getTransitionTimeMs() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            this.bBHqyf = mY3jR.mTWLV() / 1000.0f;
        }
        return (long) (this.bBHqyf * 1000.0f);
    }

    public float getVelocity() {
        return this.zYD7SXW6;
    }

    public void hOK23P5(int i10, float f10, float f11, float f12, float[] fArr) {
        HashMap map = this.zigsCJW;
        View viewById = getViewById(i10);
        VVpVRy vVpVRy = (VVpVRy) map.get(viewById);
        if (vVpVRy != null) {
            vVpVRy.q1ORKN(f10, f11, f12, fArr);
            float y10 = viewById.getY();
            this.gzG2nSGx = f10;
            this.aunfN = y10;
            return;
        }
        if (viewById != null) {
            viewById.getContext().getResources().getResourceName(i10);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i10);
    }

    public void htsFy() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return;
        }
        if (mY3jR.oZ7qYn(this, this.fdmP9GD)) {
            requestLayout();
            return;
        }
        int i10 = this.fdmP9GD;
        if (i10 != -1) {
            this.njNibPNp.osx7Pl0E(this, i10);
        }
        if (this.njNibPNp.oqgjooY()) {
            this.njNibPNp.wZvYQ();
        }
    }

    public void iQPti() {
        this.b1ifR025.ivfTYNl(this.mLayoutWidget, this.njNibPNp.q1ORKN(this.xINpNt2d), this.njNibPNp.q1ORKN(this.vskcqLTQ));
        pXVfQS();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public void jNLC3lHE(View view, float f10, float f11, float[] fArr, int i10) {
        float interpolation;
        float[] fArr2;
        float fEszJ2B0a = this.zYD7SXW6;
        float f12 = this.cOkM2;
        if (this.vo5p9AUA != null) {
            float fSignum = Math.signum(this.ytgMq - f12);
            float interpolation2 = this.vo5p9AUA.getInterpolation(this.cOkM2 + 1.0E-5f);
            interpolation = this.vo5p9AUA.getInterpolation(this.cOkM2);
            fEszJ2B0a = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.bBHqyf;
        } else {
            interpolation = f12;
        }
        Interpolator interpolator = this.vo5p9AUA;
        if (interpolator instanceof SFMiYa) {
            fEszJ2B0a = ((SFMiYa) interpolator).eszJ2B0a();
        }
        VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(view);
        if ((i10 & 1) == 0) {
            fArr2 = fArr;
            vVpVRy.jAM6dcNA(interpolation, view.getWidth(), view.getHeight(), f10, f11, fArr2);
        } else {
            fArr2 = fArr;
            vVpVRy.q1ORKN(interpolation, f10, f11, fArr2);
        }
        if (i10 < 2) {
            fArr2[0] = fArr2[0] * fEszJ2B0a;
            fArr2[1] = fArr2[1] * fEszJ2B0a;
        }
    }

    public final boolean kOOHmYh(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        if (!(view instanceof ViewGroup)) {
            z10 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (kOOHmYh((childAt.getLeft() + f10) - view.getScrollX(), (childAt.getTop() + f11) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            this.x1WJE9FH.set(f10, f11, (view.getRight() + f10) - view.getLeft(), (view.getBottom() + f11) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.x1WJE9FH.contains(motionEvent.getX(), motionEvent.getY())) && ceTXybVl(view, motionEvent, -f10, -f11)) {
                return true;
            }
        }
        return z10;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i10) {
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst;
        if (i10 == 0) {
            this.njNibPNp = null;
            return;
        }
        try {
            androidx.constraintlayout.motion.widget.MY3jR mY3jR = new androidx.constraintlayout.motion.widget.MY3jR(getContext(), this, i10);
            this.njNibPNp = mY3jR;
            if (this.fdmP9GD == -1) {
                this.fdmP9GD = mY3jR.fk0tr();
                this.xINpNt2d = this.njNibPNp.fk0tr();
                this.vskcqLTQ = this.njNibPNp.rJCQt16();
            }
            if (!isAttachedToWindow()) {
                this.njNibPNp = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.wF4dOnYr = display == null ? 0 : display.getRotation();
                androidx.constraintlayout.motion.widget.MY3jR mY3jR2 = this.njNibPNp;
                if (mY3jR2 != null) {
                    androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8Q1ORKN = mY3jR2.q1ORKN(this.fdmP9GD);
                    this.njNibPNp.hOK23P5(this);
                    ArrayList arrayList = this.dUMDR3;
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((MotionHelper) it2.next()).mK94T(this);
                        }
                    }
                    if (rfq3aa8Q1ORKN != null) {
                        rfq3aa8Q1ORKN.rjljd6i(this);
                    }
                    this.xINpNt2d = this.fdmP9GD;
                }
                htsFy();
                JQAVH jqavh = this.fuOP47Cb;
                if (jqavh != null) {
                    if (this.v5dmPkk) {
                        post(new MY3jR());
                        return;
                    } else {
                        jqavh.eszJ2B0a();
                        return;
                    }
                }
                androidx.constraintlayout.motion.widget.MY3jR mY3jR3 = this.njNibPNp;
                if (mY3jR3 == null || (aAnYcst = mY3jR3.eLbhX59K) == null || aAnYcst.c1pvtY() != 4) {
                    return;
                }
                gbFHS2();
                setState(Bv3FS.SETUP);
                setState(Bv3FS.MOVING);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    public final void m7KrVcu() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.nhkrxQ == null && ((copyOnWriteArrayList = this.utI2b6) == null || copyOnWriteArrayList.isEmpty())) || this.pLwVUFgf == this.xnFvJEz) {
            return;
        }
        if (this.jG3Kcwxd != -1) {
            Lx1jI lx1jI = this.nhkrxQ;
            if (lx1jI != null) {
                lx1jI.eLbhX59K(this, this.xINpNt2d, this.vskcqLTQ);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.utI2b6;
            if (copyOnWriteArrayList2 != null) {
                Iterator it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    ((Lx1jI) it2.next()).eLbhX59K(this, this.xINpNt2d, this.vskcqLTQ);
                }
            }
            this.x7Pg0Y = true;
        }
        this.jG3Kcwxd = -1;
        float f10 = this.xnFvJEz;
        this.pLwVUFgf = f10;
        Lx1jI lx1jI2 = this.nhkrxQ;
        if (lx1jI2 != null) {
            lx1jI2.eszJ2B0a(this, this.xINpNt2d, this.vskcqLTQ, f10);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.utI2b6;
        if (copyOnWriteArrayList3 != null) {
            Iterator it3 = copyOnWriteArrayList3.iterator();
            while (it3.hasNext()) {
                ((Lx1jI) it3.next()).eszJ2B0a(this, this.xINpNt2d, this.vskcqLTQ, this.xnFvJEz);
            }
        }
        this.x7Pg0Y = true;
    }

    public final void myMyVU(androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst) {
        aAnYcst.eTQUrp();
        aAnYcst.eImdmIyv();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    public void oFBLnx7(int i10, float f10, float f11) {
        float f12;
        if (this.njNibPNp == null || this.cOkM2 == f10) {
            return;
        }
        this.unpHX = true;
        this.ca3iT = getNanoTime();
        this.bBHqyf = this.njNibPNp.mTWLV() / 1000.0f;
        this.ytgMq = f10;
        this.qLTwSRg = true;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            if (i10 != 1 || i10 == 7) {
                f12 = 0.0f;
            } else {
                if (i10 == 2 || i10 == 6) {
                    f10 = 1.0f;
                }
                f12 = f10;
            }
            if (this.njNibPNp.qLLw0g() == 0) {
                this.jac3rpKK.aXYSYCVY(this.cOkM2, f12, f11, this.bBHqyf, this.njNibPNp.n84TFkA9(), this.njNibPNp.bsO5Vo());
            } else {
                this.jac3rpKK.zDWsfFRp(this.cOkM2, f12, f11, this.njNibPNp.nyeBEo(), this.njNibPNp.wtGiK9b(), this.njNibPNp.eTQUrp(), this.njNibPNp.jdF33N(), this.njNibPNp.mK94T());
            }
            int i11 = this.fdmP9GD;
            this.ytgMq = f12;
            this.fdmP9GD = i11;
            this.vo5p9AUA = this.jac3rpKK;
        } else if (i10 == 4) {
            this.egwiL.aXYSYCVY(f11, this.cOkM2, this.njNibPNp.n84TFkA9());
            this.vo5p9AUA = this.egwiL;
        } else if (i10 != 5) {
            if (i10 == 6 || i10 == 7) {
                if (i10 != 1) {
                    f12 = 0.0f;
                } else {
                    f12 = 0.0f;
                }
                if (this.njNibPNp.qLLw0g() == 0) {
                    this.jac3rpKK.aXYSYCVY(this.cOkM2, f12, f11, this.bBHqyf, this.njNibPNp.n84TFkA9(), this.njNibPNp.bsO5Vo());
                } else {
                    this.jac3rpKK.zDWsfFRp(this.cOkM2, f12, f11, this.njNibPNp.nyeBEo(), this.njNibPNp.wtGiK9b(), this.njNibPNp.eTQUrp(), this.njNibPNp.jdF33N(), this.njNibPNp.mK94T());
                }
                int i12 = this.fdmP9GD;
                this.ytgMq = f12;
                this.fdmP9GD = i12;
                this.vo5p9AUA = this.jac3rpKK;
            }
        } else if (zgyCN88q(f11, this.cOkM2, this.njNibPNp.n84TFkA9())) {
            this.egwiL.aXYSYCVY(f11, this.cOkM2, this.njNibPNp.n84TFkA9());
            this.vo5p9AUA = this.egwiL;
        } else {
            this.jac3rpKK.aXYSYCVY(this.cOkM2, f10, f11, this.bBHqyf, this.njNibPNp.n84TFkA9(), this.njNibPNp.bsO5Vo());
            this.zYD7SXW6 = 0.0f;
            int i13 = this.fdmP9GD;
            this.ytgMq = f10;
            this.fdmP9GD = i13;
            this.vo5p9AUA = this.jac3rpKK;
        }
        this.lw3QOa = false;
        this.ca3iT = getNanoTime();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.wF4dOnYr = display.getRotation();
        }
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null && (i10 = this.fdmP9GD) != -1) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8Q1ORKN = mY3jR.q1ORKN(i10);
            this.njNibPNp.hOK23P5(this);
            ArrayList arrayList = this.dUMDR3;
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((MotionHelper) it2.next()).mK94T(this);
                }
            }
            if (rfq3aa8Q1ORKN != null) {
                rfq3aa8Q1ORKN.rjljd6i(this);
            }
            this.xINpNt2d = this.fdmP9GD;
        }
        htsFy();
        JQAVH jqavh = this.fuOP47Cb;
        if (jqavh != null) {
            if (this.v5dmPkk) {
                post(new RFQ3AA8());
                return;
            } else {
                jqavh.eszJ2B0a();
                return;
            }
        }
        androidx.constraintlayout.motion.widget.MY3jR mY3jR2 = this.njNibPNp;
        if (mY3jR2 == null || (aAnYcst = mY3jR2.eLbhX59K) == null || aAnYcst.c1pvtY() != 4) {
            return;
        }
        gbFHS2();
        setState(Bv3FS.SETUP);
        setState(Bv3FS.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.AAnYcst aAnYcstNyeBEo;
        int iRJCQt16;
        RectF rectFMTWLV;
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null && this.i2VlO) {
            androidx.constraintlayout.motion.widget.LNd998w lNd998w = mY3jR.rtsRj;
            if (lNd998w != null) {
                lNd998w.oZ7qYn(motionEvent);
            }
            androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst = this.njNibPNp.eLbhX59K;
            if (aAnYcst != null && aAnYcst.wtGiK9b() && (aAnYcstNyeBEo = aAnYcst.nyeBEo()) != null && ((motionEvent.getAction() != 0 || (rectFMTWLV = aAnYcstNyeBEo.mTWLV(this, new RectF())) == null || rectFMTWLV.contains(motionEvent.getX(), motionEvent.getY())) && (iRJCQt16 = aAnYcstNyeBEo.rJCQt16()) != -1)) {
                View view = this.vdTItb1;
                if (view == null || view.getId() != iRJCQt16) {
                    this.vdTItb1 = findViewById(iRJCQt16);
                }
                View view2 = this.vdTItb1;
                if (view2 != null) {
                    this.x1WJE9FH.set(view2.getLeft(), this.vdTItb1.getTop(), this.vdTItb1.getRight(), this.vdTItb1.getBottom());
                    if (this.x1WJE9FH.contains(motionEvent.getX(), motionEvent.getY()) && !kOOHmYh(this.vdTItb1.getLeft(), this.vdTItb1.getTop(), this.vdTItb1, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.gCEutX = true;
        try {
            if (this.njNibPNp == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.gCEutX = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.rNBr2J6 != i14 || motionLayout.gWHlGdCk != i15) {
                    pXVfQS();
                    fIz14cTt(true);
                }
                motionLayout.rNBr2J6 = i14;
                motionLayout.gWHlGdCk = i15;
                motionLayout.vzUOf = i14;
                motionLayout.tsE7SX = i15;
                motionLayout.gCEutX = false;
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
        Throwable th4 = th;
        motionLayout.gCEutX = false;
        throw th4;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.njNibPNp == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.pz7TsV == i10 && this.dNE3s == i11) ? false : true;
        if (this.jLPNJQ) {
            this.jLPNJQ = false;
            htsFy();
            dhljW();
            z11 = true;
        }
        if (this.mDirtyHierarchy) {
            z11 = true;
        }
        this.pz7TsV = i10;
        this.dNE3s = i11;
        int iFk0tr = this.njNibPNp.fk0tr();
        int iRJCQt16 = this.njNibPNp.rJCQt16();
        if ((z11 || this.b1ifR025.osx7Pl0E(iFk0tr, iRJCQt16)) && this.xINpNt2d != -1) {
            super.onMeasure(i10, i11);
            this.b1ifR025.ivfTYNl(this.mLayoutWidget, this.njNibPNp.q1ORKN(iFk0tr), this.njNibPNp.q1ORKN(iRJCQt16));
            this.b1ifR025.oZ7qYn();
            this.b1ifR025.rjljd6i(iFk0tr, iRJCQt16);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.lMYBjm1Z || z10) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iAkPTh9t = this.mLayoutWidget.akPTh9t() + getPaddingLeft() + getPaddingRight();
            int iMK94T = this.mLayoutWidget.mK94T() + paddingTop;
            int i12 = this.cYUiV;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.fhDfH;
                iAkPTh9t = (int) (i13 + (this.pJRO5 * (this.w8CBmK - i13)));
                requestLayout();
            }
            int i14 = this.v89owQ;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.xKNXp;
                iMK94T = (int) (i15 + (this.pJRO5 * (this.yTL1Gt - i15)));
                requestLayout();
            }
            setMeasuredDimension(iAkPTh9t, iMK94T);
        }
        sVizei();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst;
        androidx.constraintlayout.motion.widget.AAnYcst aAnYcstNyeBEo;
        int iRJCQt16;
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null || (aAnYcst = mY3jR.eLbhX59K) == null || !aAnYcst.wtGiK9b()) {
            return;
        }
        int i13 = -1;
        if (!aAnYcst.wtGiK9b() || (aAnYcstNyeBEo = aAnYcst.nyeBEo()) == null || (iRJCQt16 = aAnYcstNyeBEo.rJCQt16()) == -1 || view.getId() == iRJCQt16) {
            if (mY3jR.sMxPLer()) {
                androidx.constraintlayout.motion.widget.AAnYcst aAnYcstNyeBEo2 = aAnYcst.nyeBEo();
                if (aAnYcstNyeBEo2 != null && (aAnYcstNyeBEo2.ivfTYNl() & 4) != 0) {
                    i13 = i11;
                }
                float f10 = this.xnFvJEz;
                if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i13)) {
                    return;
                }
            }
            if (aAnYcst.nyeBEo() != null && (aAnYcst.nyeBEo().ivfTYNl() & 1) != 0) {
                float fC1pvtY = mY3jR.c1pvtY(i10, i11);
                float f11 = this.cOkM2;
                if ((f11 <= 0.0f && fC1pvtY < 0.0f) || (f11 >= 1.0f && fC1pvtY > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new AAnYcst(this, view));
                    return;
                }
            }
            float f12 = this.xnFvJEz;
            long nanoTime = getNanoTime();
            float f13 = i10;
            this.iAc5tE = f13;
            float f14 = i11;
            this.jjhZYMmG = f14;
            this.kTQyJgB = (float) ((nanoTime - this.xDFeab8G) * 1.0E-9d);
            this.xDFeab8G = nanoTime;
            mY3jR.fIz14cTt(f13, f14);
            if (f12 != this.xnFvJEz) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            fIz14cTt(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.mmRtg = true;
        }
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.xDFeab8G = getNanoTime();
        this.kTQyJgB = 0.0f;
        this.iAc5tE = 0.0f;
        this.jjhZYMmG = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.bzHsCEa(isRtl());
        }
    }

    @Override // androidx.core.view.EY5bX
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst;
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        return (mY3jR == null || (aAnYcst = mY3jR.eLbhX59K) == null || aAnYcst.nyeBEo() == null || (this.njNibPNp.eLbhX59K.nyeBEo().ivfTYNl() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.EY5bX
    public void onStopNestedScroll(View view, int i10) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            float f10 = this.kTQyJgB;
            if (f10 == 0.0f) {
                return;
            }
            mY3jR.sVizei(this.iAc5tE / f10, this.jjhZYMmG / f10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null || !this.i2VlO || !mY3jR.oqgjooY()) {
            return super.onTouchEvent(motionEvent);
        }
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst = this.njNibPNp.eLbhX59K;
        if (aAnYcst != null && !aAnYcst.wtGiK9b()) {
            return super.onTouchEvent(motionEvent);
        }
        this.njNibPNp.m7KrVcu(motionEvent, getCurrentState(), this);
        if (this.njNibPNp.eLbhX59K.jdF33N(4)) {
            return this.njNibPNp.eLbhX59K.nyeBEo().jAM6dcNA();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.utI2b6 == null) {
                this.utI2b6 = new CopyOnWriteArrayList();
            }
            this.utI2b6.add(motionHelper);
            if (motionHelper.eImdmIyv()) {
                if (this.iKLSkMU1 == null) {
                    this.iKLSkMU1 = new ArrayList();
                }
                this.iKLSkMU1.add(motionHelper);
            }
            if (motionHelper.c1pvtY()) {
                if (this.pl7gz == null) {
                    this.pl7gz = new ArrayList();
                }
                this.pl7gz.add(motionHelper);
            }
            if (motionHelper.sMxPLer()) {
                if (this.dUMDR3 == null) {
                    this.dUMDR3 = new ArrayList();
                }
                this.dUMDR3.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.iKLSkMU1;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.pl7gz;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public GU39Hcg oqgjooY() {
        return HicDZW.osx7Pl0E();
    }

    public void pXVfQS() {
        this.b1ifR025.oZ7qYn();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    public void qCP0O(int i10) {
        if (isAttachedToWindow()) {
            e13FQ6(i10, -1, -1);
            return;
        }
        if (this.fuOP47Cb == null) {
            this.fuOP47Cb = new JQAVH();
        }
        this.fuOP47Cb.zDWsfFRp(i10);
    }

    public void rCZ0V(int i10, androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.yiLiUsMh(i10, rfq3aa8);
        }
        iQPti();
        if (this.fdmP9GD == i10) {
            rfq3aa8.rjljd6i(this);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR;
        androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst;
        if (!this.lMYBjm1Z && this.fdmP9GD == -1 && (mY3jR = this.njNibPNp) != null && (aAnYcst = mY3jR.eLbhX59K) != null) {
            int iMK94T = aAnYcst.mK94T();
            if (iMK94T == 0) {
                return;
            }
            if (iMK94T == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    ((VVpVRy) this.zigsCJW.get(getChildAt(i10))).mK94T();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void rrOpSI() {
        int iIntValue;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.nhkrxQ != null || ((copyOnWriteArrayList = this.utI2b6) != null && !copyOnWriteArrayList.isEmpty())) && this.jG3Kcwxd == -1) {
            this.jG3Kcwxd = this.fdmP9GD;
            if (this.d2pAT.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = this.d2pAT;
                iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i10 = this.fdmP9GD;
            if (iIntValue != i10 && i10 != -1) {
                this.d2pAT.add(Integer.valueOf(i10));
            }
        }
        dhljW();
        Runnable runnable = this.rpQQ1bZ;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.j22Ow9vN;
        if (iArr == null || this.e6J7pX <= 0) {
            return;
        }
        qCP0O(iArr[0]);
        int[] iArr2 = this.j22Ow9vN;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.e6J7pX--;
    }

    public final void sVizei() {
        boolean z10;
        float fSignum = Math.signum(this.ytgMq - this.cOkM2);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.vo5p9AUA;
        float interpolation = this.cOkM2 + (!(interpolator instanceof lmnzse.AAnYcst) ? (((nanoTime - this.sRtu3PUY) * fSignum) * 1.0E-9f) / this.bBHqyf : 0.0f);
        if (this.lw3QOa) {
            interpolation = this.ytgMq;
        }
        if ((fSignum <= 0.0f || interpolation < this.ytgMq) && (fSignum > 0.0f || interpolation > this.ytgMq)) {
            z10 = false;
        } else {
            interpolation = this.ytgMq;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            interpolation = this.unpHX ? interpolator.getInterpolation((nanoTime - this.ca3iT) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.ytgMq) || (fSignum <= 0.0f && interpolation <= this.ytgMq)) {
            interpolation = this.ytgMq;
        }
        this.pJRO5 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.gmzPK;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(childAt);
            if (vVpVRy != null) {
                vVpVRy.c1pvtY(childAt, f10, nanoTime2, this.t6vEnjR);
            }
        }
        if (this.lMYBjm1Z) {
            requestLayout();
        }
    }

    public void setDebugMode(int i10) {
        this.lxTJQA = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.v5dmPkk = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.i2VlO = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.njNibPNp != null) {
            setState(Bv3FS.MOVING);
            Interpolator interpolatorRtsRj = this.njNibPNp.rtsRj();
            if (interpolatorRtsRj != null) {
                setProgress(interpolatorRtsRj.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList arrayList = this.pl7gz;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((MotionHelper) this.pl7gz.get(i10)).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList arrayList = this.iKLSkMU1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((MotionHelper) this.iKLSkMU1.get(i10)).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.fuOP47Cb == null) {
                this.fuOP47Cb = new JQAVH();
            }
            this.fuOP47Cb.ivfTYNl(f10);
            this.fuOP47Cb.oZ7qYn(f11);
            return;
        }
        setProgress(f10);
        setState(Bv3FS.MOVING);
        this.zYD7SXW6 = f11;
        if (f11 != 0.0f) {
            z3luKc(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            z3luKc(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setScene(androidx.constraintlayout.motion.widget.MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
        mY3jR.bzHsCEa(isRtl());
        pXVfQS();
    }

    public void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.fdmP9GD = i10;
            return;
        }
        if (this.fuOP47Cb == null) {
            this.fuOP47Cb = new JQAVH();
        }
        this.fuOP47Cb.osx7Pl0E(i10);
        this.fuOP47Cb.zDWsfFRp(i10);
    }

    public void setState(Bv3FS bv3FS) {
        Bv3FS bv3FS2 = Bv3FS.FINISHED;
        if (bv3FS == bv3FS2 && this.fdmP9GD == -1) {
            return;
        }
        Bv3FS bv3FS3 = this.qOG2riO;
        this.qOG2riO = bv3FS;
        Bv3FS bv3FS4 = Bv3FS.MOVING;
        if (bv3FS3 == bv3FS4 && bv3FS == bv3FS4) {
            m7KrVcu();
        }
        int i10 = LNd998w.eszJ2B0a[bv3FS3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && bv3FS == bv3FS2) {
                rrOpSI();
                return;
            }
            return;
        }
        if (bv3FS == bv3FS4) {
            m7KrVcu();
        }
        if (bv3FS == bv3FS2) {
            rrOpSI();
        }
    }

    public void setTransition(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.fuOP47Cb == null) {
                this.fuOP47Cb = new JQAVH();
            }
            this.fuOP47Cb.osx7Pl0E(i10);
            this.fuOP47Cb.zDWsfFRp(i11);
            return;
        }
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            this.xINpNt2d = i10;
            this.vskcqLTQ = i11;
            mY3jR.jNLC3lHE(i10, i11);
            this.b1ifR025.ivfTYNl(this.mLayoutWidget, this.njNibPNp.q1ORKN(i10), this.njNibPNp.q1ORKN(i11));
            pXVfQS();
            this.cOkM2 = 0.0f;
            cn2fu();
        }
    }

    public void setTransitionDuration(int i10) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return;
        }
        mY3jR.gOqrBax(i10);
    }

    public void setTransitionListener(Lx1jI lx1jI) {
        this.nhkrxQ = lx1jI;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.fuOP47Cb == null) {
            this.fuOP47Cb = new JQAVH();
        }
        this.fuOP47Cb.dUI84(bundle);
        if (isAttachedToWindow()) {
            this.fuOP47Cb.eszJ2B0a();
        }
    }

    public void supclA(Runnable runnable) {
        z3luKc(1.0f);
        this.rpQQ1bZ = runnable;
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return etmafb.MY3jR.eLbhX59K(context, this.xINpNt2d) + "->" + etmafb.MY3jR.eLbhX59K(context, this.vskcqLTQ) + " (pos:" + this.cOkM2 + " Dpos/Dt:" + this.zYD7SXW6;
    }

    public final void ydGaB1bU() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            VVpVRy vVpVRy = (VVpVRy) this.zigsCJW.get(childAt);
            if (vVpVRy != null) {
                vVpVRy.gA0EO(childAt);
            }
        }
    }

    public androidx.constraintlayout.widget.RFQ3AA8 yiLiUsMh(int i10) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return null;
        }
        return mY3jR.q1ORKN(i10);
    }

    public void z3luKc(float f10) {
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR == null) {
            return;
        }
        float f11 = this.cOkM2;
        float f12 = this.xnFvJEz;
        if (f11 != f12 && this.lw3QOa) {
            this.cOkM2 = f12;
        }
        float f13 = this.cOkM2;
        if (f13 == f10) {
            return;
        }
        this.unpHX = false;
        this.ytgMq = f10;
        this.bBHqyf = mY3jR.mTWLV() / 1000.0f;
        setProgress(this.ytgMq);
        this.vo5p9AUA = null;
        this.gmzPK = this.njNibPNp.rtsRj();
        this.lw3QOa = false;
        this.ca3iT = getNanoTime();
        this.qLTwSRg = true;
        this.xnFvJEz = f13;
        this.cOkM2 = f13;
        invalidate();
    }

    public final Rect zlPyDfl(nxhfvpq.N1vNRFSd n1vNRFSd) {
        this.mMP995.top = n1vNRFSd.htsFy();
        this.mMP995.left = n1vNRFSd.oqgjooY();
        Rect rect = this.mMP995;
        int iAkPTh9t = n1vNRFSd.akPTh9t();
        Rect rect2 = this.mMP995;
        rect.right = iAkPTh9t + rect2.left;
        int iMK94T = n1vNRFSd.mK94T();
        Rect rect3 = this.mMP995;
        rect2.bottom = iMK94T + rect3.top;
        return rect3;
    }

    @Override // androidx.core.view.Qq2TyU2J
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.mmRtg || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.mmRtg = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i10, int i11, int i12) {
        setState(Bv3FS.SETUP);
        this.fdmP9GD = i10;
        this.xINpNt2d = -1;
        this.vskcqLTQ = -1;
        androidx.constraintlayout.widget.AAnYcst aAnYcst = this.mConstraintLayoutSpec;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp(i10, i11, i12);
            return;
        }
        androidx.constraintlayout.motion.widget.MY3jR mY3jR = this.njNibPNp;
        if (mY3jR != null) {
            mY3jR.q1ORKN(i10).rjljd6i(this);
        }
    }

    public void setProgress(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.fuOP47Cb == null) {
                this.fuOP47Cb = new JQAVH();
            }
            this.fuOP47Cb.ivfTYNl(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.cOkM2 == 1.0f && this.fdmP9GD == this.vskcqLTQ) {
                setState(Bv3FS.MOVING);
            }
            this.fdmP9GD = this.xINpNt2d;
            if (this.cOkM2 == 0.0f) {
                setState(Bv3FS.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.cOkM2 == 0.0f && this.fdmP9GD == this.xINpNt2d) {
                setState(Bv3FS.MOVING);
            }
            this.fdmP9GD = this.vskcqLTQ;
            if (this.cOkM2 == 1.0f) {
                setState(Bv3FS.FINISHED);
            }
        } else {
            this.fdmP9GD = -1;
            setState(Bv3FS.MOVING);
        }
        if (this.njNibPNp == null) {
            return;
        }
        this.lw3QOa = true;
        this.ytgMq = f10;
        this.xnFvJEz = f10;
        this.sRtu3PUY = -1L;
        this.ca3iT = -1L;
        this.vo5p9AUA = null;
        this.qLTwSRg = true;
        invalidate();
    }

    public void setTransition(int i10) {
        float f10;
        if (this.njNibPNp != null) {
            androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcstBzHsCEa = bzHsCEa(i10);
            this.xINpNt2d = aAnYcstBzHsCEa.eTQUrp();
            this.vskcqLTQ = aAnYcstBzHsCEa.eImdmIyv();
            if (!isAttachedToWindow()) {
                if (this.fuOP47Cb == null) {
                    this.fuOP47Cb = new JQAVH();
                }
                this.fuOP47Cb.osx7Pl0E(this.xINpNt2d);
                this.fuOP47Cb.zDWsfFRp(this.vskcqLTQ);
                return;
            }
            int i11 = this.fdmP9GD;
            if (i11 == this.xINpNt2d) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.vskcqLTQ ? 1.0f : Float.NaN;
            }
            this.njNibPNp.kOOHmYh(aAnYcstBzHsCEa);
            this.b1ifR025.ivfTYNl(this.mLayoutWidget, this.njNibPNp.q1ORKN(this.xINpNt2d), this.njNibPNp.q1ORKN(this.vskcqLTQ));
            pXVfQS();
            if (this.cOkM2 != f10) {
                if (f10 == 0.0f) {
                    aNB31q(true);
                    this.njNibPNp.q1ORKN(this.xINpNt2d).rjljd6i(this);
                } else if (f10 == 1.0f) {
                    aNB31q(false);
                    this.njNibPNp.q1ORKN(this.vskcqLTQ).rjljd6i(this);
                }
            }
            this.cOkM2 = Float.isNaN(f10) ? 0.0f : f10;
            if (Float.isNaN(f10)) {
                etmafb.MY3jR.aXYSYCVY();
                cn2fu();
            } else {
                setProgress(f10);
            }
        }
    }

    public void setTransition(androidx.constraintlayout.motion.widget.MY3jR.AAnYcst aAnYcst) {
        this.njNibPNp.kOOHmYh(aAnYcst);
        setState(Bv3FS.SETUP);
        if (this.fdmP9GD == this.njNibPNp.rJCQt16()) {
            this.cOkM2 = 1.0f;
            this.xnFvJEz = 1.0f;
            this.ytgMq = 1.0f;
        } else {
            this.cOkM2 = 0.0f;
            this.xnFvJEz = 0.0f;
            this.ytgMq = 0.0f;
        }
        this.sRtu3PUY = aAnYcst.jdF33N(1) ? -1L : getNanoTime();
        int iFk0tr = this.njNibPNp.fk0tr();
        int iRJCQt16 = this.njNibPNp.rJCQt16();
        if (iFk0tr == this.xINpNt2d && iRJCQt16 == this.vskcqLTQ) {
            return;
        }
        this.xINpNt2d = iFk0tr;
        this.vskcqLTQ = iRJCQt16;
        this.njNibPNp.jNLC3lHE(iFk0tr, iRJCQt16);
        this.b1ifR025.ivfTYNl(this.mLayoutWidget, this.njNibPNp.q1ORKN(this.xINpNt2d), this.njNibPNp.q1ORKN(this.vskcqLTQ));
        this.b1ifR025.rjljd6i(this.xINpNt2d, this.vskcqLTQ);
        this.b1ifR025.oZ7qYn();
        pXVfQS();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = null;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = -1;
        this.fdmP9GD = -1;
        this.vskcqLTQ = -1;
        this.pz7TsV = 0;
        this.dNE3s = 0;
        this.i2VlO = true;
        this.zigsCJW = new HashMap();
        this.ca3iT = 0L;
        this.bBHqyf = 1.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0.0f;
        this.ytgMq = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.lxTJQA = 0;
        this.unpHX = false;
        this.jac3rpKK = new lmnzse.AAnYcst();
        this.egwiL = new N1vNRFSd();
        this.tEbMphw = true;
        this.mmRtg = false;
        this.qfNLGfG = false;
        this.iKLSkMU1 = null;
        this.pl7gz = null;
        this.dUMDR3 = null;
        this.utI2b6 = null;
        this.qIFPdAS = 0;
        this.rIHX3 = -1L;
        this.rVVCuD = 0.0f;
        this.jG3Kcwxd = 0;
        this.pLwVUFgf = 0.0f;
        this.x7Pg0Y = false;
        this.lMYBjm1Z = false;
        this.t6vEnjR = new gyka8qtx.LNd998w();
        this.gCEutX = false;
        this.rpQQ1bZ = null;
        this.j22Ow9vN = null;
        this.e6J7pX = 0;
        this.n9X1Hwmn = false;
        this.fUgw8K = 0;
        this.vuQglJb = new HashMap();
        this.mMP995 = new Rect();
        this.v5dmPkk = false;
        this.qOG2riO = Bv3FS.UNDEFINED;
        this.b1ifR025 = new W7Cnq5();
        this.jLPNJQ = false;
        this.x1WJE9FH = new RectF();
        this.vdTItb1 = null;
        this.cVvgdo = null;
        this.d2pAT = new ArrayList();
        wZvYQ(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = null;
        this.zYD7SXW6 = 0.0f;
        this.xINpNt2d = -1;
        this.fdmP9GD = -1;
        this.vskcqLTQ = -1;
        this.pz7TsV = 0;
        this.dNE3s = 0;
        this.i2VlO = true;
        this.zigsCJW = new HashMap();
        this.ca3iT = 0L;
        this.bBHqyf = 1.0f;
        this.xnFvJEz = 0.0f;
        this.cOkM2 = 0.0f;
        this.ytgMq = 0.0f;
        this.qLTwSRg = false;
        this.kEFka3 = false;
        this.lxTJQA = 0;
        this.unpHX = false;
        this.jac3rpKK = new lmnzse.AAnYcst();
        this.egwiL = new N1vNRFSd();
        this.tEbMphw = true;
        this.mmRtg = false;
        this.qfNLGfG = false;
        this.iKLSkMU1 = null;
        this.pl7gz = null;
        this.dUMDR3 = null;
        this.utI2b6 = null;
        this.qIFPdAS = 0;
        this.rIHX3 = -1L;
        this.rVVCuD = 0.0f;
        this.jG3Kcwxd = 0;
        this.pLwVUFgf = 0.0f;
        this.x7Pg0Y = false;
        this.lMYBjm1Z = false;
        this.t6vEnjR = new gyka8qtx.LNd998w();
        this.gCEutX = false;
        this.rpQQ1bZ = null;
        this.j22Ow9vN = null;
        this.e6J7pX = 0;
        this.n9X1Hwmn = false;
        this.fUgw8K = 0;
        this.vuQglJb = new HashMap();
        this.mMP995 = new Rect();
        this.v5dmPkk = false;
        this.qOG2riO = Bv3FS.UNDEFINED;
        this.b1ifR025 = new W7Cnq5();
        this.jLPNJQ = false;
        this.x1WJE9FH = new RectF();
        this.vdTItb1 = null;
        this.cVvgdo = null;
        this.d2pAT = new ArrayList();
        wZvYQ(attributeSet);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
    }
}
