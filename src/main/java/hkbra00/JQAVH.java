package hkbra00;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements XbU7b {
    public final HicDZW aXYSYCVY;
    public final CharSequence eszJ2B0a;

    public JQAVH(CharSequence charSequence, HicDZW hicDZW) {
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = hicDZW;
    }

    @Override // hkbra00.XbU7b
    public int aXYSYCVY(int i10) {
        do {
            i10 = this.aXYSYCVY.uYRSwDm(i10);
            if (i10 == -1 || i10 == this.eszJ2B0a.length()) {
                return -1;
            }
        } while (Character.isWhitespace(this.eszJ2B0a.charAt(i10)));
        return i10;
    }

    @Override // hkbra00.XbU7b
    public int eLbhX59K(int i10) {
        do {
            i10 = this.aXYSYCVY.yxejkub(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.eszJ2B0a.charAt(i10)));
        return i10;
    }

    @Override // hkbra00.XbU7b
    public int eszJ2B0a(int i10) {
        do {
            i10 = this.aXYSYCVY.yxejkub(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(this.eszJ2B0a.charAt(i10 - 1)));
        return i10;
    }

    @Override // hkbra00.XbU7b
    public int zDWsfFRp(int i10) {
        do {
            i10 = this.aXYSYCVY.uYRSwDm(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.eszJ2B0a.charAt(i10 - 1)));
        return i10;
    }
}
