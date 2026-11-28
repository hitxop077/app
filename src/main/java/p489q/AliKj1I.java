package p489q;

import Q.AAnYcst;
import Q.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AliKj1I implements AAnYcst, MY3jR {
    public static final MY3jR.InterfaceC0163MY3jR eLbhX59K = new MY3jR.InterfaceC0163MY3jR() { // from class: q.RkdvoZ
        @Override // Q.MY3jR.InterfaceC0163MY3jR
        public final void eszJ2B0a(AAnYcst aAnYcst) {
            AliKj1I.zDWsfFRp(aAnYcst);
        }
    };
    public static final AAnYcst zDWsfFRp = new AAnYcst() { // from class: q.IMpOqqn
        @Override // Q.AAnYcst
        public final Object get() {
            return AliKj1I.aXYSYCVY();
        }
    };
    public volatile AAnYcst aXYSYCVY;
    public MY3jR.InterfaceC0163MY3jR eszJ2B0a;

    public AliKj1I(MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR, AAnYcst aAnYcst) {
        this.eszJ2B0a = interfaceC0163MY3jR;
        this.aXYSYCVY = aAnYcst;
    }

    public static /* synthetic */ Object aXYSYCVY() {
        return null;
    }

    public static /* synthetic */ void eLbhX59K(MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR, MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR2, AAnYcst aAnYcst) {
        interfaceC0163MY3jR.eszJ2B0a(aAnYcst);
        interfaceC0163MY3jR2.eszJ2B0a(aAnYcst);
    }

    public static AliKj1I ivfTYNl() {
        return new AliKj1I(eLbhX59K, zDWsfFRp);
    }

    public static AliKj1I osx7Pl0E(AAnYcst aAnYcst) {
        return new AliKj1I(null, aAnYcst);
    }

    public void dUI84(AAnYcst aAnYcst) {
        MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR;
        if (this.aXYSYCVY != zDWsfFRp) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0163MY3jR = this.eszJ2B0a;
            this.eszJ2B0a = null;
            this.aXYSYCVY = aAnYcst;
        }
        interfaceC0163MY3jR.eszJ2B0a(aAnYcst);
    }

    @Override // Q.MY3jR
    public void eszJ2B0a(final MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR) {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3 = this.aXYSYCVY;
        AAnYcst aAnYcst4 = zDWsfFRp;
        if (aAnYcst3 != aAnYcst4) {
            interfaceC0163MY3jR.eszJ2B0a(aAnYcst3);
            return;
        }
        synchronized (this) {
            aAnYcst = this.aXYSYCVY;
            if (aAnYcst != aAnYcst4) {
                aAnYcst2 = aAnYcst;
            } else {
                final MY3jR.InterfaceC0163MY3jR interfaceC0163MY3jR2 = this.eszJ2B0a;
                this.eszJ2B0a = new MY3jR.InterfaceC0163MY3jR() { // from class: q.PGzD6265
                    @Override // Q.MY3jR.InterfaceC0163MY3jR
                    public final void eszJ2B0a(AAnYcst aAnYcst5) {
                        AliKj1I.eLbhX59K(interfaceC0163MY3jR2, interfaceC0163MY3jR, aAnYcst5);
                    }
                };
                aAnYcst2 = null;
            }
        }
        if (aAnYcst2 != null) {
            interfaceC0163MY3jR.eszJ2B0a(aAnYcst);
        }
    }

    @Override // Q.AAnYcst
    public Object get() {
        return this.aXYSYCVY.get();
    }

    public static /* synthetic */ void zDWsfFRp(AAnYcst aAnYcst) {
    }
}
