package qgkgfg9t;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends CharacterStyle {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final int eszJ2B0a;
    public final float zDWsfFRp;

    public Bv3FS(int i10, float f10, float f11, float f12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
        this.zDWsfFRp = f12;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.zDWsfFRp, this.aXYSYCVY, this.eLbhX59K, this.eszJ2B0a);
    }
}
