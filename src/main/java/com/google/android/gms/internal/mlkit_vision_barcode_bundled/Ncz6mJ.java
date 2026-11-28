package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.paytm.network.utils.RedirectTrail;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ncz6mJ implements SUkpKn2 {
    public static final int[] q1ORKN = new int[0];
    public static final Unsafe uTIfLNK0 = NkLCk.q1ORKN();
    public final Object[] aXYSYCVY;
    public final int[] dUI84;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final FgkUs1 ivfTYNl;
    public final int oZ7qYn;
    public final boolean osx7Pl0E;
    public final IDClkQ0 qLLw0g;
    public final int rjljd6i;
    public final int zDWsfFRp;
    public final NrgHOGN zPJpxWz;

    public Ncz6mJ(int[] iArr, Object[] objArr, int i10, int i11, FgkUs1 fgkUs1, boolean z10, int[] iArr2, int i12, int i13, Kb9URZ kb9URZ, LV4CzgpJ lV4CzgpJ, NrgHOGN nrgHOGN, IDClkQ0 iDClkQ0, DfHk7 dfHk7) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        boolean z11 = false;
        if (iDClkQ0 != null && (fgkUs1 instanceof XaeRKn)) {
            z11 = true;
        }
        this.osx7Pl0E = z11;
        this.dUI84 = iArr2;
        this.oZ7qYn = i12;
        this.rjljd6i = i13;
        this.zPJpxWz = nrgHOGN;
        this.qLLw0g = iDClkQ0;
        this.ivfTYNl = fgkUs1;
    }

    public static Field aNB31q(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static final void c1pvtY(int i10, Object obj, H2DWl h2DWl) {
        if (obj instanceof String) {
            h2DWl.osx7Pl0E(i10, (String) obj);
        } else {
            h2DWl.zPJpxWz(i10, (CPitRVD) obj);
        }
    }

    public static long ceTXybVl(Object obj, long j10) {
        return ((Long) NkLCk.qLLw0g(obj, j10)).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    public static Ncz6mJ eTQUrp(Class cls, A1EmNsWL a1EmNsWL, Kb9URZ kb9URZ, LV4CzgpJ lV4CzgpJ, NrgHOGN nrgHOGN, IDClkQ0 iDClkQ0, DfHk7 dfHk7) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldANB31q;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldANB31q2;
        int i36;
        Object obj2;
        Field fieldANB31q3;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        if (!(a1EmNsWL instanceof PUGL0nwi)) {
            android.support.v4.media.MY3jR.eszJ2B0a(a1EmNsWL);
            throw null;
        }
        PUGL0nwi pUGL0nwi = (PUGL0nwi) a1EmNsWL;
        String strAXYSYCVY = pUGL0nwi.aXYSYCVY();
        int length = strAXYSYCVY.length();
        char c11 = 55296;
        if (strAXYSYCVY.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strAXYSYCVY.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt2 = strAXYSYCVY.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt13 = strAXYSYCVY.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i40;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = q1ORKN;
            i16 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = strAXYSYCVY.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    cCharAt8 = strAXYSYCVY.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int iCharAt4 = strAXYSYCVY.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strAXYSYCVY.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt5 = strAXYSYCVY.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strAXYSYCVY.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt6 = strAXYSYCVY.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strAXYSYCVY.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            iCharAt = strAXYSYCVY.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strAXYSYCVY.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt7 = strAXYSYCVY.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strAXYSYCVY.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt8 = strAXYSYCVY.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strAXYSYCVY.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = strAXYSYCVY.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    cCharAt = strAXYSYCVY.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i17;
            }
            int i69 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i70 = iCharAt7;
            i11 = iCharAt5;
            i12 = i70;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i69;
            iArr = iArr2;
            i16 = iCharAt3;
            i42 = i66;
        }
        Unsafe unsafe = uTIfLNK0;
        Object[] objArrELbhX59K = pUGL0nwi.eLbhX59K();
        Class<?> cls2 = pUGL0nwi.zza().getClass();
        int i71 = i14 + i12;
        int i72 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i72];
        int i73 = i14;
        int i74 = i71;
        int i75 = 0;
        int i76 = 0;
        while (i42 < length) {
            int i77 = i42 + 1;
            int iCharAt10 = strAXYSYCVY.charAt(i42);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    cCharAt12 = strAXYSYCVY.charAt(i79);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i25 = i39;
            } else {
                i25 = i77;
            }
            int i81 = i25 + 1;
            int iCharAt11 = strAXYSYCVY.charAt(i25);
            if (iCharAt11 >= c11) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i38 = i83 + 1;
                    cCharAt11 = strAXYSYCVY.charAt(i83);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i84;
                    i84 += 13;
                    i83 = i38;
                }
                iCharAt11 = i82 | (cCharAt11 << i84);
                i26 = i38;
            } else {
                i26 = i81;
            }
            if ((iCharAt11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i85 = iCharAt11 & 255;
            PUGL0nwi pUGL0nwi2 = pUGL0nwi;
            int i86 = iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int iCharAt12 = strAXYSYCVY.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i88 = iCharAt12 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt10 = strAXYSYCVY.charAt(i89);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i88 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i89 = i37;
                        c12 = 55296;
                    }
                    iCharAt12 = i88 | (cCharAt10 << i90);
                    i32 = i37;
                } else {
                    i32 = i87;
                }
                int i91 = i32;
                int i92 = i85 - 51;
                if (i92 == 9 || i92 == 17) {
                    i33 = i15 + 1;
                    int i93 = i76 / 3;
                    objArr[i93 + i93 + 1] = objArrELbhX59K[i15];
                } else {
                    if (i92 != 12) {
                        i34 = i86;
                    } else if (pUGL0nwi2.eszJ2B0a() == 1 || i86 != 0) {
                        i33 = i15 + 1;
                        int i94 = i76 / 3;
                        objArr[i94 + i94 + 1] = objArrELbhX59K[i15];
                    } else {
                        i34 = 0;
                    }
                    i35 = iCharAt12 + iCharAt12;
                    obj = objArrELbhX59K[i35];
                    int i95 = i34;
                    if (obj instanceof Field) {
                        fieldANB31q2 = (Field) obj;
                    } else {
                        fieldANB31q2 = aNB31q(cls2, (String) obj);
                        objArrELbhX59K[i35] = fieldANB31q2;
                    }
                    int i96 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldANB31q2);
                    i36 = i35 + 1;
                    obj2 = objArrELbhX59K[i36];
                    i27 = i96;
                    if (obj2 instanceof Field) {
                        fieldANB31q3 = (Field) obj2;
                    } else {
                        fieldANB31q3 = aNB31q(cls2, (String) obj2);
                        objArrELbhX59K[i36] = fieldANB31q3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldANB31q3);
                    strAXYSYCVY = strAXYSYCVY;
                    i29 = i95;
                    i26 = i91;
                    i28 = 0;
                    c10 = 55296;
                }
                i15 = i33;
                i34 = i86;
                i35 = iCharAt12 + iCharAt12;
                obj = objArrELbhX59K[i35];
                int i97 = i34;
                if (obj instanceof Field) {
                    fieldANB31q2 = (Field) obj;
                } else {
                    fieldANB31q2 = aNB31q(cls2, (String) obj);
                    objArrELbhX59K[i35] = fieldANB31q2;
                }
                int i98 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldANB31q2);
                i36 = i35 + 1;
                obj2 = objArrELbhX59K[i36];
                i27 = i98;
                if (obj2 instanceof Field) {
                    fieldANB31q3 = (Field) obj2;
                } else {
                    fieldANB31q3 = aNB31q(cls2, (String) obj2);
                    objArrELbhX59K[i36] = fieldANB31q3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldANB31q3);
                strAXYSYCVY = strAXYSYCVY;
                i29 = i97;
                i26 = i91;
                i28 = 0;
                c10 = 55296;
            } else {
                i27 = i16;
                int i99 = i15 + 1;
                Field fieldANB31q4 = aNB31q(cls2, (String) objArrELbhX59K[i15]);
                if (i85 == 9 || i85 == 17) {
                    int i100 = i76 / 3;
                    objArr[i100 + i100 + 1] = fieldANB31q4.getType();
                } else {
                    if (i85 != 27) {
                        if (i85 == 49) {
                            i15 += 2;
                            i31 = 1;
                        } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                            if (pUGL0nwi2.eszJ2B0a() == 1 || i86 != 0) {
                                i15 += 2;
                                int i101 = i76 / 3;
                                objArr[i101 + i101 + 1] = objArrELbhX59K[i99];
                            } else {
                                i15 = i99;
                                i86 = 0;
                            }
                        } else if (i85 == 50) {
                            int i102 = i15 + 2;
                            int i103 = i73 + 1;
                            iArr[i73] = i76;
                            int i104 = i76 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrELbhX59K[i99];
                            if (i86 != 0) {
                                objArr[i105 + 1] = objArrELbhX59K[i102];
                                i15 += 3;
                                i73 = i103;
                            } else {
                                i15 = i102;
                                i73 = i103;
                                i86 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldANB31q4);
                        if ((iCharAt11 & 4096) != 0 || i85 > 17) {
                            c10 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i28 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strAXYSYCVY.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i30 = i106 + 1;
                                    cCharAt9 = strAXYSYCVY.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i30;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                            } else {
                                i30 = i106;
                            }
                            int i109 = i27 + i27 + (iCharAt13 / 32);
                            Object obj3 = objArrELbhX59K[i109];
                            if (obj3 instanceof Field) {
                                fieldANB31q = (Field) obj3;
                            } else {
                                fieldANB31q = aNB31q(cls2, (String) obj3);
                                objArrELbhX59K[i109] = fieldANB31q;
                            }
                            int i110 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldANB31q);
                            i28 = i110 % 32;
                            i26 = i30;
                            c10 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i85 >= 18 && i85 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i29 = i86;
                    } else {
                        i31 = 1;
                        i15 += 2;
                    }
                    int i111 = i76 / 3;
                    objArr[i111 + i111 + i31] = objArrELbhX59K[i99];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldANB31q4);
                    if ((iCharAt11 & 4096) != 0) {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    } else {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    }
                    if (i85 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i29 = i86;
                }
                i15 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldANB31q4);
                if ((iCharAt11 & 4096) != 0) {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                }
                if (i85 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i29 = i86;
            }
            int i112 = i76 + 1;
            iArr3[i76] = iCharAt10;
            int i113 = i76 + 2;
            iArr3[i112] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? Integer.MIN_VALUE : 0) | (i85 << 20) | iObjectFieldOffset;
            i76 += 3;
            iArr3[i113] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i26;
            strAXYSYCVY = strAXYSYCVY;
            c11 = c10;
            pUGL0nwi = pUGL0nwi2;
            length = length;
            i16 = i27;
        }
        return new Ncz6mJ(iArr3, objArr, i11, i13, pUGL0nwi.zza(), false, iArr, i14, i71, kb9URZ, lV4CzgpJ, nrgHOGN, iDClkQ0, dfHk7);
    }

    public static int jdF33N(Object obj, long j10) {
        return ((Integer) NkLCk.qLLw0g(obj, j10)).intValue();
    }

    public static IWl30kg mK94T(Object obj) {
        MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
        IWl30kg iWl30kg = mkXy0K3.zzc;
        if (iWl30kg != IWl30kg.eLbhX59K()) {
            return iWl30kg;
        }
        IWl30kg iWl30kgOsx7Pl0E = IWl30kg.osx7Pl0E();
        mkXy0K3.zzc = iWl30kgOsx7Pl0E;
        return iWl30kgOsx7Pl0E;
    }

    public static boolean n84TFkA9(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof MkXy0K3) {
            return ((MkXy0K3) obj).jdF33N();
        }
        return true;
    }

    public static double nyeBEo(Object obj, long j10) {
        return ((Double) NkLCk.qLLw0g(obj, j10)).doubleValue();
    }

    public static boolean oyaOvpOs(Object obj, int i10, SUkpKn2 sUkpKn2) {
        return sUkpKn2.rjljd6i(NkLCk.qLLw0g(obj, i10 & 1048575));
    }

    public static boolean sMxPLer(Object obj, long j10) {
        return ((Boolean) NkLCk.qLLw0g(obj, j10)).booleanValue();
    }

    public static float wtGiK9b(Object obj, long j10) {
        return ((Float) NkLCk.qLLw0g(obj, j10)).floatValue();
    }

    public static int z3luKc(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static void zPJpxWz(Object obj) {
        if (!n84TFkA9(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x03b6 A[PHI: r17
  0x03b6: PHI (r17v45 int) = (r17v28 int), (r17v29 int), (r17v32 int), (r17v38 int), (r17v39 int), (r17v42 int), (r17v46 int) binds: [B:206:0x0567, B:202:0x0549, B:196:0x0510, B:158:0x0428, B:154:0x040c, B:148:0x03d6, B:142:0x03b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x04ab A[PHI: r17
  0x04ab: PHI (r17v34 int) = (r17v27 int), (r17v35 int) binds: [B:210:0x0585, B:176:0x04a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:278:0x0775 A[PHI: r0 r17
  0x0775: PHI (r0v46 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ) = 
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v38 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
  (r0v1 com.google.android.gms.internal.mlkit_vision_barcode_bundled.Ncz6mJ)
 binds: [B:276:0x0768, B:246:0x0691, B:223:0x05f3, B:216:0x05be, B:139:0x0398, B:136:0x037e, B:133:0x0364, B:130:0x034a, B:127:0x0330, B:124:0x0316, B:121:0x02fc, B:118:0x02e2, B:115:0x02c6, B:112:0x02ad, B:109:0x0294, B:106:0x027b, B:103:0x0262, B:98:0x0244, B:331:?, B:332:?, B:330:?, B:329:?, B:328:?, B:327:?, B:326:?, B:325:?, B:324:?, B:323:?, B:322:?, B:321:?, B:320:?, B:319:?, B:318:?, B:317:?, B:316:?, B:315:?, B:314:?, B:313:?, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0775: PHI (r17v87 int) = 
  (r17v1 int)
  (r17v10 int)
  (r17v20 int)
  (r17v24 int)
  (r17v47 int)
  (r17v48 int)
  (r17v49 int)
  (r17v50 int)
  (r17v51 int)
  (r17v52 int)
  (r17v53 int)
  (r17v54 int)
  (r17v55 int)
  (r17v56 int)
  (r17v57 int)
  (r17v58 int)
  (r17v59 int)
  (r17v62 int)
  (r17v65 int)
  (r17v66 int)
  (r17v67 int)
  (r17v68 int)
  (r17v69 int)
  (r17v70 int)
  (r17v71 int)
  (r17v72 int)
  (r17v73 int)
  (r17v74 int)
  (r17v75 int)
  (r17v76 int)
  (r17v77 int)
  (r17v78 int)
  (r17v79 int)
  (r17v80 int)
  (r17v81 int)
  (r17v82 int)
  (r17v83 int)
  (r17v85 int)
  (r17v88 int)
 binds: [B:276:0x0768, B:246:0x0691, B:223:0x05f3, B:216:0x05be, B:139:0x0398, B:136:0x037e, B:133:0x0364, B:130:0x034a, B:127:0x0330, B:124:0x0316, B:121:0x02fc, B:118:0x02e2, B:115:0x02c6, B:112:0x02ad, B:109:0x0294, B:106:0x027b, B:103:0x0262, B:98:0x0244, B:331:?, B:332:?, B:330:?, B:329:?, B:328:?, B:327:?, B:326:?, B:325:?, B:324:?, B:323:?, B:322:?, B:321:?, B:320:?, B:319:?, B:318:?, B:317:?, B:316:?, B:315:?, B:314:?, B:313:?, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final int aXYSYCVY(Object obj) {
        int i10;
        int i11;
        int iEszJ2B0a;
        int iEszJ2B0a2;
        int iAXYSYCVY;
        int iEszJ2B0a3;
        int iEszJ2B0a4;
        int iEszJ2B0a5;
        int iZzd;
        int iEszJ2B0a6;
        int iUTIfLNK0;
        int iQ1ORKN;
        int size;
        int iRJCQt16;
        int iEszJ2B0a7;
        int iEszJ2B0a8;
        int iEszJ2B0a9;
        int iZPJpxWz;
        int iEszJ2B0a10;
        int iEszJ2B0a11;
        int iMK94T;
        int iEszJ2B0a12;
        int iEszJ2B0a13;
        int iEszJ2B0a14;
        int iAXYSYCVY2;
        int iEszJ2B0a15;
        int iEszJ2B0a16;
        int iZzd2;
        int iEszJ2B0a17;
        Ncz6mJ ncz6mJ = this;
        int i12 = 1;
        Unsafe unsafe = uTIfLNK0;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int iEszJ2B0a18 = 0;
        int i16 = 1048575;
        while (i14 < ncz6mJ.eszJ2B0a.length) {
            int iEgsKh = ncz6mJ.egsKh(i14);
            int iZ3luKc = z3luKc(iEgsKh);
            int[] iArr = ncz6mJ.eszJ2B0a;
            int i17 = iArr[i14];
            int i18 = iArr[i14 + 2];
            int i19 = i18 & i13;
            if (iZ3luKc <= 17) {
                if (i19 != i16) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i16 = i19;
                }
                i10 = i12 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = iEgsKh & i13;
            if (iZ3luKc >= HTDmd.zzJ.zza()) {
                HTDmd.zzW.zza();
            }
            int i21 = iEszJ2B0a18;
            long j10 = i20;
            switch (iZ3luKc) {
                case 0:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a18 = i21 + MCUSO.eszJ2B0a(i17 << 3) + 8;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 1:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a4 = iEszJ2B0a + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 2:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.aXYSYCVY(j11);
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 3:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.aXYSYCVY(j12);
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 4:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.aXYSYCVY(j13);
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 5:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a3 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a4 = iEszJ2B0a3 + 8;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 6:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a4 = iEszJ2B0a + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 7:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a4 = MCUSO.eszJ2B0a(i17 << 3) + 1;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 8:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        int i22 = i17 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof CPitRVD) {
                            iEszJ2B0a5 = MCUSO.eszJ2B0a(i22);
                            iZzd = ((CPitRVD) object).zzd();
                            iEszJ2B0a6 = MCUSO.eszJ2B0a(iZzd);
                            iEszJ2B0a4 = iEszJ2B0a5 + iEszJ2B0a6 + iZzd;
                            iEszJ2B0a18 = i21 + iEszJ2B0a4;
                            ncz6mJ = this;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        } else {
                            iEszJ2B0a2 = MCUSO.eszJ2B0a(i22);
                            iAXYSYCVY = MCUSO.wtGiK9b((String) object);
                            iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                            iEszJ2B0a18 = i21 + iEszJ2B0a4;
                            ncz6mJ = this;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        }
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 9:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iUTIfLNK0 = AM305.uTIfLNK0(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i14));
                        iEszJ2B0a18 = i21 + iUTIfLNK0;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 10:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        CPitRVD cPitRVD = (CPitRVD) unsafe.getObject(obj, j10);
                        iEszJ2B0a5 = MCUSO.eszJ2B0a(i17 << 3);
                        iZzd = cPitRVD.zzd();
                        iEszJ2B0a6 = MCUSO.eszJ2B0a(iZzd);
                        iEszJ2B0a4 = iEszJ2B0a5 + iEszJ2B0a6 + iZzd;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 11:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        int i23 = unsafe.getInt(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.eszJ2B0a(i23);
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 12:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.aXYSYCVY(j14);
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 13:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a4 = iEszJ2B0a + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 14:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iEszJ2B0a3 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a4 = iEszJ2B0a3 + 8;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 15:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        int i24 = unsafe.getInt(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.eszJ2B0a((i24 >> 31) ^ (i24 + i24));
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 16:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iEszJ2B0a2 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY = MCUSO.aXYSYCVY((j15 >> 63) ^ (j15 + j15));
                        iEszJ2B0a4 = iEszJ2B0a2 + iAXYSYCVY;
                        iEszJ2B0a18 = i21 + iEszJ2B0a4;
                        ncz6mJ = this;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    ncz6mJ = this;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 17:
                    i11 = i12;
                    if (ncz6mJ.rtsRj(obj, i14, i16, i15, i10)) {
                        iUTIfLNK0 = MCUSO.mK94T(i17, (FgkUs1) unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i14));
                        iEszJ2B0a18 = i21 + iUTIfLNK0;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 18:
                    i11 = i12;
                    iUTIfLNK0 = AM305.rjljd6i(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 19:
                    i11 = i12;
                    iUTIfLNK0 = AM305.dUI84(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 20:
                    i11 = i12;
                    List list = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN = AM305.eszJ2B0a;
                    if (list.size() == 0) {
                        iQ1ORKN = 0;
                    } else {
                        iQ1ORKN = AM305.q1ORKN(list) + (list.size() * MCUSO.eszJ2B0a(i17 << 3));
                    }
                    iEszJ2B0a18 = i21 + iQ1ORKN;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 21:
                    i11 = i12;
                    List list2 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN2 = AM305.eszJ2B0a;
                    size = list2.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.rJCQt16(list2);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 22:
                    i11 = i12;
                    List list3 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN3 = AM305.eszJ2B0a;
                    size = list3.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.qLLw0g(list3);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 23:
                    i11 = i12;
                    iUTIfLNK0 = AM305.rjljd6i(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 24:
                    i11 = i12;
                    iUTIfLNK0 = AM305.dUI84(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 25:
                    i11 = i12;
                    List list4 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN4 = AM305.eszJ2B0a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iUTIfLNK0 = size2 * (MCUSO.eszJ2B0a(i17 << 3) + 1);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 26:
                    i11 = i12;
                    List list5 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN5 = AM305.eszJ2B0a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iQ1ORKN = 0;
                    } else {
                        iQ1ORKN = MCUSO.eszJ2B0a(i17 << 3) * size3;
                        if (list5 instanceof SiyNFU) {
                            SiyNFU siyNFU = (SiyNFU) list5;
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object objZza = siyNFU.zza();
                                if (objZza instanceof CPitRVD) {
                                    int iZzd3 = ((CPitRVD) objZza).zzd();
                                    iQ1ORKN += MCUSO.eszJ2B0a(iZzd3) + iZzd3;
                                } else {
                                    iQ1ORKN += MCUSO.wtGiK9b((String) objZza);
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj2 = list5.get(i26);
                                if (obj2 instanceof CPitRVD) {
                                    int iZzd4 = ((CPitRVD) obj2).zzd();
                                    iQ1ORKN += MCUSO.eszJ2B0a(iZzd4) + iZzd4;
                                } else {
                                    iQ1ORKN += MCUSO.wtGiK9b((String) obj2);
                                }
                            }
                        }
                    }
                    iEszJ2B0a18 = i21 + iQ1ORKN;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 27:
                    i11 = i12;
                    List list6 = (List) unsafe.getObject(obj, j10);
                    SUkpKn2 sUkpKn2F4bPf = ncz6mJ.f4bPf(i14);
                    NrgHOGN nrgHOGN6 = AM305.eszJ2B0a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iEszJ2B0a8 = 0;
                    } else {
                        iEszJ2B0a8 = MCUSO.eszJ2B0a(i17 << 3) * size4;
                        for (int i27 = 0; i27 < size4; i27++) {
                            iEszJ2B0a8 += MCUSO.nyeBEo((FgkUs1) list6.get(i27), sUkpKn2F4bPf);
                        }
                    }
                    iEszJ2B0a18 = iEszJ2B0a8 + i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 28:
                    i11 = i12;
                    List list7 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN7 = AM305.eszJ2B0a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iEszJ2B0a9 = 0;
                    } else {
                        iEszJ2B0a9 = size5 * MCUSO.eszJ2B0a(i17 << 3);
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int iZzd5 = ((CPitRVD) list7.get(i28)).zzd();
                            iEszJ2B0a9 += MCUSO.eszJ2B0a(iZzd5) + iZzd5;
                        }
                    }
                    iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 29:
                    i11 = i12;
                    List list8 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN8 = AM305.eszJ2B0a;
                    size = list8.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.mTWLV(list8);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 30:
                    i11 = i12;
                    List list9 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN9 = AM305.eszJ2B0a;
                    size = list9.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.osx7Pl0E(list9);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 31:
                    i11 = i12;
                    iUTIfLNK0 = AM305.dUI84(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 32:
                    i11 = i12;
                    iUTIfLNK0 = AM305.rjljd6i(i17, (List) unsafe.getObject(obj, j10), false);
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 33:
                    i11 = i12;
                    List list10 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN10 = AM305.eszJ2B0a;
                    size = list10.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.uYRSwDm(list10);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 34:
                    i11 = i12;
                    List list11 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN11 = AM305.eszJ2B0a;
                    size = list11.size();
                    if (size == 0) {
                        iUTIfLNK0 = 0;
                    } else {
                        iRJCQt16 = AM305.yxejkub(list11);
                        iEszJ2B0a7 = MCUSO.eszJ2B0a(i17 << 3);
                        iUTIfLNK0 = iRJCQt16 + (size * iEszJ2B0a7);
                    }
                    iEszJ2B0a18 = i21 + iUTIfLNK0;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 35:
                    i11 = i12;
                    iZPJpxWz = AM305.zPJpxWz((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 36:
                    i11 = i12;
                    iZPJpxWz = AM305.oZ7qYn((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 37:
                    i11 = i12;
                    iZPJpxWz = AM305.q1ORKN((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 38:
                    i11 = i12;
                    iZPJpxWz = AM305.rJCQt16((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 39:
                    i11 = i12;
                    iZPJpxWz = AM305.qLLw0g((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 40:
                    i11 = i12;
                    iZPJpxWz = AM305.zPJpxWz((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 41:
                    i11 = i12;
                    iZPJpxWz = AM305.oZ7qYn((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 42:
                    i11 = i12;
                    List list12 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN12 = AM305.eszJ2B0a;
                    iZPJpxWz = list12.size();
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 43:
                    i11 = i12;
                    iZPJpxWz = AM305.mTWLV((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 44:
                    i11 = i12;
                    iZPJpxWz = AM305.osx7Pl0E((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 45:
                    i11 = i12;
                    iZPJpxWz = AM305.oZ7qYn((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 46:
                    i11 = i12;
                    iZPJpxWz = AM305.zPJpxWz((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 47:
                    i11 = i12;
                    iZPJpxWz = AM305.uYRSwDm((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 48:
                    i11 = i12;
                    iZPJpxWz = AM305.yxejkub((List) unsafe.getObject(obj, j10));
                    if (iZPJpxWz > 0) {
                        iEszJ2B0a10 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a11 = MCUSO.eszJ2B0a(iZPJpxWz);
                        iEszJ2B0a9 = iEszJ2B0a10 + iEszJ2B0a11 + iZPJpxWz;
                        iEszJ2B0a18 = i21 + iEszJ2B0a9;
                    } else {
                        iEszJ2B0a18 = i21;
                    }
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    SUkpKn2 sUkpKn2F4bPf2 = ncz6mJ.f4bPf(i14);
                    NrgHOGN nrgHOGN13 = AM305.eszJ2B0a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iMK94T = 0;
                    } else {
                        int i29 = 0;
                        iMK94T = 0;
                        while (i29 < size6) {
                            iMK94T += MCUSO.mK94T(i17, (FgkUs1) list13.get(i29), sUkpKn2F4bPf2);
                            i29++;
                            i12 = i12;
                        }
                    }
                    i11 = i12;
                    iEszJ2B0a18 = i21 + iMK94T;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 50:
                    JnxaAci jnxaAci = (JnxaAci) unsafe.getObject(obj, j10);
                    android.support.v4.media.MY3jR.eszJ2B0a(ncz6mJ.myMyVU(i14));
                    if (jnxaAci.isEmpty()) {
                        i11 = i12;
                    } else {
                        Iterator it2 = jnxaAci.entrySet().iterator();
                        if (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                        i11 = i12;
                    }
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
                case 51:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a12 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a12 + 8;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 52:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a13 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a13 + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 53:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        long jCeTXybVl = ceTXybVl(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.aXYSYCVY(jCeTXybVl);
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 54:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        long jCeTXybVl2 = ceTXybVl(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.aXYSYCVY(jCeTXybVl2);
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 55:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        long jJdF33N = jdF33N(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.aXYSYCVY(jJdF33N);
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 56:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a12 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a12 + 8;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 57:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a13 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a13 + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 58:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a15 = MCUSO.eszJ2B0a(i17 << 3) + i12;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 59:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        int i30 = i17 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof CPitRVD) {
                            iEszJ2B0a16 = MCUSO.eszJ2B0a(i30);
                            iZzd2 = ((CPitRVD) object2).zzd();
                            iEszJ2B0a17 = MCUSO.eszJ2B0a(iZzd2);
                            iEszJ2B0a15 = iEszJ2B0a16 + iEszJ2B0a17 + iZzd2;
                            iEszJ2B0a18 = i21 + iEszJ2B0a15;
                            i11 = i12;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        } else {
                            iEszJ2B0a14 = MCUSO.eszJ2B0a(i30);
                            iAXYSYCVY2 = MCUSO.wtGiK9b((String) object2);
                            iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                            iEszJ2B0a18 = i21 + iEszJ2B0a15;
                            i11 = i12;
                            i14 += 3;
                            i12 = i11;
                            i13 = 1048575;
                        }
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 60:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a15 = AM305.uTIfLNK0(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i14));
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 61:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        CPitRVD cPitRVD2 = (CPitRVD) unsafe.getObject(obj, j10);
                        iEszJ2B0a16 = MCUSO.eszJ2B0a(i17 << 3);
                        iZzd2 = cPitRVD2.zzd();
                        iEszJ2B0a17 = MCUSO.eszJ2B0a(iZzd2);
                        iEszJ2B0a15 = iEszJ2B0a16 + iEszJ2B0a17 + iZzd2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 62:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        int iJdF33N = jdF33N(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.eszJ2B0a(iJdF33N);
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 63:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        long jJdF33N2 = jdF33N(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.aXYSYCVY(jJdF33N2);
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 64:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a13 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a13 + 4;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 65:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a12 = MCUSO.eszJ2B0a(i17 << 3);
                        iEszJ2B0a15 = iEszJ2B0a12 + 8;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 66:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        int iJdF33N2 = jdF33N(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.eszJ2B0a((iJdF33N2 >> 31) ^ (iJdF33N2 + iJdF33N2));
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 67:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        long jCeTXybVl3 = ceTXybVl(obj, j10);
                        iEszJ2B0a14 = MCUSO.eszJ2B0a(i17 << 3);
                        iAXYSYCVY2 = MCUSO.aXYSYCVY((jCeTXybVl3 >> 63) ^ (jCeTXybVl3 + jCeTXybVl3));
                        iEszJ2B0a15 = iEszJ2B0a14 + iAXYSYCVY2;
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                case 68:
                    if (ncz6mJ.bsO5Vo(obj, i17, i14)) {
                        iEszJ2B0a15 = MCUSO.mK94T(i17, (FgkUs1) unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i14));
                        iEszJ2B0a18 = i21 + iEszJ2B0a15;
                        i11 = i12;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    } else {
                        i11 = i12;
                        iEszJ2B0a18 = i21;
                        i14 += 3;
                        i12 = i11;
                        i13 = 1048575;
                    }
                    break;
                default:
                    i11 = i12;
                    iEszJ2B0a18 = i21;
                    i14 += 3;
                    i12 = i11;
                    i13 = 1048575;
                    break;
            }
        }
        int iEszJ2B0a19 = iEszJ2B0a18 + ((MkXy0K3) obj).zzc.eszJ2B0a();
        if (!ncz6mJ.osx7Pl0E) {
            return iEszJ2B0a19;
        }
        HUx1xD hUx1xD = ((XaeRKn) obj).zzb;
        int iDUI84 = hUx1xD.eszJ2B0a.dUI84();
        int iEszJ2B0a20 = 0;
        for (int i31 = 0; i31 < iDUI84; i31++) {
            Map.Entry entryQLLw0g = hUx1xD.eszJ2B0a.qLLw0g(i31);
            iEszJ2B0a20 += HUx1xD.eszJ2B0a((FtzTzIH2) ((Mxizm49z) entryQLLw0g).eszJ2B0a(), entryQLLw0g.getValue());
        }
        for (Map.Entry entry2 : hUx1xD.eszJ2B0a.oZ7qYn()) {
            iEszJ2B0a20 += HUx1xD.eszJ2B0a((FtzTzIH2) entry2.getKey(), entry2.getValue());
        }
        return iEszJ2B0a19 + iEszJ2B0a20;
    }

    public final boolean bsO5Vo(Object obj, int i10, int i11) {
        return NkLCk.oZ7qYn(obj, (long) (gA0EO(i11) & 1048575)) == i10;
    }

    public final Sk4GIh d3penA(int i10) {
        int i11 = i10 / 3;
        return (Sk4GIh) this.aXYSYCVY[i11 + i11 + 1];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final boolean dUI84(Object obj, Object obj2) {
        boolean zIvfTYNl;
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            int iEgsKh = egsKh(i10);
            long j10 = iEgsKh & 1048575;
            switch (z3luKc(iEgsKh)) {
                case 0:
                    if (!rJCQt16(obj, obj2, i10) || Double.doubleToLongBits(NkLCk.osx7Pl0E(obj, j10)) != Double.doubleToLongBits(NkLCk.osx7Pl0E(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!rJCQt16(obj, obj2, i10) || Float.floatToIntBits(NkLCk.dUI84(obj, j10)) != Float.floatToIntBits(NkLCk.dUI84(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.rjljd6i(obj, j10) != NkLCk.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.rjljd6i(obj, j10) != NkLCk.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.rjljd6i(obj, j10) != NkLCk.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.nyeBEo(obj, j10) != NkLCk.nyeBEo(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!rJCQt16(obj, obj2, i10) || !AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!rJCQt16(obj, obj2, i10) || !AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!rJCQt16(obj, obj2, i10) || !AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.rjljd6i(obj, j10) != NkLCk.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.oZ7qYn(obj, j10) != NkLCk.oZ7qYn(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!rJCQt16(obj, obj2, i10) || NkLCk.rjljd6i(obj, j10) != NkLCk.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!rJCQt16(obj, obj2, i10) || !AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zIvfTYNl = AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10));
                    break;
                case 50:
                    zIvfTYNl = AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jGA0EO = gA0EO(i10) & 1048575;
                    if (NkLCk.oZ7qYn(obj, jGA0EO) != NkLCk.oZ7qYn(obj2, jGA0EO) || !AM305.ivfTYNl(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zIvfTYNl) {
                return false;
            }
        }
        if (!((MkXy0K3) obj).zzc.equals(((MkXy0K3) obj2).zzc)) {
            return false;
        }
        if (this.osx7Pl0E) {
            return ((XaeRKn) obj).zzb.equals(((XaeRKn) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:463:0x0c04 A[PHI: r2 r5 r7 r14 r18
  0x0c04: PHI (r2v158 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu) = 
  (r2v133 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v134 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v159 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
 binds: [B:510:0x0d78, B:496:0x0d36, B:462:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0c04: PHI (r5v139 byte[]) = (r5v121 byte[]), (r5v122 byte[]), (r5v140 byte[]) binds: [B:510:0x0d78, B:496:0x0d36, B:462:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0c04: PHI (r7v145 int) = (r7v128 int), (r7v129 int), (r7v146 int) binds: [B:510:0x0d78, B:496:0x0d36, B:462:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0c04: PHI (r14v82 int) = (r14v72 int), (r14v73 int), (r14v83 int) binds: [B:510:0x0d78, B:496:0x0d36, B:462:0x0c03] A[DONT_GENERATE, DONT_INLINE]
  0x0c04: PHI (r18v93 int) = (r18v73 int), (r18v74 int), (r14v48 int) binds: [B:510:0x0d78, B:496:0x0d36, B:462:0x0c03] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:534:0x0e58 A[PHI: r2 r5 r7 r13 r14 r18
  0x0e58: PHI (r2v157 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu) = 
  (r2v127 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v128 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v129 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v130 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v131 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v132 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v145 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
  (r2v158 com.google.android.gms.internal.mlkit_vision_barcode_bundled.B7egvu)
 binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]
  0x0e58: PHI (r5v138 byte[]) = 
  (r5v115 byte[])
  (r5v116 byte[])
  (r5v117 byte[])
  (r5v118 byte[])
  (r5v119 byte[])
  (r5v120 byte[])
  (r5v128 byte[])
  (r5v139 byte[])
 binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]
  0x0e58: PHI (r7v144 int) = (r7v122 int), (r7v123 int), (r7v124 int), (r7v125 int), (r7v126 int), (r7v127 int), (r7v133 int), (r7v145 int) binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]
  0x0e58: PHI (r13v96 int) = (r13v77 int), (r13v78 int), (r13v79 int), (r13v80 int), (r13v81 int), (r13v82 int), (r13v90 int), (r13v97 int) binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]
  0x0e58: PHI (r14v81 int) = (r14v66 int), (r14v67 int), (r14v68 int), (r14v69 int), (r14v70 int), (r14v71 int), (r14v76 int), (r14v82 int) binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]
  0x0e58: PHI (r18v92 int) = (r18v67 int), (r18v68 int), (r18v69 int), (r18v70 int), (r18v71 int), (r18v72 int), (r18v82 int), (r18v93 int) binds: [B:532:0x0e41, B:529:0x0e1e, B:526:0x0dff, B:523:0x0de0, B:520:0x0dc1, B:517:0x0da1, B:477:0x0c8b, B:463:0x0c04] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:539:0x0e82 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:543:0x0e91  */
    /* JADX WARN: Code duplicated, block: B:545:0x0e9b  */
    /* JADX WARN: Code duplicated, block: B:547:0x0ea7  */
    /* JADX WARN: Code duplicated, block: B:549:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:550:0x0ed0  */
    /* JADX WARN: Code duplicated, block: B:637:0x0b6d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x0e5b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0b88 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0e76 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final int eImdmIyv(Object obj, byte[] bArr, int i10, int i11, int i12, B7egvu b7egvu) {
        Unsafe unsafe;
        Object obj2;
        int i13;
        int i14;
        int iFk0tr;
        Unsafe unsafe2;
        B7egvu b7egvu2;
        int i15;
        int i16;
        int i17;
        int iRjljd6i;
        IvVqPzQ ivVqPzQ;
        NrgHOGN nrgHOGN;
        CadWAic cadWAicAXYSYCVY;
        Unsafe unsafe3;
        B7egvu b7egvu3;
        int i18;
        int i19;
        int i20;
        int i21;
        byte[] bArr2;
        int iUTIfLNK0;
        int i22;
        int iZPJpxWz;
        Unsafe unsafe4;
        Object obj3;
        B7egvu b7egvu4;
        byte[] bArr3;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr4;
        B7egvu b7egvu5;
        int iZPJpxWz2;
        int i28;
        int i29;
        byte[] bArr5;
        int i30;
        byte[] bArr6;
        int i31;
        int i32;
        B7egvu b7egvu6;
        int iZPJpxWz3;
        int iDUI84;
        int i33;
        int i34;
        int i35;
        B7egvu b7egvu7;
        int iZPJpxWz4;
        B7egvu b7egvu8;
        int i36;
        int i37;
        int i38;
        int i39;
        int iDUI85;
        int i40;
        int i41;
        int i42;
        int iZPJpxWz5;
        int i43;
        int i44;
        int iUTIfLNK1;
        B7egvu b7egvu9;
        char c10;
        int i45;
        int i46;
        int iZPJpxWz6;
        this = this;
        Object obj4 = obj;
        byte[] bArr7 = bArr;
        i11 = i11;
        B7egvu b7egvu10 = b7egvu;
        zPJpxWz(obj4);
        Unsafe unsafe5 = uTIfLNK0;
        int i47 = 0;
        int i48 = -1;
        int iYxejkub = i10;
        int i49 = 0;
        int i50 = 0;
        int i51 = 0;
        int i52 = -1;
        int i53 = 1048575;
        while (true) {
            int i54 = 1;
            int i55 = 2;
            while (true) {
                if (iYxejkub < i11) {
                    int iQLLw0g = iYxejkub + 1;
                    int i56 = bArr7[iYxejkub];
                    if (i56 < 0) {
                        iQLLw0g = Db8eU7XV.qLLw0g(i56, bArr7, iQLLw0g, b7egvu10);
                        i56 = b7egvu10.eszJ2B0a;
                    }
                    i51 = i56;
                    int i57 = (i51 == true ? 1 : 0) >>> 3;
                    if (i57 > i52) {
                        int i58 = i49 / 3;
                        if (i57 < this.eLbhX59K || i57 > this.zDWsfFRp) {
                            iFk0tr = i48;
                        } else {
                            iFk0tr = this.fk0tr(i57, i58);
                        }
                    } else if (i57 < this.eLbhX59K || i57 > this.zDWsfFRp) {
                        iFk0tr = i48;
                    } else {
                        iFk0tr = this.fk0tr(i57, i47);
                    }
                    if (iFk0tr == i48) {
                        unsafe2 = unsafe5;
                        obj2 = obj4;
                        b7egvu2 = b7egvu10;
                        i15 = iQLLw0g;
                        i49 = i47;
                        i16 = i49;
                        i48 = i48;
                        i13 = i51 == true ? 1 : 0;
                        i17 = 1048575;
                    } else {
                        int i59 = (i51 == true ? 1 : 0) & 7;
                        i48 = i48;
                        int[] iArr = this.eszJ2B0a;
                        int i60 = iArr[iFk0tr + 1];
                        int iZ3luKc = z3luKc(i60);
                        long j10 = i60 & 1048575;
                        if (iZ3luKc <= 17) {
                            int i61 = iArr[iFk0tr + 2];
                            int i62 = i54 << (i61 >>> 20);
                            int i63 = i61 & 1048575;
                            int i64 = iQLLw0g;
                            i17 = 1048575;
                            if (i63 != i53) {
                                if (i53 != 1048575) {
                                    unsafe5.putInt(obj4, i53, i50);
                                }
                                i50 = i63 == 1048575 ? 0 : unsafe5.getInt(obj4, i63);
                                i53 = i63;
                            }
                            switch (iZ3luKc) {
                                case 0:
                                    Object obj5 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj5;
                                    i17 = 1048575;
                                    i52 = i57;
                                    b7egvu3 = b7egvu;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i18 = i50;
                                    i19 = i53;
                                    if (i59 == i54) {
                                        i50 = i18 | i62;
                                        NkLCk.oyaOvpOs(obj4, j10, Double.longBitsToDouble(Db8eU7XV.rJCQt16(bArr, i20)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        bArr7 = bArr;
                                        iYxejkub = i20 + 8;
                                        b7egvu10 = b7egvu3;
                                        i52 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i47 = 0;
                                    }
                                    unsafe2 = unsafe3;
                                    i15 = i20;
                                    b7egvu2 = b7egvu3;
                                    i57 = i52;
                                    i49 = i49;
                                    i53 = i19;
                                    i50 = i18;
                                    i16 = 0;
                                    obj2 = obj4;
                                    i13 = i51;
                                    if (i13 == i12 || i12 == 0) {
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ2 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs1 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i65 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn = (XaeRKn) obj2;
                                                    xaeRKn.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    } else {
                                        i11 = i11;
                                        iYxejkub = i15;
                                        unsafe = unsafe2;
                                        i14 = i17;
                                    }
                                    break;
                                case 1:
                                    Object obj6 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj6;
                                    i17 = 1048575;
                                    i52 = i57;
                                    b7egvu3 = b7egvu;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i18 = i50;
                                    i19 = i53;
                                    if (i59 == 5) {
                                        i50 = i18 | i62;
                                        NkLCk.n84TFkA9(obj4, j10, Float.intBitsToFloat(Db8eU7XV.eLbhX59K(bArr, i20)));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i11 = i11;
                                        bArr7 = bArr;
                                        i52 = i52;
                                        i49 = i49;
                                        i48 = i48;
                                        i53 = i19;
                                        i54 = 1;
                                        i55 = 2;
                                        i47 = 0;
                                        iYxejkub = i20 + 4;
                                        b7egvu10 = b7egvu3;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ3 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy2 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs2 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i66 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs2, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn2 = (XaeRKn) obj2;
                                                    xaeRKn2.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn2, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i52 = i57;
                                    b7egvu3 = b7egvu;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i21 = 0;
                                    bArr2 = bArr;
                                    i18 = i50;
                                    i19 = i53;
                                    if (i59 == 0) {
                                        i50 = i18 | i62;
                                        iUTIfLNK0 = Db8eU7XV.uTIfLNK0(bArr2, i20, b7egvu3);
                                        unsafe5.putLong(obj4, j10, b7egvu3.aXYSYCVY);
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        int i67 = i49;
                                        i47 = i21;
                                        iYxejkub = iUTIfLNK0;
                                        i49 = i67;
                                        bArr7 = bArr2;
                                        b7egvu10 = b7egvu3;
                                        i52 = i52;
                                        i53 = i19;
                                    }
                                    Object obj7 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj7;
                                    unsafe2 = unsafe3;
                                    i15 = i20;
                                    b7egvu2 = b7egvu3;
                                    i57 = i52;
                                    i49 = i49;
                                    i53 = i19;
                                    i50 = i18;
                                    i16 = 0;
                                    obj2 = obj4;
                                    i13 = i51;
                                    if (i13 == i12) {
                                    }
                                    if (this.osx7Pl0E) {
                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                        IvVqPzQ ivVqPzQ4 = IvVqPzQ.aXYSYCVY;
                                        JyjRhy jyjRhy3 = JyjRhy.eLbhX59K;
                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                            FgkUs1 fgkUs3 = this.ivfTYNl;
                                            nrgHOGN = this.zPJpxWz;
                                            int i68 = Db8eU7XV.eszJ2B0a;
                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs3, i57);
                                            if (cadWAicAXYSYCVY == null) {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                            } else {
                                                XaeRKn xaeRKn3 = (XaeRKn) obj2;
                                                xaeRKn3.egsKh();
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn3, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                    } else {
                                        i11 = i11;
                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                    }
                                    iYxejkub = iRjljd6i;
                                    bArr7 = bArr;
                                    b7egvu10 = b7egvu;
                                    obj4 = obj2;
                                    i52 = i57;
                                    i48 = i48;
                                    i54 = 1;
                                    i55 = 2;
                                    i51 = i13 == true ? 1 : 0;
                                    unsafe5 = unsafe2;
                                    i47 = i16;
                                    break;
                                case 4:
                                case 11:
                                    i52 = i57;
                                    b7egvu3 = b7egvu;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i22 = 0;
                                    i18 = i50;
                                    i19 = i53;
                                    if (i59 == 0) {
                                        i50 = i18 | i62;
                                        iZPJpxWz = Db8eU7XV.zPJpxWz(bArr, i20, b7egvu3);
                                        unsafe5.putInt(obj4, j10, b7egvu3.eszJ2B0a);
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu3;
                                        i52 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i54 = 1;
                                        i55 = 2;
                                        i47 = i22;
                                        iYxejkub = iZPJpxWz;
                                    } else {
                                        Object obj8 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj8;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ5 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy4 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs4 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i69 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs4, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn4 = (XaeRKn) obj2;
                                                    xaeRKn4.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn4, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i17 = 1048575;
                                    i52 = i57;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i21 = 0;
                                    Object obj9 = obj4;
                                    i18 = i50;
                                    i19 = i53;
                                    unsafe4 = unsafe5;
                                    if (i59 == i54) {
                                        iUTIfLNK0 = i20 + 8;
                                        i50 = i18 | i62;
                                        b7egvu3 = b7egvu;
                                        obj4 = obj9;
                                        bArr2 = bArr;
                                        unsafe5 = unsafe4;
                                        unsafe5.putLong(obj4, j10, Db8eU7XV.rJCQt16(bArr, i20));
                                        int i610 = i49;
                                        i47 = i21;
                                        iYxejkub = iUTIfLNK0;
                                        i49 = i610;
                                        bArr7 = bArr2;
                                        b7egvu10 = b7egvu3;
                                        i52 = i52;
                                        i53 = i19;
                                    } else {
                                        b7egvu3 = b7egvu;
                                        obj4 = obj9;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ6 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy5 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs5 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i611 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs5, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn5 = (XaeRKn) obj2;
                                                    xaeRKn5.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn5, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i52 = i57;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    obj3 = obj4;
                                    i18 = i50;
                                    i19 = i53;
                                    b7egvu4 = b7egvu;
                                    unsafe4 = unsafe5;
                                    if (i59 == 5) {
                                        i50 = i18 | i62;
                                        unsafe4.putInt(obj3, j10, Db8eU7XV.eLbhX59K(bArr, i20));
                                        i11 = i11;
                                        bArr7 = bArr;
                                        unsafe5 = unsafe4;
                                        i49 = i49;
                                        i48 = i48;
                                        i53 = i19;
                                        i55 = 2;
                                        i47 = 0;
                                        iYxejkub = i20 + 4;
                                        b7egvu10 = b7egvu4;
                                        obj4 = obj3;
                                        i52 = i52;
                                    } else {
                                        b7egvu3 = b7egvu4;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ7 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy6 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs6 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i612 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs6, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn6 = (XaeRKn) obj2;
                                                    xaeRKn6.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn6, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 7:
                                    i52 = i57;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    i22 = 0;
                                    obj3 = obj4;
                                    i18 = i50;
                                    i19 = i53;
                                    b7egvu4 = b7egvu;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i59 == 0) {
                                        i50 = i18 | i62;
                                        iZPJpxWz = Db8eU7XV.uTIfLNK0(bArr3, i20, b7egvu4);
                                        NkLCk.jAM6dcNA(obj3, j10, b7egvu4.aXYSYCVY != 0 ? i54 : 0);
                                        bArr7 = bArr3;
                                        b7egvu10 = b7egvu4;
                                        obj4 = obj3;
                                        i52 = i52;
                                        unsafe5 = unsafe4;
                                        i49 = i49;
                                        i53 = i19;
                                        i55 = 2;
                                        i47 = i22;
                                        iYxejkub = iZPJpxWz;
                                    } else {
                                        b7egvu3 = b7egvu4;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ8 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy7 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs7 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i613 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs7, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn7 = (XaeRKn) obj2;
                                                    xaeRKn7.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn7, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 8:
                                    i52 = i57;
                                    i49 = iFk0tr;
                                    i20 = i64;
                                    obj3 = obj4;
                                    b7egvu4 = b7egvu;
                                    i18 = i50;
                                    i19 = i53;
                                    unsafe4 = unsafe5;
                                    bArr3 = bArr;
                                    if (i59 == i55) {
                                        if ((i60 & 536870912) != 0) {
                                            iZPJpxWz = Db8eU7XV.zPJpxWz(bArr3, i20, b7egvu4);
                                            int i70 = b7egvu4.eszJ2B0a;
                                            if (i70 < 0) {
                                                throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i71 = i18 | i62;
                                            if (i70 == 0) {
                                                b7egvu4.eLbhX59K = "";
                                                i24 = i71;
                                                i22 = 0;
                                            } else {
                                                int length = bArr3.length;
                                                XlD7V xlD7V = SSStvurU.eszJ2B0a;
                                                if ((iZPJpxWz | i70 | ((length - iZPJpxWz) - i70)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZPJpxWz), Integer.valueOf(i70)));
                                                }
                                                int i72 = iZPJpxWz + i70;
                                                char[] cArr = new char[i70];
                                                int i73 = 0;
                                                while (true) {
                                                    i23 = iZPJpxWz;
                                                    if (iZPJpxWz < i72) {
                                                        byte b10 = bArr3[i23];
                                                        if (Acgsei.zDWsfFRp(b10)) {
                                                            cArr[i73] = (char) b10;
                                                            iZPJpxWz = i23 + 1;
                                                            i73++;
                                                        }
                                                    }
                                                }
                                                while (true) {
                                                    int i74 = i23;
                                                    while (true) {
                                                        if (i74 < i72) {
                                                            int i75 = i74;
                                                            i74 = i75 + 1;
                                                            i71 = i71;
                                                            byte b11 = bArr3[i75];
                                                            if (Acgsei.zDWsfFRp(b11)) {
                                                                int i76 = i73 + 1;
                                                                cArr[i73] = (char) b11;
                                                                while (true) {
                                                                    i73 = i76;
                                                                    if (i74 < i72) {
                                                                        byte b12 = bArr3[i74];
                                                                        if (Acgsei.zDWsfFRp(b12)) {
                                                                            i74++;
                                                                            i76 = i73 + 1;
                                                                            cArr[i73] = (char) b12;
                                                                        }
                                                                    }
                                                                }
                                                                i71 = i71;
                                                            } else if (b11 >= -32) {
                                                                if (b11 >= -16) {
                                                                    i25 = i72;
                                                                    if (i74 >= i25 - 2) {
                                                                        throw new MHwrO("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    char[] cArr2 = cArr;
                                                                    int i77 = i73;
                                                                    Acgsei.eszJ2B0a(b11, bArr3[i74], bArr3[i75 + 2], bArr3[i75 + 3], cArr2, i77);
                                                                    i73 = i77 + 2;
                                                                    cArr = cArr2;
                                                                    i74 = i75 + 4;
                                                                } else {
                                                                    if (i74 >= i72 - 1) {
                                                                        throw new MHwrO("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    i25 = i72;
                                                                    Acgsei.aXYSYCVY(b11, bArr3[i74], bArr3[i75 + 2], cArr, i73);
                                                                    i73++;
                                                                    i74 = i75 + 3;
                                                                }
                                                                i72 = i25;
                                                            } else {
                                                                if (i74 >= i72) {
                                                                    throw new MHwrO("Protocol message had invalid UTF-8.");
                                                                }
                                                                i23 = i75 + 2;
                                                                Acgsei.eLbhX59K(b11, bArr3[i74], cArr, i73);
                                                                i71 = i71;
                                                                i73++;
                                                            }
                                                        } else {
                                                            i24 = i71;
                                                            i22 = 0;
                                                            b7egvu4.eLbhX59K = new String(cArr, 0, i73);
                                                            iZPJpxWz = i72;
                                                        }
                                                    }
                                                }
                                            }
                                            i50 = i24;
                                        } else {
                                            i22 = 0;
                                            iZPJpxWz = Db8eU7XV.oZ7qYn(bArr3, i20, b7egvu4);
                                            i50 = i18 | i62;
                                        }
                                        unsafe4.putObject(obj3, j10, b7egvu4.eLbhX59K);
                                        bArr7 = bArr3;
                                        b7egvu10 = b7egvu4;
                                        obj4 = obj3;
                                        i52 = i52;
                                        unsafe5 = unsafe4;
                                        i49 = i49;
                                        i53 = i19;
                                        i55 = 2;
                                        i47 = i22;
                                        iYxejkub = iZPJpxWz;
                                    } else {
                                        b7egvu3 = b7egvu4;
                                        obj4 = obj3;
                                        unsafe3 = unsafe4;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ9 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy8 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs8 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i614 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs8, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn8 = (XaeRKn) obj2;
                                                    xaeRKn8.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn8, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 9:
                                    Object obj10 = obj4;
                                    Unsafe unsafe6 = unsafe5;
                                    i49 = iFk0tr;
                                    i18 = i50;
                                    i19 = i53;
                                    int i78 = i55;
                                    i52 = i57;
                                    if (i59 == i78) {
                                        Object objSgXstV = this.sgXstV(obj10, i49);
                                        SUkpKn2 sUkpKn2F4bPf = this.f4bPf(i49);
                                        i51 = i51 == true ? 1 : 0;
                                        b7egvu10 = b7egvu;
                                        iYxejkub = Db8eU7XV.yxejkub(objSgXstV, sUkpKn2F4bPf, bArr, i64, i11, b7egvu10);
                                        this.yxejkub(obj10, i49, objSgXstV);
                                        bArr7 = bArr;
                                        obj4 = obj10;
                                        i52 = i52;
                                        i55 = i78;
                                        unsafe5 = unsafe6;
                                        i53 = i19;
                                        i50 = i18 | i62;
                                        i49 = i49;
                                        i47 = 0;
                                    } else {
                                        i51 = i51 == true ? 1 : 0;
                                        i20 = i64;
                                        b7egvu3 = b7egvu;
                                        obj4 = obj10;
                                        unsafe3 = unsafe6;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ10 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy9 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs9 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i615 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs9, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn9 = (XaeRKn) obj2;
                                                    xaeRKn9.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn9, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 10:
                                    Object obj11 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj11;
                                    i49 = iFk0tr;
                                    i26 = i51 == true ? 1 : 0;
                                    i52 = i57;
                                    i27 = i64;
                                    b7egvu10 = b7egvu;
                                    i18 = i50;
                                    i19 = i53;
                                    int i79 = i55;
                                    if (i59 == i79) {
                                        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(bArr, i27, b7egvu10);
                                        unsafe3.putObject(obj4, j10, b7egvu10.eLbhX59K);
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i51 = i26 == true ? 1 : 0;
                                        bArr7 = bArr;
                                        i55 = i79;
                                        i53 = i19;
                                        iYxejkub = iEszJ2B0a;
                                        b7egvu10 = b7egvu10;
                                        i50 = i18 | i62;
                                        i52 = i52;
                                        i49 = i49;
                                        i47 = 0;
                                    } else {
                                        i51 = i26;
                                        i20 = i27;
                                        b7egvu3 = b7egvu10;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ11 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy10 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs10 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i616 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs10, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn10 = (XaeRKn) obj2;
                                                    xaeRKn10.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn10, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 12:
                                    Object obj12 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj12;
                                    bArr7 = bArr;
                                    i49 = iFk0tr;
                                    i26 = i51 == true ? 1 : 0;
                                    i52 = i57;
                                    i27 = i64;
                                    b7egvu10 = b7egvu;
                                    if (i59 == 0) {
                                        int iZPJpxWz7 = Db8eU7XV.zPJpxWz(bArr7, i27, b7egvu10);
                                        int i80 = b7egvu10.eszJ2B0a;
                                        iYxejkub = iZPJpxWz7;
                                        Sk4GIh sk4GIhD3penA = this.d3penA(i49);
                                        if ((i60 & Integer.MIN_VALUE) == 0 || sk4GIhD3penA == null || sk4GIhD3penA.osx7Pl0E(i80)) {
                                            int i81 = i53;
                                            i50 |= i62;
                                            unsafe3.putInt(obj4, j10, i80);
                                            unsafe5 = unsafe3;
                                            i53 = i81;
                                        } else {
                                            mK94T(obj4).zPJpxWz(i26 == true ? 1 : 0, Long.valueOf(i80));
                                            unsafe5 = unsafe3;
                                            i53 = i53;
                                            i50 = i50;
                                        }
                                        i47 = 0;
                                        i51 = i26 == true ? 1 : 0;
                                    } else {
                                        i18 = i50;
                                        i19 = i53;
                                        i51 = i26;
                                        i20 = i27;
                                        b7egvu3 = b7egvu10;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ12 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy11 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs11 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i617 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs11, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn11 = (XaeRKn) obj2;
                                                    xaeRKn11.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn11, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 15:
                                    Object obj13 = obj4;
                                    unsafe3 = unsafe5;
                                    obj4 = obj13;
                                    bArr4 = bArr;
                                    i49 = iFk0tr;
                                    i52 = i57;
                                    b7egvu5 = b7egvu;
                                    if (i59 == 0) {
                                        i50 |= i62;
                                        iZPJpxWz2 = Db8eU7XV.zPJpxWz(bArr4, i64, b7egvu5);
                                        unsafe3.putInt(obj4, j10, ZIAa4n.eszJ2B0a(b7egvu5.eszJ2B0a));
                                        obj4 = obj4;
                                        unsafe5 = unsafe3;
                                        i51 = i51 == true ? 1 : 0;
                                        bArr7 = bArr4;
                                        b7egvu10 = b7egvu5;
                                        iYxejkub = iZPJpxWz2;
                                        i52 = i52;
                                        i49 = i49;
                                        i48 = i48;
                                        i47 = 0;
                                    } else {
                                        i17 = 1048575;
                                        i51 = i51 == true ? 1 : 0;
                                        b7egvu3 = b7egvu5;
                                        i18 = i50;
                                        i19 = i53;
                                        i20 = i64;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ13 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy12 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs12 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i618 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs12, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn12 = (XaeRKn) obj2;
                                                    xaeRKn12.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn12, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                case 16:
                                    bArr4 = bArr;
                                    i49 = iFk0tr;
                                    i52 = i57;
                                    b7egvu5 = b7egvu;
                                    if (i59 == 0) {
                                        i50 |= i62;
                                        iZPJpxWz2 = Db8eU7XV.uTIfLNK0(bArr4, i64, b7egvu5);
                                        unsafe5.putLong(obj4, j10, ZIAa4n.aXYSYCVY(b7egvu5.aXYSYCVY));
                                        obj4 = obj4;
                                        unsafe5 = unsafe5;
                                        bArr7 = bArr4;
                                        b7egvu10 = b7egvu5;
                                        iYxejkub = iZPJpxWz2;
                                        i52 = i52;
                                        i49 = i49;
                                        i48 = i48;
                                        i47 = 0;
                                    } else {
                                        Object obj14 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj14;
                                        i20 = i64;
                                        b7egvu3 = b7egvu5;
                                        i18 = i50;
                                        i19 = i53;
                                        i17 = 1048575;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ14 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy13 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs13 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i619 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs13, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn13 = (XaeRKn) obj2;
                                                    xaeRKn13.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn13, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                                default:
                                    if (i59 == 3) {
                                        i50 |= i62;
                                        Object objSgXstV2 = this.sgXstV(obj4, iFk0tr);
                                        int i82 = iFk0tr;
                                        int iUYRSwDm = Db8eU7XV.uYRSwDm(objSgXstV2, this.f4bPf(iFk0tr), bArr, i64, i11, (i57 << 3) | 4, b7egvu);
                                        this.yxejkub(obj4, i82, objSgXstV2);
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        i52 = i57;
                                        i49 = i82;
                                        i48 = i48;
                                        i47 = 0;
                                        iYxejkub = iUYRSwDm;
                                        i11 = i11;
                                    } else {
                                        i49 = iFk0tr;
                                        i52 = i57;
                                        Object obj15 = obj4;
                                        unsafe3 = unsafe5;
                                        obj4 = obj15;
                                        b7egvu3 = b7egvu;
                                        i18 = i50;
                                        i19 = i53;
                                        i17 = 1048575;
                                        i20 = i64;
                                        unsafe2 = unsafe3;
                                        i15 = i20;
                                        b7egvu2 = b7egvu3;
                                        i57 = i52;
                                        i49 = i49;
                                        i53 = i19;
                                        i50 = i18;
                                        i16 = 0;
                                        obj2 = obj4;
                                        i13 = i51;
                                        if (i13 == i12) {
                                        }
                                        if (this.osx7Pl0E) {
                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                            IvVqPzQ ivVqPzQ15 = IvVqPzQ.aXYSYCVY;
                                            JyjRhy jyjRhy14 = JyjRhy.eLbhX59K;
                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                FgkUs1 fgkUs14 = this.ivfTYNl;
                                                nrgHOGN = this.zPJpxWz;
                                                int i6110 = Db8eU7XV.eszJ2B0a;
                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs14, i57);
                                                if (cadWAicAXYSYCVY == null) {
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                } else {
                                                    XaeRKn xaeRKn14 = (XaeRKn) obj2;
                                                    xaeRKn14.egsKh();
                                                    i11 = i11;
                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn14, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                }
                                            } else {
                                                i11 = i11;
                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                            }
                                        } else {
                                            i11 = i11;
                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                        }
                                        iYxejkub = iRjljd6i;
                                        bArr7 = bArr;
                                        b7egvu10 = b7egvu;
                                        obj4 = obj2;
                                        i52 = i57;
                                        i48 = i48;
                                        i54 = 1;
                                        i55 = 2;
                                        i51 = i13 == true ? 1 : 0;
                                        unsafe5 = unsafe2;
                                        i47 = i16;
                                    }
                                    break;
                            }
                        } else {
                            Object obj16 = obj4;
                            Unsafe unsafe7 = unsafe5;
                            int i83 = iQLLw0g;
                            i57 = i57;
                            i16 = 0;
                            i17 = 1048575;
                            int i84 = iFk0tr;
                            if (iZ3luKc != 27) {
                                obj2 = obj16;
                                unsafe2 = unsafe7;
                                if (iZ3luKc <= 49) {
                                    long j11 = i60;
                                    Unsafe unsafe8 = uTIfLNK0;
                                    QeEV5ji qeEV5jiRtsRj = (QeEV5ji) unsafe8.getObject(obj2, j10);
                                    if (!qeEV5jiRtsRj.eszJ2B0a()) {
                                        int size = qeEV5jiRtsRj.size();
                                        qeEV5jiRtsRj = qeEV5jiRtsRj.rtsRj(size != 0 ? size + size : 10);
                                        unsafe8.putObject(obj2, j10, qeEV5jiRtsRj);
                                    }
                                    QeEV5ji qeEV5ji = qeEV5jiRtsRj;
                                    switch (iZ3luKc) {
                                        case 18:
                                        case 35:
                                            i53 = i53;
                                            i30 = i83;
                                            bArr6 = bArr;
                                            i31 = i11;
                                            i50 = i50;
                                            i32 = i51 == true ? 1 : 0;
                                            i57 = i57;
                                            b7egvu6 = b7egvu;
                                            if (i59 == 2) {
                                                int i85 = Db8eU7XV.eszJ2B0a;
                                                android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                iZPJpxWz3 = Db8eU7XV.zPJpxWz(bArr6, i30, b7egvu6);
                                                int i86 = b7egvu6.eszJ2B0a + iZPJpxWz3;
                                                if (iZPJpxWz3 < i86) {
                                                    Double.longBitsToDouble(Db8eU7XV.rJCQt16(bArr6, iZPJpxWz3));
                                                    throw null;
                                                }
                                                if (iZPJpxWz3 != i86) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iDUI84 = iZPJpxWz3;
                                                if (iDUI84 != i30) {
                                                    int i87 = i57;
                                                    i51 = i32;
                                                    i52 = i87;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                if (i59 == 1) {
                                                    int i88 = Db8eU7XV.eszJ2B0a;
                                                    android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                    Double.longBitsToDouble(Db8eU7XV.rJCQt16(bArr6, i30));
                                                    throw null;
                                                }
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i89 = i57;
                                                    i51 = i32;
                                                    i52 = i89;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            i53 = i53;
                                            i30 = i83;
                                            bArr6 = bArr;
                                            i31 = i11;
                                            i50 = i50;
                                            i32 = i51 == true ? 1 : 0;
                                            i57 = i57;
                                            b7egvu6 = b7egvu;
                                            if (i59 == 2) {
                                                int i90 = Db8eU7XV.eszJ2B0a;
                                                GJpNs6 gJpNs6 = (GJpNs6) qeEV5ji;
                                                int iZPJpxWz8 = Db8eU7XV.zPJpxWz(bArr6, i30, b7egvu6);
                                                int i91 = b7egvu6.eszJ2B0a + iZPJpxWz8;
                                                while (iZPJpxWz8 < i91) {
                                                    gJpNs6.pIeOLUO0(Float.intBitsToFloat(Db8eU7XV.eLbhX59K(bArr6, iZPJpxWz8)));
                                                    iZPJpxWz8 += 4;
                                                }
                                                if (iZPJpxWz8 != i91) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iDUI84 = iZPJpxWz8;
                                            } else if (i59 == 5) {
                                                iDUI84 = i30 + 4;
                                                int i92 = Db8eU7XV.eszJ2B0a;
                                                GJpNs6 gJpNs7 = (GJpNs6) qeEV5ji;
                                                gJpNs7.pIeOLUO0(Float.intBitsToFloat(Db8eU7XV.eLbhX59K(bArr6, i30)));
                                                while (iDUI84 < i31) {
                                                    int iZPJpxWz9 = Db8eU7XV.zPJpxWz(bArr6, iDUI84, b7egvu6);
                                                    if (i32 == b7egvu6.eszJ2B0a) {
                                                        gJpNs7.pIeOLUO0(Float.intBitsToFloat(Db8eU7XV.eLbhX59K(bArr6, iZPJpxWz9)));
                                                        iDUI84 = iZPJpxWz9 + 4;
                                                    }
                                                }
                                            } else {
                                                iDUI84 = i30;
                                            }
                                            if (iDUI84 != i30) {
                                                int i810 = i57;
                                                i51 = i32;
                                                i52 = i810;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            i53 = i53;
                                            i30 = i83;
                                            bArr6 = bArr;
                                            i31 = i11;
                                            i50 = i50;
                                            i32 = i51 == true ? 1 : 0;
                                            i57 = i57;
                                            b7egvu6 = b7egvu;
                                            if (i59 == 2) {
                                                int i93 = Db8eU7XV.eszJ2B0a;
                                                android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                iZPJpxWz3 = Db8eU7XV.zPJpxWz(bArr6, i30, b7egvu6);
                                                int i94 = b7egvu6.eszJ2B0a + iZPJpxWz3;
                                                if (iZPJpxWz3 < i94) {
                                                    Db8eU7XV.uTIfLNK0(bArr6, iZPJpxWz3, b7egvu6);
                                                    throw null;
                                                }
                                                if (iZPJpxWz3 != i94) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iDUI84 = iZPJpxWz3;
                                                if (iDUI84 != i30) {
                                                    int i811 = i57;
                                                    i51 = i32;
                                                    i52 = i811;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                if (i59 == 0) {
                                                    int i95 = Db8eU7XV.eszJ2B0a;
                                                    android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                    Db8eU7XV.uTIfLNK0(bArr6, i30, b7egvu6);
                                                    long j12 = b7egvu6.aXYSYCVY;
                                                    throw null;
                                                }
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i812 = i57;
                                                    i51 = i32;
                                                    i52 = i812;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i50 = i50;
                                            i34 = i51 == true ? 1 : 0;
                                            i35 = i83;
                                            i57 = i57;
                                            i53 = i53;
                                            b7egvu7 = b7egvu;
                                            if (i59 == 2) {
                                                iDUI84 = Db8eU7XV.dUI84(bArr6, i35, qeEV5ji, b7egvu7);
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                            } else if (i59 == 0) {
                                                int iQ1ORKN = Db8eU7XV.q1ORKN(i34 == true ? 1 : 0, bArr6, i35, i33, qeEV5ji, b7egvu7);
                                                i32 = i34 == true ? 1 : 0;
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                iDUI84 = iQ1ORKN;
                                            } else {
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                iDUI84 = i30;
                                            }
                                            if (iDUI84 != i30) {
                                                int i813 = i57;
                                                i51 = i32;
                                                i52 = i813;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i50 = i50;
                                            i34 = i51 == true ? 1 : 0;
                                            i35 = i83;
                                            i57 = i57;
                                            i53 = i53;
                                            b7egvu7 = b7egvu;
                                            if (i59 == 2) {
                                                int i96 = Db8eU7XV.eszJ2B0a;
                                                android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                iZPJpxWz4 = Db8eU7XV.zPJpxWz(bArr6, i35, b7egvu7);
                                                int i97 = b7egvu7.eszJ2B0a + iZPJpxWz4;
                                                if (iZPJpxWz4 < i97) {
                                                    Db8eU7XV.rJCQt16(bArr6, iZPJpxWz4);
                                                    throw null;
                                                }
                                                if (iZPJpxWz4 != i97) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i35;
                                                i31 = i33;
                                                iDUI84 = iZPJpxWz4;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                if (iDUI84 != i30) {
                                                    int i814 = i57;
                                                    i51 = i32;
                                                    i52 = i814;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                if (i59 == 1) {
                                                    int i98 = Db8eU7XV.eszJ2B0a;
                                                    android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                    Db8eU7XV.rJCQt16(bArr6, i35);
                                                    throw null;
                                                }
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i815 = i57;
                                                    i51 = i32;
                                                    i52 = i815;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i50 = i50;
                                            i34 = i51 == true ? 1 : 0;
                                            i35 = i83;
                                            i57 = i57;
                                            i53 = i53;
                                            b7egvu7 = b7egvu;
                                            if (i59 != 2) {
                                                if (i59 == 5) {
                                                    int i99 = i35 + 4;
                                                    int i100 = Db8eU7XV.eszJ2B0a;
                                                    B7jyquGm b7jyquGm = (B7jyquGm) qeEV5ji;
                                                    b7jyquGm.ivfTYNl(Db8eU7XV.eLbhX59K(bArr6, i35));
                                                    while (i99 < i33) {
                                                        int iZPJpxWz10 = Db8eU7XV.zPJpxWz(bArr6, i99, b7egvu7);
                                                        if (i34 == b7egvu7.eszJ2B0a) {
                                                            b7jyquGm.ivfTYNl(Db8eU7XV.eLbhX59K(bArr6, iZPJpxWz10));
                                                            i99 = iZPJpxWz10 + 4;
                                                        } else {
                                                            i30 = i35;
                                                            i31 = i33;
                                                            iDUI84 = i99;
                                                            b7egvu6 = b7egvu7;
                                                        }
                                                    }
                                                    i30 = i35;
                                                    i31 = i33;
                                                    iDUI84 = i99;
                                                    b7egvu6 = b7egvu7;
                                                }
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i816 = i57;
                                                    i51 = i32;
                                                    i52 = i816;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                int i101 = Db8eU7XV.eszJ2B0a;
                                                B7jyquGm b7jyquGm2 = (B7jyquGm) qeEV5ji;
                                                int iZPJpxWz11 = Db8eU7XV.zPJpxWz(bArr6, i35, b7egvu7);
                                                int i102 = b7egvu7.eszJ2B0a + iZPJpxWz11;
                                                while (iZPJpxWz11 < i102) {
                                                    b7jyquGm2.ivfTYNl(Db8eU7XV.eLbhX59K(bArr6, iZPJpxWz11));
                                                    iZPJpxWz11 += 4;
                                                }
                                                if (iZPJpxWz11 != i102) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i35;
                                                iDUI84 = iZPJpxWz11;
                                                b7egvu6 = b7egvu7;
                                                i31 = i33;
                                            }
                                            i32 = i34;
                                            if (iDUI84 != i30) {
                                                int i817 = i57;
                                                i51 = i32;
                                                i52 = i817;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i50 = i50;
                                            i34 = i51 == true ? 1 : 0;
                                            i35 = i83;
                                            i57 = i57;
                                            i53 = i53;
                                            b7egvu7 = b7egvu;
                                            if (i59 == 2) {
                                                int i103 = Db8eU7XV.eszJ2B0a;
                                                android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                iZPJpxWz4 = Db8eU7XV.zPJpxWz(bArr6, i35, b7egvu7);
                                                int i104 = b7egvu7.eszJ2B0a + iZPJpxWz4;
                                                if (iZPJpxWz4 < i104) {
                                                    Db8eU7XV.uTIfLNK0(bArr6, iZPJpxWz4, b7egvu7);
                                                    throw null;
                                                }
                                                if (iZPJpxWz4 != i104) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i30 = i35;
                                                i31 = i33;
                                                iDUI84 = iZPJpxWz4;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                if (iDUI84 != i30) {
                                                    int i818 = i57;
                                                    i51 = i32;
                                                    i52 = i818;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                if (i59 == 0) {
                                                    int i105 = Db8eU7XV.eszJ2B0a;
                                                    android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                    Db8eU7XV.uTIfLNK0(bArr6, i35, b7egvu7);
                                                    long j13 = b7egvu7.aXYSYCVY;
                                                    throw null;
                                                }
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i819 = i57;
                                                    i51 = i32;
                                                    i52 = i819;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr6 = bArr;
                                            i33 = i11;
                                            i50 = i50;
                                            i34 = i51 == true ? 1 : 0;
                                            i35 = i83;
                                            i53 = i53;
                                            b7egvu7 = b7egvu;
                                            if (i59 == 2) {
                                                if ((j11 & 536870912) == 0) {
                                                    iDUI84 = Db8eU7XV.zPJpxWz(bArr6, i35, b7egvu7);
                                                    int i106 = b7egvu7.eszJ2B0a;
                                                    if (i106 < 0) {
                                                        throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i106 == 0) {
                                                        qeEV5ji.add("");
                                                    } else {
                                                        qeEV5ji.add(new String(bArr6, iDUI84, i106, S104V.eszJ2B0a));
                                                        iDUI84 += i106;
                                                    }
                                                    while (iDUI84 < i33) {
                                                        int iZPJpxWz12 = Db8eU7XV.zPJpxWz(bArr6, iDUI84, b7egvu7);
                                                        if (i34 == b7egvu7.eszJ2B0a) {
                                                            iDUI84 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz12, b7egvu7);
                                                            int i107 = b7egvu7.eszJ2B0a;
                                                            if (i107 < 0) {
                                                                throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i107 == 0) {
                                                                qeEV5ji.add("");
                                                            } else {
                                                                qeEV5ji.add(new String(bArr6, iDUI84, i107, S104V.eszJ2B0a));
                                                                iDUI84 += i107;
                                                            }
                                                        } else {
                                                            i30 = i35;
                                                            i31 = i33;
                                                            i57 = i57;
                                                        }
                                                    }
                                                    i30 = i35;
                                                    i31 = i33;
                                                    i57 = i57;
                                                } else {
                                                    iDUI84 = Db8eU7XV.zPJpxWz(bArr6, i35, b7egvu7);
                                                    int i108 = b7egvu7.eszJ2B0a;
                                                    if (i108 < 0) {
                                                        throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i108 == 0) {
                                                        qeEV5ji.add("");
                                                    } else {
                                                        int i109 = iDUI84 + i108;
                                                        if (!SSStvurU.dUI84(bArr6, iDUI84, i109)) {
                                                            throw new MHwrO("Protocol message had invalid UTF-8.");
                                                        }
                                                        qeEV5ji.add(new String(bArr6, iDUI84, i108, S104V.eszJ2B0a));
                                                        iDUI84 = i109;
                                                    }
                                                    while (iDUI84 < i33) {
                                                        int iZPJpxWz13 = Db8eU7XV.zPJpxWz(bArr6, iDUI84, b7egvu7);
                                                        if (i34 == b7egvu7.eszJ2B0a) {
                                                            iDUI84 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz13, b7egvu7);
                                                            int i110 = b7egvu7.eszJ2B0a;
                                                            if (i110 < 0) {
                                                                throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i110 == 0) {
                                                                qeEV5ji.add("");
                                                            } else {
                                                                int i111 = iDUI84 + i110;
                                                                if (!SSStvurU.dUI84(bArr6, iDUI84, i111)) {
                                                                    throw new MHwrO("Protocol message had invalid UTF-8.");
                                                                }
                                                                qeEV5ji.add(new String(bArr6, iDUI84, i110, S104V.eszJ2B0a));
                                                                iDUI84 = i111;
                                                            }
                                                        } else {
                                                            i30 = i35;
                                                            i31 = i33;
                                                        }
                                                    }
                                                    i30 = i35;
                                                    i31 = i33;
                                                }
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                if (iDUI84 != i30) {
                                                    int i8110 = i57;
                                                    i51 = i32;
                                                    i52 = i8110;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                i57 = i57;
                                                i30 = i35;
                                                i31 = i33;
                                                b7egvu6 = b7egvu7;
                                                i32 = i34;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i8111 = i57;
                                                    i51 = i32;
                                                    i52 = i8111;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 27:
                                            bArr6 = bArr;
                                            b7egvu8 = b7egvu;
                                            i50 = i50;
                                            i53 = i53;
                                            if (i59 == 2) {
                                                this = this;
                                                i84 = i84;
                                                iDUI84 = Db8eU7XV.osx7Pl0E(this.f4bPf(i84), i51 == true ? 1 : 0, bArr6, i83, i11, qeEV5ji, b7egvu8);
                                                bArr6 = bArr6;
                                                i30 = i83;
                                                i32 = i51 == true ? 1 : 0;
                                                i57 = i57;
                                                b7egvu6 = b7egvu8;
                                                i31 = i11;
                                            } else {
                                                i84 = i84;
                                                i30 = i83;
                                                i31 = i11;
                                                i32 = i51 == true ? 1 : 0;
                                                i57 = i57;
                                                b7egvu6 = b7egvu8;
                                                iDUI84 = i30;
                                            }
                                            if (iDUI84 != i30) {
                                                int i8112 = i57;
                                                i51 = i32;
                                                i52 = i8112;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 28:
                                            bArr6 = bArr;
                                            b7egvu8 = b7egvu;
                                            i50 = i50;
                                            i53 = i53;
                                            if (i59 == 2) {
                                                int iZPJpxWz14 = Db8eU7XV.zPJpxWz(bArr6, i83, b7egvu8);
                                                int i112 = b7egvu8.eszJ2B0a;
                                                if (i112 < 0) {
                                                    throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i112 > bArr6.length - iZPJpxWz14) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i112 == 0) {
                                                    qeEV5ji.add(CPitRVD.zzb);
                                                } else {
                                                    qeEV5ji.add(CPitRVD.zzr(bArr6, iZPJpxWz14, i112));
                                                    iZPJpxWz14 += i112;
                                                }
                                                while (iZPJpxWz14 < i11) {
                                                    int iZPJpxWz15 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz14, b7egvu8);
                                                    if (i51 != b7egvu8.eszJ2B0a) {
                                                        iDUI84 = iZPJpxWz14;
                                                        i30 = i83;
                                                        i31 = i11;
                                                        i32 = i51 == true ? 1 : 0;
                                                        i84 = i84;
                                                        b7egvu6 = b7egvu8;
                                                        if (iDUI84 != i30) {
                                                            int i8113 = i57;
                                                            i51 = i32;
                                                            i52 = i8113;
                                                            bArr7 = bArr6;
                                                            i11 = i31;
                                                            obj4 = obj2;
                                                            b7egvu10 = b7egvu6;
                                                            i49 = i84;
                                                            i48 = i48;
                                                            i47 = 0;
                                                            i50 = i50;
                                                            i53 = i53;
                                                            i54 = 1;
                                                            i55 = 2;
                                                            iYxejkub = iDUI84;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i15 = iDUI84;
                                                            i13 = i32;
                                                            b7egvu2 = b7egvu6;
                                                            i49 = i84;
                                                            i57 = i57;
                                                            i50 = i50;
                                                            i53 = i53;
                                                        }
                                                        break;
                                                    } else {
                                                        iZPJpxWz14 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz15, b7egvu8);
                                                        int i113 = b7egvu8.eszJ2B0a;
                                                        if (i113 < 0) {
                                                            throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i113 > bArr6.length - iZPJpxWz14) {
                                                            throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i113 == 0) {
                                                            qeEV5ji.add(CPitRVD.zzb);
                                                        } else {
                                                            qeEV5ji.add(CPitRVD.zzr(bArr6, iZPJpxWz14, i113));
                                                            iZPJpxWz14 += i113;
                                                        }
                                                    }
                                                }
                                                iDUI84 = iZPJpxWz14;
                                                i30 = i83;
                                                i31 = i11;
                                                i32 = i51 == true ? 1 : 0;
                                                i84 = i84;
                                                b7egvu6 = b7egvu8;
                                                if (iDUI84 != i30) {
                                                    int i8114 = i57;
                                                    i51 = i32;
                                                    i52 = i8114;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                i30 = i83;
                                                i31 = i11;
                                                i32 = i51 == true ? 1 : 0;
                                                i84 = i84;
                                                i57 = i57;
                                                b7egvu6 = b7egvu8;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i8115 = i57;
                                                    i51 = i32;
                                                    i52 = i8115;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            b7egvu8 = b7egvu;
                                            i37 = i83;
                                            if (i59 == 2) {
                                                iDUI85 = Db8eU7XV.dUI84(bArr6, i37, qeEV5ji, b7egvu8);
                                                i39 = i51 == true ? 1 : 0;
                                                i38 = i37;
                                            } else if (i59 != 0) {
                                                this = this;
                                                i32 = i51 == true ? 1 : 0;
                                                i30 = i37;
                                                i31 = i36;
                                                b7egvu6 = b7egvu8;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i8116 = i57;
                                                    i51 = i32;
                                                    i52 = i8116;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                i38 = i37;
                                                int iQ1ORKN2 = Db8eU7XV.q1ORKN(i51 == true ? 1 : 0, bArr6, i38, i36, qeEV5ji, b7egvu8);
                                                i39 = i51 == true ? 1 : 0;
                                                iDUI85 = iQ1ORKN2;
                                            }
                                            Sk4GIh sk4GIhD3penA2 = this.d3penA(i84);
                                            NrgHOGN nrgHOGN2 = this.zPJpxWz;
                                            NrgHOGN nrgHOGN3 = AM305.eszJ2B0a;
                                            if (sk4GIhD3penA2 == null) {
                                                i40 = iDUI85;
                                                i50 = i50;
                                                i53 = i53;
                                                i41 = i84;
                                            } else if (qeEV5ji != null) {
                                                int size2 = qeEV5ji.size();
                                                i40 = iDUI85;
                                                i50 = i50;
                                                i53 = i53;
                                                Object objRtsRj = null;
                                                int i114 = 0;
                                                int i115 = 0;
                                                while (i114 < size2) {
                                                    Integer num = (Integer) qeEV5ji.get(i114);
                                                    int i116 = i84;
                                                    int iIntValue = num.intValue();
                                                    if (sk4GIhD3penA2.osx7Pl0E(iIntValue)) {
                                                        if (i114 != i115) {
                                                            qeEV5ji.set(i115, num);
                                                        }
                                                        i115++;
                                                    } else {
                                                        objRtsRj = AM305.rtsRj(obj2, i57, iIntValue, objRtsRj, nrgHOGN2);
                                                    }
                                                    i114++;
                                                    i84 = i116;
                                                }
                                                i41 = i84;
                                                if (i115 != size2) {
                                                    qeEV5ji.subList(i115, size2).clear();
                                                }
                                            } else {
                                                i40 = iDUI85;
                                                i50 = i50;
                                                i53 = i53;
                                                i41 = i84;
                                                Iterator it2 = qeEV5ji.iterator();
                                                Object objRtsRj2 = null;
                                                while (it2.hasNext()) {
                                                    int iIntValue2 = ((Integer) it2.next()).intValue();
                                                    if (!sk4GIhD3penA2.osx7Pl0E(iIntValue2)) {
                                                        objRtsRj2 = AM305.rtsRj(obj2, i57, iIntValue2, objRtsRj2, nrgHOGN2);
                                                        it2.remove();
                                                    }
                                                }
                                            }
                                            iDUI84 = i40;
                                            i30 = i38;
                                            i31 = i36;
                                            i32 = i39;
                                            i84 = i41;
                                            b7egvu6 = b7egvu8;
                                            if (iDUI84 != i30) {
                                                int i8117 = i57;
                                                i51 = i32;
                                                i52 = i8117;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            b7egvu8 = b7egvu;
                                            i42 = i51 == true ? 1 : 0;
                                            i37 = i83;
                                            if (i59 != 2) {
                                                if (i59 == 0) {
                                                    int i117 = Db8eU7XV.eszJ2B0a;
                                                    B7jyquGm b7jyquGm3 = (B7jyquGm) qeEV5ji;
                                                    iDUI84 = Db8eU7XV.zPJpxWz(bArr6, i37, b7egvu8);
                                                    b7jyquGm3.ivfTYNl(ZIAa4n.eszJ2B0a(b7egvu8.eszJ2B0a));
                                                    while (iDUI84 < i36) {
                                                        int iZPJpxWz16 = Db8eU7XV.zPJpxWz(bArr6, iDUI84, b7egvu8);
                                                        if (i42 == b7egvu8.eszJ2B0a) {
                                                            iDUI84 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz16, b7egvu8);
                                                            b7jyquGm3.ivfTYNl(ZIAa4n.eszJ2B0a(b7egvu8.eszJ2B0a));
                                                        }
                                                    }
                                                }
                                                i32 = i42;
                                                i30 = i37;
                                                i31 = i36;
                                                b7egvu6 = b7egvu8;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i8118 = i57;
                                                    i51 = i32;
                                                    i52 = i8118;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                int i118 = Db8eU7XV.eszJ2B0a;
                                                B7jyquGm b7jyquGm4 = (B7jyquGm) qeEV5ji;
                                                iZPJpxWz5 = Db8eU7XV.zPJpxWz(bArr6, i37, b7egvu8);
                                                int i119 = b7egvu8.eszJ2B0a + iZPJpxWz5;
                                                while (iZPJpxWz5 < i119) {
                                                    iZPJpxWz5 = Db8eU7XV.zPJpxWz(bArr6, iZPJpxWz5, b7egvu8);
                                                    b7jyquGm4.ivfTYNl(ZIAa4n.eszJ2B0a(b7egvu8.eszJ2B0a));
                                                }
                                                if (iZPJpxWz5 != i119) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iDUI84 = iZPJpxWz5;
                                            }
                                            i32 = i42;
                                            i50 = i50;
                                            i53 = i53;
                                            i30 = i37;
                                            i31 = i36;
                                            b7egvu6 = b7egvu8;
                                            if (iDUI84 != i30) {
                                                int i8119 = i57;
                                                i51 = i32;
                                                i52 = i8119;
                                                bArr7 = bArr6;
                                                i11 = i31;
                                                obj4 = obj2;
                                                b7egvu10 = b7egvu6;
                                                i49 = i84;
                                                i48 = i48;
                                                i47 = 0;
                                                i50 = i50;
                                                i53 = i53;
                                                i54 = 1;
                                                i55 = 2;
                                                iYxejkub = iDUI84;
                                                unsafe5 = unsafe2;
                                            } else {
                                                i15 = iDUI84;
                                                i13 = i32;
                                                b7egvu2 = b7egvu6;
                                                i49 = i84;
                                                i57 = i57;
                                                i50 = i50;
                                                i53 = i53;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr6 = bArr;
                                            i36 = i11;
                                            b7egvu8 = b7egvu;
                                            i42 = i51 == true ? 1 : 0;
                                            i37 = i83;
                                            if (i59 == 2) {
                                                int i120 = Db8eU7XV.eszJ2B0a;
                                                android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                iZPJpxWz5 = Db8eU7XV.zPJpxWz(bArr6, i37, b7egvu8);
                                                int i121 = b7egvu8.eszJ2B0a + iZPJpxWz5;
                                                if (iZPJpxWz5 < i121) {
                                                    Db8eU7XV.uTIfLNK0(bArr6, iZPJpxWz5, b7egvu8);
                                                    ZIAa4n.aXYSYCVY(b7egvu8.aXYSYCVY);
                                                    throw null;
                                                }
                                                if (iZPJpxWz5 != i121) {
                                                    throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                iDUI84 = iZPJpxWz5;
                                                i32 = i42;
                                                i50 = i50;
                                                i53 = i53;
                                                i30 = i37;
                                                i31 = i36;
                                                b7egvu6 = b7egvu8;
                                                if (iDUI84 != i30) {
                                                    int i81110 = i57;
                                                    i51 = i32;
                                                    i52 = i81110;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                if (i59 == 0) {
                                                    int i122 = Db8eU7XV.eszJ2B0a;
                                                    android.support.v4.media.MY3jR.eszJ2B0a(qeEV5ji);
                                                    Db8eU7XV.uTIfLNK0(bArr6, i37, b7egvu8);
                                                    ZIAa4n.aXYSYCVY(b7egvu8.aXYSYCVY);
                                                    throw null;
                                                }
                                                i32 = i42;
                                                i30 = i37;
                                                i31 = i36;
                                                b7egvu6 = b7egvu8;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i81111 = i57;
                                                    i51 = i32;
                                                    i52 = i81111;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                        default:
                                            if (i59 == 3) {
                                                int i123 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                                SUkpKn2 sUkpKn2F4bPf2 = this.f4bPf(i84);
                                                bArr6 = bArr;
                                                i36 = i11;
                                                b7egvu8 = b7egvu;
                                                int iZDWsfFRp = Db8eU7XV.zDWsfFRp(sUkpKn2F4bPf2, bArr6, i83, i36, i123, b7egvu8);
                                                i37 = i83;
                                                qeEV5ji.add(b7egvu8.eLbhX59K);
                                                while (iZDWsfFRp < i36) {
                                                    int iZPJpxWz17 = Db8eU7XV.zPJpxWz(bArr6, iZDWsfFRp, b7egvu8);
                                                    SUkpKn2 sUkpKn2 = sUkpKn2F4bPf2;
                                                    if (i51 != b7egvu8.eszJ2B0a) {
                                                        i32 = i51 == true ? 1 : 0;
                                                        iDUI84 = iZDWsfFRp;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        i30 = i37;
                                                        i31 = i36;
                                                        b7egvu6 = b7egvu8;
                                                        if (iDUI84 != i30) {
                                                            int i81112 = i57;
                                                            i51 = i32;
                                                            i52 = i81112;
                                                            bArr7 = bArr6;
                                                            i11 = i31;
                                                            obj4 = obj2;
                                                            b7egvu10 = b7egvu6;
                                                            i49 = i84;
                                                            i48 = i48;
                                                            i47 = 0;
                                                            i50 = i50;
                                                            i53 = i53;
                                                            i54 = 1;
                                                            i55 = 2;
                                                            iYxejkub = iDUI84;
                                                            unsafe5 = unsafe2;
                                                        } else {
                                                            i15 = iDUI84;
                                                            i13 = i32;
                                                            b7egvu2 = b7egvu6;
                                                            i49 = i84;
                                                            i57 = i57;
                                                            i50 = i50;
                                                            i53 = i53;
                                                        }
                                                    } else {
                                                        sUkpKn2F4bPf2 = sUkpKn2;
                                                        iZDWsfFRp = Db8eU7XV.zDWsfFRp(sUkpKn2F4bPf2, bArr6, iZPJpxWz17, i36, i123, b7egvu8);
                                                        qeEV5ji.add(b7egvu8.eLbhX59K);
                                                    }
                                                    break;
                                                }
                                                i32 = i51 == true ? 1 : 0;
                                                iDUI84 = iZDWsfFRp;
                                                i50 = i50;
                                                i53 = i53;
                                                i30 = i37;
                                                i31 = i36;
                                                b7egvu6 = b7egvu8;
                                                if (iDUI84 != i30) {
                                                    int i81113 = i57;
                                                    i51 = i32;
                                                    i52 = i81113;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            } else {
                                                i53 = i53;
                                                i30 = i83;
                                                bArr6 = bArr;
                                                i31 = i11;
                                                i50 = i50;
                                                i32 = i51 == true ? 1 : 0;
                                                i57 = i57;
                                                b7egvu6 = b7egvu;
                                                iDUI84 = i30;
                                                if (iDUI84 != i30) {
                                                    int i81114 = i57;
                                                    i51 = i32;
                                                    i52 = i81114;
                                                    bArr7 = bArr6;
                                                    i11 = i31;
                                                    obj4 = obj2;
                                                    b7egvu10 = b7egvu6;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iDUI84;
                                                    unsafe5 = unsafe2;
                                                } else {
                                                    i15 = iDUI84;
                                                    i13 = i32;
                                                    b7egvu2 = b7egvu6;
                                                    i49 = i84;
                                                    i57 = i57;
                                                    i50 = i50;
                                                    i53 = i53;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    i53 = i53;
                                    i28 = i83;
                                    bArr5 = bArr;
                                    i50 = i50;
                                    unsafe2 = unsafe2;
                                    i29 = i51 == true ? 1 : 0;
                                    i57 = i57;
                                    if (iZ3luKc != 50) {
                                        Unsafe unsafe9 = uTIfLNK0;
                                        long j14 = iArr[i84 + 2] & 1048575;
                                        switch (iZ3luKc) {
                                            case 51:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 1) {
                                                    iUTIfLNK1 = i43 + 8;
                                                    unsafe9.putObject(obj2, j10, Double.valueOf(Double.longBitsToDouble(Db8eU7XV.rJCQt16(bArr5, i43))));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ16 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy15 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs15 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6111 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs15, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn15 = (XaeRKn) obj2;
                                                                xaeRKn15.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn15, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 52:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 5) {
                                                    iUTIfLNK1 = i43 + 4;
                                                    unsafe9.putObject(obj2, j10, Float.valueOf(Float.intBitsToFloat(Db8eU7XV.eLbhX59K(bArr5, i43))));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ17 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy16 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs16 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6112 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs16, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn16 = (XaeRKn) obj2;
                                                                xaeRKn16.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn16, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 0) {
                                                    iUTIfLNK1 = Db8eU7XV.uTIfLNK0(bArr5, i43, b7egvu2);
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(b7egvu2.aXYSYCVY));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ18 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy17 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs17 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6113 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs17, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn17 = (XaeRKn) obj2;
                                                                xaeRKn17.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn17, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 0) {
                                                    iUTIfLNK1 = Db8eU7XV.zPJpxWz(bArr5, i43, b7egvu2);
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(b7egvu2.eszJ2B0a));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ19 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy18 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs18 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6114 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs18, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn18 = (XaeRKn) obj2;
                                                                xaeRKn18.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn18, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 1) {
                                                    iUTIfLNK1 = i43 + 8;
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(Db8eU7XV.rJCQt16(bArr5, i43)));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ110 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy19 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs19 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6115 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs19, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn19 = (XaeRKn) obj2;
                                                                xaeRKn19.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn19, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                if (i59 == 5) {
                                                    iUTIfLNK1 = i43 + 4;
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(Db8eU7XV.eLbhX59K(bArr5, i43)));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ111 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy110 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs110 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6116 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs110, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn110 = (XaeRKn) obj2;
                                                                xaeRKn110.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn110, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 58:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                if (i59 == 0) {
                                                    iUTIfLNK1 = Db8eU7XV.uTIfLNK0(bArr5, i43, b7egvu2);
                                                    i44 = i29 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j10, Boolean.valueOf(b7egvu2.aXYSYCVY != 0));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                } else {
                                                    i44 = i29 == true ? 1 : 0;
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ112 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy111 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs111 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6117 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs111, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn111 = (XaeRKn) obj2;
                                                                xaeRKn111.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn111, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 59:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                b7egvu2 = b7egvu;
                                                i84 = i84;
                                                i43 = i28;
                                                if (i59 == 2) {
                                                    int iZPJpxWz18 = Db8eU7XV.zPJpxWz(bArr5, i43, b7egvu2);
                                                    int i124 = b7egvu2.eszJ2B0a;
                                                    if (i124 == 0) {
                                                        unsafe9.putObject(obj2, j10, "");
                                                    } else {
                                                        int i125 = iZPJpxWz18 + i124;
                                                        if ((i60 & 536870912) != 0 && !SSStvurU.dUI84(bArr5, iZPJpxWz18, i125)) {
                                                            throw new MHwrO("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe9.putObject(obj2, j10, new String(bArr5, iZPJpxWz18, i124, S104V.eszJ2B0a));
                                                        iZPJpxWz18 = i125;
                                                    }
                                                    unsafe9.putInt(obj2, j14, i57);
                                                    i44 = i29 == true ? 1 : 0;
                                                    iUTIfLNK1 = iZPJpxWz18;
                                                } else {
                                                    i44 = i29 == true ? 1 : 0;
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ113 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy112 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs112 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6118 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs112, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn112 = (XaeRKn) obj2;
                                                                xaeRKn112.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn112, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 60:
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                if (i59 == 2) {
                                                    Object objYdGaB1bU = this.ydGaB1bU(obj2, i57, i84);
                                                    int iYxejkub2 = Db8eU7XV.yxejkub(objYdGaB1bU, this.f4bPf(i84), bArr5, i28, i11, b7egvu);
                                                    bArr5 = bArr5;
                                                    this.mTWLV(obj2, i57, i84, objYdGaB1bU);
                                                    iUTIfLNK1 = iYxejkub2;
                                                    i44 = i29 == true ? 1 : 0;
                                                    i84 = i84;
                                                    b7egvu2 = b7egvu;
                                                    i43 = i28;
                                                } else {
                                                    b7egvu2 = b7egvu;
                                                    i43 = i28;
                                                    i44 = i29 == true ? 1 : 0;
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ114 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy113 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs113 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i6119 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs113, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn113 = (XaeRKn) obj2;
                                                                xaeRKn113.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn113, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 61:
                                                b7egvu9 = b7egvu;
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                c10 = 3;
                                                if (i59 == 2) {
                                                    int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(bArr5, i28, b7egvu9);
                                                    unsafe9.putObject(obj2, j10, b7egvu9.eLbhX59K);
                                                    unsafe9.putInt(obj2, j14, i57);
                                                    b7egvu2 = b7egvu9;
                                                    iUTIfLNK1 = iEszJ2B0a2;
                                                    i43 = i28;
                                                    i44 = i29 == true ? 1 : 0;
                                                    if (iUTIfLNK1 != i43) {
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i52 = i57;
                                                        i49 = i84;
                                                        i48 = i48;
                                                        unsafe5 = unsafe2;
                                                        i47 = 0;
                                                        i50 = i50;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        iYxejkub = iUTIfLNK1;
                                                        i51 = i44;
                                                        i53 = i53;
                                                        b7egvu10 = b7egvu2;
                                                        obj4 = obj2;
                                                    } else {
                                                        i15 = iUTIfLNK1;
                                                        i13 = i44;
                                                        i49 = i84;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.osx7Pl0E) {
                                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                                            IvVqPzQ ivVqPzQ115 = IvVqPzQ.aXYSYCVY;
                                                            JyjRhy jyjRhy114 = JyjRhy.eLbhX59K;
                                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                                FgkUs1 fgkUs114 = this.ivfTYNl;
                                                                nrgHOGN = this.zPJpxWz;
                                                                int i61110 = Db8eU7XV.eszJ2B0a;
                                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs114, i57);
                                                                if (cadWAicAXYSYCVY == null) {
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                                } else {
                                                                    XaeRKn xaeRKn114 = (XaeRKn) obj2;
                                                                    xaeRKn114.egsKh();
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn114, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                        iYxejkub = iRjljd6i;
                                                        bArr7 = bArr;
                                                        b7egvu10 = b7egvu;
                                                        obj4 = obj2;
                                                        i52 = i57;
                                                        i48 = i48;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        i51 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i47 = i16;
                                                    }
                                                }
                                                b7egvu2 = b7egvu9;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                iUTIfLNK1 = i43;
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ116 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy115 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs115 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i61111 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs115, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn115 = (XaeRKn) obj2;
                                                                xaeRKn115.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn115, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 63:
                                                b7egvu9 = b7egvu;
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                c10 = 3;
                                                i45 = i29 == true ? 1 : 0;
                                                if (i59 == 0) {
                                                    int iZPJpxWz19 = Db8eU7XV.zPJpxWz(bArr5, i28, b7egvu9);
                                                    int i126 = b7egvu9.eszJ2B0a;
                                                    Sk4GIh sk4GIhD3penA3 = this.d3penA(i84);
                                                    if (sk4GIhD3penA3 == null || sk4GIhD3penA3.osx7Pl0E(i126)) {
                                                        i46 = i45 == true ? 1 : 0;
                                                        unsafe9.putObject(obj2, j10, Integer.valueOf(i126));
                                                        unsafe9.putInt(obj2, j14, i57);
                                                    } else {
                                                        IWl30kg iWl30kgMK94T = mK94T(obj2);
                                                        Long lValueOf = Long.valueOf(i126);
                                                        i46 = i45 == true ? 1 : 0;
                                                        iWl30kgMK94T.zPJpxWz(i46 == true ? 1 : 0, lValueOf);
                                                    }
                                                    iUTIfLNK1 = iZPJpxWz19;
                                                    b7egvu2 = b7egvu9;
                                                    i84 = i84;
                                                    i43 = i28;
                                                    i44 = i46;
                                                } else {
                                                    i43 = i28;
                                                    i44 = i45;
                                                    i84 = i84;
                                                    b7egvu2 = b7egvu9;
                                                    iUTIfLNK1 = i43;
                                                }
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ117 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy116 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs116 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i61112 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs116, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn116 = (XaeRKn) obj2;
                                                                xaeRKn116.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn116, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 66:
                                                b7egvu9 = b7egvu;
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                c10 = 3;
                                                i45 = i29 == true ? 1 : 0;
                                                if (i59 == 0) {
                                                    iZPJpxWz6 = Db8eU7XV.zPJpxWz(bArr5, i28, b7egvu9);
                                                    unsafe9.putObject(obj2, j10, Integer.valueOf(ZIAa4n.eszJ2B0a(b7egvu9.eszJ2B0a)));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                    B7egvu b7egvu11 = b7egvu9;
                                                    iUTIfLNK1 = iZPJpxWz6;
                                                    b7egvu2 = b7egvu11;
                                                    i43 = i28;
                                                    i44 = i45;
                                                    i84 = i84;
                                                    if (iUTIfLNK1 != i43) {
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i52 = i57;
                                                        i49 = i84;
                                                        i48 = i48;
                                                        unsafe5 = unsafe2;
                                                        i47 = 0;
                                                        i50 = i50;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        iYxejkub = iUTIfLNK1;
                                                        i51 = i44;
                                                        i53 = i53;
                                                        b7egvu10 = b7egvu2;
                                                        obj4 = obj2;
                                                    } else {
                                                        i15 = iUTIfLNK1;
                                                        i13 = i44;
                                                        i49 = i84;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.osx7Pl0E) {
                                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                                            IvVqPzQ ivVqPzQ118 = IvVqPzQ.aXYSYCVY;
                                                            JyjRhy jyjRhy117 = JyjRhy.eLbhX59K;
                                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                                FgkUs1 fgkUs117 = this.ivfTYNl;
                                                                nrgHOGN = this.zPJpxWz;
                                                                int i61113 = Db8eU7XV.eszJ2B0a;
                                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs117, i57);
                                                                if (cadWAicAXYSYCVY == null) {
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                                } else {
                                                                    XaeRKn xaeRKn117 = (XaeRKn) obj2;
                                                                    xaeRKn117.egsKh();
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn117, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                        iYxejkub = iRjljd6i;
                                                        bArr7 = bArr;
                                                        b7egvu10 = b7egvu;
                                                        obj4 = obj2;
                                                        i52 = i57;
                                                        i48 = i48;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        i51 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i47 = i16;
                                                    }
                                                }
                                                i43 = i28;
                                                i44 = i45;
                                                i84 = i84;
                                                b7egvu2 = b7egvu9;
                                                iUTIfLNK1 = i43;
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ119 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy118 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs118 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i61114 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs118, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn118 = (XaeRKn) obj2;
                                                                xaeRKn118.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn118, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 67:
                                                b7egvu9 = b7egvu;
                                                bArr5 = bArr5;
                                                i57 = i57;
                                                c10 = 3;
                                                if (i59 == 0) {
                                                    iZPJpxWz6 = Db8eU7XV.uTIfLNK0(bArr5, i28, b7egvu9);
                                                    i45 = i29 == true ? 1 : 0;
                                                    unsafe9.putObject(obj2, j10, Long.valueOf(ZIAa4n.aXYSYCVY(b7egvu9.aXYSYCVY)));
                                                    unsafe9.putInt(obj2, j14, i57);
                                                    B7egvu b7egvu12 = b7egvu9;
                                                    iUTIfLNK1 = iZPJpxWz6;
                                                    b7egvu2 = b7egvu12;
                                                    i43 = i28;
                                                    i44 = i45;
                                                    i84 = i84;
                                                    if (iUTIfLNK1 != i43) {
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i52 = i57;
                                                        i49 = i84;
                                                        i48 = i48;
                                                        unsafe5 = unsafe2;
                                                        i47 = 0;
                                                        i50 = i50;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        iYxejkub = iUTIfLNK1;
                                                        i51 = i44;
                                                        i53 = i53;
                                                        b7egvu10 = b7egvu2;
                                                        obj4 = obj2;
                                                    } else {
                                                        i15 = iUTIfLNK1;
                                                        i13 = i44;
                                                        i49 = i84;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.osx7Pl0E) {
                                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                                            IvVqPzQ ivVqPzQ1110 = IvVqPzQ.aXYSYCVY;
                                                            JyjRhy jyjRhy119 = JyjRhy.eLbhX59K;
                                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                                FgkUs1 fgkUs119 = this.ivfTYNl;
                                                                nrgHOGN = this.zPJpxWz;
                                                                int i61115 = Db8eU7XV.eszJ2B0a;
                                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs119, i57);
                                                                if (cadWAicAXYSYCVY == null) {
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                                } else {
                                                                    XaeRKn xaeRKn119 = (XaeRKn) obj2;
                                                                    xaeRKn119.egsKh();
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn119, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                        iYxejkub = iRjljd6i;
                                                        bArr7 = bArr;
                                                        b7egvu10 = b7egvu;
                                                        obj4 = obj2;
                                                        i52 = i57;
                                                        i48 = i48;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        i51 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i47 = i16;
                                                    }
                                                }
                                                b7egvu2 = b7egvu9;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                iUTIfLNK1 = i43;
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ1111 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy1110 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs1110 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i61116 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1110, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn1110 = (XaeRKn) obj2;
                                                                xaeRKn1110.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn1110, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                            case 68:
                                                if (i59 == 3) {
                                                    int i127 = ((i29 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objYdGaB1bU2 = this.ydGaB1bU(obj2, i57, i84);
                                                    int iUYRSwDm2 = Db8eU7XV.uYRSwDm(objYdGaB1bU2, this.f4bPf(i84), bArr, i28, i11, i127, b7egvu);
                                                    bArr5 = bArr;
                                                    this.mTWLV(obj2, i57, i84, objYdGaB1bU2);
                                                    iUTIfLNK1 = iUYRSwDm2;
                                                    b7egvu2 = b7egvu;
                                                    i57 = i57;
                                                    i43 = i28;
                                                    i44 = i29 == true ? 1 : 0;
                                                    if (iUTIfLNK1 != i43) {
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i52 = i57;
                                                        i49 = i84;
                                                        i48 = i48;
                                                        unsafe5 = unsafe2;
                                                        i47 = 0;
                                                        i50 = i50;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        iYxejkub = iUTIfLNK1;
                                                        i51 = i44;
                                                        i53 = i53;
                                                        b7egvu10 = b7egvu2;
                                                        obj4 = obj2;
                                                    } else {
                                                        i15 = iUTIfLNK1;
                                                        i13 = i44;
                                                        i49 = i84;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.osx7Pl0E) {
                                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                                            IvVqPzQ ivVqPzQ1112 = IvVqPzQ.aXYSYCVY;
                                                            JyjRhy jyjRhy1111 = JyjRhy.eLbhX59K;
                                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                                FgkUs1 fgkUs1111 = this.ivfTYNl;
                                                                nrgHOGN = this.zPJpxWz;
                                                                int i61117 = Db8eU7XV.eszJ2B0a;
                                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1111, i57);
                                                                if (cadWAicAXYSYCVY == null) {
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                                } else {
                                                                    XaeRKn xaeRKn1111 = (XaeRKn) obj2;
                                                                    xaeRKn1111.egsKh();
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn1111, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                        iYxejkub = iRjljd6i;
                                                        bArr7 = bArr;
                                                        b7egvu10 = b7egvu;
                                                        obj4 = obj2;
                                                        i52 = i57;
                                                        i48 = i48;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        i51 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i47 = i16;
                                                    }
                                                } else {
                                                    b7egvu2 = b7egvu;
                                                    i43 = i28;
                                                    i44 = i29 == true ? 1 : 0;
                                                    iUTIfLNK1 = i43;
                                                    if (iUTIfLNK1 != i43) {
                                                        i11 = i11;
                                                        bArr7 = bArr5;
                                                        i52 = i57;
                                                        i49 = i84;
                                                        i48 = i48;
                                                        unsafe5 = unsafe2;
                                                        i47 = 0;
                                                        i50 = i50;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        iYxejkub = iUTIfLNK1;
                                                        i51 = i44;
                                                        i53 = i53;
                                                        b7egvu10 = b7egvu2;
                                                        obj4 = obj2;
                                                    } else {
                                                        i15 = iUTIfLNK1;
                                                        i13 = i44;
                                                        i49 = i84;
                                                        i50 = i50;
                                                        i53 = i53;
                                                        if (i13 == i12) {
                                                        }
                                                        if (this.osx7Pl0E) {
                                                            ivVqPzQ = b7egvu2.zDWsfFRp;
                                                            IvVqPzQ ivVqPzQ1113 = IvVqPzQ.aXYSYCVY;
                                                            JyjRhy jyjRhy1112 = JyjRhy.eLbhX59K;
                                                            if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                                FgkUs1 fgkUs1112 = this.ivfTYNl;
                                                                nrgHOGN = this.zPJpxWz;
                                                                int i61118 = Db8eU7XV.eszJ2B0a;
                                                                cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1112, i57);
                                                                if (cadWAicAXYSYCVY == null) {
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                                } else {
                                                                    XaeRKn xaeRKn1112 = (XaeRKn) obj2;
                                                                    xaeRKn1112.egsKh();
                                                                    i11 = i11;
                                                                    iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn1112, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                                }
                                                            } else {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                        iYxejkub = iRjljd6i;
                                                        bArr7 = bArr;
                                                        b7egvu10 = b7egvu;
                                                        obj4 = obj2;
                                                        i52 = i57;
                                                        i48 = i48;
                                                        i54 = 1;
                                                        i55 = 2;
                                                        i51 = i13 == true ? 1 : 0;
                                                        unsafe5 = unsafe2;
                                                        i47 = i16;
                                                    }
                                                }
                                                break;
                                            default:
                                                b7egvu2 = b7egvu;
                                                i43 = i28;
                                                i44 = i29 == true ? 1 : 0;
                                                iUTIfLNK1 = i43;
                                                if (iUTIfLNK1 != i43) {
                                                    i11 = i11;
                                                    bArr7 = bArr5;
                                                    i52 = i57;
                                                    i49 = i84;
                                                    i48 = i48;
                                                    unsafe5 = unsafe2;
                                                    i47 = 0;
                                                    i50 = i50;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    iYxejkub = iUTIfLNK1;
                                                    i51 = i44;
                                                    i53 = i53;
                                                    b7egvu10 = b7egvu2;
                                                    obj4 = obj2;
                                                } else {
                                                    i15 = iUTIfLNK1;
                                                    i13 = i44;
                                                    i49 = i84;
                                                    i50 = i50;
                                                    i53 = i53;
                                                    if (i13 == i12) {
                                                    }
                                                    if (this.osx7Pl0E) {
                                                        ivVqPzQ = b7egvu2.zDWsfFRp;
                                                        IvVqPzQ ivVqPzQ1114 = IvVqPzQ.aXYSYCVY;
                                                        JyjRhy jyjRhy1113 = JyjRhy.eLbhX59K;
                                                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                                                            FgkUs1 fgkUs1113 = this.ivfTYNl;
                                                            nrgHOGN = this.zPJpxWz;
                                                            int i61119 = Db8eU7XV.eszJ2B0a;
                                                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1113, i57);
                                                            if (cadWAicAXYSYCVY == null) {
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                                                            } else {
                                                                XaeRKn xaeRKn1113 = (XaeRKn) obj2;
                                                                xaeRKn1113.egsKh();
                                                                i11 = i11;
                                                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn1113, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                                                            }
                                                        } else {
                                                            i11 = i11;
                                                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                                                    }
                                                    iYxejkub = iRjljd6i;
                                                    bArr7 = bArr;
                                                    b7egvu10 = b7egvu;
                                                    obj4 = obj2;
                                                    i52 = i57;
                                                    i48 = i48;
                                                    i54 = 1;
                                                    i55 = 2;
                                                    i51 = i13 == true ? 1 : 0;
                                                    unsafe5 = unsafe2;
                                                    i47 = i16;
                                                }
                                                break;
                                        }
                                    } else if (i59 == 2) {
                                        Unsafe unsafe10 = uTIfLNK0;
                                        Object objMyMyVU = this.myMyVU(i84);
                                        Object object = unsafe10.getObject(obj2, j10);
                                        if (!((JnxaAci) object).zze()) {
                                            JnxaAci jnxaAciZzb = JnxaAci.zza().zzb();
                                            DfHk7.eszJ2B0a(jnxaAciZzb, object);
                                            unsafe10.putObject(obj2, j10, jnxaAciZzb);
                                        }
                                        android.support.v4.media.MY3jR.eszJ2B0a(objMyMyVU);
                                        throw null;
                                    }
                                }
                            } else if (i59 == 2) {
                                QeEV5ji qeEV5jiRtsRj2 = (QeEV5ji) unsafe7.getObject(obj16, j10);
                                if (!qeEV5jiRtsRj2.eszJ2B0a()) {
                                    int size3 = qeEV5jiRtsRj2.size();
                                    qeEV5jiRtsRj2 = qeEV5jiRtsRj2.rtsRj(size3 != 0 ? size3 + size3 : 10);
                                    unsafe7.putObject(obj16, j10, qeEV5jiRtsRj2);
                                }
                                bArr7 = bArr;
                                b7egvu10 = b7egvu;
                                iYxejkub = Db8eU7XV.osx7Pl0E(this.f4bPf(i84), i51 == true ? 1 : 0, bArr7, i83, i11, qeEV5jiRtsRj2, b7egvu);
                                unsafe5 = unsafe7;
                                obj4 = obj;
                                i52 = i57;
                                i49 = i84;
                                i47 = 0;
                            } else {
                                obj2 = obj16;
                                i53 = i53;
                                i28 = i83;
                                unsafe2 = unsafe7;
                                i50 = i50;
                                i29 = i51 == true ? 1 : 0;
                                bArr5 = bArr;
                                i57 = i57;
                            }
                            i13 = i29;
                            b7egvu2 = b7egvu;
                            i15 = i28;
                            i49 = i84;
                            i57 = i57;
                            i50 = i50;
                            i53 = i53;
                        }
                    }
                    if (i13 == i12) {
                    }
                    if (this.osx7Pl0E) {
                        ivVqPzQ = b7egvu2.zDWsfFRp;
                        IvVqPzQ ivVqPzQ1115 = IvVqPzQ.aXYSYCVY;
                        JyjRhy jyjRhy1114 = JyjRhy.eLbhX59K;
                        if (ivVqPzQ != IvVqPzQ.aXYSYCVY) {
                            FgkUs1 fgkUs1114 = this.ivfTYNl;
                            nrgHOGN = this.zPJpxWz;
                            int i611110 = Db8eU7XV.eszJ2B0a;
                            cadWAicAXYSYCVY = ivVqPzQ.aXYSYCVY(fgkUs1114, i57);
                            if (cadWAicAXYSYCVY == null) {
                                i11 = i11;
                                iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu2);
                            } else {
                                XaeRKn xaeRKn1114 = (XaeRKn) obj2;
                                xaeRKn1114.egsKh();
                                i11 = i11;
                                iRjljd6i = Db8eU7XV.aXYSYCVY(i13 == true ? 1 : 0, bArr, i15, i11, xaeRKn1114, cadWAicAXYSYCVY, nrgHOGN, b7egvu);
                            }
                        } else {
                            i11 = i11;
                            iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                        }
                    } else {
                        i11 = i11;
                        iRjljd6i = Db8eU7XV.rjljd6i(i13 == true ? 1 : 0, bArr, i15, i11, mK94T(obj2), b7egvu);
                    }
                    iYxejkub = iRjljd6i;
                    bArr7 = bArr;
                    b7egvu10 = b7egvu;
                    obj4 = obj2;
                    i52 = i57;
                    i48 = i48;
                    i54 = 1;
                    i55 = 2;
                    i51 = i13 == true ? 1 : 0;
                    unsafe5 = unsafe2;
                    i47 = i16;
                } else {
                    i12 = i12;
                    unsafe = unsafe5;
                    obj2 = obj4;
                    i13 = i51;
                    i14 = 1048575;
                }
            }
        }
        if (i53 != i14) {
            unsafe.putInt(obj2, i53, i50);
        }
        for (int i128 = this.oZ7qYn; i128 < this.rjljd6i; i128++) {
            int[] iArr2 = this.dUI84;
            int[] iArr3 = this.eszJ2B0a;
            int i129 = iArr2[i128];
            int i130 = iArr3[i129];
            Object objQLLw0g = NkLCk.qLLw0g(obj2, this.egsKh(i129) & 1048575);
            if (objQLLw0g != null && this.d3penA(i129) != null) {
                android.support.v4.media.MY3jR.eszJ2B0a(this.myMyVU(i129));
                throw null;
            }
        }
        if (i12 == 0) {
            if (iYxejkub != i11) {
                throw new MHwrO("Failed to parse the message.");
            }
        } else if (iYxejkub > i11 || i13 != i12) {
            throw new MHwrO("Failed to parse the message.");
        }
        return iYxejkub;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final Object eLbhX59K() {
        return ((MkXy0K3) this.ivfTYNl).uTIfLNK0();
    }

    public final int egsKh(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final int eszJ2B0a(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        for (int i13 = 0; i13 < this.eszJ2B0a.length; i13 += 3) {
            int iEgsKh = egsKh(i13);
            int[] iArr = this.eszJ2B0a;
            int i14 = 1048575 & iEgsKh;
            int iZ3luKc = z3luKc(iEgsKh);
            int i15 = iArr[i13];
            long j10 = i14;
            int iHashCode = 37;
            switch (iZ3luKc) {
                case 0:
                    i10 = i12 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(NkLCk.osx7Pl0E(obj, j10));
                    Charset charset = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iFloatToIntBits = Float.floatToIntBits(NkLCk.dUI84(obj, j10));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i12 * 53;
                    jDoubleToLongBits = NkLCk.rjljd6i(obj, j10);
                    Charset charset2 = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i12 * 53;
                    jDoubleToLongBits = NkLCk.rjljd6i(obj, j10);
                    Charset charset3 = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i12 * 53;
                    jDoubleToLongBits = NkLCk.rjljd6i(obj, j10);
                    Charset charset4 = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 6:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 7:
                    i10 = i12 * 53;
                    iFloatToIntBits = S104V.eszJ2B0a(NkLCk.nyeBEo(obj, j10));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iFloatToIntBits = ((String) NkLCk.qLLw0g(obj, j10)).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 9:
                    i11 = i12 * 53;
                    Object objQLLw0g = NkLCk.qLLw0g(obj, j10);
                    if (objQLLw0g != null) {
                        iHashCode = objQLLw0g.hashCode();
                    }
                    i12 = i11 + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 11:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i12 * 53;
                    jDoubleToLongBits = NkLCk.rjljd6i(obj, j10);
                    Charset charset5 = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 15:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.oZ7qYn(obj, j10);
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i12 * 53;
                    jDoubleToLongBits = NkLCk.rjljd6i(obj, j10);
                    Charset charset6 = S104V.eszJ2B0a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i12 * 53;
                    Object objQLLw0g2 = NkLCk.qLLw0g(obj, j10);
                    if (objQLLw0g2 != null) {
                        iHashCode = objQLLw0g2.hashCode();
                    }
                    i12 = i11 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                    i12 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(nyeBEo(obj, j10));
                        Charset charset7 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = Float.floatToIntBits(wtGiK9b(obj, j10));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = ceTXybVl(obj, j10);
                        Charset charset8 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = ceTXybVl(obj, j10);
                        Charset charset9 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = ceTXybVl(obj, j10);
                        Charset charset10 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = S104V.eszJ2B0a(sMxPLer(obj, j10));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = ((String) NkLCk.qLLw0g(obj, j10)).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = ceTXybVl(obj, j10);
                        Charset charset11 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = jdF33N(obj, j10);
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        jDoubleToLongBits = ceTXybVl(obj, j10);
                        Charset charset12 = S104V.eszJ2B0a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (bsO5Vo(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = NkLCk.qLLw0g(obj, j10).hashCode();
                        i12 = i10 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + ((MkXy0K3) obj).zzc.hashCode();
        return this.osx7Pl0E ? (iHashCode2 * 53) + ((XaeRKn) obj).zzb.eszJ2B0a.hashCode() : iHashCode2;
    }

    public final SUkpKn2 f4bPf(int i10) {
        Object[] objArr = this.aXYSYCVY;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        SUkpKn2 sUkpKn2 = (SUkpKn2) objArr[i12];
        if (sUkpKn2 != null) {
            return sUkpKn2;
        }
        SUkpKn2 sUkpKn2AXYSYCVY = JyjRhy.eszJ2B0a().aXYSYCVY((Class) objArr[i12 + 1]);
        this.aXYSYCVY[i12] = sUkpKn2AXYSYCVY;
        return sUkpKn2AXYSYCVY;
    }

    public final int fk0tr(int i10, int i11) {
        int length = (this.eszJ2B0a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.eszJ2B0a[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final int gA0EO(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void ivfTYNl(Object obj, H2DWl h2DWl) {
        Map.Entry entry;
        Iterator it2;
        int i10;
        int i11;
        int i12;
        Ncz6mJ ncz6mJ = this;
        if (ncz6mJ.osx7Pl0E) {
            HUx1xD hUx1xD = ((XaeRKn) obj).zzb;
            if (hUx1xD.eszJ2B0a.isEmpty()) {
                entry = null;
                it2 = null;
            } else {
                Iterator itOsx7Pl0E = hUx1xD.osx7Pl0E();
                entry = (Map.Entry) itOsx7Pl0E.next();
                it2 = itOsx7Pl0E;
            }
        } else {
            entry = null;
            it2 = null;
        }
        int[] iArr = ncz6mJ.eszJ2B0a;
        Unsafe unsafe = uTIfLNK0;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i15 < iArr.length) {
            int iEgsKh = ncz6mJ.egsKh(i15);
            int[] iArr2 = ncz6mJ.eszJ2B0a;
            int iZ3luKc = z3luKc(iEgsKh);
            int i17 = iArr2[i15];
            if (iZ3luKc <= 17) {
                int i18 = iArr2[i15 + 2];
                int i19 = i18 & i13;
                if (i19 != i14) {
                    i16 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i14 = i19;
                }
                i10 = i14;
                i11 = i16;
                i12 = 1 << (i18 >>> 20);
            } else {
                i10 = i14;
                i11 = i16;
                i12 = 0;
            }
            while (entry != null && ((F2eIDhA8) entry.getKey()).njNibPNp <= i17) {
                ncz6mJ.qLLw0g.aXYSYCVY(h2DWl, entry);
                entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
            }
            long j10 = iEgsKh & i13;
            switch (iZ3luKc) {
                case 0:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.qLLw0g(i17, NkLCk.osx7Pl0E(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 1:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.n84TFkA9(i17, NkLCk.dUI84(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 2:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.nyeBEo(i17, unsafe.getLong(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 3:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.mK94T(i17, unsafe.getLong(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 4:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.jdF33N(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 5:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.c1pvtY(i17, unsafe.getLong(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 6:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.rJCQt16(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 7:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.dUI84(i17, NkLCk.nyeBEo(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 8:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        c1pvtY(i17, unsafe.getObject(obj, j10), h2DWl);
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 9:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.oZ7qYn(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 10:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.zPJpxWz(i17, (CPitRVD) unsafe.getObject(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 11:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.mTWLV(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 12:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.rtsRj(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 13:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.fk0tr(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 14:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.ceTXybVl(i17, unsafe.getLong(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 15:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.uTIfLNK0(i17, unsafe.getInt(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 16:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.q1ORKN(i17, unsafe.getLong(obj, j10));
                    }
                    ncz6mJ = this;
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 17:
                    if (ncz6mJ.rtsRj(obj, i15, i10, i11, i12)) {
                        h2DWl.d3penA(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 18:
                    AM305.sMxPLer(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 19:
                    AM305.eTQUrp(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 20:
                    AM305.wtGiK9b(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 21:
                    AM305.zDWsfFRp(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 22:
                    AM305.nyeBEo(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 23:
                    AM305.mK94T(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 24:
                    AM305.eImdmIyv(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 25:
                    AM305.bsO5Vo(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 26:
                    int i20 = ncz6mJ.eszJ2B0a[i15];
                    List list = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN = AM305.eszJ2B0a;
                    if (list != null && !list.isEmpty()) {
                        h2DWl.eImdmIyv(i20, list);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 27:
                    int i21 = ncz6mJ.eszJ2B0a[i15];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    SUkpKn2 sUkpKn2F4bPf = ncz6mJ.f4bPf(i15);
                    NrgHOGN nrgHOGN2 = AM305.eszJ2B0a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            ((HUwff) h2DWl).oZ7qYn(i21, list2.get(i22), sUkpKn2F4bPf);
                        }
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 28:
                    int i23 = ncz6mJ.eszJ2B0a[i15];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    NrgHOGN nrgHOGN3 = AM305.eszJ2B0a;
                    if (list3 != null && !list3.isEmpty()) {
                        h2DWl.eTQUrp(i23, list3);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 29:
                    AM305.eLbhX59K(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 30:
                    AM305.c1pvtY(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 31:
                    AM305.jdF33N(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 32:
                    AM305.gA0EO(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 33:
                    AM305.eszJ2B0a(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 34:
                    AM305.aXYSYCVY(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, false);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 35:
                    AM305.sMxPLer(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 36:
                    AM305.eTQUrp(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 37:
                    AM305.wtGiK9b(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 38:
                    AM305.zDWsfFRp(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 39:
                    AM305.nyeBEo(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 40:
                    AM305.mK94T(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 41:
                    AM305.eImdmIyv(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 42:
                    AM305.bsO5Vo(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 43:
                    AM305.eLbhX59K(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 44:
                    AM305.c1pvtY(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 45:
                    AM305.jdF33N(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 46:
                    AM305.gA0EO(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 47:
                    AM305.eszJ2B0a(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 48:
                    AM305.aXYSYCVY(ncz6mJ.eszJ2B0a[i15], (List) unsafe.getObject(obj, j10), h2DWl, true);
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 49:
                    int i24 = ncz6mJ.eszJ2B0a[i15];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    SUkpKn2 sUkpKn2F4bPf2 = ncz6mJ.f4bPf(i15);
                    NrgHOGN nrgHOGN4 = AM305.eszJ2B0a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            ((HUwff) h2DWl).d3penA(i24, list4.get(i25), sUkpKn2F4bPf2);
                        }
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        android.support.v4.media.MY3jR.eszJ2B0a(ncz6mJ.myMyVU(i15));
                        throw null;
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 51:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.qLLw0g(i17, nyeBEo(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 52:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.n84TFkA9(i17, wtGiK9b(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 53:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.nyeBEo(i17, ceTXybVl(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 54:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.mK94T(i17, ceTXybVl(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 55:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.jdF33N(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 56:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.c1pvtY(i17, ceTXybVl(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 57:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.rJCQt16(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 58:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.dUI84(i17, sMxPLer(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 59:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        c1pvtY(i17, unsafe.getObject(obj, j10), h2DWl);
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 60:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.oZ7qYn(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 61:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.zPJpxWz(i17, (CPitRVD) unsafe.getObject(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 62:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.mTWLV(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 63:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.rtsRj(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 64:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.fk0tr(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 65:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.ceTXybVl(i17, ceTXybVl(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 66:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.uTIfLNK0(i17, jdF33N(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 67:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.q1ORKN(i17, ceTXybVl(obj, j10));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                case 68:
                    if (ncz6mJ.bsO5Vo(obj, i17, i15)) {
                        h2DWl.d3penA(i17, unsafe.getObject(obj, j10), ncz6mJ.f4bPf(i15));
                    }
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
                default:
                    i15 += 3;
                    i16 = i11;
                    i13 = 1048575;
                    i14 = i10;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            ncz6mJ.qLLw0g.aXYSYCVY(h2DWl, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        ((MkXy0K3) obj).zzc.q1ORKN(h2DWl);
    }

    public final boolean jAM6dcNA(Object obj, int i10) {
        int iGA0EO = gA0EO(i10);
        long j10 = iGA0EO & 1048575;
        if (j10 != 1048575) {
            return (NkLCk.oZ7qYn(obj, j10) & (1 << (iGA0EO >>> 20))) != 0;
        }
        int iEgsKh = egsKh(i10);
        long j11 = iEgsKh & 1048575;
        switch (z3luKc(iEgsKh)) {
            case 0:
                return Double.doubleToRawLongBits(NkLCk.osx7Pl0E(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(NkLCk.dUI84(obj, j11)) != 0;
            case 2:
                return NkLCk.rjljd6i(obj, j11) != 0;
            case 3:
                return NkLCk.rjljd6i(obj, j11) != 0;
            case 4:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 5:
                return NkLCk.rjljd6i(obj, j11) != 0;
            case 6:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 7:
                return NkLCk.nyeBEo(obj, j11);
            case 8:
                Object objQLLw0g = NkLCk.qLLw0g(obj, j11);
                if (objQLLw0g instanceof String) {
                    return !((String) objQLLw0g).isEmpty();
                }
                if (objQLLw0g instanceof CPitRVD) {
                    return !CPitRVD.zzb.equals(objQLLw0g);
                }
                throw new IllegalArgumentException();
            case 9:
                return NkLCk.qLLw0g(obj, j11) != null;
            case 10:
                return !CPitRVD.zzb.equals(NkLCk.qLLw0g(obj, j11));
            case 11:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 12:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 13:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 14:
                return NkLCk.rjljd6i(obj, j11) != 0;
            case 15:
                return NkLCk.oZ7qYn(obj, j11) != 0;
            case 16:
                return NkLCk.rjljd6i(obj, j11) != 0;
            case 17:
                return NkLCk.qLLw0g(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void mTWLV(Object obj, int i10, int i11, Object obj2) {
        uTIfLNK0.putObject(obj, egsKh(i11) & 1048575, obj2);
        uYRSwDm(obj, i10, i11);
    }

    public final Object myMyVU(int i10) {
        int i11 = i10 / 3;
        return this.aXYSYCVY[i11 + i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void oZ7qYn(Object obj, byte[] bArr, int i10, int i11, B7egvu b7egvu) {
        eImdmIyv(obj, bArr, i10, i11, 0, b7egvu);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void osx7Pl0E(Object obj, Object obj2) {
        zPJpxWz(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            int iEgsKh = egsKh(i10);
            int i11 = 1048575 & iEgsKh;
            int[] iArr = this.eszJ2B0a;
            int iZ3luKc = z3luKc(iEgsKh);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iZ3luKc) {
                case 0:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.oyaOvpOs(obj, j10, NkLCk.osx7Pl0E(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 1:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.n84TFkA9(obj, j10, NkLCk.dUI84(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 2:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.sMxPLer(obj, j10, NkLCk.rjljd6i(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 3:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.sMxPLer(obj, j10, NkLCk.rjljd6i(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 4:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 5:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.sMxPLer(obj, j10, NkLCk.rjljd6i(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 6:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 7:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.jAM6dcNA(obj, j10, NkLCk.nyeBEo(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 8:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.c1pvtY(obj, j10, NkLCk.qLLw0g(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 9:
                    qLLw0g(obj, obj2, i10);
                    break;
                case 10:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.c1pvtY(obj, j10, NkLCk.qLLw0g(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 11:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 12:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 13:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 14:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.sMxPLer(obj, j10, NkLCk.rjljd6i(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 15:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.bsO5Vo(obj, j10, NkLCk.oZ7qYn(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 16:
                    if (jAM6dcNA(obj2, i10)) {
                        NkLCk.sMxPLer(obj, j10, NkLCk.rjljd6i(obj2, j10));
                        uTIfLNK0(obj, i10);
                    }
                    break;
                case 17:
                    qLLw0g(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    QeEV5ji qeEV5jiRtsRj = (QeEV5ji) NkLCk.qLLw0g(obj, j10);
                    QeEV5ji qeEV5ji = (QeEV5ji) NkLCk.qLLw0g(obj2, j10);
                    int size = qeEV5jiRtsRj.size();
                    int size2 = qeEV5ji.size();
                    if (size > 0 && size2 > 0) {
                        if (!qeEV5jiRtsRj.eszJ2B0a()) {
                            qeEV5jiRtsRj = qeEV5jiRtsRj.rtsRj(size2 + size);
                        }
                        qeEV5jiRtsRj.addAll(qeEV5ji);
                    }
                    if (size > 0) {
                        qeEV5ji = qeEV5jiRtsRj;
                    }
                    NkLCk.c1pvtY(obj, j10, qeEV5ji);
                    break;
                case 50:
                    NrgHOGN nrgHOGN = AM305.eszJ2B0a;
                    NkLCk.c1pvtY(obj, j10, DfHk7.eszJ2B0a(NkLCk.qLLw0g(obj, j10), NkLCk.qLLw0g(obj2, j10)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (bsO5Vo(obj2, i12, i10)) {
                        NkLCk.c1pvtY(obj, j10, NkLCk.qLLw0g(obj2, j10));
                        uYRSwDm(obj, i12, i10);
                    }
                    break;
                case 60:
                    q1ORKN(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (bsO5Vo(obj2, i12, i10)) {
                        NkLCk.c1pvtY(obj, j10, NkLCk.qLLw0g(obj2, j10));
                        uYRSwDm(obj, i12, i10);
                    }
                    break;
                case 68:
                    q1ORKN(obj, obj2, i10);
                    break;
            }
        }
        AM305.n84TFkA9(this.zPJpxWz, obj, obj2);
        if (this.osx7Pl0E) {
            AM305.oyaOvpOs(this.qLLw0g, obj, obj2);
        }
    }

    public final void q1ORKN(Object obj, Object obj2, int i10) {
        int i11 = this.eszJ2B0a[i10];
        if (bsO5Vo(obj2, i11, i10)) {
            int iEgsKh = egsKh(i10) & 1048575;
            Unsafe unsafe = uTIfLNK0;
            long j10 = iEgsKh;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.eszJ2B0a[i10] + " is present but null: " + obj2.toString());
            }
            SUkpKn2 sUkpKn2F4bPf = f4bPf(i10);
            if (!bsO5Vo(obj, i11, i10)) {
                if (n84TFkA9(object)) {
                    Object objELbhX59K = sUkpKn2F4bPf.eLbhX59K();
                    sUkpKn2F4bPf.osx7Pl0E(objELbhX59K, object);
                    unsafe.putObject(obj, j10, objELbhX59K);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                uYRSwDm(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!n84TFkA9(object2)) {
                Object objELbhX59K2 = sUkpKn2F4bPf.eLbhX59K();
                sUkpKn2F4bPf.osx7Pl0E(objELbhX59K2, object2);
                unsafe.putObject(obj, j10, objELbhX59K2);
                object2 = objELbhX59K2;
            }
            sUkpKn2F4bPf.osx7Pl0E(object2, object);
        }
    }

    public final void qLLw0g(Object obj, Object obj2, int i10) {
        if (jAM6dcNA(obj2, i10)) {
            int iEgsKh = egsKh(i10) & 1048575;
            Unsafe unsafe = uTIfLNK0;
            long j10 = iEgsKh;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.eszJ2B0a[i10] + " is present but null: " + obj2.toString());
            }
            SUkpKn2 sUkpKn2F4bPf = f4bPf(i10);
            if (!jAM6dcNA(obj, i10)) {
                if (n84TFkA9(object)) {
                    Object objELbhX59K = sUkpKn2F4bPf.eLbhX59K();
                    sUkpKn2F4bPf.osx7Pl0E(objELbhX59K, object);
                    unsafe.putObject(obj, j10, objELbhX59K);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                uTIfLNK0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!n84TFkA9(object2)) {
                Object objELbhX59K2 = sUkpKn2F4bPf.eLbhX59K();
                sUkpKn2F4bPf.osx7Pl0E(objELbhX59K2, object2);
                unsafe.putObject(obj, j10, objELbhX59K2);
                object2 = objELbhX59K2;
            }
            sUkpKn2F4bPf.osx7Pl0E(object2, object);
        }
    }

    public final boolean rJCQt16(Object obj, Object obj2, int i10) {
        return jAM6dcNA(obj, i10) == jAM6dcNA(obj2, i10);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3 A[LOOP:1: B:45:0x00a2->B:50:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final boolean rjljd6i(Object obj) {
        int i10;
        int i11;
        List list;
        SUkpKn2 sUkpKn2F4bPf;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i13 < this.oZ7qYn) {
            int[] iArr = this.dUI84;
            int[] iArr2 = this.eszJ2B0a;
            int i16 = iArr[i13];
            int i17 = iArr2[i16];
            int iEgsKh = egsKh(i16);
            int i18 = this.eszJ2B0a[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i15) {
                if (i19 != 1048575) {
                    i14 = uTIfLNK0.getInt(obj, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                i10 = i15;
                i11 = i14;
            }
            Object obj2 = obj;
            if ((268435456 & iEgsKh) != 0 && !rtsRj(obj2, i16, i10, i11, i20)) {
                return false;
            }
            int iZ3luKc = z3luKc(iEgsKh);
            if (iZ3luKc == 9 || iZ3luKc == 17) {
                if (rtsRj(obj2, i16, i10, i11, i20) && !oyaOvpOs(obj2, iEgsKh, f4bPf(i16))) {
                    return false;
                }
            } else if (iZ3luKc == 27) {
                list = (List) NkLCk.qLLw0g(obj2, iEgsKh & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    sUkpKn2F4bPf = f4bPf(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!sUkpKn2F4bPf.rjljd6i(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iZ3luKc == 60 || iZ3luKc == 68) {
                if (bsO5Vo(obj2, i17, i16) && !oyaOvpOs(obj2, iEgsKh, f4bPf(i16))) {
                    return false;
                }
            } else if (iZ3luKc == 49) {
                list = (List) NkLCk.qLLw0g(obj2, iEgsKh & 1048575);
                if (list.isEmpty()) {
                    sUkpKn2F4bPf = f4bPf(i16);
                    while (i12 < list.size()) {
                        if (!sUkpKn2F4bPf.rjljd6i(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZ3luKc == 50 && !((JnxaAci) NkLCk.qLLw0g(obj2, iEgsKh & 1048575)).isEmpty()) {
                android.support.v4.media.MY3jR.eszJ2B0a(myMyVU(i16));
                throw null;
            }
            i13++;
            obj = obj2;
            i15 = i10;
            i14 = i11;
        }
        return !this.osx7Pl0E || ((XaeRKn) obj).zzb.qLLw0g();
    }

    public final boolean rtsRj(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return jAM6dcNA(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    public final Object sgXstV(Object obj, int i10) {
        SUkpKn2 sUkpKn2F4bPf = f4bPf(i10);
        int iEgsKh = egsKh(i10) & 1048575;
        if (!jAM6dcNA(obj, i10)) {
            return sUkpKn2F4bPf.eLbhX59K();
        }
        Object object = uTIfLNK0.getObject(obj, iEgsKh);
        if (n84TFkA9(object)) {
            return object;
        }
        Object objELbhX59K = sUkpKn2F4bPf.eLbhX59K();
        if (object != null) {
            sUkpKn2F4bPf.osx7Pl0E(objELbhX59K, object);
        }
        return objELbhX59K;
    }

    public final void uTIfLNK0(Object obj, int i10) {
        int iGA0EO = gA0EO(i10);
        long j10 = 1048575 & iGA0EO;
        if (j10 == 1048575) {
            return;
        }
        NkLCk.bsO5Vo(obj, j10, (1 << (iGA0EO >>> 20)) | NkLCk.oZ7qYn(obj, j10));
    }

    public final void uYRSwDm(Object obj, int i10, int i11) {
        NkLCk.bsO5Vo(obj, gA0EO(i11) & 1048575, i10);
    }

    public final Object ydGaB1bU(Object obj, int i10, int i11) {
        SUkpKn2 sUkpKn2F4bPf = f4bPf(i11);
        if (!bsO5Vo(obj, i10, i11)) {
            return sUkpKn2F4bPf.eLbhX59K();
        }
        Object object = uTIfLNK0.getObject(obj, egsKh(i11) & 1048575);
        if (n84TFkA9(object)) {
            return object;
        }
        Object objELbhX59K = sUkpKn2F4bPf.eLbhX59K();
        if (object != null) {
            sUkpKn2F4bPf.osx7Pl0E(objELbhX59K, object);
        }
        return objELbhX59K;
    }

    public final void yxejkub(Object obj, int i10, Object obj2) {
        uTIfLNK0.putObject(obj, egsKh(i10) & 1048575, obj2);
        uTIfLNK0(obj, i10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void zDWsfFRp(Object obj) {
        if (n84TFkA9(obj)) {
            if (obj instanceof MkXy0K3) {
                MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
                mkXy0K3.nyeBEo(IntCompanionObject.MAX_VALUE);
                mkXy0K3.zza = 0;
                mkXy0K3.mK94T();
            }
            int[] iArr = this.eszJ2B0a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iEgsKh = egsKh(i10);
                int i11 = 1048575 & iEgsKh;
                int iZ3luKc = z3luKc(iEgsKh);
                long j10 = i11;
                if (iZ3luKc != 9) {
                    if (iZ3luKc != 60 && iZ3luKc != 68) {
                        switch (iZ3luKc) {
                            case 17:
                                if (jAM6dcNA(obj, i10)) {
                                    f4bPf(i10).zDWsfFRp(uTIfLNK0.getObject(obj, j10));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((QeEV5ji) NkLCk.qLLw0g(obj, j10)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = uTIfLNK0;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((JnxaAci) object).zzc();
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (bsO5Vo(obj, this.eszJ2B0a[i10], i10)) {
                        f4bPf(i10).zDWsfFRp(uTIfLNK0.getObject(obj, j10));
                    }
                } else if (jAM6dcNA(obj, i10)) {
                    f4bPf(i10).zDWsfFRp(uTIfLNK0.getObject(obj, j10));
                }
            }
            this.zPJpxWz.eszJ2B0a(obj);
            if (this.osx7Pl0E) {
                this.qLLw0g.eszJ2B0a(obj);
            }
        }
    }
}
