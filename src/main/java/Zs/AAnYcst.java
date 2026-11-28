package Zs;

import Hs.Bv3FS;
import Hs.GU39Hcg;
import Hs.HicDZW;
import Hs.SFMiYa;
import Hs.VI3TfJlk;
import Hs.VVpVRy;
import Ks.W7Cnq5;
import Qs.Lx1jI;
import Ys.XbU7b;
import java.io.IOException;
import p032at.IMpOqqn;
import p032at.LksRT6;
import p032at.O5Z56VT6;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static VI3TfJlk aXYSYCVY(LksRT6 lksRT6) throws IOException {
        byte[] encoded = lksRT6.getEncoded();
        int iOZ7qYn = lksRT6.ivfTYNl().oZ7qYn();
        int iAXYSYCVY = lksRT6.ivfTYNl().aXYSYCVY();
        int iEszJ2B0a = (int) IMpOqqn.eszJ2B0a(encoded, 0, 4);
        if (!IMpOqqn.q1ORKN(iAXYSYCVY, iEszJ2B0a)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrDUI84 = IMpOqqn.dUI84(encoded, 4, iOZ7qYn);
        int i10 = 4 + iOZ7qYn;
        byte[] bArrDUI85 = IMpOqqn.dUI84(encoded, i10, iOZ7qYn);
        int i11 = i10 + iOZ7qYn;
        byte[] bArrDUI86 = IMpOqqn.dUI84(encoded, i11, iOZ7qYn);
        int i12 = i11 + iOZ7qYn;
        byte[] bArrDUI87 = IMpOqqn.dUI84(encoded, i12, iOZ7qYn);
        int i13 = i12 + iOZ7qYn;
        byte[] bArrDUI88 = IMpOqqn.dUI84(encoded, i13, encoded.length - i13);
        try {
            p032at.MY3jR mY3jR = (p032at.MY3jR) IMpOqqn.osx7Pl0E(bArrDUI88, p032at.MY3jR.class);
            return mY3jR.getMaxIndex() != (1 << iAXYSYCVY) - 1 ? new VI3TfJlk(iEszJ2B0a, bArrDUI84, bArrDUI85, bArrDUI86, bArrDUI87, bArrDUI88, mY3jR.getMaxIndex()) : new VI3TfJlk(iEszJ2B0a, bArrDUI84, bArrDUI85, bArrDUI86, bArrDUI87, bArrDUI88);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDS: " + e10.getMessage());
        }
    }

    public static SFMiYa eLbhX59K(O5Z56VT6 o5z56vt6) throws IOException {
        byte[] encoded = o5z56vt6.getEncoded();
        int iOsx7Pl0E = o5z56vt6.ivfTYNl().osx7Pl0E();
        int iEszJ2B0a = o5z56vt6.ivfTYNl().eszJ2B0a();
        int i10 = (iEszJ2B0a + 7) / 8;
        long jEszJ2B0a = (int) IMpOqqn.eszJ2B0a(encoded, 0, i10);
        if (!IMpOqqn.q1ORKN(iEszJ2B0a, jEszJ2B0a)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrDUI84 = IMpOqqn.dUI84(encoded, i10, iOsx7Pl0E);
        int i11 = i10 + iOsx7Pl0E;
        byte[] bArrDUI85 = IMpOqqn.dUI84(encoded, i11, iOsx7Pl0E);
        int i12 = i11 + iOsx7Pl0E;
        byte[] bArrDUI86 = IMpOqqn.dUI84(encoded, i12, iOsx7Pl0E);
        int i13 = i12 + iOsx7Pl0E;
        byte[] bArrDUI87 = IMpOqqn.dUI84(encoded, i13, iOsx7Pl0E);
        int i14 = i13 + iOsx7Pl0E;
        byte[] bArrDUI88 = IMpOqqn.dUI84(encoded, i14, encoded.length - i14);
        try {
            p032at.AAnYcst aAnYcst = (p032at.AAnYcst) IMpOqqn.osx7Pl0E(bArrDUI88, p032at.AAnYcst.class);
            return aAnYcst.getMaxIndex() != (1 << iEszJ2B0a) - 1 ? new SFMiYa(jEszJ2B0a, bArrDUI84, bArrDUI85, bArrDUI86, bArrDUI87, bArrDUI88, aAnYcst.getMaxIndex()) : new SFMiYa(jEszJ2B0a, bArrDUI84, bArrDUI85, bArrDUI86, bArrDUI87, bArrDUI88);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDSStateMap: " + e10.getMessage());
        }
    }

    public static p486pr.VI3TfJlk eszJ2B0a(Or.AAnYcst aAnYcst, ItX6BnZf itX6BnZf) throws IOException {
        if (aAnYcst instanceof p609tt.MY3jR) {
            p609tt.MY3jR mY3jR = (p609tt.MY3jR) aAnYcst;
            return new p486pr.VI3TfJlk(N1vNRFSd.c1pvtY(mY3jR.eLbhX59K()), new BcXKTU(mY3jR.aXYSYCVY()), itX6BnZf);
        }
        if (aAnYcst instanceof Xs.AAnYcst) {
            Xs.AAnYcst aAnYcst2 = (Xs.AAnYcst) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(GU39Hcg.jAM6dcNA, new HicDZW(N1vNRFSd.fk0tr(aAnYcst2.aXYSYCVY()))), new BcXKTU(aAnYcst2.eLbhX59K()));
        }
        if (aAnYcst instanceof Rs.MY3jR) {
            p696wr.AAnYcst aAnYcst3 = new p696wr.AAnYcst(GU39Hcg.bsO5Vo);
            short[] sArrAXYSYCVY = ((Rs.MY3jR) aAnYcst).aXYSYCVY();
            byte[] bArr = new byte[sArrAXYSYCVY.length * 2];
            for (int i10 = 0; i10 != sArrAXYSYCVY.length; i10++) {
                wt.SFMiYa.jdF33N(sArrAXYSYCVY[i10], bArr, i10 * 2);
            }
            return new p486pr.VI3TfJlk(aAnYcst3, new BcXKTU(bArr));
        }
        if (aAnYcst instanceof Lx1jI) {
            Lx1jI lx1jI = (Lx1jI) aAnYcst;
            byte[] bArrAXYSYCVY = Qs.MY3jR.osx7Pl0E().rjljd6i(1).eLbhX59K(lx1jI).aXYSYCVY();
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(p486pr.SFMiYa.leZeY), new BcXKTU(bArrAXYSYCVY), itX6BnZf, Qs.MY3jR.osx7Pl0E().rjljd6i(1).eLbhX59K(lx1jI.uYRSwDm()).aXYSYCVY());
        }
        if (aAnYcst instanceof Qs.RFQ3AA8) {
            Qs.RFQ3AA8 rfq3aa8 = (Qs.RFQ3AA8) aAnYcst;
            byte[] bArrAXYSYCVY2 = Qs.MY3jR.osx7Pl0E().rjljd6i(rfq3aa8.dUI84()).eLbhX59K(rfq3aa8).aXYSYCVY();
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(p486pr.SFMiYa.leZeY), new BcXKTU(bArrAXYSYCVY2), itX6BnZf, Qs.MY3jR.osx7Pl0E().rjljd6i(rfq3aa8.dUI84()).eLbhX59K(rfq3aa8.oZ7qYn().zDWsfFRp()).aXYSYCVY());
        }
        if (aAnYcst instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.egsKh(xbU7b.aXYSYCVY())), new BcXKTU(xbU7b.getEncoded()), itX6BnZf, xbU7b.eLbhX59K());
        }
        if (aAnYcst instanceof Us.RFQ3AA8) {
            Us.RFQ3AA8 rfq3aa9 = (Us.RFQ3AA8) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.bsO5Vo(rfq3aa9.aXYSYCVY())), new BcXKTU(rfq3aa9.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.mTWLV(w7Cnq5.aXYSYCVY())), new Hs.MY3jR(0, w7Cnq5.ivfTYNl(), w7Cnq5.zDWsfFRp(), w7Cnq5.osx7Pl0E(), w7Cnq5.eLbhX59K(), w7Cnq5.dUI84(), new Hs.AAnYcst(w7Cnq5.oZ7qYn())), itX6BnZf);
        }
        if (aAnYcst instanceof LksRT6) {
            LksRT6 lksRT6 = (LksRT6) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(GU39Hcg.sMxPLer, new Bv3FS(lksRT6.ivfTYNl().aXYSYCVY(), N1vNRFSd.d3penA(lksRT6.aXYSYCVY()))), aXYSYCVY(lksRT6), itX6BnZf);
        }
        if (aAnYcst instanceof O5Z56VT6) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(GU39Hcg.fk0tr, new VVpVRy(o5z56vt6.ivfTYNl().eszJ2B0a(), o5z56vt6.ivfTYNl().aXYSYCVY(), N1vNRFSd.d3penA(o5z56vt6.aXYSYCVY()))), eLbhX59K(o5z56vt6), itX6BnZf);
        }
        if (aAnYcst instanceof p578st.AAnYcst) {
            p578st.AAnYcst aAnYcst4 = (p578st.AAnYcst) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(GU39Hcg.uYRSwDm), new Hs.XbU7b(aAnYcst4.osx7Pl0E(), aAnYcst4.ivfTYNl(), aAnYcst4.eLbhX59K(), aAnYcst4.zDWsfFRp(), aAnYcst4.dUI84(), N1vNRFSd.rjljd6i(aAnYcst4.aXYSYCVY())));
        }
        if (aAnYcst instanceof Os.N1vNRFSd) {
            Os.N1vNRFSd n1vNRFSd = (Os.N1vNRFSd) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.dUI84(n1vNRFSd.aXYSYCVY())), new BcXKTU(n1vNRFSd.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof Ws.N1vNRFSd) {
            Ws.N1vNRFSd n1vNRFSd2 = (Ws.N1vNRFSd) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.nyeBEo(n1vNRFSd2.aXYSYCVY())), new BcXKTU(n1vNRFSd2.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof Ss.RFQ3AA8) {
            Ss.RFQ3AA8 rfq3aa10 = (Ss.RFQ3AA8) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.jAM6dcNA(rfq3aa10.aXYSYCVY())), new BcXKTU(rfq3aa10.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof Ns.RFQ3AA8) {
            Ns.RFQ3AA8 rfq3aa11 = (Ns.RFQ3AA8) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.ivfTYNl(rfq3aa11.aXYSYCVY())), new Hs.RFQ3AA8(0, rfq3aa11.osx7Pl0E(), rfq3aa11.eLbhX59K(), rfq3aa11.ivfTYNl(), new Hs.LNd998w(rfq3aa11.zDWsfFRp())), itX6BnZf);
        }
        if (aAnYcst instanceof Ms.N1vNRFSd) {
            Ms.N1vNRFSd n1vNRFSd3 = (Ms.N1vNRFSd) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.uYRSwDm(n1vNRFSd3.aXYSYCVY())), new BcXKTU(n1vNRFSd3.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof Ts.RFQ3AA8) {
            Ts.RFQ3AA8 rfq3aa12 = (Ts.RFQ3AA8) aAnYcst;
            p211gr.W7Cnq5 w7Cnq6 = new p211gr.W7Cnq5();
            w7Cnq6.eszJ2B0a(new BcXKTU(rfq3aa12.eLbhX59K()));
            w7Cnq6.eszJ2B0a(new BcXKTU(rfq3aa12.ivfTYNl()));
            w7Cnq6.eszJ2B0a(new BcXKTU(rfq3aa12.osx7Pl0E()));
            w7Cnq6.eszJ2B0a(new BcXKTU(rfq3aa12.zDWsfFRp()));
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.oyaOvpOs(rfq3aa12.aXYSYCVY())), new FjjWA4N(w7Cnq6), itX6BnZf);
        }
        if (aAnYcst instanceof Ts.W7Cnq5) {
            Ts.W7Cnq5 w7Cnq7 = (Ts.W7Cnq5) aAnYcst;
            p211gr.W7Cnq5 w7Cnq8 = new p211gr.W7Cnq5();
            w7Cnq8.eszJ2B0a(new BcXKTU(w7Cnq7.eLbhX59K()));
            w7Cnq8.eszJ2B0a(new BcXKTU(w7Cnq7.zDWsfFRp()));
            w7Cnq8.eszJ2B0a(new BcXKTU(w7Cnq7.osx7Pl0E()));
            w7Cnq8.eszJ2B0a(new BcXKTU(w7Cnq7.dUI84()));
            w7Cnq8.eszJ2B0a(new BcXKTU(w7Cnq7.ivfTYNl()));
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.jdF33N(w7Cnq7.aXYSYCVY())), new FjjWA4N(w7Cnq8), itX6BnZf);
        }
        if (aAnYcst instanceof Ls.LNd998w) {
            Ls.LNd998w lNd998w = (Ls.LNd998w) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.eLbhX59K(lNd998w.aXYSYCVY())), new BcXKTU(lNd998w.getEncoded()), itX6BnZf, lNd998w.eLbhX59K().getEncoded());
        }
        if (aAnYcst instanceof Js.LNd998w) {
            Js.LNd998w lNd998w2 = (Js.LNd998w) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.eszJ2B0a(lNd998w2.aXYSYCVY())), new BcXKTU(lNd998w2.getEncoded()), itX6BnZf);
        }
        if (aAnYcst instanceof Ps.N1vNRFSd) {
            Ps.N1vNRFSd n1vNRFSd4 = (Ps.N1vNRFSd) aAnYcst;
            return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.q1ORKN(n1vNRFSd4.aXYSYCVY())), new BcXKTU(n1vNRFSd4.getEncoded()), itX6BnZf);
        }
        if (!(aAnYcst instanceof Vs.W7Cnq5)) {
            throw new IOException("key parameters not recognized");
        }
        Vs.W7Cnq5 w7Cnq9 = (Vs.W7Cnq5) aAnYcst;
        return new p486pr.VI3TfJlk(new p696wr.AAnYcst(N1vNRFSd.mK94T(w7Cnq9.aXYSYCVY())), new BcXKTU(w7Cnq9.getEncoded()), itX6BnZf);
    }
}
