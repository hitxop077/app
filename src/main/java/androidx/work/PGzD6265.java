package androidx.work;

import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface PGzD6265 {
    public static final AAnYcst.C0728AAnYcst aXYSYCVY;
    public static final AAnYcst.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: androidx.work.PGzD6265$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0728AAnYcst extends AAnYcst {
            public String toString() {
                return "IN_PROGRESS";
            }

            public C0728AAnYcst() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class MY3jR extends AAnYcst {
            public final Throwable eszJ2B0a;

            public MY3jR(Throwable th2) {
                this.eszJ2B0a = th2;
            }

            public String toString() {
                return "FAILURE (" + this.eszJ2B0a.getMessage() + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class RFQ3AA8 extends AAnYcst {
            public RFQ3AA8() {
            }

            public String toString() {
                return pJAFbdR.naqYdRy;
            }
        }
    }

    static {
        eszJ2B0a = new AAnYcst.RFQ3AA8();
        aXYSYCVY = new AAnYcst.C0728AAnYcst();
    }

    kh5243.N1vNRFSd getResult();

    androidx.lifecycle.ZKBAd getState();
}
