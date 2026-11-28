package nxhfvpq;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa extends N1vNRFSd {
    public ArrayList rxiMtKDl;

    public SFMiYa() {
        this.rxiMtKDl = new ArrayList();
    }

    @Override // nxhfvpq.N1vNRFSd
    public void cNOKsX() {
        this.rxiMtKDl.clear();
        super.cNOKsX();
    }

    public void eLbhX59K(N1vNRFSd n1vNRFSd) {
        this.rxiMtKDl.add(n1vNRFSd);
        if (n1vNRFSd.ydGaB1bU() != null) {
            ((SFMiYa) n1vNRFSd.ydGaB1bU()).iH2Sq1o7(n1vNRFSd);
        }
        n1vNRFSd.xtDvlagA(this);
    }

    public void hykDcAq() {
        this.rxiMtKDl.clear();
    }

    public void iH2Sq1o7(N1vNRFSd n1vNRFSd) {
        this.rxiMtKDl.remove(n1vNRFSd);
        n1vNRFSd.cNOKsX();
    }

    public abstract void jAMNa31d();

    public ArrayList owktvLvb() {
        return this.rxiMtKDl;
    }

    @Override // nxhfvpq.N1vNRFSd
    public void pv6OM(olb60wb.RFQ3AA8 rfq3aa8) {
        super.pv6OM(rfq3aa8);
        int size = this.rxiMtKDl.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((N1vNRFSd) this.rxiMtKDl.get(i10)).pv6OM(rfq3aa8);
        }
    }

    public SFMiYa(int i10, int i11) {
        super(i10, i11);
        this.rxiMtKDl = new ArrayList();
    }
}
