package androidx.activity;

import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Jg4Z0Io9 extends AXWzg4r {
    @Override // androidx.activity.IMpOqqn, androidx.activity.PGzD6265
    public void eszJ2B0a(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 1;
    }
}
