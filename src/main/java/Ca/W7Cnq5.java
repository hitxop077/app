package Ca;

import java.net.ProtocolFamily;
import java.net.StandardProtocolFamily;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ba.W7Cnq5.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Ba.W7Cnq5.IPv4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Ba.W7Cnq5.IPv6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static ProtocolFamily eszJ2B0a(Ba.W7Cnq5 w7Cnq5) {
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return StandardProtocolFamily.INET;
        }
        if (i10 == 2) {
            return StandardProtocolFamily.INET6;
        }
        throw new IllegalArgumentException();
    }
}
