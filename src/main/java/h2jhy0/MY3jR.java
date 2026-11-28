package h2jhy0;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final CharSequence aXYSYCVY;
    public final int eszJ2B0a;

    public MY3jR(int i10, CharSequence charSequence) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = charSequence;
    }

    public static String eszJ2B0a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public CharSequence eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.eszJ2B0a && zDWsfFRp(mY3jR.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.eszJ2B0a), eszJ2B0a(this.aXYSYCVY)});
    }

    public final boolean zDWsfFRp(CharSequence charSequence) {
        String strEszJ2B0a = eszJ2B0a(this.aXYSYCVY);
        String strEszJ2B0a2 = eszJ2B0a(charSequence);
        if (strEszJ2B0a == null && strEszJ2B0a2 == null) {
            return true;
        }
        return strEszJ2B0a != null && strEszJ2B0a.equals(strEszJ2B0a2);
    }
}
