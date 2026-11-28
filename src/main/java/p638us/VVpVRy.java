package p638us;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VVpVRy {

    public static class MY3jR implements VI3TfJlk {
        public final /* synthetic */ HicDZW aXYSYCVY;
        public final /* synthetic */ N1vNRFSd eszJ2B0a;

        public MY3jR(N1vNRFSd n1vNRFSd, HicDZW hicDZW) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = hicDZW;
        }

        public final boolean aXYSYCVY(Bv3FS bv3FS, int i10) {
            return bv3FS != null && eLbhX59K(bv3FS.eszJ2B0a(), i10);
        }

        public final boolean eLbhX59K(W7Cnq5 w7Cnq5, int i10) {
            return w7Cnq5 != null && w7Cnq5.aXYSYCVY() >= i10;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            Bv3FS bv3FS = gyx10a instanceof Bv3FS ? (Bv3FS) gyx10a : null;
            int iEszJ2B0a = VVpVRy.eszJ2B0a(this.eszJ2B0a);
            int i10 = iEszJ2B0a > 250 ? 6 : 5;
            int i11 = 1 << i10;
            if (aXYSYCVY(bv3FS, i11)) {
                return bv3FS;
            }
            int i12 = ((iEszJ2B0a + i10) - 1) / i10;
            HicDZW[] hicDZWArr = new HicDZW[i10 + 1];
            hicDZWArr[0] = this.aXYSYCVY;
            for (int i13 = 1; i13 < i10; i13++) {
                hicDZWArr[i13] = hicDZWArr[i13 - 1].ceTXybVl(i12);
            }
            hicDZWArr[i10] = hicDZWArr[0].z3luKc(hicDZWArr[1]);
            this.eszJ2B0a.nyeBEo(hicDZWArr);
            HicDZW[] hicDZWArr2 = new HicDZW[i11];
            hicDZWArr2[0] = hicDZWArr[0];
            for (int i14 = i10 - 1; i14 >= 0; i14--) {
                HicDZW hicDZW = hicDZWArr[i14];
                int i15 = 1 << i14;
                for (int i16 = i15; i16 < i11; i16 += i15 << 1) {
                    hicDZWArr2[i16] = hicDZWArr2[i16 - i15].eszJ2B0a(hicDZW);
                }
            }
            this.eszJ2B0a.nyeBEo(hicDZWArr2);
            Bv3FS bv3FS2 = new Bv3FS();
            bv3FS2.zDWsfFRp(this.eszJ2B0a.osx7Pl0E(hicDZWArr2, 0, i11));
            bv3FS2.ivfTYNl(hicDZWArr[i10]);
            bv3FS2.osx7Pl0E(i10);
            return bv3FS2;
        }
    }

    public static Bv3FS aXYSYCVY(HicDZW hicDZW) {
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        return (Bv3FS) n1vNRFSdRjljd6i.jdF33N(hicDZW, "bc_fixed_point", new MY3jR(n1vNRFSdRjljd6i, hicDZW));
    }

    public static int eszJ2B0a(N1vNRFSd n1vNRFSd) {
        BigInteger bigIntegerEImdmIyv = n1vNRFSd.eImdmIyv();
        return bigIntegerEImdmIyv == null ? n1vNRFSd.n84TFkA9() + 1 : bigIntegerEImdmIyv.bitLength();
    }
}
