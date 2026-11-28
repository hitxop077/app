package com.paytmbank.bankmt;

import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MNBnd {
    public static volatile AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        Tscan,
        Tprocess,
        Tbackend,
        Tcached,
        Tpayment
    }

    public static void aXYSYCVY() {
        eszJ2B0a = null;
    }

    public static AAnYcst eszJ2B0a() {
        if (eszJ2B0a == null) {
            synchronized (AAnYcst.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new AAnYcst();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public HashMap aXYSYCVY = new HashMap();
        public final String eLbhX59K = "p2m/p2p";
        public Long eszJ2B0a;

        public void aXYSYCVY(Long l10) {
            this.eszJ2B0a = l10;
        }

        public void eszJ2B0a(MY3jR mY3jR, long j10, String str) {
        }
    }
}
