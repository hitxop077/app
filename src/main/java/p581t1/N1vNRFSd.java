package p581t1;

import com.google.zxing.GU39Hcg;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p095d1.LNd998w;
import p551s1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final BigInteger[] eLbhX59K;
    public static final char[] eszJ2B0a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] aXYSYCVY = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AAnYcst.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        eLbhX59K = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = eLbhX59K;
            if (i10 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(bigIntegerValueOf);
            i10++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    public static p095d1.N1vNRFSd aXYSYCVY(int[] iArr, String str) throws GU39Hcg {
        int iDUI84;
        StringBuilder sb2 = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i10 = iArr[1];
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        int i11 = 2;
        while (i11 < iArr[0]) {
            if (i10 != 913) {
                switch (i10) {
                    case 900:
                        iDUI84 = dUI84(iArr, i11, sb2);
                        break;
                    case 901:
                        iDUI84 = eszJ2B0a(i10, iArr, charsetForName, i11, sb2);
                        break;
                    case 902:
                        iDUI84 = osx7Pl0E(iArr, i11, sb2);
                        break;
                    default:
                        switch (i10) {
                            case 922:
                            case 923:
                                throw GU39Hcg.getFormatInstance();
                            case 924:
                                iDUI84 = eszJ2B0a(i10, iArr, charsetForName, i11, sb2);
                                break;
                            case 925:
                                iDUI84 = i11 + 1;
                                break;
                            case 926:
                                iDUI84 = i11 + 2;
                                break;
                            case 927:
                                iDUI84 = i11 + 1;
                                charsetForName = Charset.forName(LNd998w.getCharacterSetECIByValue(iArr[i11]).name());
                                break;
                            case 928:
                                iDUI84 = zDWsfFRp(iArr, i11, rfq3aa8);
                                break;
                            default:
                                iDUI84 = dUI84(iArr, i11 - 1, sb2);
                                break;
                        }
                        break;
                }
            } else {
                iDUI84 = i11 + 1;
                sb2.append((char) iArr[i11]);
            }
            if (iDUI84 >= iArr.length) {
                throw GU39Hcg.getFormatInstance();
            }
            i11 = iDUI84 + 1;
            i10 = iArr[iDUI84];
        }
        if (sb2.length() == 0) {
            throw GU39Hcg.getFormatInstance();
        }
        p095d1.N1vNRFSd n1vNRFSd = new p095d1.N1vNRFSd(null, sb2.toString(), null, str);
        n1vNRFSd.uTIfLNK0(rfq3aa8);
        return n1vNRFSd;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    public static int dUI84(int[] iArr, int i10, StringBuilder sb2) {
        int i11 = iArr[0];
        int[] iArr2 = new int[(i11 - i10) << 1];
        int[] iArr3 = new int[(i11 - i10) << 1];
        boolean z10 = false;
        int i12 = 0;
        while (i10 < iArr[0] && !z10) {
            int i13 = i10 + 1;
            int i14 = iArr[i10];
            if (i14 < 900) {
                iArr2[i12] = i14 / 30;
                iArr2[i12 + 1] = i14 % 30;
                i12 += 2;
            } else if (i14 != 913) {
                if (i14 != 928) {
                    switch (i14) {
                        case 900:
                            iArr2[i12] = 900;
                            i12++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i14) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z10 = true;
            } else {
                iArr2[i12] = 913;
                i10 += 2;
                iArr3[i12] = iArr[i13];
                i12++;
            }
            i10 = i13;
        }
        ivfTYNl(iArr2, iArr3, i12, sb2);
        return i10;
    }

    public static String eLbhX59K(int[] iArr, int i10) throws GU39Hcg {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigIntegerAdd = bigIntegerAdd.add(eLbhX59K[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw GU39Hcg.getFormatInstance();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0089. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x008c. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:36:0x0089 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:37:0x008c already processed. Defaulting to fallback option. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static int eszJ2B0a(int r19, int[] r20, java.nio.charset.Charset r21, int r22, java.lang.StringBuilder r23) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p581t1.N1vNRFSd.eszJ2B0a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void ivfTYNl(int[] iArr, int[] iArr2, int i10, StringBuilder sb2) {
        AAnYcst aAnYcst;
        int i11;
        AAnYcst aAnYcst2 = AAnYcst.ALPHA;
        AAnYcst aAnYcst3 = aAnYcst2;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            char c10 = ' ';
            switch (MY3jR.eszJ2B0a[aAnYcst2.ordinal()]) {
                case 1:
                    if (i13 < 26) {
                        i11 = i13 + 65;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            aAnYcst2 = AAnYcst.ALPHA;
                        } else if (i13 != 913) {
                            switch (i13) {
                                case 27:
                                    aAnYcst2 = AAnYcst.LOWER;
                                    break;
                                case 28:
                                    aAnYcst2 = AAnYcst.MIXED;
                                    break;
                                case 29:
                                    aAnYcst = AAnYcst.PUNCT_SHIFT;
                                    AAnYcst aAnYcst4 = aAnYcst;
                                    aAnYcst3 = aAnYcst2;
                                    aAnYcst2 = aAnYcst4;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 2:
                    if (i13 < 26) {
                        i11 = i13 + 97;
                        c10 = (char) i11;
                    } else {
                        if (i13 == 900) {
                            aAnYcst2 = AAnYcst.ALPHA;
                        } else if (i13 != 913) {
                            switch (i13) {
                                case 27:
                                    aAnYcst = AAnYcst.ALPHA_SHIFT;
                                    AAnYcst aAnYcst5 = aAnYcst;
                                    aAnYcst3 = aAnYcst2;
                                    aAnYcst2 = aAnYcst5;
                                    break;
                                case 28:
                                    aAnYcst2 = AAnYcst.MIXED;
                                    break;
                                case 29:
                                    aAnYcst = AAnYcst.PUNCT_SHIFT;
                                    AAnYcst aAnYcst6 = aAnYcst;
                                    aAnYcst3 = aAnYcst2;
                                    aAnYcst2 = aAnYcst6;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 3:
                    if (i13 < 25) {
                        c10 = aXYSYCVY[i13];
                    } else {
                        if (i13 == 900) {
                            aAnYcst2 = AAnYcst.ALPHA;
                        } else if (i13 != 913) {
                            switch (i13) {
                                case 25:
                                    aAnYcst2 = AAnYcst.PUNCT;
                                    break;
                                case 27:
                                    aAnYcst2 = AAnYcst.LOWER;
                                    break;
                                case 28:
                                    aAnYcst2 = AAnYcst.ALPHA;
                                    break;
                                case 29:
                                    aAnYcst = AAnYcst.PUNCT_SHIFT;
                                    AAnYcst aAnYcst7 = aAnYcst;
                                    aAnYcst3 = aAnYcst2;
                                    aAnYcst2 = aAnYcst7;
                                    break;
                            }
                        } else {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 4:
                    if (i13 < 29) {
                        c10 = eszJ2B0a[i13];
                    } else {
                        if (i13 == 29 || i13 == 900) {
                            aAnYcst2 = AAnYcst.ALPHA;
                        } else if (i13 == 913) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    break;
                case 5:
                    if (i13 < 26) {
                        c10 = (char) (i13 + 65);
                    } else if (i13 != 26) {
                        aAnYcst2 = i13 != 900 ? aAnYcst3 : AAnYcst.ALPHA;
                        c10 = 0;
                    }
                    aAnYcst2 = aAnYcst3;
                    break;
                case 6:
                    if (i13 < 29) {
                        c10 = eszJ2B0a[i13];
                    } else if (i13 == 29 || i13 == 900) {
                        aAnYcst2 = AAnYcst.ALPHA;
                        c10 = 0;
                    } else {
                        if (i13 == 913) {
                            sb2.append((char) iArr2[i12]);
                        }
                        c10 = 0;
                    }
                    aAnYcst2 = aAnYcst3;
                    break;
                default:
                    c10 = 0;
                    break;
            }
            if (c10 != 0) {
                sb2.append(c10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0007 A[SYNTHETIC] */
    public static int osx7Pl0E(int[] iArr, int i10, StringBuilder sb2) {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            int i12 = iArr[0];
            if (i10 < i12 && !z10) {
                int i13 = i10 + 1;
                int i14 = iArr[i10];
                if (i13 == i12) {
                    z10 = true;
                }
                if (i14 < 900) {
                    iArr2[i11] = i14;
                    i11++;
                } else {
                    if (i14 != 900 && i14 != 901 && i14 != 928) {
                        switch (i14) {
                            case 922:
                            case 923:
                            case 924:
                                z10 = true;
                                break;
                        }
                    } else {
                        z10 = true;
                    }
                    if (i11 % 15 != 0 || i14 == 902 || z10) {
                        if (i11 > 0) {
                            sb2.append(eLbhX59K(iArr2, i11));
                            i11 = 0;
                        }
                    }
                }
                i10 = i13;
                if (i11 % 15 != 0) {
                }
                if (i11 > 0) {
                    sb2.append(eLbhX59K(iArr2, i11));
                    i11 = 0;
                }
            }
        }
        return i10;
    }

    public static int zDWsfFRp(int[] iArr, int i10, RFQ3AA8 rfq3aa8) throws GU39Hcg {
        if (i10 + 2 > iArr[0]) {
            throw GU39Hcg.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i11 = 0;
        while (i11 < 2) {
            iArr2[i11] = iArr[i10];
            i11++;
            i10++;
        }
        rfq3aa8.zPJpxWz(Integer.parseInt(eLbhX59K(iArr2, 2)));
        StringBuilder sb2 = new StringBuilder();
        int iDUI84 = dUI84(iArr, i10, sb2);
        rfq3aa8.zDWsfFRp(sb2.toString());
        int i12 = iArr[iDUI84] == 923 ? iDUI84 + 1 : -1;
        while (iDUI84 < iArr[0]) {
            int i13 = iArr[iDUI84];
            if (i13 == 922) {
                iDUI84++;
                rfq3aa8.dUI84(true);
            } else {
                if (i13 != 923) {
                    throw GU39Hcg.getFormatInstance();
                }
                switch (iArr[iDUI84 + 1]) {
                    case 0:
                        StringBuilder sb3 = new StringBuilder();
                        iDUI84 = dUI84(iArr, iDUI84 + 2, sb3);
                        rfq3aa8.ivfTYNl(sb3.toString());
                        break;
                    case 1:
                        StringBuilder sb4 = new StringBuilder();
                        iDUI84 = osx7Pl0E(iArr, iDUI84 + 2, sb4);
                        rfq3aa8.rjljd6i(Integer.parseInt(sb4.toString()));
                        break;
                    case 2:
                        StringBuilder sb5 = new StringBuilder();
                        iDUI84 = osx7Pl0E(iArr, iDUI84 + 2, sb5);
                        rfq3aa8.q1ORKN(Long.parseLong(sb5.toString()));
                        break;
                    case 3:
                        StringBuilder sb6 = new StringBuilder();
                        iDUI84 = dUI84(iArr, iDUI84 + 2, sb6);
                        rfq3aa8.qLLw0g(sb6.toString());
                        break;
                    case 4:
                        StringBuilder sb7 = new StringBuilder();
                        iDUI84 = dUI84(iArr, iDUI84 + 2, sb7);
                        rfq3aa8.aXYSYCVY(sb7.toString());
                        break;
                    case 5:
                        StringBuilder sb8 = new StringBuilder();
                        iDUI84 = osx7Pl0E(iArr, iDUI84 + 2, sb8);
                        rfq3aa8.osx7Pl0E(Long.parseLong(sb8.toString()));
                        break;
                    case 6:
                        StringBuilder sb9 = new StringBuilder();
                        iDUI84 = osx7Pl0E(iArr, iDUI84 + 2, sb9);
                        rfq3aa8.eLbhX59K(Integer.parseInt(sb9.toString()));
                        break;
                    default:
                        throw GU39Hcg.getFormatInstance();
                }
            }
        }
        if (i12 != -1) {
            int i14 = iDUI84 - i12;
            if (rfq3aa8.eszJ2B0a()) {
                i14--;
            }
            rfq3aa8.oZ7qYn(Arrays.copyOfRange(iArr, i12, i14 + i12));
        }
        return iDUI84;
    }
}
