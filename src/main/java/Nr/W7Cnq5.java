package Nr;

import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements MY3jR {
    public SecureRandom eszJ2B0a = null;

    @Override // Nr.MY3jR
    public int aXYSYCVY(byte[] bArr) throws PGzD6265 {
        int i10 = bArr[bArr.length - 1] & UByte.MAX_VALUE;
        if ((((bArr.length - i10) | (i10 - 1)) >> 31) == 0) {
            return i10;
        }
        throw new PGzD6265("pad block corrupted");
    }

    @Override // Nr.MY3jR
    public void eLbhX59K(SecureRandom secureRandom) {
        this.eszJ2B0a = secureRandom;
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            SecureRandom secureRandom = this.eszJ2B0a;
            if (secureRandom == null) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = (byte) secureRandom.nextInt();
            }
            i10++;
        }
        bArr[i10] = length;
        return length;
    }
}
