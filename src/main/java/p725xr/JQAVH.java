package p725xr;

import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends O5Z56VT6 {
    public HicDZW gmzPK;
    public final Jg4Z0Io9 njNibPNp;
    public N1vNRFSd vo5p9AUA;

    public JQAVH(N1vNRFSd n1vNRFSd, Jg4Z0Io9 jg4Z0Io9) {
        this(n1vNRFSd, jg4Z0Io9.egsKh());
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public synchronized HicDZW zDWsfFRp() {
        try {
            if (this.gmzPK == null) {
                this.gmzPK = this.vo5p9AUA.qLLw0g(this.njNibPNp.egsKh()).eTQUrp();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.gmzPK;
    }

    public JQAVH(N1vNRFSd n1vNRFSd, byte[] bArr) {
        this.vo5p9AUA = n1vNRFSd;
        this.njNibPNp = new BcXKTU(MY3jR.oZ7qYn(bArr));
    }

    public JQAVH(HicDZW hicDZW, boolean z10) {
        this.gmzPK = hicDZW.eTQUrp();
        this.njNibPNp = new BcXKTU(hicDZW.q1ORKN(z10));
    }
}
