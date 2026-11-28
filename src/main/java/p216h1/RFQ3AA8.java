package p216h1;

import com.google.zxing.GU39Hcg;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.text.Typography;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p095d1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static final char[] aXYSYCVY;
    public static final char[] eLbhX59K;
    public static final char[] eszJ2B0a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    public static final char[] ivfTYNl;
    public static final char[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        char[] cArr = {'!', Typography.quote, '#', Typography.dollar, '%', Typography.amp, '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', Typography.less, '=', Typography.greater, '?', '@', '[', '\\', ']', '^', '_'};
        aXYSYCVY = cArr;
        eLbhX59K = new char[]{'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        zDWsfFRp = cArr;
        ivfTYNl = new char[]{'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};
    }

    public static void aXYSYCVY(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2) throws GU39Hcg {
        int iZDWsfFRp;
        int[] iArr = new int[3];
        while (rfq3aa8.eszJ2B0a() != 8 && (iZDWsfFRp = rfq3aa8.zDWsfFRp(8)) != 254) {
            oZ7qYn(iZDWsfFRp, rfq3aa8.zDWsfFRp(8), iArr);
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (i11 == 0) {
                    sb2.append('\r');
                } else if (i11 == 1) {
                    sb2.append('*');
                } else if (i11 == 2) {
                    sb2.append(Typography.greater);
                } else if (i11 == 3) {
                    sb2.append(' ');
                } else if (i11 < 14) {
                    sb2.append((char) (i11 + 44));
                } else {
                    if (i11 >= 40) {
                        throw GU39Hcg.getFormatInstance();
                    }
                    sb2.append((char) (i11 + 51));
                }
            }
            if (rfq3aa8.eszJ2B0a() <= 0) {
                return;
            }
        }
    }

    public static void dUI84(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2) throws GU39Hcg {
        int iZDWsfFRp;
        int[] iArr = new int[3];
        boolean z10 = false;
        int i10 = 0;
        while (rfq3aa8.eszJ2B0a() != 8 && (iZDWsfFRp = rfq3aa8.zDWsfFRp(8)) != 254) {
            oZ7qYn(iZDWsfFRp, rfq3aa8.zDWsfFRp(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            char[] cArr = zDWsfFRp;
                            if (i12 < cArr.length) {
                                char c10 = cArr[i12];
                                if (z10) {
                                    sb2.append((char) (c10 + 128));
                                    z10 = false;
                                } else {
                                    sb2.append(c10);
                                }
                            } else if (i12 == 27) {
                                sb2.append((char) 29);
                            } else {
                                if (i12 != 30) {
                                    throw GU39Hcg.getFormatInstance();
                                }
                                z10 = true;
                            }
                        } else {
                            if (i10 != 3) {
                                throw GU39Hcg.getFormatInstance();
                            }
                            char[] cArr2 = ivfTYNl;
                            if (i12 >= cArr2.length) {
                                throw GU39Hcg.getFormatInstance();
                            }
                            char c11 = cArr2[i12];
                            if (z10) {
                                sb2.append((char) (c11 + 128));
                                z10 = false;
                            } else {
                                sb2.append(c11);
                            }
                        }
                    } else if (z10) {
                        sb2.append((char) (i12 + 128));
                        z10 = false;
                    } else {
                        sb2.append((char) i12);
                    }
                    i10 = 0;
                } else if (i12 < 3) {
                    i10 = i12 + 1;
                } else {
                    char[] cArr3 = eLbhX59K;
                    if (i12 >= cArr3.length) {
                        throw GU39Hcg.getFormatInstance();
                    }
                    char c12 = cArr3[i12];
                    if (z10) {
                        sb2.append((char) (c12 + 128));
                        z10 = false;
                    } else {
                        sb2.append(c12);
                    }
                }
            }
            if (rfq3aa8.eszJ2B0a() <= 0) {
                return;
            }
        }
    }

    public static AAnYcst eLbhX59K(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2, StringBuilder sb3) throws GU39Hcg {
        boolean z10 = false;
        do {
            int iZDWsfFRp = rfq3aa8.zDWsfFRp(8);
            if (iZDWsfFRp == 0) {
                throw GU39Hcg.getFormatInstance();
            }
            if (iZDWsfFRp > 128) {
                if (iZDWsfFRp != 129) {
                    if (iZDWsfFRp > 229) {
                        switch (iZDWsfFRp) {
                            case 230:
                                return AAnYcst.C40_ENCODE;
                            case 231:
                                return AAnYcst.BASE256_ENCODE;
                            case 232:
                                sb2.append((char) 29);
                                break;
                            case 233:
                            case SDKConstants.REQUEST_CODE_UPI_SET_PIN /* 234 */:
                            case 241:
                                break;
                            case CJRWalletConstants.BALANCE_INSUFFICIENT /* 235 */:
                                z10 = true;
                                break;
                            case 236:
                                sb2.append("[)>\u001e05\u001d");
                                sb3.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                sb2.append("[)>\u001e06\u001d");
                                sb3.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return AAnYcst.ANSIX12_ENCODE;
                            case 239:
                                return AAnYcst.TEXT_ENCODE;
                            case 240:
                                return AAnYcst.EDIFACT_ENCODE;
                            default:
                                if (iZDWsfFRp != 254 || rfq3aa8.eszJ2B0a() != 0) {
                                    throw GU39Hcg.getFormatInstance();
                                }
                                break;
                        }
                    } else {
                        int i10 = iZDWsfFRp - 130;
                        if (i10 < 10) {
                            sb2.append('0');
                        }
                        sb2.append(i10);
                    }
                } else {
                    return AAnYcst.PAD_ENCODE;
                }
            } else {
                if (z10) {
                    iZDWsfFRp += 128;
                }
                sb2.append((char) (iZDWsfFRp - 1));
                return AAnYcst.ASCII_ENCODE;
            }
        } while (rfq3aa8.eszJ2B0a() > 0);
        return AAnYcst.ASCII_ENCODE;
    }

    public static N1vNRFSd eszJ2B0a(byte[] bArr) throws GU39Hcg {
        p095d1.RFQ3AA8 rfq3aa8 = new p095d1.RFQ3AA8(bArr);
        StringBuilder sb2 = new StringBuilder(100);
        StringBuilder sb3 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        AAnYcst aAnYcstELbhX59K = AAnYcst.ASCII_ENCODE;
        do {
            AAnYcst aAnYcst = AAnYcst.ASCII_ENCODE;
            if (aAnYcstELbhX59K == aAnYcst) {
                aAnYcstELbhX59K = eLbhX59K(rfq3aa8, sb2, sb3);
            } else {
                int i10 = MY3jR.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
                if (i10 == 1) {
                    ivfTYNl(rfq3aa8, sb2);
                } else if (i10 == 2) {
                    dUI84(rfq3aa8, sb2);
                } else if (i10 == 3) {
                    aXYSYCVY(rfq3aa8, sb2);
                } else if (i10 == 4) {
                    osx7Pl0E(rfq3aa8, sb2);
                } else {
                    if (i10 != 5) {
                        throw GU39Hcg.getFormatInstance();
                    }
                    zDWsfFRp(rfq3aa8, sb2, arrayList);
                }
                aAnYcstELbhX59K = aAnYcst;
            }
            if (aAnYcstELbhX59K == AAnYcst.PAD_ENCODE) {
                break;
            }
        } while (rfq3aa8.eszJ2B0a() > 0);
        if (sb3.length() > 0) {
            sb2.append((CharSequence) sb3);
        }
        String string = sb2.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new N1vNRFSd(bArr, string, arrayList, null);
    }

    public static void ivfTYNl(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2) throws GU39Hcg {
        int iZDWsfFRp;
        int[] iArr = new int[3];
        boolean z10 = false;
        int i10 = 0;
        while (rfq3aa8.eszJ2B0a() != 8 && (iZDWsfFRp = rfq3aa8.zDWsfFRp(8)) != 254) {
            oZ7qYn(iZDWsfFRp, rfq3aa8.zDWsfFRp(8), iArr);
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            char[] cArr = aXYSYCVY;
                            if (i12 < cArr.length) {
                                char c10 = cArr[i12];
                                if (z10) {
                                    sb2.append((char) (c10 + 128));
                                    z10 = false;
                                } else {
                                    sb2.append(c10);
                                }
                            } else if (i12 == 27) {
                                sb2.append((char) 29);
                            } else {
                                if (i12 != 30) {
                                    throw GU39Hcg.getFormatInstance();
                                }
                                z10 = true;
                            }
                        } else {
                            if (i10 != 3) {
                                throw GU39Hcg.getFormatInstance();
                            }
                            if (z10) {
                                sb2.append((char) (i12 + 224));
                                z10 = false;
                            } else {
                                sb2.append((char) (i12 + 96));
                            }
                        }
                    } else if (z10) {
                        sb2.append((char) (i12 + 128));
                        z10 = false;
                    } else {
                        sb2.append((char) i12);
                    }
                    i10 = 0;
                } else if (i12 < 3) {
                    i10 = i12 + 1;
                } else {
                    char[] cArr2 = eszJ2B0a;
                    if (i12 >= cArr2.length) {
                        throw GU39Hcg.getFormatInstance();
                    }
                    char c11 = cArr2[i12];
                    if (z10) {
                        sb2.append((char) (c11 + 128));
                        z10 = false;
                    } else {
                        sb2.append(c11);
                    }
                }
            }
            if (rfq3aa8.eszJ2B0a() <= 0) {
                return;
            }
        }
    }

    public static void oZ7qYn(int i10, int i11, int[] iArr) {
        int i12 = ((i10 << 8) + i11) - 1;
        int i13 = i12 / 1600;
        iArr[0] = i13;
        int i14 = i12 - (i13 * 1600);
        int i15 = i14 / 40;
        iArr[1] = i15;
        iArr[2] = i14 - (i15 * 40);
    }

    public static void osx7Pl0E(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2) {
        while (rfq3aa8.eszJ2B0a() > 16) {
            for (int i10 = 0; i10 < 4; i10++) {
                int iZDWsfFRp = rfq3aa8.zDWsfFRp(6);
                if (iZDWsfFRp == 31) {
                    int iAXYSYCVY = 8 - rfq3aa8.aXYSYCVY();
                    if (iAXYSYCVY != 8) {
                        rfq3aa8.zDWsfFRp(iAXYSYCVY);
                        return;
                    }
                    return;
                }
                if ((iZDWsfFRp & 32) == 0) {
                    iZDWsfFRp |= 64;
                }
                sb2.append((char) iZDWsfFRp);
            }
            if (rfq3aa8.eszJ2B0a() <= 0) {
                return;
            }
        }
    }

    public static int rjljd6i(int i10, int i11) {
        int i12 = i10 - (((i11 * Constants.ACTION_CAPTCHA_VIEWER) % 255) + 1);
        return i12 >= 0 ? i12 : i12 + 256;
    }

    public static void zDWsfFRp(p095d1.RFQ3AA8 rfq3aa8, StringBuilder sb2, Collection collection) throws GU39Hcg {
        int iELbhX59K = rfq3aa8.eLbhX59K();
        int i10 = iELbhX59K + 2;
        int iRjljd6i = rjljd6i(rfq3aa8.zDWsfFRp(8), iELbhX59K + 1);
        if (iRjljd6i == 0) {
            iRjljd6i = rfq3aa8.eszJ2B0a() / 8;
        } else if (iRjljd6i >= 250) {
            iRjljd6i = ((iRjljd6i - 249) * 250) + rjljd6i(rfq3aa8.zDWsfFRp(8), i10);
            i10 = iELbhX59K + 3;
        }
        if (iRjljd6i < 0) {
            throw GU39Hcg.getFormatInstance();
        }
        byte[] bArr = new byte[iRjljd6i];
        int i11 = 0;
        while (i11 < iRjljd6i) {
            if (rfq3aa8.eszJ2B0a() < 8) {
                throw GU39Hcg.getFormatInstance();
            }
            bArr[i11] = (byte) rjljd6i(rfq3aa8.zDWsfFRp(8), i10);
            i11++;
            i10++;
        }
        collection.add(bArr);
        try {
            sb2.append(new String(bArr, "ISO8859_1"));
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e10)));
        }
    }
}
