package l1vhbl;

import com.google.android.exoplayer2.IGWlX;
import java.io.EOFException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI {
    public static boolean aXYSYCVY(HicDZW hicDZW, byte[] bArr, int i10, int i11, boolean z10) throws EOFException {
        try {
            return hicDZW.rjljd6i(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int eLbhX59K(HicDZW hicDZW, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iOsx7Pl0E = hicDZW.osx7Pl0E(bArr, i10 + i12, i11 - i12);
            if (iOsx7Pl0E == -1) {
                break;
            }
            i12 += iOsx7Pl0E;
        }
        return i12;
    }

    public static void eszJ2B0a(boolean z10, String str) throws IGWlX {
        if (!z10) {
            throw IGWlX.createForMalformedContainer(str, null);
        }
    }

    public static boolean ivfTYNl(HicDZW hicDZW, int i10) {
        try {
            hicDZW.uTIfLNK0(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zDWsfFRp(HicDZW hicDZW, byte[] bArr, int i10, int i11) {
        try {
            hicDZW.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
