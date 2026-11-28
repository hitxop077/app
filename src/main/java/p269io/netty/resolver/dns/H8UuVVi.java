package p269io.netty.resolver.dns;

import java.security.SecureRandom;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi {
    public final SecureRandom aXYSYCVY;
    public final MY3jR[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final SecureRandom eLbhX59K;
        public final short[] eszJ2B0a;
        public int zDWsfFRp;

        public MY3jR(int i10, int i11, SecureRandom secureRandom) {
            this.eszJ2B0a = new short[i10];
            this.aXYSYCVY = i11;
            this.eLbhX59K = secureRandom;
            for (int i12 = i11; i12 < i10 + i11; i12++) {
                eLbhX59K(i12);
            }
        }

        public int aXYSYCVY() {
            int i10 = this.zDWsfFRp;
            if (i10 == 0) {
                return -1;
            }
            short s10 = this.eszJ2B0a[i10 - 1];
            this.zDWsfFRp = i10 - 1;
            return 65535 & s10;
        }

        public void eLbhX59K(int i10) {
            int i11 = this.zDWsfFRp;
            if (i11 == this.eszJ2B0a.length) {
                throw new IllegalStateException("overflow");
            }
            int iNextInt = this.eLbhX59K.nextInt(i11 + 1);
            short[] sArr = this.eszJ2B0a;
            short s10 = sArr[iNextInt];
            int i12 = this.zDWsfFRp;
            sArr[i12] = s10;
            sArr[iNextInt] = (short) i10;
            this.zDWsfFRp = i12 + 1;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a.length;
        }

        public int zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    public H8UuVVi() {
        MY3jR[] mY3jRArr = new MY3jR[4];
        this.eszJ2B0a = mY3jRArr;
        SecureRandom secureRandom = new SecureRandom();
        this.aXYSYCVY = secureRandom;
        mY3jRArr[0] = eszJ2B0a(0, secureRandom);
    }

    public static MY3jR eszJ2B0a(int i10, SecureRandom secureRandom) {
        return new MY3jR(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, i10 * SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, secureRandom);
    }

    public int aXYSYCVY() {
        int i10 = 0;
        int i11 = -1;
        while (true) {
            MY3jR[] mY3jRArr = this.eszJ2B0a;
            if (i10 >= mY3jRArr.length) {
                if (i11 == -1) {
                    return -1;
                }
                MY3jR mY3jREszJ2B0a = eszJ2B0a(i11, this.aXYSYCVY);
                this.eszJ2B0a[i11] = mY3jREszJ2B0a;
                return mY3jREszJ2B0a.aXYSYCVY();
            }
            MY3jR mY3jR = mY3jRArr[i10];
            if (mY3jR != null) {
                int iAXYSYCVY = mY3jR.aXYSYCVY();
                if (iAXYSYCVY != -1) {
                    return iAXYSYCVY;
                }
            } else if (i11 == -1 || this.aXYSYCVY.nextBoolean()) {
                i11 = i10;
            }
            i10++;
        }
    }

    public void eLbhX59K(int i10) {
        MY3jR mY3jR;
        int i11 = i10 / SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
        MY3jR[] mY3jRArr = this.eszJ2B0a;
        if (i11 >= mY3jRArr.length) {
            throw new IllegalArgumentException("id too large: " + i10);
        }
        MY3jR mY3jR2 = mY3jRArr[i11];
        mY3jR2.eLbhX59K(i10);
        if (mY3jR2.zDWsfFRp() != mY3jR2.eszJ2B0a()) {
            return;
        }
        int i12 = 0;
        while (true) {
            MY3jR[] mY3jRArr2 = this.eszJ2B0a;
            if (i12 >= mY3jRArr2.length) {
                return;
            }
            if (i12 != i11 && (mY3jR = mY3jRArr2[i12]) != null && mY3jR.zDWsfFRp() > 500) {
                this.eszJ2B0a[i11] = null;
                return;
            }
            i12++;
        }
    }
}
