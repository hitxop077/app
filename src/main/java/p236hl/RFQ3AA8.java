package p236hl;

import android.graphics.Typeface;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.drawscope.W7Cnq5;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.Lx1jI;
import androidx.compose.ui.text.style.MY3jR;
import androidx.compose.ui.text.style.U080F;
import app.rive.runtime.kotlin.fonts.SystemFontsParser;
import fxz8mb.Jg4Z0Io9;
import fxz8mb.XR9Xco;
import java.io.File;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import yerx2.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RFQ3AA8 {
    public static final EY5bX aXYSYCVY(StrikethroughSpan strikethroughSpan) {
        Intrinsics.checkNotNullParameter(strikethroughSpan, "<this>");
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, Lx1jI.aXYSYCVY.aXYSYCVY(), (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 61439, (DefaultConstructorMarker) null);
    }

    public static final EY5bX dUI84(UnderlineSpan underlineSpan) {
        Intrinsics.checkNotNullParameter(underlineSpan, "<this>");
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, Lx1jI.aXYSYCVY.zDWsfFRp(), (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 61439, (DefaultConstructorMarker) null);
    }

    public static final EY5bX eLbhX59K(StyleSpan styleSpan) {
        Intrinsics.checkNotNullParameter(styleSpan, "<this>");
        int style = styleSpan.getStyle();
        if (style == 1) {
            return new EY5bX(0L, 0L, ZKBAd.vo5p9AUA.aXYSYCVY(), (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65531, (DefaultConstructorMarker) null);
        }
        if (style == 2) {
            return new EY5bX(0L, 0L, (ZKBAd) null, IMpOqqn.eLbhX59K(IMpOqqn.aXYSYCVY.eszJ2B0a()), (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65527, (DefaultConstructorMarker) null);
        }
        if (style != 3) {
            return null;
        }
        return new EY5bX(0L, 0L, ZKBAd.vo5p9AUA.aXYSYCVY(), IMpOqqn.eLbhX59K(IMpOqqn.aXYSYCVY.eszJ2B0a()), (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65523, (DefaultConstructorMarker) null);
    }

    public static final EY5bX eszJ2B0a(ForegroundColorSpan foregroundColorSpan) {
        Intrinsics.checkNotNullParameter(foregroundColorSpan, "<this>");
        return new EY5bX(IvVqPzQ.aXYSYCVY(foregroundColorSpan.getForegroundColor()), 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65534, (DefaultConstructorMarker) null);
    }

    public static final EY5bX ivfTYNl(SuperscriptSpan superscriptSpan) {
        Intrinsics.checkNotNullParameter(superscriptSpan, "<this>");
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, MY3jR.zDWsfFRp(MY3jR.aXYSYCVY.eLbhX59K()), (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65279, (DefaultConstructorMarker) null);
    }

    public static final EY5bX oZ7qYn(RelativeSizeSpan spanStyle, long j10) {
        Intrinsics.checkNotNullParameter(spanStyle, "$this$spanStyle");
        return new EY5bX(0L, XR9Xco.oZ7qYn(Jg4Z0Io9.oZ7qYn(j10) * spanStyle.getSizeChange()), (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65533, (DefaultConstructorMarker) null);
    }

    public static final EY5bX osx7Pl0E(TypefaceSpan typefaceSpan) {
        Intrinsics.checkNotNullParameter(typefaceSpan, "<this>");
        String text$default = FilesKt.readText$default(new File(SystemFontsParser.FONTS_XML_PATH), null, 1, null);
        if (!StringsKt.contains$default((CharSequence) text$default, (CharSequence) ("<family name=\"" + typefaceSpan.getFamily()), false, 2, (Object) null)) {
            return null;
        }
        Typeface typefaceCreateFromFile = Typeface.createFromFile("/system/fonts/" + StringsKt.substringBefore$default(StringsKt.substringAfter$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(text$default, "<family name=\"" + typefaceSpan.getFamily(), (String) null, 2, (Object) null), "</family>", (String) null, 2, (Object) null), "<font weight=\"400\" style=\"normal\">", (String) null, 2, (Object) null), "</font>", (String) null, 2, (Object) null));
        Intrinsics.checkNotNullExpressionValue(typefaceCreateFromFile, "createFromFile(...)");
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, androidx.compose.ui.text.font.W7Cnq5.eszJ2B0a(typefaceCreateFromFile), (String) null, 0L, (MY3jR) null, (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65503, (DefaultConstructorMarker) null);
    }

    public static final EY5bX zDWsfFRp(SubscriptSpan subscriptSpan) {
        Intrinsics.checkNotNullParameter(subscriptSpan, "<this>");
        return new EY5bX(0L, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, MY3jR.zDWsfFRp(MY3jR.aXYSYCVY.aXYSYCVY()), (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65279, (DefaultConstructorMarker) null);
    }
}
