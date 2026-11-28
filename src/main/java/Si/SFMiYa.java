package Si;

import java.io.IOException;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa {
    public static String aXYSYCVY;
    public static String dUI84;
    public static String eLbhX59K;
    public static String ivfTYNl;
    public static H5Event osx7Pl0E;
    public static String zDWsfFRp;
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final int oZ7qYn = 8;

    public final String aXYSYCVY() {
        return aXYSYCVY;
    }

    public final String dUI84() {
        return eLbhX59K;
    }

    public final String eLbhX59K() {
        return ivfTYNl;
    }

    public final void eszJ2B0a() {
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "clear state");
        aXYSYCVY = null;
        eLbhX59K = null;
        zDWsfFRp = null;
        ivfTYNl = null;
        osx7Pl0E = null;
        dUI84 = null;
    }

    public final String ivfTYNl() {
        return dUI84;
    }

    public final boolean oZ7qYn() {
        return osx7Pl0E != null;
    }

    public final String osx7Pl0E() {
        return rjljd6i(zDWsfFRp);
    }

    public final void q1ORKN(String str) {
        ivfTYNl = str;
    }

    public final void qLLw0g(String str) {
        zDWsfFRp = str;
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "setContactNumberInput raw=" + str);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    public final String rjljd6i(String str) throws IOException {
        String str2 = null;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            if (string != null) {
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string != null) {
                    if (StringsKt.startsWith$default(string, "91", false, 2, (Object) null)) {
                        str2 = string;
                    } else if (string.length() == 10) {
                        str2 = "91" + string;
                    } else if (string.length() == 11 && StringsKt.startsWith$default(string, "0", false, 2, (Object) null)) {
                        str2 = "91" + StringsKt.drop(string, 1);
                    } else {
                        str2 = string;
                    }
                    YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "normalizeContactNumber raw=" + str + " digits=" + string + " normalized=" + str2);
                }
            }
        }
        return str2;
    }

    public final void uTIfLNK0(H5Event h5Event) {
        osx7Pl0E = h5Event;
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "setEvent active=" + (h5Event != null));
    }

    public final void uYRSwDm(String str) {
        dUI84 = str;
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "setFileName=" + str);
    }

    public final void yxejkub(String str) {
        eLbhX59K = str;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        int length = str != null ? str.length() : 0;
        String strTake = str != null ? StringsKt.take(str, 80) : null;
        if (strTake == null) {
            strTake = "";
        }
        ycaGN.eszJ2B0a("PhxWaShare", "setText length=" + length + " preview=" + strTake);
    }

    public final H5Event zDWsfFRp() {
        return osx7Pl0E;
    }

    public final void zPJpxWz(String str) {
        aXYSYCVY = str;
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "setActionType=" + str);
    }
}
