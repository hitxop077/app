package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r extends IMpOqqn {
    @Override // androidx.activity.PGzD6265
    public void aXYSYCVY(UjGBKKw statusBarStyle, UjGBKKw navigationBarStyle, Window window, View view, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        ZIAa4n.eLbhX59K(window, false);
        window.setStatusBarColor(statusBarStyle.zDWsfFRp(z10));
        window.setNavigationBarColor(navigationBarStyle.zDWsfFRp(z11));
        PxxW8Q1 pxxW8Q1 = new PxxW8Q1(window, view);
        pxxW8Q1.ivfTYNl(!z10);
        pxxW8Q1.zDWsfFRp(!z11);
    }
}
