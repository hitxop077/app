package androidx.core.view;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td {
    public final PointerIcon eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static PointerIcon eszJ2B0a(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }
    }

    public UvR31Td(PointerIcon pointerIcon) {
        this.eszJ2B0a = pointerIcon;
    }

    public static UvR31Td aXYSYCVY(Context context, int i10) {
        return new UvR31Td(MY3jR.eszJ2B0a(context, i10));
    }

    public Object eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
