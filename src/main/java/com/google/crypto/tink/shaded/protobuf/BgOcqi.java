package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: loaded from: classes8.dex */
public final class BgOcqi implements CuakH3s9 {
    public static final int[] jAM6dcNA = new int[0];
    public static final Unsafe rtsRj = AjKBk.fk0tr();
    public final Object[] aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final QLaNltKD ivfTYNl;
    public final NUIvmoc mTWLV;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final I1KGSb0S rJCQt16;
    public final boolean rjljd6i;
    public final Kuh1mAB7 uTIfLNK0;
    public final ZKBAd uYRSwDm;
    public final VaiTyLF yxejkub;
    public final int zDWsfFRp;
    public final int[] zPJpxWz;

    public BgOcqi(int[] iArr, Object[] objArr, int i10, int i11, QLaNltKD qLaNltKD, boolean z10, boolean z11, int[] iArr2, int i12, int i13, Kuh1mAB7 kuh1mAB7, ZKBAd zKBAd, VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.dUI84 = qLaNltKD instanceof LksRT6;
        this.oZ7qYn = z10;
        this.osx7Pl0E = nUIvmoc != null && nUIvmoc.ivfTYNl(qLaNltKD);
        this.rjljd6i = z11;
        this.zPJpxWz = iArr2;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = kuh1mAB7;
        this.uYRSwDm = zKBAd;
        this.yxejkub = vaiTyLF;
        this.mTWLV = nUIvmoc;
        this.ivfTYNl = qLaNltKD;
        this.rJCQt16 = i1KGSb0S;
    }

    public static ROakya bsO5Vo(Object obj) {
        LksRT6 lksRT6 = (LksRT6) obj;
        ROakya rOakya = lksRT6.unknownFields;
        if (rOakya != ROakya.ivfTYNl()) {
            return rOakya;
        }
        ROakya rOakyaQ1ORKN = ROakya.q1ORKN();
        lksRT6.unknownFields = rOakyaQ1ORKN;
        return rOakyaQ1ORKN;
    }

    public static double bzHsCEa(Object obj, long j10) {
        return ((Double) AjKBk.gA0EO(obj, j10)).doubleValue();
    }

    public static boolean ceTXybVl(int i10) {
        return (i10 & 268435456) != 0;
    }

    public static List d3penA(Object obj, long j10) {
        return (List) AjKBk.gA0EO(obj, j10);
    }

