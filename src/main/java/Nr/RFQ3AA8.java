package Nr;

import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements MY3jR {
    @Override // Nr.MY3jR
    public int aXYSYCVY(byte[] bArr) throws PGzD6265 {
        int length = bArr.length;
        int i10 = -1;
        int i11 = -1;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            int i12 = bArr[length] & UByte.MAX_VALUE;
            i10 ^= ((((i12 ^ 128) - 1) >> 31) & i11) & (length ^ i10);
            i11 &= (i12 - 1) >> 31;
        }
        if (i10 >= 0) {
            return bArr.length - i10;
        }
        throw new PGzD6265("pad block corrupted");
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        bArr[i10] = ByteCompanionObject.MIN_VALUE;
        while (true) {
            i10++;
            if (i10 >= bArr.length) {
                return length;
            }
            bArr[i10] = 0;
        }
    }

    @Override // Nr.MY3jR
    public void eLbhX59K(SecureRandom secureRandom) {
    }
}
