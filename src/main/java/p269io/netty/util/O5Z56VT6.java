package p269io.netty.util;

import java.util.Locale;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int eszJ2B0a;

        public synchronized void aXYSYCVY(int i10) {
            VVpVRy.osx7Pl0E(i10, "availableProcessors");
            int i11 = this.eszJ2B0a;
            if (i11 != 0) {
                throw new IllegalStateException(String.format(Locale.ROOT, "availableProcessors is already set to [%d], rejecting [%d]", Integer.valueOf(i11), Integer.valueOf(i10)));
            }
            this.eszJ2B0a = i10;
        }

        public synchronized int eszJ2B0a() {
            try {
                if (this.eszJ2B0a == 0) {
                    aXYSYCVY(LksRT6.ivfTYNl("io.netty.availableProcessors", Runtime.getRuntime().availableProcessors()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.eszJ2B0a;
        }
    }

    public static int eszJ2B0a() {
        return eszJ2B0a.eszJ2B0a();
    }
}
