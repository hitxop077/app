package cnsuy;

import com.google.android.exoplayer2.IGWlX;
import com.google.android.exoplayer2.LzHtV;
import l1vhbl.LksRT6;
import t3jmd7k.H8UuVVi;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends N1vNRFSd {
    public final ZKBAd aXYSYCVY;
    public int dUI84;
    public final ZKBAd eLbhX59K;
    public boolean ivfTYNl;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    public XbU7b(LksRT6 lksRT6) {
        super(lksRT6);
        this.aXYSYCVY = new ZKBAd(H8UuVVi.eszJ2B0a);
        this.eLbhX59K = new ZKBAd(4);
    }

    @Override // cnsuy.N1vNRFSd
    public boolean aXYSYCVY(ZKBAd zKBAd) throws N1vNRFSd.MY3jR {
        int iJdF33N = zKBAd.jdF33N();
        int i10 = (iJdF33N >> 4) & 15;
        int i11 = iJdF33N & 15;
        if (i11 == 7) {
            this.dUI84 = i10;
            return i10 != 5;
        }
        StringBuilder sb2 = new StringBuilder(39);
        sb2.append("Video format not supported: ");
        sb2.append(i11);
        throw new N1vNRFSd.MY3jR(sb2.toString());
    }

    @Override // cnsuy.N1vNRFSd
    public boolean eLbhX59K(ZKBAd zKBAd, long j10) throws IGWlX {
        int iJdF33N = zKBAd.jdF33N();
        long jYxejkub = j10 + (((long) zKBAd.yxejkub()) * 1000);
        if (iJdF33N == 0 && !this.ivfTYNl) {
            ZKBAd zKBAd2 = new ZKBAd(new byte[zKBAd.eszJ2B0a()]);
            zKBAd.zPJpxWz(zKBAd2.zDWsfFRp(), 0, zKBAd.eszJ2B0a());
            tbabm.MY3jR mY3jRAXYSYCVY = tbabm.MY3jR.aXYSYCVY(zKBAd2);
            this.zDWsfFRp = mY3jRAXYSYCVY.aXYSYCVY;
            this.eszJ2B0a.aXYSYCVY(new LzHtV.AAnYcst().pXVfQS("video/avc").ceTXybVl(mY3jRAXYSYCVY.osx7Pl0E).supclA(mY3jRAXYSYCVY.eLbhX59K).sVizei(mY3jRAXYSYCVY.zDWsfFRp).akPTh9t(mY3jRAXYSYCVY.ivfTYNl).hOK23P5(mY3jRAXYSYCVY.eszJ2B0a).gA0EO());
            this.ivfTYNl = true;
            return false;
        }
        if (iJdF33N != 1 || !this.ivfTYNl) {
            return false;
        }
        int i10 = this.dUI84 == 1 ? 1 : 0;
        if (!this.osx7Pl0E && i10 == 0) {
            return false;
        }
        byte[] bArrZDWsfFRp = this.eLbhX59K.zDWsfFRp();
        bArrZDWsfFRp[0] = 0;
        bArrZDWsfFRp[1] = 0;
        bArrZDWsfFRp[2] = 0;
        int i11 = 4 - this.zDWsfFRp;
        int i12 = 0;
        while (zKBAd.eszJ2B0a() > 0) {
            zKBAd.zPJpxWz(this.eLbhX59K.zDWsfFRp(), i11, this.zDWsfFRp);
            this.eLbhX59K.fIz14cTt(0);
            int iEgsKh = this.eLbhX59K.egsKh();
            this.aXYSYCVY.fIz14cTt(0);
            this.eszJ2B0a.eLbhX59K(this.aXYSYCVY, 4);
            this.eszJ2B0a.eLbhX59K(zKBAd, iEgsKh);
            i12 = i12 + 4 + iEgsKh;
        }
        this.eszJ2B0a.osx7Pl0E(jYxejkub, i10, i12, 0, null);
        this.osx7Pl0E = true;
        return true;
    }
}
