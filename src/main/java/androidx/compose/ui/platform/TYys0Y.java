package androidx.compose.ui.platform;

import android.view.ViewParent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TYys0Y {
    public static final TYys0Y eszJ2B0a = new TYys0Y();

    public final void eszJ2B0a(AndroidComposeView androidComposeView) {
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }
}
