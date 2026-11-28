package Nr;

import java.security.SecureRandom;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements MY3jR {
    @Override // Nr.MY3jR
    public int aXYSYCVY(byte[] bArr) {
        int length = bArr.length;
        int i10 = 0;
        int i11 = -1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i11 &= ((bArr[length] & UByte.MAX_VALUE) - 1) >> 31;
            i10 -= i11;
        }
    }

    @Override // Nr.MY3jR
    public int eszJ2B0a(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        while (i10 < bArr.length) {
            bArr[i10] = 0;
            i10++;
        }
        return length;
    }

    @Override // Nr.MY3jR
    public void eLbhX59K(SecureRandom secureRandom) {
    }
}
