package hkbra00;

import android.os.Build;
import android.text.TextPaint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {
    public static final XbU7b eszJ2B0a(CharSequence charSequence, TextPaint textPaint) {
        return Build.VERSION.SDK_INT >= 29 ? new LNd998w(charSequence, textPaint) : new N1vNRFSd(charSequence);
    }
}
