package dklu2j7;

import com.google.android.gms.cast.framework.media.widget.CastSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends gqjl703.MY3jR implements uted8rvi.RFQ3AA8.AAnYcst {
    public final CastSeekBar aXYSYCVY;
    public final long eLbhX59K;
    public final gqjl703.RFQ3AA8 zDWsfFRp;

    public AAnYcst(CastSeekBar castSeekBar, long j10, gqjl703.RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = castSeekBar;
        this.eLbhX59K = j10;
        this.zDWsfFRp = rfq3aa8;
        dUI84();
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        dUI84();
    }

    public final void dUI84() {
        osx7Pl0E();
        super.eszJ2B0a();
        this.aXYSYCVY.zDWsfFRp(null);
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        super.eszJ2B0a();
        dUI84();
    }

    @Override // gqjl703.MY3jR
    public final uted8rvi.RFQ3AA8 eszJ2B0a() {
        return super.eszJ2B0a();
    }

    public final void ivfTYNl() {
        super.eszJ2B0a();
        CastSeekBar castSeekBar = this.aXYSYCVY;
        castSeekBar.zYD7SXW6 = null;
        castSeekBar.postInvalidate();
    }

    public final void osx7Pl0E() {
        super.eszJ2B0a();
        this.aXYSYCVY.setEnabled(false);
        u0o4ehiy.N1vNRFSd n1vNRFSd = new u0o4ehiy.N1vNRFSd();
        n1vNRFSd.eszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        n1vNRFSd.aXYSYCVY = this.zDWsfFRp.aXYSYCVY();
        n1vNRFSd.eLbhX59K = (int) (-this.zDWsfFRp.ivfTYNl());
        super.eszJ2B0a();
        n1vNRFSd.zDWsfFRp = this.zDWsfFRp.eszJ2B0a();
        super.eszJ2B0a();
        n1vNRFSd.ivfTYNl = this.zDWsfFRp.eszJ2B0a();
        super.eszJ2B0a();
        n1vNRFSd.osx7Pl0E = false;
        this.aXYSYCVY.ivfTYNl(n1vNRFSd);
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        super.eszJ2B0a();
        super.zDWsfFRp();
        dUI84();
    }
}
