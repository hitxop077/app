package Nr;

import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements MY3jR {
    @Override // Nr.MY3jR
    public int aXYSYCVY(byte[] bArr) throws PGzD6265 {
        byte b10 = bArr[bArr.length - 1];
        int i10 = b10 & UByte.MAX_VALUE;
        int length = bArr.length - i10;
        int i11 = ((i10 - 1) | length) >> 31;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i11 |= (bArr[i12] ^ b10) & (~((i12 - length) >> 31));
        }
        if (i11 == 0) {
            return i10;
        }
        throw new PGzD6265("pad block corrupted");
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length) {
            bArr[i10] = length;
            i10++;
        }
        return length;
    }

    @Override // Nr.MY3jR
    public void eLbhX59K(SecureRandom secureRandom) {
    }
}
