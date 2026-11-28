package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AfGFIA {
    public static final ColorFilter aXYSYCVY(CpUzy cpUzy) {
        return cpUzy.eszJ2B0a();
    }

    public static final ColorFilter eszJ2B0a(long j10, int i10) {
        return Build.VERSION.SDK_INT >= 29 ? VaiTyLF.eszJ2B0a.eszJ2B0a(j10, i10) : new PorterDuffColorFilter(IvVqPzQ.qLLw0g(j10), ZKBAd.eLbhX59K(i10));
    }
}
