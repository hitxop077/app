package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import k09j3zn.AliKj1I;
import k09j3zn.EY5bX;
import k09j3zn.HicDZW;
import k09j3zn.NUIvmoc;
import k09j3zn.SFMiYa;
import k09j3zn.VVpVRy;
import org.xmlpull.v1.XmlPullParser;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ChangeTransform extends Transition {
    public boolean dUMDR3;
    public Matrix qIFPdAS;
    public boolean utI2b6;
    public static final String[] rIHX3 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final Property rVVCuD = new MY3jR(float[].class, "nonTranslations");
    public static final Property jG3Kcwxd = new AAnYcst(PointF.class, "translations");
    public static final boolean pLwVUFgf = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Property {
        public AAnYcst(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(N1vNRFSd n1vNRFSd, PointF pointF) {
            n1vNRFSd.eLbhX59K(pointF);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PointF get(N1vNRFSd n1vNRFSd) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends AnimatorListenerAdapter {
        public final Matrix aXYSYCVY = new Matrix();
        public final N1vNRFSd dUI84;
        public final boolean eLbhX59K;
        public boolean eszJ2B0a;
        public final View ivfTYNl;
        public final Matrix oZ7qYn;
        public final XbU7b osx7Pl0E;
        public final boolean zDWsfFRp;

        public LNd998w(View view, XbU7b xbU7b, N1vNRFSd n1vNRFSd, Matrix matrix, boolean z10, boolean z11) {
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
            this.ivfTYNl = view;
            this.osx7Pl0E = xbU7b;
            this.dUI84 = n1vNRFSd;
            this.oZ7qYn = matrix;
        }

        public final void eszJ2B0a(Matrix matrix) {
            this.aXYSYCVY.set(matrix);
            this.ivfTYNl.setTag(SFMiYa.transition_transform, this.aXYSYCVY);
            this.osx7Pl0E.eszJ2B0a(this.ivfTYNl);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.eszJ2B0a) {
                if (this.eLbhX59K && this.zDWsfFRp) {
                    eszJ2B0a(this.oZ7qYn);
                } else {
                    this.ivfTYNl.setTag(SFMiYa.transition_transform, null);
                    this.ivfTYNl.setTag(SFMiYa.parent_matrix, null);
                }
            }
            EY5bX.zDWsfFRp(this.ivfTYNl, null);
            this.osx7Pl0E.eszJ2B0a(this.ivfTYNl);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            eszJ2B0a(this.dUI84.eszJ2B0a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.h50zL1N(this.ivfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Property {
        public MY3jR(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(N1vNRFSd n1vNRFSd, float[] fArr) {
            n1vNRFSd.zDWsfFRp(fArr);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public float[] get(N1vNRFSd n1vNRFSd) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public final View aXYSYCVY;
        public final float[] eLbhX59K;
        public final Matrix eszJ2B0a = new Matrix();
        public float ivfTYNl;
        public float zDWsfFRp;

        public N1vNRFSd(View view, float[] fArr) {
            this.aXYSYCVY = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.eLbhX59K = fArr2;
            this.zDWsfFRp = fArr2[2];
            this.ivfTYNl = fArr2[5];
            aXYSYCVY();
        }

        public final void aXYSYCVY() {
            float[] fArr = this.eLbhX59K;
            fArr[2] = this.zDWsfFRp;
            fArr[5] = this.ivfTYNl;
            this.eszJ2B0a.setValues(fArr);
            EY5bX.zDWsfFRp(this.aXYSYCVY, this.eszJ2B0a);
        }

        public void eLbhX59K(PointF pointF) {
            this.zDWsfFRp = pointF.x;
            this.ivfTYNl = pointF.y;
            aXYSYCVY();
        }

        public Matrix eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public void zDWsfFRp(float[] fArr) {
            System.arraycopy(fArr, 0, this.eLbhX59K, 0, fArr.length);
            aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends androidx.transition.AAnYcst {
        public k09j3zn.N1vNRFSd aXYSYCVY;
        public View eszJ2B0a;

        public RFQ3AA8(View view, k09j3zn.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = n1vNRFSd;
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            this.aXYSYCVY.setVisibility(0);
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            this.aXYSYCVY.setVisibility(4);
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            transition.asrpyB(this);
            HicDZW.aXYSYCVY(this.eszJ2B0a);
            this.eszJ2B0a.setTag(SFMiYa.transition_transform, null);
            this.eszJ2B0a.setTag(SFMiYa.parent_matrix, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public final float aXYSYCVY;
        public final float dUI84;
        public final float eLbhX59K;
        public final float eszJ2B0a;
        public final float ivfTYNl;
        public final float oZ7qYn;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public XbU7b(View view) {
            this.eszJ2B0a = view.getTranslationX();
            this.aXYSYCVY = view.getTranslationY();
            this.eLbhX59K = B7egvu.myMyVU(view);
            this.zDWsfFRp = view.getScaleX();
            this.ivfTYNl = view.getScaleY();
            this.osx7Pl0E = view.getRotationX();
            this.dUI84 = view.getRotationY();
            this.oZ7qYn = view.getRotation();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return xbU7b.eszJ2B0a == this.eszJ2B0a && xbU7b.aXYSYCVY == this.aXYSYCVY && xbU7b.eLbhX59K == this.eLbhX59K && xbU7b.zDWsfFRp == this.zDWsfFRp && xbU7b.ivfTYNl == this.ivfTYNl && xbU7b.osx7Pl0E == this.osx7Pl0E && xbU7b.dUI84 == this.dUI84 && xbU7b.oZ7qYn == this.oZ7qYn;
        }

        public void eszJ2B0a(View view) {
            ChangeTransform.tV9jQB5(view, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn);
        }

        public int hashCode() {
            float f10 = this.eszJ2B0a;
            int iFloatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
            float f11 = this.aXYSYCVY;
            int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.eLbhX59K;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.zDWsfFRp;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0)) * 31;
            float f14 = this.ivfTYNl;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.osx7Pl0E;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0)) * 31;
            float f16 = this.dUI84;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f16 != 0.0f ? Float.floatToIntBits(f16) : 0)) * 31;
            float f17 = this.oZ7qYn;
            return iFloatToIntBits7 + (f17 != 0.0f ? Float.floatToIntBits(f17) : 0);
        }
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dUMDR3 = true;
        this.utI2b6 = true;
        this.qIFPdAS = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.dUI84);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.dUMDR3 = Lx1jI.eszJ2B0a(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.utI2b6 = Lx1jI.eszJ2B0a(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void bJd1xA(AliKj1I aliKj1I) {
        View view = aliKj1I.aXYSYCVY;
        if (view.getVisibility() == 8) {
            return;
        }
        aliKj1I.eszJ2B0a.put("android:changeTransform:parent", view.getParent());
        aliKj1I.eszJ2B0a.put("android:changeTransform:transforms", new XbU7b(view));
        Matrix matrix = view.getMatrix();
        aliKj1I.eszJ2B0a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.utI2b6) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            EY5bX.oZ7qYn(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            aliKj1I.eszJ2B0a.put("android:changeTransform:parentMatrix", matrix2);
            aliKj1I.eszJ2B0a.put("android:changeTransform:intermediateMatrix", view.getTag(SFMiYa.transition_transform));
            aliKj1I.eszJ2B0a.put("android:changeTransform:intermediateParentMatrix", view.getTag(SFMiYa.parent_matrix));
        }
    }

    public static void h50zL1N(View view) {
        tV9jQB5(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    public static void tV9jQB5(View view, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        view.setTranslationX(f10);
        view.setTranslationY(f11);
        B7egvu.bJd1xA(view, f12);
        view.setScaleX(f13);
        view.setScaleY(f14);
        view.setRotationX(f15);
        view.setRotationY(f16);
        view.setRotation(f17);
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return rIHX3;
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    public final void oZuW0(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        View view = aliKj1I2.aXYSYCVY;
        Matrix matrix = new Matrix((Matrix) aliKj1I2.eszJ2B0a.get("android:changeTransform:parentMatrix"));
        EY5bX.rjljd6i(viewGroup, matrix);
        k09j3zn.N1vNRFSd n1vNRFSdEszJ2B0a = HicDZW.eszJ2B0a(view, viewGroup, matrix);
        if (n1vNRFSdEszJ2B0a == null) {
            return;
        }
        n1vNRFSdEszJ2B0a.eszJ2B0a((ViewGroup) aliKj1I.eszJ2B0a.get("android:changeTransform:parent"), aliKj1I.aXYSYCVY);
        Transition transition = this;
        while (true) {
            TransitionSet transitionSet = transition.lw3QOa;
            if (transitionSet == null) {
                break;
            } else {
                transition = transitionSet;
            }
        }
        transition.eLbhX59K(new RFQ3AA8(view, n1vNRFSdEszJ2B0a));
        if (pLwVUFgf) {
            View view2 = aliKj1I.aXYSYCVY;
            if (view2 != aliKj1I2.aXYSYCVY) {
                EY5bX.osx7Pl0E(view2, 0.0f);
            }
            EY5bX.osx7Pl0E(view, 1.0f);
        }
    }

    public final boolean pwNLHN6(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!oFBLnx7(viewGroup) || !oFBLnx7(viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        AliKj1I aliKj1IYdGaB1bU = ydGaB1bU(viewGroup, true);
        return aliKj1IYdGaB1bU != null && viewGroup2 == aliKj1IYdGaB1bU.aXYSYCVY;
    }

    public final ObjectAnimator rD35B(AliKj1I aliKj1I, AliKj1I aliKj1I2, boolean z10) {
        Matrix matrix = (Matrix) aliKj1I.eszJ2B0a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) aliKj1I2.eszJ2B0a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = k09j3zn.Lx1jI.eszJ2B0a;
        }
        if (matrix2 == null) {
            matrix2 = k09j3zn.Lx1jI.eszJ2B0a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        XbU7b xbU7b = (XbU7b) aliKj1I2.eszJ2B0a.get("android:changeTransform:transforms");
        View view = aliKj1I2.aXYSYCVY;
        h50zL1N(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(n1vNRFSd, PropertyValuesHolder.ofObject(rVVCuD, new k09j3zn.RFQ3AA8(new float[9]), fArr, fArr2), VVpVRy.eszJ2B0a(jG3Kcwxd, sVizei().eszJ2B0a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        LNd998w lNd998w = new LNd998w(view, xbU7b, n1vNRFSd, matrix3, z10, this.dUMDR3);
        objectAnimatorOfPropertyValuesHolder.addListener(lNd998w);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(lNd998w);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
        if (pLwVUFgf) {
            return;
        }
        ((ViewGroup) aliKj1I.aXYSYCVY.getParent()).startViewTransition(aliKj1I.aXYSYCVY);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I == null || aliKj1I2 == null || !aliKj1I.eszJ2B0a.containsKey("android:changeTransform:parent") || !aliKj1I2.eszJ2B0a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) aliKj1I.eszJ2B0a.get("android:changeTransform:parent");
        boolean z10 = this.utI2b6 && !pwNLHN6(viewGroup2, (ViewGroup) aliKj1I2.eszJ2B0a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) aliKj1I.eszJ2B0a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            aliKj1I.eszJ2B0a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) aliKj1I.eszJ2B0a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            aliKj1I.eszJ2B0a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z10) {
            xAepMXB(aliKj1I, aliKj1I2);
        }
        ObjectAnimator objectAnimatorRD35B = rD35B(aliKj1I, aliKj1I2, z10);
        if (z10 && objectAnimatorRD35B != null && this.dUMDR3) {
            oZuW0(viewGroup, aliKj1I, aliKj1I2);
            return objectAnimatorRD35B;
        }
        if (!pLwVUFgf) {
            viewGroup2.endViewTransition(aliKj1I.aXYSYCVY);
        }
        return objectAnimatorRD35B;
    }

    public final void xAepMXB(AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        Matrix matrix = (Matrix) aliKj1I2.eszJ2B0a.get("android:changeTransform:parentMatrix");
        aliKj1I2.aXYSYCVY.setTag(SFMiYa.parent_matrix, matrix);
        Matrix matrix2 = this.qIFPdAS;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) aliKj1I.eszJ2B0a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            aliKj1I.eszJ2B0a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) aliKj1I.eszJ2B0a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }
}
