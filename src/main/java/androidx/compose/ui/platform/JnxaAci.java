package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JnxaAci {
    public static final JnxaAci eszJ2B0a = new JnxaAci();

    public final ActionMode aXYSYCVY(View view, ActionMode.Callback callback, int i10) {
        return view.startActionMode(callback, i10);
    }

    public final void eszJ2B0a(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }
}
