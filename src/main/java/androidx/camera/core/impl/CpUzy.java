package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CpUzy implements Ncz6mJ, PI2oT3rO, o6e1e5.NUIvmoc {
    public final OTtpwH fIz14cTt;
    public static final D4KLUvX.MY3jR sVizei = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.backpressureStrategy", nuw20tz.CWlPQz9u.AAnYcst.class);
    public static final D4KLUvX.MY3jR m7KrVcu = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final D4KLUvX.MY3jR rrOpSI = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.imageReaderProxyProvider", nuw20tz.FtRxP0tp.class);
    public static final D4KLUvX.MY3jR hOK23P5 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.outputImageFormat", nuw20tz.CWlPQz9u.N1vNRFSd.class);
    public static final D4KLUvX.MY3jR yiLiUsMh = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);
    public static final D4KLUvX.MY3jR gOqrBax = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    public CpUzy(OTtpwH oTtpwH) {
        this.fIz14cTt = oTtpwH;
    }

    public nuw20tz.FtRxP0tp baBvqf() {
        android.support.v4.media.MY3jR.eszJ2B0a(zDWsfFRp(rrOpSI, null));
        return null;
    }

    public int dhljW(int i10) {
        return ((Integer) zDWsfFRp(sVizei, Integer.valueOf(i10))).intValue();
    }

    public Boolean gbFHS2(Boolean bool) {
        return (Boolean) zDWsfFRp(gOqrBax, bool);
    }

    @Override // androidx.camera.core.impl.ArqY6z
    public D4KLUvX getConfig() {
        return this.fIz14cTt;
    }

    @Override // androidx.camera.core.impl.IDClkQ0
    public int getInputFormat() {
        return 35;
    }

    public int oFBLnx7(int i10) {
        return ((Integer) zDWsfFRp(hOK23P5, Integer.valueOf(i10))).intValue();
    }

    public int pXVfQS(int i10) {
        return ((Integer) zDWsfFRp(m7KrVcu, Integer.valueOf(i10))).intValue();
    }

    public Boolean zlPyDfl(Boolean bool) {
        return (Boolean) zDWsfFRp(yiLiUsMh, bool);
    }
}
