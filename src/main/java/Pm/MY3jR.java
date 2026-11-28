package Pm;

import Ac.HicDZW;
import Qm.AAnYcst;
import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static Regex aXYSYCVY;
    public static String eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static Pattern zDWsfFRp;

    public final void aXYSYCVY() {
        try {
            String stringFromGTM = AAnYcst.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.KEY_PRIORITY_QR_PAYEE_REGEX, "^(paytmocl\\.[dse].+@axisbank|yespay\\.pt(ds|ms|es).+@yesbankltd)|(.+@(paytm|ptaxis|ptsbi|pthdfc|ptyes))$");
            Intrinsics.checkNotNullExpressionValue(stringFromGTM, "getStringFromGTM(...)");
            aXYSYCVY = new Regex(stringFromGTM);
        } catch (Throwable th2) {
            HicDZW.zDWsfFRp(th2);
            new Regex("^(paytmocl\\.[dse].+@axisbank|yespay\\.pt(ds|ms|es).+@yesbankltd)|(.+@(paytm|ptaxis|ptsbi|pthdfc|ptyes))$");
        }
    }

    public final boolean eLbhX59K(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        System.currentTimeMillis();
        if (!Lx1jI.xtQACAHT(data)) {
            ivfTYNl("Check 1: Failed (Not a UPI deep link)");
            return false;
        }
        String queryParameter = Uri.parse(data).getQueryParameter("pa");
        if (queryParameter == null) {
            return false;
        }
        System.currentTimeMillis();
        if (StringsKt.endsWith$default(queryParameter, SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            ivfTYNl("Check 2: Passed (" + data + ")");
            return true;
        }
        System.currentTimeMillis();
        Regex regex = aXYSYCVY;
        if (regex == null || !regex.matches(queryParameter)) {
            ivfTYNl("Check 3: Failed (" + data + ")");
            return false;
        }
        ivfTYNl("Check 3: Passed (" + data + ")");
        return true;
    }

    public final void eszJ2B0a() {
        String stringFromGTM = Ec.MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.P0_REGEX);
        eLbhX59K = stringFromGTM;
        String strEszJ2B0a = p618u7.AAnYcst.eszJ2B0a(stringFromGTM);
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "^^(281005|000000)[a-zA-Z0-9]{18}$";
        }
        zDWsfFRp = Pattern.compile(strEszJ2B0a);
    }

    public final boolean zDWsfFRp(String str) {
        Matcher matcher;
        Pattern pattern = zDWsfFRp;
        if (pattern != null) {
            if (str == null) {
                str = "";
            }
            matcher = pattern.matcher(str);
        } else {
            matcher = null;
        }
        return matcher != null && matcher.find();
    }

    public final void ivfTYNl(String str) {
    }
}
