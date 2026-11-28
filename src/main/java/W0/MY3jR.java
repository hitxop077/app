package W0;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static CharSequence aXYSYCVY(Context context) {
        ClipData primaryClip = eszJ2B0a(context).getPrimaryClip();
        if (eLbhX59K(context)) {
            return primaryClip.getItemAt(0).coerceToText(context);
        }
        return null;
    }

    public static boolean eLbhX59K(Context context) {
        ClipData primaryClip = eszJ2B0a(context).getPrimaryClip();
        return primaryClip != null && primaryClip.getItemCount() > 0;
    }

    public static ClipboardManager eszJ2B0a(Context context) {
        return (ClipboardManager) context.getSystemService("clipboard");
    }
}
