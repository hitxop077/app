package Qs;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg {
    public static VVpVRy aXYSYCVY(HicDZW hicDZW) {
        return new VVpVRy(hicDZW.zDWsfFRp().zDWsfFRp(), U080F.eLbhX59K(hicDZW.zDWsfFRp(), hicDZW.ivfTYNl(), hicDZW.eszJ2B0a()), hicDZW.osx7Pl0E(), hicDZW.eLbhX59K());
    }

    public static VVpVRy eLbhX59K(Lx1jI lx1jI, byte[] bArr) {
        HicDZW hicDZWOsx7Pl0E = lx1jI.osx7Pl0E();
        hicDZWOsx7Pl0E.update(bArr, 0, bArr.length);
        return aXYSYCVY(hicDZWOsx7Pl0E);
    }

    public static Lx1jI eszJ2B0a(SFMiYa sFMiYa, N1vNRFSd n1vNRFSd, int i10, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length >= sFMiYa.zDWsfFRp()) {
            return new Lx1jI(sFMiYa, n1vNRFSd, i10, bArr, 1 << sFMiYa.eLbhX59K(), bArr2);
        }
        throw new IllegalArgumentException("root seed is less than " + sFMiYa.zDWsfFRp());
    }
}
