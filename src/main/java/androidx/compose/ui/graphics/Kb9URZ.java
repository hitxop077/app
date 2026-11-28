package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kb9URZ {
    public static final Kb9URZ eszJ2B0a = new Kb9URZ();

    public static final double dUI84(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    @JvmStatic
    public static final ColorSpace ivfTYNl(androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        ColorSpace.Rgb.TransferParameters transferParametersEszJ2B0a;
        ColorSpace.Rgb rgbEszJ2B0a;
        androidx.compose.ui.graphics.colorspace.W7Cnq5 w7Cnq5 = androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a;
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.sMxPLer())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.ivfTYNl())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.osx7Pl0E())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.dUI84())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.oZ7qYn())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.rjljd6i())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.zPJpxWz())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.qLLw0g())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.uTIfLNK0())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.uYRSwDm())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.yxejkub())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.mTWLV())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.rJCQt16())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.jAM6dcNA())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.n84TFkA9())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (Intrinsics.areEqual(rfq3aa8, w7Cnq5.bsO5Vo())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(rfq3aa8 instanceof androidx.compose.ui.graphics.colorspace.H8UuVVi)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        androidx.compose.ui.graphics.colorspace.H8UuVVi h8UuVVi = (androidx.compose.ui.graphics.colorspace.H8UuVVi) rfq3aa8;
        float[] fArrELbhX59K = h8UuVVi.ydGaB1bU().eLbhX59K();
        androidx.compose.ui.graphics.colorspace.LksRT6 lksRT6MyMyVU = h8UuVVi.myMyVU();
        if (lksRT6MyMyVU != null) {
            S9Hj6Bxi.eszJ2B0a();
            transferParametersEszJ2B0a = LV4CzgpJ.eszJ2B0a(lksRT6MyMyVU.eszJ2B0a(), lksRT6MyMyVU.aXYSYCVY(), lksRT6MyMyVU.eLbhX59K(), lksRT6MyMyVU.zDWsfFRp(), lksRT6MyMyVU.ivfTYNl(), lksRT6MyMyVU.osx7Pl0E(), lksRT6MyMyVU.dUI84());
        } else {
            transferParametersEszJ2B0a = null;
        }
        if (transferParametersEszJ2B0a != null) {
            KeEzd6Yp.eszJ2B0a();
            rgbEszJ2B0a = GAJbYy.eszJ2B0a(rfq3aa8.osx7Pl0E(), h8UuVVi.f4bPf(), fArrELbhX59K, transferParametersEszJ2B0a);
        } else {
            KeEzd6Yp.eszJ2B0a();
            String strOsx7Pl0E = rfq3aa8.osx7Pl0E();
            float[] fArrF4bPf = h8UuVVi.f4bPf();
            final Function1 function1EgsKh = h8UuVVi.egsKh();
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.TEyEX
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d10) {
                    return Kb9URZ.osx7Pl0E(function1EgsKh, d10);
                }
            };
            final Function1 function1JdF33N = h8UuVVi.jdF33N();
            rgbEszJ2B0a = PxxW8Q1.eszJ2B0a(strOsx7Pl0E, fArrF4bPf, fArrELbhX59K, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.IWF8xU2q
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d10) {
                    return Kb9URZ.dUI84(function1JdF33N, d10);
                }
            }, rfq3aa8.zDWsfFRp(0), rfq3aa8.eLbhX59K(0));
        }
        return GJpNs6.eszJ2B0a(rgbEszJ2B0a);
    }

    @JvmStatic
    public static final androidx.compose.ui.graphics.colorspace.RFQ3AA8 oZ7qYn(final ColorSpace colorSpace) {
        int id2 = colorSpace.getId();
        if (id2 == ColorSpace.Named.SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.sMxPLer();
        }
        if (id2 == ColorSpace.Named.ACES.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.ivfTYNl();
        }
        if (id2 == ColorSpace.Named.ACESCG.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.osx7Pl0E();
        }
        if (id2 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.dUI84();
        }
        if (id2 == ColorSpace.Named.BT2020.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.oZ7qYn();
        }
        if (id2 == ColorSpace.Named.BT709.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.rjljd6i();
        }
        if (id2 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.zPJpxWz();
        }
        if (id2 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.qLLw0g();
        }
        if (id2 == ColorSpace.Named.DCI_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.uTIfLNK0();
        }
        if (id2 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.uYRSwDm();
        }
        if (id2 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.yxejkub();
        }
        if (id2 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.mTWLV();
        }
        if (id2 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.rJCQt16();
        }
        if (id2 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.jAM6dcNA();
        }
        if (id2 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.n84TFkA9();
        }
        if (id2 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.bsO5Vo();
        }
        if (!CadWAic.eszJ2B0a(colorSpace)) {
            return androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.sMxPLer();
        }
        ColorSpace.Rgb.TransferParameters transferParameters = MkXy0K3.eszJ2B0a(colorSpace).getTransferParameters();
        return new androidx.compose.ui.graphics.colorspace.H8UuVVi(MkXy0K3.eszJ2B0a(colorSpace).getName(), MkXy0K3.eszJ2B0a(colorSpace).getPrimaries(), MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint().length == 3 ? new androidx.compose.ui.graphics.colorspace.RkdvoZ(MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint()[0], MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint()[1], MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint()[2]) : new androidx.compose.ui.graphics.colorspace.RkdvoZ(MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint()[0], MkXy0K3.eszJ2B0a(colorSpace).getWhitePoint()[1]), MkXy0K3.eszJ2B0a(colorSpace).getTransform(), new androidx.compose.ui.graphics.colorspace.JQAVH() { // from class: androidx.compose.ui.graphics.Ncz6mJ
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return Kb9URZ.rjljd6i(colorSpace, d10);
            }
        }, new androidx.compose.ui.graphics.colorspace.JQAVH() { // from class: androidx.compose.ui.graphics.CkUmZ9
            @Override // androidx.compose.ui.graphics.colorspace.JQAVH
            public final double eszJ2B0a(double d10) {
                return Kb9URZ.zPJpxWz(colorSpace, d10);
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), transferParameters != null ? new androidx.compose.ui.graphics.colorspace.LksRT6(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, MkXy0K3.eszJ2B0a(colorSpace).getId());
    }

    public static final double osx7Pl0E(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    public static final double rjljd6i(ColorSpace colorSpace, double d10) {
        return MkXy0K3.eszJ2B0a(colorSpace).getOetf().applyAsDouble(d10);
    }

    public static final double zPJpxWz(ColorSpace colorSpace, double d10) {
        return MkXy0K3.eszJ2B0a(colorSpace).getEotf().applyAsDouble(d10);
    }
}
