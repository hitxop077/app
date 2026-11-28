package com.google.protobuf;

import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f implements KpPYc30 {
    public static final int[] jAM6dcNA = new int[0];
    public static final Unsafe rtsRj = Ctz0A.egsKh();
    public final Object[] aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final BgOcqi ivfTYNl;
    public final Gyx10a mTWLV;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final UvR31Td rJCQt16;
    public final boolean rjljd6i;
    public final ZQB7k uTIfLNK0;
    public final AfGFIA uYRSwDm;
    public final AjKBk yxejkub;
    public final int zDWsfFRp;
    public final int[] zPJpxWz;

    public ECK8f(int[] iArr, Object[] objArr, int i10, int i11, BgOcqi bgOcqi, boolean z10, boolean z11, int[] iArr2, int i12, int i13, ZQB7k zQB7k, AfGFIA afGFIA, AjKBk ajKBk, Gyx10a gyx10a, UvR31Td uvR31Td) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.dUI84 = bgOcqi instanceof H8UuVVi;
        this.oZ7qYn = z10;
        this.osx7Pl0E = gyx10a != null && gyx10a.ivfTYNl(bgOcqi);
        this.rjljd6i = z11;
        this.zPJpxWz = iArr2;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = zQB7k;
        this.uYRSwDm = afGFIA;
        this.yxejkub = ajKBk;
        this.mTWLV = gyx10a;
        this.ivfTYNl = bgOcqi;
        this.rJCQt16 = uvR31Td;
    }

    public static int ajI4U(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static long akPTh9t(Object obj, long j10) {
        return ((Long) Ctz0A.z3luKc(obj, j10)).longValue();
    }

    public static boolean bzHsCEa(Object obj, long j10) {
        return ((Boolean) Ctz0A.z3luKc(obj, j10)).booleanValue();
    }

    public static int c1pvtY(Object obj, long j10) {
        return Ctz0A.wtGiK9b(obj, j10);
    }

    public static List ceTXybVl(Object obj, long j10) {
        return (List) Ctz0A.z3luKc(obj, j10);
    }

    public static long d3penA(Object obj, long j10) {
        return Ctz0A.gA0EO(obj, j10);
    }

    public static boolean eImdmIyv(int i10) {
        return (i10 & 536870912) != 0;
    }

    public static boolean egsKh(int i10) {
        return (i10 & 268435456) != 0;
    }

    public static boolean gA0EO(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof H8UuVVi) {
            return ((H8UuVVi) obj).f4bPf();
        }
        return true;
    }

    public static long gOqrBax(int i10) {
        return i10 & 1048575;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x0278  */
    /* JADX WARN: Code duplicated, block: B:176:0x0365  */
    public static ECK8f hOK23P5(CuakH3s9 cuakH3s9, ZQB7k zQB7k, AfGFIA afGFIA, AjKBk ajKBk, Gyx10a gyx10a, UvR31Td uvR31Td) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int i27;
        Field fieldOFBLnx7;
        char cCharAt9;
        int i28;
        int i29;
        Object obj;
        Field fieldOFBLnx8;
        int i30;
        Object obj2;
        Field fieldOFBLnx9;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        boolean z10 = cuakH3s9.eLbhX59K() == Db8eU7XV.PROTO3;
        String strIvfTYNl = cuakH3s9.ivfTYNl();
        int length = strIvfTYNl.length();
        char c10 = 55296;
        if (strIvfTYNl.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i10 = i35 + 1;
                if (strIvfTYNl.charAt(i35) < 55296) {
                    break;
                }
                i35 = i10;
            }
        } else {
            i10 = 1;
        }
        int i36 = i10 + 1;
        int iCharAt5 = strIvfTYNl.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i37 = iCharAt5 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strIvfTYNl.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt5 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = jAM6dcNA;
            i13 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt6 = strIvfTYNl.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i21 = i39 + 1;
                    cCharAt8 = strIvfTYNl.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i21;
                }
                iCharAt6 = i40 | (cCharAt8 << i41);
                i39 = i21;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strIvfTYNl.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i20 = i42 + 1;
                    cCharAt7 = strIvfTYNl.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i20;
                }
                iCharAt7 = i43 | (cCharAt7 << i44);
                i42 = i20;
            }
            int i45 = i42 + 1;
            iCharAt = strIvfTYNl.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i19 = i45 + 1;
                    cCharAt6 = strIvfTYNl.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i19;
                }
                iCharAt = i46 | (cCharAt6 << i47);
                i45 = i19;
            }
            int i48 = i45 + 1;
            iCharAt2 = strIvfTYNl.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i18 = i48 + 1;
                    cCharAt5 = strIvfTYNl.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i18;
                }
                iCharAt2 = i49 | (cCharAt5 << i50);
                i48 = i18;
            }
            int i51 = i48 + 1;
            iCharAt3 = strIvfTYNl.charAt(i48);
            if (iCharAt3 >= 55296) {
                int i52 = iCharAt3 & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt4 = strIvfTYNl.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt3 = i52 | (cCharAt4 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strIvfTYNl.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt3 = strIvfTYNl.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt8 = i55 | (cCharAt3 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strIvfTYNl.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i15 = i57 + 1;
                    cCharAt2 = strIvfTYNl.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i15;
                }
                iCharAt9 = i58 | (cCharAt2 << i59);
                i57 = i15;
            }
            int i60 = i57 + 1;
            iCharAt4 = strIvfTYNl.charAt(i57);
            if (iCharAt4 >= 55296) {
                int i61 = iCharAt4 & 8191;
                int i62 = 13;
                while (true) {
                    i14 = i60 + 1;
                    cCharAt = strIvfTYNl.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i14;
                }
                iCharAt4 = i61 | (cCharAt << i62);
                i60 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = (iCharAt6 * 2) + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i36 = i60;
        }
        Unsafe unsafe = rtsRj;
        Object[] objArrZDWsfFRp = cuakH3s9.zDWsfFRp();
        Class<?> cls = cuakH3s9.aXYSYCVY().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i63 = i12 + iCharAt4;
        int i64 = i63;
        int i65 = iCharAt4;
        int i66 = 0;
        int i67 = 0;
        while (i36 < length) {
            int i68 = i36 + 1;
            int iCharAt10 = strIvfTYNl.charAt(i36);
            if (iCharAt10 >= c10) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    cCharAt12 = strIvfTYNl.charAt(i70);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i22 = i33;
            } else {
                i22 = i68;
            }
            int i72 = i22 + 1;
            int iCharAt11 = strIvfTYNl.charAt(i22);
            if (iCharAt11 >= c10) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    cCharAt11 = strIvfTYNl.charAt(i74);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                    length = i23;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i24 = i32;
            } else {
                i23 = length;
                i24 = i72;
            }
            int i76 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i77 = iCharAt10;
            if (i76 >= 51) {
                int i78 = i24 + 1;
                int iCharAt12 = strIvfTYNl.charAt(i24);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = 13;
                    while (true) {
                        i31 = i78 + 1;
                        cCharAt10 = strIvfTYNl.charAt(i78);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i78 = i31;
                        c11 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i80);
                    i78 = i31;
                }
                int i81 = i76 - 51;
                int i82 = iCharAt12;
                if (i81 == 9 || i81 == 17) {
                    i28 = i11 + 1;
                    objArr[((i67 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                } else {
                    if (i81 == 12 && !z10) {
                        i28 = i11 + 1;
                        objArr[((i67 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                    }
                    i29 = i82 * 2;
                    obj = objArrZDWsfFRp[i29];
                    if (obj instanceof Field) {
                        fieldOFBLnx8 = (Field) obj;
                    } else {
                        fieldOFBLnx8 = oFBLnx7(cls, (String) obj);
                        objArrZDWsfFRp[i29] = fieldOFBLnx8;
                    }
                    int i83 = i78;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldOFBLnx8);
                    i30 = i29 + 1;
                    obj2 = objArrZDWsfFRp[i30];
                    if (obj2 instanceof Field) {
                        fieldOFBLnx9 = (Field) obj2;
                    } else {
                        fieldOFBLnx9 = oFBLnx7(cls, (String) obj2);
                        objArrZDWsfFRp[i30] = fieldOFBLnx9;
                    }
                    strIvfTYNl = strIvfTYNl;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldOFBLnx9);
                    i36 = i83;
                    i27 = iObjectFieldOffset3;
                    i26 = 0;
                }
                i11 = i28;
                i29 = i82 * 2;
                obj = objArrZDWsfFRp[i29];
                if (obj instanceof Field) {
                    fieldOFBLnx8 = (Field) obj;
                } else {
                    fieldOFBLnx8 = oFBLnx7(cls, (String) obj);
                    objArrZDWsfFRp[i29] = fieldOFBLnx8;
                }
                int i84 = i78;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldOFBLnx8);
                i30 = i29 + 1;
                obj2 = objArrZDWsfFRp[i30];
                if (obj2 instanceof Field) {
                    fieldOFBLnx9 = (Field) obj2;
                } else {
                    fieldOFBLnx9 = oFBLnx7(cls, (String) obj2);
                    objArrZDWsfFRp[i30] = fieldOFBLnx9;
                }
                strIvfTYNl = strIvfTYNl;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldOFBLnx9);
                i36 = i84;
                i27 = iObjectFieldOffset4;
                i26 = 0;
            } else {
                int i85 = i11 + 1;
                Field fieldOFBLnx10 = oFBLnx7(cls, (String) objArrZDWsfFRp[i11]);
                if (i76 == 9 || i76 == 17) {
                    objArr[((i67 / 3) * 2) + 1] = fieldOFBLnx10.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        i11 += 2;
                        objArr[((i67 / 3) * 2) + 1] = objArrZDWsfFRp[i85];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        if (!z10) {
                            i11 += 2;
                            objArr[((i67 / 3) * 2) + 1] = objArrZDWsfFRp[i85];
                        }
                    } else if (i76 == 50) {
                        int i86 = i65 + 1;
                        iArr[i65] = i67;
                        int i87 = (i67 / 3) * 2;
                        int i88 = i11 + 2;
                        objArr[i87] = objArrZDWsfFRp[i85];
                        if ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            objArr[i87 + 1] = objArrZDWsfFRp[i88];
                            i11 += 3;
                        } else {
                            i11 = i88;
                        }
                        i65 = i86;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldOFBLnx10);
                    if ((iCharAt11 & 4096) == 4096 || i76 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i24;
                        i26 = 0;
                    } else {
                        int i89 = i24 + 1;
                        int iCharAt13 = strIvfTYNl.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i90 = iCharAt13 & 8191;
                            int i91 = 13;
                            while (true) {
                                i25 = i89 + 1;
                                cCharAt9 = strIvfTYNl.charAt(i89);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i90 |= (cCharAt9 & 8191) << i91;
                                i91 += 13;
                                i89 = i25;
                            }
                            iCharAt13 = i90 | (cCharAt9 << i91);
                        } else {
                            i25 = i89;
                        }
                        int i92 = (i13 * 2) + (iCharAt13 / 32);
                        Object obj3 = objArrZDWsfFRp[i92];
                        if (obj3 instanceof Field) {
                            fieldOFBLnx7 = (Field) obj3;
                        } else {
                            fieldOFBLnx7 = oFBLnx7(cls, (String) obj3);
                            objArrZDWsfFRp[i92] = fieldOFBLnx7;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldOFBLnx7);
                        i26 = iCharAt13 % 32;
                    }
                    if (i76 >= 18 && i76 <= 49) {
                        iArr[i64] = iObjectFieldOffset;
                        i64++;
                    }
                    i27 = iObjectFieldOffset;
                    i36 = i25;
                }
                i11 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldOFBLnx10);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                }
                if (i76 >= 18) {
                    iArr[i64] = iObjectFieldOffset;
                    i64++;
                }
                i27 = iObjectFieldOffset;
                i36 = i25;
            }
            int i93 = i67 + 1;
            iArr4[i67] = i77;
            int i94 = i67 + 2;
            int i95 = iObjectFieldOffset2;
            iArr4[i93] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 << 20) | i27;
            i67 += 3;
            iArr4[i94] = (i26 << 20) | i95;
            iArr3 = iArr4;
            length = i23;
            strIvfTYNl = strIvfTYNl;
            c10 = 55296;
        }
        return new ECK8f(iArr3, objArr, iCharAt, iCharAt2, cuakH3s9.aXYSYCVY(), z10, false, iArr, iCharAt4, i63, zQB7k, afGFIA, ajKBk, gyx10a, uvR31Td);
    }

    public static double jNLC3lHE(Object obj, long j10) {
        return ((Double) Ctz0A.z3luKc(obj, j10)).doubleValue();
    }

    public static float kOOHmYh(Object obj, long j10) {
        return ((Float) Ctz0A.z3luKc(obj, j10)).floatValue();
    }

    public static ECK8f m7KrVcu(Class cls, YcaGN ycaGN, ZQB7k zQB7k, AfGFIA afGFIA, AjKBk ajKBk, Gyx10a gyx10a, UvR31Td uvR31Td) {
        if (ycaGN instanceof CuakH3s9) {
            return hOK23P5((CuakH3s9) ycaGN, zQB7k, afGFIA, ajKBk, gyx10a, uvR31Td);
        }
        android.support.v4.media.MY3jR.eszJ2B0a(ycaGN);
        return rrOpSI(null, zQB7k, afGFIA, ajKBk, gyx10a, uvR31Td);
    }

    public static boolean nyeBEo(Object obj, int i10, KpPYc30 kpPYc30) {
        return kpPYc30.zDWsfFRp(Ctz0A.z3luKc(obj, gOqrBax(i10)));
    }

    public static Field oFBLnx7(Class cls, String str) {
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

    public static void q1ORKN(Object obj) {
        if (gA0EO(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static boolean qLLw0g(Object obj, long j10) {
        return Ctz0A.oyaOvpOs(obj, j10);
    }

    public static float rJCQt16(Object obj, long j10) {
        return Ctz0A.nyeBEo(obj, j10);
    }

    public static ECK8f rrOpSI(ROakya rOakya, ZQB7k zQB7k, AfGFIA afGFIA, AjKBk ajKBk, Gyx10a gyx10a, UvR31Td uvR31Td) {
        throw null;
    }

    public static double uTIfLNK0(Object obj, long j10) {
        return Ctz0A.eTQUrp(obj, j10);
    }

    public static int wZvYQ(Object obj, long j10) {
        return ((Integer) Ctz0A.z3luKc(obj, j10)).intValue();
    }

    public final void aNB31q(Object obj, Object obj2, int i10) {
        int iYRhi0ouT = yRhi0ouT(i10);
        long jGOqrBax = gOqrBax(iYRhi0ouT);
        int iYiLiUsMh = yiLiUsMh(i10);
        switch (ajI4U(iYRhi0ouT)) {
            case 0:
                if (mK94T(obj2, i10)) {
                    Ctz0A.rrOpSI(obj, jGOqrBax, Ctz0A.eTQUrp(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 1:
                if (mK94T(obj2, i10)) {
                    Ctz0A.hOK23P5(obj, jGOqrBax, Ctz0A.nyeBEo(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 2:
                if (mK94T(obj2, i10)) {
                    Ctz0A.gOqrBax(obj, jGOqrBax, Ctz0A.gA0EO(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 3:
                if (mK94T(obj2, i10)) {
                    Ctz0A.gOqrBax(obj, jGOqrBax, Ctz0A.gA0EO(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 4:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 5:
                if (mK94T(obj2, i10)) {
                    Ctz0A.gOqrBax(obj, jGOqrBax, Ctz0A.gA0EO(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 6:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 7:
                if (mK94T(obj2, i10)) {
                    Ctz0A.sgXstV(obj, jGOqrBax, Ctz0A.oyaOvpOs(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 8:
                if (mK94T(obj2, i10)) {
                    Ctz0A.bzHsCEa(obj, jGOqrBax, Ctz0A.z3luKc(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 9:
                sgXstV(obj, obj2, i10);
                break;
            case 10:
                if (mK94T(obj2, i10)) {
                    Ctz0A.bzHsCEa(obj, jGOqrBax, Ctz0A.z3luKc(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 11:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 12:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 13:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 14:
                if (mK94T(obj2, i10)) {
                    Ctz0A.gOqrBax(obj, jGOqrBax, Ctz0A.gA0EO(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 15:
                if (mK94T(obj2, i10)) {
                    Ctz0A.yiLiUsMh(obj, jGOqrBax, Ctz0A.wtGiK9b(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 16:
                if (mK94T(obj2, i10)) {
                    Ctz0A.gOqrBax(obj, jGOqrBax, Ctz0A.gA0EO(obj2, jGOqrBax));
                    gbFHS2(obj, i10);
                }
                break;
            case 17:
                sgXstV(obj, obj2, i10);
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
                this.uYRSwDm.zDWsfFRp(obj, obj2, jGOqrBax);
                break;
            case 50:
                PNhZ1c.gA0EO(this.rJCQt16, obj, obj2, jGOqrBax);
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
                if (z3luKc(obj2, iYiLiUsMh, i10)) {
                    Ctz0A.bzHsCEa(obj, jGOqrBax, Ctz0A.z3luKc(obj2, jGOqrBax));
                    supclA(obj, iYiLiUsMh, i10);
                }
                break;
            case 60:
                ydGaB1bU(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (z3luKc(obj2, iYiLiUsMh, i10)) {
                    Ctz0A.bzHsCEa(obj, jGOqrBax, Ctz0A.z3luKc(obj2, jGOqrBax));
                    supclA(obj, iYiLiUsMh, i10);
                }
                break;
            case 68:
                ydGaB1bU(obj, obj2, i10);
                break;
        }
    }

    @Override // com.google.protobuf.KpPYc30
    public boolean aXYSYCVY(Object obj, Object obj2) {
        int length = this.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!uYRSwDm(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.yxejkub.dUI84(obj).equals(this.yxejkub.dUI84(obj2))) {
            return false;
        }
        if (this.osx7Pl0E) {
            return this.mTWLV.eLbhX59K(obj).equals(this.mTWLV.eLbhX59K(obj2));
        }
        return true;
    }

    public final void asrpyB(AjKBk ajKBk, Object obj, HUwff hUwff) {
        ajKBk.oyaOvpOs(ajKBk.dUI84(obj), hUwff);
    }

    public final void ax4dV(int i10, Object obj, HUwff hUwff) {
        if (obj instanceof String) {
            hUwff.zDWsfFRp(i10, (String) obj);
        } else {
            hUwff.d3penA(i10, (GU39Hcg) obj);
        }
    }

    public final void baBvqf(Object obj, int i10, IJQvNt iJQvNt) {
        if (eImdmIyv(i10)) {
            Ctz0A.bzHsCEa(obj, gOqrBax(i10), iJQvNt.ceTXybVl());
        } else if (this.dUI84) {
            Ctz0A.bzHsCEa(obj, gOqrBax(i10), iJQvNt.z3luKc());
        } else {
            Ctz0A.bzHsCEa(obj, gOqrBax(i10), iJQvNt.oZ7qYn());
        }
    }

    public final int bsO5Vo(Object obj) {
        int iZPJpxWz;
        int iRjljd6i;
        int iFIz14cTt;
        int iM7KrVcu;
        Unsafe unsafe = rtsRj;
        int i10 = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a.length; i11 += 3) {
            int iYRhi0ouT = yRhi0ouT(i11);
            int iAjI4U = ajI4U(iYRhi0ouT);
            int iYiLiUsMh = yiLiUsMh(i11);
            long jGOqrBax = gOqrBax(iYRhi0ouT);
            int i12 = (iAjI4U < JmXmcSi.DOUBLE_LIST_PACKED.id() || iAjI4U > JmXmcSi.SINT64_LIST_PACKED.id()) ? 0 : this.eszJ2B0a[i11 + 2] & 1048575;
            switch (iAjI4U) {
                case 0:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.zPJpxWz(iYiLiUsMh, 0.0d);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 1:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.jAM6dcNA(iYiLiUsMh, 0.0f);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 2:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.eImdmIyv(iYiLiUsMh, Ctz0A.gA0EO(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 3:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.rrOpSI(iYiLiUsMh, Ctz0A.gA0EO(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 4:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.sMxPLer(iYiLiUsMh, Ctz0A.wtGiK9b(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 5:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.mTWLV(iYiLiUsMh, 0L);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 6:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.uYRSwDm(iYiLiUsMh, 0);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 7:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.ivfTYNl(iYiLiUsMh, true);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 8:
                    if (mK94T(obj, i11)) {
                        Object objZ3luKc = Ctz0A.z3luKc(obj, jGOqrBax);
                        iZPJpxWz = objZ3luKc instanceof GU39Hcg ? Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) objZ3luKc) : Lx1jI.ydGaB1bU(iYiLiUsMh, (String) objZ3luKc);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 9:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = PNhZ1c.yxejkub(iYiLiUsMh, Ctz0A.z3luKc(obj, jGOqrBax), oyaOvpOs(i11));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 10:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 11:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.sVizei(iYiLiUsMh, Ctz0A.wtGiK9b(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 12:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.q1ORKN(iYiLiUsMh, Ctz0A.wtGiK9b(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 13:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.fk0tr(iYiLiUsMh, 0);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 14:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.egsKh(iYiLiUsMh, 0L);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 15:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.d3penA(iYiLiUsMh, Ctz0A.wtGiK9b(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 16:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.myMyVU(iYiLiUsMh, Ctz0A.gA0EO(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 17:
                    if (mK94T(obj, i11)) {
                        iZPJpxWz = Lx1jI.oyaOvpOs(iYiLiUsMh, (BgOcqi) Ctz0A.z3luKc(obj, jGOqrBax), oyaOvpOs(i11));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 18:
                    iZPJpxWz = PNhZ1c.oZ7qYn(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 19:
                    iZPJpxWz = PNhZ1c.osx7Pl0E(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 20:
                    iZPJpxWz = PNhZ1c.uTIfLNK0(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 21:
                    iZPJpxWz = PNhZ1c.c1pvtY(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 22:
                    iZPJpxWz = PNhZ1c.qLLw0g(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 23:
                    iZPJpxWz = PNhZ1c.oZ7qYn(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 24:
                    iZPJpxWz = PNhZ1c.osx7Pl0E(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 25:
                    iZPJpxWz = PNhZ1c.eszJ2B0a(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 26:
                    iZPJpxWz = PNhZ1c.n84TFkA9(iYiLiUsMh, ceTXybVl(obj, jGOqrBax));
                    i10 += iZPJpxWz;
                    break;
                case 27:
                    iZPJpxWz = PNhZ1c.mTWLV(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), oyaOvpOs(i11));
                    i10 += iZPJpxWz;
                    break;
                case 28:
                    iZPJpxWz = PNhZ1c.eLbhX59K(iYiLiUsMh, ceTXybVl(obj, jGOqrBax));
                    i10 += iZPJpxWz;
                    break;
                case 29:
                    iZPJpxWz = PNhZ1c.bsO5Vo(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 30:
                    iZPJpxWz = PNhZ1c.zDWsfFRp(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 31:
                    iZPJpxWz = PNhZ1c.osx7Pl0E(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 32:
                    iZPJpxWz = PNhZ1c.oZ7qYn(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 33:
                    iZPJpxWz = PNhZ1c.rJCQt16(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 34:
                    iZPJpxWz = PNhZ1c.rtsRj(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), false);
                    i10 += iZPJpxWz;
                    break;
                case 35:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 36:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 37:
                    iRjljd6i = PNhZ1c.uYRSwDm((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 38:
                    iRjljd6i = PNhZ1c.eImdmIyv((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 39:
                    iRjljd6i = PNhZ1c.q1ORKN((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 40:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 41:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 42:
                    iRjljd6i = PNhZ1c.aXYSYCVY((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 43:
                    iRjljd6i = PNhZ1c.sMxPLer((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 44:
                    iRjljd6i = PNhZ1c.ivfTYNl((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 45:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 46:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 47:
                    iRjljd6i = PNhZ1c.jAM6dcNA((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 48:
                    iRjljd6i = PNhZ1c.oyaOvpOs((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        iZPJpxWz = iFIz14cTt + iM7KrVcu + iRjljd6i;
                        i10 += iZPJpxWz;
                    }
                    break;
                case 49:
                    iZPJpxWz = PNhZ1c.zPJpxWz(iYiLiUsMh, ceTXybVl(obj, jGOqrBax), oyaOvpOs(i11));
                    i10 += iZPJpxWz;
                    break;
                case 50:
                    iZPJpxWz = this.rJCQt16.zDWsfFRp(iYiLiUsMh, Ctz0A.z3luKc(obj, jGOqrBax), rtsRj(i11));
                    i10 += iZPJpxWz;
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.zPJpxWz(iYiLiUsMh, 0.0d);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.jAM6dcNA(iYiLiUsMh, 0.0f);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.eImdmIyv(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.rrOpSI(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.sMxPLer(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.mTWLV(iYiLiUsMh, 0L);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.uYRSwDm(iYiLiUsMh, 0);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.ivfTYNl(iYiLiUsMh, true);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        Object objZ3luKc2 = Ctz0A.z3luKc(obj, jGOqrBax);
                        iZPJpxWz = objZ3luKc2 instanceof GU39Hcg ? Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) objZ3luKc2) : Lx1jI.ydGaB1bU(iYiLiUsMh, (String) objZ3luKc2);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = PNhZ1c.yxejkub(iYiLiUsMh, Ctz0A.z3luKc(obj, jGOqrBax), oyaOvpOs(i11));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.sVizei(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.q1ORKN(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.fk0tr(iYiLiUsMh, 0);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.egsKh(iYiLiUsMh, 0L);
                        i10 += iZPJpxWz;
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.d3penA(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.myMyVU(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i10 += iZPJpxWz;
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, i11)) {
                        iZPJpxWz = Lx1jI.oyaOvpOs(iYiLiUsMh, (BgOcqi) Ctz0A.z3luKc(obj, jGOqrBax), oyaOvpOs(i11));
                        i10 += iZPJpxWz;
                    }
                    break;
            }
        }
        return i10 + sMxPLer(this.yxejkub, obj);
    }

    public final int cn2fu(int i10, int i11) {
        int length = (this.eszJ2B0a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iYiLiUsMh = yiLiUsMh(i13);
            if (i10 == iYiLiUsMh) {
                return i13;
            }
            if (i10 < iYiLiUsMh) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.KpPYc30
    public Object dUI84() {
        return this.uTIfLNK0.eszJ2B0a(this.ivfTYNl);
    }

    public final void dhljW(Object obj, long j10, IJQvNt iJQvNt, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) {
        iJQvNt.sgXstV(this.uYRSwDm.ivfTYNl(obj, j10), kpPYc30, vI3TfJlk);
    }

    public final void e13FQ6(Object obj, int i10, int i11, Object obj2) {
        rtsRj.putObject(obj, gOqrBax(yRhi0ouT(i11)), obj2);
        supclA(obj, i10, i11);
    }

    @Override // com.google.protobuf.KpPYc30
    public int eLbhX59K(Object obj) {
        int i10;
        int iOsx7Pl0E;
        int length = this.eszJ2B0a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iYRhi0ouT = yRhi0ouT(i12);
            int iYiLiUsMh = yiLiUsMh(i12);
            long jGOqrBax = gOqrBax(iYRhi0ouT);
            int iHashCode = 37;
            switch (ajI4U(iYRhi0ouT)) {
                case 0:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Double.doubleToLongBits(Ctz0A.eTQUrp(obj, jGOqrBax)));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Float.floatToIntBits(Ctz0A.nyeBEo(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Ctz0A.gA0EO(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Ctz0A.gA0EO(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Ctz0A.gA0EO(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.eLbhX59K(Ctz0A.oyaOvpOs(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ((String) Ctz0A.z3luKc(obj, jGOqrBax)).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 9:
                    Object objZ3luKc = Ctz0A.z3luKc(obj, jGOqrBax);
                    if (objZ3luKc != null) {
                        iHashCode = objZ3luKc.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Ctz0A.gA0EO(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.wtGiK9b(obj, jGOqrBax);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Ctz0A.gA0EO(obj, jGOqrBax));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 17:
                    Object objZ3luKc2 = Ctz0A.z3luKc(obj, jGOqrBax);
                    if (objZ3luKc2 != null) {
                        iHashCode = objZ3luKc2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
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
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(Double.doubleToLongBits(jNLC3lHE(obj, jGOqrBax)));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Float.floatToIntBits(kOOHmYh(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(akPTh9t(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(akPTh9t(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(akPTh9t(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.eLbhX59K(bzHsCEa(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ((String) Ctz0A.z3luKc(obj, jGOqrBax)).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(akPTh9t(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = wZvYQ(obj, jGOqrBax);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(akPTh9t(obj, jGOqrBax));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Ctz0A.z3luKc(obj, jGOqrBax).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.yxejkub.dUI84(obj).hashCode();
        return this.osx7Pl0E ? (iHashCode2 * 53) + this.mTWLV.eLbhX59K(obj).hashCode() : iHashCode2;
    }

    public final boolean eTQUrp(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return mK94T(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    @Override // com.google.protobuf.KpPYc30
    public void eszJ2B0a(Object obj, Object obj2) {
        q1ORKN(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            aNB31q(obj, obj2, i10);
        }
        PNhZ1c.fk0tr(this.yxejkub, obj, obj2);
        if (this.osx7Pl0E) {
            PNhZ1c.jdF33N(this.mTWLV, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:240:0x06f8 A[Catch: all -> 0x0719, TRY_LEAVE, TryCatch #30 {all -> 0x0719, blocks: (B:238:0x06f2, B:240:0x06f8, B:251:0x071d, B:252:0x0722), top: B:297:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0705 A[LOOP:2: B:243:0x0701->B:245:0x0705, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:250:0x071b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x071d A[Catch: all -> 0x0719, TRY_ENTER, TryCatch #30 {all -> 0x0719, blocks: (B:238:0x06f2, B:240:0x06f8, B:251:0x071d, B:252:0x0722), top: B:297:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x072f A[LOOP:3: B:255:0x072b->B:257:0x072f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x0752 A[LOOP:4: B:265:0x074e->B:267:0x0752, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:270:0x0765  */
    /* JADX WARN: Code duplicated, block: B:327:0x06fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0728 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[RETURN, SYNTHETIC] */
    public final void f4bPf(AjKBk ajKBk, Gyx10a gyx10a, Object obj, IJQvNt iJQvNt, VI3TfJlk vI3TfJlk) throws Throwable {
        Object obj2;
        int i10;
        Object objYxejkub;
        AjKBk ajKBk2;
        ECK8f eCK8f;
        Object obj3;
        Object objOsx7Pl0E;
        AjKBk ajKBk3;
        Gyx10a gyx10a2;
        Object objAXYSYCVY;
        AjKBk ajKBk4;
        int i11;
        Object objYxejkub2;
        int i12;
        IJQvNt iJQvNt2;
        ECK8f eCK8f2;
        Object obj4;
        Object obj5;
        ECK8f eCK8f3 = this;
        VI3TfJlk vI3TfJlk2 = vI3TfJlk;
        AXWzg4r aXWzg4rZDWsfFRp = null;
        Object objDUI84 = null;
        while (true) {
            try {
                int iUYRSwDm = iJQvNt.uYRSwDm();
                int iOqgjooY = eCK8f3.oqgjooY(iUYRSwDm);
                if (iOqgjooY >= 0) {
                    obj3 = obj;
                    vI3TfJlk = vI3TfJlk2;
                    objOsx7Pl0E = objDUI84;
                    ajKBk3 = ajKBk;
                    IJQvNt iJQvNt3 = iJQvNt;
                    try {
                        int iYRhi0ouT = eCK8f3.yRhi0ouT(iOqgjooY);
                        try {
                            switch (ajI4U(iYRhi0ouT)) {
                                case 0:
                                    Ctz0A.rrOpSI(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.readDouble());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 1:
                                    Ctz0A.hOK23P5(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.readFloat());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 2:
                                    Ctz0A.gOqrBax(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.oyaOvpOs());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 3:
                                    Ctz0A.gOqrBax(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.zPJpxWz());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 4:
                                    Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.nyeBEo());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 5:
                                    Ctz0A.gOqrBax(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.n84TFkA9());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 6:
                                    Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.gA0EO());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 7:
                                    Ctz0A.sgXstV(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.sMxPLer());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 8:
                                    eCK8f3.baBvqf(obj3, iYRhi0ouT, iJQvNt3);
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 9:
                                    BgOcqi bgOcqi = (BgOcqi) eCK8f3.fIz14cTt(obj3, iOqgjooY);
                                    iJQvNt3.myMyVU(bgOcqi, eCK8f3.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                    eCK8f3.qCP0O(obj3, iOqgjooY, bgOcqi);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 10:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.oZ7qYn());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 11:
                                    Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.zDWsfFRp());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 12:
                                    int iIvfTYNl = iJQvNt3.ivfTYNl();
                                    RkdvoZ.RFQ3AA8 rfq3aa8JAM6dcNA = eCK8f3.jAM6dcNA(iOqgjooY);
                                    if (rfq3aa8JAM6dcNA == null || rfq3aa8JAM6dcNA.eszJ2B0a(iIvfTYNl)) {
                                        Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iIvfTYNl);
                                        eCK8f3.gbFHS2(obj3, iOqgjooY);
                                        objDUI84 = objOsx7Pl0E;
                                    } else {
                                        objDUI84 = PNhZ1c.f4bPf(obj3, iUYRSwDm, iIvfTYNl, objOsx7Pl0E, ajKBk3);
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 13:
                                    Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.egsKh());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 14:
                                    Ctz0A.gOqrBax(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.eLbhX59K());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 15:
                                    Ctz0A.yiLiUsMh(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.osx7Pl0E());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 16:
                                    Ctz0A.gOqrBax(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.fk0tr());
                                    eCK8f3.gbFHS2(obj3, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 17:
                                    BgOcqi bgOcqi2 = (BgOcqi) eCK8f3.fIz14cTt(obj3, iOqgjooY);
                                    iJQvNt3.f4bPf(bgOcqi2, eCK8f3.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                    eCK8f3.qCP0O(obj3, iOqgjooY, bgOcqi2);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 18:
                                    iJQvNt3.rtsRj(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 19:
                                    iJQvNt3.mTWLV(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 20:
                                    iJQvNt3.eImdmIyv(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 21:
                                    iJQvNt3.c1pvtY(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 22:
                                    iJQvNt3.q1ORKN(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 23:
                                    iJQvNt3.wtGiK9b(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 24:
                                    iJQvNt3.uTIfLNK0(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 25:
                                    iJQvNt3.dUI84(eCK8f3.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 26:
                                    eCK8f3.zlPyDfl(obj3, iYRhi0ouT, iJQvNt3);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 27:
                                    ajKBk = ajKBk3;
                                    obj2 = obj3;
                                    ECK8f eCK8f4 = eCK8f3;
                                    try {
                                        vI3TfJlk = vI3TfJlk;
                                        try {
                                            eCK8f3.pXVfQS(obj2, iYRhi0ouT, iJQvNt3, eCK8f4.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (PGzD6265.MY3jR unused) {
                                            objDUI84 = objOsx7Pl0E;
                                            try {
                                                if (ajKBk.rJCQt16(iJQvNt3)) {
                                                    if (objDUI84 == null) {
                                                        objDUI84 = ajKBk.osx7Pl0E(obj2);
                                                    }
                                                    if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                        objYxejkub2 = objDUI84;
                                                        for (i11 = eCK8f3.qLLw0g; i11 < eCK8f3.q1ORKN; i11++) {
                                                            objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                        }
                                                        if (objYxejkub2 == null) {
                                                            return;
                                                        }
                                                        ajKBk.yxejkub(obj2, objYxejkub2);
                                                        return;
                                                    }
                                                } else if (!iJQvNt3.rJCQt16()) {
                                                    objYxejkub2 = objDUI84;
                                                    for (i12 = eCK8f3.qLLw0g; i12 < eCK8f3.q1ORKN; i12++) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    ajKBk.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (PGzD6265.MY3jR unused2) {
                                        vI3TfJlk = vI3TfJlk;
                                        eCK8f3 = eCK8f4;
                                        iJQvNt3 = iJQvNt3;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 28:
                                    iJQvNt2 = iJQvNt3;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.jAM6dcNA(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 29:
                                    iJQvNt2 = iJQvNt3;
                                    ajKBk = ajKBk3;
                                    obj2 = obj3;
                                    eCK8f2 = eCK8f3;
                                    try {
                                        try {
                                            iJQvNt2.jdF33N(eCK8f2.uYRSwDm.ivfTYNl(obj2, gOqrBax(iYRhi0ouT)));
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            ajKBk2 = ajKBk;
                                            if (objYxejkub != null) {
                                                ajKBk2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                    } catch (PGzD6265.MY3jR unused3) {
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        iJQvNt3 = iJQvNt2;
                                        if (ajKBk.rJCQt16(iJQvNt3)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = ajKBk.osx7Pl0E(obj2);
                                            }
                                            if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!iJQvNt3.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            ajKBk.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 30:
                                    eCK8f2 = eCK8f3;
                                    obj2 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    try {
                                        List listIvfTYNl = eCK8f2.uYRSwDm.ivfTYNl(obj2, gOqrBax(iYRhi0ouT));
                                        iJQvNt2.mK94T(listIvfTYNl);
                                        obj4 = obj2;
                                        try {
                                            objDUI84 = PNhZ1c.mK94T(obj4, iUYRSwDm, listIvfTYNl, eCK8f2.jAM6dcNA(iOqgjooY), objDUI84, ajKBk);
                                            vI3TfJlk = vI3TfJlk;
                                            eCK8f3 = eCK8f2;
                                        } catch (PGzD6265.MY3jR unused4) {
                                            ajKBk = ajKBk;
                                            obj2 = obj4;
                                            eCK8f3 = eCK8f2;
                                            iJQvNt3 = iJQvNt2;
                                            if (ajKBk.rJCQt16(iJQvNt3)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = ajKBk.osx7Pl0E(obj2);
                                                }
                                                if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    ajKBk.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!iJQvNt3.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj2 = obj4;
                                            ajKBk = ajKBk;
                                            eCK8f3 = eCK8f2;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            ajKBk2 = ajKBk;
                                            if (objYxejkub != null) {
                                                ajKBk2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                        break;
                                    } catch (PGzD6265.MY3jR unused5) {
                                        eCK8f3 = eCK8f2;
                                        iJQvNt3 = iJQvNt2;
                                        if (ajKBk.rJCQt16(iJQvNt3)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = ajKBk.osx7Pl0E(obj2);
                                            }
                                            if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!iJQvNt3.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            ajKBk.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        ajKBk = ajKBk;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 31:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.bsO5Vo(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 32:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.qLLw0g(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 33:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.rjljd6i(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 34:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.aXYSYCVY(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 35:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.rtsRj(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 36:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.mTWLV(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 37:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.eImdmIyv(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 38:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.c1pvtY(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 39:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.q1ORKN(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 40:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.wtGiK9b(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 41:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.uTIfLNK0(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 42:
                                    iJQvNt2 = iJQvNt3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    iJQvNt2.dUI84(eCK8f2.uYRSwDm.ivfTYNl(obj3, gOqrBax(iYRhi0ouT)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 43:
                                    iJQvNt2 = iJQvNt3;
                                    obj2 = obj3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    try {
                                        iJQvNt2.jdF33N(eCK8f2.uYRSwDm.ivfTYNl(obj2, gOqrBax(iYRhi0ouT)));
                                        objOsx7Pl0E = objDUI84;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (PGzD6265.MY3jR unused6) {
                                        eCK8f3 = eCK8f2;
                                        iJQvNt3 = iJQvNt2;
                                        if (ajKBk.rJCQt16(iJQvNt3)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = ajKBk.osx7Pl0E(obj2);
                                            }
                                            if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!iJQvNt3.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            ajKBk.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        ajKBk = ajKBk;
                                        eCK8f3 = eCK8f2;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        ajKBk2 = ajKBk;
                                        if (objYxejkub != null) {
                                            ajKBk2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 44:
                                    eCK8f2 = eCK8f3;
                                    obj4 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    try {
                                        List listIvfTYNl2 = eCK8f2.uYRSwDm.ivfTYNl(obj4, gOqrBax(iYRhi0ouT));
                                        iJQvNt2.mK94T(listIvfTYNl2);
                                        objDUI84 = objOsx7Pl0E;
                                        try {
                                            objDUI84 = PNhZ1c.mK94T(obj4, iUYRSwDm, listIvfTYNl2, eCK8f2.jAM6dcNA(iOqgjooY), objDUI84, ajKBk3);
                                            vI3TfJlk = vI3TfJlk;
                                            eCK8f3 = eCK8f2;
                                        } catch (PGzD6265.MY3jR unused7) {
                                            ajKBk = ajKBk;
                                            obj2 = obj4;
                                            eCK8f3 = eCK8f2;
                                            iJQvNt3 = iJQvNt2;
                                            if (ajKBk.rJCQt16(iJQvNt3)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = ajKBk.osx7Pl0E(obj2);
                                                }
                                                if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    ajKBk.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!iJQvNt3.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            ajKBk = ajKBk;
                                            eCK8f3 = eCK8f2;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            ajKBk2 = ajKBk;
                                            if (objYxejkub != null) {
                                                ajKBk2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                    } catch (PGzD6265.MY3jR unused8) {
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj4;
                                        objDUI84 = objOsx7Pl0E;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 45:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    iJQvNt2.bsO5Vo(eCK8f2.uYRSwDm.ivfTYNl(obj5, gOqrBax(iYRhi0ouT)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 46:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    iJQvNt2.qLLw0g(eCK8f2.uYRSwDm.ivfTYNl(obj5, gOqrBax(iYRhi0ouT)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 47:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    iJQvNt2.rjljd6i(eCK8f2.uYRSwDm.ivfTYNl(obj5, gOqrBax(iYRhi0ouT)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 48:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    iJQvNt2 = iJQvNt3;
                                    ajKBk = ajKBk3;
                                    try {
                                        iJQvNt2.aXYSYCVY(eCK8f2.uYRSwDm.ivfTYNl(obj5, gOqrBax(iYRhi0ouT)));
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (PGzD6265.MY3jR unused9) {
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        iJQvNt3 = iJQvNt2;
                                        if (ajKBk.rJCQt16(iJQvNt3)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = ajKBk.osx7Pl0E(obj2);
                                            }
                                            if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!iJQvNt3.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            ajKBk.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        ajKBk2 = ajKBk;
                                        if (objYxejkub != null) {
                                            ajKBk2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 49:
                                    ajKBk = ajKBk3;
                                    try {
                                        obj2 = obj;
                                        try {
                                            eCK8f3.dhljW(obj2, gOqrBax(iYRhi0ouT), iJQvNt, eCK8f3.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                            eCK8f2 = eCK8f3;
                                            obj5 = obj2;
                                            iJQvNt2 = iJQvNt;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (PGzD6265.MY3jR unused10) {
                                            vI3TfJlk = vI3TfJlk;
                                            iJQvNt3 = iJQvNt;
                                            objDUI84 = objOsx7Pl0E;
                                            if (ajKBk.rJCQt16(iJQvNt3)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = ajKBk.osx7Pl0E(obj2);
                                                }
                                                if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    ajKBk.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!iJQvNt3.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            eCK8f2 = eCK8f3;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            ajKBk2 = ajKBk;
                                            if (objYxejkub != null) {
                                                ajKBk2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                        vI3TfJlk2 = vI3TfJlk;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        eCK8f2 = eCK8f3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        ajKBk2 = ajKBk;
                                        if (objYxejkub != null) {
                                            ajKBk2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    ajKBk = ajKBk3;
                                    try {
                                        try {
                                            eCK8f3.myMyVU(obj3, iOqgjooY, eCK8f3.rtsRj(iOqgjooY), vI3TfJlk, iJQvNt);
                                            vI3TfJlk = vI3TfJlk;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (PGzD6265.MY3jR unused11) {
                                            obj2 = obj;
                                            iJQvNt3 = iJQvNt;
                                            vI3TfJlk = vI3TfJlk;
                                            objDUI84 = objOsx7Pl0E;
                                            if (ajKBk.rJCQt16(iJQvNt3)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = ajKBk.osx7Pl0E(obj2);
                                                }
                                                if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    ajKBk.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!iJQvNt3.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        }
                                        vI3TfJlk2 = vI3TfJlk;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj;
                                    }
                                    break;
                                case 51:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Double.valueOf(iJQvNt3.readDouble()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 52:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Float.valueOf(iJQvNt3.readFloat()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 53:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Long.valueOf(iJQvNt3.oyaOvpOs()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 54:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Long.valueOf(iJQvNt3.zPJpxWz()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 55:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iJQvNt3.nyeBEo()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 56:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Long.valueOf(iJQvNt3.n84TFkA9()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 57:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iJQvNt3.gA0EO()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 58:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Boolean.valueOf(iJQvNt3.sMxPLer()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 59:
                                    eCK8f3.baBvqf(obj3, iYRhi0ouT, iJQvNt3);
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 60:
                                    BgOcqi bgOcqi3 = (BgOcqi) eCK8f3.sVizei(obj3, iUYRSwDm, iOqgjooY);
                                    iJQvNt3.myMyVU(bgOcqi3, eCK8f3.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                    eCK8f3.e13FQ6(obj3, iUYRSwDm, iOqgjooY, bgOcqi3);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 61:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), iJQvNt3.oZ7qYn());
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 62:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iJQvNt3.zDWsfFRp()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 63:
                                    int iIvfTYNl2 = iJQvNt3.ivfTYNl();
                                    RkdvoZ.RFQ3AA8 rfq3aa8JAM6dcNA2 = eCK8f3.jAM6dcNA(iOqgjooY);
                                    if (rfq3aa8JAM6dcNA2 == null || rfq3aa8JAM6dcNA2.eszJ2B0a(iIvfTYNl2)) {
                                        Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iIvfTYNl2));
                                        eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                        objDUI84 = objOsx7Pl0E;
                                    } else {
                                        objDUI84 = PNhZ1c.f4bPf(obj3, iUYRSwDm, iIvfTYNl2, objOsx7Pl0E, ajKBk3);
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 64:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iJQvNt3.egsKh()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 65:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Long.valueOf(iJQvNt3.eLbhX59K()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 66:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Integer.valueOf(iJQvNt3.osx7Pl0E()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 67:
                                    Ctz0A.bzHsCEa(obj3, gOqrBax(iYRhi0ouT), Long.valueOf(iJQvNt3.fk0tr()));
                                    eCK8f3.supclA(obj3, iUYRSwDm, iOqgjooY);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 68:
                                    ajKBk = ajKBk3;
                                    try {
                                        BgOcqi bgOcqi4 = (BgOcqi) eCK8f3.sVizei(obj3, iUYRSwDm, iOqgjooY);
                                        iJQvNt3.f4bPf(bgOcqi4, eCK8f3.oyaOvpOs(iOqgjooY), vI3TfJlk);
                                        eCK8f3.e13FQ6(obj3, iUYRSwDm, iOqgjooY, bgOcqi4);
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (PGzD6265.MY3jR unused12) {
                                        obj2 = obj3;
                                        objDUI84 = objOsx7Pl0E;
                                        if (ajKBk.rJCQt16(iJQvNt3)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = ajKBk.osx7Pl0E(obj2);
                                            }
                                            if (!ajKBk.uTIfLNK0(objDUI84, iJQvNt3)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, ajKBk, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                ajKBk.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!iJQvNt3.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, ajKBk, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            ajKBk.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        obj2 = obj3;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        ajKBk2 = ajKBk;
                                        if (objYxejkub != null) {
                                            ajKBk2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                default:
                                    if (objOsx7Pl0E == null) {
                                        objOsx7Pl0E = ajKBk3.osx7Pl0E(obj3);
                                    }
                                    if (!ajKBk3.uTIfLNK0(objOsx7Pl0E, iJQvNt3)) {
                                        Object objYxejkub3 = objOsx7Pl0E;
                                        for (int i13 = eCK8f3.qLLw0g; i13 < eCK8f3.q1ORKN; i13++) {
                                            objYxejkub3 = eCK8f3.yxejkub(obj3, eCK8f3.zPJpxWz[i13], objYxejkub3, ajKBk3, obj);
                                        }
                                        if (objYxejkub3 != null) {
                                            ajKBk3.yxejkub(obj3, objYxejkub3);
                                            return;
                                        }
                                        return;
                                    }
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                    break;
                            }
                        } catch (PGzD6265.MY3jR unused13) {
                            ajKBk = ajKBk3;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        ajKBk = ajKBk3;
                        obj2 = obj3;
                        objDUI84 = objOsx7Pl0E;
                        i10 = eCK8f3.qLLw0g;
                        objYxejkub = objDUI84;
                        while (i10 < eCK8f3.q1ORKN) {
                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                            i10++;
                            eCK8f3 = this;
                        }
                        ajKBk2 = ajKBk;
                        if (objYxejkub != null) {
                            ajKBk2.yxejkub(obj2, objYxejkub);
                        }
                        throw th;
                    }
                } else {
                    if (iUYRSwDm == Integer.MAX_VALUE) {
                        int i14 = eCK8f3.qLLw0g;
                        Object objYxejkub4 = objDUI84;
                        while (i14 < eCK8f3.q1ORKN) {
                            objYxejkub4 = eCK8f3.yxejkub(obj, eCK8f3.zPJpxWz[i14], objYxejkub4, ajKBk, obj);
                            i14++;
                            eCK8f3 = eCK8f3;
                        }
                        if (objYxejkub4 != null) {
                            ajKBk.yxejkub(obj, objYxejkub4);
                        }
                        return;
                    }
                    eCK8f = eCK8f3;
                    try {
                        if (eCK8f.osx7Pl0E) {
                            gyx10a2 = gyx10a;
                            objAXYSYCVY = gyx10a2.aXYSYCVY(vI3TfJlk2, eCK8f.ivfTYNl, iUYRSwDm);
                        } else {
                            gyx10a2 = gyx10a;
                            objAXYSYCVY = null;
                        }
                        if (objAXYSYCVY != null) {
                            if (aXWzg4rZDWsfFRp == null) {
                                try {
                                    aXWzg4rZDWsfFRp = gyx10a.zDWsfFRp(obj);
                                } catch (Throwable th16) {
                                    th = th16;
                                    obj2 = obj;
                                    ajKBk = ajKBk;
                                    eCK8f3 = eCK8f;
                                }
                            }
                            Object obj6 = objDUI84;
                            AXWzg4r aXWzg4r = aXWzg4rZDWsfFRp;
                            try {
                                aXWzg4rZDWsfFRp = aXWzg4r;
                                objDUI84 = gyx10a2.dUI84(obj, iJQvNt, objAXYSYCVY, vI3TfJlk2, aXWzg4r, obj6, ajKBk);
                                vI3TfJlk2 = vI3TfJlk2;
                                eCK8f3 = eCK8f;
                            } catch (Throwable th17) {
                                th = th17;
                                obj2 = obj;
                                objOsx7Pl0E = obj6;
                                ajKBk4 = ajKBk;
                                ajKBk = ajKBk4;
                                eCK8f3 = eCK8f;
                                objDUI84 = objOsx7Pl0E;
                                i10 = eCK8f3.qLLw0g;
                                objYxejkub = objDUI84;
                                while (i10 < eCK8f3.q1ORKN) {
                                    objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                    i10++;
                                    eCK8f3 = this;
                                }
                                ajKBk2 = ajKBk;
                                if (objYxejkub != null) {
                                    ajKBk2.yxejkub(obj2, objYxejkub);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objOsx7Pl0E = objDUI84;
                            ajKBk4 = ajKBk;
                            VI3TfJlk vI3TfJlk3 = vI3TfJlk2;
                            try {
                                if (ajKBk4.rJCQt16(iJQvNt)) {
                                    try {
                                        if (!iJQvNt.rJCQt16()) {
                                        }
                                        vI3TfJlk2 = vI3TfJlk3;
                                        eCK8f3 = eCK8f;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (Throwable th18) {
                                        th = th18;
                                        ajKBk = ajKBk4;
                                        eCK8f3 = eCK8f;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        ajKBk2 = ajKBk;
                                        if (objYxejkub != null) {
                                            ajKBk2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objOsx7Pl0E == null) {
                                        objOsx7Pl0E = ajKBk4.osx7Pl0E(obj2);
                                    }
                                    if (!ajKBk4.uTIfLNK0(objOsx7Pl0E, iJQvNt)) {
                                    }
                                    vI3TfJlk2 = vI3TfJlk3;
                                    eCK8f3 = eCK8f;
                                    objDUI84 = objOsx7Pl0E;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                eCK8f3 = eCK8f;
                                ajKBk = ajKBk4;
                            }
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        obj3 = obj;
                        objOsx7Pl0E = objDUI84;
                        ajKBk3 = ajKBk;
                        eCK8f3 = eCK8f;
                        ajKBk = ajKBk3;
                        obj2 = obj3;
                    }
                }
                objDUI84 = objOsx7Pl0E;
            } catch (Throwable th21) {
                th = th21;
                ajKBk = ajKBk;
                obj2 = obj;
            }
            i10 = eCK8f3.qLLw0g;
            objYxejkub = objDUI84;
            while (i10 < eCK8f3.q1ORKN) {
                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, ajKBk, obj);
                i10++;
                eCK8f3 = this;
            }
            ajKBk2 = ajKBk;
            if (objYxejkub != null) {
                ajKBk2.yxejkub(obj2, objYxejkub);
            }
            throw th;
        }
        Object objYxejkub5 = objOsx7Pl0E;
        for (int i15 = eCK8f.qLLw0g; i15 < eCK8f.q1ORKN; i15++) {
            objYxejkub5 = eCK8f.yxejkub(obj2, eCK8f.zPJpxWz[i15], objYxejkub5, ajKBk4, obj);
        }
        if (objYxejkub5 != null) {
            ajKBk4.yxejkub(obj2, objYxejkub5);
        }
    }

    public final Object fIz14cTt(Object obj, int i10) {
        KpPYc30 kpPYc30OyaOvpOs = oyaOvpOs(i10);
        long jGOqrBax = gOqrBax(yRhi0ouT(i10));
        if (!mK94T(obj, i10)) {
            return kpPYc30OyaOvpOs.dUI84();
        }
        Object object = rtsRj.getObject(obj, jGOqrBax);
        if (gA0EO(object)) {
            return object;
        }
        Object objDUI84 = kpPYc30OyaOvpOs.dUI84();
        if (object != null) {
            kpPYc30OyaOvpOs.eszJ2B0a(objDUI84, object);
        }
        return objDUI84;
    }

    public final boolean fk0tr(Object obj, Object obj2, int i10) {
        long jHtsFy = htsFy(i10) & 1048575;
        return Ctz0A.wtGiK9b(obj, jHtsFy) == Ctz0A.wtGiK9b(obj2, jHtsFy);
    }

    public final void gbFHS2(Object obj, int i10) {
        int iHtsFy = htsFy(i10);
        long j10 = 1048575 & iHtsFy;
        if (j10 == 1048575) {
            return;
        }
        Ctz0A.yiLiUsMh(obj, j10, (1 << (iHtsFy >>> 20)) | Ctz0A.wtGiK9b(obj, j10));
    }

    public final int htsFy(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void iQPti(Object obj, HUwff hUwff) {
        Iterator itUYRSwDm;
        Map.Entry entry;
        int i10;
        if (this.osx7Pl0E) {
            AXWzg4r aXWzg4rELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (aXWzg4rELbhX59K.zPJpxWz()) {
                itUYRSwDm = null;
                entry = null;
            } else {
                itUYRSwDm = aXWzg4rELbhX59K.uYRSwDm();
                entry = (Map.Entry) itUYRSwDm.next();
            }
        } else {
            itUYRSwDm = null;
            entry = null;
        }
        int length = this.eszJ2B0a.length;
        Unsafe unsafe = rtsRj;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iYRhi0ouT = yRhi0ouT(i13);
            int iYiLiUsMh = yiLiUsMh(i13);
            int iAjI4U = ajI4U(iYRhi0ouT);
            if (iAjI4U <= 17) {
                int i14 = this.eszJ2B0a[i13 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i11) {
                    i12 = unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i10 = 1 << (i14 >>> 20);
            } else {
                i10 = 0;
            }
            while (entry != null && this.mTWLV.eszJ2B0a(entry) <= iYiLiUsMh) {
                this.mTWLV.zPJpxWz(hUwff, entry);
                entry = itUYRSwDm.hasNext() ? (Map.Entry) itUYRSwDm.next() : null;
            }
            long jGOqrBax = gOqrBax(iYRhi0ouT);
            switch (iAjI4U) {
                case 0:
                    if ((i10 & i12) != 0) {
                        hUwff.mK94T(iYiLiUsMh, uTIfLNK0(obj, jGOqrBax));
                        continue;
                    }
                    break;
                case 1:
                    if ((i10 & i12) != 0) {
                        hUwff.fk0tr(iYiLiUsMh, rJCQt16(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i10 & i12) != 0) {
                        hUwff.wtGiK9b(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i10 & i12) != 0) {
                        hUwff.ivfTYNl(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i10 & i12) != 0) {
                        hUwff.dUI84(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i10 & i12) != 0) {
                        hUwff.uTIfLNK0(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i10 & i12) != 0) {
                        hUwff.eLbhX59K(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i10 & i12) != 0) {
                        hUwff.uYRSwDm(iYiLiUsMh, qLLw0g(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i10 & i12) != 0) {
                        ax4dV(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), hUwff);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i10 & i12) != 0) {
                        hUwff.aNB31q(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i13));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i10 & i12) != 0) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) unsafe.getObject(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i10 & i12) != 0) {
                        hUwff.qLLw0g(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i10 & i12) != 0) {
                        hUwff.z3luKc(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i10 & i12) != 0) {
                        hUwff.yxejkub(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i10 & i12) != 0) {
                        hUwff.sMxPLer(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i10 & i12) != 0) {
                        hUwff.ceTXybVl(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i10 & i12) != 0) {
                        hUwff.zPJpxWz(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i10 & i12) != 0) {
                        hUwff.sgXstV(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i13));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    PNhZ1c.aNB31q(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 19:
                    PNhZ1c.rrOpSI(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 20:
                    PNhZ1c.gOqrBax(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 21:
                    PNhZ1c.dhljW(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 22:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 23:
                    PNhZ1c.m7KrVcu(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 24:
                    PNhZ1c.sVizei(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 25:
                    PNhZ1c.sgXstV(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 26:
                    PNhZ1c.oqgjooY(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff);
                    break;
                case 27:
                    PNhZ1c.bzHsCEa(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, oyaOvpOs(i13));
                    break;
                case 28:
                    PNhZ1c.ydGaB1bU(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff);
                    break;
                case 29:
                    PNhZ1c.htsFy(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 30:
                    PNhZ1c.fIz14cTt(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 31:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 32:
                    PNhZ1c.kOOHmYh(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 33:
                    PNhZ1c.wZvYQ(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 34:
                    PNhZ1c.akPTh9t(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, false);
                    continue;
                    break;
                case 35:
                    PNhZ1c.aNB31q(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 36:
                    PNhZ1c.rrOpSI(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 37:
                    PNhZ1c.gOqrBax(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 38:
                    PNhZ1c.dhljW(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 39:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 40:
                    PNhZ1c.m7KrVcu(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 41:
                    PNhZ1c.sVizei(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 42:
                    PNhZ1c.sgXstV(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 43:
                    PNhZ1c.htsFy(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 44:
                    PNhZ1c.fIz14cTt(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 45:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 46:
                    PNhZ1c.kOOHmYh(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 47:
                    PNhZ1c.wZvYQ(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 48:
                    PNhZ1c.akPTh9t(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, true);
                    break;
                case 49:
                    PNhZ1c.hOK23P5(yiLiUsMh(i13), (List) unsafe.getObject(obj, jGOqrBax), hUwff, oyaOvpOs(i13));
                    break;
                case 50:
                    zgyCN88q(hUwff, iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), i13);
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.mK94T(iYiLiUsMh, jNLC3lHE(obj, jGOqrBax));
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.fk0tr(iYiLiUsMh, kOOHmYh(obj, jGOqrBax));
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.wtGiK9b(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.ivfTYNl(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.dUI84(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.uTIfLNK0(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.eLbhX59K(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.uYRSwDm(iYiLiUsMh, bzHsCEa(obj, jGOqrBax));
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        ax4dV(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), hUwff);
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.aNB31q(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i13));
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) unsafe.getObject(obj, jGOqrBax));
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.qLLw0g(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.z3luKc(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.yxejkub(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.sMxPLer(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.ceTXybVl(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.zPJpxWz(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, i13)) {
                        hUwff.sgXstV(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i13));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(hUwff, entry);
            entry = itUYRSwDm.hasNext() ? (Map.Entry) itUYRSwDm.next() : null;
        }
        asrpyB(this.yxejkub, obj, hUwff);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // com.google.protobuf.KpPYc30
    public void ivfTYNl(Object obj) {
        if (gA0EO(obj)) {
            if (obj instanceof H8UuVVi) {
                H8UuVVi h8UuVVi = (H8UuVVi) obj;
                h8UuVVi.oyaOvpOs();
                h8UuVVi.rtsRj();
                h8UuVVi.sgXstV();
            }
            int length = this.eszJ2B0a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iYRhi0ouT = yRhi0ouT(i10);
                long jGOqrBax = gOqrBax(iYRhi0ouT);
                int iAjI4U = ajI4U(iYRhi0ouT);
                if (iAjI4U != 9) {
                    if (iAjI4U != 60 && iAjI4U != 68) {
                        switch (iAjI4U) {
                            case 17:
                                if (mK94T(obj, i10)) {
                                    oyaOvpOs(i10).ivfTYNl(rtsRj.getObject(obj, jGOqrBax));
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
                                this.uYRSwDm.eLbhX59K(obj, jGOqrBax);
                                break;
                            case 50:
                                Unsafe unsafe = rtsRj;
                                Object object = unsafe.getObject(obj, jGOqrBax);
                                if (object != null) {
                                    unsafe.putObject(obj, jGOqrBax, this.rJCQt16.eLbhX59K(object));
                                }
                                break;
                        }
                    } else if (z3luKc(obj, yiLiUsMh(i10), i10)) {
                        oyaOvpOs(i10).ivfTYNl(rtsRj.getObject(obj, jGOqrBax));
                    }
                } else if (mK94T(obj, i10)) {
                    oyaOvpOs(i10).ivfTYNl(rtsRj.getObject(obj, jGOqrBax));
                }
            }
            this.yxejkub.zPJpxWz(obj);
            if (this.osx7Pl0E) {
                this.mTWLV.osx7Pl0E(obj);
            }
        }
    }

    public final RkdvoZ.RFQ3AA8 jAM6dcNA(int i10) {
        return (RkdvoZ.RFQ3AA8) this.aXYSYCVY[((i10 / 3) * 2) + 1];
    }

    public final boolean jdF33N(Object obj, int i10, int i11) {
        Map mapDUI84 = this.rJCQt16.dUI84(Ctz0A.z3luKc(obj, gOqrBax(i10)));
        if (mapDUI84.isEmpty()) {
            return true;
        }
        if (this.rJCQt16.aXYSYCVY(rtsRj(i11)).eLbhX59K.getJavaType() != MCUSO.RFQ3AA8.MESSAGE) {
            return true;
        }
        KpPYc30 kpPYc30ELbhX59K = null;
        for (Object obj2 : mapDUI84.values()) {
            if (kpPYc30ELbhX59K == null) {
                kpPYc30ELbhX59K = TPlO3.eszJ2B0a().eLbhX59K(obj2.getClass());
            }
            if (!kpPYc30ELbhX59K.zDWsfFRp(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean mK94T(Object obj, int i10) {
        int iHtsFy = htsFy(i10);
        long j10 = 1048575 & iHtsFy;
        if (j10 != 1048575) {
            return (Ctz0A.wtGiK9b(obj, j10) & (1 << (iHtsFy >>> 20))) != 0;
        }
        int iYRhi0ouT = yRhi0ouT(i10);
        long jGOqrBax = gOqrBax(iYRhi0ouT);
        switch (ajI4U(iYRhi0ouT)) {
            case 0:
                return Double.doubleToRawLongBits(Ctz0A.eTQUrp(obj, jGOqrBax)) != 0;
            case 1:
                return Float.floatToRawIntBits(Ctz0A.nyeBEo(obj, jGOqrBax)) != 0;
            case 2:
                return Ctz0A.gA0EO(obj, jGOqrBax) != 0;
            case 3:
                return Ctz0A.gA0EO(obj, jGOqrBax) != 0;
            case 4:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 5:
                return Ctz0A.gA0EO(obj, jGOqrBax) != 0;
            case 6:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 7:
                return Ctz0A.oyaOvpOs(obj, jGOqrBax);
            case 8:
                Object objZ3luKc = Ctz0A.z3luKc(obj, jGOqrBax);
                if (objZ3luKc instanceof String) {
                    return !((String) objZ3luKc).isEmpty();
                }
                if (objZ3luKc instanceof GU39Hcg) {
                    return !GU39Hcg.EMPTY.equals(objZ3luKc);
                }
                throw new IllegalArgumentException();
            case 9:
                return Ctz0A.z3luKc(obj, jGOqrBax) != null;
            case 10:
                return !GU39Hcg.EMPTY.equals(Ctz0A.z3luKc(obj, jGOqrBax));
            case 11:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 12:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 13:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 14:
                return Ctz0A.gA0EO(obj, jGOqrBax) != 0;
            case 15:
                return Ctz0A.wtGiK9b(obj, jGOqrBax) != 0;
            case 16:
                return Ctz0A.gA0EO(obj, jGOqrBax) != 0;
            case 17:
                return Ctz0A.z3luKc(obj, jGOqrBax) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final Object mTWLV(int i10, int i11, Map map, RkdvoZ.RFQ3AA8 rfq3aa8, Object obj, AjKBk ajKBk, Object obj2) {
        UjGBKKw.MY3jR mY3jRAXYSYCVY = this.rJCQt16.aXYSYCVY(rtsRj(i10));
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!rfq3aa8.eszJ2B0a(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = ajKBk.osx7Pl0E(obj2);
                }
                GU39Hcg.C0902GU39Hcg c0902GU39HcgNewCodedBuilder = GU39Hcg.newCodedBuilder(UjGBKKw.aXYSYCVY(mY3jRAXYSYCVY, entry.getKey(), entry.getValue()));
                try {
                    UjGBKKw.ivfTYNl(c0902GU39HcgNewCodedBuilder.aXYSYCVY(), mY3jRAXYSYCVY, entry.getKey(), entry.getValue());
                    ajKBk.zDWsfFRp(obj, i11, c0902GU39HcgNewCodedBuilder.eszJ2B0a());
                    it2.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj;
    }

    public final void myMyVU(Object obj, int i10, Object obj2, VI3TfJlk vI3TfJlk, IJQvNt iJQvNt) {
        long jGOqrBax = gOqrBax(yRhi0ouT(i10));
        Object objZ3luKc = Ctz0A.z3luKc(obj, jGOqrBax);
        if (objZ3luKc == null) {
            objZ3luKc = this.rJCQt16.osx7Pl0E(obj2);
            Ctz0A.bzHsCEa(obj, jGOqrBax, objZ3luKc);
        } else if (this.rJCQt16.oZ7qYn(objZ3luKc)) {
            Object objOsx7Pl0E = this.rJCQt16.osx7Pl0E(obj2);
            this.rJCQt16.eszJ2B0a(objOsx7Pl0E, objZ3luKc);
            Ctz0A.bzHsCEa(obj, jGOqrBax, objOsx7Pl0E);
            objZ3luKc = objOsx7Pl0E;
        }
        iJQvNt.d3penA(this.rJCQt16.ivfTYNl(objZ3luKc), this.rJCQt16.aXYSYCVY(obj2), vI3TfJlk);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[PHI: r6
  0x0077: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v9 int)
  (r6v1 int)
 binds: [B:20:0x005e, B:223:0x04c9, B:220:0x04be, B:214:0x04a2, B:211:0x0490, B:208:0x0480, B:205:0x0472, B:202:0x0464, B:199:0x0459, B:196:0x044f, B:193:0x0441, B:190:0x0433, B:187:0x041f, B:163:0x032e, B:157:0x0310, B:151:0x02f2, B:145:0x02d4, B:139:0x02b6, B:133:0x0298, B:127:0x027a, B:121:0x025c, B:115:0x023e, B:109:0x0221, B:103:0x0204, B:97:0x01e7, B:91:0x01ca, B:89:0x01bb, B:84:0x01a9, B:79:0x0175, B:76:0x0169, B:73:0x0159, B:70:0x0149, B:67:0x0139, B:64:0x012d, B:61:0x0120, B:58:0x0113, B:52:0x00f5, B:49:0x00e2, B:46:0x00d1, B:43:0x00c2, B:40:0x00b3, B:37:0x00a7, B:34:0x009c, B:31:0x008d, B:28:0x007e, B:25:0x0076, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public final int n84TFkA9(Object obj) {
        int i10;
        int i11;
        int iZPJpxWz;
        int iIvfTYNl;
        boolean z10;
        int iOsx7Pl0E;
        int iRjljd6i;
        int iFIz14cTt;
        int iM7KrVcu;
        Unsafe unsafe = rtsRj;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < this.eszJ2B0a.length) {
            int iYRhi0ouT = yRhi0ouT(i14);
            int iYiLiUsMh = yiLiUsMh(i14);
            int iAjI4U = ajI4U(iYRhi0ouT);
            if (iAjI4U <= 17) {
                i10 = this.eszJ2B0a[i14 + 2];
                int i17 = i10 & i12;
                i11 = 1 << (i10 >>> 20);
                if (i17 != i13) {
                    i16 = unsafe.getInt(obj, i17);
                    i13 = i17;
                }
            } else {
                i10 = (!this.rjljd6i || iAjI4U < JmXmcSi.DOUBLE_LIST_PACKED.id() || iAjI4U > JmXmcSi.SINT64_LIST_PACKED.id()) ? 0 : this.eszJ2B0a[i14 + 2] & i12;
                i11 = 0;
            }
            long jGOqrBax = gOqrBax(iYRhi0ouT);
            switch (iAjI4U) {
                case 0:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.zPJpxWz(iYiLiUsMh, 0.0d);
                        i15 += iZPJpxWz;
                    }
                    break;
                case 1:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.jAM6dcNA(iYiLiUsMh, 0.0f);
                        i15 += iZPJpxWz;
                    }
                    break;
                case 2:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.eImdmIyv(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                        i15 += iZPJpxWz;
                    }
                    break;
                case 3:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.rrOpSI(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                        i15 += iZPJpxWz;
                    }
                    break;
                case 4:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.sMxPLer(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                        i15 += iZPJpxWz;
                    }
                    break;
                case 5:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.mTWLV(iYiLiUsMh, 0L);
                        i15 += iZPJpxWz;
                    }
                    break;
                case 6:
                    if ((i16 & i11) != 0) {
                        iZPJpxWz = Lx1jI.uYRSwDm(iYiLiUsMh, 0);
                        i15 += iZPJpxWz;
                    }
                    break;
                case 7:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.ivfTYNl(iYiLiUsMh, true);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 8:
                    if ((i16 & i11) != 0) {
                        Object object = unsafe.getObject(obj, jGOqrBax);
                        iIvfTYNl = object instanceof GU39Hcg ? Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) object) : Lx1jI.ydGaB1bU(iYiLiUsMh, (String) object);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 9:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = PNhZ1c.yxejkub(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 10:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) unsafe.getObject(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 11:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.sVizei(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 12:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.q1ORKN(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 13:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.fk0tr(iYiLiUsMh, 0);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 14:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.egsKh(iYiLiUsMh, 0L);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 15:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.d3penA(iYiLiUsMh, unsafe.getInt(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 16:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.myMyVU(iYiLiUsMh, unsafe.getLong(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 17:
                    if ((i16 & i11) != 0) {
                        iIvfTYNl = Lx1jI.oyaOvpOs(iYiLiUsMh, (BgOcqi) unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 18:
                    iIvfTYNl = PNhZ1c.oZ7qYn(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iIvfTYNl;
                    break;
                case 19:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.osx7Pl0E(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 20:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.uTIfLNK0(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 21:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.c1pvtY(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 22:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.qLLw0g(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 23:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.oZ7qYn(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 24:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.osx7Pl0E(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 25:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.eszJ2B0a(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 26:
                    iIvfTYNl = PNhZ1c.n84TFkA9(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax));
                    i15 += iIvfTYNl;
                    break;
                case 27:
                    iIvfTYNl = PNhZ1c.mTWLV(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                    i15 += iIvfTYNl;
                    break;
                case 28:
                    iIvfTYNl = PNhZ1c.eLbhX59K(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax));
                    i15 += iIvfTYNl;
                    break;
                case 29:
                    iIvfTYNl = PNhZ1c.bsO5Vo(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iIvfTYNl;
                    break;
                case 30:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.zDWsfFRp(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 31:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.osx7Pl0E(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 32:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.oZ7qYn(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 33:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.rJCQt16(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 34:
                    z10 = false;
                    iOsx7Pl0E = PNhZ1c.rtsRj(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), false);
                    i15 += iOsx7Pl0E;
                    break;
                case 35:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 36:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 37:
                    iRjljd6i = PNhZ1c.uYRSwDm((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 38:
                    iRjljd6i = PNhZ1c.eImdmIyv((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 39:
                    iRjljd6i = PNhZ1c.q1ORKN((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 40:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 41:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 42:
                    iRjljd6i = PNhZ1c.aXYSYCVY((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 43:
                    iRjljd6i = PNhZ1c.sMxPLer((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 44:
                    iRjljd6i = PNhZ1c.ivfTYNl((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 45:
                    iRjljd6i = PNhZ1c.dUI84((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 46:
                    iRjljd6i = PNhZ1c.rjljd6i((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 47:
                    iRjljd6i = PNhZ1c.jAM6dcNA((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 48:
                    iRjljd6i = PNhZ1c.oyaOvpOs((List) unsafe.getObject(obj, jGOqrBax));
                    if (iRjljd6i > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iYiLiUsMh);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i);
                        i15 += iFIz14cTt + iM7KrVcu + iRjljd6i;
                    }
                    break;
                case 49:
                    iIvfTYNl = PNhZ1c.zPJpxWz(iYiLiUsMh, (List) unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                    i15 += iIvfTYNl;
                    break;
                case 50:
                    iIvfTYNl = this.rJCQt16.zDWsfFRp(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), rtsRj(i14));
                    i15 += iIvfTYNl;
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.zPJpxWz(iYiLiUsMh, 0.0d);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.jAM6dcNA(iYiLiUsMh, 0.0f);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.eImdmIyv(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.rrOpSI(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.sMxPLer(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.mTWLV(iYiLiUsMh, 0L);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.uYRSwDm(iYiLiUsMh, 0);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.ivfTYNl(iYiLiUsMh, true);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        Object object2 = unsafe.getObject(obj, jGOqrBax);
                        iIvfTYNl = object2 instanceof GU39Hcg ? Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) object2) : Lx1jI.ydGaB1bU(iYiLiUsMh, (String) object2);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = PNhZ1c.yxejkub(iYiLiUsMh, unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.oZ7qYn(iYiLiUsMh, (GU39Hcg) unsafe.getObject(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.sVizei(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.q1ORKN(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.fk0tr(iYiLiUsMh, 0);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.egsKh(iYiLiUsMh, 0L);
                        i15 += iIvfTYNl;
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.d3penA(iYiLiUsMh, wZvYQ(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.myMyVU(iYiLiUsMh, akPTh9t(obj, jGOqrBax));
                        i15 += iIvfTYNl;
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, i14)) {
                        iIvfTYNl = Lx1jI.oyaOvpOs(iYiLiUsMh, (BgOcqi) unsafe.getObject(obj, jGOqrBax), oyaOvpOs(i14));
                        i15 += iIvfTYNl;
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
        int iSMxPLer = i15 + sMxPLer(this.yxejkub, obj);
        return this.osx7Pl0E ? iSMxPLer + this.mTWLV.eLbhX59K(obj).oZ7qYn() : iSMxPLer;
    }

    @Override // com.google.protobuf.KpPYc30
    public void oZ7qYn(Object obj, HUwff hUwff) {
        if (hUwff.nyeBEo() == HUwff.MY3jR.DESCENDING) {
            pGHyP(obj, hUwff);
        } else if (this.oZ7qYn) {
            rCZ0V(obj, hUwff);
        } else {
            iQPti(obj, hUwff);
        }
    }

    public final int oqgjooY(int i10) {
        if (i10 < this.eLbhX59K || i10 > this.zDWsfFRp) {
            return -1;
        }
        return cn2fu(i10, 0);
    }

    @Override // com.google.protobuf.KpPYc30
    public int osx7Pl0E(Object obj) {
        return this.oZ7qYn ? bsO5Vo(obj) : n84TFkA9(obj);
    }

    public final KpPYc30 oyaOvpOs(int i10) {
        int i11 = (i10 / 3) * 2;
        KpPYc30 kpPYc30 = (KpPYc30) this.aXYSYCVY[i11];
        if (kpPYc30 != null) {
            return kpPYc30;
        }
        KpPYc30 kpPYc30ELbhX59K = TPlO3.eszJ2B0a().eLbhX59K((Class) this.aXYSYCVY[i11 + 1]);
        this.aXYSYCVY[i11] = kpPYc30ELbhX59K;
        return kpPYc30ELbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void pGHyP(Object obj, HUwff hUwff) {
        Iterator itIvfTYNl;
        Map.Entry entry;
        asrpyB(this.yxejkub, obj, hUwff);
        if (this.osx7Pl0E) {
            AXWzg4r aXWzg4rELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (aXWzg4rELbhX59K.zPJpxWz()) {
                itIvfTYNl = null;
                entry = null;
            } else {
                itIvfTYNl = aXWzg4rELbhX59K.ivfTYNl();
                entry = (Map.Entry) itIvfTYNl.next();
            }
        } else {
            itIvfTYNl = null;
            entry = null;
        }
        for (int length = this.eszJ2B0a.length - 3; length >= 0; length -= 3) {
            int iYRhi0ouT = yRhi0ouT(length);
            int iYiLiUsMh = yiLiUsMh(length);
            while (entry != null && this.mTWLV.eszJ2B0a(entry) > iYiLiUsMh) {
                this.mTWLV.zPJpxWz(hUwff, entry);
                entry = itIvfTYNl.hasNext() ? (Map.Entry) itIvfTYNl.next() : null;
            }
            switch (ajI4U(iYRhi0ouT)) {
                case 0:
                    if (mK94T(obj, length)) {
                        hUwff.mK94T(iYiLiUsMh, uTIfLNK0(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 1:
                    if (mK94T(obj, length)) {
                        hUwff.fk0tr(iYiLiUsMh, rJCQt16(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 2:
                    if (mK94T(obj, length)) {
                        hUwff.wtGiK9b(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 3:
                    if (mK94T(obj, length)) {
                        hUwff.ivfTYNl(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 4:
                    if (mK94T(obj, length)) {
                        hUwff.dUI84(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 5:
                    if (mK94T(obj, length)) {
                        hUwff.uTIfLNK0(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 6:
                    if (mK94T(obj, length)) {
                        hUwff.eLbhX59K(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 7:
                    if (mK94T(obj, length)) {
                        hUwff.uYRSwDm(iYiLiUsMh, qLLw0g(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 8:
                    if (mK94T(obj, length)) {
                        ax4dV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    }
                    break;
                case 9:
                    if (mK94T(obj, length)) {
                        hUwff.aNB31q(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(length));
                    }
                    break;
                case 10:
                    if (mK94T(obj, length)) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 11:
                    if (mK94T(obj, length)) {
                        hUwff.qLLw0g(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 12:
                    if (mK94T(obj, length)) {
                        hUwff.z3luKc(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 13:
                    if (mK94T(obj, length)) {
                        hUwff.yxejkub(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 14:
                    if (mK94T(obj, length)) {
                        hUwff.sMxPLer(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 15:
                    if (mK94T(obj, length)) {
                        hUwff.ceTXybVl(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 16:
                    if (mK94T(obj, length)) {
                        hUwff.zPJpxWz(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 17:
                    if (mK94T(obj, length)) {
                        hUwff.sgXstV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(length));
                    }
                    break;
                case 18:
                    PNhZ1c.aNB31q(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 19:
                    PNhZ1c.rrOpSI(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 20:
                    PNhZ1c.gOqrBax(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 21:
                    PNhZ1c.dhljW(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 22:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 23:
                    PNhZ1c.m7KrVcu(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 24:
                    PNhZ1c.sVizei(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 25:
                    PNhZ1c.sgXstV(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 26:
                    PNhZ1c.oqgjooY(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    break;
                case 27:
                    PNhZ1c.bzHsCEa(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, oyaOvpOs(length));
                    break;
                case 28:
                    PNhZ1c.ydGaB1bU(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    break;
                case 29:
                    PNhZ1c.htsFy(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 30:
                    PNhZ1c.fIz14cTt(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 31:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 32:
                    PNhZ1c.kOOHmYh(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 33:
                    PNhZ1c.wZvYQ(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 34:
                    PNhZ1c.akPTh9t(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 35:
                    PNhZ1c.aNB31q(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 36:
                    PNhZ1c.rrOpSI(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 37:
                    PNhZ1c.gOqrBax(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 38:
                    PNhZ1c.dhljW(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 39:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 40:
                    PNhZ1c.m7KrVcu(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 41:
                    PNhZ1c.sVizei(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 42:
                    PNhZ1c.sgXstV(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 43:
                    PNhZ1c.htsFy(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 44:
                    PNhZ1c.fIz14cTt(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 45:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 46:
                    PNhZ1c.kOOHmYh(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 47:
                    PNhZ1c.wZvYQ(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 48:
                    PNhZ1c.akPTh9t(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 49:
                    PNhZ1c.hOK23P5(yiLiUsMh(length), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, oyaOvpOs(length));
                    break;
                case 50:
                    zgyCN88q(hUwff, iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), length);
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.mK94T(iYiLiUsMh, jNLC3lHE(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.fk0tr(iYiLiUsMh, kOOHmYh(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.wtGiK9b(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.ivfTYNl(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.dUI84(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.uTIfLNK0(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.eLbhX59K(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.uYRSwDm(iYiLiUsMh, bzHsCEa(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        ax4dV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.aNB31q(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(length));
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.qLLw0g(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.z3luKc(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.yxejkub(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.sMxPLer(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.ceTXybVl(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.zPJpxWz(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, length)) {
                        hUwff.sgXstV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(hUwff, entry);
            entry = itIvfTYNl.hasNext() ? (Map.Entry) itIvfTYNl.next() : null;
        }
    }

    public final void pXVfQS(Object obj, int i10, IJQvNt iJQvNt, KpPYc30 kpPYc30, VI3TfJlk vI3TfJlk) {
        iJQvNt.ydGaB1bU(this.uYRSwDm.ivfTYNl(obj, gOqrBax(i10)), kpPYc30, vI3TfJlk);
    }

    public final void qCP0O(Object obj, int i10, Object obj2) {
        rtsRj.putObject(obj, gOqrBax(yRhi0ouT(i10)), obj2);
        gbFHS2(obj, i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final void rCZ0V(Object obj, HUwff hUwff) {
        Iterator itUYRSwDm;
        Map.Entry entry;
        if (this.osx7Pl0E) {
            AXWzg4r aXWzg4rELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (aXWzg4rELbhX59K.zPJpxWz()) {
                itUYRSwDm = null;
                entry = null;
            } else {
                itUYRSwDm = aXWzg4rELbhX59K.uYRSwDm();
                entry = (Map.Entry) itUYRSwDm.next();
            }
        } else {
            itUYRSwDm = null;
            entry = null;
        }
        int length = this.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iYRhi0ouT = yRhi0ouT(i10);
            int iYiLiUsMh = yiLiUsMh(i10);
            while (entry != null && this.mTWLV.eszJ2B0a(entry) <= iYiLiUsMh) {
                this.mTWLV.zPJpxWz(hUwff, entry);
                entry = itUYRSwDm.hasNext() ? (Map.Entry) itUYRSwDm.next() : null;
            }
            switch (ajI4U(iYRhi0ouT)) {
                case 0:
                    if (mK94T(obj, i10)) {
                        hUwff.mK94T(iYiLiUsMh, uTIfLNK0(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 1:
                    if (mK94T(obj, i10)) {
                        hUwff.fk0tr(iYiLiUsMh, rJCQt16(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 2:
                    if (mK94T(obj, i10)) {
                        hUwff.wtGiK9b(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 3:
                    if (mK94T(obj, i10)) {
                        hUwff.ivfTYNl(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 4:
                    if (mK94T(obj, i10)) {
                        hUwff.dUI84(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 5:
                    if (mK94T(obj, i10)) {
                        hUwff.uTIfLNK0(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 6:
                    if (mK94T(obj, i10)) {
                        hUwff.eLbhX59K(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 7:
                    if (mK94T(obj, i10)) {
                        hUwff.uYRSwDm(iYiLiUsMh, qLLw0g(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 8:
                    if (mK94T(obj, i10)) {
                        ax4dV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    }
                    break;
                case 9:
                    if (mK94T(obj, i10)) {
                        hUwff.aNB31q(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(i10));
                    }
                    break;
                case 10:
                    if (mK94T(obj, i10)) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 11:
                    if (mK94T(obj, i10)) {
                        hUwff.qLLw0g(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 12:
                    if (mK94T(obj, i10)) {
                        hUwff.z3luKc(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 13:
                    if (mK94T(obj, i10)) {
                        hUwff.yxejkub(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 14:
                    if (mK94T(obj, i10)) {
                        hUwff.sMxPLer(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 15:
                    if (mK94T(obj, i10)) {
                        hUwff.ceTXybVl(iYiLiUsMh, c1pvtY(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 16:
                    if (mK94T(obj, i10)) {
                        hUwff.zPJpxWz(iYiLiUsMh, d3penA(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 17:
                    if (mK94T(obj, i10)) {
                        hUwff.sgXstV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(i10));
                    }
                    break;
                case 18:
                    PNhZ1c.aNB31q(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 19:
                    PNhZ1c.rrOpSI(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 20:
                    PNhZ1c.gOqrBax(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 21:
                    PNhZ1c.dhljW(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 22:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 23:
                    PNhZ1c.m7KrVcu(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 24:
                    PNhZ1c.sVizei(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 25:
                    PNhZ1c.sgXstV(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 26:
                    PNhZ1c.oqgjooY(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    break;
                case 27:
                    PNhZ1c.bzHsCEa(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, oyaOvpOs(i10));
                    break;
                case 28:
                    PNhZ1c.ydGaB1bU(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    break;
                case 29:
                    PNhZ1c.htsFy(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 30:
                    PNhZ1c.fIz14cTt(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 31:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 32:
                    PNhZ1c.kOOHmYh(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 33:
                    PNhZ1c.wZvYQ(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 34:
                    PNhZ1c.akPTh9t(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, false);
                    break;
                case 35:
                    PNhZ1c.aNB31q(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 36:
                    PNhZ1c.rrOpSI(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 37:
                    PNhZ1c.gOqrBax(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 38:
                    PNhZ1c.dhljW(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 39:
                    PNhZ1c.yiLiUsMh(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 40:
                    PNhZ1c.m7KrVcu(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 41:
                    PNhZ1c.sVizei(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 42:
                    PNhZ1c.sgXstV(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 43:
                    PNhZ1c.htsFy(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 44:
                    PNhZ1c.fIz14cTt(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 45:
                    PNhZ1c.jNLC3lHE(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 46:
                    PNhZ1c.kOOHmYh(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 47:
                    PNhZ1c.wZvYQ(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 48:
                    PNhZ1c.akPTh9t(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, true);
                    break;
                case 49:
                    PNhZ1c.hOK23P5(yiLiUsMh(i10), (List) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff, oyaOvpOs(i10));
                    break;
                case 50:
                    zgyCN88q(hUwff, iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), i10);
                    break;
                case 51:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.mK94T(iYiLiUsMh, jNLC3lHE(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 52:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.fk0tr(iYiLiUsMh, kOOHmYh(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 53:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.wtGiK9b(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 54:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.ivfTYNl(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 55:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.dUI84(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 56:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.uTIfLNK0(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 57:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.eLbhX59K(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 58:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.uYRSwDm(iYiLiUsMh, bzHsCEa(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 59:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        ax4dV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), hUwff);
                    }
                    break;
                case 60:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.aNB31q(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(i10));
                    }
                    break;
                case 61:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.d3penA(iYiLiUsMh, (GU39Hcg) Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 62:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.qLLw0g(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 63:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.z3luKc(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 64:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.yxejkub(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 65:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.sMxPLer(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 66:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.ceTXybVl(iYiLiUsMh, wZvYQ(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 67:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.zPJpxWz(iYiLiUsMh, akPTh9t(obj, gOqrBax(iYRhi0ouT)));
                    }
                    break;
                case 68:
                    if (z3luKc(obj, iYiLiUsMh, i10)) {
                        hUwff.sgXstV(iYiLiUsMh, Ctz0A.z3luKc(obj, gOqrBax(iYRhi0ouT)), oyaOvpOs(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(hUwff, entry);
            entry = itUYRSwDm.hasNext() ? (Map.Entry) itUYRSwDm.next() : null;
        }
        asrpyB(this.yxejkub, obj, hUwff);
    }

    @Override // com.google.protobuf.KpPYc30
    public void rjljd6i(Object obj, IJQvNt iJQvNt, VI3TfJlk vI3TfJlk) throws Throwable {
        vI3TfJlk.getClass();
        q1ORKN(obj);
        f4bPf(this.yxejkub, this.mTWLV, obj, iJQvNt, vI3TfJlk);
    }

    public final Object rtsRj(int i10) {
        return this.aXYSYCVY[(i10 / 3) * 2];
    }

    public final int sMxPLer(AjKBk ajKBk, Object obj) {
        return ajKBk.oZ7qYn(ajKBk.dUI84(obj));
    }

    public final Object sVizei(Object obj, int i10, int i11) {
        KpPYc30 kpPYc30OyaOvpOs = oyaOvpOs(i11);
        if (!z3luKc(obj, i10, i11)) {
            return kpPYc30OyaOvpOs.dUI84();
        }
        Object object = rtsRj.getObject(obj, gOqrBax(yRhi0ouT(i11)));
        if (gA0EO(object)) {
            return object;
        }
        Object objDUI84 = kpPYc30OyaOvpOs.dUI84();
        if (object != null) {
            kpPYc30OyaOvpOs.eszJ2B0a(objDUI84, object);
        }
        return objDUI84;
    }

    public final void sgXstV(Object obj, Object obj2, int i10) {
        if (mK94T(obj2, i10)) {
            long jGOqrBax = gOqrBax(yRhi0ouT(i10));
            Unsafe unsafe = rtsRj;
            Object object = unsafe.getObject(obj2, jGOqrBax);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + yiLiUsMh(i10) + " is present but null: " + obj2);
            }
            KpPYc30 kpPYc30OyaOvpOs = oyaOvpOs(i10);
            if (!mK94T(obj, i10)) {
                if (gA0EO(object)) {
                    Object objDUI84 = kpPYc30OyaOvpOs.dUI84();
                    kpPYc30OyaOvpOs.eszJ2B0a(objDUI84, object);
                    unsafe.putObject(obj, jGOqrBax, objDUI84);
                } else {
                    unsafe.putObject(obj, jGOqrBax, object);
                }
                gbFHS2(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jGOqrBax);
            if (!gA0EO(object2)) {
                Object objDUI85 = kpPYc30OyaOvpOs.dUI84();
                kpPYc30OyaOvpOs.eszJ2B0a(objDUI85, object2);
                unsafe.putObject(obj, jGOqrBax, objDUI85);
                object2 = objDUI85;
            }
            kpPYc30OyaOvpOs.eszJ2B0a(object2, object);
        }
    }

    public final void supclA(Object obj, int i10, int i11) {
        Ctz0A.yiLiUsMh(obj, htsFy(i11) & 1048575, i10);
    }

    public final boolean uYRSwDm(Object obj, Object obj2, int i10) {
        int iYRhi0ouT = yRhi0ouT(i10);
        long jGOqrBax = gOqrBax(iYRhi0ouT);
        switch (ajI4U(iYRhi0ouT)) {
            case 0:
                return zPJpxWz(obj, obj2, i10) && Double.doubleToLongBits(Ctz0A.eTQUrp(obj, jGOqrBax)) == Double.doubleToLongBits(Ctz0A.eTQUrp(obj2, jGOqrBax));
            case 1:
                return zPJpxWz(obj, obj2, i10) && Float.floatToIntBits(Ctz0A.nyeBEo(obj, jGOqrBax)) == Float.floatToIntBits(Ctz0A.nyeBEo(obj2, jGOqrBax));
            case 2:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.gA0EO(obj, jGOqrBax) == Ctz0A.gA0EO(obj2, jGOqrBax);
            case 3:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.gA0EO(obj, jGOqrBax) == Ctz0A.gA0EO(obj2, jGOqrBax);
            case 4:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 5:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.gA0EO(obj, jGOqrBax) == Ctz0A.gA0EO(obj2, jGOqrBax);
            case 6:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 7:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.oyaOvpOs(obj, jGOqrBax) == Ctz0A.oyaOvpOs(obj2, jGOqrBax);
            case 8:
                return zPJpxWz(obj, obj2, i10) && PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
            case 9:
                return zPJpxWz(obj, obj2, i10) && PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
            case 10:
                return zPJpxWz(obj, obj2, i10) && PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
            case 11:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 12:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 13:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 14:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.gA0EO(obj, jGOqrBax) == Ctz0A.gA0EO(obj2, jGOqrBax);
            case 15:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.wtGiK9b(obj, jGOqrBax) == Ctz0A.wtGiK9b(obj2, jGOqrBax);
            case 16:
                return zPJpxWz(obj, obj2, i10) && Ctz0A.gA0EO(obj, jGOqrBax) == Ctz0A.gA0EO(obj2, jGOqrBax);
            case 17:
                return zPJpxWz(obj, obj2, i10) && PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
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
                return PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
            case 50:
                return PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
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
                return fk0tr(obj, obj2, i10) && PNhZ1c.d3penA(Ctz0A.z3luKc(obj, jGOqrBax), Ctz0A.z3luKc(obj2, jGOqrBax));
            default:
                return true;
        }
    }

    public final boolean wtGiK9b(Object obj, int i10, int i11) {
        List list = (List) Ctz0A.z3luKc(obj, gOqrBax(i10));
        if (list.isEmpty()) {
            return true;
        }
        KpPYc30 kpPYc30OyaOvpOs = oyaOvpOs(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!kpPYc30OyaOvpOs.zDWsfFRp(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    public final int yRhi0ouT(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    public final void ydGaB1bU(Object obj, Object obj2, int i10) {
        int iYiLiUsMh = yiLiUsMh(i10);
        if (z3luKc(obj2, iYiLiUsMh, i10)) {
            long jGOqrBax = gOqrBax(yRhi0ouT(i10));
            Unsafe unsafe = rtsRj;
            Object object = unsafe.getObject(obj2, jGOqrBax);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + yiLiUsMh(i10) + " is present but null: " + obj2);
            }
            KpPYc30 kpPYc30OyaOvpOs = oyaOvpOs(i10);
            if (!z3luKc(obj, iYiLiUsMh, i10)) {
                if (gA0EO(object)) {
                    Object objDUI84 = kpPYc30OyaOvpOs.dUI84();
                    kpPYc30OyaOvpOs.eszJ2B0a(objDUI84, object);
                    unsafe.putObject(obj, jGOqrBax, objDUI84);
                } else {
                    unsafe.putObject(obj, jGOqrBax, object);
                }
                supclA(obj, iYiLiUsMh, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jGOqrBax);
            if (!gA0EO(object2)) {
                Object objDUI85 = kpPYc30OyaOvpOs.dUI84();
                kpPYc30OyaOvpOs.eszJ2B0a(objDUI85, object2);
                unsafe.putObject(obj, jGOqrBax, objDUI85);
                object2 = objDUI85;
            }
            kpPYc30OyaOvpOs.eszJ2B0a(object2, object);
        }
    }

    public final int yiLiUsMh(int i10) {
        return this.eszJ2B0a[i10];
    }

    public final Object yxejkub(Object obj, int i10, Object obj2, AjKBk ajKBk, Object obj3) {
        RkdvoZ.RFQ3AA8 rfq3aa8JAM6dcNA;
        int iYiLiUsMh = yiLiUsMh(i10);
        Object objZ3luKc = Ctz0A.z3luKc(obj, gOqrBax(yRhi0ouT(i10)));
        return (objZ3luKc == null || (rfq3aa8JAM6dcNA = jAM6dcNA(i10)) == null) ? obj2 : mTWLV(i10, iYiLiUsMh, this.rJCQt16.ivfTYNl(objZ3luKc), rfq3aa8JAM6dcNA, obj2, ajKBk, obj3);
    }

    public final boolean z3luKc(Object obj, int i10, int i11) {
        return Ctz0A.wtGiK9b(obj, (long) (htsFy(i11) & 1048575)) == i10;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.KpPYc30
    public final boolean zDWsfFRp(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.qLLw0g) {
            int i15 = this.zPJpxWz[i13];
            int iYiLiUsMh = yiLiUsMh(i15);
            int iYRhi0ouT = yRhi0ouT(i15);
            int i16 = this.eszJ2B0a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = rtsRj.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            Object obj2 = obj;
            if (egsKh(iYRhi0ouT) && !eTQUrp(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iAjI4U = ajI4U(iYRhi0ouT);
            if (iAjI4U == 9 || iAjI4U == 17) {
                if (eTQUrp(obj2, i15, i10, i11, i18) && !nyeBEo(obj2, iYRhi0ouT, oyaOvpOs(i15))) {
                    return false;
                }
            } else if (iAjI4U == 27) {
                if (!wtGiK9b(obj2, iYRhi0ouT, i15)) {
                    return false;
                }
            } else if (iAjI4U == 60 || iAjI4U == 68) {
                if (z3luKc(obj2, iYiLiUsMh, i15) && !nyeBEo(obj2, iYRhi0ouT, oyaOvpOs(i15))) {
                    return false;
                }
            } else if (iAjI4U != 49) {
                if (iAjI4U == 50 && !jdF33N(obj2, iYRhi0ouT, i15)) {
                    return false;
                }
            } else if (!wtGiK9b(obj2, iYRhi0ouT, i15)) {
                return false;
            }
            i13++;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        return !this.osx7Pl0E || this.mTWLV.eLbhX59K(obj).qLLw0g();
    }

    public final boolean zPJpxWz(Object obj, Object obj2, int i10) {
        return mK94T(obj, i10) == mK94T(obj2, i10);
    }

    public final void zgyCN88q(HUwff hUwff, int i10, Object obj, int i11) {
        if (obj != null) {
            hUwff.f4bPf(i10, this.rJCQt16.aXYSYCVY(rtsRj(i11)), this.rJCQt16.dUI84(obj));
        }
    }

    public final void zlPyDfl(Object obj, int i10, IJQvNt iJQvNt) {
        if (eImdmIyv(i10)) {
            iJQvNt.eTQUrp(this.uYRSwDm.ivfTYNl(obj, gOqrBax(i10)));
        } else {
            iJQvNt.yxejkub(this.uYRSwDm.ivfTYNl(obj, gOqrBax(i10)));
        }
    }
}
