package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements RFQ3AA8.N1vNRFSd {
    public static final ThreadLocal aXYSYCVY = new ThreadLocal();
    public final TextPaint eszJ2B0a;

    public AAnYcst() {
        TextPaint textPaint = new TextPaint();
        this.eszJ2B0a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    public static StringBuilder aXYSYCVY() {
        ThreadLocal threadLocal = aXYSYCVY;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.RFQ3AA8.N1vNRFSd
    public boolean eszJ2B0a(CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbAXYSYCVY = aXYSYCVY();
        sbAXYSYCVY.setLength(0);
        while (i10 < i11) {
            sbAXYSYCVY.append(charSequence.charAt(i10));
            i10++;
        }
        return xg1i86h.XbU7b.eszJ2B0a(this.eszJ2B0a, sbAXYSYCVY.toString());
    }
}
