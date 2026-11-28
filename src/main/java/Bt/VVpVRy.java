package Bt;

import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VVpVRy {
    public static final byte[] eszJ2B0a = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
    public static final int[] aXYSYCVY = new int[RedirectTrail.MAX_SERIALIZED_LEN];

    public static void aXYSYCVY(int[] iArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + RedirectTrail.MAX_SERIALIZED_LEN, i11) - i12;
            System.arraycopy(aXYSYCVY, 0, iArr, i10 + i12, iMin);
            i12 += iMin;
        }
    }

    public static void eszJ2B0a(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + RedirectTrail.MAX_SERIALIZED_LEN, i11) - i12;
            System.arraycopy(eszJ2B0a, 0, bArr, i10 + i12, iMin);
            i12 += iMin;
        }
    }
}
