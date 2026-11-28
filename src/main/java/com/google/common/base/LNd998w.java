package com.google.common.base;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w implements AXWzg4r {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final char njNibPNp;

        public AAnYcst(char c10) {
            this.njNibPNp = c10;
        }

        @Override // com.google.common.base.LNd998w
        public boolean ivfTYNl(char c10) {
            return c10 == this.njNibPNp;
        }

        public String toString() {
            return "CharMatcher.is('" + LNd998w.dUI84(this.njNibPNp) + "')";
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0865LNd998w extends RFQ3AA8 {
        public static final LNd998w vo5p9AUA = new C0865LNd998w();

        public C0865LNd998w() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.LNd998w
        public int eLbhX59K(CharSequence charSequence, int i10) {
            O5Z56VT6.mTWLV(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.LNd998w
        public boolean ivfTYNl(char c10) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends LNd998w {
        @Override // com.google.common.base.AXWzg4r
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.aXYSYCVY((Character) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends MY3jR {
        public final String njNibPNp;

        public RFQ3AA8(String str) {
            this.njNibPNp = (String) O5Z56VT6.uYRSwDm(str);
        }

        public final String toString() {
            return this.njNibPNp;
        }
    }

    public static String dUI84(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static LNd998w osx7Pl0E() {
        return C0865LNd998w.vo5p9AUA;
    }

    public static LNd998w zDWsfFRp(char c10) {
        return new AAnYcst(c10);
    }

    public boolean aXYSYCVY(Character ch2) {
        return ivfTYNl(ch2.charValue());
    }

    public int eLbhX59K(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        O5Z56VT6.mTWLV(i10, length);
        while (i10 < length) {
            if (ivfTYNl(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean ivfTYNl(char c10);
}
