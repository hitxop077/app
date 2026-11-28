package Na;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static boolean aXYSYCVY(int i10) {
        return (i10 & (i10 + (-1))) == 0;
    }

    public static int eLbhX59K(int i10) {
        if (i10 > 1073741824) {
            throw new IllegalArgumentException("There is no larger power of 2 int for value:" + i10 + " since it exceeds 2^31.");
        }
        if (i10 >= 0) {
            return 1 << (32 - Integer.numberOfLeadingZeros(i10 - 1));
        }
        throw new IllegalArgumentException("Given value:" + i10 + ". Expecting value >= 0.");
    }

    public static long eszJ2B0a(long j10, int i10) {
        if (aXYSYCVY(i10)) {
            int i11 = i10 - 1;
            return (j10 + ((long) i11)) & ((long) (~i11));
        }
        throw new IllegalArgumentException("alignment must be a power of 2:" + i10);
    }
}