    public static Field e13FQ6(Class cls, String str) {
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

    public static boolean eTQUrp(int i10) {
        return (i10 & 536870912) != 0;
    }

    public static long f4bPf(Object obj, long j10) {
        return AjKBk.wtGiK9b(obj, j10);
    }

    public static boolean gOqrBax(Object obj, long j10) {
        return ((Boolean) AjKBk.gA0EO(obj, j10)).booleanValue();
    }

    public static float jAM6dcNA(Object obj, long j10) {
        return AjKBk.mK94T(obj, j10);
    }

    public static float jNLC3lHE(Object obj, long j10) {
        return ((Float) AjKBk.gA0EO(obj, j10)).floatValue();
    }

    public static boolean jdF33N(Object obj, int i10, CuakH3s9 cuakH3s9) {
        return cuakH3s9.zDWsfFRp(AjKBk.gA0EO(obj, yiLiUsMh(i10)));
    }

    public static int kOOHmYh(Object obj, long j10) {
        return ((Integer) AjKBk.gA0EO(obj, j10)).intValue();
    }

    public static BgOcqi m7KrVcu(KpPYc30 kpPYc30, Kuh1mAB7 kuh1mAB7, ZKBAd zKBAd, VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, I1KGSb0S i1KGSb0S) {
        throw null;
    }

    public static int mK94T(Object obj, long j10) {
        return AjKBk.eTQUrp(obj, j10);
    }

    public static boolean q1ORKN(Object obj, long j10) {
        return AjKBk.jAM6dcNA(obj, j10);
    }

    public static int rCZ0V(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x027a  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0298  */
    /* JADX WARN: Code duplicated, block: B:130:0x029b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0353  */
    /* JADX WARN: Code duplicated, block: B:180:0x039f  */
    /* JADX WARN: Code duplicated, block: B:183:0x03a9  */
    public static BgOcqi rrOpSI(Db8eU7XV db8eU7XV, Kuh1mAB7 kuh1mAB7, ZKBAd zKBAd, VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, I1KGSb0S i1KGSb0S) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i11;
        int i12;
        int i13;
        int[] iArr;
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
        int i25;
        int i26;
        int iObjectFieldOffset;
        int i27;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldE13FQ6;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldE13FQ7;
        int i34;
        Object obj2;
        Field fieldE13FQ8;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        char cCharAt14;
        int i40 = 0;
        boolean z10 = db8eU7XV.eLbhX59K() == ZnYtB8l.PROTO3;
        String strIvfTYNl = db8eU7XV.ivfTYNl();
        int length = strIvfTYNl.length();
        int iCharAt4 = strIvfTYNl.charAt(0);
        if (iCharAt4 >= 55296) {
            int i41 = iCharAt4 & 8191;
            int i42 = 1;
            int i43 = 13;
            while (true) {
                i10 = i42 + 1;
                cCharAt14 = strIvfTYNl.charAt(i42);
                if (cCharAt14 < 55296) {
                    break;
                }
                i41 |= (cCharAt14 & 8191) << i43;
                i43 += 13;
                i42 = i10;
            }
            iCharAt4 = i41 | (cCharAt14 << i43);
        } else {
            i10 = 1;
        }
        int i44 = i10 + 1;
        int iCharAt5 = strIvfTYNl.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i45 = iCharAt5 & 8191;
            int i46 = 13;
            while (true) {
                i39 = i44 + 1;
                cCharAt13 = strIvfTYNl.charAt(i44);
                if (cCharAt13 < 55296) {
                    break;
                }
                i45 |= (cCharAt13 & 8191) << i46;
                i46 += 13;
                i44 = i39;
            }
            iCharAt5 = i45 | (cCharAt13 << i46);
            i44 = i39;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            i13 = 0;
            iCharAt2 = 0;
            i11 = 0;
            iCharAt3 = 0;
            iArr = jAM6dcNA;
            i12 = 0;
        } else {
            int i47 = i44 + 1;
            int iCharAt6 = strIvfTYNl.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i21 = i47 + 1;
                    cCharAt8 = strIvfTYNl.charAt(i47);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt8 & 8191) << i49;
                    i49 += 13;
                    i47 = i21;
                }
                iCharAt6 = i48 | (cCharAt8 << i49);
                i47 = i21;
            }
            int i50 = i47 + 1;
            int iCharAt7 = strIvfTYNl.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i20 = i50 + 1;
                    cCharAt7 = strIvfTYNl.charAt(i50);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt7 & 8191) << i52;
                    i52 += 13;
                    i50 = i20;
                }
                iCharAt7 = i51 | (cCharAt7 << i52);
                i50 = i20;
            }
            int i53 = i50 + 1;
            iCharAt = strIvfTYNl.charAt(i50);
            if (iCharAt >= 55296) {
                int i54 = iCharAt & 8191;
                int i55 = 13;
                while (true) {
                    i19 = i53 + 1;
                    cCharAt6 = strIvfTYNl.charAt(i53);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i19;
                }
                iCharAt = i54 | (cCharAt6 << i55);
                i53 = i19;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strIvfTYNl.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i18 = i56 + 1;
                    cCharAt5 = strIvfTYNl.charAt(i56);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i18;
                }
                iCharAt8 = i57 | (cCharAt5 << i58);
                i56 = i18;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strIvfTYNl.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i17 = i59 + 1;
                    cCharAt4 = strIvfTYNl.charAt(i59);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i17;
                }
                iCharAt9 = i60 | (cCharAt4 << i61);
                i59 = i17;
            }
            int i62 = i59 + 1;
            iCharAt2 = strIvfTYNl.charAt(i59);
            if (iCharAt2 >= 55296) {
                int i63 = iCharAt2 & 8191;
                int i64 = 13;
                while (true) {
                    i16 = i62 + 1;
                    cCharAt3 = strIvfTYNl.charAt(i62);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt3 & 8191) << i64;
                    i64 += 13;
                    i62 = i16;
                }
                iCharAt2 = i63 | (cCharAt3 << i64);
                i62 = i16;
            }
            int i65 = i62 + 1;
            int iCharAt10 = strIvfTYNl.charAt(i62);
            if (iCharAt10 >= 55296) {
                int i66 = iCharAt10 & 8191;
                int i67 = 13;
                while (true) {
                    i15 = i65 + 1;
                    cCharAt2 = strIvfTYNl.charAt(i65);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt2 & 8191) << i67;
                    i67 += 13;
                    i65 = i15;
                }
                iCharAt10 = i66 | (cCharAt2 << i67);
                i65 = i15;
            }
            int i68 = i65 + 1;
            iCharAt3 = strIvfTYNl.charAt(i65);
            if (iCharAt3 >= 55296) {
                int i69 = iCharAt3 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i14 = i70 + 1;
                    cCharAt = strIvfTYNl.charAt(i70);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i71;
                    i71 += 13;
                    i70 = i14;
                }
                iCharAt3 = i69 | (cCharAt << i71);
                i68 = i14;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt10];
            i11 = (iCharAt6 * 2) + iCharAt7;
            i12 = iCharAt8;
            i13 = iCharAt9;
            iArr = iArr2;
            i40 = iCharAt6;
            i44 = i68;
        }
        Unsafe unsafe = rtsRj;
        Object[] objArrZDWsfFRp = db8eU7XV.zDWsfFRp();
        Class<?> cls = db8eU7XV.aXYSYCVY().getClass();
        int[] iArr3 = new int[i13 * 3];
        Object[] objArr = new Object[i13 * 2];
        int i72 = iCharAt2 + iCharAt3;
        int i73 = i72;
        int i74 = iCharAt3;
        int i75 = 0;
        int i76 = 0;
        while (i44 < length) {
            int i77 = i44 + 1;
            int iCharAt11 = strIvfTYNl.charAt(i44);
            int i78 = length;
            if (iCharAt11 >= 55296) {
                int i79 = iCharAt11 & 8191;
                int i80 = i77;
                int i81 = 13;
                while (true) {
                    i38 = i80 + 1;
                    cCharAt12 = strIvfTYNl.charAt(i80);
                    i22 = i40;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i38;
                    i40 = i22;
                }
                iCharAt11 = i79 | (cCharAt12 << i81);
                i23 = i38;
            } else {
                i22 = i40;
                i23 = i77;
            }
            int i82 = i23 + 1;
            int iCharAt12 = strIvfTYNl.charAt(i23);
            if (iCharAt12 >= 55296) {
                int i83 = iCharAt12 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i36 = i84 + 1;
                    cCharAt11 = strIvfTYNl.charAt(i84);
                    i37 = i83;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i83 = i37 | ((cCharAt11 & 8191) << i85);
                    i85 += 13;
                    i84 = i36;
                }
                iCharAt12 = i37 | (cCharAt11 << i85);
                i24 = i36;
            } else {
                i24 = i82;
            }
            int i86 = iCharAt4;
            int i87 = iCharAt12 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i88 = iCharAt11;
            if (i87 >= 51) {
                int i89 = i24 + 1;
                int iCharAt13 = strIvfTYNl.charAt(i24);
                char c10 = 55296;
                if (iCharAt13 >= 55296) {
                    int i90 = iCharAt13 & 8191;
                    int i91 = 13;
                    while (true) {
                        i35 = i89 + 1;
                        cCharAt10 = strIvfTYNl.charAt(i89);
                        if (cCharAt10 < c10) {
                            break;
                        }
                        i90 |= (cCharAt10 & 8191) << i91;
                        i91 += 13;
                        i89 = i35;
                        c10 = 55296;
                    }
                    iCharAt13 = i90 | (cCharAt10 << i91);
                    i89 = i35;
                }
                int i92 = i87 - 51;
                int i93 = iCharAt13;
                if (i92 == 9 || i92 == 17) {
                    i32 = i11 + 1;
                    objArr[((i76 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                } else {
                    if (i92 == 12 && (i86 & 1) == 1) {
                        i32 = i11 + 1;
                        objArr[((i76 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                    }
                    i33 = i93 * 2;
                    obj = objArrZDWsfFRp[i33];
                    if (obj instanceof Field) {
                        fieldE13FQ7 = (Field) obj;
                    } else {
                        fieldE13FQ7 = e13FQ6(cls, (String) obj);
                        objArrZDWsfFRp[i33] = fieldE13FQ7;
                    }
                    int i94 = i89;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE13FQ7);
                    i34 = i33 + 1;
                    obj2 = objArrZDWsfFRp[i34];
                    if (obj2 instanceof Field) {
                        fieldE13FQ8 = (Field) obj2;
                    } else {
                        fieldE13FQ8 = e13FQ6(cls, (String) obj2);
                        objArrZDWsfFRp[i34] = fieldE13FQ8;
                    }
                    strIvfTYNl = strIvfTYNl;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE13FQ8);
                    i44 = i94;
                    i30 = iObjectFieldOffset3;
                    i28 = 0;
                    i25 = i12;
                    i29 = i11;
                    iCharAt = iCharAt;
                }
                i11 = i32;
                i33 = i93 * 2;
                obj = objArrZDWsfFRp[i33];
                if (obj instanceof Field) {
                    fieldE13FQ7 = (Field) obj;
                } else {
                    fieldE13FQ7 = e13FQ6(cls, (String) obj);
                    objArrZDWsfFRp[i33] = fieldE13FQ7;
                }
                int i95 = i89;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE13FQ7);
                i34 = i33 + 1;
                obj2 = objArrZDWsfFRp[i34];
                if (obj2 instanceof Field) {
                    fieldE13FQ8 = (Field) obj2;
                } else {
                    fieldE13FQ8 = e13FQ6(cls, (String) obj2);
                    objArrZDWsfFRp[i34] = fieldE13FQ8;
                }
                strIvfTYNl = strIvfTYNl;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE13FQ8);
                i44 = i95;
                i30 = iObjectFieldOffset4;
                i28 = 0;
                i25 = i12;
                i29 = i11;
                iCharAt = iCharAt;
            } else {
                int i96 = i11 + 1;
                Field fieldE13FQ9 = e13FQ6(cls, (String) objArrZDWsfFRp[i11]);
                if (i87 == 9 || i87 == 17) {
                    i25 = i12;
                    objArr[((i76 / 3) * 2) + 1] = fieldE13FQ9.getType();
                } else {
                    if (i87 == 27 || i87 == 49) {
                        i25 = i12;
                        i31 = i11 + 2;
                        objArr[((i76 / 3) * 2) + 1] = objArrZDWsfFRp[i96];
                    } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                        i25 = i12;
                        if ((i86 & 1) == 1) {
                            i31 = i11 + 2;
                            objArr[((i76 / 3) * 2) + 1] = objArrZDWsfFRp[i96];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE13FQ9);
                        if ((i86 & 1) == 1 || i87 > 17) {
                            i27 = i24;
                            iObjectFieldOffset2 = 0;
                            i28 = 0;
                        } else {
                            int i97 = i24 + 1;
                            int iCharAt14 = strIvfTYNl.charAt(i24);
                            if (iCharAt14 >= 55296) {
                                int i98 = iCharAt14 & 8191;
                                int i99 = 13;
                                while (true) {
                                    i27 = i97 + 1;
                                    cCharAt9 = strIvfTYNl.charAt(i97);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i98 |= (cCharAt9 & 8191) << i99;
                                    i99 += 13;
                                    i97 = i27;
                                }
                                iCharAt14 = i98 | (cCharAt9 << i99);
                            } else {
                                i27 = i97;
                            }
                            int i100 = (i22 * 2) + (iCharAt14 / 32);
                            Object obj3 = objArrZDWsfFRp[i100];
                            if (obj3 instanceof Field) {
                                fieldE13FQ6 = (Field) obj3;
                            } else {
                                fieldE13FQ6 = e13FQ6(cls, (String) obj3);
                                objArrZDWsfFRp[i100] = fieldE13FQ6;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE13FQ6);
                            i28 = iCharAt14 % 32;
                        }
                        if (i87 >= 18 && i87 <= 49) {
                            iArr[i73] = iObjectFieldOffset;
                            i73++;
                        }
                        i29 = i26;
                        i30 = iObjectFieldOffset;
                        i44 = i27;
                    } else {
                        if (i87 == 50) {
                            int i101 = i74 + 1;
                            iArr[i74] = i76;
                            int i102 = (i76 / 3) * 2;
                            int i103 = i11 + 2;
                            objArr[i102] = objArrZDWsfFRp[i96];
                            if ((iCharAt12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                                i26 = i11 + 3;
                                objArr[i102 + 1] = objArrZDWsfFRp[i103];
                                i25 = i12;
                                i74 = i101;
                            } else {
                                i26 = i103;
                                i74 = i101;
                                i25 = i12;
                            }
                        } else {
                            i25 = i12;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE13FQ9);
                        if ((i86 & 1) == 1) {
                            i27 = i24;
                            iObjectFieldOffset2 = 0;
                            i28 = 0;
                        } else {
                            i27 = i24;
                            iObjectFieldOffset2 = 0;
                            i28 = 0;
                        }
                        if (i87 >= 18) {
                            iArr[i73] = iObjectFieldOffset;
                            i73++;
                        }
                        i29 = i26;
                        i30 = iObjectFieldOffset;
                        i44 = i27;
                    }
                    i26 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE13FQ9);
                    if ((i86 & 1) == 1) {
                        i27 = i24;
                        iObjectFieldOffset2 = 0;
                        i28 = 0;
                    } else {
                        i27 = i24;
                        iObjectFieldOffset2 = 0;
                        i28 = 0;
                    }
                    if (i87 >= 18) {
                        iArr[i73] = iObjectFieldOffset;
                        i73++;
                    }
                    i29 = i26;
                    i30 = iObjectFieldOffset;
                    i44 = i27;
                }
                i26 = i96;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE13FQ9);
                if ((i86 & 1) == 1) {
                    i27 = i24;
                    iObjectFieldOffset2 = 0;
                    i28 = 0;
                } else {
                    i27 = i24;
                    iObjectFieldOffset2 = 0;
                    i28 = 0;
                }
                if (i87 >= 18) {
                    iArr[i73] = iObjectFieldOffset;
                    i73++;
                }
                i29 = i26;
                i30 = iObjectFieldOffset;
                i44 = i27;
            }
            int i104 = i76 + 1;
            iArr4[i76] = i88;
            int i105 = i76 + 2;
            int i106 = iObjectFieldOffset2;
            iArr4[i104] = ((iCharAt12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt12 & 256) != 0 ? 268435456 : 0) | (i87 << 20) | i30;
            i76 += 3;
            iArr4[i105] = (i28 << 20) | i106;
            iCharAt = iCharAt;
            iCharAt4 = i86;
            length = i78;
            iArr3 = iArr4;
            i40 = i22;
            strIvfTYNl = strIvfTYNl;
            i11 = i29;
            i12 = i25;
        }
        return new BgOcqi(iArr3, objArr, iCharAt, i12, db8eU7XV.aXYSYCVY(), z10, false, iArr, iCharAt3, i72, kuh1mAB7, zKBAd, vaiTyLF, nUIvmoc, i1KGSb0S);
    }

    public static BgOcqi sVizei(Class cls, UvR31Td uvR31Td, Kuh1mAB7 kuh1mAB7, ZKBAd zKBAd, VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, I1KGSb0S i1KGSb0S) {
        if (uvR31Td instanceof Db8eU7XV) {
            return rrOpSI((Db8eU7XV) uvR31Td, kuh1mAB7, zKBAd, vaiTyLF, nUIvmoc, i1KGSb0S);
        }
        android.support.v4.media.MY3jR.eszJ2B0a(uvR31Td);
        return m7KrVcu(null, kuh1mAB7, zKBAd, vaiTyLF, nUIvmoc, i1KGSb0S);
    }

    public static double uYRSwDm(Object obj, long j10) {
        return AjKBk.eImdmIyv(obj, j10);
    }

    public static long wZvYQ(Object obj, long j10) {
        return ((Long) AjKBk.gA0EO(obj, j10)).longValue();
    }

    public static long yiLiUsMh(int i10) {
        return i10 & 1048575;
    }

    public final void aNB31q(Object obj, Object obj2, int i10) {
        int iPGHyP = pGHyP(i10);
        int iHOK23P5 = hOK23P5(i10);
        long jYiLiUsMh = yiLiUsMh(iPGHyP);
        if (egsKh(obj2, iHOK23P5, i10)) {
            Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
            Object objGA0EO2 = AjKBk.gA0EO(obj2, jYiLiUsMh);
            if (objGA0EO != null && objGA0EO2 != null) {
                AjKBk.hOK23P5(obj, jYiLiUsMh, IMpOqqn.oZ7qYn(objGA0EO, objGA0EO2));
                yRhi0ouT(obj, iHOK23P5, i10);
            } else if (objGA0EO2 != null) {
                AjKBk.hOK23P5(obj, jYiLiUsMh, objGA0EO2);
                yRhi0ouT(obj, iHOK23P5, i10);
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public boolean aXYSYCVY(Object obj, Object obj2) {
        int length = this.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!yxejkub(obj, obj2, i10)) {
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

    public final void ajI4U(Object obj, int i10) {
        if (this.oZ7qYn) {
            return;
        }
        int iOFBLnx7 = oFBLnx7(i10);
        long j10 = iOFBLnx7 & 1048575;
        AjKBk.m7KrVcu(obj, j10, AjKBk.eTQUrp(obj, j10) | (1 << (iOFBLnx7 >>> 20)));
    }

    public final int akPTh9t(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, N1vNRFSd.MY3jR mY3jR) {
        Unsafe unsafe = rtsRj;
        Object objOyaOvpOs = oyaOvpOs(i12);
        Object object = unsafe.getObject(obj, j10);
        if (this.rJCQt16.oZ7qYn(object)) {
            Object objOsx7Pl0E = this.rJCQt16.osx7Pl0E(objOyaOvpOs);
            this.rJCQt16.eszJ2B0a(objOsx7Pl0E, object);
            unsafe.putObject(obj, j10, objOsx7Pl0E);
            object = objOsx7Pl0E;
        }
        this.rJCQt16.aXYSYCVY(objOyaOvpOs);
        return uTIfLNK0(bArr, i10, i11, null, this.rJCQt16.ivfTYNl(object), mY3jR);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void asrpyB(Object obj, FjjWA4N fjjWA4N) {
        Iterator itEszJ2B0a;
        Map.Entry entry;
        cNOKsX(this.yxejkub, obj, fjjWA4N);
        if (this.osx7Pl0E) {
            JmXmcSi jmXmcSiELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (jmXmcSiELbhX59K.zDWsfFRp()) {
                itEszJ2B0a = null;
                entry = null;
            } else {
                itEszJ2B0a = jmXmcSiELbhX59K.eszJ2B0a();
                entry = (Map.Entry) itEszJ2B0a.next();
            }
        } else {
            itEszJ2B0a = null;
            entry = null;
        }
        for (int length = this.eszJ2B0a.length - 3; length >= 0; length -= 3) {
            int iPGHyP = pGHyP(length);
            int iHOK23P5 = hOK23P5(length);
            while (entry != null && this.mTWLV.eszJ2B0a(entry) > iHOK23P5) {
                this.mTWLV.zPJpxWz(fjjWA4N, entry);
                entry = itEszJ2B0a.hasNext() ? (Map.Entry) itEszJ2B0a.next() : null;
            }
            switch (rCZ0V(iPGHyP)) {
                case 0:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.mK94T(iHOK23P5, uYRSwDm(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 1:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.fk0tr(iHOK23P5, jAM6dcNA(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 2:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.wtGiK9b(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 3:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.ivfTYNl(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 4:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.dUI84(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 5:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 6:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.eLbhX59K(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 7:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.uYRSwDm(iHOK23P5, q1ORKN(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 8:
                    if (nyeBEo(obj, length)) {
                        pIeOLUO0(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    }
                    break;
                case 9:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.sgXstV(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(length));
                    }
                    break;
                case 10:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 11:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.qLLw0g(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 12:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.z3luKc(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 13:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.yxejkub(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 14:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.sMxPLer(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 15:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.ceTXybVl(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 16:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.zPJpxWz(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 17:
                    if (nyeBEo(obj, length)) {
                        fjjWA4N.f4bPf(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(length));
                    }
                    break;
                case 18:
                    D4KLUvX.aNB31q(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 19:
                    D4KLUvX.rrOpSI(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 20:
                    D4KLUvX.gOqrBax(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 21:
                    D4KLUvX.dhljW(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 22:
                    D4KLUvX.yiLiUsMh(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 23:
                    D4KLUvX.m7KrVcu(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 24:
                    D4KLUvX.sVizei(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 25:
                    D4KLUvX.sgXstV(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 26:
                    D4KLUvX.oqgjooY(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    break;
                case 27:
                    D4KLUvX.bzHsCEa(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, n84TFkA9(length));
                    break;
                case 28:
                    D4KLUvX.ydGaB1bU(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    break;
                case 29:
                    D4KLUvX.htsFy(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 30:
                    D4KLUvX.fIz14cTt(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 31:
                    D4KLUvX.jNLC3lHE(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 32:
                    D4KLUvX.kOOHmYh(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 33:
                    D4KLUvX.wZvYQ(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 34:
                    D4KLUvX.akPTh9t(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 35:
                    D4KLUvX.aNB31q(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 36:
                    D4KLUvX.rrOpSI(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 37:
                    D4KLUvX.gOqrBax(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 38:
                    D4KLUvX.dhljW(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 39:
                    D4KLUvX.yiLiUsMh(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 40:
                    D4KLUvX.m7KrVcu(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 41:
                    D4KLUvX.sVizei(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 42:
                    D4KLUvX.sgXstV(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 43:
                    D4KLUvX.htsFy(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 44:
                    D4KLUvX.fIz14cTt(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 45:
                    D4KLUvX.jNLC3lHE(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 46:
                    D4KLUvX.kOOHmYh(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 47:
                    D4KLUvX.wZvYQ(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 48:
                    D4KLUvX.akPTh9t(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 49:
                    D4KLUvX.hOK23P5(hOK23P5(length), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, n84TFkA9(length));
                    break;
                case 50:
                    k1RnCK1W(fjjWA4N, iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), length);
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.mK94T(iHOK23P5, bzHsCEa(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.fk0tr(iHOK23P5, jNLC3lHE(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.wtGiK9b(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.ivfTYNl(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.dUI84(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.eLbhX59K(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.uYRSwDm(iHOK23P5, gOqrBax(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, length)) {
                        pIeOLUO0(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.sgXstV(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(length));
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.qLLw0g(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.z3luKc(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.yxejkub(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.sMxPLer(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.ceTXybVl(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.zPJpxWz(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, length)) {
                        fjjWA4N.f4bPf(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(fjjWA4N, entry);
            entry = itEszJ2B0a.hasNext() ? (Map.Entry) itEszJ2B0a.next() : null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final void ax4dV(Object obj, FjjWA4N fjjWA4N) {
        Iterator itOsx7Pl0E;
        Map.Entry entry;
        if (this.osx7Pl0E) {
            JmXmcSi jmXmcSiELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (jmXmcSiELbhX59K.zDWsfFRp()) {
                itOsx7Pl0E = null;
                entry = null;
            } else {
                itOsx7Pl0E = jmXmcSiELbhX59K.osx7Pl0E();
                entry = (Map.Entry) itOsx7Pl0E.next();
            }
        } else {
            itOsx7Pl0E = null;
            entry = null;
        }
        int length = this.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iPGHyP = pGHyP(i10);
            int iHOK23P5 = hOK23P5(i10);
            while (entry != null && this.mTWLV.eszJ2B0a(entry) <= iHOK23P5) {
                this.mTWLV.zPJpxWz(fjjWA4N, entry);
                entry = itOsx7Pl0E.hasNext() ? (Map.Entry) itOsx7Pl0E.next() : null;
            }
            switch (rCZ0V(iPGHyP)) {
                case 0:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.mK94T(iHOK23P5, uYRSwDm(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 1:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.fk0tr(iHOK23P5, jAM6dcNA(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 2:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.wtGiK9b(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 3:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.ivfTYNl(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 4:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.dUI84(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 5:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 6:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.eLbhX59K(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 7:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.uYRSwDm(iHOK23P5, q1ORKN(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 8:
                    if (nyeBEo(obj, i10)) {
                        pIeOLUO0(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    }
                    break;
                case 9:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.sgXstV(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(i10));
                    }
                    break;
                case 10:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 11:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.qLLw0g(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 12:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.z3luKc(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 13:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.yxejkub(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 14:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.sMxPLer(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 15:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.ceTXybVl(iHOK23P5, mK94T(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 16:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.zPJpxWz(iHOK23P5, f4bPf(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 17:
                    if (nyeBEo(obj, i10)) {
                        fjjWA4N.f4bPf(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(i10));
                    }
                    break;
                case 18:
                    D4KLUvX.aNB31q(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 19:
                    D4KLUvX.rrOpSI(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 20:
                    D4KLUvX.gOqrBax(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 21:
                    D4KLUvX.dhljW(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 22:
                    D4KLUvX.yiLiUsMh(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 23:
                    D4KLUvX.m7KrVcu(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 24:
                    D4KLUvX.sVizei(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 25:
                    D4KLUvX.sgXstV(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 26:
                    D4KLUvX.oqgjooY(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    break;
                case 27:
                    D4KLUvX.bzHsCEa(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, n84TFkA9(i10));
                    break;
                case 28:
                    D4KLUvX.ydGaB1bU(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    break;
                case 29:
                    D4KLUvX.htsFy(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 30:
                    D4KLUvX.fIz14cTt(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 31:
                    D4KLUvX.jNLC3lHE(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 32:
                    D4KLUvX.kOOHmYh(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 33:
                    D4KLUvX.wZvYQ(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 34:
                    D4KLUvX.akPTh9t(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, false);
                    break;
                case 35:
                    D4KLUvX.aNB31q(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 36:
                    D4KLUvX.rrOpSI(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 37:
                    D4KLUvX.gOqrBax(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 38:
                    D4KLUvX.dhljW(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 39:
                    D4KLUvX.yiLiUsMh(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 40:
                    D4KLUvX.m7KrVcu(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 41:
                    D4KLUvX.sVizei(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 42:
                    D4KLUvX.sgXstV(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 43:
                    D4KLUvX.htsFy(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 44:
                    D4KLUvX.fIz14cTt(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 45:
                    D4KLUvX.jNLC3lHE(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 46:
                    D4KLUvX.kOOHmYh(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 47:
                    D4KLUvX.wZvYQ(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 48:
                    D4KLUvX.akPTh9t(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, true);
                    break;
                case 49:
                    D4KLUvX.hOK23P5(hOK23P5(i10), (List) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N, n84TFkA9(i10));
                    break;
                case 50:
                    k1RnCK1W(fjjWA4N, iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), i10);
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.mK94T(iHOK23P5, bzHsCEa(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.fk0tr(iHOK23P5, jNLC3lHE(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.wtGiK9b(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.ivfTYNl(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.dUI84(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.eLbhX59K(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.uYRSwDm(iHOK23P5, gOqrBax(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        pIeOLUO0(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), fjjWA4N);
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.sgXstV(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(i10));
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.qLLw0g(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.z3luKc(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.yxejkub(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.sMxPLer(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.ceTXybVl(iHOK23P5, kOOHmYh(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.zPJpxWz(iHOK23P5, wZvYQ(obj, yiLiUsMh(iPGHyP)));
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, i10)) {
                        fjjWA4N.f4bPf(iHOK23P5, AjKBk.gA0EO(obj, yiLiUsMh(iPGHyP)), n84TFkA9(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(fjjWA4N, entry);
            entry = itOsx7Pl0E.hasNext() ? (Map.Entry) itOsx7Pl0E.next() : null;
        }
        cNOKsX(this.yxejkub, obj, fjjWA4N);
    }

    public final int baBvqf(int i10) {
        if (i10 < this.eLbhX59K || i10 > this.zDWsfFRp) {
            return -1;
        }
        return iQPti(i10, 0);
    }

    public final int c1pvtY(Object obj) {
        int iRjljd6i;
        int iRjljd6i2;
        int iSgXstV;
        int iANB31q;
        Unsafe unsafe = rtsRj;
        int i10 = 0;
        for (int i11 = 0; i11 < this.eszJ2B0a.length; i11 += 3) {
            int iPGHyP = pGHyP(i11);
            int iRCZ0V = rCZ0V(iPGHyP);
            int iHOK23P5 = hOK23P5(i11);
            long jYiLiUsMh = yiLiUsMh(iPGHyP);
            int i12 = (iRCZ0V < Jg4Z0Io9.DOUBLE_LIST_PACKED.id() || iRCZ0V > Jg4Z0Io9.SINT64_LIST_PACKED.id()) ? 0 : this.eszJ2B0a[i11 + 2] & 1048575;
            switch (iRCZ0V) {
                case 0:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.rjljd6i(iHOK23P5, 0.0d);
                        i10 += iRjljd6i;
                    }
                    break;
                case 1:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.rJCQt16(iHOK23P5, 0.0f);
                        i10 += iRjljd6i;
                    }
                    break;
                case 2:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.sMxPLer(iHOK23P5, AjKBk.wtGiK9b(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 3:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.fIz14cTt(iHOK23P5, AjKBk.wtGiK9b(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 4:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.n84TFkA9(iHOK23P5, AjKBk.eTQUrp(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 5:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.yxejkub(iHOK23P5, 0L);
                        i10 += iRjljd6i;
                    }
                    break;
                case 6:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.uTIfLNK0(iHOK23P5, 0);
                        i10 += iRjljd6i;
                    }
                    break;
                case 7:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.ivfTYNl(iHOK23P5, true);
                        i10 += iRjljd6i;
                    }
                    break;
                case 8:
                    if (nyeBEo(obj, i11)) {
                        Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
                        iRjljd6i = objGA0EO instanceof HicDZW ? Bv3FS.dUI84(iHOK23P5, (HicDZW) objGA0EO) : Bv3FS.f4bPf(iHOK23P5, (String) objGA0EO);
                        i10 += iRjljd6i;
                    }
                    break;
                case 9:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = D4KLUvX.yxejkub(iHOK23P5, AjKBk.gA0EO(obj, jYiLiUsMh), n84TFkA9(i11));
                        i10 += iRjljd6i;
                    }
                    break;
                case 10:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.dUI84(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 11:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.ydGaB1bU(iHOK23P5, AjKBk.eTQUrp(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 12:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.qLLw0g(iHOK23P5, AjKBk.eTQUrp(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 13:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.wtGiK9b(iHOK23P5, 0);
                        i10 += iRjljd6i;
                    }
                    break;
                case 14:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.gA0EO(iHOK23P5, 0L);
                        i10 += iRjljd6i;
                    }
                    break;
                case 15:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.z3luKc(iHOK23P5, AjKBk.eTQUrp(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 16:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.ceTXybVl(iHOK23P5, AjKBk.wtGiK9b(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 17:
                    if (nyeBEo(obj, i11)) {
                        iRjljd6i = Bv3FS.rtsRj(iHOK23P5, (QLaNltKD) AjKBk.gA0EO(obj, jYiLiUsMh), n84TFkA9(i11));
                        i10 += iRjljd6i;
                    }
                    break;
                case 18:
                    iRjljd6i = D4KLUvX.oZ7qYn(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 19:
                    iRjljd6i = D4KLUvX.osx7Pl0E(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 20:
                    iRjljd6i = D4KLUvX.uTIfLNK0(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 21:
                    iRjljd6i = D4KLUvX.c1pvtY(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 22:
                    iRjljd6i = D4KLUvX.qLLw0g(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 23:
                    iRjljd6i = D4KLUvX.oZ7qYn(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 24:
                    iRjljd6i = D4KLUvX.osx7Pl0E(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 25:
                    iRjljd6i = D4KLUvX.eszJ2B0a(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 26:
                    iRjljd6i = D4KLUvX.n84TFkA9(iHOK23P5, d3penA(obj, jYiLiUsMh));
                    i10 += iRjljd6i;
                    break;
                case 27:
                    iRjljd6i = D4KLUvX.mTWLV(iHOK23P5, d3penA(obj, jYiLiUsMh), n84TFkA9(i11));
                    i10 += iRjljd6i;
                    break;
                case 28:
                    iRjljd6i = D4KLUvX.eLbhX59K(iHOK23P5, d3penA(obj, jYiLiUsMh));
                    i10 += iRjljd6i;
                    break;
                case 29:
                    iRjljd6i = D4KLUvX.bsO5Vo(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 30:
                    iRjljd6i = D4KLUvX.zDWsfFRp(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 31:
                    iRjljd6i = D4KLUvX.osx7Pl0E(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 32:
                    iRjljd6i = D4KLUvX.oZ7qYn(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 33:
                    iRjljd6i = D4KLUvX.rJCQt16(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 34:
                    iRjljd6i = D4KLUvX.rtsRj(iHOK23P5, d3penA(obj, jYiLiUsMh), false);
                    i10 += iRjljd6i;
                    break;
                case 35:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 36:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 37:
                    iRjljd6i2 = D4KLUvX.uYRSwDm((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 38:
                    iRjljd6i2 = D4KLUvX.eImdmIyv((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 39:
                    iRjljd6i2 = D4KLUvX.q1ORKN((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 40:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 41:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 42:
                    iRjljd6i2 = D4KLUvX.aXYSYCVY((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 43:
                    iRjljd6i2 = D4KLUvX.sMxPLer((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 44:
                    iRjljd6i2 = D4KLUvX.ivfTYNl((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 45:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 46:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 47:
                    iRjljd6i2 = D4KLUvX.jAM6dcNA((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 48:
                    iRjljd6i2 = D4KLUvX.oyaOvpOs((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i12, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        iRjljd6i = iSgXstV + iANB31q + iRjljd6i2;
                        i10 += iRjljd6i;
                    }
                    break;
                case 49:
                    iRjljd6i = D4KLUvX.zPJpxWz(iHOK23P5, d3penA(obj, jYiLiUsMh), n84TFkA9(i11));
                    i10 += iRjljd6i;
                    break;
                case 50:
                    iRjljd6i = this.rJCQt16.zDWsfFRp(iHOK23P5, AjKBk.gA0EO(obj, jYiLiUsMh), oyaOvpOs(i11));
                    i10 += iRjljd6i;
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.rjljd6i(iHOK23P5, 0.0d);
                        i10 += iRjljd6i;
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.rJCQt16(iHOK23P5, 0.0f);
                        i10 += iRjljd6i;
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.sMxPLer(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.fIz14cTt(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.n84TFkA9(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.yxejkub(iHOK23P5, 0L);
                        i10 += iRjljd6i;
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.uTIfLNK0(iHOK23P5, 0);
                        i10 += iRjljd6i;
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.ivfTYNl(iHOK23P5, true);
                        i10 += iRjljd6i;
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        Object objGA0EO2 = AjKBk.gA0EO(obj, jYiLiUsMh);
                        iRjljd6i = objGA0EO2 instanceof HicDZW ? Bv3FS.dUI84(iHOK23P5, (HicDZW) objGA0EO2) : Bv3FS.f4bPf(iHOK23P5, (String) objGA0EO2);
                        i10 += iRjljd6i;
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = D4KLUvX.yxejkub(iHOK23P5, AjKBk.gA0EO(obj, jYiLiUsMh), n84TFkA9(i11));
                        i10 += iRjljd6i;
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.dUI84(iHOK23P5, (HicDZW) AjKBk.gA0EO(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.ydGaB1bU(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.qLLw0g(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.wtGiK9b(iHOK23P5, 0);
                        i10 += iRjljd6i;
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.gA0EO(iHOK23P5, 0L);
                        i10 += iRjljd6i;
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.z3luKc(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.ceTXybVl(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i10 += iRjljd6i;
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, i11)) {
                        iRjljd6i = Bv3FS.rtsRj(iHOK23P5, (QLaNltKD) AjKBk.gA0EO(obj, jYiLiUsMh), n84TFkA9(i11));
                        i10 += iRjljd6i;
                    }
                    break;
            }
        }
        return i10 + eImdmIyv(this.yxejkub, obj);
    }

    public final void cNOKsX(VaiTyLF vaiTyLF, Object obj, FjjWA4N fjjWA4N) {
        vaiTyLF.oyaOvpOs(vaiTyLF.dUI84(obj), fjjWA4N);
    }

    public final void cn2fu(Object obj, int i10, TPlO3 tPlO3) {
        if (eTQUrp(i10)) {
            AjKBk.hOK23P5(obj, yiLiUsMh(i10), tPlO3.ceTXybVl());
        } else if (this.dUI84) {
            AjKBk.hOK23P5(obj, yiLiUsMh(i10), tPlO3.z3luKc());
        } else {
            AjKBk.hOK23P5(obj, yiLiUsMh(i10), tPlO3.oZ7qYn());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public Object dUI84() {
        return this.uTIfLNK0.eszJ2B0a(this.ivfTYNl);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0053. Please report as an issue. */
    public final int dhljW(Object obj, byte[] bArr, int i10, int i11, N1vNRFSd.MY3jR mY3jR) throws PGzD6265 {
        Unsafe unsafe;
        int i12;
        int i13;
        Unsafe unsafe2;
        int iF4bPf;
        int i14;
        int i15;
        int i16;
        this = this;
        bArr = bArr;
        i11 = i11;
        mY3jR = mY3jR;
        Unsafe unsafe3 = rtsRj;
        int i17 = -1;
        int iFk0tr = i10;
        int i18 = -1;
        int i19 = 0;
        while (iFk0tr < i11) {
            int iZ3luKc = iFk0tr + 1;
            int i20 = bArr[iFk0tr];
            if (i20 < 0) {
                iZ3luKc = N1vNRFSd.z3luKc(i20, bArr, iZ3luKc, mY3jR);
                i20 = mY3jR.eszJ2B0a;
            }
            int i21 = iZ3luKc;
            int i22 = i20;
            int i23 = (i22 == true ? 1 : 0) >>> 3;
            int i24 = (i22 == true ? 1 : 0) & 7;
            int iZlPyDfl = i23 > i18 ? this.zlPyDfl(i23, i19 / 3) : this.baBvqf(i23);
            if (iZlPyDfl == i17) {
                unsafe = unsafe3;
                i12 = i21;
                i13 = i23;
                iZlPyDfl = 0;
            } else {
                int i25 = this.eszJ2B0a[iZlPyDfl + 1];
                int iRCZ0V = rCZ0V(i25);
                long jYiLiUsMh = yiLiUsMh(i25);
                if (iRCZ0V <= 17) {
                    switch (iRCZ0V) {
                        case 0:
                            i22 = i22 == true ? 1 : 0;
                            if (i24 == 1) {
                                AjKBk.fIz14cTt(obj, jYiLiUsMh, N1vNRFSd.zDWsfFRp(bArr, i21));
                                iFk0tr = i21 + 8;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe3;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 1:
                            i22 = i22 == true ? 1 : 0;
                            if (i24 == 5) {
                                AjKBk.sVizei(obj, jYiLiUsMh, N1vNRFSd.qLLw0g(bArr, i21));
                                iFk0tr = i21 + 4;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe3;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 2:
                        case 3:
                            unsafe2 = unsafe3;
                            if (i24 != 0) {
                                unsafe = unsafe2;
                                i14 = i21;
                                i15 = i23;
                                i16 = i22;
                                i12 = i14;
                                i13 = i15;
                                i22 = i16;
                            } else {
                                iF4bPf = N1vNRFSd.f4bPf(bArr, i21, mY3jR);
                                unsafe3 = unsafe2;
                                unsafe3.putLong(obj, jYiLiUsMh, mY3jR.aXYSYCVY);
                                iFk0tr = iF4bPf;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            break;
                        case 4:
                        case 11:
                            unsafe2 = unsafe3;
                            if (i24 == 0) {
                                iFk0tr = N1vNRFSd.egsKh(bArr, i21, mY3jR);
                                unsafe2.putInt(obj, jYiLiUsMh, mY3jR.eszJ2B0a);
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 5:
                        case 14:
                            unsafe2 = unsafe3;
                            if (i24 == 1) {
                                unsafe2.putLong(obj, jYiLiUsMh, N1vNRFSd.rjljd6i(bArr, i21));
                                unsafe2 = unsafe2;
                                iFk0tr = i21 + 8;
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 6:
                        case 13:
                            unsafe2 = unsafe3;
                            if (i24 == 5) {
                                unsafe2.putInt(obj, jYiLiUsMh, N1vNRFSd.dUI84(bArr, i21));
                                iFk0tr = i21 + 4;
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 7:
                            unsafe2 = unsafe3;
                            if (i24 == 0) {
                                iFk0tr = N1vNRFSd.f4bPf(bArr, i21, mY3jR);
                                AjKBk.d3penA(obj, jYiLiUsMh, mY3jR.aXYSYCVY != 0);
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 8:
                            unsafe2 = unsafe3;
                            if (i24 == 2) {
                                iFk0tr = (536870912 & i25) == 0 ? N1vNRFSd.nyeBEo(bArr, i21, mY3jR) : N1vNRFSd.gA0EO(bArr, i21, mY3jR);
                                unsafe2.putObject(obj, jYiLiUsMh, mY3jR.eLbhX59K);
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 9:
                            unsafe2 = unsafe3;
                            if (i24 == 2) {
                                iFk0tr = N1vNRFSd.yxejkub(this.n84TFkA9(iZlPyDfl), bArr, i21, i11, mY3jR);
                                Object object = unsafe2.getObject(obj, jYiLiUsMh);
                                if (object == null) {
                                    unsafe2.putObject(obj, jYiLiUsMh, mY3jR.eLbhX59K);
                                } else {
                                    unsafe2.putObject(obj, jYiLiUsMh, IMpOqqn.oZ7qYn(object, mY3jR.eLbhX59K));
                                }
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 10:
                            unsafe2 = unsafe3;
                            if (i24 == 2) {
                                iFk0tr = N1vNRFSd.aXYSYCVY(bArr, i21, mY3jR);
                                unsafe2.putObject(obj, jYiLiUsMh, mY3jR.eLbhX59K);
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 12:
                            unsafe2 = unsafe3;
                            if (i24 == 0) {
                                iFk0tr = N1vNRFSd.egsKh(bArr, i21, mY3jR);
                                unsafe2.putInt(obj, jYiLiUsMh, mY3jR.eszJ2B0a);
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22 == true ? 1 : 0;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 15:
                            unsafe2 = unsafe3;
                            if (i24 == 0) {
                                iFk0tr = N1vNRFSd.egsKh(bArr, i21, mY3jR);
                                unsafe2.putInt(obj, jYiLiUsMh, JQAVH.aXYSYCVY(mY3jR.eszJ2B0a));
                                unsafe3 = unsafe2;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            unsafe = unsafe2;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22 == true ? 1 : 0;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                        case 16:
                            if (i24 != 0) {
                                unsafe2 = unsafe3;
                                unsafe = unsafe2;
                                i14 = i21;
                                i15 = i23;
                                i16 = i22 == true ? 1 : 0;
                                i12 = i14;
                                i13 = i15;
                                i22 = i16;
                            } else {
                                iF4bPf = N1vNRFSd.f4bPf(bArr, i21, mY3jR);
                                unsafe3.putLong(obj, jYiLiUsMh, JQAVH.eLbhX59K(mY3jR.aXYSYCVY));
                                unsafe3 = unsafe3;
                                iFk0tr = iF4bPf;
                                i18 = i23;
                                i19 = iZlPyDfl;
                            }
                            break;
                        default:
                            unsafe = unsafe3;
                            i14 = i21;
                            i15 = i23;
                            i16 = i22 == true ? 1 : 0;
                            i12 = i14;
                            i13 = i15;
                            i22 = i16;
                            break;
                    }
                    i17 = -1;
                } else {
                    i22 = i22 == true ? 1 : 0;
                    if (iRCZ0V != 27) {
                        unsafe = unsafe3;
                        if (iRCZ0V <= 49) {
                            int iPXVfQS = this.pXVfQS(obj, bArr, i21, i11, i22 == true ? 1 : 0, i23, i24, iZlPyDfl, i25, iRCZ0V, jYiLiUsMh, mY3jR);
                            i16 = i22 == true ? 1 : 0;
                            i15 = i23;
                            iZlPyDfl = iZlPyDfl;
                            if (iPXVfQS != i21) {
                                iFk0tr = iPXVfQS;
                                i18 = i15;
                                i19 = iZlPyDfl;
                                unsafe3 = unsafe;
                                i17 = -1;
                                bArr = bArr;
                            } else {
                                i12 = iPXVfQS;
                                i13 = i15;
                                i22 = i16;
                            }
                        } else {
                            i15 = i23;
                            i16 = i22 == true ? 1 : 0;
                            i14 = i21;
                            if (iRCZ0V == 50) {
                                if (i24 == 2) {
                                    int iAkPTh9t = akPTh9t(obj, bArr, i14, i11, iZlPyDfl, jYiLiUsMh, mY3jR);
                                    if (iAkPTh9t != i14) {
                                        this = this;
                                        i11 = i11;
                                        iFk0tr = iAkPTh9t;
                                        i18 = i15;
                                    } else {
                                        i12 = iAkPTh9t;
                                    }
                                } else {
                                    i12 = i14;
                                }
                                i13 = i15;
                                i22 = i16;
                            } else {
                                i13 = i15;
                                i22 = i16 == true ? 1 : 0;
                                int iOqgjooY = oqgjooY(obj, bArr, i14, i11, i22 == true ? 1 : 0, i13, i24, i25, iRCZ0V, jYiLiUsMh, iZlPyDfl, mY3jR);
                                if (iOqgjooY != i14) {
                                    i18 = i13;
                                    iFk0tr = iOqgjooY;
                                    i19 = iZlPyDfl;
                                    unsafe3 = unsafe;
                                    i17 = -1;
                                    bArr = bArr;
                                } else {
                                    i12 = iOqgjooY;
                                }
                            }
                        }
                    } else if (i24 == 2) {
                        IMpOqqn.LNd998w lNd998wZPJpxWz = (IMpOqqn.LNd998w) unsafe3.getObject(obj, jYiLiUsMh);
                        if (!lNd998wZPJpxWz.rJCQt16()) {
                            int size = lNd998wZPJpxWz.size();
                            lNd998wZPJpxWz = lNd998wZPJpxWz.zPJpxWz(size == 0 ? 10 : size * 2);
                            unsafe3.putObject(obj, jYiLiUsMh, lNd998wZPJpxWz);
                        }
                        unsafe = unsafe3;
                        iFk0tr = N1vNRFSd.mTWLV(this.n84TFkA9(iZlPyDfl), i22 == true ? 1 : 0, bArr, i21, i11, lNd998wZPJpxWz, mY3jR);
                        i11 = i11;
                        i18 = i23;
                    } else {
                        unsafe = unsafe3;
                        i14 = i21;
                        i15 = i23;
                        i16 = i22;
                        i12 = i14;
                        i13 = i15;
                        i22 = i16;
                    }
                    i19 = iZlPyDfl;
                    unsafe3 = unsafe;
                    i17 = -1;
                }
            }
            iFk0tr = N1vNRFSd.fk0tr(i22 == true ? 1 : 0, bArr, i12, i11, bsO5Vo(obj), mY3jR);
            this = this;
            i11 = i11;
            i18 = i13;
            i19 = iZlPyDfl;
            unsafe3 = unsafe;
            i17 = -1;
        }
        if (iFk0tr == i11) {
            return iFk0tr;
        }
        throw PGzD6265.parseFailure();
    }

    public final int eImdmIyv(VaiTyLF vaiTyLF, Object obj) {
        return vaiTyLF.oZ7qYn(vaiTyLF.dUI84(obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public int eLbhX59K(Object obj) {
        int i10;
        int iOsx7Pl0E;
        int length = this.eszJ2B0a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iPGHyP = pGHyP(i12);
            int iHOK23P5 = hOK23P5(i12);
            long jYiLiUsMh = yiLiUsMh(iPGHyP);
            int iHashCode = 37;
            switch (rCZ0V(iPGHyP)) {
                case 0:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(Double.doubleToLongBits(AjKBk.eImdmIyv(obj, jYiLiUsMh)));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Float.floatToIntBits(AjKBk.mK94T(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(AjKBk.wtGiK9b(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(AjKBk.wtGiK9b(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(AjKBk.wtGiK9b(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.eLbhX59K(AjKBk.jAM6dcNA(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ((String) AjKBk.gA0EO(obj, jYiLiUsMh)).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 9:
                    Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
                    if (objGA0EO != null) {
                        iHashCode = objGA0EO.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(AjKBk.wtGiK9b(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.eTQUrp(obj, jYiLiUsMh);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iOsx7Pl0E = IMpOqqn.osx7Pl0E(AjKBk.wtGiK9b(obj, jYiLiUsMh));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 17:
                    Object objGA0EO2 = AjKBk.gA0EO(obj, jYiLiUsMh);
                    if (objGA0EO2 != null) {
                        iHashCode = objGA0EO2.hashCode();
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
                    iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(Double.doubleToLongBits(bzHsCEa(obj, jYiLiUsMh)));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Float.floatToIntBits(jNLC3lHE(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(wZvYQ(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(wZvYQ(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(wZvYQ(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.eLbhX59K(gOqrBax(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ((String) AjKBk.gA0EO(obj, jYiLiUsMh)).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(wZvYQ(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = kOOHmYh(obj, jYiLiUsMh);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = IMpOqqn.osx7Pl0E(wZvYQ(obj, jYiLiUsMh));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = AjKBk.gA0EO(obj, jYiLiUsMh).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.yxejkub.dUI84(obj).hashCode();
        return this.osx7Pl0E ? (iHashCode2 * 53) + this.mTWLV.eLbhX59K(obj).hashCode() : iHashCode2;
    }

    public final boolean egsKh(Object obj, int i10, int i11) {
        return AjKBk.eTQUrp(obj, (long) (oFBLnx7(i11) & 1048575)) == i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void eszJ2B0a(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            fIz14cTt(obj, obj2, i10);
        }
        D4KLUvX.fk0tr(this.yxejkub, obj, obj2);
        if (this.osx7Pl0E) {
            D4KLUvX.jdF33N(this.mTWLV, obj, obj2);
        }
    }

    public final void fIz14cTt(Object obj, Object obj2, int i10) {
        int iPGHyP = pGHyP(i10);
        long jYiLiUsMh = yiLiUsMh(iPGHyP);
        int iHOK23P5 = hOK23P5(i10);
        switch (rCZ0V(iPGHyP)) {
            case 0:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.fIz14cTt(obj, jYiLiUsMh, AjKBk.eImdmIyv(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 1:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.sVizei(obj, jYiLiUsMh, AjKBk.mK94T(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 2:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.rrOpSI(obj, jYiLiUsMh, AjKBk.wtGiK9b(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 3:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.rrOpSI(obj, jYiLiUsMh, AjKBk.wtGiK9b(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 4:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 5:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.rrOpSI(obj, jYiLiUsMh, AjKBk.wtGiK9b(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 6:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 7:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.d3penA(obj, jYiLiUsMh, AjKBk.jAM6dcNA(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 8:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.hOK23P5(obj, jYiLiUsMh, AjKBk.gA0EO(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 9:
                ydGaB1bU(obj, obj2, i10);
                break;
            case 10:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.hOK23P5(obj, jYiLiUsMh, AjKBk.gA0EO(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 11:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 12:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 13:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 14:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.rrOpSI(obj, jYiLiUsMh, AjKBk.wtGiK9b(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 15:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.m7KrVcu(obj, jYiLiUsMh, AjKBk.eTQUrp(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 16:
                if (nyeBEo(obj2, i10)) {
                    AjKBk.rrOpSI(obj, jYiLiUsMh, AjKBk.wtGiK9b(obj2, jYiLiUsMh));
                    ajI4U(obj, i10);
                }
                break;
            case 17:
                ydGaB1bU(obj, obj2, i10);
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
                this.uYRSwDm.zDWsfFRp(obj, obj2, jYiLiUsMh);
                break;
            case 50:
                D4KLUvX.gA0EO(this.rJCQt16, obj, obj2, jYiLiUsMh);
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
                if (egsKh(obj2, iHOK23P5, i10)) {
                    AjKBk.hOK23P5(obj, jYiLiUsMh, AjKBk.gA0EO(obj2, jYiLiUsMh));
                    yRhi0ouT(obj, iHOK23P5, i10);
                }
                break;
            case 60:
                aNB31q(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (egsKh(obj2, iHOK23P5, i10)) {
                    AjKBk.hOK23P5(obj, jYiLiUsMh, AjKBk.gA0EO(obj2, jYiLiUsMh));
                    yRhi0ouT(obj, iHOK23P5, i10);
                }
                break;
            case 68:
                aNB31q(obj, obj2, i10);
                break;
        }
    }

    public final boolean fk0tr(Object obj, int i10, int i11) {
        if (this.rJCQt16.dUI84(AjKBk.gA0EO(obj, yiLiUsMh(i10))).isEmpty()) {
            return true;
        }
        this.rJCQt16.aXYSYCVY(oyaOvpOs(i11));
        throw null;
    }

    public final boolean gA0EO(Object obj, int i10, int i11) {
        List list = (List) AjKBk.gA0EO(obj, yiLiUsMh(i10));
        if (list.isEmpty()) {
            return true;
        }
        CuakH3s9 cuakH3s9N84TFkA9 = n84TFkA9(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!cuakH3s9N84TFkA9.zDWsfFRp(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    public final void gbFHS2(Object obj, long j10, TPlO3 tPlO3, CuakH3s9 cuakH3s9, Gyx10a gyx10a) {
        tPlO3.ydGaB1bU(this.uYRSwDm.ivfTYNl(obj, j10), cuakH3s9, gyx10a);
    }

    public final int hOK23P5(int i10) {
        return this.eszJ2B0a[i10];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public int htsFy(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, com.google.crypto.tink.shaded.protobuf.N1vNRFSd.MY3jR r34) {
        /*
            Method dump skipped, instruction units count: 1194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.BgOcqi.htsFy(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.N1vNRFSd$MY3jR):int");
    }

    public final int iQPti(int i10, int i11) {
        int length = (this.eszJ2B0a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iHOK23P5 = hOK23P5(i13);
            if (i10 == iHOK23P5) {
                return i13;
            }
            if (i10 < iHOK23P5) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void ivfTYNl(Object obj) {
        int i10;
        int i11 = this.qLLw0g;
        while (true) {
            i10 = this.q1ORKN;
            if (i11 >= i10) {
                break;
            }
            long jYiLiUsMh = yiLiUsMh(pGHyP(this.zPJpxWz[i11]));
            Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
            if (objGA0EO != null) {
                AjKBk.hOK23P5(obj, jYiLiUsMh, this.rJCQt16.eLbhX59K(objGA0EO));
            }
            i11++;
        }
        int length = this.zPJpxWz.length;
        while (i10 < length) {
            this.uYRSwDm.eLbhX59K(obj, this.zPJpxWz[i10]);
            i10++;
        }
        this.yxejkub.zPJpxWz(obj);
        if (this.osx7Pl0E) {
            this.mTWLV.osx7Pl0E(obj);
        }
    }

    public final void k1RnCK1W(FjjWA4N fjjWA4N, int i10, Object obj, int i11) {
        if (obj != null) {
            this.rJCQt16.aXYSYCVY(oyaOvpOs(i11));
            fjjWA4N.d3penA(i10, null, this.rJCQt16.dUI84(obj));
        }
    }

    public final Object mTWLV(Object obj, int i10, Object obj2, VaiTyLF vaiTyLF) {
        IMpOqqn.RFQ3AA8 rfq3aa8RtsRj;
        int iHOK23P5 = hOK23P5(i10);
        Object objGA0EO = AjKBk.gA0EO(obj, yiLiUsMh(pGHyP(i10)));
        return (objGA0EO == null || (rfq3aa8RtsRj = rtsRj(i10)) == null) ? obj2 : rJCQt16(i10, iHOK23P5, this.rJCQt16.ivfTYNl(objGA0EO), rfq3aa8RtsRj, obj2, vaiTyLF);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x05f5 A[LOOP:2: B:177:0x05f1->B:179:0x05f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x0606 A[Catch: all -> 0x0089, TRY_ENTER, TryCatch #8 {all -> 0x0089, blocks: (B:35:0x006e, B:55:0x00a5, B:172:0x05e3, B:174:0x05e9, B:183:0x0606, B:184:0x060b), top: B:213:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0617 A[LOOP:1: B:187:0x0613->B:189:0x0617, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x062d A[LOOP:3: B:194:0x0629->B:196:0x062d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x063a  */
    /* JADX WARN: Code duplicated, block: B:305:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x05ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x05e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0611 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    public final void myMyVU(VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, Object obj, TPlO3 tPlO3, Gyx10a gyx10a) throws Throwable {
        int i10;
        Object obj2;
        int i11;
        int i12;
        Object obj3 = obj;
        Gyx10a gyx10a2 = gyx10a;
        Object objMTWLV = null;
        while (true) {
            try {
                int iUYRSwDm = tPlO3.uYRSwDm();
                int iBaBvqf = baBvqf(iUYRSwDm);
                if (iBaBvqf < 0) {
                    if (iUYRSwDm == Integer.MAX_VALUE) {
                        for (int i13 = this.qLLw0g; i13 < this.q1ORKN; i13++) {
                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i13], objMTWLV, vaiTyLF);
                        }
                        if (objMTWLV == null) {
                            return;
                        }
                    } else {
                        Object objAXYSYCVY = !this.osx7Pl0E ? null : nUIvmoc.aXYSYCVY(gyx10a2, this.ivfTYNl, iUYRSwDm);
                        if (objAXYSYCVY != null) {
                            objMTWLV = nUIvmoc.dUI84(tPlO3, objAXYSYCVY, gyx10a2, nUIvmoc.zDWsfFRp(obj), objMTWLV, vaiTyLF);
                        } else {
                            obj2 = objMTWLV;
                            try {
                                if (vaiTyLF.rJCQt16(tPlO3)) {
                                    if (!tPlO3.rJCQt16()) {
                                        objMTWLV = obj2;
                                    }
                                    objMTWLV = obj2;
                                } else {
                                    objMTWLV = obj2 == null ? vaiTyLF.osx7Pl0E(obj3) : obj2;
                                    try {
                                        if (vaiTyLF.uTIfLNK0(objMTWLV, tPlO3)) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        for (i10 = this.qLLw0g; i10 < this.q1ORKN; i10++) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i10], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV != null) {
                                            vaiTyLF.yxejkub(obj3, objMTWLV);
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                objMTWLV = obj2;
                                while (i10 < this.q1ORKN) {
                                    objMTWLV = mTWLV(obj3, this.zPJpxWz[i10], objMTWLV, vaiTyLF);
                                }
                                if (objMTWLV != null) {
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                                throw th;
                            }
                        }
                    }
                    vaiTyLF.yxejkub(obj3, objMTWLV);
                }
                TPlO3 tPlO4 = tPlO3;
                obj2 = objMTWLV;
                int iPGHyP = pGHyP(iBaBvqf);
                try {
                    switch (rCZ0V(iPGHyP)) {
                        case 0:
                            AjKBk.fIz14cTt(obj3, yiLiUsMh(iPGHyP), tPlO4.readDouble());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 1:
                            AjKBk.sVizei(obj3, yiLiUsMh(iPGHyP), tPlO4.readFloat());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 2:
                            AjKBk.rrOpSI(obj3, yiLiUsMh(iPGHyP), tPlO4.oyaOvpOs());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 3:
                            AjKBk.rrOpSI(obj3, yiLiUsMh(iPGHyP), tPlO4.zPJpxWz());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 4:
                            AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), tPlO4.nyeBEo());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 5:
                            AjKBk.rrOpSI(obj3, yiLiUsMh(iPGHyP), tPlO4.n84TFkA9());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 6:
                            AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), tPlO4.gA0EO());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 7:
                            AjKBk.d3penA(obj3, yiLiUsMh(iPGHyP), tPlO4.sMxPLer());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 8:
                            cn2fu(obj3, iPGHyP, tPlO4);
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 9:
                            if (nyeBEo(obj3, iBaBvqf)) {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), IMpOqqn.oZ7qYn(AjKBk.gA0EO(obj3, yiLiUsMh(iPGHyP)), tPlO4.sgXstV(n84TFkA9(iBaBvqf), gyx10a2)));
                            } else {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.sgXstV(n84TFkA9(iBaBvqf), gyx10a2));
                                ajI4U(obj3, iBaBvqf);
                            }
                            objMTWLV = obj2;
                            break;
                        case 10:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.oZ7qYn());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 11:
                            AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), tPlO4.zDWsfFRp());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 12:
                            int iIvfTYNl = tPlO4.ivfTYNl();
                            IMpOqqn.RFQ3AA8 rfq3aa8RtsRj = rtsRj(iBaBvqf);
                            if (rfq3aa8RtsRj == null || rfq3aa8RtsRj.eszJ2B0a(iIvfTYNl)) {
                                AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), iIvfTYNl);
                                ajI4U(obj3, iBaBvqf);
                                objMTWLV = obj2;
                            } else {
                                objMTWLV = D4KLUvX.f4bPf(iUYRSwDm, iIvfTYNl, obj2, vaiTyLF);
                            }
                            break;
                        case 13:
                            AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), tPlO4.egsKh());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 14:
                            AjKBk.rrOpSI(obj3, yiLiUsMh(iPGHyP), tPlO4.eLbhX59K());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 15:
                            AjKBk.m7KrVcu(obj3, yiLiUsMh(iPGHyP), tPlO4.osx7Pl0E());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 16:
                            AjKBk.rrOpSI(obj3, yiLiUsMh(iPGHyP), tPlO4.fk0tr());
                            ajI4U(obj3, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 17:
                            if (nyeBEo(obj3, iBaBvqf)) {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), IMpOqqn.oZ7qYn(AjKBk.gA0EO(obj3, yiLiUsMh(iPGHyP)), tPlO4.d3penA(n84TFkA9(iBaBvqf), gyx10a2)));
                            } else {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.d3penA(n84TFkA9(iBaBvqf), gyx10a2));
                                ajI4U(obj3, iBaBvqf);
                            }
                            objMTWLV = obj2;
                            break;
                        case 18:
                            tPlO4.rtsRj(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 19:
                            tPlO4.mTWLV(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 20:
                            tPlO4.eImdmIyv(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 21:
                            tPlO4.c1pvtY(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 22:
                            tPlO4.q1ORKN(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 23:
                            tPlO4.wtGiK9b(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 24:
                            tPlO4.uTIfLNK0(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 25:
                            tPlO4.dUI84(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            objMTWLV = obj2;
                            break;
                        case 26:
                            qCP0O(obj3, iPGHyP, tPlO4);
                            objMTWLV = obj2;
                            break;
                        case 27:
                            Object obj4 = obj3;
                            try {
                                supclA(obj4, iPGHyP, tPlO4, n84TFkA9(iBaBvqf), gyx10a);
                                obj3 = obj4;
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                            } catch (PGzD6265.MY3jR unused) {
                                obj3 = obj4;
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                                if (!vaiTyLF.rJCQt16(tPlO4)) {
                                    if (objMTWLV == null) {
                                        objMTWLV = vaiTyLF.osx7Pl0E(obj3);
                                    }
                                    if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                        for (i12 = this.qLLw0g; i12 < this.q1ORKN; i12++) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i12], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV == null) {
                                            return;
                                        }
                                        vaiTyLF.yxejkub(obj3, objMTWLV);
                                    }
                                } else if (!tPlO4.rJCQt16()) {
                                    for (i11 = this.qLLw0g; i11 < this.q1ORKN; i11++) {
                                        objMTWLV = mTWLV(obj3, this.zPJpxWz[i11], objMTWLV, vaiTyLF);
                                    }
                                    if (objMTWLV == null) {
                                        return;
                                    }
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                            }
                            break;
                        case 28:
                            tPlO4.jAM6dcNA(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 29:
                            tPlO4.jdF33N(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 30:
                            List listIvfTYNl = this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP));
                            tPlO4.mK94T(listIvfTYNl);
                            objMTWLV = D4KLUvX.mK94T(iUYRSwDm, listIvfTYNl, rtsRj(iBaBvqf), obj2, vaiTyLF);
                            gyx10a2 = gyx10a;
                            break;
                        case 31:
                            tPlO4.bsO5Vo(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 32:
                            tPlO4.qLLw0g(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 33:
                            tPlO4.rjljd6i(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 34:
                            tPlO4.aXYSYCVY(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 35:
                            tPlO4.rtsRj(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 36:
                            tPlO4.mTWLV(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 37:
                            tPlO4.eImdmIyv(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 38:
                            tPlO4.c1pvtY(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 39:
                            tPlO4.q1ORKN(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 40:
                            tPlO4.wtGiK9b(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 41:
                            tPlO4.uTIfLNK0(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 42:
                            tPlO4.dUI84(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 43:
                            tPlO4.jdF33N(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 44:
                            List listIvfTYNl2 = this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP));
                            tPlO4.mK94T(listIvfTYNl2);
                            objMTWLV = D4KLUvX.mK94T(iUYRSwDm, listIvfTYNl2, rtsRj(iBaBvqf), obj2, vaiTyLF);
                            gyx10a2 = gyx10a;
                            break;
                        case 45:
                            tPlO4.bsO5Vo(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 46:
                            tPlO4.qLLw0g(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 47:
                            tPlO4.rjljd6i(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                            gyx10a2 = gyx10a;
                            objMTWLV = obj2;
                            break;
                        case 48:
                            try {
                                tPlO4.aXYSYCVY(this.uYRSwDm.ivfTYNl(obj3, yiLiUsMh(iPGHyP)));
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                            } catch (PGzD6265.MY3jR unused2) {
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                                if (!vaiTyLF.rJCQt16(tPlO4)) {
                                    if (objMTWLV == null) {
                                        objMTWLV = vaiTyLF.osx7Pl0E(obj3);
                                    }
                                    if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                        while (i12 < this.q1ORKN) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i12], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV == null) {
                                            return;
                                        }
                                        vaiTyLF.yxejkub(obj3, objMTWLV);
                                    }
                                } else if (!tPlO4.rJCQt16()) {
                                    while (i11 < this.q1ORKN) {
                                        objMTWLV = mTWLV(obj3, this.zPJpxWz[i11], objMTWLV, vaiTyLF);
                                    }
                                    if (objMTWLV == null) {
                                        return;
                                    }
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                            }
                            break;
                        case 49:
                            try {
                                try {
                                    gbFHS2(obj, yiLiUsMh(iPGHyP), tPlO3, n84TFkA9(iBaBvqf), gyx10a);
                                    obj3 = obj;
                                    gyx10a2 = gyx10a;
                                    objMTWLV = obj2;
                                } catch (PGzD6265.MY3jR unused3) {
                                    obj3 = obj;
                                    tPlO4 = tPlO3;
                                    objMTWLV = obj2;
                                    gyx10a2 = gyx10a;
                                    if (!vaiTyLF.rJCQt16(tPlO4)) {
                                        if (objMTWLV == null) {
                                            objMTWLV = vaiTyLF.osx7Pl0E(obj3);
                                        }
                                        if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                            while (i12 < this.q1ORKN) {
                                                objMTWLV = mTWLV(obj3, this.zPJpxWz[i12], objMTWLV, vaiTyLF);
                                            }
                                            if (objMTWLV == null) {
                                                return;
                                            }
                                            vaiTyLF.yxejkub(obj3, objMTWLV);
                                        }
                                    } else if (!tPlO4.rJCQt16()) {
                                        while (i11 < this.q1ORKN) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i11], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV == null) {
                                            return;
                                        }
                                        vaiTyLF.yxejkub(obj3, objMTWLV);
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj3 = obj;
                                objMTWLV = obj2;
                                while (i10 < this.q1ORKN) {
                                    objMTWLV = mTWLV(obj3, this.zPJpxWz[i10], objMTWLV, vaiTyLF);
                                }
                                if (objMTWLV != null) {
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                                throw th;
                            }
                            break;
                        case 50:
                            try {
                                sgXstV(obj3, iBaBvqf, oyaOvpOs(iBaBvqf), gyx10a2, tPlO3);
                                obj3 = obj;
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                            } catch (PGzD6265.MY3jR unused4) {
                                obj3 = obj;
                                tPlO4 = tPlO3;
                                gyx10a2 = gyx10a;
                                objMTWLV = obj2;
                                if (!vaiTyLF.rJCQt16(tPlO4)) {
                                    if (objMTWLV == null) {
                                        objMTWLV = vaiTyLF.osx7Pl0E(obj3);
                                    }
                                    if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                        while (i12 < this.q1ORKN) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i12], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV == null) {
                                            return;
                                        }
                                        vaiTyLF.yxejkub(obj3, objMTWLV);
                                    }
                                } else if (!tPlO4.rJCQt16()) {
                                    while (i11 < this.q1ORKN) {
                                        objMTWLV = mTWLV(obj3, this.zPJpxWz[i11], objMTWLV, vaiTyLF);
                                    }
                                    if (objMTWLV == null) {
                                        return;
                                    }
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                obj3 = obj;
                                objMTWLV = obj2;
                                while (i10 < this.q1ORKN) {
                                    objMTWLV = mTWLV(obj3, this.zPJpxWz[i10], objMTWLV, vaiTyLF);
                                }
                                if (objMTWLV != null) {
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                                throw th;
                            }
                            break;
                        case 51:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Double.valueOf(tPlO4.readDouble()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 52:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Float.valueOf(tPlO4.readFloat()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 53:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Long.valueOf(tPlO4.oyaOvpOs()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 54:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Long.valueOf(tPlO4.zPJpxWz()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 55:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(tPlO4.nyeBEo()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 56:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Long.valueOf(tPlO4.n84TFkA9()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 57:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(tPlO4.gA0EO()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 58:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Boolean.valueOf(tPlO4.sMxPLer()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 59:
                            cn2fu(obj3, iPGHyP, tPlO4);
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 60:
                            if (egsKh(obj3, iUYRSwDm, iBaBvqf)) {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), IMpOqqn.oZ7qYn(AjKBk.gA0EO(obj3, yiLiUsMh(iPGHyP)), tPlO4.sgXstV(n84TFkA9(iBaBvqf), gyx10a2)));
                            } else {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.sgXstV(n84TFkA9(iBaBvqf), gyx10a2));
                                ajI4U(obj3, iBaBvqf);
                            }
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 61:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.oZ7qYn());
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 62:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(tPlO4.zDWsfFRp()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 63:
                            int iIvfTYNl2 = tPlO4.ivfTYNl();
                            IMpOqqn.RFQ3AA8 rfq3aa8RtsRj2 = rtsRj(iBaBvqf);
                            if (rfq3aa8RtsRj2 == null || rfq3aa8RtsRj2.eszJ2B0a(iIvfTYNl2)) {
                                AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(iIvfTYNl2));
                                yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                                objMTWLV = obj2;
                            } else {
                                objMTWLV = D4KLUvX.f4bPf(iUYRSwDm, iIvfTYNl2, obj2, vaiTyLF);
                            }
                            break;
                        case 64:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(tPlO4.egsKh()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 65:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Long.valueOf(tPlO4.eLbhX59K()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 66:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Integer.valueOf(tPlO4.osx7Pl0E()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 67:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), Long.valueOf(tPlO4.fk0tr()));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        case 68:
                            AjKBk.hOK23P5(obj3, yiLiUsMh(iPGHyP), tPlO4.d3penA(n84TFkA9(iBaBvqf), gyx10a2));
                            yRhi0ouT(obj3, iUYRSwDm, iBaBvqf);
                            objMTWLV = obj2;
                            break;
                        default:
                            objMTWLV = obj2 == null ? vaiTyLF.uYRSwDm() : obj2;
                            try {
                                if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                    for (int i14 = this.qLLw0g; i14 < this.q1ORKN; i14++) {
                                        objMTWLV = mTWLV(obj3, this.zPJpxWz[i14], objMTWLV, vaiTyLF);
                                    }
                                    if (objMTWLV == null) {
                                        return;
                                    }
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                                break;
                            } catch (PGzD6265.MY3jR unused5) {
                                if (!vaiTyLF.rJCQt16(tPlO4)) {
                                    if (objMTWLV == null) {
                                        objMTWLV = vaiTyLF.osx7Pl0E(obj3);
                                    }
                                    if (!vaiTyLF.uTIfLNK0(objMTWLV, tPlO4)) {
                                        while (i12 < this.q1ORKN) {
                                            objMTWLV = mTWLV(obj3, this.zPJpxWz[i12], objMTWLV, vaiTyLF);
                                        }
                                        if (objMTWLV == null) {
                                            return;
                                        }
                                        vaiTyLF.yxejkub(obj3, objMTWLV);
                                    }
                                } else if (!tPlO4.rJCQt16()) {
                                    while (i11 < this.q1ORKN) {
                                        objMTWLV = mTWLV(obj3, this.zPJpxWz[i11], objMTWLV, vaiTyLF);
                                    }
                                    if (objMTWLV == null) {
                                        return;
                                    }
                                    vaiTyLF.yxejkub(obj3, objMTWLV);
                                }
                            }
                            break;
                    }
                } catch (PGzD6265.MY3jR unused6) {
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        for (int i15 = this.qLLw0g; i15 < this.q1ORKN; i15++) {
            objMTWLV = mTWLV(obj3, this.zPJpxWz[i15], objMTWLV, vaiTyLF);
        }
        if (objMTWLV == null) {
            return;
        }
        vaiTyLF.yxejkub(obj3, objMTWLV);
    }

    public final CuakH3s9 n84TFkA9(int i10) {
        int i11 = (i10 / 3) * 2;
        CuakH3s9 cuakH3s9 = (CuakH3s9) this.aXYSYCVY[i11];
        if (cuakH3s9 != null) {
            return cuakH3s9;
        }
        CuakH3s9 cuakH3s9ELbhX59K = DrXCNOo9.eszJ2B0a().eLbhX59K((Class) this.aXYSYCVY[i11 + 1]);
        this.aXYSYCVY[i11] = cuakH3s9ELbhX59K;
        return cuakH3s9ELbhX59K;
    }

    public final boolean nyeBEo(Object obj, int i10) {
        if (!this.oZ7qYn) {
            int iOFBLnx7 = oFBLnx7(i10);
            return (AjKBk.eTQUrp(obj, (long) (iOFBLnx7 & 1048575)) & (1 << (iOFBLnx7 >>> 20))) != 0;
        }
        int iPGHyP = pGHyP(i10);
        long jYiLiUsMh = yiLiUsMh(iPGHyP);
        switch (rCZ0V(iPGHyP)) {
            case 0:
                return AjKBk.eImdmIyv(obj, jYiLiUsMh) != 0.0d;
            case 1:
                return AjKBk.mK94T(obj, jYiLiUsMh) != 0.0f;
            case 2:
                return AjKBk.wtGiK9b(obj, jYiLiUsMh) != 0;
            case 3:
                return AjKBk.wtGiK9b(obj, jYiLiUsMh) != 0;
            case 4:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 5:
                return AjKBk.wtGiK9b(obj, jYiLiUsMh) != 0;
            case 6:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 7:
                return AjKBk.jAM6dcNA(obj, jYiLiUsMh);
            case 8:
                Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
                if (objGA0EO instanceof String) {
                    return !((String) objGA0EO).isEmpty();
                }
                if (objGA0EO instanceof HicDZW) {
                    return !HicDZW.EMPTY.equals(objGA0EO);
                }
                throw new IllegalArgumentException();
            case 9:
                return AjKBk.gA0EO(obj, jYiLiUsMh) != null;
            case 10:
                return !HicDZW.EMPTY.equals(AjKBk.gA0EO(obj, jYiLiUsMh));
            case 11:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 12:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 13:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 14:
                return AjKBk.wtGiK9b(obj, jYiLiUsMh) != 0;
            case 15:
                return AjKBk.eTQUrp(obj, jYiLiUsMh) != 0;
            case 16:
                return AjKBk.wtGiK9b(obj, jYiLiUsMh) != 0;
            case 17:
                return AjKBk.gA0EO(obj, jYiLiUsMh) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final int oFBLnx7(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void oZ7qYn(Object obj, byte[] bArr, int i10, int i11, N1vNRFSd.MY3jR mY3jR) throws PGzD6265 {
        if (this.oZ7qYn) {
            dhljW(obj, bArr, i10, i11, mY3jR);
        } else {
            htsFy(obj, bArr, i10, i11, 0, mY3jR);
        }
    }

    public final int oqgjooY(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, N1vNRFSd.MY3jR mY3jR) throws PGzD6265 {
        Object object;
        Unsafe unsafe = rtsRj;
        long j11 = this.eszJ2B0a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(N1vNRFSd.zDWsfFRp(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(N1vNRFSd.qLLw0g(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iF4bPf = N1vNRFSd.f4bPf(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, Long.valueOf(mY3jR.aXYSYCVY));
                unsafe.putInt(obj, j11, i13);
                return iF4bPf;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iEgsKh = N1vNRFSd.egsKh(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, Integer.valueOf(mY3jR.eszJ2B0a));
                unsafe.putInt(obj, j11, i13);
                return iEgsKh;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(N1vNRFSd.rjljd6i(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(N1vNRFSd.dUI84(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iF4bPf2 = N1vNRFSd.f4bPf(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, Boolean.valueOf(mY3jR.aXYSYCVY != 0));
                unsafe.putInt(obj, j11, i13);
                return iF4bPf2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iEgsKh2 = N1vNRFSd.egsKh(bArr, i10, mY3jR);
                int i22 = mY3jR.eszJ2B0a;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Wg91SLQ.oyaOvpOs(bArr, iEgsKh2, iEgsKh2 + i22)) {
                        throw PGzD6265.invalidUtf8();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iEgsKh2, i22, IMpOqqn.eszJ2B0a));
                    iEgsKh2 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return iEgsKh2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iYxejkub = N1vNRFSd.yxejkub(n84TFkA9(i17), bArr, i10, i11, mY3jR);
                object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                if (object == null) {
                    unsafe.putObject(obj, j10, mY3jR.eLbhX59K);
                } else {
                    unsafe.putObject(obj, j10, IMpOqqn.oZ7qYn(object, mY3jR.eLbhX59K));
                }
                unsafe.putInt(obj, j11, i13);
                return iYxejkub;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iAXYSYCVY = N1vNRFSd.aXYSYCVY(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, mY3jR.eLbhX59K);
                unsafe.putInt(obj, j11, i13);
                return iAXYSYCVY;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iEgsKh3 = N1vNRFSd.egsKh(bArr, i10, mY3jR);
                int i23 = mY3jR.eszJ2B0a;
                IMpOqqn.RFQ3AA8 rfq3aa8RtsRj = rtsRj(i17);
                if (rfq3aa8RtsRj != null && !rfq3aa8RtsRj.eszJ2B0a(i23)) {
                    bsO5Vo(obj).uYRSwDm(i12, Long.valueOf(i23));
                    return iEgsKh3;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(i23));
                unsafe.putInt(obj, j11, i13);
                return iEgsKh3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iEgsKh4 = N1vNRFSd.egsKh(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, Integer.valueOf(JQAVH.aXYSYCVY(mY3jR.eszJ2B0a)));
                unsafe.putInt(obj, j11, i13);
                return iEgsKh4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iF4bPf3 = N1vNRFSd.f4bPf(bArr, i10, mY3jR);
                unsafe.putObject(obj, j10, Long.valueOf(JQAVH.eLbhX59K(mY3jR.aXYSYCVY)));
                unsafe.putInt(obj, j11, i13);
                return iF4bPf3;
            case 68:
                if (i14 == 3) {
                    int iUTIfLNK0 = N1vNRFSd.uTIfLNK0(n84TFkA9(i17), bArr, i10, i11, (i12 & (-8)) | 4, mY3jR);
                    object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j10, mY3jR.eLbhX59K);
                    } else {
                        unsafe.putObject(obj, j10, IMpOqqn.oZ7qYn(object, mY3jR.eLbhX59K));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return iUTIfLNK0;
                }
                break;
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public int osx7Pl0E(Object obj) {
        return this.oZ7qYn ? c1pvtY(obj) : sMxPLer(obj);
    }

    public final Object oyaOvpOs(int i10) {
        return this.aXYSYCVY[(i10 / 3) * 2];
    }

    public final int pGHyP(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    public final void pIeOLUO0(int i10, Object obj, FjjWA4N fjjWA4N) {
        if (obj instanceof String) {
            fjjWA4N.zDWsfFRp(i10, (String) obj);
        } else {
            fjjWA4N.aNB31q(i10, (HicDZW) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int pXVfQS(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, N1vNRFSd.MY3jR mY3jR) throws PGzD6265 {
        int iCeTXybVl;
        Unsafe unsafe = rtsRj;
        IMpOqqn.LNd998w lNd998wZPJpxWz = (IMpOqqn.LNd998w) unsafe.getObject(obj, j11);
        if (!lNd998wZPJpxWz.rJCQt16()) {
            int size = lNd998wZPJpxWz.size();
            lNd998wZPJpxWz = lNd998wZPJpxWz.zPJpxWz(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, lNd998wZPJpxWz);
        }
        IMpOqqn.LNd998w lNd998w = lNd998wZPJpxWz;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return N1vNRFSd.jAM6dcNA(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 1) {
                    return N1vNRFSd.ivfTYNl(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return N1vNRFSd.n84TFkA9(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 5) {
                    return N1vNRFSd.q1ORKN(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return N1vNRFSd.eImdmIyv(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 0) {
                    return N1vNRFSd.myMyVU(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return N1vNRFSd.c1pvtY(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 0) {
                    return N1vNRFSd.ceTXybVl(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return N1vNRFSd.oyaOvpOs(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 1) {
                    return N1vNRFSd.zPJpxWz(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    return N1vNRFSd.rtsRj(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 5) {
                    return N1vNRFSd.oZ7qYn(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return N1vNRFSd.rJCQt16(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 0) {
                    return N1vNRFSd.eszJ2B0a(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? N1vNRFSd.wtGiK9b(i12, bArr, i10, i11, lNd998w, mY3jR) : N1vNRFSd.jdF33N(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return N1vNRFSd.mTWLV(n84TFkA9(i15), i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    return N1vNRFSd.eLbhX59K(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iCeTXybVl = N1vNRFSd.ceTXybVl(i12, bArr, i10, i11, lNd998w, mY3jR);
                    }
                    return i10;
                }
                iCeTXybVl = N1vNRFSd.c1pvtY(bArr, i10, lNd998w, mY3jR);
                LksRT6 lksRT6 = (LksRT6) obj;
                ROakya rOakya = lksRT6.unknownFields;
                if (rOakya == ROakya.ivfTYNl()) {
                    rOakya = null;
                }
                ROakya rOakya2 = (ROakya) D4KLUvX.mK94T(i13, lNd998w, rtsRj(i15), rOakya, this.yxejkub);
                if (rOakya2 != null) {
                    lksRT6.unknownFields = rOakya2;
                }
                return iCeTXybVl;
            case 33:
            case 47:
                if (i14 == 2) {
                    return N1vNRFSd.bsO5Vo(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 0) {
                    return N1vNRFSd.mK94T(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return N1vNRFSd.sMxPLer(bArr, i10, lNd998w, mY3jR);
                }
                if (i14 == 0) {
                    return N1vNRFSd.eTQUrp(i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return N1vNRFSd.uYRSwDm(n84TFkA9(i15), i12, bArr, i10, i11, lNd998w, mY3jR);
                }
                return i10;
            default:
                return i10;
        }
    }

    public final void qCP0O(Object obj, int i10, TPlO3 tPlO3) {
        if (eTQUrp(i10)) {
            tPlO3.eTQUrp(this.uYRSwDm.ivfTYNl(obj, yiLiUsMh(i10)));
        } else {
            tPlO3.yxejkub(this.uYRSwDm.ivfTYNl(obj, yiLiUsMh(i10)));
        }
    }

    public final boolean qLLw0g(Object obj, Object obj2, int i10) {
        return nyeBEo(obj, i10) == nyeBEo(obj2, i10);
    }

    public final Object rJCQt16(int i10, int i11, Map map, IMpOqqn.RFQ3AA8 rfq3aa8, Object obj, VaiTyLF vaiTyLF) {
        this.rJCQt16.aXYSYCVY(oyaOvpOs(i10));
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!rfq3aa8.eszJ2B0a(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = vaiTyLF.uYRSwDm();
                }
                HicDZW.GU39Hcg gU39HcgNewCodedBuilder = HicDZW.newCodedBuilder(AfGFIA.eszJ2B0a(null, entry.getKey(), entry.getValue()));
                try {
                    AfGFIA.aXYSYCVY(gU39HcgNewCodedBuilder.aXYSYCVY(), null, entry.getKey(), entry.getValue());
                    vaiTyLF.zDWsfFRp(obj, i11, gU39HcgNewCodedBuilder.eszJ2B0a());
                    it2.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void rjljd6i(Object obj, TPlO3 tPlO3, Gyx10a gyx10a) throws Throwable {
        gyx10a.getClass();
        myMyVU(this.yxejkub, this.mTWLV, obj, tPlO3, gyx10a);
    }

    public final IMpOqqn.RFQ3AA8 rtsRj(int i10) {
        return (IMpOqqn.RFQ3AA8) this.aXYSYCVY[((i10 / 3) * 2) + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x007c A[PHI: r6
  0x007c: PHI (r6v4 int) = 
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
 binds: [B:21:0x0063, B:224:0x04ce, B:221:0x04c3, B:215:0x04a7, B:212:0x0495, B:209:0x0485, B:206:0x0477, B:203:0x0469, B:200:0x045e, B:197:0x0454, B:194:0x0446, B:191:0x0438, B:188:0x0424, B:164:0x0333, B:158:0x0315, B:152:0x02f7, B:146:0x02d9, B:140:0x02bb, B:134:0x029d, B:128:0x027f, B:122:0x0261, B:116:0x0243, B:110:0x0226, B:104:0x0209, B:98:0x01ec, B:92:0x01cf, B:90:0x01c0, B:85:0x01ae, B:80:0x017a, B:77:0x016e, B:74:0x015e, B:71:0x014e, B:68:0x013e, B:65:0x0132, B:62:0x0125, B:59:0x0118, B:53:0x00fa, B:50:0x00e7, B:47:0x00d6, B:44:0x00c7, B:41:0x00b8, B:38:0x00ac, B:35:0x00a1, B:32:0x0092, B:29:0x0083, B:26:0x007b, B:24:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    public final int sMxPLer(Object obj) {
        int i10;
        int i11;
        int iRjljd6i;
        int iIvfTYNl;
        boolean z10;
        int iOsx7Pl0E;
        int iRjljd6i2;
        int iSgXstV;
        int iANB31q;
        Unsafe unsafe = rtsRj;
        int i12 = -1;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < this.eszJ2B0a.length) {
            int iPGHyP = pGHyP(i13);
            int iHOK23P5 = hOK23P5(i13);
            int iRCZ0V = rCZ0V(iPGHyP);
            if (iRCZ0V <= 17) {
                i10 = this.eszJ2B0a[i13 + 2];
                int i16 = 1048575 & i10;
                int i17 = 1 << (i10 >>> 20);
                if (i16 != i12) {
                    i15 = unsafe.getInt(obj, i16);
                    i12 = i16;
                }
                i11 = i17;
            } else {
                i10 = (!this.rjljd6i || iRCZ0V < Jg4Z0Io9.DOUBLE_LIST_PACKED.id() || iRCZ0V > Jg4Z0Io9.SINT64_LIST_PACKED.id()) ? 0 : this.eszJ2B0a[i13 + 2] & 1048575;
                i11 = 0;
            }
            long jYiLiUsMh = yiLiUsMh(iPGHyP);
            int i18 = i12;
            switch (iRCZ0V) {
                case 0:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.rjljd6i(iHOK23P5, 0.0d);
                        i14 += iRjljd6i;
                    }
                    break;
                case 1:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.rJCQt16(iHOK23P5, 0.0f);
                        i14 += iRjljd6i;
                    }
                    break;
                case 2:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.sMxPLer(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                        i14 += iRjljd6i;
                    }
                    break;
                case 3:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.fIz14cTt(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                        i14 += iRjljd6i;
                    }
                    break;
                case 4:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.n84TFkA9(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                        i14 += iRjljd6i;
                    }
                    break;
                case 5:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.yxejkub(iHOK23P5, 0L);
                        i14 += iRjljd6i;
                    }
                    break;
                case 6:
                    if ((i15 & i11) != 0) {
                        iRjljd6i = Bv3FS.uTIfLNK0(iHOK23P5, 0);
                        i14 += iRjljd6i;
                    }
                    break;
                case 7:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.ivfTYNl(iHOK23P5, true);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 8:
                    if ((i15 & i11) != 0) {
                        Object object = unsafe.getObject(obj, jYiLiUsMh);
                        iIvfTYNl = object instanceof HicDZW ? Bv3FS.dUI84(iHOK23P5, (HicDZW) object) : Bv3FS.f4bPf(iHOK23P5, (String) object);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 9:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = D4KLUvX.yxejkub(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 10:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.dUI84(iHOK23P5, (HicDZW) unsafe.getObject(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 11:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.ydGaB1bU(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 12:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.qLLw0g(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 13:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.wtGiK9b(iHOK23P5, 0);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 14:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.gA0EO(iHOK23P5, 0L);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 15:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.z3luKc(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 16:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.ceTXybVl(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 17:
                    if ((i15 & i11) != 0) {
                        iIvfTYNl = Bv3FS.rtsRj(iHOK23P5, (QLaNltKD) unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 18:
                    iIvfTYNl = D4KLUvX.oZ7qYn(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iIvfTYNl;
                    break;
                case 19:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.osx7Pl0E(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 20:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.uTIfLNK0(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 21:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.c1pvtY(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 22:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.qLLw0g(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 23:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.oZ7qYn(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 24:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.osx7Pl0E(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 25:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.eszJ2B0a(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 26:
                    iIvfTYNl = D4KLUvX.n84TFkA9(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh));
                    i14 += iIvfTYNl;
                    break;
                case 27:
                    iIvfTYNl = D4KLUvX.mTWLV(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                    i14 += iIvfTYNl;
                    break;
                case 28:
                    iIvfTYNl = D4KLUvX.eLbhX59K(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh));
                    i14 += iIvfTYNl;
                    break;
                case 29:
                    iIvfTYNl = D4KLUvX.bsO5Vo(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iIvfTYNl;
                    break;
                case 30:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.zDWsfFRp(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 31:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.osx7Pl0E(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 32:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.oZ7qYn(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 33:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.rJCQt16(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 34:
                    z10 = false;
                    iOsx7Pl0E = D4KLUvX.rtsRj(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), false);
                    i14 += iOsx7Pl0E;
                    break;
                case 35:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 36:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 37:
                    iRjljd6i2 = D4KLUvX.uYRSwDm((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 38:
                    iRjljd6i2 = D4KLUvX.eImdmIyv((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 39:
                    iRjljd6i2 = D4KLUvX.q1ORKN((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 40:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 41:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 42:
                    iRjljd6i2 = D4KLUvX.aXYSYCVY((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 43:
                    iRjljd6i2 = D4KLUvX.sMxPLer((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 44:
                    iRjljd6i2 = D4KLUvX.ivfTYNl((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 45:
                    iRjljd6i2 = D4KLUvX.dUI84((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 46:
                    iRjljd6i2 = D4KLUvX.rjljd6i((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 47:
                    iRjljd6i2 = D4KLUvX.jAM6dcNA((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 48:
                    iRjljd6i2 = D4KLUvX.oyaOvpOs((List) unsafe.getObject(obj, jYiLiUsMh));
                    if (iRjljd6i2 > 0) {
                        if (this.rjljd6i) {
                            unsafe.putInt(obj, i10, iRjljd6i2);
                        }
                        iSgXstV = Bv3FS.sgXstV(iHOK23P5);
                        iANB31q = Bv3FS.aNB31q(iRjljd6i2);
                        i14 += iSgXstV + iANB31q + iRjljd6i2;
                    }
                    break;
                case 49:
                    iIvfTYNl = D4KLUvX.zPJpxWz(iHOK23P5, (List) unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                    i14 += iIvfTYNl;
                    break;
                case 50:
                    iIvfTYNl = this.rJCQt16.zDWsfFRp(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), oyaOvpOs(i13));
                    i14 += iIvfTYNl;
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.rjljd6i(iHOK23P5, 0.0d);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.rJCQt16(iHOK23P5, 0.0f);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.sMxPLer(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.fIz14cTt(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.n84TFkA9(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.yxejkub(iHOK23P5, 0L);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.uTIfLNK0(iHOK23P5, 0);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.ivfTYNl(iHOK23P5, true);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        Object object2 = unsafe.getObject(obj, jYiLiUsMh);
                        iIvfTYNl = object2 instanceof HicDZW ? Bv3FS.dUI84(iHOK23P5, (HicDZW) object2) : Bv3FS.f4bPf(iHOK23P5, (String) object2);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = D4KLUvX.yxejkub(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.dUI84(iHOK23P5, (HicDZW) unsafe.getObject(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.ydGaB1bU(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.qLLw0g(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.wtGiK9b(iHOK23P5, 0);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.gA0EO(iHOK23P5, 0L);
                        i14 += iIvfTYNl;
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.z3luKc(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.ceTXybVl(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                        i14 += iIvfTYNl;
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, i13)) {
                        iIvfTYNl = Bv3FS.rtsRj(iHOK23P5, (QLaNltKD) unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i13));
                        i14 += iIvfTYNl;
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i12 = i18;
        }
        int iEImdmIyv = i14 + eImdmIyv(this.yxejkub, obj);
        return this.osx7Pl0E ? iEImdmIyv + this.mTWLV.eLbhX59K(obj).eLbhX59K() : iEImdmIyv;
    }

    public final void sgXstV(Object obj, int i10, Object obj2, Gyx10a gyx10a, TPlO3 tPlO3) {
        long jYiLiUsMh = yiLiUsMh(pGHyP(i10));
        Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
        if (objGA0EO == null) {
            objGA0EO = this.rJCQt16.osx7Pl0E(obj2);
            AjKBk.hOK23P5(obj, jYiLiUsMh, objGA0EO);
        } else if (this.rJCQt16.oZ7qYn(objGA0EO)) {
            Object objOsx7Pl0E = this.rJCQt16.osx7Pl0E(obj2);
            this.rJCQt16.eszJ2B0a(objOsx7Pl0E, objGA0EO);
            AjKBk.hOK23P5(obj, jYiLiUsMh, objOsx7Pl0E);
            objGA0EO = objOsx7Pl0E;
        }
        Map mapIvfTYNl = this.rJCQt16.ivfTYNl(objGA0EO);
        this.rJCQt16.aXYSYCVY(obj2);
        tPlO3.f4bPf(mapIvfTYNl, null, gyx10a);
    }

    public final void supclA(Object obj, int i10, TPlO3 tPlO3, CuakH3s9 cuakH3s9, Gyx10a gyx10a) {
        tPlO3.myMyVU(this.uYRSwDm.ivfTYNl(obj, yiLiUsMh(i10)), cuakH3s9, gyx10a);
    }

    public final int uTIfLNK0(byte[] bArr, int i10, int i11, AfGFIA.MY3jR mY3jR, Map map, N1vNRFSd.MY3jR mY3jR2) throws PGzD6265 {
        int iEgsKh = N1vNRFSd.egsKh(bArr, i10, mY3jR2);
        int i12 = mY3jR2.eszJ2B0a;
        if (i12 < 0 || i12 > i11 - iEgsKh) {
            throw PGzD6265.truncatedMessage();
        }
        throw null;
    }

    public final boolean wtGiK9b(Object obj, int i10, int i11, int i12) {
        if (this.oZ7qYn) {
            return nyeBEo(obj, i10);
        }
        return (i11 & i12) != 0;
    }

    public final void yRhi0ouT(Object obj, int i10, int i11) {
        AjKBk.m7KrVcu(obj, oFBLnx7(i11) & 1048575, i10);
    }

    public final void ydGaB1bU(Object obj, Object obj2, int i10) {
        long jYiLiUsMh = yiLiUsMh(pGHyP(i10));
        if (nyeBEo(obj2, i10)) {
            Object objGA0EO = AjKBk.gA0EO(obj, jYiLiUsMh);
            Object objGA0EO2 = AjKBk.gA0EO(obj2, jYiLiUsMh);
            if (objGA0EO != null && objGA0EO2 != null) {
                AjKBk.hOK23P5(obj, jYiLiUsMh, IMpOqqn.oZ7qYn(objGA0EO, objGA0EO2));
                ajI4U(obj, i10);
            } else if (objGA0EO2 != null) {
                AjKBk.hOK23P5(obj, jYiLiUsMh, objGA0EO2);
                ajI4U(obj, i10);
            }
        }
    }

    public final boolean yxejkub(Object obj, Object obj2, int i10) {
        int iPGHyP = pGHyP(i10);
        long jYiLiUsMh = yiLiUsMh(iPGHyP);
        switch (rCZ0V(iPGHyP)) {
            case 0:
                return qLLw0g(obj, obj2, i10) && Double.doubleToLongBits(AjKBk.eImdmIyv(obj, jYiLiUsMh)) == Double.doubleToLongBits(AjKBk.eImdmIyv(obj2, jYiLiUsMh));
            case 1:
                return qLLw0g(obj, obj2, i10) && Float.floatToIntBits(AjKBk.mK94T(obj, jYiLiUsMh)) == Float.floatToIntBits(AjKBk.mK94T(obj2, jYiLiUsMh));
            case 2:
                return qLLw0g(obj, obj2, i10) && AjKBk.wtGiK9b(obj, jYiLiUsMh) == AjKBk.wtGiK9b(obj2, jYiLiUsMh);
            case 3:
                return qLLw0g(obj, obj2, i10) && AjKBk.wtGiK9b(obj, jYiLiUsMh) == AjKBk.wtGiK9b(obj2, jYiLiUsMh);
            case 4:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 5:
                return qLLw0g(obj, obj2, i10) && AjKBk.wtGiK9b(obj, jYiLiUsMh) == AjKBk.wtGiK9b(obj2, jYiLiUsMh);
            case 6:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 7:
                return qLLw0g(obj, obj2, i10) && AjKBk.jAM6dcNA(obj, jYiLiUsMh) == AjKBk.jAM6dcNA(obj2, jYiLiUsMh);
            case 8:
                return qLLw0g(obj, obj2, i10) && D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
            case 9:
                return qLLw0g(obj, obj2, i10) && D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
            case 10:
                return qLLw0g(obj, obj2, i10) && D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
            case 11:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 12:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 13:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 14:
                return qLLw0g(obj, obj2, i10) && AjKBk.wtGiK9b(obj, jYiLiUsMh) == AjKBk.wtGiK9b(obj2, jYiLiUsMh);
            case 15:
                return qLLw0g(obj, obj2, i10) && AjKBk.eTQUrp(obj, jYiLiUsMh) == AjKBk.eTQUrp(obj2, jYiLiUsMh);
            case 16:
                return qLLw0g(obj, obj2, i10) && AjKBk.wtGiK9b(obj, jYiLiUsMh) == AjKBk.wtGiK9b(obj2, jYiLiUsMh);
            case 17:
                return qLLw0g(obj, obj2, i10) && D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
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
                return D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
            case 50:
                return D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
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
                return z3luKc(obj, obj2, i10) && D4KLUvX.d3penA(AjKBk.gA0EO(obj, jYiLiUsMh), AjKBk.gA0EO(obj2, jYiLiUsMh));
            default:
                return true;
        }
    }

    public final boolean z3luKc(Object obj, Object obj2, int i10) {
        long jOFBLnx7 = oFBLnx7(i10) & 1048575;
        return AjKBk.eTQUrp(obj, jOFBLnx7) == AjKBk.eTQUrp(obj2, jOFBLnx7);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public final boolean zDWsfFRp(Object obj) {
        int i10;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.qLLw0g; i13++) {
            int i14 = this.zPJpxWz[i13];
            int iHOK23P5 = hOK23P5(i14);
            int iPGHyP = pGHyP(i14);
            if (this.oZ7qYn) {
                i10 = 0;
            } else {
                int i15 = this.eszJ2B0a[i14 + 2];
                int i16 = 1048575 & i15;
                i10 = 1 << (i15 >>> 20);
                if (i16 != i11) {
                    i12 = rtsRj.getInt(obj, i16);
                    i11 = i16;
                }
            }
            if (ceTXybVl(iPGHyP) && !wtGiK9b(obj, i14, i12, i10)) {
                return false;
            }
            int iRCZ0V = rCZ0V(iPGHyP);
            if (iRCZ0V == 9 || iRCZ0V == 17) {
                if (wtGiK9b(obj, i14, i12, i10) && !jdF33N(obj, iPGHyP, n84TFkA9(i14))) {
                    return false;
                }
            } else if (iRCZ0V == 27) {
                if (!gA0EO(obj, iPGHyP, i14)) {
                    return false;
                }
            } else if (iRCZ0V == 60 || iRCZ0V == 68) {
                if (egsKh(obj, iHOK23P5, i14) && !jdF33N(obj, iPGHyP, n84TFkA9(i14))) {
                    return false;
                }
            } else if (iRCZ0V != 49) {
                if (iRCZ0V == 50 && !fk0tr(obj, iPGHyP, i14)) {
                    return false;
                }
            } else if (!gA0EO(obj, iPGHyP, i14)) {
                return false;
            }
        }
        return !this.osx7Pl0E || this.mTWLV.eLbhX59K(obj).ivfTYNl();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void zPJpxWz(Object obj, FjjWA4N fjjWA4N) {
        if (fjjWA4N.nyeBEo() == FjjWA4N.MY3jR.DESCENDING) {
            asrpyB(obj, fjjWA4N);
        } else if (this.oZ7qYn) {
            ax4dV(obj, fjjWA4N);
        } else {
            zgyCN88q(obj, fjjWA4N);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void zgyCN88q(Object obj, FjjWA4N fjjWA4N) {
        Iterator itOsx7Pl0E;
        Map.Entry entry;
        boolean z10;
        int i10;
        boolean z11;
        if (this.osx7Pl0E) {
            JmXmcSi jmXmcSiELbhX59K = this.mTWLV.eLbhX59K(obj);
            if (jmXmcSiELbhX59K.zDWsfFRp()) {
                itOsx7Pl0E = null;
                entry = null;
            } else {
                itOsx7Pl0E = jmXmcSiELbhX59K.osx7Pl0E();
                entry = (Map.Entry) itOsx7Pl0E.next();
            }
        } else {
            itOsx7Pl0E = null;
            entry = null;
        }
        int length = this.eszJ2B0a.length;
        Unsafe unsafe = rtsRj;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iPGHyP = pGHyP(i12);
            int iHOK23P5 = hOK23P5(i12);
            int iRCZ0V = rCZ0V(iPGHyP);
            if (this.oZ7qYn || iRCZ0V > 17) {
                z10 = true;
                entry = entry;
                i10 = 0;
            } else {
                int i14 = this.eszJ2B0a[i12 + 2];
                int i15 = i14 & 1048575;
                Map.Entry entry2 = entry;
                z10 = true;
                if (i15 != i11) {
                    i13 = unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i10 = 1 << (i14 >>> 20);
                entry = entry2;
            }
            while (entry != null && this.mTWLV.eszJ2B0a(entry) <= iHOK23P5) {
                this.mTWLV.zPJpxWz(fjjWA4N, entry);
                entry = itOsx7Pl0E.hasNext() ? (Map.Entry) itOsx7Pl0E.next() : null;
            }
            Iterator it2 = itOsx7Pl0E;
            int i16 = i10;
            long jYiLiUsMh = yiLiUsMh(iPGHyP);
            switch (iRCZ0V) {
                case 0:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.mK94T(iHOK23P5, uYRSwDm(obj, jYiLiUsMh));
                    }
                    break;
                case 1:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.fk0tr(iHOK23P5, jAM6dcNA(obj, jYiLiUsMh));
                    }
                    break;
                case 2:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.wtGiK9b(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                    }
                    break;
                case 3:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.ivfTYNl(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                    }
                    break;
                case 4:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.dUI84(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 5:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                    }
                    break;
                case 6:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.eLbhX59K(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 7:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.uYRSwDm(iHOK23P5, q1ORKN(obj, jYiLiUsMh));
                    }
                    break;
                case 8:
                    if ((i13 & i16) != 0) {
                        pIeOLUO0(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), fjjWA4N);
                    }
                    break;
                case 9:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.sgXstV(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i12));
                    }
                    break;
                case 10:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) unsafe.getObject(obj, jYiLiUsMh));
                    }
                    break;
                case 11:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.qLLw0g(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 12:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.z3luKc(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 13:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.yxejkub(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 14:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.sMxPLer(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                    }
                    break;
                case 15:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.ceTXybVl(iHOK23P5, unsafe.getInt(obj, jYiLiUsMh));
                    }
                    break;
                case 16:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.zPJpxWz(iHOK23P5, unsafe.getLong(obj, jYiLiUsMh));
                    }
                    break;
                case 17:
                    if ((i13 & i16) != 0) {
                        fjjWA4N.f4bPf(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i12));
                    }
                    break;
                case 18:
                    D4KLUvX.aNB31q(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 19:
                    D4KLUvX.rrOpSI(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 20:
                    D4KLUvX.gOqrBax(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 21:
                    D4KLUvX.dhljW(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 22:
                    D4KLUvX.yiLiUsMh(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 23:
                    D4KLUvX.m7KrVcu(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 24:
                    D4KLUvX.sVizei(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 25:
                    D4KLUvX.sgXstV(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 26:
                    D4KLUvX.oqgjooY(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N);
                    break;
                case 27:
                    D4KLUvX.bzHsCEa(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, n84TFkA9(i12));
                    break;
                case 28:
                    D4KLUvX.ydGaB1bU(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N);
                    break;
                case 29:
                    z11 = false;
                    D4KLUvX.htsFy(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 30:
                    z11 = false;
                    D4KLUvX.fIz14cTt(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 31:
                    z11 = false;
                    D4KLUvX.jNLC3lHE(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 32:
                    z11 = false;
                    D4KLUvX.kOOHmYh(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 33:
                    z11 = false;
                    D4KLUvX.wZvYQ(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 34:
                    z11 = false;
                    D4KLUvX.akPTh9t(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, false);
                    break;
                case 35:
                    D4KLUvX.aNB31q(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 36:
                    D4KLUvX.rrOpSI(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 37:
                    D4KLUvX.gOqrBax(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 38:
                    D4KLUvX.dhljW(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 39:
                    D4KLUvX.yiLiUsMh(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 40:
                    D4KLUvX.m7KrVcu(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 41:
                    D4KLUvX.sVizei(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 42:
                    D4KLUvX.sgXstV(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 43:
                    D4KLUvX.htsFy(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 44:
                    D4KLUvX.fIz14cTt(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 45:
                    D4KLUvX.jNLC3lHE(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 46:
                    D4KLUvX.kOOHmYh(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 47:
                    D4KLUvX.wZvYQ(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 48:
                    D4KLUvX.akPTh9t(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, z10);
                    break;
                case 49:
                    D4KLUvX.hOK23P5(hOK23P5(i12), (List) unsafe.getObject(obj, jYiLiUsMh), fjjWA4N, n84TFkA9(i12));
                    break;
                case 50:
                    k1RnCK1W(fjjWA4N, iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), i12);
                    break;
                case 51:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.mK94T(iHOK23P5, bzHsCEa(obj, jYiLiUsMh));
                    }
                    break;
                case 52:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.fk0tr(iHOK23P5, jNLC3lHE(obj, jYiLiUsMh));
                    }
                    break;
                case 53:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.wtGiK9b(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                    }
                    break;
                case 54:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.ivfTYNl(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                    }
                    break;
                case 55:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.dUI84(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 56:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.uTIfLNK0(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                    }
                    break;
                case 57:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.eLbhX59K(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 58:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.uYRSwDm(iHOK23P5, gOqrBax(obj, jYiLiUsMh));
                    }
                    break;
                case 59:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        pIeOLUO0(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), fjjWA4N);
                    }
                    break;
                case 60:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.sgXstV(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i12));
                    }
                    break;
                case 61:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.aNB31q(iHOK23P5, (HicDZW) unsafe.getObject(obj, jYiLiUsMh));
                    }
                    break;
                case 62:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.qLLw0g(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 63:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.z3luKc(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 64:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.yxejkub(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 65:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.sMxPLer(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                    }
                    break;
                case 66:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.ceTXybVl(iHOK23P5, kOOHmYh(obj, jYiLiUsMh));
                    }
                    break;
                case 67:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.zPJpxWz(iHOK23P5, wZvYQ(obj, jYiLiUsMh));
                    }
                    break;
                case 68:
                    if (egsKh(obj, iHOK23P5, i12)) {
                        fjjWA4N.f4bPf(iHOK23P5, unsafe.getObject(obj, jYiLiUsMh), n84TFkA9(i12));
                    }
                    break;
                default:
                    break;
            }
            i12 += 3;
            itOsx7Pl0E = it2;
        }
        Iterator it3 = itOsx7Pl0E;
        while (entry != null) {
            this.mTWLV.zPJpxWz(fjjWA4N, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        cNOKsX(this.yxejkub, obj, fjjWA4N);
    }

    public final int zlPyDfl(int i10, int i11) {
        if (i10 < this.eLbhX59K || i10 > this.zDWsfFRp) {
            return -1;
        }
        return iQPti(i10, i11);
    }
}
