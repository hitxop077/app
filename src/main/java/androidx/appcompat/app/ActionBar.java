package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MY3jR {
    }

    public abstract void bsO5Vo(boolean z10);

    public abstract void c1pvtY(boolean z10);

    public abstract void ceTXybVl(CharSequence charSequence);

    public abstract void d3penA(int i10);

    public boolean dUI84() {
        return false;
    }

    public abstract void eImdmIyv(boolean z10);

    public abstract void eTQUrp(float f10);

    public abstract void egsKh(boolean z10);

    public abstract void f4bPf(CharSequence charSequence);

    public abstract void fk0tr(int i10);

    public abstract void gA0EO(boolean z10);

    public boolean jAM6dcNA(KeyEvent keyEvent) {
        return false;
    }

    public abstract void jdF33N(Drawable drawable);

    public abstract void mK94T(boolean z10);

    public abstract void myMyVU(CharSequence charSequence);

    public abstract void n84TFkA9(int i10);

    public abstract void nyeBEo(int i10);

    public abstract boolean oZ7qYn();

    public abstract void oyaOvpOs(Drawable drawable);

    public abstract Context q1ORKN();

    public abstract int qLLw0g();

    public abstract boolean rJCQt16(int i10, KeyEvent keyEvent);

    public abstract void rjljd6i(boolean z10);

    public boolean rtsRj() {
        return false;
    }

    public abstract void sMxPLer(boolean z10);

    public abstract void sgXstV();

    public abstract void uTIfLNK0();

    public boolean uYRSwDm() {
        return false;
    }

    public abstract void wtGiK9b(int i10);

    public nozcevf.AAnYcst ydGaB1bU(nozcevf.AAnYcst.MY3jR mY3jR) {
        return null;
    }

    public abstract void z3luKc(int i10);

    public abstract int zPJpxWz();

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int eszJ2B0a;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.ActionBarLayout);
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(phbrmr.JQAVH.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.eszJ2B0a = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.eszJ2B0a = 0;
            this.eszJ2B0a = layoutParams.eszJ2B0a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 0;
        }
    }

    public void mTWLV() {
    }

    public void yxejkub(Configuration configuration) {
    }
}
