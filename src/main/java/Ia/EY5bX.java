package Ia;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class EY5bX {
    public static final ZKBAd eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ZKBAd {
        @Override // Ia.ZKBAd
        public void eszJ2B0a(Runnable runnable, RNKsLmd rNKsLmd) {
            throw new RejectedExecutionException();
        }
    }

    public static ZKBAd eszJ2B0a() {
        return eszJ2B0a;
    }
}
