package com.google.android.gms.internal.measurement;

import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.lang.reflect.Field;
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
public final class N92vio implements GJMKnq {
    public final Object[] aXYSYCVY;
    public final boolean dUI84;
    public final int eLbhX59K;
    public final int[] eszJ2B0a;
    public final Si68Zh ivfTYNl;
    public final LWoSaCGL mTWLV;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final SX9p2j7 q1ORKN;
    public final int qLLw0g;
    public final int[] rjljd6i;
    public final FL9zl3 uTIfLNK0;
    public final JRn7sZ uYRSwDm;
    public final M9pTPo yxejkub;
    public final int zDWsfFRp;
    public final int zPJpxWz;
    public static final int[] rJCQt16 = new int[0];
    public static final Unsafe jAM6dcNA = A7mylo.mTWLV();

    public N92vio(int[] iArr, Object[] objArr, int i10, int i11, Si68Zh si68Zh, boolean z10, int[] iArr2, int i12, int i13, SX9p2j7 sX9p2j7, FL9zl3 fL9zl3, JRn7sZ jRn7sZ, M9pTPo m9pTPo, LWoSaCGL lWoSaCGL) {
        this.eszJ2B0a = iArr;
        this.aXYSYCVY = objArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.dUI84 = si68Zh instanceof XxnYoM8;
        this.osx7Pl0E = m9pTPo != null && m9pTPo.zDWsfFRp(si68Zh);
        this.oZ7qYn = false;
        this.rjljd6i = iArr2;
        this.zPJpxWz = i12;
        this.qLLw0g = i13;
        this.q1ORKN = sX9p2j7;
        this.uTIfLNK0 = fL9zl3;
        this.uYRSwDm = jRn7sZ;
        this.yxejkub = m9pTPo;
        this.ivfTYNl = si68Zh;
        this.mTWLV = lWoSaCGL;
    }

    public static boolean eImdmIyv(Object obj, int i10, GJMKnq gJMKnq) {
        return gJMKnq.zze(A7mylo.nyeBEo(obj, i10 & 1048575));
    }

    public static long f4bPf(Object obj, long j10) {
        return ((Long) A7mylo.nyeBEo(obj, j10)).longValue();
    }

