package Nr;

import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements MY3jR {
    public SecureRandom eszJ2B0a;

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
        this.eszJ2B0a = Gyx10a.ivfTYNl(secureRandom);
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            bArr[i10] = (byte) this.eszJ2B0a.nextInt();
            i10++;
        }
        bArr[i10] = length;
        return length;
    }
}
