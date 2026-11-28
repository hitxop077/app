package p550s0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class AAnYcst extends IllegalArgumentException {
        public AAnYcst(int i10, int i11) {
            super("Unpaired surrogate at index " + i10 + " of " + i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        public static boolean dUI84(byte b10) {
            return b10 >= 0;
        }

        public static void eLbhX59K(byte b10, byte b11, byte b12, char[] cArr, int i10) {
            if (osx7Pl0E(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || osx7Pl0E(b12)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (qLLw0g(b11) << 6) | qLLw0g(b12));
        }

        public static void eszJ2B0a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) {
            if (osx7Pl0E(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || osx7Pl0E(b12) || osx7Pl0E(b13)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iQLLw0g = ((b10 & 7) << 18) | (qLLw0g(b11) << 12) | (qLLw0g(b12) << 6) | qLLw0g(b13);
            cArr[i10] = ivfTYNl(iQLLw0g);
            cArr[i10 + 1] = zPJpxWz(iQLLw0g);
        }

        public static char ivfTYNl(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        public static boolean oZ7qYn(byte b10) {
            return b10 < -16;
        }

        public static boolean osx7Pl0E(byte b10) {
            return b10 > -65;
        }

        public static int qLLw0g(byte b10) {
            return b10 & 63;
        }

        public static boolean rjljd6i(byte b10) {
            return b10 < -32;
        }

        public static void zDWsfFRp(byte b10, byte b11, char[] cArr, int i10) {
            if (b10 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (osx7Pl0E(b11)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | qLLw0g(b11));
        }

        public static char zPJpxWz(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }
    }

    public static int eszJ2B0a(CharSequence charSequence, int i10, byte[] bArr) {
        int length = charSequence.length();
        if (i10 >= length) {
            return 0;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt < 128) {
            bArr[0] = (byte) cCharAt;
            return 1;
        }
        if (cCharAt < 2048) {
            bArr[0] = (byte) ((cCharAt >>> 6) | 192);
            bArr[1] = (byte) ((cCharAt & '?') | 128);
            return 2;
        }
        if (cCharAt < 55296 || 57343 < cCharAt) {
            bArr[0] = (byte) ((cCharAt >>> '\f') | 224);
            bArr[1] = (byte) (((cCharAt >>> 6) & 63) | 128);
            bArr[2] = (byte) ((cCharAt & '?') | 128);
            return 3;
        }
        int i11 = i10 + 1;
        if (i11 != length) {
            char cCharAt2 = charSequence.charAt(i11);
            if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                bArr[0] = (byte) ((codePoint >>> 18) | 240);
                bArr[1] = (byte) (((codePoint >>> 12) & 63) | 128);
                bArr[2] = (byte) (((codePoint >>> 6) & 63) | 128);
                bArr[3] = (byte) ((codePoint & 63) | 128);
                return 4;
            }
        }
        throw new AAnYcst(i10, length);
    }
}
