package p153f;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements p093d.MY3jR {
    public final String aXYSYCVY;
    public final Key eLbhX59K;
    public final ThreadLocal eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        public MY3jR() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Mac initialValue() {
            try {
                Mac mac = (Mac) VVpVRy.dUI84.eszJ2B0a(O5Z56VT6.this.aXYSYCVY);
                mac.init(O5Z56VT6.this.eLbhX59K);
                return mac;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // p093d.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, int i10) throws InvalidAlgorithmParameterException {
        if (i10 > this.zDWsfFRp) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ((Mac) this.eszJ2B0a.get()).update(bArr);
        return Arrays.copyOf(((Mac) this.eszJ2B0a.get()).doFinal(), i10);
    }

    public O5Z56VT6(String str, Key key) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        MY3jR mY3jR = new MY3jR();
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = str;
        this.eLbhX59K = key;
        if (key.getEncoded().length >= 16) {
            str.getClass();
            switch (str) {
                case "HMACSHA1":
                    this.zDWsfFRp = 20;
                    break;
                case "HMACSHA256":
                    this.zDWsfFRp = 32;
                    break;
                case "HMACSHA384":
                    this.zDWsfFRp = 48;
                    break;
                case "HMACSHA512":
                    this.zDWsfFRp = 64;
                    break;
                default:
                    throw new NoSuchAlgorithmException(vCeOCsg.KTrmKDMlo + str);
            }
            mY3jR.get();
            return;
        }
        throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
    }
}
