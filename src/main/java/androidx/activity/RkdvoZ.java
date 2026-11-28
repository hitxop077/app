package androidx.activity;

import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ extends LksRT6 {
    @Override // androidx.activity.Jg4Z0Io9, androidx.activity.IMpOqqn, androidx.activity.PGzD6265
    public void eszJ2B0a(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
