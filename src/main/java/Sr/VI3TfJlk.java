package Sr;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk implements AAnYcst {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();

    @Override // Sr.AAnYcst
    public byte[] aXYSYCVY(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        int iZPJpxWz = wt.AAnYcst.zPJpxWz(bigInteger);
        byte[] bArr = new byte[iZPJpxWz * 2];
        ivfTYNl(bigInteger, bigInteger2, bArr, 0, iZPJpxWz);
        ivfTYNl(bigInteger, bigInteger3, bArr, iZPJpxWz, iZPJpxWz);
        return bArr;
    }

    public BigInteger eLbhX59K(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
            throw new IllegalArgumentException("Value out of range");
        }
        return bigInteger2;
    }

    @Override // Sr.AAnYcst
    public BigInteger[] eszJ2B0a(BigInteger bigInteger, byte[] bArr) {
        int iZPJpxWz = wt.AAnYcst.zPJpxWz(bigInteger);
        if (bArr.length == iZPJpxWz * 2) {
            return new BigInteger[]{zDWsfFRp(bigInteger, bArr, 0, iZPJpxWz), zDWsfFRp(bigInteger, bArr, iZPJpxWz, iZPJpxWz)};
        }
        throw new IllegalArgumentException("Encoding has incorrect length");
    }

    public final void ivfTYNl(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i10, int i11) {
        byte[] byteArray = eLbhX59K(bigInteger, bigInteger2).toByteArray();
        int iMax = Math.max(0, byteArray.length - i11);
        int length = byteArray.length - iMax;
        int i12 = (i11 - length) + i10;
        wt.MY3jR.eTQUrp(bArr, i10, i12, (byte) 0);
        System.arraycopy(byteArray, iMax, bArr, i12, length);
    }

    public BigInteger zDWsfFRp(BigInteger bigInteger, byte[] bArr, int i10, int i11) {
        return eLbhX59K(bigInteger, new BigInteger(1, wt.MY3jR.c1pvtY(bArr, i10, i11 + i10)));
    }
}
