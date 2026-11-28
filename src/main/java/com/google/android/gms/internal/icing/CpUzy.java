package com.google.android.gms.internal.icing;

import com.paytm.network.utils.RedirectTrail;
import java.lang.reflect.Field;
import java.util.Arrays;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CpUzy implements GJpNs6 {
    public static final int[] uYRSwDm = new int[0];
    public static final Unsafe yxejkub = OTtpwH.n84TFkA9();
    public final Object[] aXYSYCVY;
    public final int dUI84;
    public final HUwff eLbhX59K;
    public final int[] eszJ2B0a;
    public final boolean ivfTYNl;
    public final int oZ7qYn;
    public final int[] osx7Pl0E;
    public final IDClkQ0 q1ORKN;
    public final BgOcqi qLLw0g;
    public final PNhZ1c rjljd6i;
    public final Wg91SLQ uTIfLNK0;
    public final boolean zDWsfFRp;
    public final MNBnd zPJpxWz;

    public CpUzy(int[] iArr, Object[] objArr, int i10, int i11, HUwff hUwff, boolean z10, boolean z11, int[] iArr2, int i12, int i13, IDClkQ0 iDClkQ0, PNhZ1c pNhZ1c, MNBnd mNBnd, BgOcqi bgOcqi, Wg91SLQ wg91SLQ, byte[] bArr) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.ivfTYNl = z10;
        boolean z12 = false;
        if (bgOcqi != null && bgOcqi.eszJ2B0a(hUwff)) {
            z12 = true;
        }
        this.zDWsfFRp = z12;
        this.osx7Pl0E = iArr2;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
        this.q1ORKN = iDClkQ0;
        this.rjljd6i = pNhZ1c;
        this.zPJpxWz = mNBnd;
        this.qLLw0g = bgOcqi;
        this.eLbhX59K = hUwff;
        this.uTIfLNK0 = wg91SLQ;
    }

    public static int jAM6dcNA(Object obj, long j10) {
        return ((Integer) OTtpwH.rtsRj(obj, j10)).intValue();
    }

    public static double mTWLV(Object obj, long j10) {
        return ((Double) OTtpwH.rtsRj(obj, j10)).doubleValue();
    }

    public static CpUzy oZ7qYn(Class cls, Ctz0A ctz0A, IDClkQ0 iDClkQ0, PNhZ1c pNhZ1c, MNBnd mNBnd, BgOcqi bgOcqi, Wg91SLQ wg91SLQ) {
        if (ctz0A instanceof HTDmd) {
            return rjljd6i((HTDmd) ctz0A, iDClkQ0, pNhZ1c, mNBnd, bgOcqi, wg91SLQ);
        }
        android.support.v4.media.MY3jR.eszJ2B0a(ctz0A);
        throw null;
    }

    public static boolean oyaOvpOs(Object obj, long j10) {
        return ((Boolean) OTtpwH.rtsRj(obj, j10)).booleanValue();
    }

    public static float rJCQt16(Object obj, long j10) {
        return ((Float) OTtpwH.rtsRj(obj, j10)).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0263  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0375  */
    /* JADX WARN: Code duplicated, block: B:184:0x038c  */
    public static CpUzy rjljd6i(HTDmd hTDmd, IDClkQ0 iDClkQ0, PNhZ1c pNhZ1c, MNBnd mNBnd, BgOcqi bgOcqi, Wg91SLQ wg91SLQ) {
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
        int i25;
        int i26;
        int i27;
        Field fieldZPJpxWz;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldZPJpxWz2;
        int i31;
        Object obj2;
        Field fieldZPJpxWz3;
        int i32;
        char cCharAt10;
        int i33;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        boolean z10 = hTDmd.eszJ2B0a() == 2;
        String strAXYSYCVY = hTDmd.aXYSYCVY();
        int length = strAXYSYCVY.length();
        char c10 = 55296;
        if (strAXYSYCVY.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i10 = i37 + 1;
                if (strAXYSYCVY.charAt(i37) < 55296) {
                    break;
                }
                i37 = i10;
            }
        } else {
            i10 = 1;
        }
        int i38 = i10 + 1;
        int iCharAt5 = strAXYSYCVY.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i39 = iCharAt5 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                cCharAt13 = strAXYSYCVY.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            iCharAt5 = i39 | (cCharAt13 << i40);
            i38 = i36;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = uYRSwDm;
            i13 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt6 = strAXYSYCVY.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i21 = i41 + 1;
                    cCharAt8 = strAXYSYCVY.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i21;
                }
                iCharAt6 = i42 | (cCharAt8 << i43);
                i41 = i21;
            }
            int i44 = i41 + 1;
            int iCharAt7 = strAXYSYCVY.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i20 = i44 + 1;
                    cCharAt7 = strAXYSYCVY.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i20;
                }
                iCharAt7 = i45 | (cCharAt7 << i46);
                i44 = i20;
            }
            int i47 = i44 + 1;
            iCharAt = strAXYSYCVY.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i19 = i47 + 1;
                    cCharAt6 = strAXYSYCVY.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i19;
                }
                iCharAt = i48 | (cCharAt6 << i49);
                i47 = i19;
            }
            int i50 = i47 + 1;
            iCharAt2 = strAXYSYCVY.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i18 = i50 + 1;
                    cCharAt5 = strAXYSYCVY.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i18;
                }
                iCharAt2 = i51 | (cCharAt5 << i52);
                i50 = i18;
            }
            int i53 = i50 + 1;
            iCharAt3 = strAXYSYCVY.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i17 = i53 + 1;
                    cCharAt4 = strAXYSYCVY.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i17;
                }
                iCharAt3 = i54 | (cCharAt4 << i55);
                i53 = i17;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strAXYSYCVY.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i16 = i56 + 1;
                    cCharAt3 = strAXYSYCVY.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i16;
                }
                iCharAt8 = i57 | (cCharAt3 << i58);
                i56 = i16;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strAXYSYCVY.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i15 = i59 + 1;
                    cCharAt2 = strAXYSYCVY.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i15;
                }
                iCharAt9 = i60 | (cCharAt2 << i61);
                i59 = i15;
            }
            int i62 = i59 + 1;
            iCharAt4 = strAXYSYCVY.charAt(i59);
            if (iCharAt4 >= 55296) {
                int i63 = iCharAt4 & 8191;
                int i64 = 13;
                while (true) {
                    i14 = i62 + 1;
                    cCharAt = strAXYSYCVY.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i14;
                }
                iCharAt4 = i63 | (cCharAt << i64);
                i62 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = iCharAt6 + iCharAt6 + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i38 = i62;
        }
        Unsafe unsafe = yxejkub;
        Object[] objArrELbhX59K = hTDmd.eLbhX59K();
        Class<?> cls = hTDmd.zzb().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i65 = i12 + iCharAt4;
        int i66 = i65;
        int i67 = iCharAt4;
        int i68 = 0;
        int i69 = 0;
        while (i38 < length) {
            int i70 = i38 + 1;
            int iCharAt10 = strAXYSYCVY.charAt(i38);
            if (iCharAt10 >= c10) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i35 = i72 + 1;
                    cCharAt12 = strAXYSYCVY.charAt(i72);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i35;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i22 = i35;
            } else {
                i22 = i70;
            }
            int i74 = i22 + 1;
            int iCharAt11 = strAXYSYCVY.charAt(i22);
            if (iCharAt11 >= c10) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i34 = i76 + 1;
                    cCharAt11 = strAXYSYCVY.charAt(i76);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i34;
                    length = i23;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i24 = i34;
            } else {
                i23 = length;
                i24 = i74;
            }
            int i78 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i69] = i68;
                i69++;
            }
            if (i78 >= 51) {
                int i79 = i24 + 1;
                int iCharAt12 = strAXYSYCVY.charAt(i24);
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i32 = i81 + 1;
                        cCharAt10 = strAXYSYCVY.charAt(i81);
                        i33 = i80;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i80 = i33 | ((cCharAt10 & 8191) << i82);
                        i82 += 13;
                        i81 = i32;
                    }
                    iCharAt12 = i33 | (cCharAt10 << i82);
                    i28 = i32;
                } else {
                    i28 = i79;
                }
                int i83 = iCharAt12;
                int i84 = i78 - 51;
                int i85 = i28;
                if (i84 == 9 || i84 == 17) {
                    int i86 = i68 / 3;
                    i29 = i11 + 1;
                    objArr[i86 + i86 + 1] = objArrELbhX59K[i11];
                } else {
                    if (i84 == 12 && !z10) {
                        int i87 = i68 / 3;
                        i29 = i11 + 1;
                        objArr[i87 + i87 + 1] = objArrELbhX59K[i11];
                    }
                    i30 = i83 + i83;
                    obj = objArrELbhX59K[i30];
                    if (obj instanceof Field) {
                        fieldZPJpxWz2 = (Field) obj;
                    } else {
                        fieldZPJpxWz2 = zPJpxWz(cls, (String) obj);
                        objArrELbhX59K[i30] = fieldZPJpxWz2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZPJpxWz2);
                    i31 = i30 + 1;
                    obj2 = objArrELbhX59K[i31];
                    if (obj2 instanceof Field) {
                        fieldZPJpxWz3 = (Field) obj2;
                    } else {
                        fieldZPJpxWz3 = zPJpxWz(cls, (String) obj2);
                        objArrELbhX59K[i31] = fieldZPJpxWz3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZPJpxWz3);
                    i26 = iObjectFieldOffset2;
                    strAXYSYCVY = strAXYSYCVY;
                    i38 = i85;
                    i25 = 0;
                }
                i11 = i29;
                i30 = i83 + i83;
                obj = objArrELbhX59K[i30];
                if (obj instanceof Field) {
                    fieldZPJpxWz2 = (Field) obj;
                } else {
                    fieldZPJpxWz2 = zPJpxWz(cls, (String) obj);
                    objArrELbhX59K[i30] = fieldZPJpxWz2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZPJpxWz2);
                i31 = i30 + 1;
                obj2 = objArrELbhX59K[i31];
                if (obj2 instanceof Field) {
                    fieldZPJpxWz3 = (Field) obj2;
                } else {
                    fieldZPJpxWz3 = zPJpxWz(cls, (String) obj2);
                    objArrELbhX59K[i31] = fieldZPJpxWz3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZPJpxWz3);
                i26 = iObjectFieldOffset3;
                strAXYSYCVY = strAXYSYCVY;
                i38 = i85;
                i25 = 0;
            } else {
                int i88 = i11 + 1;
                Field fieldZPJpxWz4 = zPJpxWz(cls, (String) objArrELbhX59K[i11]);
                if (i78 == 9 || i78 == 17) {
                    int i89 = i68 / 3;
                    objArr[i89 + i89 + 1] = fieldZPJpxWz4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        int i90 = i68 / 3;
                        i11 += 2;
                        objArr[i90 + i90 + 1] = objArrELbhX59K[i88];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        if (!z10) {
                            int i91 = i68 / 3;
                            i11 += 2;
                            objArr[i91 + i91 + 1] = objArrELbhX59K[i88];
                        }
                    } else if (i78 == 50) {
                        int i92 = i67 + 1;
                        iArr[i67] = i68;
                        int i93 = i68 / 3;
                        int i94 = i93 + i93;
                        int i95 = i11 + 2;
                        objArr[i94] = objArrELbhX59K[i88];
                        if ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            objArr[i94 + 1] = objArrELbhX59K[i95];
                            i11 += 3;
                        } else {
                            i11 = i95;
                        }
                        i67 = i92;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZPJpxWz4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i78 > 17) {
                        i38 = i24;
                        i25 = 0;
                    } else {
                        int i96 = i24 + 1;
                        int iCharAt13 = strAXYSYCVY.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i97 = iCharAt13 & 8191;
                            int i98 = 13;
                            while (true) {
                                i27 = i96 + 1;
                                cCharAt9 = strAXYSYCVY.charAt(i96);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i97 |= (cCharAt9 & 8191) << i98;
                                i98 += 13;
                                i96 = i27;
                            }
                            iCharAt13 = i97 | (cCharAt9 << i98);
                        } else {
                            i27 = i96;
                        }
                        int i99 = i13 + i13 + (iCharAt13 / 32);
                        Object obj3 = objArrELbhX59K[i99];
                        if (obj3 instanceof Field) {
                            fieldZPJpxWz = (Field) obj3;
                        } else {
                            fieldZPJpxWz = zPJpxWz(cls, (String) obj3);
                            objArrELbhX59K[i99] = fieldZPJpxWz;
                        }
                        i25 = iCharAt13 % 32;
                        int i100 = i27;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZPJpxWz);
                        i38 = i100;
                    }
                    if (i78 < 18 && i78 <= 49) {
                        iArr[i66] = iObjectFieldOffset4;
                        i66++;
                    }
                    i26 = iObjectFieldOffset4;
                }
                i11 = i88;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldZPJpxWz4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i38 = i24;
                    i25 = 0;
                } else {
                    i38 = i24;
                    i25 = 0;
                }
                if (i78 < 18) {
                }
                i26 = iObjectFieldOffset5;
            }
            int i101 = i68 + 1;
            iArr4[i68] = iCharAt10;
            int i102 = i68 + 2;
            int i103 = i25;
            iArr4[i101] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i78 << 20) | i26;
            i68 += 3;
            iArr4[i102] = (i103 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i23;
            strAXYSYCVY = strAXYSYCVY;
            c10 = 55296;
        }
        return new CpUzy(iArr3, objArr, iCharAt, iCharAt2, hTDmd.zzb(), z10, false, iArr, iCharAt4, i65, iDClkQ0, pNhZ1c, mNBnd, bgOcqi, wg91SLQ, null);
    }

    public static long rtsRj(Object obj, long j10) {
        return ((Long) OTtpwH.rtsRj(obj, j10)).longValue();
    }

    public static int yxejkub(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static Field zPJpxWz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString());
        }
    }

    public final boolean aXYSYCVY(Object obj, int i10) {
        int iUYRSwDm = uYRSwDm(i10);
        long j10 = iUYRSwDm & 1048575;
        if (j10 != 1048575) {
            return (OTtpwH.rjljd6i(obj, j10) & (1 << (iUYRSwDm >>> 20))) != 0;
        }
        int iUTIfLNK0 = uTIfLNK0(i10);
        long j11 = iUTIfLNK0 & 1048575;
        switch (yxejkub(iUTIfLNK0)) {
            case 0:
                return OTtpwH.rJCQt16(obj, j11) != 0.0d;
            case 1:
                return OTtpwH.yxejkub(obj, j11) != 0.0f;
            case 2:
                return OTtpwH.qLLw0g(obj, j11) != 0;
            case 3:
                return OTtpwH.qLLw0g(obj, j11) != 0;
            case 4:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 5:
                return OTtpwH.qLLw0g(obj, j11) != 0;
            case 6:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 7:
                return OTtpwH.uTIfLNK0(obj, j11);
            case 8:
                Object objRtsRj = OTtpwH.rtsRj(obj, j11);
                if (objRtsRj instanceof String) {
                    return !((String) objRtsRj).isEmpty();
                }
                if (objRtsRj instanceof UvR31Td) {
                    return !UvR31Td.zzb.equals(objRtsRj);
                }
                throw new IllegalArgumentException();
            case 9:
                return OTtpwH.rtsRj(obj, j11) != null;
            case 10:
                return !UvR31Td.zzb.equals(OTtpwH.rtsRj(obj, j11));
            case 11:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 12:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 13:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 14:
                return OTtpwH.qLLw0g(obj, j11) != 0;
            case 15:
                return OTtpwH.rjljd6i(obj, j11) != 0;
            case 16:
                return OTtpwH.qLLw0g(obj, j11) != 0;
            case 17:
                return OTtpwH.rtsRj(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void dUI84(Object obj, int i10, int i11) {
        OTtpwH.zPJpxWz(obj, uYRSwDm(i11) & 1048575, i10);
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final boolean eLbhX59K(Object obj, Object obj2) {
        boolean zZDWsfFRp;
        int length = this.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iUTIfLNK0 = uTIfLNK0(i10);
            long j10 = iUTIfLNK0 & 1048575;
            switch (yxejkub(iUTIfLNK0)) {
                case 0:
                    if (!n84TFkA9(obj, obj2, i10) || Double.doubleToLongBits(OTtpwH.rJCQt16(obj, j10)) != Double.doubleToLongBits(OTtpwH.rJCQt16(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!n84TFkA9(obj, obj2, i10) || Float.floatToIntBits(OTtpwH.yxejkub(obj, j10)) != Float.floatToIntBits(OTtpwH.yxejkub(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.qLLw0g(obj, j10) != OTtpwH.qLLw0g(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.qLLw0g(obj, j10) != OTtpwH.qLLw0g(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.qLLw0g(obj, j10) != OTtpwH.qLLw0g(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.uTIfLNK0(obj, j10) != OTtpwH.uTIfLNK0(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!n84TFkA9(obj, obj2, i10) || !FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!n84TFkA9(obj, obj2, i10) || !FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!n84TFkA9(obj, obj2, i10) || !FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.qLLw0g(obj, j10) != OTtpwH.qLLw0g(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.rjljd6i(obj, j10) != OTtpwH.rjljd6i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!n84TFkA9(obj, obj2, i10) || OTtpwH.qLLw0g(obj, j10) != OTtpwH.qLLw0g(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!n84TFkA9(obj, obj2, i10) || !FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10))) {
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
                    zZDWsfFRp = FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10));
                    break;
                case 50:
                    zZDWsfFRp = FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10));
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
                    long jUYRSwDm = uYRSwDm(i10) & 1048575;
                    if (OTtpwH.rjljd6i(obj, jUYRSwDm) != OTtpwH.rjljd6i(obj2, jUYRSwDm) || !FOuNY.zDWsfFRp(OTtpwH.rtsRj(obj, j10), OTtpwH.rtsRj(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZDWsfFRp) {
                return false;
            }
        }
        if (!this.zPJpxWz.aXYSYCVY(obj).equals(this.zPJpxWz.aXYSYCVY(obj2))) {
            return false;
        }
        if (!this.zDWsfFRp) {
            return true;
        }
        this.qLLw0g.aXYSYCVY(obj);
        this.qLLw0g.aXYSYCVY(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final int eszJ2B0a(Object obj) {
        int i10;
        int iIvfTYNl;
        int length = this.eszJ2B0a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iUTIfLNK0 = uTIfLNK0(i12);
            int i13 = this.eszJ2B0a[i12];
            long j10 = 1048575 & iUTIfLNK0;
            int iHashCode = 37;
            switch (yxejkub(iUTIfLNK0)) {
                case 0:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(Double.doubleToLongBits(OTtpwH.rJCQt16(obj, j10)));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iIvfTYNl = Float.floatToIntBits(OTtpwH.yxejkub(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(OTtpwH.qLLw0g(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(OTtpwH.qLLw0g(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(OTtpwH.qLLw0g(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.osx7Pl0E(OTtpwH.uTIfLNK0(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iIvfTYNl = ((String) OTtpwH.rtsRj(obj, j10)).hashCode();
                    i11 = i10 + iIvfTYNl;
                    break;
                case 9:
                    Object objRtsRj = OTtpwH.rtsRj(obj, j10);
                    if (objRtsRj != null) {
                        iHashCode = objRtsRj.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                    i11 = i10 + iIvfTYNl;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(OTtpwH.qLLw0g(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rjljd6i(obj, j10);
                    i11 = i10 + iIvfTYNl;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iIvfTYNl = TPlO3.ivfTYNl(OTtpwH.qLLw0g(obj, j10));
                    i11 = i10 + iIvfTYNl;
                    break;
                case 17:
                    Object objRtsRj2 = OTtpwH.rtsRj(obj, j10);
                    if (objRtsRj2 != null) {
                        iHashCode = objRtsRj2.hashCode();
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
                    iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                    i11 = i10 + iIvfTYNl;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                    i11 = i10 + iIvfTYNl;
                    break;
                case 51:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(Double.doubleToLongBits(mTWLV(obj, j10)));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 52:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = Float.floatToIntBits(rJCQt16(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 53:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(rtsRj(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 54:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(rtsRj(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 55:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 56:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(rtsRj(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 57:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 58:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.osx7Pl0E(oyaOvpOs(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 59:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = ((String) OTtpwH.rtsRj(obj, j10)).hashCode();
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 60:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 61:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 62:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 63:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 64:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 65:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(rtsRj(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 66:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = jAM6dcNA(obj, j10);
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 67:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = TPlO3.ivfTYNl(rtsRj(obj, j10));
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
                case 68:
                    if (osx7Pl0E(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iIvfTYNl = OTtpwH.rtsRj(obj, j10).hashCode();
                        i11 = i10 + iIvfTYNl;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.zPJpxWz.aXYSYCVY(obj).hashCode();
        if (!this.zDWsfFRp) {
            return iHashCode2;
        }
        this.qLLw0g.aXYSYCVY(obj);
        throw null;
    }

    public final void ivfTYNl(Object obj, int i10) {
        int iUYRSwDm = uYRSwDm(i10);
        long j10 = 1048575 & iUYRSwDm;
        if (j10 == 1048575) {
            return;
        }
        OTtpwH.zPJpxWz(obj, j10, (1 << (iUYRSwDm >>> 20)) | OTtpwH.rjljd6i(obj, j10));
    }

    public final boolean n84TFkA9(Object obj, Object obj2, int i10) {
        return aXYSYCVY(obj, i10) == aXYSYCVY(obj2, i10);
    }

    public final boolean osx7Pl0E(Object obj, int i10, int i11) {
        return OTtpwH.rjljd6i(obj, (long) (uYRSwDm(i11) & 1048575)) == i10;
    }

    public final void q1ORKN(Object obj, Object obj2, int i10) {
        int iUTIfLNK0 = uTIfLNK0(i10);
        int i11 = this.eszJ2B0a[i10];
        long j10 = iUTIfLNK0 & 1048575;
        if (osx7Pl0E(obj2, i11, i10)) {
            Object objRtsRj = osx7Pl0E(obj, i11, i10) ? OTtpwH.rtsRj(obj, j10) : null;
            Object objRtsRj2 = OTtpwH.rtsRj(obj2, j10);
            if (objRtsRj != null && objRtsRj2 != null) {
                OTtpwH.oyaOvpOs(obj, j10, TPlO3.rjljd6i(objRtsRj, objRtsRj2));
                dUI84(obj, i11, i10);
            } else if (objRtsRj2 != null) {
                OTtpwH.oyaOvpOs(obj, j10, objRtsRj2);
                dUI84(obj, i11, i10);
            }
        }
    }

    public final void qLLw0g(Object obj, Object obj2, int i10) {
        long jUTIfLNK0 = uTIfLNK0(i10) & 1048575;
        if (aXYSYCVY(obj2, i10)) {
            Object objRtsRj = OTtpwH.rtsRj(obj, jUTIfLNK0);
            Object objRtsRj2 = OTtpwH.rtsRj(obj2, jUTIfLNK0);
            if (objRtsRj != null && objRtsRj2 != null) {
                OTtpwH.oyaOvpOs(obj, jUTIfLNK0, TPlO3.rjljd6i(objRtsRj, objRtsRj2));
                ivfTYNl(obj, i10);
            } else if (objRtsRj2 != null) {
                OTtpwH.oyaOvpOs(obj, jUTIfLNK0, objRtsRj2);
                ivfTYNl(obj, i10);
            }
        }
    }

    public final int uTIfLNK0(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    public final int uYRSwDm(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final void zDWsfFRp(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            int iUTIfLNK0 = uTIfLNK0(i10);
            long j10 = 1048575 & iUTIfLNK0;
            int i11 = this.eszJ2B0a[i10];
            switch (yxejkub(iUTIfLNK0)) {
                case 0:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.jAM6dcNA(obj, j10, OTtpwH.rJCQt16(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 1:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.mTWLV(obj, j10, OTtpwH.yxejkub(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 2:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.q1ORKN(obj, j10, OTtpwH.qLLw0g(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 3:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.q1ORKN(obj, j10, OTtpwH.qLLw0g(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 4:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 5:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.q1ORKN(obj, j10, OTtpwH.qLLw0g(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 6:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 7:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.uYRSwDm(obj, j10, OTtpwH.uTIfLNK0(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 8:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.oyaOvpOs(obj, j10, OTtpwH.rtsRj(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 9:
                    qLLw0g(obj, obj2, i10);
                    break;
                case 10:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.oyaOvpOs(obj, j10, OTtpwH.rtsRj(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 11:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 12:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 13:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 14:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.q1ORKN(obj, j10, OTtpwH.qLLw0g(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 15:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.zPJpxWz(obj, j10, OTtpwH.rjljd6i(obj2, j10));
                        ivfTYNl(obj, i10);
                    }
                    break;
                case 16:
                    if (aXYSYCVY(obj2, i10)) {
                        OTtpwH.q1ORKN(obj, j10, OTtpwH.qLLw0g(obj2, j10));
                        ivfTYNl(obj, i10);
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
                    this.rjljd6i.aXYSYCVY(obj, obj2, j10);
                    break;
                case 50:
                    FOuNY.dUI84(this.uTIfLNK0, obj, obj2, j10);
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
                    if (osx7Pl0E(obj2, i11, i10)) {
                        OTtpwH.oyaOvpOs(obj, j10, OTtpwH.rtsRj(obj2, j10));
                        dUI84(obj, i11, i10);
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
                    if (osx7Pl0E(obj2, i11, i10)) {
                        OTtpwH.oyaOvpOs(obj, j10, OTtpwH.rtsRj(obj2, j10));
                        dUI84(obj, i11, i10);
                    }
                    break;
                case 68:
                    q1ORKN(obj, obj2, i10);
                    break;
            }
        }
        FOuNY.osx7Pl0E(this.zPJpxWz, obj, obj2);
        if (this.zDWsfFRp) {
            FOuNY.ivfTYNl(this.qLLw0g, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.icing.GJpNs6
    public final void zze(Object obj) {
        int i10;
        int i11 = this.dUI84;
        while (true) {
            i10 = this.oZ7qYn;
            if (i11 >= i10) {
                break;
            }
            long jUTIfLNK0 = uTIfLNK0(this.osx7Pl0E[i11]) & 1048575;
            Object objRtsRj = OTtpwH.rtsRj(obj, jUTIfLNK0);
            if (objRtsRj != null) {
                ((AjKBk) objRtsRj).zzc();
                OTtpwH.oyaOvpOs(obj, jUTIfLNK0, objRtsRj);
            }
            i11++;
        }
        int length = this.osx7Pl0E.length;
        while (i10 < length) {
            this.rjljd6i.eszJ2B0a(obj, this.osx7Pl0E[i10]);
            i10++;
        }
        this.zPJpxWz.eLbhX59K(obj);
        if (this.zDWsfFRp) {
            this.qLLw0g.eLbhX59K(obj);
        }
    }
}
