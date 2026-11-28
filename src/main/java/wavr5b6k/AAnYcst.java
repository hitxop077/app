package wavr5b6k;

import android.text.Html;
import android.text.Spanned;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Spanned aXYSYCVY(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i10, imageGetter, tagHandler);
        }

        public static Spanned eszJ2B0a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }
    }

    public static Spanned aXYSYCVY(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        return MY3jR.aXYSYCVY(str, i10, imageGetter, tagHandler);
    }

    public static Spanned eszJ2B0a(String str, int i10) {
        return MY3jR.eszJ2B0a(str, i10);
    }
}
