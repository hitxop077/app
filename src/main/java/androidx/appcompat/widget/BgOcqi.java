package androidx.appcompat.widget;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class BgOcqi {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void eszJ2B0a(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    public static void eszJ2B0a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.eszJ2B0a(view, charSequence);
        } else {
            ECK8f.dUI84(view, charSequence);
        }
    }
}
