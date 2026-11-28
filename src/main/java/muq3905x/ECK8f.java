package muq3905x;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface ECK8f {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ECK8f {
        public final int[] aXYSYCVY;
        public final int[] eLbhX59K;
        public final Random eszJ2B0a;

        public MY3jR(int i10) {
            this(i10, new Random());
        }

        public static int[] oZ7qYn(int i10, Random random) {
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // muq3905x.ECK8f
        public int aXYSYCVY(int i10) {
            int i11 = this.eLbhX59K[i10] + 1;
            int[] iArr = this.aXYSYCVY;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // muq3905x.ECK8f
        public ECK8f dUI84(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.eszJ2B0a.nextInt(this.aXYSYCVY.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.eszJ2B0a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.aXYSYCVY.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.aXYSYCVY;
                if (i12 >= iArr4.length + i11) {
                    return new MY3jR(iArr3, new Random(this.eszJ2B0a.nextLong()));
                }
                if (i15 >= i11 || i16 != iArr[i15]) {
                    int i17 = i16 + 1;
                    int i18 = iArr4[i16];
                    iArr3[i12] = i18;
                    if (i18 >= i10) {
                        iArr3[i12] = i18 + i11;
                    }
                    i16 = i17;
                } else {
                    iArr3[i12] = iArr2[i15];
                    i15++;
                }
                i12++;
            }
        }

        @Override // muq3905x.ECK8f
        public int eLbhX59K() {
            int[] iArr = this.aXYSYCVY;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // muq3905x.ECK8f
        public int eszJ2B0a(int i10) {
            int i11 = this.eLbhX59K[i10] - 1;
            if (i11 >= 0) {
                return this.aXYSYCVY[i11];
            }
            return -1;
        }

        @Override // muq3905x.ECK8f
        public int getLength() {
            return this.aXYSYCVY.length;
        }

        @Override // muq3905x.ECK8f
        public int ivfTYNl() {
            int[] iArr = this.aXYSYCVY;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // muq3905x.ECK8f
        public ECK8f osx7Pl0E(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.aXYSYCVY.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.aXYSYCVY;
                if (i13 >= iArr2.length) {
                    return new MY3jR(iArr, new Random(this.eszJ2B0a.nextLong()));
                }
                int i15 = iArr2[i13];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i13 - i14;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr[i16] = i15;
                } else {
                    i14++;
                }
                i13++;
            }
        }

        @Override // muq3905x.ECK8f
        public ECK8f zDWsfFRp() {
            return new MY3jR(0, new Random(this.eszJ2B0a.nextLong()));
        }

        public MY3jR(int i10, Random random) {
            this(oZ7qYn(i10, random), random);
        }

        public MY3jR(int[] iArr, Random random) {
            this.aXYSYCVY = iArr;
            this.eszJ2B0a = random;
            this.eLbhX59K = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.eLbhX59K[iArr[i10]] = i10;
            }
        }
    }

    int aXYSYCVY(int i10);

    ECK8f dUI84(int i10, int i11);

    int eLbhX59K();

    int eszJ2B0a(int i10);

    int getLength();

    int ivfTYNl();

    ECK8f osx7Pl0E(int i10, int i11);

    ECK8f zDWsfFRp();
}
