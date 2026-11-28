package p153f;

import java.security.SecureRandom;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JmXmcSi {
    public static final ThreadLocal eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return JmXmcSi.aXYSYCVY();
        }
    }

    public static SecureRandom aXYSYCVY() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    public static byte[] eLbhX59K(int i10) {
        byte[] bArr = new byte[i10];
        ((SecureRandom) eszJ2B0a.get()).nextBytes(bArr);
        return bArr;
    }
}
