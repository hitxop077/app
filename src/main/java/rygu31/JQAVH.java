package rygu31;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH extends VI3TfJlk {
    public JQAVH(nxhfvpq.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        n1vNRFSd.ivfTYNl.osx7Pl0E();
        n1vNRFSd.osx7Pl0E.osx7Pl0E();
        this.osx7Pl0E = ((nxhfvpq.GU39Hcg) n1vNRFSd).jAMNa31d();
    }

    @Override // rygu31.VI3TfJlk, rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        XbU7b xbU7b = this.oZ7qYn;
        if (xbU7b.eLbhX59K && !xbU7b.zPJpxWz) {
            this.oZ7qYn.zDWsfFRp((int) ((((XbU7b) xbU7b.q1ORKN.get(0)).dUI84 * ((nxhfvpq.GU39Hcg) this.aXYSYCVY).ksKCnVS()) + 0.5f));
        }
    }

    @Override // rygu31.VI3TfJlk
    public void ivfTYNl() {
        if (((nxhfvpq.GU39Hcg) this.aXYSYCVY).jAMNa31d() == 1) {
            this.aXYSYCVY.qTUhfZ(this.oZ7qYn.dUI84);
        } else {
            this.aXYSYCVY.eS7gMnr(this.oZ7qYn.dUI84);
        }
    }

    @Override // rygu31.VI3TfJlk
    public void osx7Pl0E() {
        this.oZ7qYn.eLbhX59K();
    }

    public final void rJCQt16(XbU7b xbU7b) {
        this.oZ7qYn.qLLw0g.add(xbU7b);
        xbU7b.q1ORKN.add(this.oZ7qYn);
    }

    @Override // rygu31.VI3TfJlk
    public boolean uTIfLNK0() {
        return false;
    }

    @Override // rygu31.VI3TfJlk
    public void zDWsfFRp() {
        nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) this.aXYSYCVY;
        int iIH2Sq1o7 = gU39Hcg.iH2Sq1o7();
        int iHykDcAq = gU39Hcg.hykDcAq();
        gU39Hcg.ksKCnVS();
        if (gU39Hcg.jAMNa31d() == 1) {
            if (iIH2Sq1o7 != -1) {
                this.oZ7qYn.q1ORKN.add(this.aXYSYCVY.htsFy.ivfTYNl.oZ7qYn);
                this.aXYSYCVY.htsFy.ivfTYNl.oZ7qYn.qLLw0g.add(this.oZ7qYn);
                this.oZ7qYn.osx7Pl0E = iIH2Sq1o7;
            } else if (iHykDcAq != -1) {
                this.oZ7qYn.q1ORKN.add(this.aXYSYCVY.htsFy.ivfTYNl.rjljd6i);
                this.aXYSYCVY.htsFy.ivfTYNl.rjljd6i.qLLw0g.add(this.oZ7qYn);
                this.oZ7qYn.osx7Pl0E = -iHykDcAq;
            } else {
                XbU7b xbU7b = this.oZ7qYn;
                xbU7b.aXYSYCVY = true;
                xbU7b.q1ORKN.add(this.aXYSYCVY.htsFy.ivfTYNl.rjljd6i);
                this.aXYSYCVY.htsFy.ivfTYNl.rjljd6i.qLLw0g.add(this.oZ7qYn);
            }
            rJCQt16(this.aXYSYCVY.ivfTYNl.oZ7qYn);
            rJCQt16(this.aXYSYCVY.ivfTYNl.rjljd6i);
            return;
        }
        if (iIH2Sq1o7 != -1) {
            this.oZ7qYn.q1ORKN.add(this.aXYSYCVY.htsFy.osx7Pl0E.oZ7qYn);
            this.aXYSYCVY.htsFy.osx7Pl0E.oZ7qYn.qLLw0g.add(this.oZ7qYn);
            this.oZ7qYn.osx7Pl0E = iIH2Sq1o7;
        } else if (iHykDcAq != -1) {
            this.oZ7qYn.q1ORKN.add(this.aXYSYCVY.htsFy.osx7Pl0E.rjljd6i);
            this.aXYSYCVY.htsFy.osx7Pl0E.rjljd6i.qLLw0g.add(this.oZ7qYn);
            this.oZ7qYn.osx7Pl0E = -iHykDcAq;
        } else {
            XbU7b xbU7b2 = this.oZ7qYn;
            xbU7b2.aXYSYCVY = true;
            xbU7b2.q1ORKN.add(this.aXYSYCVY.htsFy.osx7Pl0E.rjljd6i);
            this.aXYSYCVY.htsFy.osx7Pl0E.rjljd6i.qLLw0g.add(this.oZ7qYn);
        }
        rJCQt16(this.aXYSYCVY.osx7Pl0E.oZ7qYn);
        rJCQt16(this.aXYSYCVY.osx7Pl0E.rjljd6i);
    }
}
