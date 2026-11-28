package Y;

import R.GU39Hcg;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements X9.N1vNRFSd {
    public final p134eb.MY3jR aXYSYCVY;
    public final p134eb.MY3jR dUI84;
    public final p134eb.MY3jR eLbhX59K;
    public final p134eb.MY3jR ivfTYNl;
    public final p134eb.MY3jR oZ7qYn;
    public final p134eb.MY3jR osx7Pl0E;
    public final p134eb.MY3jR zDWsfFRp;

    public W7Cnq5(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3, p134eb.MY3jR mY3jR4, p134eb.MY3jR mY3jR5, p134eb.MY3jR mY3jR6, p134eb.MY3jR mY3jR7) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR2;
        this.zDWsfFRp = mY3jR3;
        this.ivfTYNl = mY3jR4;
        this.osx7Pl0E = mY3jR5;
        this.dUI84 = mY3jR6;
        this.oZ7qYn = mY3jR7;
    }

    public static N1vNRFSd eLbhX59K(p183g.W7Cnq5 w7Cnq5, Q.AAnYcst aAnYcst, GU39Hcg gU39Hcg, Q.AAnYcst aAnYcst2, RemoteConfigManager remoteConfigManager, p004a0.MY3jR mY3jR, SessionManager sessionManager) {
        return new N1vNRFSd(w7Cnq5, aAnYcst, gU39Hcg, aAnYcst2, remoteConfigManager, mY3jR, sessionManager);
    }

    public static W7Cnq5 eszJ2B0a(p134eb.MY3jR mY3jR, p134eb.MY3jR mY3jR2, p134eb.MY3jR mY3jR3, p134eb.MY3jR mY3jR4, p134eb.MY3jR mY3jR5, p134eb.MY3jR mY3jR6, p134eb.MY3jR mY3jR7) {
        return new W7Cnq5(mY3jR, mY3jR2, mY3jR3, mY3jR4, mY3jR5, mY3jR6, mY3jR7);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((p183g.W7Cnq5) this.aXYSYCVY.get(), (Q.AAnYcst) this.eLbhX59K.get(), (GU39Hcg) this.zDWsfFRp.get(), (Q.AAnYcst) this.ivfTYNl.get(), (RemoteConfigManager) this.osx7Pl0E.get(), (p004a0.MY3jR) this.dUI84.get(), (SessionManager) this.oZ7qYn.get());
    }
}
