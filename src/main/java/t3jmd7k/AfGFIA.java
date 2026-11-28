package t3jmd7k;

import com.google.android.exoplayer2.Xad7syi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA implements JmXmcSi {
    public long gmzPK;
    public final LNd998w njNibPNp;
    public boolean vo5p9AUA;
    public Xad7syi xINpNt2d = Xad7syi.zYD7SXW6;
    public long zYD7SXW6;

    public AfGFIA(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    public void aXYSYCVY() {
        if (this.vo5p9AUA) {
            return;
        }
        this.zYD7SXW6 = this.njNibPNp.eszJ2B0a();
        this.vo5p9AUA = true;
    }

    public void eLbhX59K() {
        if (this.vo5p9AUA) {
            eszJ2B0a(nyeBEo());
            this.vo5p9AUA = false;
        }
    }

    public void eszJ2B0a(long j10) {
        this.gmzPK = j10;
        if (this.vo5p9AUA) {
            this.zYD7SXW6 = this.njNibPNp.eszJ2B0a();
        }
    }

    @Override // t3jmd7k.JmXmcSi
    public void ivfTYNl(Xad7syi xad7syi) {
        if (this.vo5p9AUA) {
            eszJ2B0a(nyeBEo());
        }
        this.xINpNt2d = xad7syi;
    }

    @Override // t3jmd7k.JmXmcSi
    public long nyeBEo() {
        long j10 = this.gmzPK;
        if (!this.vo5p9AUA) {
            return j10;
        }
        long jEszJ2B0a = this.njNibPNp.eszJ2B0a() - this.zYD7SXW6;
        Xad7syi xad7syi = this.xINpNt2d;
        return j10 + (xad7syi.njNibPNp == 1.0f ? YcaGN.asrpyB(jEszJ2B0a) : xad7syi.aXYSYCVY(jEszJ2B0a));
    }

    @Override // t3jmd7k.JmXmcSi
    public Xad7syi osx7Pl0E() {
        return this.xINpNt2d;
    }
}
