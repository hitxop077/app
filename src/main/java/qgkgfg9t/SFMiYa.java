package qgkgfg9t;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends CharacterStyle {
    public final boolean aXYSYCVY;
    public final boolean eszJ2B0a;

    public SFMiYa(boolean z10, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.eszJ2B0a);
        textPaint.setStrikeThruText(this.aXYSYCVY);
    }
}
