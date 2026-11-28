package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements TPlO3 {
    public final ClipboardManager eszJ2B0a;

    public JQAVH(ClipboardManager clipboardManager) {
        this.eszJ2B0a = clipboardManager;
    }

    @Override // androidx.compose.ui.platform.TPlO3
    public void aXYSYCVY(androidx.compose.ui.text.LNd998w lNd998w) {
        this.eszJ2B0a.setPrimaryClip(ClipData.newPlainText("plain text", Lx1jI.aXYSYCVY(lNd998w)));
    }

    @Override // androidx.compose.ui.platform.TPlO3
    public androidx.compose.ui.text.LNd998w eLbhX59K() {
        ClipData primaryClip = this.eszJ2B0a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return Lx1jI.eszJ2B0a(itemAt != null ? itemAt.getText() : null);
    }

    @Override // androidx.compose.ui.platform.TPlO3
    public boolean eszJ2B0a() {
        ClipDescription primaryClipDescription = this.eszJ2B0a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JQAVH(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this((ClipboardManager) systemService);
    }
}
