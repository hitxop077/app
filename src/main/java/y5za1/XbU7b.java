package y5za1;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public float aXYSYCVY;
    public float eszJ2B0a;

    public static float aXYSYCVY(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    public static int[] eszJ2B0a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    public abstract com.google.android.material.carousel.AAnYcst dUI84(AAnYcst aAnYcst, View view);

    public float eLbhX59K() {
        return this.aXYSYCVY;
    }

    public void ivfTYNl(Context context) {
        float fOZ7qYn = this.eszJ2B0a;
        if (fOZ7qYn <= 0.0f) {
            fOZ7qYn = com.google.android.material.carousel.MY3jR.oZ7qYn(context);
        }
        this.eszJ2B0a = fOZ7qYn;
        float fDUI84 = this.aXYSYCVY;
        if (fDUI84 <= 0.0f) {
            fDUI84 = com.google.android.material.carousel.MY3jR.dUI84(context);
        }
        this.aXYSYCVY = fDUI84;
    }

    public abstract boolean oZ7qYn(AAnYcst aAnYcst, int i10);

    public boolean osx7Pl0E() {
        return true;
    }

    public float zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
