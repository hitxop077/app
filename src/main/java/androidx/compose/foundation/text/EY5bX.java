package androidx.compose.foundation.text;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {
    public static final int aXYSYCVY(CharSequence charSequence, int i10) {
        while (i10 > 0) {
            if (charSequence.charAt(i10 - 1) == '\n') {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    public static final long eLbhX59K(CharSequence charSequence, int i10) {
        return androidx.compose.ui.text.ECK8f.aXYSYCVY(aXYSYCVY(charSequence, i10), eszJ2B0a(charSequence, i10));
    }

    public static final int eszJ2B0a(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == '\n') {
                return i10;
            }
            i10++;
        }
        return charSequence.length();
    }
}