    public static void fIz14cTt(Object obj) {
        if (m7KrVcu(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    public static int fk0tr(Object obj, long j10) {
        return ((Integer) A7mylo.nyeBEo(obj, j10)).intValue();
    }

    public static void jAM6dcNA(int i10, Object obj, MGkQJbs mGkQJbs) {
        if (obj instanceof String) {
            mGkQJbs.eTQUrp(i10, (String) obj);
        } else {
            mGkQJbs.d3penA(i10, (QYn9P) obj);
        }
    }

    public static boolean m7KrVcu(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof XxnYoM8) {
            return ((XxnYoM8) obj).wtGiK9b();
        }
        return true;
    }

    public static float mK94T(Object obj, long j10) {
        return ((Float) A7mylo.nyeBEo(obj, j10)).floatValue();
    }

    public static double oZ7qYn(Object obj, long j10) {
        return ((Double) A7mylo.nyeBEo(obj, j10)).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x026a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0271  */
    /* JADX WARN: Code duplicated, block: B:128:0x0287  */
    /* JADX WARN: Code duplicated, block: B:129:0x028a  */
    public static N92vio q1ORKN(Class cls, TBnnG9V tBnnG9V, SX9p2j7 sX9p2j7, FL9zl3 fL9zl3, JRn7sZ jRn7sZ, M9pTPo m9pTPo, LWoSaCGL lWoSaCGL) {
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
        Q578wLb q578wLb;
        int i26;
        int[] iArr2;
        int i27;
        int iObjectFieldOffset;
        int i28;
        int i29;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        int i30;
        Field fieldRJCQt16;
        int i31;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldRJCQt17;
        int i35;
        Object obj2;
        Field fieldRJCQt18;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        if (!(tBnnG9V instanceof Q578wLb)) {
            android.support.v4.media.MY3jR.eszJ2B0a(tBnnG9V);
            throw new NoSuchMethodError();
        }
        Q578wLb q578wLb2 = (Q578wLb) tBnnG9V;
        String strAXYSYCVY = q578wLb2.aXYSYCVY();
        int length = strAXYSYCVY.length();
        char c10 = 55296;
        if (strAXYSYCVY.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strAXYSYCVY.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strAXYSYCVY.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strAXYSYCVY.charAt(i41);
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
            i12 = 0;
            i14 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i16 = 0;
            iArr = rJCQt16;
            i15 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strAXYSYCVY.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strAXYSYCVY.charAt(i44);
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
            int iCharAt4 = strAXYSYCVY.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strAXYSYCVY.charAt(i47);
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
            int iCharAt5 = strAXYSYCVY.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strAXYSYCVY.charAt(i50);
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
            int iCharAt6 = strAXYSYCVY.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strAXYSYCVY.charAt(i53);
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
            iCharAt = strAXYSYCVY.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strAXYSYCVY.charAt(i56);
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
            int iCharAt7 = strAXYSYCVY.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strAXYSYCVY.charAt(i59);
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
            int iCharAt8 = strAXYSYCVY.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strAXYSYCVY.charAt(i62);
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
            int iCharAt9 = strAXYSYCVY.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strAXYSYCVY.charAt(i65);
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
            int[] iArr3 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i68 = (iCharAt3 << 1) + iCharAt4;
            int i69 = iCharAt7;
            i11 = iCharAt5;
            i12 = i69;
            i13 = iCharAt6;
            i14 = i68;
            iArr = iArr3;
            i15 = iCharAt3;
            i16 = iCharAt9;
            i41 = i65;
        }
        Unsafe unsafe = jAM6dcNA;
        Object[] objArrELbhX59K = q578wLb2.eLbhX59K();
        Class<?> cls2 = q578wLb2.zza().getClass();
        int[] iArr4 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i70 = i16 + i12;
        int i71 = i16;
        int i72 = i70;
        int i73 = 0;
        int i74 = 0;
        while (i41 < length) {
            int i75 = i41 + 1;
            int iCharAt10 = strAXYSYCVY.charAt(i41);
            if (iCharAt10 >= c10) {
                int i76 = iCharAt10 & 8191;
                int i77 = i75;
                int i78 = 13;
                while (true) {
                    i38 = i77 + 1;
                    cCharAt12 = strAXYSYCVY.charAt(i77);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i76 |= (cCharAt12 & 8191) << i78;
                    i78 += 13;
                    i77 = i38;
                }
                iCharAt10 = i76 | (cCharAt12 << i78);
                i25 = i38;
            } else {
                i25 = i75;
            }
            int i79 = i25 + 1;
            int iCharAt11 = strAXYSYCVY.charAt(i25);
            if (iCharAt11 >= c10) {
                int i80 = iCharAt11 & 8191;
                int i81 = i79;
                int i82 = 13;
                while (true) {
                    i37 = i81 + 1;
                    cCharAt11 = strAXYSYCVY.charAt(i81);
                    q578wLb = q578wLb2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i80 |= (cCharAt11 & 8191) << i82;
                    i82 += 13;
                    i81 = i37;
                    q578wLb2 = q578wLb;
                }
                iCharAt11 = i80 | (cCharAt11 << i82);
                i26 = i37;
            } else {
                q578wLb = q578wLb2;
                i26 = i79;
            }
            int i83 = iCharAt11 & 255;
            int i84 = length;
            if ((iCharAt11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                iArr[i74] = i73;
                i74++;
            }
            int i85 = iCharAt10;
            if (i83 >= 51) {
                i29 = i26 + 1;
                int iCharAt12 = strAXYSYCVY.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i86 = iCharAt12 & 8191;
                    int i87 = 13;
                    while (true) {
                        i36 = i29 + 1;
                        cCharAt10 = strAXYSYCVY.charAt(i29);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i87;
                        i87 += 13;
                        i29 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i86 | (cCharAt10 << i87);
                    i29 = i36;
                }
                int i88 = i83 - 51;
                int i89 = iCharAt12;
                if (i88 == 9 || i88 == 17) {
                    i33 = i14 + 1;
                    objArr[((i73 / 3) << 1) + 1] = objArrELbhX59K[i14];
                } else {
                    if (i88 == 12 && (q578wLb.zzb().equals(Xug4N.PROTO2) || (iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0)) {
                        i33 = i14 + 1;
                        objArr[((i73 / 3) << 1) + 1] = objArrELbhX59K[i14];
                    }
                    i34 = i89 << 1;
                    obj = objArrELbhX59K[i34];
                    if (obj instanceof Field) {
                        fieldRJCQt17 = (Field) obj;
                    } else {
                        fieldRJCQt17 = rJCQt16(cls2, (String) obj);
                        objArrELbhX59K[i34] = fieldRJCQt17;
                    }
                    iArr2 = iArr4;
                    i27 = i15;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldRJCQt17);
                    i35 = i34 + 1;
                    obj2 = objArrELbhX59K[i35];
                    if (obj2 instanceof Field) {
                        fieldRJCQt18 = (Field) obj2;
                    } else {
                        fieldRJCQt18 = rJCQt16(cls2, (String) obj2);
                        objArrELbhX59K[i35] = fieldRJCQt18;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldRJCQt18);
                    i30 = i14;
                    strAXYSYCVY = strAXYSYCVY;
                    i28 = 0;
                }
                i14 = i33;
                i34 = i89 << 1;
                obj = objArrELbhX59K[i34];
                if (obj instanceof Field) {
                    fieldRJCQt17 = (Field) obj;
                } else {
                    fieldRJCQt17 = rJCQt16(cls2, (String) obj);
                    objArrELbhX59K[i34] = fieldRJCQt17;
                }
                iArr2 = iArr4;
                i27 = i15;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldRJCQt17);
                i35 = i34 + 1;
                obj2 = objArrELbhX59K[i35];
                if (obj2 instanceof Field) {
                    fieldRJCQt18 = (Field) obj2;
                } else {
                    fieldRJCQt18 = rJCQt16(cls2, (String) obj2);
                    objArrELbhX59K[i35] = fieldRJCQt18;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldRJCQt18);
                i30 = i14;
                strAXYSYCVY = strAXYSYCVY;
                i28 = 0;
            } else {
                iArr2 = iArr4;
                i27 = i15;
                int i90 = i14 + 1;
                Field fieldRJCQt19 = rJCQt16(cls2, (String) objArrELbhX59K[i14]);
                if (i83 == 9 || i83 == 17) {
                    objArr[((i73 / 3) << 1) + 1] = fieldRJCQt19.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i32 = i14 + 2;
                        objArr[((i73 / 3) << 1) + 1] = objArrELbhX59K[i90];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        if (q578wLb.zzb() == Xug4N.PROTO2 || (iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            i32 = i14 + 2;
                            objArr[((i73 / 3) << 1) + 1] = objArrELbhX59K[i90];
                        }
                    } else if (i83 == 50) {
                        int i91 = i71 + 1;
                        iArr[i71] = i73;
                        int i92 = (i73 / 3) << 1;
                        int i93 = i14 + 2;
                        objArr[i92] = objArrELbhX59K[i90];
                        if ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            i90 = i14 + 3;
                            objArr[i92 + 1] = objArrELbhX59K[i93];
                            i71 = i91;
                        } else {
                            i71 = i91;
                            i90 = i93;
                        }
                    }
                    i90 = i32;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldRJCQt19);
                if ((iCharAt11 & 4096) == 0 || i83 > 17) {
                    iObjectFieldOffset = 1048575;
                    i28 = 0;
                } else {
                    int i94 = i26 + 1;
                    int iCharAt13 = strAXYSYCVY.charAt(i26);
                    if (iCharAt13 >= 55296) {
                        int i95 = iCharAt13 & 8191;
                        int i96 = 13;
                        while (true) {
                            i31 = i94 + 1;
                            cCharAt9 = strAXYSYCVY.charAt(i94);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i95 |= (cCharAt9 & 8191) << i96;
                            i96 += 13;
                            i94 = i31;
                        }
                        iCharAt13 = i95 | (cCharAt9 << i96);
                        i94 = i31;
                    }
                    int i97 = (i27 << 1) + (iCharAt13 / 32);
                    Object obj3 = objArrELbhX59K[i97];
                    int i98 = iCharAt13;
                    if (obj3 instanceof Field) {
                        fieldRJCQt16 = (Field) obj3;
                    } else {
                        fieldRJCQt16 = rJCQt16(cls2, (String) obj3);
                        objArrELbhX59K[i97] = fieldRJCQt16;
                    }
                    i28 = i98 % 32;
                    int i99 = i94;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldRJCQt16);
                    i26 = i99;
                }
                if (i83 < 18 || i83 > 49) {
                    int i100 = i90;
                    i29 = i26;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                    i30 = i100;
                } else {
                    int i101 = i72 + 1;
                    iArr[i72] = iObjectFieldOffset4;
                    int i102 = i90;
                    i29 = i26;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                    i30 = i102;
                    i72 = i101;
                }
            }
            int i103 = i73 + 1;
            iArr2[i73] = i85;
            int i104 = i73 + 2;
            iArr2[i103] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | iObjectFieldOffset2;
            i73 += 3;
            iArr2[i104] = (i28 << 20) | iObjectFieldOffset3;
            i41 = i29;
            strAXYSYCVY = strAXYSYCVY;
            length = i84;
            q578wLb2 = q578wLb;
            i15 = i27;
            c10 = 55296;
            i14 = i30;
            iArr4 = iArr2;
        }
        return new N92vio(iArr4, objArr, i11, i13, q578wLb2.zza(), false, iArr, i16, i70, sX9p2j7, fL9zl3, jRn7sZ, m9pTPo, lWoSaCGL);
    }

    public static Field rJCQt16(Class cls, String str) {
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

    public static void rtsRj(JRn7sZ jRn7sZ, Object obj, MGkQJbs mGkQJbs) {
        jRn7sZ.dUI84(jRn7sZ.qLLw0g(obj), mGkQJbs);
    }

    public static boolean sVizei(int i10) {
        return (i10 & 536870912) != 0;
    }

    public static boolean ydGaB1bU(Object obj, long j10) {
        return ((Boolean) A7mylo.nyeBEo(obj, j10)).booleanValue();
    }

    public static AuAu3wwL z3luKc(Object obj) {
        XxnYoM8 xxnYoM8 = (XxnYoM8) obj;
        AuAu3wwL auAu3wwL = xxnYoM8.zzb;
        if (auAu3wwL != AuAu3wwL.qLLw0g()) {
            return auAu3wwL;
        }
        AuAu3wwL auAu3wwLQ1ORKN = AuAu3wwL.q1ORKN();
        xxnYoM8.zzb = auAu3wwLQ1ORKN;
        return auAu3wwLQ1ORKN;
    }

    public final Object aNB31q(int i10) {
        return this.aXYSYCVY[(i10 / 3) << 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:201:0x04d7 A[PHI: r0 r1
  0x04d7: PHI (r0v2 com.google.android.gms.internal.measurement.N92vio) = 
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v24 com.google.android.gms.internal.measurement.N92vio)
  (r0v30 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
  (r0v1 com.google.android.gms.internal.measurement.N92vio)
 binds: [B:18:0x0053, B:199:0x04cd, B:169:0x0431, B:155:0x03e8, B:147:0x03c1, B:141:0x039a, B:121:0x02b9, B:118:0x02a3, B:115:0x028d, B:112:0x0277, B:109:0x0261, B:106:0x024b, B:103:0x0235, B:100:0x021f, B:97:0x020a, B:94:0x01f5, B:91:0x01e0, B:88:0x01cb, B:85:0x01b6, B:81:0x019c, B:76:0x0168, B:73:0x015c, B:70:0x014c, B:67:0x013c, B:64:0x012c, B:61:0x0120, B:58:0x0114, B:55:0x0108, B:49:0x00ea, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x04d7: PHI (r1v6 java.lang.Object) = 
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v7 java.lang.Object)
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
 binds: [B:18:0x0053, B:199:0x04cd, B:169:0x0431, B:155:0x03e8, B:147:0x03c1, B:141:0x039a, B:121:0x02b9, B:118:0x02a3, B:115:0x028d, B:112:0x0277, B:109:0x0261, B:106:0x024b, B:103:0x0235, B:100:0x021f, B:97:0x020a, B:94:0x01f5, B:91:0x01e0, B:88:0x01cb, B:85:0x01b6, B:81:0x019c, B:76:0x0168, B:73:0x015c, B:70:0x014c, B:67:0x013c, B:64:0x012c, B:61:0x0120, B:58:0x0114, B:55:0x0108, B:49:0x00ea, B:46:0x00d7, B:43:0x00c6, B:40:0x00b7, B:37:0x00a8, B:34:0x009d, B:31:0x0092, B:28:0x0083, B:25:0x0074, B:21:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final int aXYSYCVY(Object obj) {
        int i10;
        int iIvfTYNl;
        int iOsx7Pl0E;
        int iKOOHmYh;
        int iNyeBEo;
        int iZgyCN88q;
        int iK1RnCK1W;
        N92vio n92vio = this;
        Object obj2 = obj;
        Unsafe unsafe = jAM6dcNA;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i12 < n92vio.eszJ2B0a.length) {
            int iGA0EO = n92vio.gA0EO(i12);
            int i16 = (267386880 & iGA0EO) >>> 20;
            int[] iArr = n92vio.eszJ2B0a;
            int i17 = iArr[i12];
            int i18 = iArr[i12 + 2];
            int i19 = i18 & i11;
            if (i16 <= 17) {
                if (i19 != i15) {
                    i13 = i19 == i11 ? 0 : unsafe.getInt(obj2, i19);
                    i15 = i19;
                }
                i10 = 1 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = iGA0EO & i11;
            if (i16 >= GXDtP.zza.zza()) {
                GXDtP.zzb.zza();
            }
            int i20 = i14;
            switch (i16) {
                case 0:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iIvfTYNl = EknO3.ivfTYNl(i17, 0.0d);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 1:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.osx7Pl0E(i17, 0.0f);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 2:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.kOOHmYh(i17, unsafe.getLong(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 3:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.e13FQ6(i17, unsafe.getLong(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 4:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.qCP0O(i17, unsafe.getInt(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 5:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.fIz14cTt(i17, 0L);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 6:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.oFBLnx7(i17, 0);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 7:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.mK94T(i17, true);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 8:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        Object object = unsafe.getObject(obj2, j10);
                        iKOOHmYh = object instanceof QYn9P ? EknO3.sVizei(i17, (QYn9P) object) : EknO3.eImdmIyv(i17, (String) object);
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 9:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iIvfTYNl = HIlq5.eszJ2B0a(i17, unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 10:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.sVizei(i17, (QYn9P) unsafe.getObject(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 11:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.pIeOLUO0(i17, unsafe.getInt(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 12:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.dhljW(i17, unsafe.getInt(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 13:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.iQPti(i17, 0);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 14:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iOsx7Pl0E = EknO3.pXVfQS(i17, 0L);
                        i14 = i20 + iOsx7Pl0E;
                        n92vio = this;
                        obj2 = obj;
                    }
                    n92vio = this;
                    obj2 = obj;
                    i14 = i20;
                    break;
                case 15:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.ax4dV(i17, unsafe.getInt(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 16:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iKOOHmYh = EknO3.gbFHS2(i17, unsafe.getLong(obj2, j10));
                        i14 = i20 + iKOOHmYh;
                        n92vio = this;
                    }
                    n92vio = this;
                    i14 = i20;
                    break;
                case 17:
                    if (n92vio.c1pvtY(obj2, i12, i15, i13, i10)) {
                        iIvfTYNl = EknO3.c1pvtY(i17, (Si68Zh) unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 18:
                    iIvfTYNl = HIlq5.eTQUrp(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 19:
                    iIvfTYNl = HIlq5.c1pvtY(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 20:
                    iIvfTYNl = HIlq5.z3luKc(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 21:
                    iIvfTYNl = HIlq5.rrOpSI(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 22:
                    iIvfTYNl = HIlq5.jdF33N(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 23:
                    iIvfTYNl = HIlq5.eTQUrp(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 24:
                    iIvfTYNl = HIlq5.c1pvtY(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 25:
                    iIvfTYNl = HIlq5.zDWsfFRp(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 26:
                    iIvfTYNl = HIlq5.rJCQt16(i17, (List) unsafe.getObject(obj2, j10));
                    i14 = i20 + iIvfTYNl;
                    break;
                case 27:
                    iIvfTYNl = HIlq5.jAM6dcNA(i17, (List) unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                    i14 = i20 + iIvfTYNl;
                    break;
                case 28:
                    iIvfTYNl = HIlq5.aXYSYCVY(i17, (List) unsafe.getObject(obj2, j10));
                    i14 = i20 + iIvfTYNl;
                    break;
                case 29:
                    iIvfTYNl = HIlq5.fIz14cTt(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 30:
                    iIvfTYNl = HIlq5.rtsRj(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 31:
                    iIvfTYNl = HIlq5.c1pvtY(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 32:
                    iIvfTYNl = HIlq5.eTQUrp(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 33:
                    iIvfTYNl = HIlq5.d3penA(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 34:
                    iIvfTYNl = HIlq5.sgXstV(i17, (List) unsafe.getObject(obj2, j10), false);
                    i14 = i20 + iIvfTYNl;
                    break;
                case 35:
                    iNyeBEo = HIlq5.nyeBEo((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 36:
                    iNyeBEo = HIlq5.eImdmIyv((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 37:
                    iNyeBEo = HIlq5.egsKh((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 38:
                    iNyeBEo = HIlq5.hOK23P5((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 39:
                    iNyeBEo = HIlq5.gA0EO((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 40:
                    iNyeBEo = HIlq5.nyeBEo((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 41:
                    iNyeBEo = HIlq5.eImdmIyv((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 42:
                    iNyeBEo = HIlq5.ivfTYNl((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 43:
                    iNyeBEo = HIlq5.sVizei((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 44:
                    iNyeBEo = HIlq5.oyaOvpOs((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 45:
                    iNyeBEo = HIlq5.eImdmIyv((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 46:
                    iNyeBEo = HIlq5.nyeBEo((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 47:
                    iNyeBEo = HIlq5.f4bPf((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 48:
                    iNyeBEo = HIlq5.ydGaB1bU((List) unsafe.getObject(obj2, j10));
                    if (iNyeBEo > 0) {
                        iZgyCN88q = EknO3.zgyCN88q(i17);
                        iK1RnCK1W = EknO3.k1RnCK1W(iNyeBEo);
                        i14 = i20 + iZgyCN88q + iK1RnCK1W + iNyeBEo;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 49:
                    iIvfTYNl = HIlq5.eLbhX59K(i17, (List) unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                    i14 = i20 + iIvfTYNl;
                    break;
                case 50:
                    iIvfTYNl = n92vio.mTWLV.osx7Pl0E(i17, unsafe.getObject(obj2, j10), n92vio.aNB31q(i12));
                    i14 = i20 + iIvfTYNl;
                    break;
                case 51:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.ivfTYNl(i17, 0.0d);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 52:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.osx7Pl0E(i17, 0.0f);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 53:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.kOOHmYh(i17, f4bPf(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 54:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.e13FQ6(i17, f4bPf(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 55:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.qCP0O(i17, fk0tr(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 56:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.fIz14cTt(i17, 0L);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 57:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.oFBLnx7(i17, 0);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 58:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.mK94T(i17, true);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 59:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        Object object2 = unsafe.getObject(obj2, j10);
                        iIvfTYNl = object2 instanceof QYn9P ? EknO3.sVizei(i17, (QYn9P) object2) : EknO3.eImdmIyv(i17, (String) object2);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 60:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = HIlq5.eszJ2B0a(i17, unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 61:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.sVizei(i17, (QYn9P) unsafe.getObject(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 62:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.pIeOLUO0(i17, fk0tr(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 63:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.dhljW(i17, fk0tr(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 64:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.iQPti(i17, 0);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 65:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.pXVfQS(i17, 0L);
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 66:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.ax4dV(i17, fk0tr(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 67:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.gbFHS2(i17, f4bPf(obj2, j10));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                case 68:
                    if (n92vio.ceTXybVl(obj2, i17, i12)) {
                        iIvfTYNl = EknO3.c1pvtY(i17, (Si68Zh) unsafe.getObject(obj2, j10), n92vio.sgXstV(i12));
                        i14 = i20 + iIvfTYNl;
                    } else {
                        i14 = i20;
                    }
                    break;
                default:
                    i14 = i20;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        JRn7sZ jRn7sZ = n92vio.uYRSwDm;
        int iEszJ2B0a = i14 + jRn7sZ.eszJ2B0a(jRn7sZ.qLLw0g(obj2));
        if (!n92vio.osx7Pl0E) {
            return iEszJ2B0a;
        }
        FKpFo fKpFoAXYSYCVY = n92vio.yxejkub.aXYSYCVY(obj2);
        int iEszJ2B0a2 = fKpFoAXYSYCVY.eszJ2B0a.eszJ2B0a();
        int iAXYSYCVY = 0;
        for (int i21 = 0; i21 < iEszJ2B0a2; i21++) {
            Map.Entry entryZPJpxWz = fKpFoAXYSYCVY.eszJ2B0a.zPJpxWz(i21);
            android.support.v4.media.MY3jR.eszJ2B0a(entryZPJpxWz.getKey());
            iAXYSYCVY += FKpFo.aXYSYCVY(null, entryZPJpxWz.getValue());
        }
        for (Map.Entry entry : fKpFoAXYSYCVY.eszJ2B0a.qLLw0g()) {
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getKey());
            iAXYSYCVY += FKpFo.aXYSYCVY(null, entry.getValue());
        }
        return iEszJ2B0a + iAXYSYCVY;
    }

    public final void bsO5Vo(Object obj, int i10, Object obj2) {
        jAM6dcNA.putObject(obj, gA0EO(i10) & 1048575, obj2);
        nyeBEo(obj, i10);
    }

    public final boolean c1pvtY(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return egsKh(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    public final boolean ceTXybVl(Object obj, int i10, int i11) {
        return A7mylo.oyaOvpOs(obj, (long) (eTQUrp(i11) & 1048575)) == i10;
    }

    public final boolean d3penA(Object obj, Object obj2, int i10) {
        return egsKh(obj, i10) == egsKh(obj2, i10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final boolean dUI84(Object obj, Object obj2) {
        int length = this.eszJ2B0a.length;
        int i10 = 0;
        while (true) {
            boolean zMTWLV = true;
            if (i10 >= length) {
                if (!this.uYRSwDm.qLLw0g(obj).equals(this.uYRSwDm.qLLw0g(obj2))) {
                    return false;
                }
                if (this.osx7Pl0E) {
                    return this.yxejkub.aXYSYCVY(obj).equals(this.yxejkub.aXYSYCVY(obj2));
                }
                return true;
            }
            int iGA0EO = gA0EO(i10);
            long j10 = iGA0EO & 1048575;
            switch ((iGA0EO & 267386880) >>> 20) {
                case 0:
                    if (!d3penA(obj, obj2, i10) || Double.doubleToLongBits(A7mylo.eszJ2B0a(obj, j10)) != Double.doubleToLongBits(A7mylo.eszJ2B0a(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
                case 1:
                    if (!d3penA(obj, obj2, i10) || Float.floatToIntBits(A7mylo.uYRSwDm(obj, j10)) != Float.floatToIntBits(A7mylo.uYRSwDm(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
                case 2:
                    if (!d3penA(obj, obj2, i10) || A7mylo.c1pvtY(obj, j10) != A7mylo.c1pvtY(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 3:
                    if (!d3penA(obj, obj2, i10) || A7mylo.c1pvtY(obj, j10) != A7mylo.c1pvtY(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 4:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 5:
                    if (!d3penA(obj, obj2, i10) || A7mylo.c1pvtY(obj, j10) != A7mylo.c1pvtY(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 6:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 7:
                    if (!d3penA(obj, obj2, i10) || A7mylo.fk0tr(obj, j10) != A7mylo.fk0tr(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 8:
                    if (!d3penA(obj, obj2, i10) || !HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
                case 9:
                    if (!d3penA(obj, obj2, i10) || !HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
                case 10:
                    if (!d3penA(obj, obj2, i10) || !HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
                case 11:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 12:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 13:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 14:
                    if (!d3penA(obj, obj2, i10) || A7mylo.c1pvtY(obj, j10) != A7mylo.c1pvtY(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 15:
                    if (!d3penA(obj, obj2, i10) || A7mylo.oyaOvpOs(obj, j10) != A7mylo.oyaOvpOs(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 16:
                    if (!d3penA(obj, obj2, i10) || A7mylo.c1pvtY(obj, j10) != A7mylo.c1pvtY(obj2, j10)) {
                        zMTWLV = false;
                    }
                    break;
                case 17:
                    if (!d3penA(obj, obj2, i10) || !HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10))) {
                        zMTWLV = false;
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
                    zMTWLV = HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10));
                    break;
                case 50:
                    zMTWLV = HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10));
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
                    long jETQUrp = eTQUrp(i10) & 1048575;
                    if (A7mylo.oyaOvpOs(obj, jETQUrp) != A7mylo.oyaOvpOs(obj2, jETQUrp) || !HIlq5.mTWLV(A7mylo.nyeBEo(obj, j10), A7mylo.nyeBEo(obj2, j10))) {
                        zMTWLV = false;
                    }
                    break;
            }
            if (!zMTWLV) {
                return false;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void eLbhX59K(Object obj, Object obj2) {
        fIz14cTt(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.eszJ2B0a.length; i10 += 3) {
            int iGA0EO = gA0EO(i10);
            long j10 = 1048575 & iGA0EO;
            int i11 = this.eszJ2B0a[i10];
            switch ((iGA0EO & 267386880) >>> 20) {
                case 0:
                    if (egsKh(obj2, i10)) {
                        A7mylo.osx7Pl0E(obj, j10, A7mylo.eszJ2B0a(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 1:
                    if (egsKh(obj2, i10)) {
                        A7mylo.dUI84(obj, j10, A7mylo.uYRSwDm(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 2:
                    if (egsKh(obj2, i10)) {
                        A7mylo.rjljd6i(obj, j10, A7mylo.c1pvtY(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 3:
                    if (egsKh(obj2, i10)) {
                        A7mylo.rjljd6i(obj, j10, A7mylo.c1pvtY(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 4:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 5:
                    if (egsKh(obj2, i10)) {
                        A7mylo.rjljd6i(obj, j10, A7mylo.c1pvtY(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 6:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 7:
                    if (egsKh(obj2, i10)) {
                        A7mylo.bsO5Vo(obj, j10, A7mylo.fk0tr(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 8:
                    if (egsKh(obj2, i10)) {
                        A7mylo.zPJpxWz(obj, j10, A7mylo.nyeBEo(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 9:
                    sMxPLer(obj, obj2, i10);
                    break;
                case 10:
                    if (egsKh(obj2, i10)) {
                        A7mylo.zPJpxWz(obj, j10, A7mylo.nyeBEo(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 11:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 12:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 13:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 14:
                    if (egsKh(obj2, i10)) {
                        A7mylo.rjljd6i(obj, j10, A7mylo.c1pvtY(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 15:
                    if (egsKh(obj2, i10)) {
                        A7mylo.oZ7qYn(obj, j10, A7mylo.oyaOvpOs(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 16:
                    if (egsKh(obj2, i10)) {
                        A7mylo.rjljd6i(obj, j10, A7mylo.c1pvtY(obj2, j10));
                        nyeBEo(obj, i10);
                    }
                    break;
                case 17:
                    sMxPLer(obj, obj2, i10);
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
                    this.uTIfLNK0.eszJ2B0a(obj, obj2, j10);
                    break;
                case 50:
                    HIlq5.uTIfLNK0(this.mTWLV, obj, obj2, j10);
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
                    if (ceTXybVl(obj2, i11, i10)) {
                        A7mylo.zPJpxWz(obj, j10, A7mylo.nyeBEo(obj2, j10));
                        wtGiK9b(obj, i11, i10);
                    }
                    break;
                case 60:
                    jdF33N(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (ceTXybVl(obj2, i11, i10)) {
                        A7mylo.zPJpxWz(obj, j10, A7mylo.nyeBEo(obj2, j10));
                        wtGiK9b(obj, i11, i10);
                    }
                    break;
                case 68:
                    jdF33N(obj, obj2, i10);
                    break;
            }
        }
        HIlq5.uYRSwDm(this.uYRSwDm, obj, obj2);
        if (this.osx7Pl0E) {
            HIlq5.q1ORKN(this.yxejkub, obj, obj2);
        }
    }

    public final int eTQUrp(int i10) {
        return this.eszJ2B0a[i10 + 2];
    }

    public final boolean egsKh(Object obj, int i10) {
        int iETQUrp = eTQUrp(i10);
        long j10 = iETQUrp & 1048575;
        if (j10 != 1048575) {
            return (A7mylo.oyaOvpOs(obj, j10) & (1 << (iETQUrp >>> 20))) != 0;
        }
        int iGA0EO = gA0EO(i10);
        long j11 = iGA0EO & 1048575;
        switch ((iGA0EO & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(A7mylo.eszJ2B0a(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(A7mylo.uYRSwDm(obj, j11)) != 0;
            case 2:
                return A7mylo.c1pvtY(obj, j11) != 0;
            case 3:
                return A7mylo.c1pvtY(obj, j11) != 0;
            case 4:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 5:
                return A7mylo.c1pvtY(obj, j11) != 0;
            case 6:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 7:
                return A7mylo.fk0tr(obj, j11);
            case 8:
                Object objNyeBEo = A7mylo.nyeBEo(obj, j11);
                if (objNyeBEo instanceof String) {
                    return !((String) objNyeBEo).isEmpty();
                }
                if (objNyeBEo instanceof QYn9P) {
                    return !QYn9P.zza.equals(objNyeBEo);
                }
                throw new IllegalArgumentException();
            case 9:
                return A7mylo.nyeBEo(obj, j11) != null;
            case 10:
                return !QYn9P.zza.equals(A7mylo.nyeBEo(obj, j11));
            case 11:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 12:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 13:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 14:
                return A7mylo.c1pvtY(obj, j11) != 0;
            case 15:
                return A7mylo.oyaOvpOs(obj, j11) != 0;
            case 16:
                return A7mylo.c1pvtY(obj, j11) != 0;
            case 17:
                return A7mylo.nyeBEo(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final int eszJ2B0a(Object obj) {
        int i10;
        int iAXYSYCVY;
        int length = this.eszJ2B0a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iGA0EO = gA0EO(i12);
            int i13 = this.eszJ2B0a[i12];
            long j10 = 1048575 & iGA0EO;
            int iHashCode = 37;
            switch ((iGA0EO & 267386880) >>> 20) {
                case 0:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(Double.doubleToLongBits(A7mylo.eszJ2B0a(obj, j10)));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iAXYSYCVY = Float.floatToIntBits(A7mylo.uYRSwDm(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(A7mylo.c1pvtY(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(A7mylo.c1pvtY(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(A7mylo.c1pvtY(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.eLbhX59K(A7mylo.fk0tr(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iAXYSYCVY = ((String) A7mylo.nyeBEo(obj, j10)).hashCode();
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 9:
                    Object objNyeBEo = A7mylo.nyeBEo(obj, j10);
                    if (objNyeBEo != null) {
                        iHashCode = objNyeBEo.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(A7mylo.c1pvtY(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.oyaOvpOs(obj, j10);
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iAXYSYCVY = X7A0Z9c.aXYSYCVY(A7mylo.c1pvtY(obj, j10));
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 17:
                    Object objNyeBEo2 = A7mylo.nyeBEo(obj, j10);
                    if (objNyeBEo2 != null) {
                        iHashCode = objNyeBEo2.hashCode();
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
                    iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                    i11 = i10 + iAXYSYCVY;
                    break;
                case 51:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(Double.doubleToLongBits(oZ7qYn(obj, j10)));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 52:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = Float.floatToIntBits(mK94T(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 53:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(f4bPf(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 54:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(f4bPf(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 55:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 56:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(f4bPf(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 57:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 58:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.eLbhX59K(ydGaB1bU(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 59:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = ((String) A7mylo.nyeBEo(obj, j10)).hashCode();
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 60:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 61:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 62:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 63:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 64:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 65:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(f4bPf(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 66:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = fk0tr(obj, j10);
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 67:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = X7A0Z9c.aXYSYCVY(f4bPf(obj, j10));
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
                case 68:
                    if (ceTXybVl(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iAXYSYCVY = A7mylo.nyeBEo(obj, j10).hashCode();
                        i11 = i10 + iAXYSYCVY;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.uYRSwDm.qLLw0g(obj).hashCode();
        return this.osx7Pl0E ? (iHashCode2 * 53) + this.yxejkub.aXYSYCVY(obj).hashCode() : iHashCode2;
    }

    public final int gA0EO(int i10) {
        return this.eszJ2B0a[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void ivfTYNl(Object obj) {
        if (m7KrVcu(obj)) {
            if (obj instanceof XxnYoM8) {
                XxnYoM8 xxnYoM8 = (XxnYoM8) obj;
                xxnYoM8.oZ7qYn(IntCompanionObject.MAX_VALUE);
                xxnYoM8.zza = 0;
                xxnYoM8.nyeBEo();
            }
            int length = this.eszJ2B0a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iGA0EO = gA0EO(i10);
                long j10 = 1048575 & iGA0EO;
                int i11 = (iGA0EO & 267386880) >>> 20;
                if (i11 != 9) {
                    if (i11 != 60 && i11 != 68) {
                        switch (i11) {
                            case 17:
                                if (egsKh(obj, i10)) {
                                    sgXstV(i10).ivfTYNl(jAM6dcNA.getObject(obj, j10));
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
                                this.uTIfLNK0.aXYSYCVY(obj, j10);
                                break;
                            case 50:
                                Unsafe unsafe = jAM6dcNA;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    unsafe.putObject(obj, j10, this.mTWLV.zzc(object));
                                }
                                break;
                        }
                    } else if (ceTXybVl(obj, this.eszJ2B0a[i10], i10)) {
                        sgXstV(i10).ivfTYNl(jAM6dcNA.getObject(obj, j10));
                    }
                } else if (egsKh(obj, i10)) {
                    sgXstV(i10).ivfTYNl(jAM6dcNA.getObject(obj, j10));
                }
            }
            this.uYRSwDm.q1ORKN(obj);
            if (this.osx7Pl0E) {
                this.yxejkub.osx7Pl0E(obj);
            }
        }
    }

    public final void jdF33N(Object obj, Object obj2, int i10) {
        int i11 = this.eszJ2B0a[i10];
        if (ceTXybVl(obj2, i11, i10)) {
            long jGA0EO = gA0EO(i10) & 1048575;
            Unsafe unsafe = jAM6dcNA;
            Object object = unsafe.getObject(obj2, jGA0EO);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.eszJ2B0a[i10] + " is present but null: " + String.valueOf(obj2));
            }
            GJMKnq gJMKnqSgXstV = sgXstV(i10);
            if (!ceTXybVl(obj, i11, i10)) {
                if (m7KrVcu(object)) {
                    Object objZza = gJMKnqSgXstV.zza();
                    gJMKnqSgXstV.eLbhX59K(objZza, object);
                    unsafe.putObject(obj, jGA0EO, objZza);
                } else {
                    unsafe.putObject(obj, jGA0EO, object);
                }
                wtGiK9b(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jGA0EO);
            if (!m7KrVcu(object2)) {
                Object objZza2 = gJMKnqSgXstV.zza();
                gJMKnqSgXstV.eLbhX59K(objZza2, object2);
                unsafe.putObject(obj, jGA0EO, objZza2);
                object2 = objZza2;
            }
            gJMKnqSgXstV.eLbhX59K(object2, object);
        }
    }

    public final Object mTWLV(Object obj, int i10, Object obj2, JRn7sZ jRn7sZ, Object obj3) {
        KvB4f kvB4fMyMyVU;
        int i11 = this.eszJ2B0a[i10];
        Object objNyeBEo = A7mylo.nyeBEo(obj, gA0EO(i10) & 1048575);
        return (objNyeBEo == null || (kvB4fMyMyVU = myMyVU(i10)) == null) ? obj2 : uTIfLNK0(i10, i11, this.mTWLV.zze(objNyeBEo), kvB4fMyMyVU, obj2, jRn7sZ, obj3);
    }

    public final KvB4f myMyVU(int i10) {
        return (KvB4f) this.aXYSYCVY[((i10 / 3) << 1) + 1];
    }

    public final void n84TFkA9(Object obj, int i10, int i11, Object obj2) {
        jAM6dcNA.putObject(obj, gA0EO(i11) & 1048575, obj2);
        wtGiK9b(obj, i10, i11);
    }

    public final void nyeBEo(Object obj, int i10) {
        int iETQUrp = eTQUrp(i10);
        long j10 = 1048575 & iETQUrp;
        if (j10 == 1048575) {
            return;
        }
        A7mylo.oZ7qYn(obj, j10, (1 << (iETQUrp >>> 20)) | A7mylo.oyaOvpOs(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void osx7Pl0E(Object obj, byte[] bArr, int i10, int i11, PURLX purlx) {
        qLLw0g(obj, bArr, i10, i11, 0, purlx);
    }

    public final void oyaOvpOs(MGkQJbs mGkQJbs, int i10, Object obj, int i11) {
        if (obj != null) {
            this.mTWLV.aXYSYCVY(aNB31q(i11));
            mGkQJbs.ydGaB1bU(i10, null, this.mTWLV.ivfTYNl(obj));
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 33641. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int qLLw0g(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.measurement.PURLX r38) {
        /*
            Method dump skipped, instruction units count: 3364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.N92vio.qLLw0g(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.PURLX):int");
    }

    public final int rjljd6i(int i10) {
        if (i10 < this.eLbhX59K || i10 > this.zDWsfFRp) {
            return -1;
        }
        return zPJpxWz(i10, 0);
    }

    public final void sMxPLer(Object obj, Object obj2, int i10) {
        if (egsKh(obj2, i10)) {
            long jGA0EO = gA0EO(i10) & 1048575;
            Unsafe unsafe = jAM6dcNA;
            Object object = unsafe.getObject(obj2, jGA0EO);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.eszJ2B0a[i10] + " is present but null: " + String.valueOf(obj2));
            }
            GJMKnq gJMKnqSgXstV = sgXstV(i10);
            if (!egsKh(obj, i10)) {
                if (m7KrVcu(object)) {
                    Object objZza = gJMKnqSgXstV.zza();
                    gJMKnqSgXstV.eLbhX59K(objZza, object);
                    unsafe.putObject(obj, jGA0EO, objZza);
                } else {
                    unsafe.putObject(obj, jGA0EO, object);
                }
                nyeBEo(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jGA0EO);
            if (!m7KrVcu(object2)) {
                Object objZza2 = gJMKnqSgXstV.zza();
                gJMKnqSgXstV.eLbhX59K(objZza2, object2);
                unsafe.putObject(obj, jGA0EO, objZza2);
                object2 = objZza2;
            }
            gJMKnqSgXstV.eLbhX59K(object2, object);
        }
    }

    public final GJMKnq sgXstV(int i10) {
        int i11 = (i10 / 3) << 1;
        GJMKnq gJMKnq = (GJMKnq) this.aXYSYCVY[i11];
        if (gJMKnq != null) {
            return gJMKnq;
        }
        GJMKnq gJMKnqAXYSYCVY = ZEKVV.eszJ2B0a().aXYSYCVY((Class) this.aXYSYCVY[i11 + 1]);
        this.aXYSYCVY[i11] = gJMKnqAXYSYCVY;
        return gJMKnqAXYSYCVY;
    }

    public final Object uTIfLNK0(int i10, int i11, Map map, KvB4f kvB4f, Object obj, JRn7sZ jRn7sZ, Object obj2) {
        this.mTWLV.aXYSYCVY(aNB31q(i10));
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!kvB4f.osx7Pl0E(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = jRn7sZ.rjljd6i(obj2);
                }
                LDeUE lDeUEZzc = QYn9P.zzc(ZVXB15.eszJ2B0a(null, entry.getKey(), entry.getValue()));
                try {
                    ZVXB15.aXYSYCVY(lDeUEZzc.aXYSYCVY(), null, entry.getKey(), entry.getValue());
                    jRn7sZ.eLbhX59K(obj, i11, lDeUEZzc.eszJ2B0a());
                    it2.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj;
    }

    public final Object uYRSwDm(Object obj, int i10) {
        GJMKnq gJMKnqSgXstV = sgXstV(i10);
        long jGA0EO = gA0EO(i10) & 1048575;
        if (!egsKh(obj, i10)) {
            return gJMKnqSgXstV.zza();
        }
        Object object = jAM6dcNA.getObject(obj, jGA0EO);
        if (m7KrVcu(object)) {
            return object;
        }
        Object objZza = gJMKnqSgXstV.zza();
        if (object != null) {
            gJMKnqSgXstV.eLbhX59K(objZza, object);
        }
        return objZza;
    }

    public final void wtGiK9b(Object obj, int i10, int i11) {
        A7mylo.oZ7qYn(obj, eTQUrp(i11) & 1048575, i10);
    }

    public final Object yxejkub(Object obj, int i10, int i11) {
        GJMKnq gJMKnqSgXstV = sgXstV(i11);
        if (!ceTXybVl(obj, i10, i11)) {
            return gJMKnqSgXstV.zza();
        }
        Object object = jAM6dcNA.getObject(obj, gA0EO(i11) & 1048575);
        if (m7KrVcu(object)) {
            return object;
        }
        Object objZza = gJMKnqSgXstV.zza();
        if (object != null) {
            gJMKnqSgXstV.eLbhX59K(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final void zDWsfFRp(Object obj, MGkQJbs mGkQJbs) {
        Map.Entry entry;
        Iterator it2;
        int i10;
        int i11;
        int i12;
        Iterator itRjljd6i;
        Map.Entry entry2;
        N92vio n92vio = this;
        int i13 = 267386880;
        boolean z10 = true;
        int i14 = 1048575;
        if (mGkQJbs.zza() == 2) {
            rtsRj(n92vio.uYRSwDm, obj, mGkQJbs);
            if (n92vio.osx7Pl0E) {
                FKpFo fKpFoAXYSYCVY = n92vio.yxejkub.aXYSYCVY(obj);
                if (fKpFoAXYSYCVY.eszJ2B0a.isEmpty()) {
                    itRjljd6i = null;
                    entry2 = null;
                } else {
                    itRjljd6i = fKpFoAXYSYCVY.rjljd6i();
                    entry2 = (Map.Entry) itRjljd6i.next();
                }
            } else {
                itRjljd6i = null;
                entry2 = null;
            }
            for (int length = n92vio.eszJ2B0a.length - 3; length >= 0; length -= 3) {
                int iGA0EO = n92vio.gA0EO(length);
                int i15 = n92vio.eszJ2B0a[length];
                while (entry2 != null && n92vio.yxejkub.eszJ2B0a(entry2) > i15) {
                    n92vio.yxejkub.eLbhX59K(mGkQJbs, entry2);
                    entry2 = itRjljd6i.hasNext() ? (Map.Entry) itRjljd6i.next() : null;
                }
                switch ((iGA0EO & 267386880) >>> 20) {
                    case 0:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.jAM6dcNA(i15, A7mylo.eszJ2B0a(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 1:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.rtsRj(i15, A7mylo.uYRSwDm(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 2:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.oZ7qYn(i15, A7mylo.c1pvtY(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 3:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.c1pvtY(i15, A7mylo.c1pvtY(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 4:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.q1ORKN(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 5:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.rJCQt16(i15, A7mylo.c1pvtY(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 6:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.zPJpxWz(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 7:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.dUI84(i15, A7mylo.fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 8:
                        if (n92vio.egsKh(obj, length)) {
                            jAM6dcNA(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs);
                        }
                        break;
                    case 9:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.fk0tr(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), n92vio.sgXstV(length));
                        }
                        break;
                    case 10:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.d3penA(i15, (QYn9P) A7mylo.nyeBEo(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 11:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.oyaOvpOs(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 12:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.mTWLV(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 13:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.n84TFkA9(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 14:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.uTIfLNK0(i15, A7mylo.c1pvtY(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 15:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.sMxPLer(i15, A7mylo.oyaOvpOs(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 16:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.bsO5Vo(i15, A7mylo.c1pvtY(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 17:
                        if (n92vio.egsKh(obj, length)) {
                            mGkQJbs.egsKh(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), n92vio.sgXstV(length));
                        }
                        break;
                    case 18:
                        HIlq5.sMxPLer(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 19:
                        HIlq5.ceTXybVl(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 20:
                        HIlq5.aNB31q(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 21:
                        HIlq5.kOOHmYh(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 22:
                        HIlq5.myMyVU(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 23:
                        HIlq5.fk0tr(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 24:
                        HIlq5.wtGiK9b(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 25:
                        HIlq5.qLLw0g(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 26:
                        HIlq5.n84TFkA9(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs);
                        break;
                    case 27:
                        HIlq5.bsO5Vo(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, n92vio.sgXstV(length));
                        break;
                    case 28:
                        HIlq5.rjljd6i(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs);
                        break;
                    case 29:
                        HIlq5.jNLC3lHE(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 30:
                        HIlq5.mK94T(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 31:
                        HIlq5.m7KrVcu(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 32:
                        HIlq5.yiLiUsMh(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 33:
                        HIlq5.gOqrBax(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 34:
                        HIlq5.bzHsCEa(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, false);
                        break;
                    case 35:
                        HIlq5.sMxPLer(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 36:
                        HIlq5.ceTXybVl(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 37:
                        HIlq5.aNB31q(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 38:
                        HIlq5.kOOHmYh(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 39:
                        HIlq5.myMyVU(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 40:
                        HIlq5.fk0tr(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 41:
                        HIlq5.wtGiK9b(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 42:
                        HIlq5.qLLw0g(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 43:
                        HIlq5.jNLC3lHE(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 44:
                        HIlq5.mK94T(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 45:
                        HIlq5.m7KrVcu(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 46:
                        HIlq5.yiLiUsMh(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 47:
                        HIlq5.gOqrBax(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 48:
                        HIlq5.bzHsCEa(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, true);
                        break;
                    case 49:
                        HIlq5.zPJpxWz(n92vio.eszJ2B0a[length], (List) A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs, n92vio.sgXstV(length));
                        break;
                    case 50:
                        n92vio.oyaOvpOs(mGkQJbs, i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), length);
                        break;
                    case 51:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.jAM6dcNA(i15, oZ7qYn(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 52:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.rtsRj(i15, mK94T(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 53:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.oZ7qYn(i15, f4bPf(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 54:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.c1pvtY(i15, f4bPf(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 55:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.q1ORKN(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 56:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.rJCQt16(i15, f4bPf(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 57:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.zPJpxWz(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 58:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.dUI84(i15, ydGaB1bU(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 59:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            jAM6dcNA(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), mGkQJbs);
                        }
                        break;
                    case 60:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.fk0tr(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), n92vio.sgXstV(length));
                        }
                        break;
                    case 61:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.d3penA(i15, (QYn9P) A7mylo.nyeBEo(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 62:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.oyaOvpOs(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 63:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.mTWLV(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 64:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.n84TFkA9(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 65:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.uTIfLNK0(i15, f4bPf(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 66:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.sMxPLer(i15, fk0tr(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 67:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.bsO5Vo(i15, f4bPf(obj, iGA0EO & 1048575));
                        }
                        break;
                    case 68:
                        if (n92vio.ceTXybVl(obj, i15, length)) {
                            mGkQJbs.egsKh(i15, A7mylo.nyeBEo(obj, iGA0EO & 1048575), n92vio.sgXstV(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                n92vio.yxejkub.eLbhX59K(mGkQJbs, entry2);
                entry2 = itRjljd6i.hasNext() ? (Map.Entry) itRjljd6i.next() : null;
            }
            return;
        }
        if (n92vio.osx7Pl0E) {
            FKpFo fKpFoAXYSYCVY2 = n92vio.yxejkub.aXYSYCVY(obj);
            if (fKpFoAXYSYCVY2.eszJ2B0a.isEmpty()) {
                entry = null;
                it2 = null;
            } else {
                Iterator itQ1ORKN = fKpFoAXYSYCVY2.q1ORKN();
                entry = (Map.Entry) itQ1ORKN.next();
                it2 = itQ1ORKN;
            }
        } else {
            entry = null;
            it2 = null;
        }
        int length2 = n92vio.eszJ2B0a.length;
        Unsafe unsafe = jAM6dcNA;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1048575;
        while (i16 < length2) {
            int iGA0EO2 = n92vio.gA0EO(i16);
            int i19 = i13;
            int[] iArr = n92vio.eszJ2B0a;
            int i20 = iArr[i16];
            int i21 = (iGA0EO2 & i19) >>> 20;
            boolean z11 = z10;
            if (i21 <= 17) {
                int i22 = iArr[i16 + 2];
                int i23 = i22 & i14;
                if (i23 != i18) {
                    i17 = i23 == i14 ? 0 : unsafe.getInt(obj, i23);
                    i18 = i23;
                }
                i10 = i18;
                i11 = i17;
                i12 = (z11 ? 1 : 0) << (i22 >>> 20);
            } else {
                i10 = i18;
                i11 = i17;
                i12 = 0;
            }
            while (entry != null && n92vio.yxejkub.eszJ2B0a(entry) <= i20) {
                n92vio.yxejkub.eLbhX59K(mGkQJbs, entry);
                entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
            }
            Iterator it3 = it2;
            long j10 = iGA0EO2 & i14;
            switch (i21) {
                case 0:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.jAM6dcNA(i20, A7mylo.eszJ2B0a(obj, j10));
                    }
                    break;
                case 1:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.rtsRj(i20, A7mylo.uYRSwDm(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 2:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.oZ7qYn(i20, unsafe.getLong(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 3:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.c1pvtY(i20, unsafe.getLong(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 4:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.q1ORKN(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 5:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.rJCQt16(i20, unsafe.getLong(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 6:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.zPJpxWz(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 7:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.dUI84(i20, A7mylo.fk0tr(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 8:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        jAM6dcNA(i20, unsafe.getObject(obj, j10), mGkQJbs);
                    }
                    n92vio = this;
                    break;
                case 9:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.fk0tr(i20, unsafe.getObject(obj, j10), n92vio.sgXstV(i16));
                    }
                    break;
                case 10:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.d3penA(i20, (QYn9P) unsafe.getObject(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 11:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.oyaOvpOs(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 12:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.mTWLV(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 13:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.n84TFkA9(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 14:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.uTIfLNK0(i20, unsafe.getLong(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 15:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.sMxPLer(i20, unsafe.getInt(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 16:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.bsO5Vo(i20, unsafe.getLong(obj, j10));
                    }
                    n92vio = this;
                    break;
                case 17:
                    z10 = z11 ? 1 : 0;
                    if (n92vio.c1pvtY(obj, i16, i10, i11, i12)) {
                        mGkQJbs.egsKh(i20, unsafe.getObject(obj, j10), n92vio.sgXstV(i16));
                    }
                    break;
                case 18:
                    z10 = z11 ? 1 : 0;
                    HIlq5.sMxPLer(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 19:
                    z10 = z11 ? 1 : 0;
                    HIlq5.ceTXybVl(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 20:
                    z10 = z11 ? 1 : 0;
                    HIlq5.aNB31q(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 21:
                    z10 = z11 ? 1 : 0;
                    HIlq5.kOOHmYh(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 22:
                    z10 = z11 ? 1 : 0;
                    HIlq5.myMyVU(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 23:
                    z10 = z11 ? 1 : 0;
                    HIlq5.fk0tr(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 24:
                    z10 = z11 ? 1 : 0;
                    HIlq5.wtGiK9b(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 25:
                    z10 = z11 ? 1 : 0;
                    HIlq5.qLLw0g(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 26:
                    z10 = z11 ? 1 : 0;
                    HIlq5.n84TFkA9(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs);
                    break;
                case 27:
                    z10 = z11 ? 1 : 0;
                    HIlq5.bsO5Vo(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, n92vio.sgXstV(i16));
                    break;
                case 28:
                    z10 = z11 ? 1 : 0;
                    HIlq5.rjljd6i(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs);
                    break;
                case 29:
                    z10 = z11 ? 1 : 0;
                    HIlq5.jNLC3lHE(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 30:
                    z10 = z11 ? 1 : 0;
                    HIlq5.mK94T(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 31:
                    z10 = z11 ? 1 : 0;
                    HIlq5.m7KrVcu(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 32:
                    z10 = z11 ? 1 : 0;
                    HIlq5.yiLiUsMh(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 33:
                    z10 = z11 ? 1 : 0;
                    HIlq5.gOqrBax(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 34:
                    z10 = z11 ? 1 : 0;
                    HIlq5.bzHsCEa(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, false);
                    break;
                case 35:
                    z10 = z11 ? 1 : 0;
                    HIlq5.sMxPLer(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 36:
                    z10 = z11 ? 1 : 0;
                    HIlq5.ceTXybVl(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 37:
                    z10 = z11 ? 1 : 0;
                    HIlq5.aNB31q(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 38:
                    z10 = z11 ? 1 : 0;
                    HIlq5.kOOHmYh(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 39:
                    z10 = z11 ? 1 : 0;
                    HIlq5.myMyVU(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 40:
                    z10 = z11 ? 1 : 0;
                    HIlq5.fk0tr(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 41:
                    z10 = z11 ? 1 : 0;
                    HIlq5.wtGiK9b(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 42:
                    z10 = z11 ? 1 : 0;
                    HIlq5.qLLw0g(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 43:
                    z10 = z11 ? 1 : 0;
                    HIlq5.jNLC3lHE(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 44:
                    z10 = z11 ? 1 : 0;
                    HIlq5.mK94T(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 45:
                    z10 = z11 ? 1 : 0;
                    HIlq5.m7KrVcu(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 46:
                    z10 = z11 ? 1 : 0;
                    HIlq5.yiLiUsMh(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 47:
                    z10 = z11 ? 1 : 0;
                    HIlq5.gOqrBax(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, z10);
                    break;
                case 48:
                    int i24 = n92vio.eszJ2B0a[i16];
                    List list = (List) unsafe.getObject(obj, j10);
                    z10 = z11 ? 1 : 0;
                    HIlq5.bzHsCEa(i24, list, mGkQJbs, z10);
                    break;
                case 49:
                    HIlq5.zPJpxWz(n92vio.eszJ2B0a[i16], (List) unsafe.getObject(obj, j10), mGkQJbs, n92vio.sgXstV(i16));
                    z10 = z11 ? 1 : 0;
                    break;
                case 50:
                    n92vio.oyaOvpOs(mGkQJbs, i20, unsafe.getObject(obj, j10), i16);
                    z10 = z11 ? 1 : 0;
                    break;
                case 51:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.jAM6dcNA(i20, oZ7qYn(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 52:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.rtsRj(i20, mK94T(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 53:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.oZ7qYn(i20, f4bPf(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 54:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.c1pvtY(i20, f4bPf(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 55:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.q1ORKN(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 56:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.rJCQt16(i20, f4bPf(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 57:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.zPJpxWz(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 58:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.dUI84(i20, ydGaB1bU(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 59:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        jAM6dcNA(i20, unsafe.getObject(obj, j10), mGkQJbs);
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 60:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.fk0tr(i20, unsafe.getObject(obj, j10), n92vio.sgXstV(i16));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 61:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.d3penA(i20, (QYn9P) unsafe.getObject(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 62:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.oyaOvpOs(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 63:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.mTWLV(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 64:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.n84TFkA9(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 65:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.uTIfLNK0(i20, f4bPf(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 66:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.sMxPLer(i20, fk0tr(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 67:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.bsO5Vo(i20, f4bPf(obj, j10));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                case 68:
                    if (n92vio.ceTXybVl(obj, i20, i16)) {
                        mGkQJbs.egsKh(i20, unsafe.getObject(obj, j10), n92vio.sgXstV(i16));
                    }
                    z10 = z11 ? 1 : 0;
                    break;
                default:
                    z10 = z11 ? 1 : 0;
                    break;
            }
            i16 += 3;
            i17 = i11;
            it2 = it3;
            i14 = 1048575;
            i18 = i10;
            entry = entry;
            i13 = i19;
        }
        Iterator it4 = it2;
        while (entry != null) {
            n92vio.yxejkub.eLbhX59K(mGkQJbs, entry);
            entry = it4.hasNext() ? (Map.Entry) it4.next() : null;
        }
        rtsRj(n92vio.uYRSwDm, obj, mGkQJbs);
    }

    public final int zPJpxWz(int i10, int i11) {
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

    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final Object zza() {
        return this.q1ORKN.aXYSYCVY(this.ivfTYNl);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb A[LOOP:1: B:45:0x00aa->B:50:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.GJMKnq
    public final boolean zze(Object obj) {
        int i10;
        int i11;
        N92vio n92vio;
        Object obj2;
        List list;
        GJMKnq gJMKnqSgXstV;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.zPJpxWz) {
            int i16 = this.rjljd6i[i14];
            int i17 = this.eszJ2B0a[i16];
            int iGA0EO = gA0EO(i16);
            int i18 = this.eszJ2B0a[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i15 = jAM6dcNA.getInt(obj, i19);
                }
                i11 = i15;
                i10 = i19;
            } else {
                i10 = i13;
                i11 = i15;
            }
            if ((268435456 & iGA0EO) != 0) {
                n92vio = this;
                obj2 = obj;
                if (!n92vio.c1pvtY(obj2, i16, i10, i11, i20)) {
                    return false;
                }
            } else {
                n92vio = this;
                obj2 = obj;
            }
            int i21 = (267386880 & iGA0EO) >>> 20;
            if (i21 == 9 || i21 == 17) {
                if (n92vio.c1pvtY(obj2, i16, i10, i11, i20) && !eImdmIyv(obj2, iGA0EO, sgXstV(i16))) {
                    return false;
                }
            } else if (i21 == 27) {
                list = (List) A7mylo.nyeBEo(obj2, iGA0EO & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    gJMKnqSgXstV = sgXstV(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!gJMKnqSgXstV.zze(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (i21 == 60 || i21 == 68) {
                if (ceTXybVl(obj2, i17, i16) && !eImdmIyv(obj2, iGA0EO, sgXstV(i16))) {
                    return false;
                }
            } else if (i21 == 49) {
                list = (List) A7mylo.nyeBEo(obj2, iGA0EO & 1048575);
                if (list.isEmpty()) {
                    gJMKnqSgXstV = sgXstV(i16);
                    while (i12 < list.size()) {
                        if (!gJMKnqSgXstV.zze(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i21 == 50 && !n92vio.mTWLV.ivfTYNl(A7mylo.nyeBEo(obj2, iGA0EO & 1048575)).isEmpty()) {
                n92vio.mTWLV.aXYSYCVY(aNB31q(i16));
                throw null;
            }
            i14++;
            obj = obj2;
            i13 = i10;
            i15 = i11;
        }
        return !this.osx7Pl0E || this.yxejkub.aXYSYCVY(obj).uYRSwDm();
    }
}
