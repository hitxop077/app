package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public final JmXmcSi aXYSYCVY;
    public final Object eLbhX59K;
    public final QwG7ExJ eszJ2B0a;

    public JmXmcSi(QwG7ExJ qwG7ExJ, JmXmcSi jmXmcSi) {
        this.eszJ2B0a = qwG7ExJ;
        this.aXYSYCVY = jmXmcSi;
        this.eLbhX59K = qwG7ExJ.getValue();
    }

    public final boolean aXYSYCVY() {
        if (this.eszJ2B0a.getValue() != this.eLbhX59K) {
            return true;
        }
        JmXmcSi jmXmcSi = this.aXYSYCVY;
        return jmXmcSi != null && jmXmcSi.aXYSYCVY();
    }

    public final Typeface eszJ2B0a() {
        Object obj = this.eLbhX59K;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }
}
