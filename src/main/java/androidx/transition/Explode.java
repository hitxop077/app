package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import k09j3zn.AliKj1I;
import k09j3zn.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Explode extends Visibility {
    public static final TimeInterpolator rIHX3 = new DecelerateInterpolator();
    public static final TimeInterpolator rVVCuD = new AccelerateInterpolator();
    public int[] qIFPdAS;

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.qIFPdAS = new int[2];
        r5PETn(new k09j3zn.AAnYcst());
    }

    private void bJd1xA(AliKj1I aliKj1I) {
        View view = aliKj1I.aXYSYCVY;
        view.getLocationOnScreen(this.qIFPdAS);
        int[] iArr = this.qIFPdAS;
        int i10 = iArr[0];
        int i11 = iArr[1];
        aliKj1I.eszJ2B0a.put("android:explode:screenBounds", new Rect(i10, i11, view.getWidth() + i10, view.getHeight() + i11));
    }

    public static float elpzZmY(View view, int i10, int i11) {
        return hFmLjv(Math.max(i10, view.getWidth() - i10), Math.max(i11, view.getHeight() - i11));
    }

    public static float hFmLjv(float f10, float f11) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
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
        Rect rect = (Rect) aliKj1I2.eszJ2B0a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        rxiMtKDl(viewGroup, rect, this.qIFPdAS);
        int[] iArr = this.qIFPdAS;
        return N1vNRFSd.eszJ2B0a(view, aliKj1I2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, rIHX3, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        super.rtsRj(aliKj1I);
        bJd1xA(aliKj1I);
    }

    public final void rxiMtKDl(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.qIFPdAS);
        int[] iArr2 = this.qIFPdAS;
        int i10 = iArr2[0];
        int i11 = iArr2[1];
        Rect rectF4bPf = f4bPf();
        if (rectF4bPf == null) {
            width = (view.getWidth() / 2) + i10 + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i11 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = rectF4bPf.centerX();
            iCenterY = rectF4bPf.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fHFmLjv = hFmLjv(fCenterX, fCenterY);
        float fElpzZmY = elpzZmY(view, width - i10, iCenterY - i11);
        iArr[0] = Math.round((fCenterX / fHFmLjv) * fElpzZmY);
        iArr[1] = Math.round(fElpzZmY * (fCenterY / fHFmLjv));
    }

    @Override // androidx.transition.Visibility
    public Animator xAepMXB(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        float f10;
        float f11;
        if (aliKj1I == null) {
            return null;
        }
        Rect rect = (Rect) aliKj1I.eszJ2B0a.get("android:explode:screenBounds");
        int i10 = rect.left;
        int i11 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) aliKj1I.aXYSYCVY.getTag(SFMiYa.transition_position);
        if (iArr != null) {
            int i12 = iArr[0];
            f10 = (i12 - rect.left) + translationX;
            int i13 = iArr[1];
            f11 = (i13 - rect.top) + translationY;
            rect.offsetTo(i12, i13);
        } else {
            f10 = translationX;
            f11 = translationY;
        }
        rxiMtKDl(viewGroup, rect, this.qIFPdAS);
        int[] iArr2 = this.qIFPdAS;
        return N1vNRFSd.eszJ2B0a(view, aliKj1I, i10, i11, translationX, translationY, f10 + iArr2[0], f11 + iArr2[1], rVVCuD, this);
    }
}
