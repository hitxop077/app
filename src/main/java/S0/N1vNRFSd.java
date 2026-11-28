package S0;

import android.content.Intent;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final Set aXYSYCVY;
    public static final Set dUI84;
    public static final Set eLbhX59K;
    public static final Pattern eszJ2B0a = Pattern.compile(",");
    public static final Set ivfTYNl;
    public static final Set oZ7qYn;
    public static final Set osx7Pl0E;
    public static final Map rjljd6i;
    public static final Set zDWsfFRp;

    static {
        EnumSet enumSetOf = EnumSet.of(com.google.zxing.MY3jR.QR_CODE);
        ivfTYNl = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(com.google.zxing.MY3jR.DATA_MATRIX);
        osx7Pl0E = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(com.google.zxing.MY3jR.AZTEC);
        dUI84 = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(com.google.zxing.MY3jR.PDF_417);
        oZ7qYn = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(com.google.zxing.MY3jR.UPC_A, com.google.zxing.MY3jR.UPC_E, com.google.zxing.MY3jR.EAN_13, com.google.zxing.MY3jR.EAN_8, com.google.zxing.MY3jR.RSS_14, com.google.zxing.MY3jR.RSS_EXPANDED);
        aXYSYCVY = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(com.google.zxing.MY3jR.CODE_39, com.google.zxing.MY3jR.CODE_93, com.google.zxing.MY3jR.CODE_128, com.google.zxing.MY3jR.ITF, com.google.zxing.MY3jR.CODABAR);
        eLbhX59K = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        zDWsfFRp = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        rjljd6i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    public static Set aXYSYCVY(Uri uri) {
        List<String> queryParameters = uri.getQueryParameters("SCAN_FORMATS");
        if (queryParameters != null && queryParameters.size() == 1 && queryParameters.get(0) != null) {
            queryParameters = Arrays.asList(eszJ2B0a.split(queryParameters.get(0)));
        }
        return eLbhX59K(queryParameters, uri.getQueryParameter("SCAN_MODE"));
    }

    public static Set eLbhX59K(Iterable iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.zxing.MY3jR.class);
            try {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    enumSetNoneOf.add(com.google.zxing.MY3jR.valueOf((String) it2.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return (Set) rjljd6i.get(str);
        }
        return null;
    }

    public static Set eszJ2B0a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return eLbhX59K(stringExtra != null ? Arrays.asList(eszJ2B0a.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }
}
