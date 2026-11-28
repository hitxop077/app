package p579t;

import Q.AAnYcst;
import Q.MY3jR;
import p727y.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public final MY3jR eszJ2B0a;

    public Bv3FS(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        ((p460p0.MY3jR) aAnYcst.get()).eszJ2B0a("firebase", n1vNRFSd);
        W7Cnq5.osx7Pl0E().aXYSYCVY("Registering RemoteConfig Rollouts subscriber");
    }

    public void aXYSYCVY(U080F u080f) {
        if (u080f == null) {
            W7Cnq5.osx7Pl0E().qLLw0g("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final N1vNRFSd n1vNRFSd = new N1vNRFSd(u080f);
            this.eszJ2B0a.eszJ2B0a(new MY3jR.InterfaceC0163MY3jR() { // from class: t.Lx1jI
                @Override // Q.MY3jR.InterfaceC0163MY3jR
                public final void eszJ2B0a(AAnYcst aAnYcst) {
                    Bv3FS.eszJ2B0a(n1vNRFSd, aAnYcst);
                }
            });
        }
    }
}
