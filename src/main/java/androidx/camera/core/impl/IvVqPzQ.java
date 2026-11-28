package androidx.camera.core.impl;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IvVqPzQ implements Ncz6mJ, PI2oT3rO, o6e1e5.HicDZW {
    public static final D4KLUvX.MY3jR akPTh9t;
    public static final D4KLUvX.MY3jR bzHsCEa;
    public static final D4KLUvX.MY3jR gOqrBax;
    public static final D4KLUvX.MY3jR hOK23P5;
    public static final D4KLUvX.MY3jR htsFy;
    public static final D4KLUvX.MY3jR jNLC3lHE;
    public static final D4KLUvX.MY3jR kOOHmYh;
    public static final D4KLUvX.MY3jR m7KrVcu;
    public static final D4KLUvX.MY3jR oqgjooY;
    public static final D4KLUvX.MY3jR rrOpSI;
    public static final D4KLUvX.MY3jR sVizei;
    public static final D4KLUvX.MY3jR wZvYQ;
    public static final D4KLUvX.MY3jR yiLiUsMh;
    public final OTtpwH fIz14cTt;

    static {
        Class cls = Integer.TYPE;
        sVizei = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.captureMode", cls);
        m7KrVcu = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.flashMode", cls);
        rrOpSI = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.captureBundle", Q5YIo.class);
        hOK23P5 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.bufferFormat", Integer.class);
        yiLiUsMh = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.outputFormat", Integer.class);
        gOqrBax = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        bzHsCEa = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.imageReaderProxyProvider", nuw20tz.FtRxP0tp.class);
        jNLC3lHE = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        kOOHmYh = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.flashType", cls);
        wZvYQ = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        akPTh9t = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageCapture.screenFlash", nuw20tz.B7egvu.JQAVH.class);
        oqgjooY = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.postviewResolutionSelector", v2muo1.RFQ3AA8.class);
        htsFy = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public IvVqPzQ(OTtpwH oTtpwH) {
        this.fIz14cTt = oTtpwH;
    }

    public int baBvqf(int i10) {
        return ((Integer) zDWsfFRp(m7KrVcu, Integer.valueOf(i10))).intValue();
    }

    public nuw20tz.B7egvu.JQAVH cn2fu() {
        return (nuw20tz.B7egvu.JQAVH) zDWsfFRp(akPTh9t, null);
    }

    public Q5YIo dhljW(Q5YIo q5YIo) {
        return (Q5YIo) zDWsfFRp(rrOpSI, q5YIo);
    }

    public Executor gbFHS2(Executor executor) {
        return (Executor) zDWsfFRp(o6e1e5.HicDZW.myMyVU, executor);
    }

    @Override // androidx.camera.core.impl.ArqY6z
    public D4KLUvX getConfig() {
        return this.fIz14cTt;
    }

    @Override // androidx.camera.core.impl.IDClkQ0
    public int getInputFormat() {
        return ((Integer) eszJ2B0a(IDClkQ0.zPJpxWz)).intValue();
    }

    public nuw20tz.FtRxP0tp oFBLnx7() {
        android.support.v4.media.MY3jR.eszJ2B0a(zDWsfFRp(bzHsCEa, null));
        return null;
    }

    public int pXVfQS() {
        return ((Integer) eszJ2B0a(sVizei)).intValue();
    }

    public boolean qCP0O() {
        return ivfTYNl(sVizei);
    }

    public int supclA() {
        return ((Integer) eszJ2B0a(wZvYQ)).intValue();
    }

    public int zlPyDfl(int i10) {
        return ((Integer) zDWsfFRp(kOOHmYh, Integer.valueOf(i10))).intValue();
    }
}
