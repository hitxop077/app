package zcvq5i;

import android.util.Log;
import f5zilcb.W7Cnq5;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final String aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final String eszJ2B0a;
    public final int zDWsfFRp;

    public MY3jR(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.aXYSYCVY = string;
        this.eszJ2B0a = str;
        this.eLbhX59K = new W7Cnq5(str);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.eszJ2B0a, i10)) {
            i10++;
        }
        this.zDWsfFRp = i10;
    }

    public void aXYSYCVY(String str, Object... objArr) {
        eLbhX59K(str, objArr);
    }

    public String eLbhX59K(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.aXYSYCVY.concat(str);
    }

    public void eszJ2B0a(String str, Object... objArr) {
        if (zDWsfFRp(3)) {
            eLbhX59K(str, objArr);
        }
    }

    public boolean zDWsfFRp(int i10) {
        return this.zDWsfFRp <= i10;
    }
}
