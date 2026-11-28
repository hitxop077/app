package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import k09j3zn.AliKj1I;
import k09j3zn.Gyx10a;
import k09j3zn.NUIvmoc;
import org.xmlpull.v1.XmlPullParser;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Slide extends Visibility {
    public W7Cnq5 qIFPdAS;
    public int rIHX3;
    public static final TimeInterpolator rVVCuD = new DecelerateInterpolator();
    public static final TimeInterpolator jG3Kcwxd = new AccelerateInterpolator();
    public static final W7Cnq5 pLwVUFgf = new MY3jR();
    public static final W7Cnq5 x7Pg0Y = new AAnYcst();
    public static final W7Cnq5 lMYBjm1Z = new RFQ3AA8();
    public static final W7Cnq5 fhDfH = new LNd998w();
    public static final W7Cnq5 xKNXp = new N1vNRFSd();
    public static final W7Cnq5 w8CBmK = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends GU39Hcg {
        public AAnYcst() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float aXYSYCVY(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg implements W7Cnq5 {
        public GU39Hcg() {
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float eszJ2B0a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        public /* synthetic */ GU39Hcg(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class HicDZW implements W7Cnq5 {
        public HicDZW() {
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float aXYSYCVY(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        public /* synthetic */ HicDZW(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends GU39Hcg {
        public LNd998w() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float aXYSYCVY(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GU39Hcg {
        public MY3jR() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float aXYSYCVY(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends GU39Hcg {
        public N1vNRFSd() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float aXYSYCVY(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends HicDZW {
        public RFQ3AA8() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float eszJ2B0a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        float aXYSYCVY(ViewGroup viewGroup, View view);

        float eszJ2B0a(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends HicDZW {
        public XbU7b() {
            super(null);
        }

        @Override // androidx.transition.Slide.W7Cnq5
        public float eszJ2B0a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    public Slide() {
        this.qIFPdAS = w8CBmK;
        this.rIHX3 = 80;
        hFmLjv(80);
    }

    private void bJd1xA(AliKj1I aliKj1I) {
        int[] iArr = new int[2];
        aliKj1I.aXYSYCVY.getLocationOnScreen(iArr);
        aliKj1I.eszJ2B0a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    public void hFmLjv(int i10) {
        if (i10 == 3) {
            this.qIFPdAS = pLwVUFgf;
        } else if (i10 == 5) {
            this.qIFPdAS = fhDfH;
        } else if (i10 == 48) {
            this.qIFPdAS = lMYBjm1Z;
        } else if (i10 == 80) {
            this.qIFPdAS = w8CBmK;
        } else if (i10 == 8388611) {
            this.qIFPdAS = x7Pg0Y;
        } else {
            if (i10 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.qIFPdAS = xKNXp;
        }
        this.rIHX3 = i10;
        Gyx10a gyx10a = new Gyx10a();
        gyx10a.zPJpxWz(i10);
        r5PETn(gyx10a);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        super.mTWLV(aliKj1I);
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Visibility
    public Animator pwNLHN6(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I2 == null) {
            return null;
        }
        int[] iArr = (int[]) aliKj1I2.eszJ2B0a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return androidx.transition.N1vNRFSd.eszJ2B0a(view, aliKj1I2, iArr[0], iArr[1], this.qIFPdAS.aXYSYCVY(viewGroup, view), this.qIFPdAS.eszJ2B0a(viewGroup, view), translationX, translationY, rVVCuD, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        super.rtsRj(aliKj1I);
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Visibility
    public Animator xAepMXB(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I == null) {
            return null;
        }
        int[] iArr = (int[]) aliKj1I.eszJ2B0a.get("android:slide:screenPosition");
        return androidx.transition.N1vNRFSd.eszJ2B0a(view, aliKj1I, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.qIFPdAS.aXYSYCVY(viewGroup, view), this.qIFPdAS.eszJ2B0a(viewGroup, view), jG3Kcwxd, this);
    }

    public Slide(int i10) {
        this.qIFPdAS = w8CBmK;
        this.rIHX3 = 80;
        hFmLjv(i10);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.qIFPdAS = w8CBmK;
        this.rIHX3 = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.oZ7qYn);
        int iDUI84 = Lx1jI.dUI84(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        hFmLjv(iDUI84);
    }
}
