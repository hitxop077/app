package Rr;

import java.util.Hashtable;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.ZKBAd;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static final Hashtable eszJ2B0a;

    static {
        Hashtable hashtable = new Hashtable();
        eszJ2B0a = hashtable;
        hashtable.put("SHA-1", HicDZW.ivfTYNl(128));
        hashtable.put("SHA-224", HicDZW.ivfTYNl(192));
        hashtable.put("SHA-256", HicDZW.ivfTYNl(256));
        hashtable.put("SHA-384", HicDZW.ivfTYNl(256));
        hashtable.put("SHA-512", HicDZW.ivfTYNl(256));
        hashtable.put("SHA-512/224", HicDZW.ivfTYNl(192));
        hashtable.put("SHA-512/256", HicDZW.ivfTYNl(256));
    }

    public static int aXYSYCVY(ZKBAd zKBAd) {
        String algorithmName = zKBAd.getAlgorithmName();
        return ((Integer) eszJ2B0a.get(algorithmName.substring(0, algorithmName.indexOf("/")))).intValue();
    }

    public static byte[] eLbhX59K(LksRT6 lksRT6, byte[] bArr, int i10) {
        int i11 = (i10 + 7) / 8;
        byte[] bArr2 = new byte[i11];
        int digestSize = i11 / lksRT6.getDigestSize();
        int digestSize2 = lksRT6.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 0; i14 <= digestSize; i14++) {
            lksRT6.update((byte) i12);
            lksRT6.update((byte) (i10 >> 24));
            lksRT6.update((byte) (i10 >> 16));
            lksRT6.update((byte) (i10 >> 8));
            lksRT6.update((byte) i10);
            lksRT6.update(bArr, 0, bArr.length);
            lksRT6.doFinal(bArr3, 0);
            int i15 = i14 * digestSize2;
            int i16 = i11 - i15;
            if (i16 > digestSize2) {
                i16 = digestSize2;
            }
            System.arraycopy(bArr3, 0, bArr2, i15, i16);
            i12++;
        }
        int i17 = i10 % 8;
        if (i17 != 0) {
            int i18 = 8 - i17;
            int i19 = 0;
            while (i13 != i11) {
                int i20 = bArr2[i13] & 255;
                bArr2[i13] = (byte) ((i19 << (8 - i18)) | (i20 >>> i18));
                i13++;
                i19 = i20;
            }
        }
        return bArr2;
    }

    public static int eszJ2B0a(LksRT6 lksRT6) {
        return ((Integer) eszJ2B0a.get(lksRT6.getAlgorithmName())).intValue();
    }
}
