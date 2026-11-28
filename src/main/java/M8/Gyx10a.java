package M8;

import android.graphics.Typeface;
import android.text.style.TypefaceSpan;
import app.rive.runtime.kotlin.fonts.SystemFontsParser;
import java.io.File;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Gyx10a {
    public static final androidx.compose.ui.text.EY5bX eszJ2B0a(TypefaceSpan typefaceSpan) {
        Intrinsics.checkNotNullParameter(typefaceSpan, "<this>");
        String text$default = FilesKt.readText$default(new File(SystemFontsParser.FONTS_XML_PATH), null, 1, null);
        if (!StringsKt.contains$default((CharSequence) text$default, (CharSequence) ("<family name=\"" + typefaceSpan.getFamily()), false, 2, (Object) null)) {
            return null;
        }
        Typeface typefaceCreateFromFile = Typeface.createFromFile("/system/fonts/" + StringsKt.substringBefore$default(StringsKt.substringAfter$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(text$default, "<family name=\"" + typefaceSpan.getFamily(), (String) null, 2, (Object) null), "</family>", (String) null, 2, (Object) null), "<font weight=\"400\" style=\"normal\">", (String) null, 2, (Object) null), "</font>", (String) null, 2, (Object) null));
        Intrinsics.checkNotNullExpressionValue(typefaceCreateFromFile, "createFromFile(...)");
        return new androidx.compose.ui.text.EY5bX(0L, 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, androidx.compose.ui.text.font.W7Cnq5.eszJ2B0a(typefaceCreateFromFile), (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (androidx.compose.ui.graphics.IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65503, (DefaultConstructorMarker) null);
    }
}
