package com.google.android.exoplayer2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements t3jmd7k.JmXmcSi {
    public boolean fdmP9GD;
    public LV4CzgpJ gmzPK;
    public final t3jmd7k.AfGFIA njNibPNp;
    public final MY3jR vo5p9AUA;
    public boolean xINpNt2d = true;
    public t3jmd7k.JmXmcSi zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onPlaybackParametersChanged(Xad7syi xad7syi);
    }

    public Jg4Z0Io9(MY3jR mY3jR, t3jmd7k.LNd998w lNd998w) {
        this.vo5p9AUA = mY3jR;
        this.njNibPNp = new t3jmd7k.AfGFIA(lNd998w);
    }

    public void aXYSYCVY(LV4CzgpJ lV4CzgpJ) throws IMpOqqn {
        t3jmd7k.JmXmcSi jmXmcSi;
        t3jmd7k.JmXmcSi jmXmcSiOyaOvpOs = lV4CzgpJ.oyaOvpOs();
        if (jmXmcSiOyaOvpOs == null || jmXmcSiOyaOvpOs == (jmXmcSi = this.zYD7SXW6)) {
            return;
        }
        if (jmXmcSi != null) {
            throw IMpOqqn.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.zYD7SXW6 = jmXmcSiOyaOvpOs;
        this.gmzPK = lV4CzgpJ;
        jmXmcSiOyaOvpOs.ivfTYNl(this.njNibPNp.osx7Pl0E());
    }

    public void dUI84() {
        this.fdmP9GD = true;
        this.njNibPNp.aXYSYCVY();
    }

    public void eLbhX59K(long j10) {
        this.njNibPNp.eszJ2B0a(j10);
    }

    public void eszJ2B0a(LV4CzgpJ lV4CzgpJ) {
        if (lV4CzgpJ == this.gmzPK) {
            this.zYD7SXW6 = null;
            this.gmzPK = null;
            this.xINpNt2d = true;
        }
    }

    @Override // t3jmd7k.JmXmcSi
    public void ivfTYNl(Xad7syi xad7syi) {
        t3jmd7k.JmXmcSi jmXmcSi = this.zYD7SXW6;
        if (jmXmcSi != null) {
            jmXmcSi.ivfTYNl(xad7syi);
            xad7syi = this.zYD7SXW6.osx7Pl0E();
        }
        this.njNibPNp.ivfTYNl(xad7syi);
    }

    @Override // t3jmd7k.JmXmcSi
    public long nyeBEo() {
        return this.xINpNt2d ? this.njNibPNp.nyeBEo() : ((t3jmd7k.JmXmcSi) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).nyeBEo();
    }

    public void oZ7qYn() {
        this.fdmP9GD = false;
        this.njNibPNp.eLbhX59K();
    }

    @Override // t3jmd7k.JmXmcSi
    public Xad7syi osx7Pl0E() {
        t3jmd7k.JmXmcSi jmXmcSi = this.zYD7SXW6;
        return jmXmcSi != null ? jmXmcSi.osx7Pl0E() : this.njNibPNp.osx7Pl0E();
    }

    public long rjljd6i(boolean z10) {
        zPJpxWz(z10);
        return nyeBEo();
    }

    public final boolean zDWsfFRp(boolean z10) {
        LV4CzgpJ lV4CzgpJ = this.gmzPK;
        if (lV4CzgpJ == null || lV4CzgpJ.eLbhX59K()) {
            return true;
        }
        if (this.gmzPK.eszJ2B0a()) {
            return false;
        }
        return z10 || this.gmzPK.zPJpxWz();
    }

    public final void zPJpxWz(boolean z10) {
        if (zDWsfFRp(z10)) {
            this.xINpNt2d = true;
            if (this.fdmP9GD) {
                this.njNibPNp.aXYSYCVY();
                return;
            }
            return;
        }
        t3jmd7k.JmXmcSi jmXmcSi = (t3jmd7k.JmXmcSi) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6);
        long jNyeBEo = jmXmcSi.nyeBEo();
        if (this.xINpNt2d) {
            if (jNyeBEo < this.njNibPNp.nyeBEo()) {
                this.njNibPNp.eLbhX59K();
                return;
            } else {
                this.xINpNt2d = false;
                if (this.fdmP9GD) {
                    this.njNibPNp.aXYSYCVY();
                }
            }
        }
        this.njNibPNp.eszJ2B0a(jNyeBEo);
        Xad7syi xad7syiOsx7Pl0E = jmXmcSi.osx7Pl0E();
        if (xad7syiOsx7Pl0E.equals(this.njNibPNp.osx7Pl0E())) {
            return;
        }
        this.njNibPNp.ivfTYNl(xad7syiOsx7Pl0E);
        this.vo5p9AUA.onPlaybackParametersChanged(xad7syiOsx7Pl0E);
    }
}
