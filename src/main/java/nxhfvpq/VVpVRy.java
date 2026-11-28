package nxhfvpq;

import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy extends JQAVH {
    public int k85yoboL = 0;
    public int pjLCAo = 0;
    public int ixFdeR = 0;
    public int yeAakhkZ = 0;
    public int nCkWf = 0;
    public int wzitIAJ8 = 0;
    public int g6RGH0 = 0;
    public int bYzRfh = 0;
    public boolean fDw2PHn = false;
    public int e0iijGfH = 0;
    public int fJF5ikJ = 0;
    public rygu31.AAnYcst.MY3jR xtDvlagA = new rygu31.AAnYcst.MY3jR();
    public rygu31.AAnYcst.InterfaceC2225AAnYcst kuaYnerb = null;

    public void bbHLTg0(int i10) {
        this.ixFdeR = i10;
        this.g6RGH0 = i10;
    }

    @Override // nxhfvpq.JQAVH, nxhfvpq.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        hykDcAq();
    }

    public int hdY4U1I() {
        return this.e0iijGfH;
    }

    public void hk3cm(int i10, int i11) {
        this.e0iijGfH = i10;
        this.fJF5ikJ = i11;
    }

    public void hykDcAq() {
        for (int i10 = 0; i10 < this.jQ1un5PA; i10++) {
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[i10];
            if (n1vNRFSd != null) {
                n1vNRFSd.yeAakhkZ(true);
            }
        }
    }

    public boolean i8UtiT() {
        return this.fDw2PHn;
    }

    public void iH2Sq1o7(boolean z10) {
        int i10 = this.nCkWf;
        if (i10 > 0 || this.wzitIAJ8 > 0) {
            if (z10) {
                this.g6RGH0 = this.wzitIAJ8;
                this.bYzRfh = i10;
            } else {
                this.g6RGH0 = i10;
                this.bYzRfh = this.wzitIAJ8;
            }
        }
    }

    public void kHUok5hr(int i10) {
        this.k85yoboL = i10;
    }

    public boolean ksKCnVS(HashSet hashSet) {
        for (int i10 = 0; i10 < this.jQ1un5PA; i10++) {
            if (hashSet.contains(this.rxiMtKDl[i10])) {
                return true;
            }
        }
        return false;
    }

    public void mO2eijT(int i10) {
        this.nCkWf = i10;
        this.g6RGH0 = i10;
        this.bYzRfh = i10;
    }

    public int mdZSo() {
        return this.bYzRfh;
    }

    public abstract void n40GqHTQ(int i10, int i11, int i12, int i13);

    public void p5ixf7A(int i10) {
        this.ixFdeR = i10;
        this.k85yoboL = i10;
        this.yeAakhkZ = i10;
        this.pjLCAo = i10;
        this.nCkWf = i10;
        this.wzitIAJ8 = i10;
    }

    public int pRC4y() {
        return this.k85yoboL;
    }

    public void pYrsb(int i10) {
        this.pjLCAo = i10;
    }

    public int q621agW() {
        return this.pjLCAo;
    }

    public void t6NhO2(int i10) {
        this.wzitIAJ8 = i10;
    }

    public void ueK9oLv(N1vNRFSd n1vNRFSd, N1vNRFSd.AAnYcst aAnYcst, int i10, N1vNRFSd.AAnYcst aAnYcst2, int i11) {
        while (this.kuaYnerb == null && ydGaB1bU() != null) {
            this.kuaYnerb = ((XbU7b) ydGaB1bU()).pYrsb();
        }
        rygu31.AAnYcst.MY3jR mY3jR = this.xtDvlagA;
        mY3jR.eszJ2B0a = aAnYcst;
        mY3jR.aXYSYCVY = aAnYcst2;
        mY3jR.eLbhX59K = i10;
        mY3jR.zDWsfFRp = i11;
        this.kuaYnerb.aXYSYCVY(n1vNRFSd, mY3jR);
        n1vNRFSd.tF6en9aP(this.xtDvlagA.ivfTYNl);
        n1vNRFSd.tV9jQB5(this.xtDvlagA.osx7Pl0E);
        n1vNRFSd.xAepMXB(this.xtDvlagA.oZ7qYn);
        n1vNRFSd.jwHWK(this.xtDvlagA.dUI84);
    }

    public int vBYu1() {
        return this.fJF5ikJ;
    }

    public boolean vY04b() {
        N1vNRFSd n1vNRFSd = this.htsFy;
        rygu31.AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcstPYrsb = n1vNRFSd != null ? ((XbU7b) n1vNRFSd).pYrsb() : null;
        if (interfaceC2225AAnYcstPYrsb == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.jQ1un5PA; i10++) {
            N1vNRFSd n1vNRFSd2 = this.rxiMtKDl[i10];
            if (n1vNRFSd2 != null && !(n1vNRFSd2 instanceof GU39Hcg)) {
                N1vNRFSd.AAnYcst aAnYcstSMxPLer = n1vNRFSd2.sMxPLer(0);
                N1vNRFSd.AAnYcst aAnYcstSMxPLer2 = n1vNRFSd2.sMxPLer(1);
                N1vNRFSd.AAnYcst aAnYcst = N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstSMxPLer != aAnYcst || n1vNRFSd2.sMxPLer == 1 || aAnYcstSMxPLer2 != aAnYcst || n1vNRFSd2.c1pvtY == 1) {
                    if (aAnYcstSMxPLer == aAnYcst) {
                        aAnYcstSMxPLer = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    }
                    if (aAnYcstSMxPLer2 == aAnYcst) {
                        aAnYcstSMxPLer2 = N1vNRFSd.AAnYcst.WRAP_CONTENT;
                    }
                    rygu31.AAnYcst.MY3jR mY3jR = this.xtDvlagA;
                    mY3jR.eszJ2B0a = aAnYcstSMxPLer;
                    mY3jR.aXYSYCVY = aAnYcstSMxPLer2;
                    mY3jR.eLbhX59K = n1vNRFSd2.akPTh9t();
                    this.xtDvlagA.zDWsfFRp = n1vNRFSd2.mK94T();
                    interfaceC2225AAnYcstPYrsb.aXYSYCVY(n1vNRFSd2, this.xtDvlagA);
                    n1vNRFSd2.tF6en9aP(this.xtDvlagA.ivfTYNl);
                    n1vNRFSd2.tV9jQB5(this.xtDvlagA.osx7Pl0E);
                    n1vNRFSd2.jwHWK(this.xtDvlagA.dUI84);
                }
            }
        }
        return true;
    }

    public void vZ7b2(boolean z10) {
        this.fDw2PHn = z10;
    }

    public int wsnPLH() {
        return this.g6RGH0;
    }

    public void znIff(int i10) {
        this.yeAakhkZ = i10;
        this.bYzRfh = i10;
    }
}
