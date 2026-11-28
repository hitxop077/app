package androidx.compose.ui.platform;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements XbU7b {
    public final int[] aXYSYCVY = new int[2];
    public String eszJ2B0a;

    public final int[] eLbhX59K(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = this.aXYSYCVY;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    public void ivfTYNl(String str) {
        osx7Pl0E(str);
    }

    public final void osx7Pl0E(String str) {
        this.eszJ2B0a = str;
    }

    public final String zDWsfFRp() {
        String str = this.eszJ2B0a;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("text");
        return null;
    }
}
