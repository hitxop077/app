package cnsuy;

import com.google.android.exoplayer2.LzHtV;
import java.util.Collections;
import l1vhbl.LksRT6;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    public static final int[] ivfTYNl = {5512, 11025, 22050, 44100};
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public int zDWsfFRp;

    public MY3jR(LksRT6 lksRT6) {
        super(lksRT6);
    }

    @Override // cnsuy.N1vNRFSd
    public boolean aXYSYCVY(ZKBAd zKBAd) throws N1vNRFSd.MY3jR {
        if (this.aXYSYCVY) {
            zKBAd.sVizei(1);
        } else {
            int iJdF33N = zKBAd.jdF33N();
            int i10 = (iJdF33N >> 4) & 15;
            this.zDWsfFRp = i10;
            if (i10 == 2) {
                this.eszJ2B0a.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS("audio/mpeg").egsKh(1).baBvqf(ivfTYNl[(iJdF33N >> 2) & 3]).gA0EO());
                this.eLbhX59K = true;
            } else if (i10 == 7 || i10 == 8) {
                this.eszJ2B0a.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").egsKh(1).baBvqf(8000).gA0EO());
                this.eLbhX59K = true;
            } else if (i10 != 10) {
                int i11 = this.zDWsfFRp;
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Audio format not supported: ");
                sb2.append(i11);
                throw new N1vNRFSd.MY3jR(sb2.toString());
            }
            this.aXYSYCVY = true;
        }
        return true;
    }

    @Override // cnsuy.N1vNRFSd
    public boolean eLbhX59K(ZKBAd zKBAd, long j10) {
        if (this.zDWsfFRp == 2) {
            int iEszJ2B0a = zKBAd.eszJ2B0a();
            this.eszJ2B0a.eLbhX59K(zKBAd, iEszJ2B0a);
            this.eszJ2B0a.osx7Pl0E(j10, 1, iEszJ2B0a, 0, null);
            return true;
        }
        int iJdF33N = zKBAd.jdF33N();
        if (iJdF33N != 0 || this.eLbhX59K) {
            if (this.zDWsfFRp == 10 && iJdF33N != 1) {
                return false;
            }
            int iEszJ2B0a2 = zKBAd.eszJ2B0a();
            this.eszJ2B0a.eLbhX59K(zKBAd, iEszJ2B0a2);
            this.eszJ2B0a.osx7Pl0E(j10, 1, iEszJ2B0a2, 0, null);
            return true;
        }
        int iEszJ2B0a3 = zKBAd.eszJ2B0a();
        byte[] bArr = new byte[iEszJ2B0a3];
        zKBAd.zPJpxWz(bArr, 0, iEszJ2B0a3);
        q57uv07c.MY3jR.AAnYcst aAnYcstIvfTYNl = q57uv07c.MY3jR.ivfTYNl(bArr);
        this.eszJ2B0a.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS("audio/mp4a-latm").ceTXybVl(aAnYcstIvfTYNl.eLbhX59K).egsKh(aAnYcstIvfTYNl.aXYSYCVY).baBvqf(aAnYcstIvfTYNl.eszJ2B0a).hOK23P5(Collections.singletonList(bArr)).gA0EO());
        this.eLbhX59K = true;
        return false;
    }
}
