package Xq;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final void aXYSYCVY(cr.N1vNRFSd.MY3jR cursor, byte[] key) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(key, "key");
        int length = key.length;
        int i10 = 0;
        do {
            byte[] bArr = cursor.xINpNt2d;
            int i11 = cursor.fdmP9GD;
            int i12 = cursor.vskcqLTQ;
            if (bArr != null) {
                while (i11 < i12) {
                    int i13 = i10 % length;
                    bArr[i11] = (byte) (bArr[i11] ^ key[i13]);
                    i11++;
                    i10 = i13 + 1;
                }
            }
        } while (cursor.ivfTYNl() != -1);
    }

    public final void eLbhX59K(int i10) {
        String strEszJ2B0a = eszJ2B0a(i10);
        if (strEszJ2B0a == null) {
            return;
        }
        Intrinsics.checkNotNull(strEszJ2B0a);
        throw new IllegalArgumentException(strEszJ2B0a.toString());
    }

    public final String eszJ2B0a(int i10) {
        if (i10 < 1000 || i10 >= 5000) {
            return "Code must be in range [1000,5000): " + i10;
        }
        if ((1004 > i10 || i10 >= 1007) && (1015 > i10 || i10 >= 3000)) {
            return null;
        }
        return "Code " + i10 + " is reserved and may not be used.";
    }
}
