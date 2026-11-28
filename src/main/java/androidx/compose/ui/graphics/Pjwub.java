package androidx.compose.ui.graphics;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Pjwub implements Comparable {
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final short vo5p9AUA = osx7Pl0E(5120);
    public static final short gmzPK = osx7Pl0E(-1025);
    public static final short zYD7SXW6 = osx7Pl0E(31743);
    public static final short xINpNt2d = osx7Pl0E(1024);
    public static final short fdmP9GD = osx7Pl0E(1);
    public static final short vskcqLTQ = osx7Pl0E(32256);
    public static final short pz7TsV = osx7Pl0E(-1024);
    public static final short dNE3s = osx7Pl0E(ShortCompanionObject.MIN_VALUE);
    public static final short i2VlO = osx7Pl0E(31744);
    public static final short zigsCJW = osx7Pl0E(0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static short eszJ2B0a(float f10) {
        int i10;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i11 = iFloatToRawIntBits >>> 31;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = 8388607 & iFloatToRawIntBits;
        int i14 = 31;
        int i15 = 0;
        if (i12 != 255) {
            int i16 = i12 - 112;
            if (i16 >= 31) {
                i14 = 49;
            } else {
                if (i16 > 0) {
                    i15 = i13 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i10 = (((i16 << 10) | i15) + 1) | (i11 << 15);
                    } else {
                        i14 = i16;
                    }
                    return osx7Pl0E((short) i10);
                }
                if (i16 >= -10) {
                    int i17 = (8388608 | i13) >> (1 - i16);
                    if ((i17 & 4096) != 0) {
                        i17 += 8192;
                    }
                    i14 = 0;
                    i15 = i17 >> 13;
                } else {
                    i14 = 0;
                }
            }
        } else if (i13 != 0) {
            i15 = ConstantsKt.MINIMUM_BLOCK_SIZE;
        }
        i10 = (i11 << 15) | (i14 << 10) | i15;
        return osx7Pl0E((short) i10);
    }

    public static short osx7Pl0E(short s10) {
        return s10;
    }
}
