package fe7pvu7u;

import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.OTtpwH;
import androidx.camera.core.impl.PI2oT3rO;
import dyzrs.B7egvu;
import java.util.Objects;
import o6e1e5.NUIvmoc;
import wodoxfe.HicDZW;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements Ncz6mJ, PI2oT3rO, NUIvmoc {
    public final OTtpwH fIz14cTt;
    public static final D4KLUvX.MY3jR sVizei = D4KLUvX.MY3jR.eszJ2B0a("camerax.video.VideoCapture.videoOutput", B7egvu.class);
    public static final D4KLUvX.MY3jR m7KrVcu = D4KLUvX.MY3jR.eszJ2B0a("camerax.video.VideoCapture.videoEncoderInfoFinder", FtRxP0tp.MY3jR.class);
    public static final D4KLUvX.MY3jR rrOpSI = D4KLUvX.MY3jR.eszJ2B0a("camerax.video.VideoCapture.forceEnableSurfaceProcessing", Boolean.class);

    public MY3jR(OTtpwH oTtpwH) {
        HicDZW.eszJ2B0a(oTtpwH.ivfTYNl(sVizei));
        this.fIz14cTt = oTtpwH;
    }

    public boolean baBvqf() {
        Boolean bool = (Boolean) zDWsfFRp(rrOpSI, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public FtRxP0tp.MY3jR dhljW() {
        FtRxP0tp.MY3jR mY3jR = (FtRxP0tp.MY3jR) eszJ2B0a(m7KrVcu);
        Objects.requireNonNull(mY3jR);
        return mY3jR;
    }

    @Override // androidx.camera.core.impl.ArqY6z
    public D4KLUvX getConfig() {
        return this.fIz14cTt;
    }

    @Override // androidx.camera.core.impl.IDClkQ0
    public int getInputFormat() {
        return 34;
    }

    public B7egvu pXVfQS() {
        B7egvu b7egvu = (B7egvu) eszJ2B0a(sVizei);
        Objects.requireNonNull(b7egvu);
        return b7egvu;
    }
}
