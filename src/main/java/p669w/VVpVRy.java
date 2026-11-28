package p669w;

import C.W7Cnq5;
import com.google.firebase.sessions.api.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements AAnYcst {
    public final Bv3FS aXYSYCVY;
    public final ZKBAd eszJ2B0a;

    public VVpVRy(ZKBAd zKBAd, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = zKBAd;
        this.aXYSYCVY = new Bv3FS(w7Cnq5);
    }

    @Override // com.google.firebase.sessions.api.AAnYcst
    public AAnYcst.MY3jR aXYSYCVY() {
        return AAnYcst.MY3jR.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.AAnYcst
    public void eLbhX59K(AAnYcst.C0894AAnYcst c0894AAnYcst) {
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("App Quality Sessions session changed: " + c0894AAnYcst);
        this.aXYSYCVY.osx7Pl0E(c0894AAnYcst.eszJ2B0a());
    }

    @Override // com.google.firebase.sessions.api.AAnYcst
    public boolean eszJ2B0a() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public void ivfTYNl(String str) {
        this.aXYSYCVY.dUI84(str);
    }

    public String zDWsfFRp(String str) {
        return this.aXYSYCVY.eLbhX59K(str);
    }
}
