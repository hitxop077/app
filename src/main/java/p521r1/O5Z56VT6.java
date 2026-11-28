package p521r1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.text.Typography;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 {
    public final VVpVRy aXYSYCVY = new VVpVRy();
    public final StringBuilder eLbhX59K = new StringBuilder();
    public final MY3jR eszJ2B0a;

    public O5Z56VT6(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static int dUI84(MY3jR mY3jR, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (mY3jR.oZ7qYn(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    public final SFMiYa aXYSYCVY(int i10) {
        char c10;
        int iOsx7Pl0E = osx7Pl0E(i10, 5);
        if (iOsx7Pl0E == 15) {
            return new SFMiYa(i10 + 5, Typography.dollar);
        }
        if (iOsx7Pl0E >= 5 && iOsx7Pl0E < 15) {
            return new SFMiYa(i10 + 5, (char) (iOsx7Pl0E + 43));
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, 6);
        if (iOsx7Pl0E2 >= 32 && iOsx7Pl0E2 < 58) {
            return new SFMiYa(i10 + 6, (char) (iOsx7Pl0E2 + 33));
        }
        switch (iOsx7Pl0E2) {
            case 58:
                c10 = '*';
                break;
            case 59:
                c10 = ',';
                break;
            case 60:
                c10 = '-';
                break;
            case 61:
                c10 = '.';
                break;
            case 62:
                c10 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(iOsx7Pl0E2)));
        }
        return new SFMiYa(i10 + 6, c10);
    }

    public U080F eLbhX59K(int i10, String str) throws GU39Hcg {
        this.eLbhX59K.setLength(0);
        if (str != null) {
            this.eLbhX59K.append(str);
        }
        this.aXYSYCVY.oZ7qYn(i10);
        U080F u080fYxejkub = yxejkub();
        return (u080fYxejkub == null || !u080fYxejkub.zDWsfFRp()) ? new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString()) : new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString(), u080fYxejkub.eLbhX59K());
    }

    public String eszJ2B0a(StringBuilder sb2, int i10) throws GU39Hcg, Bv3FS {
        String str = null;
        while (true) {
            U080F u080fELbhX59K = eLbhX59K(i10, str);
            String strEszJ2B0a = NUIvmoc.eszJ2B0a(u080fELbhX59K.aXYSYCVY());
            if (strEszJ2B0a != null) {
                sb2.append(strEszJ2B0a);
            }
            String strValueOf = u080fELbhX59K.zDWsfFRp() ? String.valueOf(u080fELbhX59K.eLbhX59K()) : null;
            if (i10 == u080fELbhX59K.eszJ2B0a()) {
                return sb2.toString();
            }
            i10 = u080fELbhX59K.eszJ2B0a();
            str = strValueOf;
        }
    }

    public final VI3TfJlk ivfTYNl(int i10) {
        int i11 = i10 + 7;
        if (i11 > this.eszJ2B0a.uYRSwDm()) {
            int iOsx7Pl0E = osx7Pl0E(i10, 4);
            return iOsx7Pl0E == 0 ? new VI3TfJlk(this.eszJ2B0a.uYRSwDm(), 10, 10) : new VI3TfJlk(this.eszJ2B0a.uYRSwDm(), iOsx7Pl0E - 1, 10);
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, 7) - 8;
        return new VI3TfJlk(i11, iOsx7Pl0E2 / 11, iOsx7Pl0E2 % 11);
    }

    public final Bv3FS mTWLV() throws GU39Hcg {
        while (q1ORKN(this.aXYSYCVY.eszJ2B0a())) {
            SFMiYa sFMiYaZDWsfFRp = zDWsfFRp(this.aXYSYCVY.eszJ2B0a());
            this.aXYSYCVY.oZ7qYn(sFMiYaZDWsfFRp.eszJ2B0a());
            if (sFMiYaZDWsfFRp.eLbhX59K()) {
                return new Bv3FS(new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString()), true);
            }
            this.eLbhX59K.append(sFMiYaZDWsfFRp.aXYSYCVY());
        }
        if (oZ7qYn(this.aXYSYCVY.eszJ2B0a())) {
            this.aXYSYCVY.aXYSYCVY(3);
            this.aXYSYCVY.dUI84();
        } else if (rjljd6i(this.aXYSYCVY.eszJ2B0a())) {
            if (this.aXYSYCVY.eszJ2B0a() + 5 < this.eszJ2B0a.uYRSwDm()) {
                this.aXYSYCVY.aXYSYCVY(5);
            } else {
                this.aXYSYCVY.oZ7qYn(this.eszJ2B0a.uYRSwDm());
            }
            this.aXYSYCVY.ivfTYNl();
        }
        return new Bv3FS(false);
    }

    public final boolean oZ7qYn(int i10) {
        int i11 = i10 + 3;
        if (i11 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        while (i10 < i11) {
            if (this.eszJ2B0a.oZ7qYn(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public int osx7Pl0E(int i10, int i11) {
        return dUI84(this.eszJ2B0a, i10, i11);
    }

    public final boolean q1ORKN(int i10) {
        int iOsx7Pl0E;
        if (i10 + 5 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, 5);
        if (iOsx7Pl0E2 >= 5 && iOsx7Pl0E2 < 16) {
            return true;
        }
        if (i10 + 7 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        int iOsx7Pl0E3 = osx7Pl0E(i10, 7);
        if (iOsx7Pl0E3 < 64 || iOsx7Pl0E3 >= 116) {
            return i10 + 8 <= this.eszJ2B0a.uYRSwDm() && (iOsx7Pl0E = osx7Pl0E(i10, 8)) >= 232 && iOsx7Pl0E < 253;
        }
        return true;
    }

    public final boolean qLLw0g(int i10) {
        int iOsx7Pl0E;
        if (i10 + 5 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, 5);
        if (iOsx7Pl0E2 < 5 || iOsx7Pl0E2 >= 16) {
            return i10 + 6 <= this.eszJ2B0a.uYRSwDm() && (iOsx7Pl0E = osx7Pl0E(i10, 6)) >= 16 && iOsx7Pl0E < 63;
        }
        return true;
    }

    public final Bv3FS rJCQt16() {
        while (uTIfLNK0(this.aXYSYCVY.eszJ2B0a())) {
            VI3TfJlk vI3TfJlkIvfTYNl = ivfTYNl(this.aXYSYCVY.eszJ2B0a());
            this.aXYSYCVY.oZ7qYn(vI3TfJlkIvfTYNl.eszJ2B0a());
            if (vI3TfJlkIvfTYNl.zDWsfFRp()) {
                return new Bv3FS(vI3TfJlkIvfTYNl.ivfTYNl() ? new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString()) : new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString(), vI3TfJlkIvfTYNl.eLbhX59K()), true);
            }
            this.eLbhX59K.append(vI3TfJlkIvfTYNl.aXYSYCVY());
            if (vI3TfJlkIvfTYNl.ivfTYNl()) {
                return new Bv3FS(new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString()), true);
            }
            this.eLbhX59K.append(vI3TfJlkIvfTYNl.eLbhX59K());
        }
        if (zPJpxWz(this.aXYSYCVY.eszJ2B0a())) {
            this.aXYSYCVY.ivfTYNl();
            this.aXYSYCVY.aXYSYCVY(4);
        }
        return new Bv3FS(false);
    }

    public final boolean rjljd6i(int i10) {
        int i11;
        if (i10 + 1 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i11 = i12 + i10) < this.eszJ2B0a.uYRSwDm(); i12++) {
            if (i12 == 2) {
                if (!this.eszJ2B0a.oZ7qYn(i10 + 2)) {
                    return false;
                }
            } else if (this.eszJ2B0a.oZ7qYn(i11)) {
                return false;
            }
        }
        return true;
    }

    public final boolean uTIfLNK0(int i10) {
        if (i10 + 7 > this.eszJ2B0a.uYRSwDm()) {
            return i10 + 4 <= this.eszJ2B0a.uYRSwDm();
        }
        int i11 = i10;
        while (true) {
            int i12 = i10 + 3;
            if (i11 >= i12) {
                return this.eszJ2B0a.oZ7qYn(i12);
            }
            if (this.eszJ2B0a.oZ7qYn(i11)) {
                return true;
            }
            i11++;
        }
    }

    public final Bv3FS uYRSwDm() {
        while (qLLw0g(this.aXYSYCVY.eszJ2B0a())) {
            SFMiYa sFMiYaAXYSYCVY = aXYSYCVY(this.aXYSYCVY.eszJ2B0a());
            this.aXYSYCVY.oZ7qYn(sFMiYaAXYSYCVY.eszJ2B0a());
            if (sFMiYaAXYSYCVY.eLbhX59K()) {
                return new Bv3FS(new U080F(this.aXYSYCVY.eszJ2B0a(), this.eLbhX59K.toString()), true);
            }
            this.eLbhX59K.append(sFMiYaAXYSYCVY.aXYSYCVY());
        }
        if (oZ7qYn(this.aXYSYCVY.eszJ2B0a())) {
            this.aXYSYCVY.aXYSYCVY(3);
            this.aXYSYCVY.dUI84();
        } else if (rjljd6i(this.aXYSYCVY.eszJ2B0a())) {
            if (this.aXYSYCVY.eszJ2B0a() + 5 < this.eszJ2B0a.uYRSwDm()) {
                this.aXYSYCVY.aXYSYCVY(5);
            } else {
                this.aXYSYCVY.oZ7qYn(this.eszJ2B0a.uYRSwDm());
            }
            this.aXYSYCVY.osx7Pl0E();
        }
        return new Bv3FS(false);
    }

    public final U080F yxejkub() throws GU39Hcg {
        Bv3FS bv3FSRJCQt16;
        boolean zAXYSYCVY;
        do {
            int iEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
            if (this.aXYSYCVY.eLbhX59K()) {
                bv3FSRJCQt16 = uYRSwDm();
                zAXYSYCVY = bv3FSRJCQt16.aXYSYCVY();
            } else if (this.aXYSYCVY.zDWsfFRp()) {
                bv3FSRJCQt16 = mTWLV();
                zAXYSYCVY = bv3FSRJCQt16.aXYSYCVY();
            } else {
                bv3FSRJCQt16 = rJCQt16();
                zAXYSYCVY = bv3FSRJCQt16.aXYSYCVY();
            }
            if (iEszJ2B0a == this.aXYSYCVY.eszJ2B0a() && !zAXYSYCVY) {
                break;
            }
        } while (!zAXYSYCVY);
        return bv3FSRJCQt16.eszJ2B0a();
    }

    public final SFMiYa zDWsfFRp(int i10) throws GU39Hcg {
        int iOsx7Pl0E = osx7Pl0E(i10, 5);
        if (iOsx7Pl0E == 15) {
            return new SFMiYa(i10 + 5, Typography.dollar);
        }
        char c10 = '+';
        if (iOsx7Pl0E >= 5 && iOsx7Pl0E < 15) {
            return new SFMiYa(i10 + 5, (char) (iOsx7Pl0E + 43));
        }
        int iOsx7Pl0E2 = osx7Pl0E(i10, 7);
        if (iOsx7Pl0E2 >= 64 && iOsx7Pl0E2 < 90) {
            return new SFMiYa(i10 + 7, (char) (iOsx7Pl0E2 + 1));
        }
        if (iOsx7Pl0E2 >= 90 && iOsx7Pl0E2 < 116) {
            return new SFMiYa(i10 + 7, (char) (iOsx7Pl0E2 + 7));
        }
        switch (osx7Pl0E(i10, 8)) {
            case 232:
                c10 = '!';
                break;
            case 233:
                c10 = Typography.quote;
                break;
            case SDKConstants.REQUEST_CODE_UPI_SET_PIN /* 234 */:
                c10 = '%';
                break;
            case CJRWalletConstants.BALANCE_INSUFFICIENT /* 235 */:
                c10 = Typography.amp;
                break;
            case 236:
                c10 = '\'';
                break;
            case 237:
                c10 = '(';
                break;
            case 238:
                c10 = ')';
                break;
            case 239:
                c10 = '*';
                break;
            case 240:
                break;
            case 241:
                c10 = ',';
                break;
            case 242:
                c10 = '-';
                break;
            case 243:
                c10 = '.';
                break;
            case 244:
                c10 = '/';
                break;
            case 245:
                c10 = ':';
                break;
            case 246:
                c10 = ';';
                break;
            case 247:
                c10 = Typography.less;
                break;
            case 248:
                c10 = '=';
                break;
            case 249:
                c10 = Typography.greater;
                break;
            case 250:
                c10 = '?';
                break;
            case 251:
                c10 = '_';
                break;
            case 252:
                c10 = ' ';
                break;
            default:
                throw GU39Hcg.getFormatInstance();
        }
        return new SFMiYa(i10 + 8, c10);
    }

    public final boolean zPJpxWz(int i10) {
        int i11;
        if (i10 + 1 > this.eszJ2B0a.uYRSwDm()) {
            return false;
        }
        for (int i12 = 0; i12 < 4 && (i11 = i12 + i10) < this.eszJ2B0a.uYRSwDm(); i12++) {
            if (this.eszJ2B0a.oZ7qYn(i11)) {
                return false;
            }
        }
        return true;
    }
}
