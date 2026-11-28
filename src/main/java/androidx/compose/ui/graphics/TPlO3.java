package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TPlO3 {
    public static final TPlO3 eszJ2B0a = new TPlO3();

    @JvmStatic
    public static final Bitmap aXYSYCVY(int i10, int i11, int i12, boolean z10, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        return Bitmap.createBitmap((DisplayMetrics) null, i10, i11, YcaGN.zDWsfFRp(i12), z10, RNKsLmd.eszJ2B0a(rfq3aa8));
    }

    @JvmStatic
    public static final androidx.compose.ui.graphics.colorspace.RFQ3AA8 eszJ2B0a(Bitmap bitmap) {
        androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8AXYSYCVY;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (rfq3aa8AXYSYCVY = RNKsLmd.aXYSYCVY(colorSpace)) == null) ? androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.sMxPLer() : rfq3aa8AXYSYCVY;
    }
}
