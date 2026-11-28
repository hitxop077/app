package org.jetbrains.compose.resources.vector;

import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.QKCGraM;
import androidx.compose.ui.graphics.RVhqXS;
import androidx.compose.ui.graphics.ZCSXESq;
import fxz8mb.GU39Hcg;
import fxz8mb.LNd998w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final float aXYSYCVY(String str, LNd998w density) {
        Intrinsics.checkNotNullParameter(density, "density");
        if (str == null) {
            return GU39Hcg.qLLw0g(0.0f);
        }
        if (StringsKt.endsWith$default(str, "dp", false, 2, (Object) null)) {
            return GU39Hcg.qLLw0g(Float.parseFloat(StringsKt.removeSuffix(str, (CharSequence) "dp")));
        }
        if (StringsKt.endsWith$default(str, "px", false, 2, (Object) null)) {
            return density.u4hrVG5i(Float.parseFloat(StringsKt.removeSuffix(str, (CharSequence) "px")));
        }
        throw new UnsupportedOperationException("value should ends with dp or px");
    }

    public static final int eLbhX59K(String fillType) {
        Intrinsics.checkNotNullParameter(fillType, "fillType");
        if (Intrinsics.areEqual(fillType, "nonZero")) {
            return QKCGraM.eszJ2B0a.aXYSYCVY();
        }
        if (Intrinsics.areEqual(fillType, "evenOdd")) {
            return QKCGraM.eszJ2B0a.eszJ2B0a();
        }
        throw new UnsupportedOperationException("unknown fillType: " + fillType);
    }

    public static final int eszJ2B0a(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        if (!StringsKt.startsWith$default(color, "#", false, 2, (Object) null)) {
            throw new IllegalArgumentException(("Invalid color value " + color).toString());
        }
        int length = color.length();
        if (length == 4) {
            String strSubstring = color.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int uInt = UStringsKt.toUInt(strSubstring, 16);
            return ((uInt & 15) * 17) | (((uInt >> 8) & 15) * 1114112) | (((uInt >> 4) & 15) * 4352) | SFMiYa.QR_KEY_BLACK;
        }
        if (length == 5) {
            String strSubstring2 = color.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int uInt2 = UStringsKt.toUInt(strSubstring2, 16);
            return ((uInt2 & 15) * 17) | (((uInt2 >> 12) & 15) * 285212672) | (((uInt2 >> 8) & 15) * 1114112) | (((uInt2 >> 4) & 15) * 4352) | SFMiYa.QR_KEY_BLACK;
        }
        if (length == 7) {
            String strSubstring3 = color.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            return UStringsKt.toUInt(strSubstring3, 16) | SFMiYa.QR_KEY_BLACK;
        }
        if (length != 9) {
            return SFMiYa.QR_KEY_BLACK;
        }
        String strSubstring4 = color.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return UStringsKt.toUInt(strSubstring4, 16);
    }

    public static final int ivfTYNl(String strokeJoin) {
        Intrinsics.checkNotNullParameter(strokeJoin, "strokeJoin");
        int iHashCode = strokeJoin.hashCode();
        if (iHashCode != 93630586) {
            if (iHashCode != 103906565) {
                if (iHashCode == 108704142 && strokeJoin.equals("round")) {
                    return ZCSXESq.eszJ2B0a.eLbhX59K();
                }
            } else if (strokeJoin.equals("miter")) {
                return ZCSXESq.eszJ2B0a.aXYSYCVY();
            }
        } else if (strokeJoin.equals("bevel")) {
            return ZCSXESq.eszJ2B0a.eszJ2B0a();
        }
        throw new UnsupportedOperationException("unknown strokeJoin: " + strokeJoin);
    }

    public static final int osx7Pl0E(String tileMode) {
        Intrinsics.checkNotNullParameter(tileMode, "tileMode");
        int iHashCode = tileMode.hashCode();
        if (iHashCode != -1073910849) {
            if (iHashCode != -436781190) {
                if (iHashCode == 94742715 && tileMode.equals("clamp")) {
                    return RVhqXS.eszJ2B0a.eszJ2B0a();
                }
            } else if (tileMode.equals("repeated")) {
                return RVhqXS.eszJ2B0a.zDWsfFRp();
            }
        } else if (tileMode.equals("mirror")) {
            return RVhqXS.eszJ2B0a.eLbhX59K();
        }
        throw new UnsupportedOperationException("unknown tileMode: " + tileMode);
    }

    public static final int zDWsfFRp(String strokeCap) {
        Intrinsics.checkNotNullParameter(strokeCap, "strokeCap");
        int iHashCode = strokeCap.hashCode();
        if (iHashCode != -894674659) {
            if (iHashCode != 3035667) {
                if (iHashCode == 108704142 && strokeCap.equals("round")) {
                    return DVb0tc.eszJ2B0a.aXYSYCVY();
                }
            } else if (strokeCap.equals("butt")) {
                return DVb0tc.eszJ2B0a.eszJ2B0a();
            }
        } else if (strokeCap.equals("square")) {
            return DVb0tc.eszJ2B0a.eLbhX59K();
        }
        throw new UnsupportedOperationException("unknown strokeCap: " + strokeCap);
    }
}
