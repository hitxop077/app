package p269io.netty.util.internal;

import p269io.netty.util.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        Object eszJ2B0a(MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void nyeBEo(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Bv3FS {
        public final AXWzg4r eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends AXWzg4r {
            public final /* synthetic */ AAnYcst q1ORKN;

            public MY3jR(AAnYcst aAnYcst) {
                this.q1ORKN = aAnYcst;
            }

            @Override // p269io.netty.util.AXWzg4r
            public Object dUI84(AXWzg4r.XbU7b xbU7b) {
                return this.q1ORKN.eszJ2B0a(xbU7b);
            }
        }

        public RFQ3AA8(AAnYcst aAnYcst) {
            this.eszJ2B0a = new MY3jR(aAnYcst);
        }

        @Override // p269io.netty.util.internal.Bv3FS
        public Object eszJ2B0a() {
            return this.eszJ2B0a.osx7Pl0E();
        }
    }

    public static Bv3FS aXYSYCVY(AAnYcst aAnYcst) {
        return new RFQ3AA8((AAnYcst) VVpVRy.eLbhX59K(aAnYcst, "creator"));
    }

    public abstract Object eszJ2B0a();
}
