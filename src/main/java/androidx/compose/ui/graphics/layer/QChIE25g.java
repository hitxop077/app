package androidx.compose.ui.graphics.layer;

import android.graphics.Outline;
import androidx.compose.ui.graphics.FjpcyPCD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g {
    public static final QChIE25g eszJ2B0a = new QChIE25g();

    public final void eszJ2B0a(Outline outline, FjpcyPCD fjpcyPCD) {
        if (!(fjpcyPCD instanceof androidx.compose.ui.graphics.Kuh1mAB7)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((androidx.compose.ui.graphics.Kuh1mAB7) fjpcyPCD).bsO5Vo());
    }
}
