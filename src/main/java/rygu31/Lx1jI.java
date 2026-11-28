package rygu31;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI extends VI3TfJlk {
    public Lx1jI(nxhfvpq.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
    }

    private void rJCQt16(XbU7b xbU7b) {
        this.oZ7qYn.qLLw0g.add(xbU7b);
        xbU7b.q1ORKN.add(this.oZ7qYn);
    }

    @Override // rygu31.VI3TfJlk, rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        nxhfvpq.MY3jR mY3jR = (nxhfvpq.MY3jR) this.aXYSYCVY;
        int iKsKCnVS = mY3jR.ksKCnVS();
        Iterator it2 = this.oZ7qYn.q1ORKN.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it2.hasNext()) {
            int i12 = ((XbU7b) it2.next()).dUI84;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iKsKCnVS == 0 || iKsKCnVS == 2) {
            this.oZ7qYn.zDWsfFRp(i11 + mY3jR.vBYu1());
        } else {
            this.oZ7qYn.zDWsfFRp(i10 + mY3jR.vBYu1());
        }
    }

    @Override // rygu31.VI3TfJlk
    public void ivfTYNl() {
        nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd instanceof nxhfvpq.MY3jR) {
            int iKsKCnVS = ((nxhfvpq.MY3jR) n1vNRFSd).ksKCnVS();
            if (iKsKCnVS == 0 || iKsKCnVS == 1) {
                this.aXYSYCVY.qTUhfZ(this.oZ7qYn.dUI84);
            } else {
                this.aXYSYCVY.eS7gMnr(this.oZ7qYn.dUI84);
            }
        }
    }

    @Override // rygu31.VI3TfJlk
    public void osx7Pl0E() {
        this.eLbhX59K = null;
        this.oZ7qYn.eLbhX59K();
    }

    @Override // rygu31.VI3TfJlk
    public boolean uTIfLNK0() {
        return false;
    }

    @Override // rygu31.VI3TfJlk
    public void zDWsfFRp() {
        nxhfvpq.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd instanceof nxhfvpq.MY3jR) {
            this.oZ7qYn.aXYSYCVY = true;
            nxhfvpq.MY3jR mY3jR = (nxhfvpq.MY3jR) n1vNRFSd;
            int iKsKCnVS = mY3jR.ksKCnVS();
            boolean zHykDcAq = mY3jR.hykDcAq();
            int i10 = 0;
            if (iKsKCnVS == 0) {
                this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.LEFT;
                while (i10 < mY3jR.jQ1un5PA) {
                    nxhfvpq.N1vNRFSd n1vNRFSd2 = mY3jR.rxiMtKDl[i10];
                    if (zHykDcAq || n1vNRFSd2.wZvYQ() != 8) {
                        XbU7b xbU7b = n1vNRFSd2.ivfTYNl.oZ7qYn;
                        xbU7b.qLLw0g.add(this.oZ7qYn);
                        this.oZ7qYn.q1ORKN.add(xbU7b);
                    }
                    i10++;
                }
                rJCQt16(this.aXYSYCVY.ivfTYNl.oZ7qYn);
                rJCQt16(this.aXYSYCVY.ivfTYNl.rjljd6i);
                return;
            }
            if (iKsKCnVS == 1) {
                this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.RIGHT;
                while (i10 < mY3jR.jQ1un5PA) {
                    nxhfvpq.N1vNRFSd n1vNRFSd3 = mY3jR.rxiMtKDl[i10];
                    if (zHykDcAq || n1vNRFSd3.wZvYQ() != 8) {
                        XbU7b xbU7b2 = n1vNRFSd3.ivfTYNl.rjljd6i;
                        xbU7b2.qLLw0g.add(this.oZ7qYn);
                        this.oZ7qYn.q1ORKN.add(xbU7b2);
                    }
                    i10++;
                }
                rJCQt16(this.aXYSYCVY.ivfTYNl.oZ7qYn);
                rJCQt16(this.aXYSYCVY.ivfTYNl.rjljd6i);
                return;
            }
            if (iKsKCnVS == 2) {
                this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.TOP;
                while (i10 < mY3jR.jQ1un5PA) {
                    nxhfvpq.N1vNRFSd n1vNRFSd4 = mY3jR.rxiMtKDl[i10];
                    if (zHykDcAq || n1vNRFSd4.wZvYQ() != 8) {
                        XbU7b xbU7b3 = n1vNRFSd4.osx7Pl0E.oZ7qYn;
                        xbU7b3.qLLw0g.add(this.oZ7qYn);
                        this.oZ7qYn.q1ORKN.add(xbU7b3);
                    }
                    i10++;
                }
                rJCQt16(this.aXYSYCVY.osx7Pl0E.oZ7qYn);
                rJCQt16(this.aXYSYCVY.osx7Pl0E.rjljd6i);
                return;
            }
            if (iKsKCnVS != 3) {
                return;
            }
            this.oZ7qYn.ivfTYNl = XbU7b.MY3jR.BOTTOM;
            while (i10 < mY3jR.jQ1un5PA) {
                nxhfvpq.N1vNRFSd n1vNRFSd5 = mY3jR.rxiMtKDl[i10];
                if (zHykDcAq || n1vNRFSd5.wZvYQ() != 8) {
                    XbU7b xbU7b4 = n1vNRFSd5.osx7Pl0E.rjljd6i;
                    xbU7b4.qLLw0g.add(this.oZ7qYn);
                    this.oZ7qYn.q1ORKN.add(xbU7b4);
                }
                i10++;
            }
            rJCQt16(this.aXYSYCVY.osx7Pl0E.oZ7qYn);
            rJCQt16(this.aXYSYCVY.osx7Pl0E.rjljd6i);
        }
    }
}
