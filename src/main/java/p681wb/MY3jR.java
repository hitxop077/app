package p681wb;

import kotlin.Unit;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static /* synthetic */ String aXYSYCVY(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        return eszJ2B0a(bArr, i10, i11);
    }

    public static final String eszJ2B0a(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = 2;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (i19 < 0 || i11 > bArr.length || i19 > i11) {
            throw new IndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i19 + " endIndex=" + i11);
        }
        char[] cArr = new char[i11 - i19];
        int i21 = 0;
        while (i19 < i11) {
            byte b10 = bArr[i19];
            if (b10 >= 0) {
                i17 = i21 + 1;
                cArr[i21] = (char) b10;
                i19++;
                while (i19 < i11) {
                    byte b11 = bArr[i19];
                    if (b11 < 0) {
                        break;
                    }
                    i19++;
                    cArr[i17] = (char) b11;
                    i17++;
                }
                Unit unit = Unit.INSTANCE;
            } else {
                if ((b10 >> 5) == -2) {
                    int i22 = i19 + 1;
                    if (i11 <= i22) {
                        i17 = i21 + 1;
                        cArr[i21] = (char) 65533;
                    } else {
                        byte b12 = bArr[i22];
                        if ((b12 & 192) == 128) {
                            int i23 = (b10 << 6) ^ (b12 ^ ByteCompanionObject.MIN_VALUE);
                            if (i23 < 128) {
                                i17 = i21 + 1;
                                cArr[i21] = (char) 65533;
                            } else {
                                i17 = i21 + 1;
                                cArr[i21] = (char) i23;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            i18 = i20;
                        } else {
                            i17 = i21 + 1;
                            cArr[i21] = (char) 65533;
                        }
                        i19 += i18;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    i18 = 1;
                    i19 += i18;
                } else if ((b10 >> 4) == -2) {
                    int i24 = i19 + 2;
                    if (i11 <= i24) {
                        i14 = i21 + 1;
                        cArr[i21] = (char) 65533;
                        Unit unit4 = Unit.INSTANCE;
                        int i25 = i19 + 1;
                        i15 = (i11 <= i25 || (bArr[i25] & 192) != 128) ? 1 : i20;
                    } else {
                        byte b13 = bArr[i19 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i24];
                            if ((b14 & 192) == 128) {
                                int i26 = ((b14 ^ ByteCompanionObject.MIN_VALUE) ^ (b13 << 6)) ^ (b10 << 12);
                                if (i26 < 2048) {
                                    i16 = i21 + 1;
                                    cArr[i21] = (char) 65533;
                                } else if (55296 > i26 || i26 >= 57344) {
                                    char c10 = (char) i26;
                                    i16 = i21 + 1;
                                    cArr[i21] = c10;
                                } else {
                                    i16 = i21 + 1;
                                    cArr[i21] = (char) 65533;
                                }
                                Unit unit5 = Unit.INSTANCE;
                                i14 = i16;
                                i15 = 3;
                            } else {
                                i14 = i21 + 1;
                                cArr[i21] = (char) 65533;
                                Unit unit6 = Unit.INSTANCE;
                                i15 = i20;
                            }
                        } else {
                            i14 = i21 + 1;
                            cArr[i21] = (char) 65533;
                            Unit unit7 = Unit.INSTANCE;
                            i15 = 1;
                        }
                    }
                    i19 += i15;
                    i20 = i20;
                    i21 = i14;
                } else {
                    if ((b10 >> 3) == -2) {
                        int i27 = i19 + 3;
                        if (i11 <= i27) {
                            i12 = i21 + 1;
                            cArr[i21] = 65533;
                            Unit unit8 = Unit.INSTANCE;
                            int i28 = i19 + 1;
                            if (i11 <= i28 || (bArr[i28] & 192) != 128) {
                                i20 = 1;
                            } else {
                                int i29 = i19 + 2;
                                if (i11 <= i29 || (bArr[i29] & 192) != 128) {
                                    i20 = i20;
                                } else {
                                    i20 = i20;
                                    i20 = 3;
                                }
                            }
                        } else {
                            byte b15 = bArr[i19 + 1];
                            if ((b15 & 192) == 128) {
                                byte b16 = bArr[i19 + 2];
                                i20 = i20;
                                if ((b16 & 192) == 128) {
                                    byte b17 = bArr[i27];
                                    if ((b17 & 192) == 128) {
                                        int i30 = (((b17 ^ ByteCompanionObject.MIN_VALUE) ^ (b16 << 6)) ^ (b15 << 12)) ^ (b10 << 18);
                                        if (i30 > 1114111) {
                                            i12 = i21 + 1;
                                            cArr[i21] = 65533;
                                        } else {
                                            if ((55296 > i30 || i30 >= 57344) && i30 >= 65536) {
                                                if (i30 != 65533) {
                                                    cArr[i21] = (char) ((i30 >>> 10) + 55232);
                                                    i13 = i21 + 2;
                                                    cArr[i21 + 1] = (char) ((i30 & 1023) + 56320);
                                                } else {
                                                    cArr[i21] = 65533;
                                                    i13 = i21 + 1;
                                                }
                                                Unit unit9 = Unit.INSTANCE;
                                                i12 = i13;
                                            } else {
                                                i12 = i21 + 1;
                                                cArr[i21] = 65533;
                                            }
                                            i20 = 4;
                                        }
                                        Unit unit10 = Unit.INSTANCE;
                                        i20 = 4;
                                    } else {
                                        i12 = i21 + 1;
                                        cArr[i21] = 65533;
                                        Unit unit11 = Unit.INSTANCE;
                                        i20 = 3;
                                    }
                                } else {
                                    i12 = i21 + 1;
                                    cArr[i21] = 65533;
                                    Unit unit12 = Unit.INSTANCE;
                                    i20 = i20;
                                }
                            } else {
                                i12 = i21 + 1;
                                cArr[i21] = 65533;
                                Unit unit13 = Unit.INSTANCE;
                                i20 = 1;
                            }
                        }
                        i19 += i20;
                    } else {
                        i20 = i20;
                        i12 = i21 + 1;
                        cArr[i21] = 65533;
                        i19++;
                    }
                    i21 = i12;
                }
                i20 = i20;
            }
            i20 = i20;
            i21 = i17;
            i20 = i20;
        }
        return StringsKt.concatToString(cArr, 0, i21);
    }
}
