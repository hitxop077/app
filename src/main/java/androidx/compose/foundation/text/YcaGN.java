package androidx.compose.foundation.text;

import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {
    public static final String eszJ2B0a = StringsKt.repeat("H", 10);

    public static /* synthetic */ long aXYSYCVY(androidx.compose.ui.text.ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, String str, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = eszJ2B0a;
        }
        if ((i11 & 16) != 0) {
            i10 = 1;
        }
        return eszJ2B0a(zTkvew3, lNd998w, aAnYcst, str, i10);
    }

    public static final String eLbhX59K() {
        return eszJ2B0a;
    }

    public static final long eszJ2B0a(androidx.compose.ui.text.ZTkvew3 zTkvew3, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, String str, int i10) {
        androidx.compose.ui.text.O5Z56VT6 o5z56vt6EszJ2B0a = androidx.compose.ui.text.H8UuVVi.eszJ2B0a(str, zTkvew3, fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null), lNd998w, aAnYcst, (64 & 32) != 0 ? CollectionsKt.emptyList() : CollectionsKt.emptyList(), (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i10, (64 & 256) != 0 ? false : false);
        return fxz8mb.O5Z56VT6.eszJ2B0a(QChIE25g.eszJ2B0a(o5z56vt6EszJ2B0a.eszJ2B0a()), QChIE25g.eszJ2B0a(o5z56vt6EszJ2B0a.getHeight()));
    }
}
