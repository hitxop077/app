package net.one97.paytm.vipcashback.utils;

import android.view.View;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.utils.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2109MY3jR extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.cNOKsX(Button.class.getName());
        }
    }

    public final void eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFocusable(true);
        androidx.core.view.B7egvu.iQPti(view, new C2109MY3jR());
    }
}
