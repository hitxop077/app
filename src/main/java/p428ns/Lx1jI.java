package p428ns;

import java.security.spec.EncodedKeySpec;
import kotlin.UByte;
import wt.AXWzg4r;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends EncodedKeySpec {
    public static final String[] aXYSYCVY = {"ssh-rsa", "ssh-ed25519", "ssh-dss"};
    public final String eszJ2B0a;

    public Lx1jI(byte[] bArr) {
        super(bArr);
        int i10 = 0;
        int i11 = (((bArr[0] & UByte.MAX_VALUE) << 24) | ((bArr[1] & UByte.MAX_VALUE) << 16) | ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE)) + 4;
        if (i11 >= bArr.length) {
            throw new IllegalArgumentException("invalid public key blob: type field longer than blob");
        }
        String strAXYSYCVY = AXWzg4r.aXYSYCVY(MY3jR.c1pvtY(bArr, 4, i11));
        this.eszJ2B0a = strAXYSYCVY;
        if (strAXYSYCVY.startsWith("ecdsa")) {
            return;
        }
        while (true) {
            String[] strArr = aXYSYCVY;
            if (i10 >= strArr.length) {
                throw new IllegalArgumentException("unrecognised public key type " + this.eszJ2B0a);
            }
            if (strArr[i10].equals(this.eszJ2B0a)) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "OpenSSH";
    }
}
