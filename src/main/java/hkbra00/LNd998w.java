package hkbra00;

import android.text.TextPaint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends AAnYcst {
    public final TextPaint aXYSYCVY;
    public final CharSequence eszJ2B0a;

    public LNd998w(CharSequence charSequence, TextPaint textPaint) {
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = textPaint;
    }

    @Override // hkbra00.AAnYcst
    public int ivfTYNl(int i10) {
        TextPaint textPaint = this.aXYSYCVY;
        CharSequence charSequence = this.eszJ2B0a;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // hkbra00.AAnYcst
    public int osx7Pl0E(int i10) {
        TextPaint textPaint = this.aXYSYCVY;
        CharSequence charSequence = this.eszJ2B0a;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
    }
}
