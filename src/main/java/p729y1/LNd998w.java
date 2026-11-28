package p729y1;

import com.google.zxing.GU39Hcg;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p095d1.Bv3FS;
import p095d1.N1vNRFSd;
import p095d1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final char[] eszJ2B0a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[GU39Hcg.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[GU39Hcg.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[GU39Hcg.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[GU39Hcg.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[GU39Hcg.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[GU39Hcg.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[GU39Hcg.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[GU39Hcg.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[GU39Hcg.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[GU39Hcg.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void aXYSYCVY(RFQ3AA8 rfq3aa8, StringBuilder sb2, int i10, boolean z10) throws GU39Hcg {
        while (i10 > 1) {
            if (rfq3aa8.eszJ2B0a() < 11) {
                throw GU39Hcg.getFormatInstance();
            }
            int iZDWsfFRp = rfq3aa8.zDWsfFRp(11);
            sb2.append(oZ7qYn(iZDWsfFRp / 45));
            sb2.append(oZ7qYn(iZDWsfFRp % 45));
            i10 -= 2;
        }
        if (i10 == 1) {
            if (rfq3aa8.eszJ2B0a() < 6) {
                throw GU39Hcg.getFormatInstance();
            }
            sb2.append(oZ7qYn(rfq3aa8.zDWsfFRp(6)));
        }
        if (z10) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i11 = length + 1;
                        if (sb2.charAt(i11) == '%') {
                            sb2.deleteCharAt(i11);
                        } else {
                            sb2.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb2.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    public static int dUI84(RFQ3AA8 rfq3aa8) throws GU39Hcg {
        int iZDWsfFRp = rfq3aa8.zDWsfFRp(8);
        if ((iZDWsfFRp & 128) == 0) {
            return iZDWsfFRp & 127;
        }
        if ((iZDWsfFRp & 192) == 128) {
            return rfq3aa8.zDWsfFRp(8) | ((iZDWsfFRp & 63) << 8);
        }
        if ((iZDWsfFRp & 224) == 192) {
            return rfq3aa8.zDWsfFRp(16) | ((iZDWsfFRp & 31) << 16);
        }
        throw GU39Hcg.getFormatInstance();
    }

    public static void eLbhX59K(RFQ3AA8 rfq3aa8, StringBuilder sb2, int i10, p095d1.LNd998w lNd998w, Collection collection, Map map) throws GU39Hcg {
        if ((i10 << 3) > rfq3aa8.eszJ2B0a()) {
            throw GU39Hcg.getFormatInstance();
        }
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) rfq3aa8.zDWsfFRp(8);
        }
        try {
            sb2.append(new String(bArr, lNd998w == null ? Bv3FS.eszJ2B0a(bArr, map) : lNd998w.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw GU39Hcg.getFormatInstance();
        }
    }

    public static N1vNRFSd eszJ2B0a(byte[] bArr, JQAVH jqavh, XbU7b xbU7b, Map map) throws GU39Hcg {
        byte[] bArr2 = bArr;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(bArr2);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int iZDWsfFRp = -1;
        int iZDWsfFRp2 = -1;
        boolean z10 = false;
        p095d1.LNd998w characterSetECIByValue = null;
        while (true) {
            try {
                GU39Hcg gU39HcgForBits = rfq3aa8.eszJ2B0a() < 4 ? GU39Hcg.TERMINATOR : GU39Hcg.forBits(rfq3aa8.zDWsfFRp(4));
                int[] iArr = MY3jR.eszJ2B0a;
                switch (iArr[gU39HcgForBits.ordinal()]) {
                    case 5:
                        break;
                    case 6:
                    case 7:
                        z10 = true;
                        break;
                    case 8:
                        if (rfq3aa8.eszJ2B0a() < 16) {
                            throw GU39Hcg.getFormatInstance();
                        }
                        iZDWsfFRp = rfq3aa8.zDWsfFRp(8);
                        iZDWsfFRp2 = rfq3aa8.zDWsfFRp(8);
                        break;
                        break;
                    case 9:
                        characterSetECIByValue = p095d1.LNd998w.getCharacterSetECIByValue(dUI84(rfq3aa8));
                        if (characterSetECIByValue == null) {
                            throw GU39Hcg.getFormatInstance();
                        }
                        break;
                        break;
                    case 10:
                        int iZDWsfFRp3 = rfq3aa8.zDWsfFRp(4);
                        int iZDWsfFRp4 = rfq3aa8.zDWsfFRp(gU39HcgForBits.getCharacterCountBits(jqavh));
                        if (iZDWsfFRp3 == 1) {
                            zDWsfFRp(rfq3aa8, sb2, iZDWsfFRp4);
                        }
                        break;
                    default:
                        int iZDWsfFRp5 = rfq3aa8.zDWsfFRp(gU39HcgForBits.getCharacterCountBits(jqavh));
                        int i10 = iArr[gU39HcgForBits.ordinal()];
                        if (i10 == 1) {
                            osx7Pl0E(rfq3aa8, sb2, iZDWsfFRp5);
                        } else if (i10 == 2) {
                            aXYSYCVY(rfq3aa8, sb2, iZDWsfFRp5, z10);
                        } else if (i10 == 3) {
                            eLbhX59K(rfq3aa8, sb2, iZDWsfFRp5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i10 != 4) {
                                throw GU39Hcg.getFormatInstance();
                            }
                            ivfTYNl(rfq3aa8, sb2, iZDWsfFRp5);
                        }
                        break;
                }
                if (gU39HcgForBits == GU39Hcg.TERMINATOR) {
                    String string = sb2.toString();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    return new N1vNRFSd(bArr2, string, arrayList, xbU7b != null ? xbU7b.toString() : null, iZDWsfFRp, iZDWsfFRp2);
                }
                bArr2 = bArr;
            } catch (IllegalArgumentException unused) {
                throw GU39Hcg.getFormatInstance();
            }
        }
    }

    public static void ivfTYNl(RFQ3AA8 rfq3aa8, StringBuilder sb2, int i10) throws GU39Hcg {
        if (i10 * 13 > rfq3aa8.eszJ2B0a()) {
            throw GU39Hcg.getFormatInstance();
        }
        byte[] bArr = new byte[i10 * 2];
        int i11 = 0;
        while (i10 > 0) {
            int iZDWsfFRp = rfq3aa8.zDWsfFRp(13);
            int i12 = (iZDWsfFRp % 192) | ((iZDWsfFRp / 192) << 8);
            int i13 = i12 + (i12 < 7936 ? 33088 : 49472);
            bArr[i11] = (byte) (i13 >> 8);
            bArr[i11 + 1] = (byte) i13;
            i11 += 2;
            i10--;
        }
        try {
            sb2.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw GU39Hcg.getFormatInstance();
        }
    }

    public static char oZ7qYn(int i10) throws GU39Hcg {
        char[] cArr = eszJ2B0a;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw GU39Hcg.getFormatInstance();
    }

    public static void osx7Pl0E(RFQ3AA8 rfq3aa8, StringBuilder sb2, int i10) throws GU39Hcg {
        while (i10 >= 3) {
            if (rfq3aa8.eszJ2B0a() < 10) {
                throw GU39Hcg.getFormatInstance();
            }
            int iZDWsfFRp = rfq3aa8.zDWsfFRp(10);
            if (iZDWsfFRp >= 1000) {
                throw GU39Hcg.getFormatInstance();
            }
            sb2.append(oZ7qYn(iZDWsfFRp / 100));
            sb2.append(oZ7qYn((iZDWsfFRp / 10) % 10));
            sb2.append(oZ7qYn(iZDWsfFRp % 10));
            i10 -= 3;
        }
        if (i10 == 2) {
            if (rfq3aa8.eszJ2B0a() < 7) {
                throw GU39Hcg.getFormatInstance();
            }
            int iZDWsfFRp2 = rfq3aa8.zDWsfFRp(7);
            if (iZDWsfFRp2 >= 100) {
                throw GU39Hcg.getFormatInstance();
            }
            sb2.append(oZ7qYn(iZDWsfFRp2 / 10));
            sb2.append(oZ7qYn(iZDWsfFRp2 % 10));
            return;
        }
        if (i10 == 1) {
            if (rfq3aa8.eszJ2B0a() < 4) {
                throw GU39Hcg.getFormatInstance();
            }
            int iZDWsfFRp3 = rfq3aa8.zDWsfFRp(4);
            if (iZDWsfFRp3 >= 10) {
                throw GU39Hcg.getFormatInstance();
            }
            sb2.append(oZ7qYn(iZDWsfFRp3));
        }
    }

    public static void zDWsfFRp(RFQ3AA8 rfq3aa8, StringBuilder sb2, int i10) throws GU39Hcg {
        if (i10 * 13 > rfq3aa8.eszJ2B0a()) {
            throw GU39Hcg.getFormatInstance();
        }
        byte[] bArr = new byte[i10 * 2];
        int i11 = 0;
        while (i10 > 0) {
            int iZDWsfFRp = rfq3aa8.zDWsfFRp(13);
            int i12 = (iZDWsfFRp % 96) | ((iZDWsfFRp / 96) << 8);
            int i13 = i12 + (i12 < 959 ? 41377 : 42657);
            bArr[i11] = (byte) (i13 >> 8);
            bArr[i11 + 1] = (byte) i13;
            i11 += 2;
            i10--;
        }
        try {
            sb2.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw GU39Hcg.getFormatInstance();
        }
    }
}
