package w1kfa9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Mxizm49z extends DrXCNOo9 {
    public static final Mxizm49z eLbhX59K = new Mxizm49z(new pahtxf.Lx1jI());
    public final pahtxf.Lx1jI aXYSYCVY;

    public Mxizm49z(pahtxf.Lx1jI lx1jI) {
        this.aXYSYCVY = lx1jI;
    }

    @Override // w1kfa9.DrXCNOo9, androidx.camera.core.impl.CuakH3s9.AAnYcst
    public void eszJ2B0a(androidx.camera.core.impl.Ncz6mJ ncz6mJ, androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR) {
        super.eszJ2B0a(ncz6mJ, mY3jR);
        if (!(ncz6mJ instanceof androidx.camera.core.impl.IvVqPzQ)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        androidx.camera.core.impl.IvVqPzQ ivVqPzQ = (androidx.camera.core.impl.IvVqPzQ) ncz6mJ;
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        if (ivVqPzQ.qCP0O()) {
            this.aXYSYCVY.eszJ2B0a(ivVqPzQ.pXVfQS(), c1570MY3jR);
        }
        mY3jR.ivfTYNl(c1570MY3jR.eszJ2B0a());
    }
}
