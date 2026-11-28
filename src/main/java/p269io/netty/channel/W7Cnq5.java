package p269io.netty.channel;

import p269io.netty.util.internal.PGzD6265;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W7Cnq5 extends RuntimeException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = 2908618315971075004L;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends W7Cnq5 {
        private static final long serialVersionUID = -6384642137753538579L;

        public MY3jR(String str, Throwable th2) {
            super(str, th2);
        }

        public MY3jR(String str, Throwable th2, boolean z10) {
            super(str, th2, z10);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    public W7Cnq5() {
    }

    public static W7Cnq5 newStatic(String str, Class<?> cls, String str2) {
        return (W7Cnq5) PGzD6265.zDWsfFRp(U080F.gbFHS2() >= 7 ? new MY3jR(str, null, true) : new MY3jR(str, null), cls, str2);
    }

    public W7Cnq5(String str, Throwable th2) {
        super(str, th2);
    }

    public W7Cnq5(String str) {
        super(str);
    }

    public W7Cnq5(Throwable th2) {
        super(th2);
    }

    public W7Cnq5(String str, Throwable th2, boolean z10) {
        super(str, th2, false, true);
    }
}
