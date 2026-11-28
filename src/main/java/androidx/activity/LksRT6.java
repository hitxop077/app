package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LksRT6 extends Jg4Z0Io9 {
    @Override // androidx.activity.AXWzg4r, androidx.activity.PGzD6265
    public void aXYSYCVY(UjGBKKw statusBarStyle, UjGBKKw navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        ZIAa4n.eLbhX59K(window, false);
        window.setStatusBarColor(statusBarStyle.ivfTYNl(z10));
        window.setNavigationBarColor(navigationBarStyle.ivfTYNl(z11));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(navigationBarStyle.eLbhX59K() == 0);
        PxxW8Q1 pxxW8Q1 = new PxxW8Q1(window, view);
        pxxW8Q1.ivfTYNl(!z10);
        pxxW8Q1.zDWsfFRp(true ^ z11);
    }
}
