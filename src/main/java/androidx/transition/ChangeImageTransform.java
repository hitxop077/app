package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Map;
import k09j3zn.AliKj1I;
import k09j3zn.JQAVH;
import k09j3zn.Lx1jI;
import k09j3zn.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ChangeImageTransform extends Transition {
    public static final String[] dUMDR3 = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};
    public static final TypeEvaluator utI2b6 = new MY3jR();
    public static final Property qIFPdAS = new AAnYcst(Matrix.class, "animatedTransform");

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Property {
        public AAnYcst(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            JQAVH.eszJ2B0a(imageView, matrix);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Matrix get(ImageView imageView) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final Matrix aXYSYCVY;
        public final Matrix eLbhX59K;
        public final ImageView eszJ2B0a;
        public boolean zDWsfFRp = true;

        public LNd998w(ImageView imageView, Matrix matrix, Matrix matrix2) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = matrix;
            this.eLbhX59K = matrix2;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            eszJ2B0a();
        }

        public final void eLbhX59K(Matrix matrix) {
            this.eszJ2B0a.setTag(SFMiYa.transition_image_transform, matrix);
            JQAVH.eszJ2B0a(this.eszJ2B0a, this.eLbhX59K);
        }

        public final void eszJ2B0a() {
            ImageView imageView = this.eszJ2B0a;
            int i10 = SFMiYa.transition_image_transform;
            Matrix matrix = (Matrix) imageView.getTag(i10);
            if (matrix != null) {
                JQAVH.eszJ2B0a(this.eszJ2B0a, matrix);
                this.eszJ2B0a.setTag(i10, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            this.zDWsfFRp = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            eLbhX59K((Matrix) ((ObjectAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            eszJ2B0a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            this.zDWsfFRp = false;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            if (this.zDWsfFRp) {
                eLbhX59K(this.aXYSYCVY);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.zDWsfFRp = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.zDWsfFRp = false;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TypeEvaluator {
        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void bJd1xA(AliKj1I aliKj1I, boolean z10) {
        View view = aliKj1I.aXYSYCVY;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map map = aliKj1I.eszJ2B0a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            Matrix matrixRD35B = z10 ? (Matrix) imageView.getTag(SFMiYa.transition_image_transform) : null;
            if (matrixRD35B == null) {
                matrixRD35B = rD35B(imageView);
            }
            map.put("android:changeImageTransform:matrix", matrixRD35B);
        }
    }

    public static Matrix oZuW0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f10 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f11 = intrinsicHeight;
        float fMax = Math.max(width / f10, height / f11);
        int iRound = Math.round((width - (f10 * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f11 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    public static Matrix rD35B(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i10 = RFQ3AA8.eszJ2B0a[imageView.getScaleType().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? new Matrix(imageView.getImageMatrix()) : oZuW0(imageView);
        }
        return xAepMXB(imageView);
    }

    public static Matrix xAepMXB(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return dUMDR3;
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    public final ObjectAnimator h50zL1N(ImageView imageView) {
        Property property = qIFPdAS;
        TypeEvaluator typeEvaluator = utI2b6;
        Matrix matrix = Lx1jI.eszJ2B0a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, typeEvaluator, matrix, matrix);
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I, false);
    }

    public final ObjectAnimator pwNLHN6(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) qIFPdAS, new androidx.transition.LNd998w.AAnYcst(), matrix, matrix2);
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I, true);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I == null || aliKj1I2 == null) {
            return null;
        }
        Rect rect = (Rect) aliKj1I.eszJ2B0a.get("android:changeImageTransform:bounds");
        Rect rect2 = (Rect) aliKj1I2.eszJ2B0a.get("android:changeImageTransform:bounds");
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) aliKj1I.eszJ2B0a.get("android:changeImageTransform:matrix");
        Matrix matrix2 = (Matrix) aliKj1I2.eszJ2B0a.get("android:changeImageTransform:matrix");
        boolean z10 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z10) {
            return null;
        }
        ImageView imageView = (ImageView) aliKj1I2.aXYSYCVY;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return h50zL1N(imageView);
        }
        if (matrix == null) {
            matrix = Lx1jI.eszJ2B0a;
        }
        if (matrix2 == null) {
            matrix2 = Lx1jI.eszJ2B0a;
        }
        qIFPdAS.set(imageView, matrix);
        ObjectAnimator objectAnimatorPwNLHN6 = pwNLHN6(imageView, matrix, matrix2);
        LNd998w lNd998w = new LNd998w(imageView, matrix, matrix2);
        objectAnimatorPwNLHN6.addListener(lNd998w);
        objectAnimatorPwNLHN6.addPauseListener(lNd998w);
        eLbhX59K(lNd998w);
        return objectAnimatorPwNLHN6;
    }
}
