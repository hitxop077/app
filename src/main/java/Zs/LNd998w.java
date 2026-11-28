package Zs;

import Hs.GU39Hcg;
import Hs.Gyx10a;
import Hs.HicDZW;
import Hs.U080F;
import Hs.VVpVRy;
import Os.XbU7b;
import Qs.Bv3FS;
import Ys.W7Cnq5;
import java.io.IOException;
import p032at.AXWzg4r;
import p032at.RkdvoZ;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p486pr.SFMiYa;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static O0DWnU eszJ2B0a(Or.AAnYcst aAnYcst) throws IOException {
        if (aAnYcst instanceof p609tt.AAnYcst) {
            p609tt.AAnYcst aAnYcst2 = (p609tt.AAnYcst) aAnYcst;
            return new O0DWnU(N1vNRFSd.c1pvtY(aAnYcst2.eLbhX59K()), aAnYcst2.aXYSYCVY());
        }
        if (aAnYcst instanceof Xs.RFQ3AA8) {
            Xs.RFQ3AA8 rfq3aa8 = (Xs.RFQ3AA8) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(GU39Hcg.jAM6dcNA, new HicDZW(N1vNRFSd.fk0tr(rfq3aa8.aXYSYCVY()))), rfq3aa8.eLbhX59K());
        }
        if (aAnYcst instanceof Rs.AAnYcst) {
            return new O0DWnU(new p696wr.AAnYcst(GU39Hcg.bsO5Vo), ((Rs.AAnYcst) aAnYcst).aXYSYCVY());
        }
        if (aAnYcst instanceof Bv3FS) {
            return new O0DWnU(new p696wr.AAnYcst(SFMiYa.leZeY), new BcXKTU(Qs.MY3jR.osx7Pl0E().rjljd6i(1).eLbhX59K((Bv3FS) aAnYcst).aXYSYCVY()));
        }
        if (aAnYcst instanceof Qs.LNd998w) {
            Qs.LNd998w lNd998w = (Qs.LNd998w) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(SFMiYa.leZeY), new BcXKTU(Qs.MY3jR.osx7Pl0E().rjljd6i(lNd998w.eLbhX59K()).eLbhX59K(lNd998w.zDWsfFRp()).aXYSYCVY()));
        }
        if (aAnYcst instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.egsKh(w7Cnq5.aXYSYCVY())), w7Cnq5.getEncoded());
        }
        if (aAnYcst instanceof Ks.GU39Hcg) {
            Ks.GU39Hcg gU39Hcg = (Ks.GU39Hcg) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.mTWLV(gU39Hcg.aXYSYCVY())), gU39Hcg.getEncoded());
        }
        if (aAnYcst instanceof RkdvoZ) {
            RkdvoZ rkdvoZ = (RkdvoZ) aAnYcst;
            byte[] bArrZDWsfFRp = rkdvoZ.zDWsfFRp();
            byte[] bArrIvfTYNl = rkdvoZ.ivfTYNl();
            byte[] encoded = rkdvoZ.getEncoded();
            return encoded.length > bArrZDWsfFRp.length + bArrIvfTYNl.length ? new O0DWnU(new p696wr.AAnYcst(p061bs.MY3jR.eszJ2B0a), new BcXKTU(encoded)) : new O0DWnU(new p696wr.AAnYcst(GU39Hcg.sMxPLer, new Hs.Bv3FS(rkdvoZ.eLbhX59K().aXYSYCVY(), N1vNRFSd.d3penA(rkdvoZ.aXYSYCVY()))), new Gyx10a(bArrZDWsfFRp, bArrIvfTYNl));
        }
        if (aAnYcst instanceof AXWzg4r) {
            AXWzg4r aXWzg4r = (AXWzg4r) aAnYcst;
            byte[] bArrZDWsfFRp2 = aXWzg4r.zDWsfFRp();
            byte[] bArrIvfTYNl2 = aXWzg4r.ivfTYNl();
            byte[] encoded2 = aXWzg4r.getEncoded();
            return encoded2.length > bArrZDWsfFRp2.length + bArrIvfTYNl2.length ? new O0DWnU(new p696wr.AAnYcst(p061bs.MY3jR.aXYSYCVY), new BcXKTU(encoded2)) : new O0DWnU(new p696wr.AAnYcst(GU39Hcg.fk0tr, new VVpVRy(aXWzg4r.eLbhX59K().eszJ2B0a(), aXWzg4r.eLbhX59K().aXYSYCVY(), N1vNRFSd.d3penA(aXWzg4r.aXYSYCVY()))), new U080F(aXWzg4r.zDWsfFRp(), aXWzg4r.ivfTYNl()));
        }
        if (aAnYcst instanceof p578st.RFQ3AA8) {
            p578st.RFQ3AA8 rfq3aa9 = (p578st.RFQ3AA8) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(GU39Hcg.uYRSwDm), new Hs.W7Cnq5(rfq3aa9.zDWsfFRp(), rfq3aa9.ivfTYNl(), rfq3aa9.eLbhX59K(), N1vNRFSd.rjljd6i(rfq3aa9.aXYSYCVY())));
        }
        if (aAnYcst instanceof XbU7b) {
            XbU7b xbU7b = (XbU7b) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.dUI84(xbU7b.aXYSYCVY())), new BcXKTU(xbU7b.getEncoded()));
        }
        if (aAnYcst instanceof Ws.XbU7b) {
            Ws.XbU7b xbU7b2 = (Ws.XbU7b) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.nyeBEo(xbU7b2.aXYSYCVY())), new FjjWA4N(new BcXKTU(xbU7b2.getEncoded())));
        }
        if (aAnYcst instanceof Us.LNd998w) {
            Us.LNd998w lNd998w2 = (Us.LNd998w) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.bsO5Vo(lNd998w2.aXYSYCVY())), new BcXKTU(lNd998w2.getEncoded()));
        }
        if (aAnYcst instanceof Ss.LNd998w) {
            Ss.LNd998w lNd998w3 = (Ss.LNd998w) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.jAM6dcNA(lNd998w3.aXYSYCVY())), new BcXKTU(lNd998w3.getEncoded()));
        }
        if (aAnYcst instanceof Ns.LNd998w) {
            Ns.LNd998w lNd998w4 = (Ns.LNd998w) aAnYcst;
            byte[] bArrELbhX59K = lNd998w4.eLbhX59K();
            p696wr.AAnYcst aAnYcst3 = new p696wr.AAnYcst(N1vNRFSd.ivfTYNl(lNd998w4.aXYSYCVY()));
            byte[] bArr = new byte[bArrELbhX59K.length + 1];
            bArr[0] = (byte) lNd998w4.aXYSYCVY().eszJ2B0a();
            System.arraycopy(bArrELbhX59K, 0, bArr, 1, bArrELbhX59K.length);
            return new O0DWnU(aAnYcst3, bArr);
        }
        if (aAnYcst instanceof Ms.XbU7b) {
            Ms.XbU7b xbU7b3 = (Ms.XbU7b) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.uYRSwDm(xbU7b3.aXYSYCVY())), xbU7b3.getEncoded());
        }
        if (aAnYcst instanceof Ts.LNd998w) {
            Ts.LNd998w lNd998w5 = (Ts.LNd998w) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.oyaOvpOs(lNd998w5.aXYSYCVY())), new BcXKTU(lNd998w5.getEncoded()));
        }
        if (aAnYcst instanceof Ts.GU39Hcg) {
            Ts.GU39Hcg gU39Hcg2 = (Ts.GU39Hcg) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.jdF33N(gU39Hcg2.aXYSYCVY())), new BcXKTU(gU39Hcg2.getEncoded()));
        }
        if (aAnYcst instanceof Ls.N1vNRFSd) {
            Ls.N1vNRFSd n1vNRFSd = (Ls.N1vNRFSd) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.eLbhX59K(n1vNRFSd.aXYSYCVY())), n1vNRFSd.getEncoded());
        }
        if (aAnYcst instanceof Js.N1vNRFSd) {
            Js.N1vNRFSd n1vNRFSd2 = (Js.N1vNRFSd) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.eszJ2B0a(n1vNRFSd2.aXYSYCVY())), n1vNRFSd2.getEncoded());
        }
        if (aAnYcst instanceof Ps.XbU7b) {
            Ps.XbU7b xbU7b4 = (Ps.XbU7b) aAnYcst;
            return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.q1ORKN(xbU7b4.aXYSYCVY())), xbU7b4.getEncoded());
        }
        if (!(aAnYcst instanceof Vs.GU39Hcg)) {
            throw new IOException("key parameters not recognized");
        }
        Vs.GU39Hcg gU39Hcg3 = (Vs.GU39Hcg) aAnYcst;
        return new O0DWnU(new p696wr.AAnYcst(N1vNRFSd.mK94T(gU39Hcg3.aXYSYCVY())), new BcXKTU(gU39Hcg3.getEncoded()));
    }
}
