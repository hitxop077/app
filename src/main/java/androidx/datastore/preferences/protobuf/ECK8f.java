package androidx.datastore.preferences.protobuf;

import com.paytm.network.utils.RedirectTrail;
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
public final class ECK8f implements D4KLUvX {
    public static final int[] jAM6dcNA = new int[0];
    public static final Unsafe rtsRj = ZIAa4n.egsKh();
    public final Object[] aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final BgOcqi ivfTYNl;
    public final Gyx10a mTWLV;
    public final B7egvu oZ7qYn;
    public final boolean osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final UvR31Td rJCQt16;
    public final boolean rjljd6i;
    public final ZQB7k uTIfLNK0;
    public final EY5bX uYRSwDm;
    public final BcXKTU yxejkub;
    public final int zDWsfFRp;
    public final int[] zPJpxWz;

    public ECK8f(int[] iArr, Object[] objArr, int i10, int i11, BgOcqi bgOcqi, B7egvu b7egvu, boolean z10, int[] iArr2, int i12, int i13, ZQB7k zQB7k, EY5bX eY5bX, BcXKTU bcXKTU, Gyx10a gyx10a, UvR31Td uvR31Td) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.dUI84 = bgOcqi instanceof H8UuVVi;
        this.oZ7qYn = b7egvu;
        this.osx7Pl0E = gyx10a != null && gyx10a.ivfTYNl(bgOcqi);
        this.rjljd6i = z10;
        this.zPJpxWz = iArr2;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = zQB7k;
        this.uYRSwDm = eY5bX;
        this.yxejkub = bcXKTU;
        this.mTWLV = gyx10a;
        this.ivfTYNl = bgOcqi;
        this.rJCQt16 = uvR31Td;
    }

    public static ECK8f aNB31q(VaiTyLF vaiTyLF, ZQB7k zQB7k, EY5bX eY5bX, BcXKTU bcXKTU, Gyx10a gyx10a, UvR31Td uvR31Td) {
        throw null;
    }

    public static boolean bsO5Vo(int i10) {
        return (i10 & 536870912) != 0;
    }

    public static long bzHsCEa(Object obj, long j10) {
        return ((Long) ZIAa4n.z3luKc(obj, j10)).longValue();
    }

    public static Field dhljW(Class cls, String str) {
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

    public static boolean eImdmIyv(Object obj, int i10, D4KLUvX d4KLUvX) {
        return d4KLUvX.zDWsfFRp(ZIAa4n.z3luKc(obj, m7KrVcu(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    public static ECK8f fIz14cTt(Q5YIo q5YIo, ZQB7k zQB7k, EY5bX eY5bX, BcXKTU bcXKTU, Gyx10a gyx10a, UvR31Td uvR31Td) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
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
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        int i31;
        Field fieldDhljW;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldDhljW2;
        int i35;
        Object obj2;
        Field fieldDhljW3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strIvfTYNl = q5YIo.ivfTYNl();
        int length = strIvfTYNl.length();
        char c10 = 55296;
        if (strIvfTYNl.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strIvfTYNl.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strIvfTYNl.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strIvfTYNl.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = jAM6dcNA;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strIvfTYNl.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strIvfTYNl.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = strIvfTYNl.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strIvfTYNl.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strIvfTYNl.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strIvfTYNl.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strIvfTYNl.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strIvfTYNl.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = strIvfTYNl.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strIvfTYNl.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = strIvfTYNl.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strIvfTYNl.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strIvfTYNl.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strIvfTYNl.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strIvfTYNl.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strIvfTYNl.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i12 = iCharAt5;
            i13 = i68;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i41 = i65;
            i16 = iCharAt6;
        }
        Unsafe unsafe = rtsRj;
        Object[] objArrZDWsfFRp = q5YIo.zDWsfFRp();
        Class<?> cls = q5YIo.aXYSYCVY().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strIvfTYNl.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strIvfTYNl.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i25 = i38;
            } else {
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt11 = strIvfTYNl.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strIvfTYNl.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i37;
            } else {
                i26 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = length;
            if ((iCharAt11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = strIvfTYNl.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strIvfTYNl.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i36;
                }
                int i87 = i82 - 51;
                int i88 = i84;
                if (i87 == 9 || i87 == 17) {
                    i33 = i11 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                } else {
                    if (i87 == 12 && (q5YIo.eLbhX59K().equals(B7egvu.PROTO2) || (iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrZDWsfFRp[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrZDWsfFRp[i34];
                    if (obj instanceof Field) {
                        fieldDhljW2 = (Field) obj;
                    } else {
                        fieldDhljW2 = dhljW(cls, (String) obj);
                        objArrZDWsfFRp[i34] = fieldDhljW2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldDhljW2);
                    i35 = i34 + 1;
                    obj2 = objArrZDWsfFRp[i35];
                    if (obj2 instanceof Field) {
                        fieldDhljW3 = (Field) obj2;
                    } else {
                        fieldDhljW3 = dhljW(cls, (String) obj2);
                        objArrZDWsfFRp[i35] = fieldDhljW3;
                    }
                    strIvfTYNl = strIvfTYNl;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldDhljW3);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrZDWsfFRp[i34];
                if (obj instanceof Field) {
                    fieldDhljW2 = (Field) obj;
                } else {
                    fieldDhljW2 = dhljW(cls, (String) obj);
                    objArrZDWsfFRp[i34] = fieldDhljW2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldDhljW2);
                i35 = i34 + 1;
                obj2 = objArrZDWsfFRp[i35];
                if (obj2 instanceof Field) {
                    fieldDhljW3 = (Field) obj2;
                } else {
                    fieldDhljW3 = dhljW(cls, (String) obj2);
                    objArrZDWsfFRp[i35] = fieldDhljW3;
                }
                strIvfTYNl = strIvfTYNl;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldDhljW3);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldDhljW4 = dhljW(cls, (String) objArrZDWsfFRp[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldDhljW4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrZDWsfFRp[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (q5YIo.eLbhX59K() == B7egvu.PROTO2 || (iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrZDWsfFRp[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldDhljW4);
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strIvfTYNl.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strIvfTYNl.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i29;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i29 = i90;
                            }
                            int i93 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrZDWsfFRp[i93];
                            if (obj3 instanceof Field) {
                                fieldDhljW = (Field) obj3;
                            } else {
                                fieldDhljW = dhljW(cls, (String) obj3);
                                objArrZDWsfFRp[i93] = fieldDhljW;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldDhljW);
                            i30 = iCharAt13 % 32;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i94;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    } else {
                        if (i82 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i11 + 2;
                            objArr[i96] = objArrZDWsfFRp[i89];
                            if ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrZDWsfFRp[i97];
                                i27 = iCharAt10;
                                i71 = i95;
                            } else {
                                i28 = i97;
                                i71 = i95;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldDhljW4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        int i98 = iObjectFieldOffset2;
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i98;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldDhljW4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    int i99 = iObjectFieldOffset2;
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    iObjectFieldOffset3 = i99;
                    i31 = iObjectFieldOffset;
                    i11 = i28;
                    i41 = i29;
                }
                i28 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldDhljW4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                int i910 = iObjectFieldOffset2;
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                iObjectFieldOffset3 = i910;
                i31 = iObjectFieldOffset;
                i11 = i28;
                i41 = i29;
            }
            int i100 = i73 + 1;
            iArr4[i73] = i27;
            int i101 = i73 + 2;
            int i102 = iObjectFieldOffset3;
            iArr4[i100] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i31;
            i73 += 3;
            iArr4[i101] = (i30 << 20) | i102;
            length = i83;
            iArr3 = iArr4;
            strIvfTYNl = strIvfTYNl;
            c10 = 55296;
        }
        return new ECK8f(iArr3, objArr, i12, i16, q5YIo.aXYSYCVY(), q5YIo.eLbhX59K(), false, iArr, i15, i69, zQB7k, eY5bX, bcXKTU, gyx10a, uvR31Td);
    }

    public static long fk0tr(Object obj, long j10) {
        return ZIAa4n.gA0EO(obj, j10);
    }

    public static boolean gA0EO(int i10) {
        return (i10 & 268435456) != 0;
    }

    public static int gOqrBax(Object obj, long j10) {
        return ((Integer) ZIAa4n.z3luKc(obj, j10)).intValue();
    }

    public static double hOK23P5(Object obj, long j10) {
        return ((Double) ZIAa4n.z3luKc(obj, j10)).doubleValue();
    }

    public static long m7KrVcu(int i10) {
        return i10 & 1048575;
    }

    public static float mTWLV(Object obj, long j10) {
        return ZIAa4n.nyeBEo(obj, j10);
    }

    public static int n84TFkA9(Object obj, long j10) {
        return ZIAa4n.wtGiK9b(obj, j10);
    }

    public static boolean nyeBEo(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof H8UuVVi) {
            return ((H8UuVVi) obj).wtGiK9b();
        }
        return true;
    }

    public static void q1ORKN(Object obj) {
        if (nyeBEo(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static boolean qLLw0g(Object obj, long j10) {
        return ZIAa4n.oyaOvpOs(obj, j10);
    }

    public static boolean rrOpSI(Object obj, long j10) {
        return ((Boolean) ZIAa4n.z3luKc(obj, j10)).booleanValue();
    }

    public static int supclA(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static double uTIfLNK0(Object obj, long j10) {
        return ZIAa4n.eTQUrp(obj, j10);
    }

    public static ECK8f ydGaB1bU(Class cls, YcaGN ycaGN, ZQB7k zQB7k, EY5bX eY5bX, BcXKTU bcXKTU, Gyx10a gyx10a, UvR31Td uvR31Td) {
        if (ycaGN instanceof Q5YIo) {
            return fIz14cTt((Q5YIo) ycaGN, zQB7k, eY5bX, bcXKTU, gyx10a, uvR31Td);
        }
        android.support.v4.media.MY3jR.eszJ2B0a(ycaGN);
        return aNB31q(null, zQB7k, eY5bX, bcXKTU, gyx10a, uvR31Td);
    }

    public static float yiLiUsMh(Object obj, long j10) {
        return ((Float) ZIAa4n.z3luKc(obj, j10)).floatValue();
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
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

    public final void ajI4U(OhhnIqrf ohhnIqrf, int i10, Object obj, int i11) {
        if (obj != null) {
            ohhnIqrf.myMyVU(i10, this.rJCQt16.aXYSYCVY(jAM6dcNA(i11)), this.rJCQt16.dUI84(obj));
        }
    }

    public final void akPTh9t(Object obj, int i10, CuakH3s9 cuakH3s9, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) {
        cuakH3s9.f4bPf(this.uYRSwDm.eLbhX59K(obj, m7KrVcu(i10)), d4KLUvX, vI3TfJlk);
    }

    public final void baBvqf(Object obj, int i10, int i11) {
        ZIAa4n.yiLiUsMh(obj, kOOHmYh(i11) & 1048575, i10);
    }

    public final boolean c1pvtY(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return sMxPLer(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    public final void ceTXybVl(Object obj, Object obj2, int i10) {
        if (sMxPLer(obj2, i10)) {
            long jM7KrVcu = m7KrVcu(cn2fu(i10));
            Unsafe unsafe = rtsRj;
            Object object = unsafe.getObject(obj2, jM7KrVcu);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + sVizei(i10) + " is present but null: " + obj2);
            }
            D4KLUvX d4KLUvXRtsRj = rtsRj(i10);
            if (!sMxPLer(obj, i10)) {
                if (nyeBEo(object)) {
                    Object objDUI84 = d4KLUvXRtsRj.dUI84();
                    d4KLUvXRtsRj.eszJ2B0a(objDUI84, object);
                    unsafe.putObject(obj, jM7KrVcu, objDUI84);
                } else {
                    unsafe.putObject(obj, jM7KrVcu, object);
                }
                pXVfQS(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM7KrVcu);
            if (!nyeBEo(object2)) {
                Object objDUI85 = d4KLUvXRtsRj.dUI84();
                d4KLUvXRtsRj.eszJ2B0a(objDUI85, object2);
                unsafe.putObject(obj, jM7KrVcu, objDUI85);
                object2 = objDUI85;
            }
            d4KLUvXRtsRj.eszJ2B0a(object2, object);
        }
    }

    public final int cn2fu(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    public final void d3penA(Object obj, Object obj2, int i10) {
        int iSVizei = sVizei(i10);
        if (jdF33N(obj2, iSVizei, i10)) {
            long jM7KrVcu = m7KrVcu(cn2fu(i10));
            Unsafe unsafe = rtsRj;
            Object object = unsafe.getObject(obj2, jM7KrVcu);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + sVizei(i10) + " is present but null: " + obj2);
            }
            D4KLUvX d4KLUvXRtsRj = rtsRj(i10);
            if (!jdF33N(obj, iSVizei, i10)) {
                if (nyeBEo(object)) {
                    Object objDUI84 = d4KLUvXRtsRj.dUI84();
                    d4KLUvXRtsRj.eszJ2B0a(objDUI84, object);
                    unsafe.putObject(obj, jM7KrVcu, objDUI84);
                } else {
                    unsafe.putObject(obj, jM7KrVcu, object);
                }
                baBvqf(obj, iSVizei, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM7KrVcu);
            if (!nyeBEo(object2)) {
                Object objDUI85 = d4KLUvXRtsRj.dUI84();
                d4KLUvXRtsRj.eszJ2B0a(objDUI85, object2);
                unsafe.putObject(obj, jM7KrVcu, objDUI85);
                object2 = objDUI85;
            }
            d4KLUvXRtsRj.eszJ2B0a(object2, object);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public Object dUI84() {
        return this.uTIfLNK0.eszJ2B0a(this.ivfTYNl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void e13FQ6(Object obj, OhhnIqrf ohhnIqrf) {
        Iterator itIvfTYNl;
        Map.Entry entry;
        iQPti(this.yxejkub, obj, ohhnIqrf);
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
            int iCn2fu = cn2fu(length);
            int iSVizei = sVizei(length);
            while (entry != null && this.mTWLV.eszJ2B0a(entry) > iSVizei) {
                this.mTWLV.zPJpxWz(ohhnIqrf, entry);
                entry = itIvfTYNl.hasNext() ? (Map.Entry) itIvfTYNl.next() : null;
            }
            switch (supclA(iCn2fu)) {
                case 0:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.mK94T(iSVizei, uTIfLNK0(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 1:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.fk0tr(iSVizei, mTWLV(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 2:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.wtGiK9b(iSVizei, fk0tr(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 3:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.ivfTYNl(iSVizei, fk0tr(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 4:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.dUI84(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 5:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.uTIfLNK0(iSVizei, fk0tr(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 6:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.eLbhX59K(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 7:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.uYRSwDm(iSVizei, qLLw0g(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 8:
                    if (sMxPLer(obj, length)) {
                        yRhi0ouT(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf);
                    }
                    break;
                case 9:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.f4bPf(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), rtsRj(length));
                    }
                    break;
                case 10:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.d3penA(iSVizei, (GU39Hcg) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 11:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.qLLw0g(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 12:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.z3luKc(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 13:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.yxejkub(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 14:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.sMxPLer(iSVizei, fk0tr(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 15:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.ceTXybVl(iSVizei, n84TFkA9(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 16:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.zPJpxWz(iSVizei, fk0tr(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 17:
                    if (sMxPLer(obj, length)) {
                        ohhnIqrf.ydGaB1bU(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), rtsRj(length));
                    }
                    break;
                case 18:
                    FtRxP0tp.ydGaB1bU(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 19:
                    FtRxP0tp.m7KrVcu(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 20:
                    FtRxP0tp.yiLiUsMh(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 21:
                    FtRxP0tp.htsFy(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 22:
                    FtRxP0tp.hOK23P5(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 23:
                    FtRxP0tp.sVizei(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 24:
                    FtRxP0tp.fIz14cTt(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 25:
                    FtRxP0tp.myMyVU(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 26:
                    FtRxP0tp.akPTh9t(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf);
                    break;
                case 27:
                    FtRxP0tp.gOqrBax(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, rtsRj(length));
                    break;
                case 28:
                    FtRxP0tp.sgXstV(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf);
                    break;
                case 29:
                    FtRxP0tp.oqgjooY(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 30:
                    FtRxP0tp.aNB31q(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 31:
                    FtRxP0tp.bzHsCEa(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 32:
                    FtRxP0tp.jNLC3lHE(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 33:
                    FtRxP0tp.kOOHmYh(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 34:
                    FtRxP0tp.wZvYQ(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, false);
                    break;
                case 35:
                    FtRxP0tp.ydGaB1bU(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 36:
                    FtRxP0tp.m7KrVcu(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 37:
                    FtRxP0tp.yiLiUsMh(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 38:
                    FtRxP0tp.htsFy(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 39:
                    FtRxP0tp.hOK23P5(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 40:
                    FtRxP0tp.sVizei(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 41:
                    FtRxP0tp.fIz14cTt(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 42:
                    FtRxP0tp.myMyVU(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 43:
                    FtRxP0tp.oqgjooY(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 44:
                    FtRxP0tp.aNB31q(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 45:
                    FtRxP0tp.bzHsCEa(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 46:
                    FtRxP0tp.jNLC3lHE(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 47:
                    FtRxP0tp.kOOHmYh(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 48:
                    FtRxP0tp.wZvYQ(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, true);
                    break;
                case 49:
                    FtRxP0tp.rrOpSI(sVizei(length), (List) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf, rtsRj(length));
                    break;
                case 50:
                    ajI4U(ohhnIqrf, iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), length);
                    break;
                case 51:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.mK94T(iSVizei, hOK23P5(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 52:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.fk0tr(iSVizei, yiLiUsMh(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 53:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.wtGiK9b(iSVizei, bzHsCEa(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 54:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.ivfTYNl(iSVizei, bzHsCEa(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 55:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.dUI84(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 56:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.uTIfLNK0(iSVizei, bzHsCEa(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 57:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.eLbhX59K(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 58:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.uYRSwDm(iSVizei, rrOpSI(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 59:
                    if (jdF33N(obj, iSVizei, length)) {
                        yRhi0ouT(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), ohhnIqrf);
                    }
                    break;
                case 60:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.f4bPf(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), rtsRj(length));
                    }
                    break;
                case 61:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.d3penA(iSVizei, (GU39Hcg) ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 62:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.qLLw0g(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 63:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.z3luKc(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 64:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.yxejkub(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 65:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.sMxPLer(iSVizei, bzHsCEa(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 66:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.ceTXybVl(iSVizei, gOqrBax(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 67:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.zPJpxWz(iSVizei, bzHsCEa(obj, m7KrVcu(iCn2fu)));
                    }
                    break;
                case 68:
                    if (jdF33N(obj, iSVizei, length)) {
                        ohhnIqrf.ydGaB1bU(iSVizei, ZIAa4n.z3luKc(obj, m7KrVcu(iCn2fu)), rtsRj(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.mTWLV.zPJpxWz(ohhnIqrf, entry);
            entry = itIvfTYNl.hasNext() ? (Map.Entry) itIvfTYNl.next() : null;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public int eLbhX59K(Object obj) {
        int i10;
        int iOsx7Pl0E;
        int length = this.eszJ2B0a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iCn2fu = cn2fu(i12);
            int iSVizei = sVizei(i12);
            long jM7KrVcu = m7KrVcu(iCn2fu);
            int iHashCode = 37;
            switch (supclA(iCn2fu)) {
                case 0:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(Double.doubleToLongBits(ZIAa4n.eTQUrp(obj, jM7KrVcu)));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iOsx7Pl0E = Float.floatToIntBits(ZIAa4n.nyeBEo(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(ZIAa4n.gA0EO(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(ZIAa4n.gA0EO(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(ZIAa4n.gA0EO(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.eLbhX59K(ZIAa4n.oyaOvpOs(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ((String) ZIAa4n.z3luKc(obj, jM7KrVcu)).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 9:
                    Object objZ3luKc = ZIAa4n.z3luKc(obj, jM7KrVcu);
                    if (objZ3luKc != null) {
                        iHashCode = objZ3luKc.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(ZIAa4n.gA0EO(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.wtGiK9b(obj, jM7KrVcu);
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iOsx7Pl0E = RkdvoZ.osx7Pl0E(ZIAa4n.gA0EO(obj, jM7KrVcu));
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 17:
                    Object objZ3luKc2 = ZIAa4n.z3luKc(obj, jM7KrVcu);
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
                    iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                    i11 = i10 + iOsx7Pl0E;
                    break;
                case 51:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(Double.doubleToLongBits(hOK23P5(obj, jM7KrVcu)));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 52:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = Float.floatToIntBits(yiLiUsMh(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 53:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(bzHsCEa(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 54:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(bzHsCEa(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 55:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 56:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(bzHsCEa(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 57:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 58:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.eLbhX59K(rrOpSI(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 59:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ((String) ZIAa4n.z3luKc(obj, jM7KrVcu)).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 60:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 61:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 62:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 63:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 64:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 65:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(bzHsCEa(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 66:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = gOqrBax(obj, jM7KrVcu);
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 67:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = RkdvoZ.osx7Pl0E(bzHsCEa(obj, jM7KrVcu));
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
                case 68:
                    if (jdF33N(obj, iSVizei, i12)) {
                        i10 = i11 * 53;
                        iOsx7Pl0E = ZIAa4n.z3luKc(obj, jM7KrVcu).hashCode();
                        i11 = i10 + iOsx7Pl0E;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.yxejkub.dUI84(obj).hashCode();
        return this.osx7Pl0E ? (iHashCode2 * 53) + this.mTWLV.eLbhX59K(obj).hashCode() : iHashCode2;
    }

    public final boolean eTQUrp(Object obj, int i10, int i11) {
        Map mapDUI84 = this.rJCQt16.dUI84(ZIAa4n.z3luKc(obj, m7KrVcu(i10)));
        if (mapDUI84.isEmpty()) {
            return true;
        }
        if (this.rJCQt16.aXYSYCVY(jAM6dcNA(i11)).eLbhX59K.getJavaType() != Ctz0A.RFQ3AA8.MESSAGE) {
            return true;
        }
        D4KLUvX d4KLUvXELbhX59K = null;
        for (Object obj2 : mapDUI84.values()) {
            if (d4KLUvXELbhX59K == null) {
                d4KLUvXELbhX59K = Db8eU7XV.eszJ2B0a().eLbhX59K(obj2.getClass());
            }
            if (!d4KLUvXELbhX59K.zDWsfFRp(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final void egsKh(Object obj, int i10, Object obj2, VI3TfJlk vI3TfJlk, CuakH3s9 cuakH3s9) {
        long jM7KrVcu = m7KrVcu(cn2fu(i10));
        Object objZ3luKc = ZIAa4n.z3luKc(obj, jM7KrVcu);
        if (objZ3luKc == null) {
            objZ3luKc = this.rJCQt16.osx7Pl0E(obj2);
            ZIAa4n.bzHsCEa(obj, jM7KrVcu, objZ3luKc);
        } else if (this.rJCQt16.oZ7qYn(objZ3luKc)) {
            Object objOsx7Pl0E = this.rJCQt16.osx7Pl0E(obj2);
            this.rJCQt16.eszJ2B0a(objOsx7Pl0E, objZ3luKc);
            ZIAa4n.bzHsCEa(obj, jM7KrVcu, objOsx7Pl0E);
            objZ3luKc = objOsx7Pl0E;
        }
        cuakH3s9.myMyVU(this.rJCQt16.ivfTYNl(objZ3luKc), this.rJCQt16.aXYSYCVY(obj2), vI3TfJlk);
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void eszJ2B0a(Object obj, Object obj2) {
        q1ORKN(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            f4bPf(obj, obj2, i10);
        }
        FtRxP0tp.fk0tr(this.yxejkub, obj, obj2);
        if (this.osx7Pl0E) {
            FtRxP0tp.jdF33N(this.mTWLV, obj, obj2);
        }
    }

    public final void f4bPf(Object obj, Object obj2, int i10) {
        int iCn2fu = cn2fu(i10);
        long jM7KrVcu = m7KrVcu(iCn2fu);
        int iSVizei = sVizei(i10);
        switch (supclA(iCn2fu)) {
            case 0:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.rrOpSI(obj, jM7KrVcu, ZIAa4n.eTQUrp(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 1:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.hOK23P5(obj, jM7KrVcu, ZIAa4n.nyeBEo(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 2:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.gOqrBax(obj, jM7KrVcu, ZIAa4n.gA0EO(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 3:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.gOqrBax(obj, jM7KrVcu, ZIAa4n.gA0EO(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 4:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 5:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.gOqrBax(obj, jM7KrVcu, ZIAa4n.gA0EO(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 6:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 7:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.sgXstV(obj, jM7KrVcu, ZIAa4n.oyaOvpOs(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 8:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.bzHsCEa(obj, jM7KrVcu, ZIAa4n.z3luKc(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 9:
                ceTXybVl(obj, obj2, i10);
                break;
            case 10:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.bzHsCEa(obj, jM7KrVcu, ZIAa4n.z3luKc(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 11:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 12:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 13:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 14:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.gOqrBax(obj, jM7KrVcu, ZIAa4n.gA0EO(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 15:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.yiLiUsMh(obj, jM7KrVcu, ZIAa4n.wtGiK9b(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 16:
                if (sMxPLer(obj2, i10)) {
                    ZIAa4n.gOqrBax(obj, jM7KrVcu, ZIAa4n.gA0EO(obj2, jM7KrVcu));
                    pXVfQS(obj, i10);
                }
                break;
            case 17:
                ceTXybVl(obj, obj2, i10);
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
                this.uYRSwDm.eszJ2B0a(obj, obj2, jM7KrVcu);
                break;
            case 50:
                FtRxP0tp.gA0EO(this.rJCQt16, obj, obj2, jM7KrVcu);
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
                if (jdF33N(obj2, iSVizei, i10)) {
                    ZIAa4n.bzHsCEa(obj, jM7KrVcu, ZIAa4n.z3luKc(obj2, jM7KrVcu));
                    baBvqf(obj, iSVizei, i10);
                }
                break;
            case 60:
                d3penA(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (jdF33N(obj2, iSVizei, i10)) {
                    ZIAa4n.bzHsCEa(obj, jM7KrVcu, ZIAa4n.z3luKc(obj2, jM7KrVcu));
                    baBvqf(obj, iSVizei, i10);
                }
                break;
            case 68:
                d3penA(obj, obj2, i10);
                break;
        }
    }

    public final void gbFHS2(Object obj, int i10, int i11, Object obj2) {
        rtsRj.putObject(obj, m7KrVcu(cn2fu(i11)), obj2);
        baBvqf(obj, i10, i11);
    }

    public final void htsFy(Object obj, int i10, CuakH3s9 cuakH3s9) {
        if (bsO5Vo(i10)) {
            cuakH3s9.eTQUrp(this.uYRSwDm.eLbhX59K(obj, m7KrVcu(i10)));
        } else {
            cuakH3s9.yxejkub(this.uYRSwDm.eLbhX59K(obj, m7KrVcu(i10)));
        }
    }

    public final void iQPti(BcXKTU bcXKTU, Object obj, OhhnIqrf ohhnIqrf) {
        bcXKTU.oyaOvpOs(bcXKTU.dUI84(obj), ohhnIqrf);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void ivfTYNl(Object obj) {
        if (nyeBEo(obj)) {
            if (obj instanceof H8UuVVi) {
                H8UuVVi h8UuVVi = (H8UuVVi) obj;
                h8UuVVi.q1ORKN();
                h8UuVVi.qLLw0g();
                h8UuVVi.gA0EO();
            }
            int length = this.eszJ2B0a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iCn2fu = cn2fu(i10);
                long jM7KrVcu = m7KrVcu(iCn2fu);
                int iSupclA = supclA(iCn2fu);
                if (iSupclA != 9) {
                    if (iSupclA != 60 && iSupclA != 68) {
                        switch (iSupclA) {
                            case 17:
                                if (sMxPLer(obj, i10)) {
                                    rtsRj(i10).ivfTYNl(rtsRj.getObject(obj, jM7KrVcu));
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
                                this.uYRSwDm.aXYSYCVY(obj, jM7KrVcu);
                                break;
                            case 50:
                                Unsafe unsafe = rtsRj;
                                Object object = unsafe.getObject(obj, jM7KrVcu);
                                if (object != null) {
                                    unsafe.putObject(obj, jM7KrVcu, this.rJCQt16.eLbhX59K(object));
                                }
                                break;
                        }
                    } else if (jdF33N(obj, sVizei(i10), i10)) {
                        rtsRj(i10).ivfTYNl(rtsRj.getObject(obj, jM7KrVcu));
                    }
                } else if (sMxPLer(obj, i10)) {
                    rtsRj(i10).ivfTYNl(rtsRj.getObject(obj, jM7KrVcu));
                }
            }
            this.yxejkub.zPJpxWz(obj);
            if (this.osx7Pl0E) {
                this.mTWLV.osx7Pl0E(obj);
            }
        }
    }

    public final Object jAM6dcNA(int i10) {
        return this.aXYSYCVY[(i10 / 3) * 2];
    }

    public final int jNLC3lHE(int i10) {
        if (i10 < this.eLbhX59K || i10 > this.zDWsfFRp) {
            return -1;
        }
        return zlPyDfl(i10, 0);
    }

    public final boolean jdF33N(Object obj, int i10, int i11) {
        return ZIAa4n.wtGiK9b(obj, (long) (kOOHmYh(i11) & 1048575)) == i10;
    }

    public final int kOOHmYh(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    public final boolean mK94T(Object obj, int i10, int i11) {
        List list = (List) ZIAa4n.z3luKc(obj, m7KrVcu(i10));
        if (list.isEmpty()) {
            return true;
        }
        D4KLUvX d4KLUvXRtsRj = rtsRj(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!d4KLUvXRtsRj.zDWsfFRp(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    public final Object myMyVU(Object obj, int i10) {
        D4KLUvX d4KLUvXRtsRj = rtsRj(i10);
        long jM7KrVcu = m7KrVcu(cn2fu(i10));
        if (!sMxPLer(obj, i10)) {
            return d4KLUvXRtsRj.dUI84();
        }
        Object object = rtsRj.getObject(obj, jM7KrVcu);
        if (nyeBEo(object)) {
            return object;
        }
        Object objDUI84 = d4KLUvXRtsRj.dUI84();
        if (object != null) {
            d4KLUvXRtsRj.eszJ2B0a(objDUI84, object);
        }
        return objDUI84;
    }

    public final void oFBLnx7(Object obj, int i10, Object obj2) {
        rtsRj.putObject(obj, m7KrVcu(cn2fu(i10)), obj2);
        pXVfQS(obj, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void oZ7qYn(Object obj, OhhnIqrf ohhnIqrf) {
        if (ohhnIqrf.nyeBEo() == OhhnIqrf.MY3jR.DESCENDING) {
            e13FQ6(obj, ohhnIqrf);
        } else {
            qCP0O(obj, ohhnIqrf);
        }
    }

    public final void oqgjooY(Object obj, int i10, CuakH3s9 cuakH3s9) {
        if (bsO5Vo(i10)) {
            ZIAa4n.bzHsCEa(obj, m7KrVcu(i10), cuakH3s9.ceTXybVl());
        } else if (this.dUI84) {
            ZIAa4n.bzHsCEa(obj, m7KrVcu(i10), cuakH3s9.z3luKc());
        } else {
            ZIAa4n.bzHsCEa(obj, m7KrVcu(i10), cuakH3s9.oZ7qYn());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v2 androidx.datastore.preferences.protobuf.ECK8f) = 
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v24 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v30 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
  (r0v1 androidx.datastore.preferences.protobuf.ECK8f)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0552: PHI (r1v4 java.lang.Object) = 
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v5 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public int osx7Pl0E(Object obj) {
        int i10;
        int iRjljd6i;
        int iRJCQt16;
        int iC1pvtY;
        int iRjljd6i2;
        int iFIz14cTt;
        int iM7KrVcu;
        ECK8f eCK8f = this;
        Object obj2 = obj;
        Unsafe unsafe = rtsRj;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i12 < eCK8f.eszJ2B0a.length) {
            int iCn2fu = eCK8f.cn2fu(i12);
            int iSupclA = supclA(iCn2fu);
            int iSVizei = eCK8f.sVizei(i12);
            int i16 = eCK8f.eszJ2B0a[i12 + 2];
            int i17 = i16 & i11;
            if (iSupclA <= 17) {
                if (i17 != i15) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(obj2, i17);
                    i15 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = i14;
            long jM7KrVcu = m7KrVcu(iCn2fu);
            if (iSupclA < JmXmcSi.DOUBLE_LIST_PACKED.id() || iSupclA > JmXmcSi.SINT64_LIST_PACKED.id()) {
                i17 = 0;
            }
            switch (iSupclA) {
                case 0:
                    if (!eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rjljd6i(iSVizei, 0.0d);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 1:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.rJCQt16(iSVizei, 0.0f);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 2:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.c1pvtY(iSVizei, unsafe.getLong(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 3:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.rrOpSI(iSVizei, unsafe.getLong(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 4:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.bsO5Vo(iSVizei, unsafe.getInt(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 5:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.yxejkub(iSVizei, 0L);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 6:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.uTIfLNK0(iSVizei, 0);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 7:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.zDWsfFRp(iSVizei, true);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 8:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        Object object = unsafe.getObject(obj2, jM7KrVcu);
                        iC1pvtY = object instanceof GU39Hcg ? Lx1jI.dUI84(iSVizei, (GU39Hcg) object) : Lx1jI.ydGaB1bU(iSVizei, (String) object);
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 9:
                    if (!eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = FtRxP0tp.yxejkub(iSVizei, unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 10:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.dUI84(iSVizei, (GU39Hcg) unsafe.getObject(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 11:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.sVizei(iSVizei, unsafe.getInt(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 12:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.qLLw0g(iSVizei, unsafe.getInt(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 13:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.fk0tr(iSVizei, 0);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 14:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iRJCQt16 = Lx1jI.egsKh(iSVizei, 0L);
                        i14 = i18 + iRJCQt16;
                        eCK8f = this;
                        obj2 = obj;
                    }
                    eCK8f = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 15:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.d3penA(iSVizei, unsafe.getInt(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 16:
                    if (eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iC1pvtY = Lx1jI.myMyVU(iSVizei, unsafe.getLong(obj2, jM7KrVcu));
                        i14 = i18 + iC1pvtY;
                        eCK8f = this;
                    }
                    eCK8f = this;
                    i14 = i18;
                    break;
                case 17:
                    if (!eCK8f.c1pvtY(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rtsRj(iSVizei, (BgOcqi) unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 18:
                    iRjljd6i = FtRxP0tp.oZ7qYn(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 19:
                    iRjljd6i = FtRxP0tp.osx7Pl0E(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 20:
                    iRjljd6i = FtRxP0tp.uTIfLNK0(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 21:
                    iRjljd6i = FtRxP0tp.c1pvtY(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 22:
                    iRjljd6i = FtRxP0tp.qLLw0g(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 23:
                    iRjljd6i = FtRxP0tp.oZ7qYn(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 24:
                    iRjljd6i = FtRxP0tp.osx7Pl0E(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 25:
                    iRjljd6i = FtRxP0tp.eszJ2B0a(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 26:
                    iRjljd6i = FtRxP0tp.n84TFkA9(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu));
                    i14 = i18 + iRjljd6i;
                    break;
                case 27:
                    iRjljd6i = FtRxP0tp.mTWLV(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                    i14 = i18 + iRjljd6i;
                    break;
                case 28:
                    iRjljd6i = FtRxP0tp.eLbhX59K(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu));
                    i14 = i18 + iRjljd6i;
                    break;
                case 29:
                    iRjljd6i = FtRxP0tp.bsO5Vo(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 30:
                    iRjljd6i = FtRxP0tp.zDWsfFRp(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 31:
                    iRjljd6i = FtRxP0tp.osx7Pl0E(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 32:
                    iRjljd6i = FtRxP0tp.oZ7qYn(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 33:
                    iRjljd6i = FtRxP0tp.rJCQt16(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 34:
                    iRjljd6i = FtRxP0tp.rtsRj(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), false);
                    i14 = i18 + iRjljd6i;
                    break;
                case 35:
                    iRjljd6i2 = FtRxP0tp.rjljd6i((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 36:
                    iRjljd6i2 = FtRxP0tp.dUI84((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 37:
                    iRjljd6i2 = FtRxP0tp.uYRSwDm((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 38:
                    iRjljd6i2 = FtRxP0tp.eImdmIyv((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 39:
                    iRjljd6i2 = FtRxP0tp.q1ORKN((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 40:
                    iRjljd6i2 = FtRxP0tp.rjljd6i((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 41:
                    iRjljd6i2 = FtRxP0tp.dUI84((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 42:
                    iRjljd6i2 = FtRxP0tp.aXYSYCVY((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 43:
                    iRjljd6i2 = FtRxP0tp.sMxPLer((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 44:
                    iRjljd6i2 = FtRxP0tp.ivfTYNl((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 45:
                    iRjljd6i2 = FtRxP0tp.dUI84((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 46:
                    iRjljd6i2 = FtRxP0tp.rjljd6i((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 47:
                    iRjljd6i2 = FtRxP0tp.jAM6dcNA((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 48:
                    iRjljd6i2 = FtRxP0tp.oyaOvpOs((List) unsafe.getObject(obj2, jM7KrVcu));
                    if (iRjljd6i2 <= 0) {
                        i14 = i18;
                    } else {
                        if (eCK8f.rjljd6i) {
                            unsafe.putInt(obj2, i17, iRjljd6i2);
                        }
                        iFIz14cTt = Lx1jI.fIz14cTt(iSVizei);
                        iM7KrVcu = Lx1jI.m7KrVcu(iRjljd6i2);
                        i14 = i18 + iFIz14cTt + iM7KrVcu + iRjljd6i2;
                    }
                    break;
                case 49:
                    iRjljd6i = FtRxP0tp.zPJpxWz(iSVizei, (List) unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                    i14 = i18 + iRjljd6i;
                    break;
                case 50:
                    iRjljd6i = eCK8f.rJCQt16.zDWsfFRp(iSVizei, unsafe.getObject(obj2, jM7KrVcu), eCK8f.jAM6dcNA(i12));
                    i14 = i18 + iRjljd6i;
                    break;
                case 51:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rjljd6i(iSVizei, 0.0d);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 52:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rJCQt16(iSVizei, 0.0f);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 53:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.c1pvtY(iSVizei, bzHsCEa(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 54:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rrOpSI(iSVizei, bzHsCEa(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 55:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.bsO5Vo(iSVizei, gOqrBax(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 56:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.yxejkub(iSVizei, 0L);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 57:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.uTIfLNK0(iSVizei, 0);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 58:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.zDWsfFRp(iSVizei, true);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 59:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jM7KrVcu);
                        iRjljd6i = object2 instanceof GU39Hcg ? Lx1jI.dUI84(iSVizei, (GU39Hcg) object2) : Lx1jI.ydGaB1bU(iSVizei, (String) object2);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 60:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = FtRxP0tp.yxejkub(iSVizei, unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 61:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.dUI84(iSVizei, (GU39Hcg) unsafe.getObject(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 62:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.sVizei(iSVizei, gOqrBax(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 63:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.qLLw0g(iSVizei, gOqrBax(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 64:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.fk0tr(iSVizei, 0);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 65:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.egsKh(iSVizei, 0L);
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 66:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.d3penA(iSVizei, gOqrBax(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 67:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.myMyVU(iSVizei, bzHsCEa(obj2, jM7KrVcu));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                case 68:
                    if (!eCK8f.jdF33N(obj2, iSVizei, i12)) {
                        i14 = i18;
                    } else {
                        iRjljd6i = Lx1jI.rtsRj(iSVizei, (BgOcqi) unsafe.getObject(obj2, jM7KrVcu), eCK8f.rtsRj(i12));
                        i14 = i18 + iRjljd6i;
                    }
                    break;
                default:
                    i14 = i18;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        int iOyaOvpOs = i14 + eCK8f.oyaOvpOs(eCK8f.yxejkub, obj2);
        return eCK8f.osx7Pl0E ? iOyaOvpOs + eCK8f.mTWLV.eLbhX59K(obj2).oZ7qYn() : iOyaOvpOs;
    }

    public final int oyaOvpOs(BcXKTU bcXKTU, Object obj) {
        return bcXKTU.oZ7qYn(bcXKTU.dUI84(obj));
    }

    public final void pXVfQS(Object obj, int i10) {
        int iKOOHmYh = kOOHmYh(i10);
        long j10 = 1048575 & iKOOHmYh;
        if (j10 == 1048575) {
            return;
        }
        ZIAa4n.yiLiUsMh(obj, j10, (1 << (iKOOHmYh >>> 20)) | ZIAa4n.wtGiK9b(obj, j10));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final void qCP0O(Object obj, OhhnIqrf ohhnIqrf) {
        Map.Entry entry;
        Iterator it2;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        ECK8f eCK8f = this;
        if (eCK8f.osx7Pl0E) {
            AXWzg4r aXWzg4rELbhX59K = eCK8f.mTWLV.eLbhX59K(obj);
            if (aXWzg4rELbhX59K.zPJpxWz()) {
                entry = null;
                it2 = null;
            } else {
                Iterator itUYRSwDm = aXWzg4rELbhX59K.uYRSwDm();
                entry = (Map.Entry) itUYRSwDm.next();
                it2 = itUYRSwDm;
            }
        } else {
            entry = null;
            it2 = null;
        }
        int length = eCK8f.eszJ2B0a.length;
        Unsafe unsafe = rtsRj;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iCn2fu = eCK8f.cn2fu(i14);
            int iSVizei = eCK8f.sVizei(i14);
            int iSupclA = supclA(iCn2fu);
            if (iSupclA <= 17) {
                int i16 = eCK8f.eszJ2B0a[i14 + 2];
                z10 = true;
                int i17 = i16 & 1048575;
                if (i17 != i13) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && eCK8f.mTWLV.eszJ2B0a(entry) <= iSVizei) {
                eCK8f.mTWLV.zPJpxWz(ohhnIqrf, entry);
                entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
            }
            long jM7KrVcu = m7KrVcu(iCn2fu);
            switch (iSupclA) {
                case 0:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.mK94T(iSVizei, uTIfLNK0(obj, jM7KrVcu));
                    }
                    break;
                case 1:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.fk0tr(iSVizei, mTWLV(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 2:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.wtGiK9b(iSVizei, unsafe.getLong(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 3:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.ivfTYNl(iSVizei, unsafe.getLong(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 4:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.dUI84(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 5:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.uTIfLNK0(iSVizei, unsafe.getLong(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 6:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.eLbhX59K(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 7:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.uYRSwDm(iSVizei, qLLw0g(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 8:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        eCK8f.yRhi0ouT(iSVizei, unsafe.getObject(obj, jM7KrVcu), ohhnIqrf);
                    }
                    break;
                case 9:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.f4bPf(iSVizei, unsafe.getObject(obj, jM7KrVcu), eCK8f.rtsRj(i14));
                    }
                    break;
                case 10:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.d3penA(iSVizei, (GU39Hcg) unsafe.getObject(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 11:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.qLLw0g(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 12:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.z3luKc(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 13:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.yxejkub(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 14:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.sMxPLer(iSVizei, unsafe.getLong(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 15:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.ceTXybVl(iSVizei, unsafe.getInt(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 16:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.zPJpxWz(iSVizei, unsafe.getLong(obj, jM7KrVcu));
                    }
                    eCK8f = this;
                    break;
                case 17:
                    if (eCK8f.c1pvtY(obj, i14, i10, i11, i12)) {
                        ohhnIqrf.ydGaB1bU(iSVizei, unsafe.getObject(obj, jM7KrVcu), eCK8f.rtsRj(i14));
                    }
                    break;
                case 18:
                    FtRxP0tp.ydGaB1bU(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 19:
                    FtRxP0tp.m7KrVcu(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 20:
                    FtRxP0tp.yiLiUsMh(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 21:
                    FtRxP0tp.htsFy(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 22:
                    FtRxP0tp.hOK23P5(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 23:
                    FtRxP0tp.sVizei(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 24:
                    FtRxP0tp.fIz14cTt(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 25:
                    FtRxP0tp.myMyVU(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 26:
                    FtRxP0tp.akPTh9t(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf);
                    break;
                case 27:
                    FtRxP0tp.gOqrBax(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, eCK8f.rtsRj(i14));
                    break;
                case 28:
                    FtRxP0tp.sgXstV(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf);
                    break;
                case 29:
                    z11 = false;
                    FtRxP0tp.oqgjooY(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 30:
                    z11 = false;
                    FtRxP0tp.aNB31q(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 31:
                    z11 = false;
                    FtRxP0tp.bzHsCEa(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 32:
                    z11 = false;
                    FtRxP0tp.jNLC3lHE(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 33:
                    z11 = false;
                    FtRxP0tp.kOOHmYh(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 34:
                    z11 = false;
                    FtRxP0tp.wZvYQ(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, false);
                    break;
                case 35:
                    FtRxP0tp.ydGaB1bU(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 36:
                    FtRxP0tp.m7KrVcu(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 37:
                    FtRxP0tp.yiLiUsMh(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 38:
                    FtRxP0tp.htsFy(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 39:
                    FtRxP0tp.hOK23P5(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 40:
                    FtRxP0tp.sVizei(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 41:
                    FtRxP0tp.fIz14cTt(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 42:
                    FtRxP0tp.myMyVU(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 43:
                    FtRxP0tp.oqgjooY(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 44:
                    FtRxP0tp.aNB31q(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 45:
                    FtRxP0tp.bzHsCEa(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 46:
                    FtRxP0tp.jNLC3lHE(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 47:
                    FtRxP0tp.kOOHmYh(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 48:
                    FtRxP0tp.wZvYQ(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, z10);
                    break;
                case 49:
                    FtRxP0tp.rrOpSI(eCK8f.sVizei(i14), (List) unsafe.getObject(obj, jM7KrVcu), ohhnIqrf, eCK8f.rtsRj(i14));
                    break;
                case 50:
                    eCK8f.ajI4U(ohhnIqrf, iSVizei, unsafe.getObject(obj, jM7KrVcu), i14);
                    break;
                case 51:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.mK94T(iSVizei, hOK23P5(obj, jM7KrVcu));
                    }
                    break;
                case 52:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.fk0tr(iSVizei, yiLiUsMh(obj, jM7KrVcu));
                    }
                    break;
                case 53:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.wtGiK9b(iSVizei, bzHsCEa(obj, jM7KrVcu));
                    }
                    break;
                case 54:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.ivfTYNl(iSVizei, bzHsCEa(obj, jM7KrVcu));
                    }
                    break;
                case 55:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.dUI84(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 56:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.uTIfLNK0(iSVizei, bzHsCEa(obj, jM7KrVcu));
                    }
                    break;
                case 57:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.eLbhX59K(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 58:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.uYRSwDm(iSVizei, rrOpSI(obj, jM7KrVcu));
                    }
                    break;
                case 59:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        eCK8f.yRhi0ouT(iSVizei, unsafe.getObject(obj, jM7KrVcu), ohhnIqrf);
                    }
                    break;
                case 60:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.f4bPf(iSVizei, unsafe.getObject(obj, jM7KrVcu), eCK8f.rtsRj(i14));
                    }
                    break;
                case 61:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.d3penA(iSVizei, (GU39Hcg) unsafe.getObject(obj, jM7KrVcu));
                    }
                    break;
                case 62:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.qLLw0g(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 63:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.z3luKc(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 64:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.yxejkub(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 65:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.sMxPLer(iSVizei, bzHsCEa(obj, jM7KrVcu));
                    }
                    break;
                case 66:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.ceTXybVl(iSVizei, gOqrBax(obj, jM7KrVcu));
                    }
                    break;
                case 67:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.zPJpxWz(iSVizei, bzHsCEa(obj, jM7KrVcu));
                    }
                    break;
                case 68:
                    if (eCK8f.jdF33N(obj, iSVizei, i14)) {
                        ohhnIqrf.ydGaB1bU(iSVizei, unsafe.getObject(obj, jM7KrVcu), eCK8f.rtsRj(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            eCK8f.mTWLV.zPJpxWz(ohhnIqrf, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        eCK8f.iQPti(eCK8f.yxejkub, obj, ohhnIqrf);
    }

    public final RkdvoZ.MY3jR rJCQt16(int i10) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.aXYSYCVY[((i10 / 3) * 2) + 1]);
        return null;
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void rjljd6i(Object obj, CuakH3s9 cuakH3s9, VI3TfJlk vI3TfJlk) throws Throwable {
        vI3TfJlk.getClass();
        q1ORKN(obj);
        z3luKc(this.yxejkub, this.mTWLV, obj, cuakH3s9, vI3TfJlk);
    }

    public final D4KLUvX rtsRj(int i10) {
        int i11 = (i10 / 3) * 2;
        D4KLUvX d4KLUvX = (D4KLUvX) this.aXYSYCVY[i11];
        if (d4KLUvX != null) {
            return d4KLUvX;
        }
        D4KLUvX d4KLUvXELbhX59K = Db8eU7XV.eszJ2B0a().eLbhX59K((Class) this.aXYSYCVY[i11 + 1]);
        this.aXYSYCVY[i11] = d4KLUvXELbhX59K;
        return d4KLUvXELbhX59K;
    }

    public final boolean sMxPLer(Object obj, int i10) {
        int iKOOHmYh = kOOHmYh(i10);
        long j10 = 1048575 & iKOOHmYh;
        if (j10 != 1048575) {
            return (ZIAa4n.wtGiK9b(obj, j10) & (1 << (iKOOHmYh >>> 20))) != 0;
        }
        int iCn2fu = cn2fu(i10);
        long jM7KrVcu = m7KrVcu(iCn2fu);
        switch (supclA(iCn2fu)) {
            case 0:
                return Double.doubleToRawLongBits(ZIAa4n.eTQUrp(obj, jM7KrVcu)) != 0;
            case 1:
                return Float.floatToRawIntBits(ZIAa4n.nyeBEo(obj, jM7KrVcu)) != 0;
            case 2:
                return ZIAa4n.gA0EO(obj, jM7KrVcu) != 0;
            case 3:
                return ZIAa4n.gA0EO(obj, jM7KrVcu) != 0;
            case 4:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 5:
                return ZIAa4n.gA0EO(obj, jM7KrVcu) != 0;
            case 6:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 7:
                return ZIAa4n.oyaOvpOs(obj, jM7KrVcu);
            case 8:
                Object objZ3luKc = ZIAa4n.z3luKc(obj, jM7KrVcu);
                if (objZ3luKc instanceof String) {
                    return !((String) objZ3luKc).isEmpty();
                }
                if (objZ3luKc instanceof GU39Hcg) {
                    return !GU39Hcg.EMPTY.equals(objZ3luKc);
                }
                throw new IllegalArgumentException();
            case 9:
                return ZIAa4n.z3luKc(obj, jM7KrVcu) != null;
            case 10:
                return !GU39Hcg.EMPTY.equals(ZIAa4n.z3luKc(obj, jM7KrVcu));
            case 11:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 12:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 13:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 14:
                return ZIAa4n.gA0EO(obj, jM7KrVcu) != 0;
            case 15:
                return ZIAa4n.wtGiK9b(obj, jM7KrVcu) != 0;
            case 16:
                return ZIAa4n.gA0EO(obj, jM7KrVcu) != 0;
            case 17:
                return ZIAa4n.z3luKc(obj, jM7KrVcu) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final int sVizei(int i10) {
        return this.eszJ2B0a[i10];
    }

    public final Object sgXstV(Object obj, int i10, int i11) {
        D4KLUvX d4KLUvXRtsRj = rtsRj(i11);
        if (!jdF33N(obj, i10, i11)) {
            return d4KLUvXRtsRj.dUI84();
        }
        Object object = rtsRj.getObject(obj, m7KrVcu(cn2fu(i11)));
        if (nyeBEo(object)) {
            return object;
        }
        Object objDUI84 = d4KLUvXRtsRj.dUI84();
        if (object != null) {
            d4KLUvXRtsRj.eszJ2B0a(objDUI84, object);
        }
        return objDUI84;
    }

    public final boolean uYRSwDm(Object obj, Object obj2, int i10) {
        int iCn2fu = cn2fu(i10);
        long jM7KrVcu = m7KrVcu(iCn2fu);
        switch (supclA(iCn2fu)) {
            case 0:
                return zPJpxWz(obj, obj2, i10) && Double.doubleToLongBits(ZIAa4n.eTQUrp(obj, jM7KrVcu)) == Double.doubleToLongBits(ZIAa4n.eTQUrp(obj2, jM7KrVcu));
            case 1:
                return zPJpxWz(obj, obj2, i10) && Float.floatToIntBits(ZIAa4n.nyeBEo(obj, jM7KrVcu)) == Float.floatToIntBits(ZIAa4n.nyeBEo(obj2, jM7KrVcu));
            case 2:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.gA0EO(obj, jM7KrVcu) == ZIAa4n.gA0EO(obj2, jM7KrVcu);
            case 3:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.gA0EO(obj, jM7KrVcu) == ZIAa4n.gA0EO(obj2, jM7KrVcu);
            case 4:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 5:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.gA0EO(obj, jM7KrVcu) == ZIAa4n.gA0EO(obj2, jM7KrVcu);
            case 6:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 7:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.oyaOvpOs(obj, jM7KrVcu) == ZIAa4n.oyaOvpOs(obj2, jM7KrVcu);
            case 8:
                return zPJpxWz(obj, obj2, i10) && FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
            case 9:
                return zPJpxWz(obj, obj2, i10) && FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
            case 10:
                return zPJpxWz(obj, obj2, i10) && FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
            case 11:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 12:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 13:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 14:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.gA0EO(obj, jM7KrVcu) == ZIAa4n.gA0EO(obj2, jM7KrVcu);
            case 15:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.wtGiK9b(obj, jM7KrVcu) == ZIAa4n.wtGiK9b(obj2, jM7KrVcu);
            case 16:
                return zPJpxWz(obj, obj2, i10) && ZIAa4n.gA0EO(obj, jM7KrVcu) == ZIAa4n.gA0EO(obj2, jM7KrVcu);
            case 17:
                return zPJpxWz(obj, obj2, i10) && FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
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
                return FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
            case 50:
                return FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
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
                return wtGiK9b(obj, obj2, i10) && FtRxP0tp.egsKh(ZIAa4n.z3luKc(obj, jM7KrVcu), ZIAa4n.z3luKc(obj2, jM7KrVcu));
            default:
                return true;
        }
    }

    public final void wZvYQ(Object obj, long j10, CuakH3s9 cuakH3s9, D4KLUvX d4KLUvX, VI3TfJlk vI3TfJlk) {
        cuakH3s9.ydGaB1bU(this.uYRSwDm.eLbhX59K(obj, j10), d4KLUvX, vI3TfJlk);
    }

    public final boolean wtGiK9b(Object obj, Object obj2, int i10) {
        long jKOOHmYh = kOOHmYh(i10) & 1048575;
        return ZIAa4n.wtGiK9b(obj, jKOOHmYh) == ZIAa4n.wtGiK9b(obj2, jKOOHmYh);
    }

    public final void yRhi0ouT(int i10, Object obj, OhhnIqrf ohhnIqrf) {
        if (obj instanceof String) {
            ohhnIqrf.zDWsfFRp(i10, (String) obj);
        } else {
            ohhnIqrf.d3penA(i10, (GU39Hcg) obj);
        }
    }

    public final Object yxejkub(Object obj, int i10, Object obj2, BcXKTU bcXKTU, Object obj3) {
        sVizei(i10);
        if (ZIAa4n.z3luKc(obj, m7KrVcu(cn2fu(i10))) == null) {
            return obj2;
        }
        rJCQt16(i10);
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:232:0x06d8 A[Catch: all -> 0x06f9, TRY_LEAVE, TryCatch #13 {all -> 0x06f9, blocks: (B:230:0x06d2, B:232:0x06d8, B:243:0x06fd, B:244:0x0702), top: B:279:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x06e5 A[LOOP:2: B:235:0x06e1->B:237:0x06e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:242:0x06fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x06fd A[Catch: all -> 0x06f9, TRY_ENTER, TryCatch #13 {all -> 0x06f9, blocks: (B:230:0x06d2, B:232:0x06d8, B:243:0x06fd, B:244:0x0702), top: B:279:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0710 A[LOOP:3: B:247:0x070c->B:249:0x0710, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0733 A[LOOP:4: B:257:0x072f->B:259:0x0733, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:262:0x0746  */
    /* JADX WARN: Code duplicated, block: B:321:0x06de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:? A[RETURN, SYNTHETIC] */
    public final void z3luKc(BcXKTU bcXKTU, Gyx10a gyx10a, Object obj, CuakH3s9 cuakH3s9, VI3TfJlk vI3TfJlk) throws Throwable {
        Object obj2;
        int i10;
        Object objYxejkub;
        BcXKTU bcXKTU2;
        ECK8f eCK8f;
        Object obj3;
        Object objOsx7Pl0E;
        BcXKTU bcXKTU3;
        Gyx10a gyx10a2;
        Object objAXYSYCVY;
        BcXKTU bcXKTU4;
        int i11;
        Object objYxejkub2;
        int i12;
        CuakH3s9 cuakH3s10;
        ECK8f eCK8f2;
        Object obj4;
        Object obj5;
        ECK8f eCK8f3 = this;
        VI3TfJlk vI3TfJlk2 = vI3TfJlk;
        AXWzg4r aXWzg4rZDWsfFRp = null;
        Object objDUI84 = null;
        while (true) {
            try {
                int iUYRSwDm = cuakH3s9.uYRSwDm();
                int iJNLC3lHE = eCK8f3.jNLC3lHE(iUYRSwDm);
                if (iJNLC3lHE >= 0) {
                    obj3 = obj;
                    vI3TfJlk = vI3TfJlk2;
                    objOsx7Pl0E = objDUI84;
                    bcXKTU3 = bcXKTU;
                    CuakH3s9 cuakH3s11 = cuakH3s9;
                    try {
                        int iCn2fu = eCK8f3.cn2fu(iJNLC3lHE);
                        try {
                            switch (supclA(iCn2fu)) {
                                case 0:
                                    ZIAa4n.rrOpSI(obj3, m7KrVcu(iCn2fu), cuakH3s11.readDouble());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 1:
                                    ZIAa4n.hOK23P5(obj3, m7KrVcu(iCn2fu), cuakH3s11.readFloat());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 2:
                                    ZIAa4n.gOqrBax(obj3, m7KrVcu(iCn2fu), cuakH3s11.oyaOvpOs());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 3:
                                    ZIAa4n.gOqrBax(obj3, m7KrVcu(iCn2fu), cuakH3s11.zPJpxWz());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 4:
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), cuakH3s11.nyeBEo());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 5:
                                    ZIAa4n.gOqrBax(obj3, m7KrVcu(iCn2fu), cuakH3s11.n84TFkA9());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 6:
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), cuakH3s11.gA0EO());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 7:
                                    ZIAa4n.sgXstV(obj3, m7KrVcu(iCn2fu), cuakH3s11.sMxPLer());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 8:
                                    eCK8f3.oqgjooY(obj3, iCn2fu, cuakH3s11);
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 9:
                                    BgOcqi bgOcqi = (BgOcqi) eCK8f3.myMyVU(obj3, iJNLC3lHE);
                                    cuakH3s11.d3penA(bgOcqi, eCK8f3.rtsRj(iJNLC3lHE), vI3TfJlk);
                                    eCK8f3.oFBLnx7(obj3, iJNLC3lHE, bgOcqi);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 10:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), cuakH3s11.oZ7qYn());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 11:
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), cuakH3s11.zDWsfFRp());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 12:
                                    int iIvfTYNl = cuakH3s11.ivfTYNl();
                                    eCK8f3.rJCQt16(iJNLC3lHE);
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), iIvfTYNl);
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 13:
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), cuakH3s11.egsKh());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 14:
                                    ZIAa4n.gOqrBax(obj3, m7KrVcu(iCn2fu), cuakH3s11.eLbhX59K());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 15:
                                    ZIAa4n.yiLiUsMh(obj3, m7KrVcu(iCn2fu), cuakH3s11.osx7Pl0E());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 16:
                                    ZIAa4n.gOqrBax(obj3, m7KrVcu(iCn2fu), cuakH3s11.fk0tr());
                                    eCK8f3.pXVfQS(obj3, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 17:
                                    BgOcqi bgOcqi2 = (BgOcqi) eCK8f3.myMyVU(obj3, iJNLC3lHE);
                                    cuakH3s11.sgXstV(bgOcqi2, eCK8f3.rtsRj(iJNLC3lHE), vI3TfJlk);
                                    eCK8f3.oFBLnx7(obj3, iJNLC3lHE, bgOcqi2);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 18:
                                    cuakH3s11.rtsRj(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 19:
                                    cuakH3s11.mTWLV(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 20:
                                    cuakH3s11.eImdmIyv(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 21:
                                    cuakH3s11.c1pvtY(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 22:
                                    cuakH3s11.q1ORKN(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 23:
                                    cuakH3s11.wtGiK9b(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 24:
                                    cuakH3s11.uTIfLNK0(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 25:
                                    cuakH3s11.dUI84(eCK8f3.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 26:
                                    eCK8f3.htsFy(obj3, iCn2fu, cuakH3s11);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 27:
                                    bcXKTU = bcXKTU3;
                                    obj2 = obj3;
                                    ECK8f eCK8f4 = eCK8f3;
                                    try {
                                        vI3TfJlk = vI3TfJlk;
                                        try {
                                            eCK8f3.akPTh9t(obj2, iCn2fu, cuakH3s11, eCK8f4.rtsRj(iJNLC3lHE), vI3TfJlk);
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (IMpOqqn.MY3jR unused) {
                                            objDUI84 = objOsx7Pl0E;
                                            try {
                                                if (bcXKTU.rJCQt16(cuakH3s11)) {
                                                    if (objDUI84 == null) {
                                                        objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                                    }
                                                    if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                        objYxejkub2 = objDUI84;
                                                        for (i11 = eCK8f3.qLLw0g; i11 < eCK8f3.q1ORKN; i11++) {
                                                            objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                        }
                                                        if (objYxejkub2 == null) {
                                                            return;
                                                        }
                                                        bcXKTU.yxejkub(obj2, objYxejkub2);
                                                        return;
                                                    }
                                                } else if (!cuakH3s11.rJCQt16()) {
                                                    objYxejkub2 = objDUI84;
                                                    for (i12 = eCK8f3.qLLw0g; i12 < eCK8f3.q1ORKN; i12++) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    bcXKTU.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (IMpOqqn.MY3jR unused2) {
                                        vI3TfJlk = vI3TfJlk;
                                        eCK8f3 = eCK8f4;
                                        cuakH3s11 = cuakH3s11;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 28:
                                    cuakH3s10 = cuakH3s11;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.jAM6dcNA(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 29:
                                    cuakH3s10 = cuakH3s11;
                                    bcXKTU = bcXKTU3;
                                    obj2 = obj3;
                                    eCK8f2 = eCK8f3;
                                    try {
                                        try {
                                            cuakH3s10.jdF33N(eCK8f2.uYRSwDm.eLbhX59K(obj2, m7KrVcu(iCn2fu)));
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            bcXKTU2 = bcXKTU;
                                            if (objYxejkub != null) {
                                                bcXKTU2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                    } catch (IMpOqqn.MY3jR unused3) {
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        cuakH3s11 = cuakH3s10;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 30:
                                    eCK8f2 = eCK8f3;
                                    obj2 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    try {
                                        try {
                                            List listELbhX59K = eCK8f2.uYRSwDm.eLbhX59K(obj2, m7KrVcu(iCn2fu));
                                            cuakH3s10.mK94T(listELbhX59K);
                                            try {
                                                eCK8f2.rJCQt16(iJNLC3lHE);
                                                obj4 = obj2;
                                                try {
                                                    objDUI84 = FtRxP0tp.mK94T(obj4, iUYRSwDm, listELbhX59K, null, objDUI84, bcXKTU);
                                                    vI3TfJlk = vI3TfJlk;
                                                    eCK8f3 = eCK8f2;
                                                } catch (IMpOqqn.MY3jR unused4) {
                                                    bcXKTU = bcXKTU;
                                                    obj2 = obj4;
                                                    eCK8f3 = eCK8f2;
                                                    cuakH3s11 = cuakH3s10;
                                                    if (bcXKTU.rJCQt16(cuakH3s11)) {
                                                        if (objDUI84 == null) {
                                                            objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                                        }
                                                        if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                            objYxejkub2 = objDUI84;
                                                            while (i11 < eCK8f3.q1ORKN) {
                                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                            }
                                                            if (objYxejkub2 == null) {
                                                                return;
                                                            }
                                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                                            return;
                                                        }
                                                    } else if (!cuakH3s11.rJCQt16()) {
                                                        objYxejkub2 = objDUI84;
                                                        while (i12 < eCK8f3.q1ORKN) {
                                                            objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                                        }
                                                        if (objYxejkub2 == null) {
                                                            return;
                                                        }
                                                        bcXKTU.yxejkub(obj2, objYxejkub2);
                                                        return;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    obj2 = obj4;
                                                    bcXKTU = bcXKTU;
                                                    eCK8f3 = eCK8f2;
                                                    i10 = eCK8f3.qLLw0g;
                                                    objYxejkub = objDUI84;
                                                    while (i10 < eCK8f3.q1ORKN) {
                                                        objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                                        i10++;
                                                        eCK8f3 = this;
                                                    }
                                                    bcXKTU2 = bcXKTU;
                                                    if (objYxejkub != null) {
                                                        bcXKTU2.yxejkub(obj2, objYxejkub);
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                bcXKTU = bcXKTU;
                                                objOsx7Pl0E = objDUI84;
                                                eCK8f3 = eCK8f2;
                                                objDUI84 = objOsx7Pl0E;
                                                i10 = eCK8f3.qLLw0g;
                                                objYxejkub = objDUI84;
                                                while (i10 < eCK8f3.q1ORKN) {
                                                    objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                                    i10++;
                                                    eCK8f3 = this;
                                                }
                                                bcXKTU2 = bcXKTU;
                                                if (objYxejkub != null) {
                                                    bcXKTU2.yxejkub(obj2, objYxejkub);
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            bcXKTU = bcXKTU;
                                        }
                                        break;
                                    } catch (IMpOqqn.MY3jR unused5) {
                                        eCK8f3 = eCK8f2;
                                        cuakH3s11 = cuakH3s10;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 31:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.bsO5Vo(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 32:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.qLLw0g(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 33:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.rjljd6i(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 34:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.aXYSYCVY(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 35:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.rtsRj(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 36:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.mTWLV(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 37:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.eImdmIyv(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 38:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.c1pvtY(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 39:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.q1ORKN(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 40:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.wtGiK9b(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 41:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.uTIfLNK0(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 42:
                                    cuakH3s10 = cuakH3s11;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    cuakH3s10.dUI84(eCK8f2.uYRSwDm.eLbhX59K(obj3, m7KrVcu(iCn2fu)));
                                    objOsx7Pl0E = objDUI84;
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 43:
                                    cuakH3s10 = cuakH3s11;
                                    obj2 = obj3;
                                    objDUI84 = objOsx7Pl0E;
                                    eCK8f2 = eCK8f3;
                                    try {
                                        cuakH3s10.jdF33N(eCK8f2.uYRSwDm.eLbhX59K(obj2, m7KrVcu(iCn2fu)));
                                        objOsx7Pl0E = objDUI84;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (IMpOqqn.MY3jR unused6) {
                                        eCK8f3 = eCK8f2;
                                        cuakH3s11 = cuakH3s10;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        bcXKTU = bcXKTU;
                                        eCK8f3 = eCK8f2;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        bcXKTU2 = bcXKTU;
                                        if (objYxejkub != null) {
                                            bcXKTU2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 44:
                                    eCK8f2 = eCK8f3;
                                    obj4 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    try {
                                        List listELbhX59K2 = eCK8f2.uYRSwDm.eLbhX59K(obj4, m7KrVcu(iCn2fu));
                                        cuakH3s10.mK94T(listELbhX59K2);
                                        eCK8f2.rJCQt16(iJNLC3lHE);
                                        objDUI84 = objOsx7Pl0E;
                                        try {
                                            objDUI84 = FtRxP0tp.mK94T(obj4, iUYRSwDm, listELbhX59K2, null, objDUI84, bcXKTU3);
                                            vI3TfJlk = vI3TfJlk;
                                            eCK8f3 = eCK8f2;
                                        } catch (IMpOqqn.MY3jR unused7) {
                                            bcXKTU = bcXKTU;
                                            obj2 = obj4;
                                            eCK8f3 = eCK8f2;
                                            cuakH3s11 = cuakH3s10;
                                            if (bcXKTU.rJCQt16(cuakH3s11)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                                }
                                                if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    bcXKTU.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!cuakH3s11.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            obj2 = obj4;
                                            bcXKTU = bcXKTU;
                                            eCK8f3 = eCK8f2;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            bcXKTU2 = bcXKTU;
                                            if (objYxejkub != null) {
                                                bcXKTU2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                    } catch (IMpOqqn.MY3jR unused8) {
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj4;
                                        objDUI84 = objOsx7Pl0E;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 45:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    cuakH3s10.bsO5Vo(eCK8f2.uYRSwDm.eLbhX59K(obj5, m7KrVcu(iCn2fu)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 46:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    cuakH3s10.qLLw0g(eCK8f2.uYRSwDm.eLbhX59K(obj5, m7KrVcu(iCn2fu)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 47:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    cuakH3s10.rjljd6i(eCK8f2.uYRSwDm.eLbhX59K(obj5, m7KrVcu(iCn2fu)));
                                    eCK8f3 = eCK8f2;
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 48:
                                    eCK8f2 = eCK8f3;
                                    obj5 = obj3;
                                    cuakH3s10 = cuakH3s11;
                                    bcXKTU = bcXKTU3;
                                    try {
                                        cuakH3s10.aXYSYCVY(eCK8f2.uYRSwDm.eLbhX59K(obj5, m7KrVcu(iCn2fu)));
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (IMpOqqn.MY3jR unused9) {
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        cuakH3s11 = cuakH3s10;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        bcXKTU2 = bcXKTU;
                                        if (objYxejkub != null) {
                                            bcXKTU2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 49:
                                    bcXKTU = bcXKTU3;
                                    try {
                                        obj2 = obj;
                                        try {
                                            eCK8f3.wZvYQ(obj2, m7KrVcu(iCn2fu), cuakH3s9, eCK8f3.rtsRj(iJNLC3lHE), vI3TfJlk);
                                            eCK8f2 = eCK8f3;
                                            obj5 = obj2;
                                            cuakH3s10 = cuakH3s9;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (IMpOqqn.MY3jR unused10) {
                                            vI3TfJlk = vI3TfJlk;
                                            cuakH3s11 = cuakH3s9;
                                            objDUI84 = objOsx7Pl0E;
                                            if (bcXKTU.rJCQt16(cuakH3s11)) {
                                                if (objDUI84 == null) {
                                                    objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                                }
                                                if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                    objYxejkub2 = objDUI84;
                                                    while (i11 < eCK8f3.q1ORKN) {
                                                        objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                    }
                                                    if (objYxejkub2 == null) {
                                                        return;
                                                    }
                                                    bcXKTU.yxejkub(obj2, objYxejkub2);
                                                    return;
                                                }
                                            } else if (!cuakH3s11.rJCQt16()) {
                                                objYxejkub2 = objDUI84;
                                                while (i12 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            eCK8f2 = eCK8f3;
                                            eCK8f3 = eCK8f2;
                                            objDUI84 = objOsx7Pl0E;
                                            i10 = eCK8f3.qLLw0g;
                                            objYxejkub = objDUI84;
                                            while (i10 < eCK8f3.q1ORKN) {
                                                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                                i10++;
                                                eCK8f3 = this;
                                            }
                                            bcXKTU2 = bcXKTU;
                                            if (objYxejkub != null) {
                                                bcXKTU2.yxejkub(obj2, objYxejkub);
                                            }
                                            throw th;
                                        }
                                        vI3TfJlk2 = vI3TfJlk;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        eCK8f2 = eCK8f3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        eCK8f3 = eCK8f2;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        bcXKTU2 = bcXKTU;
                                        if (objYxejkub != null) {
                                            bcXKTU2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    bcXKTU = bcXKTU3;
                                    try {
                                        try {
                                            eCK8f3.egsKh(obj3, iJNLC3lHE, eCK8f3.jAM6dcNA(iJNLC3lHE), vI3TfJlk, cuakH3s9);
                                            vI3TfJlk = vI3TfJlk;
                                            objDUI84 = objOsx7Pl0E;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            obj2 = obj;
                                        }
                                        break;
                                    } catch (IMpOqqn.MY3jR unused11) {
                                        obj2 = obj;
                                        cuakH3s11 = cuakH3s9;
                                        vI3TfJlk = vI3TfJlk;
                                        objDUI84 = objOsx7Pl0E;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 51:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Double.valueOf(cuakH3s11.readDouble()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 52:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Float.valueOf(cuakH3s11.readFloat()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 53:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Long.valueOf(cuakH3s11.oyaOvpOs()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 54:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Long.valueOf(cuakH3s11.zPJpxWz()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 55:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(cuakH3s11.nyeBEo()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 56:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Long.valueOf(cuakH3s11.n84TFkA9()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 57:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(cuakH3s11.gA0EO()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 58:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Boolean.valueOf(cuakH3s11.sMxPLer()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 59:
                                    eCK8f3.oqgjooY(obj3, iCn2fu, cuakH3s11);
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 60:
                                    BgOcqi bgOcqi3 = (BgOcqi) eCK8f3.sgXstV(obj3, iUYRSwDm, iJNLC3lHE);
                                    cuakH3s11.d3penA(bgOcqi3, eCK8f3.rtsRj(iJNLC3lHE), vI3TfJlk);
                                    eCK8f3.gbFHS2(obj3, iUYRSwDm, iJNLC3lHE, bgOcqi3);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 61:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), cuakH3s11.oZ7qYn());
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 62:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(cuakH3s11.zDWsfFRp()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 63:
                                    int iIvfTYNl2 = cuakH3s11.ivfTYNl();
                                    eCK8f3.rJCQt16(iJNLC3lHE);
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(iIvfTYNl2));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 64:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(cuakH3s11.egsKh()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 65:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Long.valueOf(cuakH3s11.eLbhX59K()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 66:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Integer.valueOf(cuakH3s11.osx7Pl0E()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 67:
                                    ZIAa4n.bzHsCEa(obj3, m7KrVcu(iCn2fu), Long.valueOf(cuakH3s11.fk0tr()));
                                    eCK8f3.baBvqf(obj3, iUYRSwDm, iJNLC3lHE);
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                case 68:
                                    bcXKTU = bcXKTU3;
                                    try {
                                        BgOcqi bgOcqi4 = (BgOcqi) eCK8f3.sgXstV(obj3, iUYRSwDm, iJNLC3lHE);
                                        cuakH3s11.sgXstV(bgOcqi4, eCK8f3.rtsRj(iJNLC3lHE), vI3TfJlk);
                                        eCK8f3.gbFHS2(obj3, iUYRSwDm, iJNLC3lHE, bgOcqi4);
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (IMpOqqn.MY3jR unused12) {
                                        obj2 = obj3;
                                        objDUI84 = objOsx7Pl0E;
                                        if (bcXKTU.rJCQt16(cuakH3s11)) {
                                            if (objDUI84 == null) {
                                                objDUI84 = bcXKTU.osx7Pl0E(obj2);
                                            }
                                            if (!bcXKTU.uTIfLNK0(objDUI84, cuakH3s11, 0)) {
                                                objYxejkub2 = objDUI84;
                                                while (i11 < eCK8f3.q1ORKN) {
                                                    objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i11], objYxejkub2, bcXKTU, obj);
                                                }
                                                if (objYxejkub2 == null) {
                                                    return;
                                                }
                                                bcXKTU.yxejkub(obj2, objYxejkub2);
                                                return;
                                            }
                                        } else if (!cuakH3s11.rJCQt16()) {
                                            objYxejkub2 = objDUI84;
                                            while (i12 < eCK8f3.q1ORKN) {
                                                objYxejkub2 = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i12], objYxejkub2, bcXKTU, obj);
                                            }
                                            if (objYxejkub2 == null) {
                                                return;
                                            }
                                            bcXKTU.yxejkub(obj2, objYxejkub2);
                                            return;
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        obj2 = obj3;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        bcXKTU2 = bcXKTU;
                                        if (objYxejkub != null) {
                                            bcXKTU2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                default:
                                    if (objOsx7Pl0E == null) {
                                        objOsx7Pl0E = bcXKTU3.osx7Pl0E(obj3);
                                    }
                                    if (!bcXKTU3.uTIfLNK0(objOsx7Pl0E, cuakH3s11, 0)) {
                                        Object objYxejkub3 = objOsx7Pl0E;
                                        for (int i13 = eCK8f3.qLLw0g; i13 < eCK8f3.q1ORKN; i13++) {
                                            objYxejkub3 = eCK8f3.yxejkub(obj3, eCK8f3.zPJpxWz[i13], objYxejkub3, bcXKTU3, obj);
                                        }
                                        if (objYxejkub3 != null) {
                                            bcXKTU3.yxejkub(obj3, objYxejkub3);
                                            return;
                                        }
                                        return;
                                    }
                                    objDUI84 = objOsx7Pl0E;
                                    vI3TfJlk2 = vI3TfJlk;
                                    break;
                                    break;
                            }
                        } catch (IMpOqqn.MY3jR unused13) {
                            bcXKTU = bcXKTU3;
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        bcXKTU = bcXKTU3;
                        obj2 = obj3;
                        objDUI84 = objOsx7Pl0E;
                        i10 = eCK8f3.qLLw0g;
                        objYxejkub = objDUI84;
                        while (i10 < eCK8f3.q1ORKN) {
                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                            i10++;
                            eCK8f3 = this;
                        }
                        bcXKTU2 = bcXKTU;
                        if (objYxejkub != null) {
                            bcXKTU2.yxejkub(obj2, objYxejkub);
                        }
                        throw th;
                    }
                } else {
                    if (iUYRSwDm == Integer.MAX_VALUE) {
                        int i14 = eCK8f3.qLLw0g;
                        Object objYxejkub4 = objDUI84;
                        while (i14 < eCK8f3.q1ORKN) {
                            objYxejkub4 = eCK8f3.yxejkub(obj, eCK8f3.zPJpxWz[i14], objYxejkub4, bcXKTU, obj);
                            i14++;
                            eCK8f3 = eCK8f3;
                        }
                        if (objYxejkub4 != null) {
                            bcXKTU.yxejkub(obj, objYxejkub4);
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
                                } catch (Throwable th17) {
                                    th = th17;
                                    obj2 = obj;
                                    bcXKTU = bcXKTU;
                                    eCK8f3 = eCK8f;
                                }
                            }
                            Object obj6 = objDUI84;
                            AXWzg4r aXWzg4r = aXWzg4rZDWsfFRp;
                            try {
                                aXWzg4rZDWsfFRp = aXWzg4r;
                                objDUI84 = gyx10a2.dUI84(obj, cuakH3s9, objAXYSYCVY, vI3TfJlk2, aXWzg4r, obj6, bcXKTU);
                                vI3TfJlk2 = vI3TfJlk2;
                                eCK8f3 = eCK8f;
                            } catch (Throwable th18) {
                                th = th18;
                                obj2 = obj;
                                objOsx7Pl0E = obj6;
                                bcXKTU4 = bcXKTU;
                                bcXKTU = bcXKTU4;
                                eCK8f3 = eCK8f;
                                objDUI84 = objOsx7Pl0E;
                                i10 = eCK8f3.qLLw0g;
                                objYxejkub = objDUI84;
                                while (i10 < eCK8f3.q1ORKN) {
                                    objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                    i10++;
                                    eCK8f3 = this;
                                }
                                bcXKTU2 = bcXKTU;
                                if (objYxejkub != null) {
                                    bcXKTU2.yxejkub(obj2, objYxejkub);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objOsx7Pl0E = objDUI84;
                            bcXKTU4 = bcXKTU;
                            VI3TfJlk vI3TfJlk3 = vI3TfJlk2;
                            try {
                                if (bcXKTU4.rJCQt16(cuakH3s9)) {
                                    try {
                                        if (!cuakH3s9.rJCQt16()) {
                                        }
                                        vI3TfJlk2 = vI3TfJlk3;
                                        eCK8f3 = eCK8f;
                                        objDUI84 = objOsx7Pl0E;
                                    } catch (Throwable th19) {
                                        th = th19;
                                        bcXKTU = bcXKTU4;
                                        eCK8f3 = eCK8f;
                                        objDUI84 = objOsx7Pl0E;
                                        i10 = eCK8f3.qLLw0g;
                                        objYxejkub = objDUI84;
                                        while (i10 < eCK8f3.q1ORKN) {
                                            objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                                            i10++;
                                            eCK8f3 = this;
                                        }
                                        bcXKTU2 = bcXKTU;
                                        if (objYxejkub != null) {
                                            bcXKTU2.yxejkub(obj2, objYxejkub);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objOsx7Pl0E == null) {
                                        objOsx7Pl0E = bcXKTU4.osx7Pl0E(obj2);
                                    }
                                    if (!bcXKTU4.uTIfLNK0(objOsx7Pl0E, cuakH3s9, 0)) {
                                    }
                                    vI3TfJlk2 = vI3TfJlk3;
                                    eCK8f3 = eCK8f;
                                    objDUI84 = objOsx7Pl0E;
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                eCK8f3 = eCK8f;
                                bcXKTU = bcXKTU4;
                            }
                        }
                    } catch (Throwable th21) {
                        th = th21;
                        obj3 = obj;
                        objOsx7Pl0E = objDUI84;
                        bcXKTU3 = bcXKTU;
                        eCK8f3 = eCK8f;
                        bcXKTU = bcXKTU3;
                        obj2 = obj3;
                    }
                }
                objDUI84 = objOsx7Pl0E;
            } catch (Throwable th22) {
                th = th22;
                bcXKTU = bcXKTU;
                obj2 = obj;
            }
            i10 = eCK8f3.qLLw0g;
            objYxejkub = objDUI84;
            while (i10 < eCK8f3.q1ORKN) {
                objYxejkub = eCK8f3.yxejkub(obj2, eCK8f3.zPJpxWz[i10], objYxejkub, bcXKTU, obj);
                i10++;
                eCK8f3 = this;
            }
            bcXKTU2 = bcXKTU;
            if (objYxejkub != null) {
                bcXKTU2.yxejkub(obj2, objYxejkub);
            }
            throw th;
        }
        Object objYxejkub5 = objOsx7Pl0E;
        for (int i15 = eCK8f.qLLw0g; i15 < eCK8f.q1ORKN; i15++) {
            objYxejkub5 = eCK8f.yxejkub(obj2, eCK8f.zPJpxWz[i15], objYxejkub5, bcXKTU4, obj);
        }
        if (objYxejkub5 != null) {
            bcXKTU4.yxejkub(obj2, objYxejkub5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public final boolean zDWsfFRp(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.qLLw0g) {
            int i15 = this.zPJpxWz[i13];
            int iSVizei = sVizei(i15);
            int iCn2fu = cn2fu(i15);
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
            if (gA0EO(iCn2fu) && !c1pvtY(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iSupclA = supclA(iCn2fu);
            if (iSupclA == 9 || iSupclA == 17) {
                if (c1pvtY(obj2, i15, i10, i11, i18) && !eImdmIyv(obj2, iCn2fu, rtsRj(i15))) {
                    return false;
                }
            } else if (iSupclA == 27) {
                if (!mK94T(obj2, iCn2fu, i15)) {
                    return false;
                }
            } else if (iSupclA == 60 || iSupclA == 68) {
                if (jdF33N(obj2, iSVizei, i15) && !eImdmIyv(obj2, iCn2fu, rtsRj(i15))) {
                    return false;
                }
            } else if (iSupclA != 49) {
                if (iSupclA == 50 && !eTQUrp(obj2, iCn2fu, i15)) {
                    return false;
                }
            } else if (!mK94T(obj2, iCn2fu, i15)) {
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
        return sMxPLer(obj, i10) == sMxPLer(obj2, i10);
    }

    public final int zlPyDfl(int i10, int i11) {
        int length = (this.eszJ2B0a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iSVizei = sVizei(i13);
            if (i10 == iSVizei) {
                return i13;
            }
            if (i10 < iSVizei) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }
}
