package p032at;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 {
    public static JmXmcSi aXYSYCVY(Lx1jI lx1jI, JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, U080F u080f) {
        if (jmXmcSi == null) {
            throw new NullPointerException("left == null");
        }
        if (jmXmcSi2 == null) {
            throw new NullPointerException("right == null");
        }
        if (jmXmcSi.getHeight() != jmXmcSi2.getHeight()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        if (u080f == null) {
            throw new NullPointerException("address == null");
        }
        byte[] bArrOsx7Pl0E = lx1jI.osx7Pl0E();
        if (u080f instanceof HicDZW) {
            HicDZW hicDZW = (HicDZW) u080f;
            u080f = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW.aXYSYCVY())).oZ7qYn(hicDZW.eLbhX59K())).uYRSwDm(hicDZW.ivfTYNl()).yxejkub(hicDZW.osx7Pl0E()).mTWLV(hicDZW.dUI84()).osx7Pl0E(0)).q1ORKN();
        } else if (u080f instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) u080f;
            u080f = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq5.aXYSYCVY())).oZ7qYn(w7Cnq5.eLbhX59K())).uTIfLNK0(w7Cnq5.ivfTYNl()).uYRSwDm(w7Cnq5.osx7Pl0E()).osx7Pl0E(0)).qLLw0g();
        }
        byte[] bArrELbhX59K = lx1jI.eLbhX59K().eLbhX59K(bArrOsx7Pl0E, u080f.zDWsfFRp());
        if (u080f instanceof HicDZW) {
            HicDZW hicDZW2 = (HicDZW) u080f;
            u080f = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW2.aXYSYCVY())).oZ7qYn(hicDZW2.eLbhX59K())).uYRSwDm(hicDZW2.ivfTYNl()).yxejkub(hicDZW2.osx7Pl0E()).mTWLV(hicDZW2.dUI84()).osx7Pl0E(1)).q1ORKN();
        } else if (u080f instanceof W7Cnq5) {
            W7Cnq5 w7Cnq6 = (W7Cnq5) u080f;
            u080f = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq6.aXYSYCVY())).oZ7qYn(w7Cnq6.eLbhX59K())).uTIfLNK0(w7Cnq6.ivfTYNl()).uYRSwDm(w7Cnq6.osx7Pl0E()).osx7Pl0E(1)).qLLw0g();
        }
        byte[] bArrELbhX59K2 = lx1jI.eLbhX59K().eLbhX59K(bArrOsx7Pl0E, u080f.zDWsfFRp());
        if (u080f instanceof HicDZW) {
            HicDZW hicDZW3 = (HicDZW) u080f;
            u080f = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW3.aXYSYCVY())).oZ7qYn(hicDZW3.eLbhX59K())).uYRSwDm(hicDZW3.ivfTYNl()).yxejkub(hicDZW3.osx7Pl0E()).mTWLV(hicDZW3.dUI84()).osx7Pl0E(2)).q1ORKN();
        } else if (u080f instanceof W7Cnq5) {
            W7Cnq5 w7Cnq7 = (W7Cnq5) u080f;
            u080f = (W7Cnq5) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) ((W7Cnq5.AAnYcst) new W7Cnq5.AAnYcst().dUI84(w7Cnq7.aXYSYCVY())).oZ7qYn(w7Cnq7.eLbhX59K())).uTIfLNK0(w7Cnq7.ivfTYNl()).uYRSwDm(w7Cnq7.osx7Pl0E()).osx7Pl0E(2)).qLLw0g();
        }
        byte[] bArrELbhX59K3 = lx1jI.eLbhX59K().eLbhX59K(bArrOsx7Pl0E, u080f.zDWsfFRp());
        int iELbhX59K = lx1jI.zDWsfFRp().eLbhX59K();
        byte[] bArr = new byte[iELbhX59K * 2];
        for (int i10 = 0; i10 < iELbhX59K; i10++) {
            bArr[i10] = (byte) (jmXmcSi.getValue()[i10] ^ bArrELbhX59K2[i10]);
        }
        for (int i11 = 0; i11 < iELbhX59K; i11++) {
            bArr[i11 + iELbhX59K] = (byte) (jmXmcSi2.getValue()[i11] ^ bArrELbhX59K3[i11]);
        }
        return new JmXmcSi(jmXmcSi.getHeight(), lx1jI.eLbhX59K().aXYSYCVY(bArrELbhX59K, bArr));
    }

    public static JmXmcSi eszJ2B0a(Lx1jI lx1jI, SFMiYa sFMiYa, HicDZW hicDZW) {
        double d10;
        if (sFMiYa == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (hicDZW == null) {
            throw new NullPointerException("address == null");
        }
        int iEszJ2B0a = lx1jI.zDWsfFRp().eszJ2B0a();
        byte[][] bArrEszJ2B0a = sFMiYa.eszJ2B0a();
        JmXmcSi[] jmXmcSiArr = new JmXmcSi[bArrEszJ2B0a.length];
        for (int i10 = 0; i10 < bArrEszJ2B0a.length; i10++) {
            jmXmcSiArr[i10] = new JmXmcSi(0, bArrEszJ2B0a[i10]);
        }
        U080F.MY3jR mY3jROsx7Pl0E = ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW.aXYSYCVY())).oZ7qYn(hicDZW.eLbhX59K())).uYRSwDm(hicDZW.ivfTYNl()).yxejkub(0).mTWLV(hicDZW.dUI84()).osx7Pl0E(hicDZW.eszJ2B0a());
        while (true) {
            HicDZW hicDZW2 = (HicDZW) ((HicDZW.AAnYcst) mY3jROsx7Pl0E).q1ORKN();
            if (iEszJ2B0a <= 1) {
                return jmXmcSiArr[0];
            }
            int i11 = 0;
            while (true) {
                d10 = iEszJ2B0a / 2;
                if (i11 >= ((int) Math.floor(d10))) {
                    break;
                }
                hicDZW2 = (HicDZW) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW2.aXYSYCVY())).oZ7qYn(hicDZW2.eLbhX59K())).uYRSwDm(hicDZW2.ivfTYNl()).yxejkub(hicDZW2.osx7Pl0E()).mTWLV(i11).osx7Pl0E(hicDZW2.eszJ2B0a())).q1ORKN();
                int i12 = i11 * 2;
                jmXmcSiArr[i11] = aXYSYCVY(lx1jI, jmXmcSiArr[i12], jmXmcSiArr[i12 + 1], hicDZW2);
                i11++;
            }
            if (iEszJ2B0a % 2 == 1) {
                jmXmcSiArr[(int) Math.floor(d10)] = jmXmcSiArr[iEszJ2B0a - 1];
            }
            iEszJ2B0a = (int) Math.ceil(((double) iEszJ2B0a) / 2.0d);
            mY3jROsx7Pl0E = ((HicDZW.AAnYcst) ((HicDZW.AAnYcst) new HicDZW.AAnYcst().dUI84(hicDZW2.aXYSYCVY())).oZ7qYn(hicDZW2.eLbhX59K())).uYRSwDm(hicDZW2.ivfTYNl()).yxejkub(hicDZW2.osx7Pl0E() + 1).mTWLV(hicDZW2.dUI84()).osx7Pl0E(hicDZW2.eszJ2B0a());
        }
    }
}
