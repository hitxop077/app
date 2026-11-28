package androidx.compose.ui.graphics;

import kotlin.ULong;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class IvVqPzQ {
    public static final long aXYSYCVY(int i10) {
        return ANa7XE.zPJpxWz(ULong.m603constructorimpl(ULong.m603constructorimpl(i10) << 32));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    public static final long dUI84(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iFloatToRawIntBits2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        if (rfq3aa8.dUI84()) {
            return ANa7XE.zPJpxWz(ULong.m603constructorimpl(ULong.m603constructorimpl((((((int) ((f13 * 255.0f) + 0.5f)) << 24) | (((int) ((f10 * 255.0f) + 0.5f)) << 16)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f12) + 0.5f))) << 32));
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f10);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        int i30 = 49;
        int i31 = ConstantsKt.MINIMUM_BLOCK_SIZE;
        int i32 = 0;
        if (i28 == 255) {
            i11 = i29 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i28 - 112;
            if (i10 >= 31) {
                i10 = 49;
                i11 = 0;
            } else {
                if (i10 > 0) {
                    int i33 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i12 = (((i10 << 10) | i33) + 1) | (i27 << 15);
                    } else {
                        i11 = i33;
                    }
                    short s10 = (short) i12;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f11);
                    i13 = iFloatToRawIntBits >>> 31;
                    i14 = (iFloatToRawIntBits >>> 23) & 255;
                    i15 = iFloatToRawIntBits & 8388607;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i16 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i16 = 49;
                            i18 = 0;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                }
                                short s11 = (short) i19;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                                i21 = iFloatToRawIntBits2 >>> 31;
                                i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i23 = 8388607 & iFloatToRawIntBits2;
                                if (i22 == 255) {
                                    i24 = i22 - 112;
                                    if (i24 < 31) {
                                        if (i24 <= 0) {
                                            i32 = i23 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                            } else {
                                                i30 = i24;
                                            }
                                        } else if (i24 >= -10) {
                                            i26 = (i23 | 8388608) >> (1 - i24);
                                            if ((i26 & 4096) != 0) {
                                                i26 += 8192;
                                            }
                                            i30 = 0;
                                            i32 = i26 >> 13;
                                        } else {
                                            i30 = 0;
                                        }
                                    }
                                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                                }
                                if (i23 == 0) {
                                    i31 = 0;
                                }
                                i32 = i31;
                                i30 = 31;
                                i25 = (i21 << 15) | (i30 << 10) | i32;
                                return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                                i16 = 0;
                            } else {
                                i18 = 0;
                                i16 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i16 << 10);
                    short s12 = (short) i19;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i24 = i22 - 112;
                        if (i24 < 31) {
                            if (i24 <= 0) {
                                i32 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                } else {
                                    i30 = i24;
                                }
                            } else if (i24 >= -10) {
                                i26 = (i23 | 8388608) >> (1 - i24);
                                if ((i26 & 4096) != 0) {
                                    i26 += 8192;
                                }
                                i30 = 0;
                                i32 = i26 >> 13;
                            } else {
                                i30 = 0;
                            }
                        }
                        return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s10) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                    }
                    if (i23 == 0) {
                        i31 = 0;
                    }
                    i32 = i31;
                    i30 = 31;
                    i25 = (i21 << 15) | (i30 << 10) | i32;
                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s10) & 65535) << 48) | ((((long) s12) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                }
                if (i10 >= -10) {
                    int i34 = (i29 | 8388608) >> (1 - i10);
                    if ((i34 & 4096) != 0) {
                        i34 += 8192;
                    }
                    i11 = i34 >> 13;
                    i10 = 0;
                } else {
                    i11 = 0;
                    i10 = 0;
                }
            }
        }
        i12 = i11 | (i27 << 15) | (i10 << 10);
        short s13 = (short) i12;
        iFloatToRawIntBits = Float.floatToRawIntBits(f11);
        i13 = iFloatToRawIntBits >>> 31;
        i14 = (iFloatToRawIntBits >>> 23) & 255;
        i15 = iFloatToRawIntBits & 8388607;
        if (i14 == 255) {
            if (i15 != 0) {
                i18 = 512;
            } else {
                i18 = 0;
            }
            i16 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i16 = 49;
                i18 = 0;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                    }
                    short s14 = (short) i19;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i24 = i22 - 112;
                        if (i24 < 31) {
                            if (i24 <= 0) {
                                i32 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                                } else {
                                    i30 = i24;
                                }
                            } else if (i24 >= -10) {
                                i26 = (i23 | 8388608) >> (1 - i24);
                                if ((i26 & 4096) != 0) {
                                    i26 += 8192;
                                }
                                i30 = 0;
                                i32 = i26 >> 13;
                            } else {
                                i30 = 0;
                            }
                        }
                        return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s13) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                    }
                    if (i23 == 0) {
                        i31 = 0;
                    }
                    i32 = i31;
                    i30 = 31;
                    i25 = (i21 << 15) | (i30 << 10) | i32;
                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s13) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i18 = i20 >> 13;
                    i16 = 0;
                } else {
                    i18 = 0;
                    i16 = 0;
                }
            }
        }
        i19 = i18 | (i13 << 15) | (i16 << 10);
        short s15 = (short) i19;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f12);
        i21 = iFloatToRawIntBits2 >>> 31;
        i22 = (iFloatToRawIntBits2 >>> 23) & 255;
        i23 = 8388607 & iFloatToRawIntBits2;
        if (i22 == 255) {
            i24 = i22 - 112;
            if (i24 < 31) {
                if (i24 <= 0) {
                    i32 = i23 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i25 = (((i24 << 10) | i32) + 1) | (i21 << 15);
                    } else {
                        i30 = i24;
                    }
                } else if (i24 >= -10) {
                    i26 = (i23 | 8388608) >> (1 - i24);
                    if ((i26 & 4096) != 0) {
                        i26 += 8192;
                    }
                    i30 = 0;
                    i32 = i26 >> 13;
                } else {
                    i30 = 0;
                }
            }
            return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s13) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
        }
        if (i23 == 0) {
            i31 = 0;
        }
        i32 = i31;
        i30 = 31;
        i25 = (i21 << 15) | (i30 << 10) | i32;
        return ANa7XE.zPJpxWz(ULong.m603constructorimpl(((((long) ((short) i25)) & 65535) << 16) | ((((long) s13) & 65535) << 48) | ((((long) s15) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) rfq3aa8.aXYSYCVY()) & 63)));
    }

    public static final long eLbhX59K(int i10, int i11, int i12, int i13) {
        return aXYSYCVY(((i10 & 255) << 16) | ((i13 & 255) << 24) | ((i11 & 255) << 8) | (i12 & 255));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0144  */
    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:110:0x016f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0185  */
    /* JADX WARN: Code duplicated, block: B:120:0x018a  */
    /* JADX WARN: Code duplicated, block: B:122:0x018e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0196  */
    /* JADX WARN: Code duplicated, block: B:127:0x019f  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0123  */
    /* JADX WARN: Code duplicated, block: B:89:0x0126  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    public static final long eszJ2B0a(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        int i10;
        int i11;
        int i12;
        float fZDWsfFRp;
        float fELbhX59K;
        int iFloatToRawIntBits;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float fZDWsfFRp2;
        float fELbhX59K2;
        int iFloatToRawIntBits2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        float f14;
        if (rfq3aa8.dUI84()) {
            float f15 = f13 < 0.0f ? 0.0f : f13;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            int i29 = ((int) ((f15 * 255.0f) + 0.5f)) << 24;
            float f16 = f10 < 0.0f ? 0.0f : f10;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            int i30 = i29 | (((int) ((f16 * 255.0f) + 0.5f)) << 16);
            float f17 = f11 < 0.0f ? 0.0f : f11;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            int i31 = i30 | (((int) ((f17 * 255.0f) + 0.5f)) << 8);
            f14 = f12 >= 0.0f ? f12 : 0.0f;
            return ANa7XE.zPJpxWz(ULong.m603constructorimpl(ULong.m603constructorimpl(i31 | ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 255.0f) + 0.5f))) << 32));
        }
        int i32 = 0;
        if (!(rfq3aa8.eszJ2B0a() == 3)) {
            LoLNhIF.eszJ2B0a("Color only works with ColorSpaces with 3 components");
        }
        int iAXYSYCVY = rfq3aa8.aXYSYCVY();
        if (!(iAXYSYCVY != -1)) {
            LoLNhIF.eszJ2B0a("Unknown color space, please use a color space in ColorSpaces");
        }
        float fZDWsfFRp3 = rfq3aa8.zDWsfFRp(0);
        float fELbhX59K3 = rfq3aa8.eLbhX59K(0);
        if (f10 >= fZDWsfFRp3) {
            fZDWsfFRp3 = f10;
        }
        if (fZDWsfFRp3 <= fELbhX59K3) {
            fELbhX59K3 = fZDWsfFRp3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fELbhX59K3);
        int i33 = iFloatToRawIntBits3 >>> 31;
        int i34 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i35 = iFloatToRawIntBits3 & 8388607;
        if (i34 == 255) {
            i11 = i35 != 0 ? 512 : 0;
            i10 = 31;
        } else {
            i10 = i34 - 112;
            if (i10 >= 31) {
                i11 = 0;
                i10 = 49;
            } else {
                if (i10 > 0) {
                    int i36 = i35 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i12 = (((i10 << 10) | i36) + 1) | (i33 << 15);
                    } else {
                        i11 = i36;
                    }
                    short s10 = (short) i12;
                    fZDWsfFRp = rfq3aa8.zDWsfFRp(1);
                    fELbhX59K = rfq3aa8.eLbhX59K(1);
                    if (f11 >= fZDWsfFRp) {
                        fZDWsfFRp = f11;
                    }
                    if (fZDWsfFRp <= fELbhX59K) {
                        fELbhX59K = fZDWsfFRp;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fELbhX59K);
                    i13 = iFloatToRawIntBits >>> 31;
                    i14 = (iFloatToRawIntBits >>> 23) & 255;
                    i15 = iFloatToRawIntBits & 8388607;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i18 = 512;
                        } else {
                            i18 = 0;
                        }
                        i16 = 31;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i18 = 0;
                            i16 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i18 = i17;
                                }
                                short s11 = (short) i19;
                                fZDWsfFRp2 = rfq3aa8.zDWsfFRp(2);
                                fELbhX59K2 = rfq3aa8.eLbhX59K(2);
                                if (f12 >= fZDWsfFRp2) {
                                    fZDWsfFRp2 = f12;
                                }
                                if (fZDWsfFRp2 <= fELbhX59K2) {
                                    fELbhX59K2 = fZDWsfFRp2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fELbhX59K2);
                                i21 = iFloatToRawIntBits2 >>> 31;
                                i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i23 = 8388607 & iFloatToRawIntBits2;
                                if (i22 == 255) {
                                    i26 = i23 != 0 ? 512 : 0;
                                    i32 = 31;
                                } else {
                                    i24 = i22 - 112;
                                    if (i24 >= 31) {
                                        i26 = 0;
                                        i32 = 49;
                                    } else {
                                        if (i24 <= 0) {
                                            i25 = i23 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i27 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                            } else {
                                                i26 = i25;
                                                i32 = i24;
                                            }
                                            short s12 = (short) i27;
                                            f14 = f13 >= 0.0f ? f13 : 0.0f;
                                            return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((65535 & ((long) s12)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                                        }
                                        if (i24 >= -10) {
                                            i28 = (i23 | 8388608) >> (1 - i24);
                                            if ((i28 & 4096) != 0) {
                                                i28 += 8192;
                                            }
                                            i26 = i28 >> 13;
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                }
                                i27 = i26 | (i21 << 15) | (i32 << 10);
                                short s13 = (short) i27;
                                if (f13 >= 0.0f) {
                                }
                                return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s10) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((65535 & ((long) s13)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i16 >= -10) {
                                i20 = (i15 | 8388608) >> (1 - i16);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i18 = i20 >> 13;
                                i16 = 0;
                            } else {
                                i18 = 0;
                                i16 = 0;
                            }
                        }
                    }
                    i19 = i18 | (i13 << 15) | (i16 << 10);
                    short s14 = (short) i19;
                    fZDWsfFRp2 = rfq3aa8.zDWsfFRp(2);
                    fELbhX59K2 = rfq3aa8.eLbhX59K(2);
                    if (f12 >= fZDWsfFRp2) {
                        fZDWsfFRp2 = f12;
                    }
                    if (fZDWsfFRp2 <= fELbhX59K2) {
                        fELbhX59K2 = fZDWsfFRp2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fELbhX59K2);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i26 = i23 != 0 ? 512 : 0;
                        i32 = 31;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i26 = 0;
                            i32 = 49;
                        } else {
                            if (i24 <= 0) {
                                i25 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i27 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                } else {
                                    i26 = i25;
                                    i32 = i24;
                                }
                                short s15 = (short) i27;
                                if (f13 >= 0.0f) {
                                }
                                return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s10) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((65535 & ((long) s15)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i24 >= -10) {
                                i28 = (i23 | 8388608) >> (1 - i24);
                                if ((i28 & 4096) != 0) {
                                    i28 += 8192;
                                }
                                i26 = i28 >> 13;
                            } else {
                                i26 = 0;
                            }
                        }
                    }
                    i27 = i26 | (i21 << 15) | (i32 << 10);
                    short s16 = (short) i27;
                    if (f13 >= 0.0f) {
                    }
                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s10) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((65535 & ((long) s16)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i10 >= -10) {
                    int i37 = (i35 | 8388608) >> (1 - i10);
                    if ((i37 & 4096) != 0) {
                        i37 += 8192;
                    }
                    i11 = i37 >> 13;
                    i10 = 0;
                } else {
                    i11 = 0;
                    i10 = 0;
                }
            }
        }
        i12 = i11 | (i33 << 15) | (i10 << 10);
        short s17 = (short) i12;
        fZDWsfFRp = rfq3aa8.zDWsfFRp(1);
        fELbhX59K = rfq3aa8.eLbhX59K(1);
        if (f11 >= fZDWsfFRp) {
            fZDWsfFRp = f11;
        }
        if (fZDWsfFRp <= fELbhX59K) {
            fELbhX59K = fZDWsfFRp;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fELbhX59K);
        i13 = iFloatToRawIntBits >>> 31;
        i14 = (iFloatToRawIntBits >>> 23) & 255;
        i15 = iFloatToRawIntBits & 8388607;
        if (i14 == 255) {
            if (i15 != 0) {
                i18 = 512;
            } else {
                i18 = 0;
            }
            i16 = 31;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i18 = 0;
                i16 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i19 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i18 = i17;
                    }
                    short s18 = (short) i19;
                    fZDWsfFRp2 = rfq3aa8.zDWsfFRp(2);
                    fELbhX59K2 = rfq3aa8.eLbhX59K(2);
                    if (f12 >= fZDWsfFRp2) {
                        fZDWsfFRp2 = f12;
                    }
                    if (fZDWsfFRp2 <= fELbhX59K2) {
                        fELbhX59K2 = fZDWsfFRp2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fELbhX59K2);
                    i21 = iFloatToRawIntBits2 >>> 31;
                    i22 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i23 = 8388607 & iFloatToRawIntBits2;
                    if (i22 == 255) {
                        i26 = i23 != 0 ? 512 : 0;
                        i32 = 31;
                    } else {
                        i24 = i22 - 112;
                        if (i24 >= 31) {
                            i26 = 0;
                            i32 = 49;
                        } else {
                            if (i24 <= 0) {
                                i25 = i23 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i27 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                                } else {
                                    i26 = i25;
                                    i32 = i24;
                                }
                                short s19 = (short) i27;
                                if (f13 >= 0.0f) {
                                }
                                return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s17) & 65535) << 48) | ((((long) s18) & 65535) << 32) | ((65535 & ((long) s19)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                            }
                            if (i24 >= -10) {
                                i28 = (i23 | 8388608) >> (1 - i24);
                                if ((i28 & 4096) != 0) {
                                    i28 += 8192;
                                }
                                i26 = i28 >> 13;
                            } else {
                                i26 = 0;
                            }
                        }
                    }
                    i27 = i26 | (i21 << 15) | (i32 << 10);
                    short s110 = (short) i27;
                    if (f13 >= 0.0f) {
                    }
                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s17) & 65535) << 48) | ((((long) s18) & 65535) << 32) | ((65535 & ((long) s110)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i16 >= -10) {
                    i20 = (i15 | 8388608) >> (1 - i16);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i18 = i20 >> 13;
                    i16 = 0;
                } else {
                    i18 = 0;
                    i16 = 0;
                }
            }
        }
        i19 = i18 | (i13 << 15) | (i16 << 10);
        short s111 = (short) i19;
        fZDWsfFRp2 = rfq3aa8.zDWsfFRp(2);
        fELbhX59K2 = rfq3aa8.eLbhX59K(2);
        if (f12 >= fZDWsfFRp2) {
            fZDWsfFRp2 = f12;
        }
        if (fZDWsfFRp2 <= fELbhX59K2) {
            fELbhX59K2 = fZDWsfFRp2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fELbhX59K2);
        i21 = iFloatToRawIntBits2 >>> 31;
        i22 = (iFloatToRawIntBits2 >>> 23) & 255;
        i23 = 8388607 & iFloatToRawIntBits2;
        if (i22 == 255) {
            i26 = i23 != 0 ? 512 : 0;
            i32 = 31;
        } else {
            i24 = i22 - 112;
            if (i24 >= 31) {
                i26 = 0;
                i32 = 49;
            } else {
                if (i24 <= 0) {
                    i25 = i23 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i27 = (((i24 << 10) | i25) + 1) | (i21 << 15);
                    } else {
                        i26 = i25;
                        i32 = i24;
                    }
                    short s112 = (short) i27;
                    if (f13 >= 0.0f) {
                    }
                    return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s17) & 65535) << 48) | ((((long) s111) & 65535) << 32) | ((65535 & ((long) s112)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
                }
                if (i24 >= -10) {
                    i28 = (i23 | 8388608) >> (1 - i24);
                    if ((i28 & 4096) != 0) {
                        i28 += 8192;
                    }
                    i26 = i28 >> 13;
                } else {
                    i26 = 0;
                }
            }
        }
        i27 = i26 | (i21 << 15) | (i32 << 10);
        short s113 = (short) i27;
        if (f13 >= 0.0f) {
        }
        return ANa7XE.zPJpxWz(ULong.m603constructorimpl((((long) iAXYSYCVY) & 63) | ((((long) s17) & 65535) << 48) | ((((long) s111) & 65535) << 32) | ((65535 & ((long) s113)) << 16) | ((((long) ((int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6)));
    }

    public static /* synthetic */ long ivfTYNl(float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f13 = 1.0f;
        }
        if ((i10 & 16) != 0) {
            rfq3aa8 = androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.sMxPLer();
        }
        return eszJ2B0a(f10, f11, f12, f13, rfq3aa8);
    }

    public static final long oZ7qYn(long j10, long j11) {
        long jQLLw0g = ANa7XE.qLLw0g(j10, ANa7XE.jAM6dcNA(j11));
        float fMTWLV = ANa7XE.mTWLV(j11);
        float fMTWLV2 = ANa7XE.mTWLV(jQLLw0g);
        float f10 = 1.0f - fMTWLV2;
        float f11 = (fMTWLV * f10) + fMTWLV2;
        return dUI84(f11 == 0.0f ? 0.0f : ((ANa7XE.oyaOvpOs(jQLLw0g) * fMTWLV2) + ((ANa7XE.oyaOvpOs(j11) * fMTWLV) * f10)) / f11, f11 == 0.0f ? 0.0f : ((ANa7XE.rtsRj(jQLLw0g) * fMTWLV2) + ((ANa7XE.rtsRj(j11) * fMTWLV) * f10)) / f11, f11 != 0.0f ? ((ANa7XE.rJCQt16(jQLLw0g) * fMTWLV2) + ((ANa7XE.rJCQt16(j11) * fMTWLV) * f10)) / f11 : 0.0f, f11, ANa7XE.jAM6dcNA(j11));
    }

    public static /* synthetic */ long osx7Pl0E(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 255;
        }
        return eLbhX59K(i10, i11, i12, i13);
    }

    public static final int qLLw0g(long j10) {
        return (int) ULong.m603constructorimpl(ANa7XE.qLLw0g(j10, androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.sMxPLer()) >>> 32);
    }

    public static final long rjljd6i(long j10, long j11, float f10) {
        androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8OyaOvpOs = androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.oyaOvpOs();
        long jQLLw0g = ANa7XE.qLLw0g(j10, rfq3aa8OyaOvpOs);
        long jQLLw0g2 = ANa7XE.qLLw0g(j11, rfq3aa8OyaOvpOs);
        float fMTWLV = ANa7XE.mTWLV(jQLLw0g);
        float fOyaOvpOs = ANa7XE.oyaOvpOs(jQLLw0g);
        float fRtsRj = ANa7XE.rtsRj(jQLLw0g);
        float fRJCQt16 = ANa7XE.rJCQt16(jQLLw0g);
        float fMTWLV2 = ANa7XE.mTWLV(jQLLw0g2);
        float fOyaOvpOs2 = ANa7XE.oyaOvpOs(jQLLw0g2);
        float fRtsRj2 = ANa7XE.rtsRj(jQLLw0g2);
        float fRJCQt17 = ANa7XE.rJCQt16(jQLLw0g2);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return ANa7XE.qLLw0g(dUI84(bz1me5.AAnYcst.aXYSYCVY(fOyaOvpOs, fOyaOvpOs2, f10), bz1me5.AAnYcst.aXYSYCVY(fRtsRj, fRtsRj2, f10), bz1me5.AAnYcst.aXYSYCVY(fRJCQt16, fRJCQt17, f10), bz1me5.AAnYcst.aXYSYCVY(fMTWLV, fMTWLV2, f10), rfq3aa8OyaOvpOs), ANa7XE.jAM6dcNA(j11));
    }

    public static final long zDWsfFRp(long j10) {
        return ANa7XE.zPJpxWz(ULong.m603constructorimpl(j10 << 32));
    }

    public static final float zPJpxWz(long j10) {
        androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8JAM6dcNA = ANa7XE.jAM6dcNA(j10);
        if (!androidx.compose.ui.graphics.colorspace.AAnYcst.ivfTYNl(rfq3aa8JAM6dcNA.ivfTYNl(), androidx.compose.ui.graphics.colorspace.AAnYcst.eszJ2B0a.aXYSYCVY())) {
            LoLNhIF.eszJ2B0a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) androidx.compose.ui.graphics.colorspace.AAnYcst.oZ7qYn(rfq3aa8JAM6dcNA.ivfTYNl())));
        }
        Intrinsics.checkNotNull(rfq3aa8JAM6dcNA, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        androidx.compose.ui.graphics.colorspace.JQAVH jqavhGA0EO = ((androidx.compose.ui.graphics.colorspace.H8UuVVi) rfq3aa8JAM6dcNA).gA0EO();
        float fEszJ2B0a = (float) ((jqavhGA0EO.eszJ2B0a(ANa7XE.oyaOvpOs(j10)) * 0.2126d) + (jqavhGA0EO.eszJ2B0a(ANa7XE.rtsRj(j10)) * 0.7152d) + (jqavhGA0EO.eszJ2B0a(ANa7XE.rJCQt16(j10)) * 0.0722d));
        if (fEszJ2B0a < 0.0f) {
            fEszJ2B0a = 0.0f;
        }
        if (fEszJ2B0a > 1.0f) {
            return 1.0f;
        }
        return fEszJ2B0a;
    }
}
