package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public class IJQvNt extends JQAVH {
    public IJQvNt(JmXmcSi jmXmcSi, VI3TfJlk vI3TfJlk, RkdvoZ rkdvoZ, int i10, RkdvoZ rkdvoZ2) {
        super(jmXmcSi, vI3TfJlk, rkdvoZ, i10, rkdvoZ2);
    }

    @Override // p211gr.JQAVH
    public AliKj1I nyeBEo() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(4);
        JmXmcSi jmXmcSi = this.njNibPNp;
        if (jmXmcSi != null) {
            w7Cnq5.eszJ2B0a(jmXmcSi);
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        RkdvoZ rkdvoZ = this.gmzPK;
        if (rkdvoZ != null) {
            w7Cnq5.eszJ2B0a(rkdvoZ.c1pvtY());
        }
        int i10 = this.zYD7SXW6;
        w7Cnq5.eszJ2B0a(new MCUSO(i10 == 0, i10, this.xINpNt2d));
        return new FjjWA4N(w7Cnq5);
    }

    public IJQvNt(FjjWA4N fjjWA4N) {
        super(fjjWA4N);
    }

    @Override // p211gr.JQAVH, p211gr.RkdvoZ
    public RkdvoZ c1pvtY() {
        return this;
    }

    @Override // p211gr.RkdvoZ
    public RkdvoZ eImdmIyv() {
        return this;
    }
}
