package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends VI3TfJlk {
    @Override // androidx.compose.ui.window.VI3TfJlk, androidx.compose.ui.window.VVpVRy
    public void aXYSYCVY(View view, int i10, int i11) {
        view.setSystemGestureExclusionRects(CollectionsKt.mutableListOf(new Rect(0, 0, i10, i11)));
    }
}
