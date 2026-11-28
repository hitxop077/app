package V4;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class VVpVRy {
    public static /* synthetic */ long eszJ2B0a(CharSequence charSequence, int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if (i13 == 0) {
            throw new NumberFormatException("empty string");
        }
        if (i12 < 2 || i12 > 36) {
            throw new NumberFormatException("illegal radix: ".concat(String.valueOf(i12)));
        }
        long j10 = i12;
        long jEszJ2B0a = SFMiYa.eszJ2B0a(-1L, j10);
        int i14 = (charSequence.charAt(i10) != '+' || i13 <= 1) ? i10 : i10 + 1;
        long j11 = 0;
        long j12 = 0;
        while (i14 < i11) {
            int iDigit = Character.digit(charSequence.charAt(i14), i12);
            if (iDigit == -1) {
                throw new NumberFormatException(charSequence.toString());
            }
            if (j12 < j11 || j12 > jEszJ2B0a || (j12 == jEszJ2B0a && iDigit > ((int) U080F.eszJ2B0a(-1L, j10)))) {
                throw new NumberFormatException("Too large for unsigned long: ".concat(charSequence.toString()));
            }
            j12 = (j12 * j10) + ((long) iDigit);
            i14++;
            j11 = 0;
        }
        return j12;
    }
}
