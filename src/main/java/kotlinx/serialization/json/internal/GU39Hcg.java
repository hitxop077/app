package kotlinx.serialization.json.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class GU39Hcg {
    public static /* synthetic */ String eszJ2B0a(long j10, int i10) {
        if (j10 == 0) {
            return "0";
        }
        if (j10 > 0) {
            return Long.toString(j10, i10);
        }
        if (i10 < 2 || i10 > 36) {
            i10 = 10;
        }
        int i11 = 64;
        char[] cArr = new char[64];
        int i12 = i10 - 1;
        if ((i10 & i12) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i10);
            do {
                i11--;
                cArr[i11] = Character.forDigit(((int) j10) & i12, i10);
                j10 >>>= iNumberOfTrailingZeros;
            } while (j10 != 0);
        } else {
            long jEszJ2B0a = (i10 & 1) == 0 ? (j10 >>> 1) / ((long) (i10 >>> 1)) : V4.SFMiYa.eszJ2B0a(j10, i10);
            long j11 = i10;
            cArr[63] = Character.forDigit((int) (j10 - (jEszJ2B0a * j11)), i10);
            i11 = 63;
            while (jEszJ2B0a > 0) {
                i11--;
                cArr[i11] = Character.forDigit((int) (jEszJ2B0a % j11), i10);
                jEszJ2B0a /= j11;
            }
        }
        return new String(cArr, i11, 64 - i11);
    }
}
