package androidx.compose.ui.platform;

import android.view.PointerIcon;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA {
    public static final AfGFIA eszJ2B0a = new AfGFIA();

    public final void eszJ2B0a(View view, androidx.compose.ui.input.pointer.Jg4Z0Io9 jg4Z0Io9) {
        PointerIcon systemIcon = jg4Z0Io9 instanceof androidx.compose.ui.input.pointer.MY3jR ? PointerIcon.getSystemIcon(view.getContext(), ((androidx.compose.ui.input.pointer.MY3jR) jg4Z0Io9).eszJ2B0a()) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (Intrinsics.areEqual(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
