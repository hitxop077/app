package a90ch9;

import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b {
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        public static void dUI84(ViewStructure viewStructure, float f10, int i10, int i11, int i12) {
            viewStructure.setTextStyle(f10, i10, i11, i12);
        }

        public static void eLbhX59K(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        public static Bundle eszJ2B0a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        public static void ivfTYNl(ViewStructure viewStructure, int i10, String str, String str2, String str3) {
            viewStructure.setId(i10, str, str2, str3);
        }

        public static void osx7Pl0E(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        public static void zDWsfFRp(ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
            viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
        }
    }

    public XbU7b(ViewStructure viewStructure) {
        this.eszJ2B0a = viewStructure;
    }

    public static XbU7b rjljd6i(ViewStructure viewStructure) {
        return new XbU7b(viewStructure);
    }

    public void aXYSYCVY(String str) {
        MY3jR.aXYSYCVY((ViewStructure) this.eszJ2B0a, str);
    }

    public void dUI84(float f10, int i10, int i11, int i12) {
        MY3jR.dUI84((ViewStructure) this.eszJ2B0a, f10, i10, i11, i12);
    }

    public void eLbhX59K(CharSequence charSequence) {
        MY3jR.eLbhX59K((ViewStructure) this.eszJ2B0a, charSequence);
    }

    public Bundle eszJ2B0a() {
        return MY3jR.eszJ2B0a((ViewStructure) this.eszJ2B0a);
    }

    public void ivfTYNl(int i10, String str, String str2, String str3) {
        MY3jR.ivfTYNl((ViewStructure) this.eszJ2B0a, i10, str, str2, str3);
    }

    public ViewStructure oZ7qYn() {
        return (ViewStructure) this.eszJ2B0a;
    }

    public void osx7Pl0E(CharSequence charSequence) {
        MY3jR.osx7Pl0E((ViewStructure) this.eszJ2B0a, charSequence);
    }

    public void zDWsfFRp(int i10, int i11, int i12, int i13, int i14, int i15) {
        MY3jR.zDWsfFRp((ViewStructure) this.eszJ2B0a, i10, i11, i12, i13, i14, i15);
    }
}
