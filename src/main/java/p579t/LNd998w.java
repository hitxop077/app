package p579t;

import Q.AAnYcst;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p756z.EY5bX;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements p579t.MY3jR {
    public static final GU39Hcg eLbhX59K = new AAnYcst();
    public final AtomicReference aXYSYCVY = new AtomicReference(null);
    public final Q.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements GU39Hcg {
        public AAnYcst() {
        }

        @Override // p579t.GU39Hcg
        public ZKBAd.MY3jR aXYSYCVY() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File dUI84() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File eLbhX59K() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File eszJ2B0a() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File ivfTYNl() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File osx7Pl0E() {
            return null;
        }

        @Override // p579t.GU39Hcg
        public File zDWsfFRp() {
            return null;
        }
    }

    public LNd998w(Q.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        mY3jR.eszJ2B0a(new Q.MY3jR.InterfaceC0163MY3jR() { // from class: t.AAnYcst
            @Override // Q.MY3jR.InterfaceC0163MY3jR
            public final void eszJ2B0a(Q.AAnYcst aAnYcst) {
                LNd998w.osx7Pl0E(this.eszJ2B0a, aAnYcst);
            }
        });
    }

    public static /* synthetic */ void osx7Pl0E(LNd998w lNd998w, Q.AAnYcst aAnYcst) {
        lNd998w.getClass();
        W7Cnq5.osx7Pl0E().aXYSYCVY("Crashlytics native component now available.");
        lNd998w.aXYSYCVY.set((p579t.MY3jR) aAnYcst.get());
    }

    @Override // p579t.MY3jR
    public boolean aXYSYCVY() {
        p579t.MY3jR mY3jR = (p579t.MY3jR) this.aXYSYCVY.get();
        return mY3jR != null && mY3jR.aXYSYCVY();
    }

    @Override // p579t.MY3jR
    public void eLbhX59K(final String str, final String str2, final long j10, final EY5bX eY5bX) {
        W7Cnq5.osx7Pl0E().rjljd6i("Deferring native open session: " + str);
        this.eszJ2B0a.eszJ2B0a(new Q.MY3jR.InterfaceC0163MY3jR() { // from class: t.RFQ3AA8
            @Override // Q.MY3jR.InterfaceC0163MY3jR
            public final void eszJ2B0a(AAnYcst aAnYcst) {
                ((MY3jR) aAnYcst.get()).eLbhX59K(str, str2, j10, eY5bX);
            }
        });
    }

    @Override // p579t.MY3jR
    public GU39Hcg eszJ2B0a(String str) {
        p579t.MY3jR mY3jR = (p579t.MY3jR) this.aXYSYCVY.get();
        return mY3jR == null ? eLbhX59K : mY3jR.eszJ2B0a(str);
    }

    @Override // p579t.MY3jR
    public boolean zDWsfFRp(String str) {
        p579t.MY3jR mY3jR = (p579t.MY3jR) this.aXYSYCVY.get();
        return mY3jR != null && mY3jR.zDWsfFRp(str);
    }
}
