package pmm4c;

import androidx.compose.runtime.ArqY6z;
import androidx.compose.runtime.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final int eLbhX59K(ArqY6z arqY6z) {
        int iAkPTh9t = arqY6z.akPTh9t();
        int iHtsFy = arqY6z.htsFy();
        while (iHtsFy >= 0 && !arqY6z.pGHyP(iHtsFy)) {
            iHtsFy = arqY6z.oG3PNj(iHtsFy);
        }
        int iCn2fu = iHtsFy + 1;
        int iNZaGFW = 0;
        while (iCn2fu < iAkPTh9t) {
            if (arqY6z.e13FQ6(iAkPTh9t, iCn2fu)) {
                if (arqY6z.pGHyP(iCn2fu)) {
                    iNZaGFW = 0;
                }
                iCn2fu++;
            } else {
                iNZaGFW += arqY6z.pGHyP(iCn2fu) ? 1 : arqY6z.nZaGFW(iCn2fu);
                iCn2fu += arqY6z.cn2fu(iCn2fu);
            }
        }
        return iNZaGFW;
    }

    public static final void ivfTYNl(ArqY6z arqY6z, androidx.compose.runtime.XbU7b xbU7b, int i10) {
        while (!arqY6z.ajI4U(i10)) {
            arqY6z.jQ1un5PA();
            if (arqY6z.pGHyP(arqY6z.htsFy())) {
                xbU7b.rjljd6i();
            }
            arqY6z.hOK23P5();
        }
    }

    public static final int zDWsfFRp(ArqY6z arqY6z, androidx.compose.runtime.LNd998w lNd998w, androidx.compose.runtime.XbU7b xbU7b) {
        int iFk0tr = arqY6z.fk0tr(lNd998w);
        Gyx10a.sVizei(arqY6z.akPTh9t() < iFk0tr);
        ivfTYNl(arqY6z, xbU7b, iFk0tr);
        int iELbhX59K = eLbhX59K(arqY6z);
        while (arqY6z.akPTh9t() < iFk0tr) {
            if (arqY6z.qCP0O(iFk0tr)) {
                if (arqY6z.rCZ0V()) {
                    xbU7b.oZ7qYn(arqY6z.sgCXktTD(arqY6z.akPTh9t()));
                    iELbhX59K = 0;
                }
                arqY6z.e0iijGfH();
            } else {
                iELbhX59K += arqY6z.rxiMtKDl();
            }
        }
        Gyx10a.sVizei(arqY6z.akPTh9t() == iFk0tr);
        return iELbhX59K;
    }
}
