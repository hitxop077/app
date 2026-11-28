package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.JmXmcSi;
import java.util.ArrayList;
import java.util.Iterator;
import q2br1ibc.Gyx10a;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public q2br1ibc.HicDZW aXYSYCVY;
    public ArrayList bsO5Vo;
    public final kpiek4.AAnYcst c1pvtY;
    public Drawable eLbhX59K;
    public SFMiYa eszJ2B0a;
    public Drawable ivfTYNl;
    public int jAM6dcNA;
    public float mTWLV;
    public ArrayList n84TFkA9;
    public float oZ7qYn;
    public boolean osx7Pl0E;
    public ArrayList oyaOvpOs;
    public final JmXmcSi q1ORKN;
    public int qLLw0g;
    public float rjljd6i;
    public final FloatingActionButton sMxPLer;
    public Animator uTIfLNK0;
    public dkax3h0.GU39Hcg uYRSwDm;
    public ViewTreeObserver.OnPreDrawListener wtGiK9b;
    public dkax3h0.GU39Hcg yxejkub;
    public zsk6x03x.RFQ3AA8 zDWsfFRp;
    public float zPJpxWz;
    public static final TimeInterpolator jdF33N = dkax3h0.MY3jR.eLbhX59K;
    public static final int gA0EO = g13xi.RFQ3AA8.motionDurationLong2;
    public static final int fk0tr = g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator;
    public static final int z3luKc = g13xi.RFQ3AA8.motionDurationMedium1;
    public static final int egsKh = g13xi.RFQ3AA8.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] ceTXybVl = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] d3penA = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] f4bPf = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] myMyVU = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] sgXstV = {R.attr.state_enabled};
    public static final int[] ydGaB1bU = new int[0];
    public boolean dUI84 = true;
    public float rJCQt16 = 1.0f;
    public int rtsRj = 0;
    public final Rect eImdmIyv = new Rect();
    public final RectF mK94T = new RectF();
    public final RectF eTQUrp = new RectF();
    public final Matrix nyeBEo = new Matrix();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ Lx1jI aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public AAnYcst(boolean z10, Lx1jI lx1jI) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = lx1jI;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MY3jR.this.rtsRj = 0;
            MY3jR.this.uTIfLNK0 = null;
            Lx1jI lx1jI = this.aXYSYCVY;
            if (lx1jI != null) {
                lx1jI.eszJ2B0a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            MY3jR.this.sMxPLer.aXYSYCVY(0, this.eszJ2B0a);
            MY3jR.this.rtsRj = 2;
            MY3jR.this.uTIfLNK0 = animator;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS extends VVpVRy {
        public Bv3FS() {
            super(MY3jR.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.VVpVRy
        public float eszJ2B0a() {
            return MY3jR.this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends VVpVRy {
        public GU39Hcg() {
            super(MY3jR.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.VVpVRy
        public float eszJ2B0a() {
            MY3jR mY3jR = MY3jR.this;
            return mY3jR.oZ7qYn + mY3jR.rjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends VVpVRy {
        public HicDZW() {
            super(MY3jR.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.VVpVRy
        public float eszJ2B0a() {
            MY3jR mY3jR = MY3jR.this;
            return mY3jR.oZ7qYn + mY3jR.zPJpxWz;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float aXYSYCVY;
        public final /* synthetic */ float dUI84;
        public final /* synthetic */ float eLbhX59K;
        public final /* synthetic */ float eszJ2B0a;
        public final /* synthetic */ float ivfTYNl;
        public final /* synthetic */ Matrix oZ7qYn;
        public final /* synthetic */ float osx7Pl0E;
        public final /* synthetic */ float zDWsfFRp;

        public LNd998w(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
            this.ivfTYNl = f14;
            this.osx7Pl0E = f15;
            this.dUI84 = f16;
            this.oZ7qYn = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MY3jR.this.sMxPLer.setAlpha(dkax3h0.MY3jR.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY, 0.0f, 0.2f, fFloatValue));
            MY3jR.this.sMxPLer.setScaleX(dkax3h0.MY3jR.eszJ2B0a(this.eLbhX59K, this.zDWsfFRp, fFloatValue));
            MY3jR.this.sMxPLer.setScaleY(dkax3h0.MY3jR.eszJ2B0a(this.ivfTYNl, this.zDWsfFRp, fFloatValue));
            MY3jR.this.rJCQt16 = dkax3h0.MY3jR.eszJ2B0a(this.osx7Pl0E, this.dUI84, fFloatValue);
            MY3jR.this.oZ7qYn(dkax3h0.MY3jR.eszJ2B0a(this.osx7Pl0E, this.dUI84, fFloatValue), this.oZ7qYn);
            MY3jR.this.sMxPLer.setImageMatrix(this.oZ7qYn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Lx1jI {
        void aXYSYCVY();

        void eszJ2B0a();
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0856MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ Lx1jI eLbhX59K;
        public boolean eszJ2B0a;

        public C0856MY3jR(boolean z10, Lx1jI lx1jI) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = lx1jI;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MY3jR.this.rtsRj = 0;
            MY3jR.this.uTIfLNK0 = null;
            if (this.eszJ2B0a) {
                return;
            }
            FloatingActionButton floatingActionButton = MY3jR.this.sMxPLer;
            boolean z10 = this.aXYSYCVY;
            floatingActionButton.aXYSYCVY(z10 ? 8 : 4, z10);
            Lx1jI lx1jI = this.eLbhX59K;
            if (lx1jI != null) {
                lx1jI.aXYSYCVY();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            MY3jR.this.sMxPLer.aXYSYCVY(0, this.aXYSYCVY);
            MY3jR.this.rtsRj = 1;
            MY3jR.this.uTIfLNK0 = animator;
            this.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements TypeEvaluator {
        public FloatEvaluator eszJ2B0a = new FloatEvaluator();

        public N1vNRFSd() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f10, Float f11, Float f12) {
            float fFloatValue = this.eszJ2B0a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (fFloatValue < 0.1f) {
                fFloatValue = 0.0f;
            }
            return Float.valueOf(fFloatValue);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends dkax3h0.W7Cnq5 {
        public RFQ3AA8() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            MY3jR.this.rJCQt16 = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class VVpVRy extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public float aXYSYCVY;
        public float eLbhX59K;
        public boolean eszJ2B0a;

        public VVpVRy() {
        }

        public abstract float eszJ2B0a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MY3jR.this.zlPyDfl((int) this.eLbhX59K);
            this.eszJ2B0a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.eszJ2B0a) {
                q2br1ibc.HicDZW hicDZW = MY3jR.this.aXYSYCVY;
                this.aXYSYCVY = hicDZW == null ? 0.0f : hicDZW.sMxPLer();
                this.eLbhX59K = eszJ2B0a();
                this.eszJ2B0a = true;
            }
            MY3jR mY3jR = MY3jR.this;
            float f10 = this.aXYSYCVY;
            mY3jR.zlPyDfl((int) (f10 + ((this.eLbhX59K - f10) * valueAnimator.getAnimatedFraction())));
        }

        public /* synthetic */ VVpVRy(MY3jR mY3jR, C0856MY3jR c0856MY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends VVpVRy {
        public W7Cnq5() {
            super(MY3jR.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.VVpVRy
        public float eszJ2B0a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements ViewTreeObserver.OnPreDrawListener {
        public XbU7b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            MY3jR.this.egsKh();
            return true;
        }
    }

    public MY3jR(FloatingActionButton floatingActionButton, kpiek4.AAnYcst aAnYcst) {
        this.sMxPLer = floatingActionButton;
        this.c1pvtY = aAnYcst;
        JmXmcSi jmXmcSi = new JmXmcSi();
        this.q1ORKN = jmXmcSi;
        jmXmcSi.eszJ2B0a(ceTXybVl, qLLw0g(new HicDZW()));
        jmXmcSi.eszJ2B0a(d3penA, qLLw0g(new GU39Hcg()));
        jmXmcSi.eszJ2B0a(f4bPf, qLLw0g(new GU39Hcg()));
        jmXmcSi.eszJ2B0a(myMyVU, qLLw0g(new GU39Hcg()));
        jmXmcSi.eszJ2B0a(sgXstV, qLLw0g(new Bv3FS()));
        jmXmcSi.eszJ2B0a(ydGaB1bU, qLLw0g(new W7Cnq5()));
        this.mTWLV = floatingActionButton.getRotation();
    }

    public void aNB31q(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final boolean akPTh9t() {
        return B7egvu.yiLiUsMh(this.sMxPLer) && !this.sMxPLer.isInEditMode();
    }

    public final void baBvqf() {
        Rect rect = this.eImdmIyv;
        jAM6dcNA(rect);
        z3luKc(rect);
        this.c1pvtY.aXYSYCVY(rect.left, rect.top, rect.right, rect.bottom);
    }

    public int bsO5Vo() {
        if (this.osx7Pl0E) {
            return Math.max((this.qLLw0g - this.sMxPLer.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    public void bzHsCEa(boolean z10) {
        this.dUI84 = z10;
        baBvqf();
    }

    public abstract void c1pvtY(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10);

    public void ceTXybVl() {
        ArrayList arrayList = this.bsO5Vo;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((JQAVH) it2.next()).eszJ2B0a();
            }
        }
    }

    public void d3penA() {
        ArrayList arrayList = this.bsO5Vo;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((JQAVH) it2.next()).aXYSYCVY();
            }
        }
    }

    public void dUI84(JQAVH jqavh) {
        if (this.bsO5Vo == null) {
            this.bsO5Vo = new ArrayList();
        }
        this.bsO5Vo.add(jqavh);
    }

    public abstract void dhljW();

    public boolean eImdmIyv() {
        if (this.sMxPLer.getVisibility() == 0) {
            return this.rtsRj == 1;
        }
        return this.rtsRj != 2;
    }

    public abstract void eTQUrp();

    public void egsKh() {
        float rotation = this.sMxPLer.getRotation();
        if (this.mTWLV != rotation) {
            this.mTWLV = rotation;
            dhljW();
        }
    }

    public abstract boolean f4bPf();

    public final void fIz14cTt(dkax3h0.GU39Hcg gU39Hcg) {
        this.yxejkub = gU39Hcg;
    }

    public abstract void fk0tr(float f10, float f11, float f12);

    public abstract void gA0EO(int[] iArr);

    public void gOqrBax(ColorStateList colorStateList) {
        Drawable drawable = this.eLbhX59K;
        if (drawable != null) {
            kvnq9ju.MY3jR.yxejkub(drawable, zmj5nmx.AAnYcst.zDWsfFRp(colorStateList));
        }
    }

    public void hOK23P5(int i10) {
        this.qLLw0g = i10;
    }

    public void htsFy(Lx1jI lx1jI, boolean z10) {
        AnimatorSet animatorSetZPJpxWz;
        MY3jR mY3jR;
        if (mK94T()) {
            return;
        }
        Animator animator = this.uTIfLNK0;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = this.uYRSwDm == null;
        if (!akPTh9t()) {
            this.sMxPLer.aXYSYCVY(0, z10);
            this.sMxPLer.setAlpha(1.0f);
            this.sMxPLer.setScaleY(1.0f);
            this.sMxPLer.setScaleX(1.0f);
            m7KrVcu(1.0f);
            if (lx1jI != null) {
                lx1jI.eszJ2B0a();
                return;
            }
            return;
        }
        if (this.sMxPLer.getVisibility() != 0) {
            this.sMxPLer.setAlpha(0.0f);
            this.sMxPLer.setScaleY(z11 ? 0.4f : 0.0f);
            this.sMxPLer.setScaleX(z11 ? 0.4f : 0.0f);
            m7KrVcu(z11 ? 0.4f : 0.0f);
        }
        dkax3h0.GU39Hcg gU39Hcg = this.uYRSwDm;
        if (gU39Hcg != null) {
            animatorSetZPJpxWz = rjljd6i(gU39Hcg, 1.0f, 1.0f, 1.0f);
            mY3jR = this;
        } else {
            animatorSetZPJpxWz = zPJpxWz(1.0f, 1.0f, 1.0f, gA0EO, fk0tr);
            mY3jR = this;
        }
        animatorSetZPJpxWz.addListener(new AAnYcst(z10, lx1jI));
        ArrayList arrayList = mY3jR.oyaOvpOs;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                animatorSetZPJpxWz.addListener((Animator.AnimatorListener) it2.next());
            }
        }
        animatorSetZPJpxWz.start();
    }

    public void ivfTYNl(Animator.AnimatorListener animatorListener) {
        if (this.n84TFkA9 == null) {
            this.n84TFkA9 = new ArrayList();
        }
        this.n84TFkA9.add(animatorListener);
    }

    public void jAM6dcNA(Rect rect) {
        int iBsO5Vo = bsO5Vo();
        float fUTIfLNK0 = this.dUI84 ? uTIfLNK0() + this.zPJpxWz : 0.0f;
        int iMax = Math.max(iBsO5Vo, (int) Math.ceil(fUTIfLNK0));
        int iMax2 = Math.max(iBsO5Vo, (int) Math.ceil(fUTIfLNK0 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public final void jNLC3lHE(SFMiYa sFMiYa) {
        this.eszJ2B0a = sFMiYa;
        q2br1ibc.HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.setShapeAppearanceModel(sFMiYa);
        }
        Object obj = this.eLbhX59K;
        if (obj instanceof Gyx10a) {
            ((Gyx10a) obj).setShapeAppearanceModel(sFMiYa);
        }
        zsk6x03x.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E(sFMiYa);
        }
    }

    public void jdF33N() {
        ViewTreeObserver viewTreeObserver = this.sMxPLer.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.wtGiK9b;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.wtGiK9b = null;
        }
    }

    public final void kOOHmYh(dkax3h0.GU39Hcg gU39Hcg) {
        this.uYRSwDm = gU39Hcg;
    }

    public final void m7KrVcu(float f10) {
        this.rJCQt16 = f10;
        Matrix matrix = this.nyeBEo;
        oZ7qYn(f10, matrix);
        this.sMxPLer.setImageMatrix(matrix);
    }

    public boolean mK94T() {
        if (this.sMxPLer.getVisibility() != 0) {
            return this.rtsRj == 2;
        }
        return this.rtsRj != 1;
    }

    public float mTWLV() {
        return this.rjljd6i;
    }

    public void myMyVU(ColorStateList colorStateList) {
        q2br1ibc.HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.setTintList(colorStateList);
        }
        zsk6x03x.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K(colorStateList);
        }
    }

    public final dkax3h0.GU39Hcg n84TFkA9() {
        return this.uYRSwDm;
    }

    public void nyeBEo() {
        q2br1ibc.HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            q2br1ibc.JQAVH.osx7Pl0E(this.sMxPLer, hicDZW);
        }
        if (f4bPf()) {
            this.sMxPLer.getViewTreeObserver().addOnPreDrawListener(rJCQt16());
        }
    }

    public final void oFBLnx7(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new N1vNRFSd());
    }

    public final void oZ7qYn(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.sMxPLer.getDrawable();
        if (drawable == null || this.jAM6dcNA == 0) {
            return;
        }
        RectF rectF = this.mK94T;
        RectF rectF2 = this.eTQUrp;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.jAM6dcNA;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.jAM6dcNA;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    public final boolean oqgjooY() {
        return !this.osx7Pl0E || this.sMxPLer.getSizeDimension() >= this.qLLw0g;
    }

    public void osx7Pl0E(Animator.AnimatorListener animatorListener) {
        if (this.oyaOvpOs == null) {
            this.oyaOvpOs = new ArrayList();
        }
        this.oyaOvpOs.add(animatorListener);
    }

    public final SFMiYa oyaOvpOs() {
        return this.eszJ2B0a;
    }

    public final void pXVfQS() {
        m7KrVcu(this.rJCQt16);
    }

    public final Drawable q1ORKN() {
        return this.ivfTYNl;
    }

    public final ValueAnimator qLLw0g(VVpVRy vVpVRy) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(jdF33N);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(vVpVRy);
        valueAnimator.addUpdateListener(vVpVRy);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final ViewTreeObserver.OnPreDrawListener rJCQt16() {
        if (this.wtGiK9b == null) {
            this.wtGiK9b = new XbU7b();
        }
        return this.wtGiK9b;
    }

    public final AnimatorSet rjljd6i(dkax3h0.GU39Hcg gU39Hcg, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.sMxPLer, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        gU39Hcg.oZ7qYn("opacity").eszJ2B0a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.sMxPLer, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        gU39Hcg.oZ7qYn("scale").eszJ2B0a(objectAnimatorOfFloat2);
        oFBLnx7(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.sMxPLer, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        gU39Hcg.oZ7qYn("scale").eszJ2B0a(objectAnimatorOfFloat3);
        oFBLnx7(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        oZ7qYn(f12, this.nyeBEo);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.sMxPLer, new dkax3h0.XbU7b(), new RFQ3AA8(), new Matrix(this.nyeBEo));
        gU39Hcg.oZ7qYn("iconScale").eszJ2B0a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        dkax3h0.AAnYcst.eszJ2B0a(animatorSet, arrayList);
        return animatorSet;
    }

    public final void rrOpSI(int i10) {
        if (this.jAM6dcNA != i10) {
            this.jAM6dcNA = i10;
            pXVfQS();
        }
    }

    public float rtsRj() {
        return this.zPJpxWz;
    }

    public void sMxPLer(Lx1jI lx1jI, boolean z10) {
        MY3jR mY3jR;
        AnimatorSet animatorSetZPJpxWz;
        if (eImdmIyv()) {
            return;
        }
        Animator animator = this.uTIfLNK0;
        if (animator != null) {
            animator.cancel();
        }
        if (!akPTh9t()) {
            this.sMxPLer.aXYSYCVY(z10 ? 8 : 4, z10);
            if (lx1jI != null) {
                lx1jI.aXYSYCVY();
                return;
            }
            return;
        }
        dkax3h0.GU39Hcg gU39Hcg = this.yxejkub;
        if (gU39Hcg != null) {
            animatorSetZPJpxWz = rjljd6i(gU39Hcg, 0.0f, 0.0f, 0.0f);
            mY3jR = this;
        } else {
            mY3jR = this;
            animatorSetZPJpxWz = mY3jR.zPJpxWz(0.0f, 0.4f, 0.4f, z3luKc, egsKh);
        }
        animatorSetZPJpxWz.addListener(new C0856MY3jR(z10, lx1jI));
        ArrayList arrayList = mY3jR.n84TFkA9;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                animatorSetZPJpxWz.addListener((Animator.AnimatorListener) it2.next());
            }
        }
        animatorSetZPJpxWz.start();
    }

    public final void sVizei(float f10) {
        if (this.rjljd6i != f10) {
            this.rjljd6i = f10;
            fk0tr(this.oZ7qYn, f10, this.zPJpxWz);
        }
    }

    public void sgXstV(PorterDuff.Mode mode) {
        q2br1ibc.HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.setTintMode(mode);
        }
    }

    public abstract float uTIfLNK0();

    public boolean uYRSwDm() {
        return this.osx7Pl0E;
    }

    public abstract boolean wZvYQ();

    public abstract void wtGiK9b();

    public final void ydGaB1bU(float f10) {
        if (this.oZ7qYn != f10) {
            this.oZ7qYn = f10;
            fk0tr(f10, this.rjljd6i, this.zPJpxWz);
        }
    }

    public final void yiLiUsMh(float f10) {
        if (this.zPJpxWz != f10) {
            this.zPJpxWz = f10;
            fk0tr(this.oZ7qYn, this.rjljd6i, f10);
        }
    }

    public final dkax3h0.GU39Hcg yxejkub() {
        return this.yxejkub;
    }

    public void z3luKc(Rect rect) {
        wodoxfe.HicDZW.oZ7qYn(this.ivfTYNl, "Didn't initialize content background");
        if (!wZvYQ()) {
            this.c1pvtY.eszJ2B0a(this.ivfTYNl);
        } else {
            this.c1pvtY.eszJ2B0a(new InsetDrawable(this.ivfTYNl, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    public final AnimatorSet zPJpxWz(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new LNd998w(this.sMxPLer.getAlpha(), f10, this.sMxPLer.getScaleX(), f11, this.sMxPLer.getScaleY(), this.rJCQt16, f12, new Matrix(this.nyeBEo)));
        arrayList.add(valueAnimatorOfFloat);
        dkax3h0.AAnYcst.eszJ2B0a(animatorSet, arrayList);
        animatorSet.setDuration(rsd3jae.JQAVH.osx7Pl0E(this.sMxPLer.getContext(), i10, this.sMxPLer.getContext().getResources().getInteger(g13xi.GU39Hcg.material_motion_duration_long_1)));
        animatorSet.setInterpolator(rsd3jae.JQAVH.dUI84(this.sMxPLer.getContext(), i11, dkax3h0.MY3jR.aXYSYCVY));
        return animatorSet;
    }

    public void zlPyDfl(float f10) {
        q2br1ibc.HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW != null) {
            hicDZW.akPTh9t(f10);
        }
    }
}
