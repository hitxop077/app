package Z0;

import S0.XR9Xco;
import android.app.Activity;
import android.telephony.PhoneNumberUtils;
import p065c1.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends W7Cnq5 {
    public static final int[] qLLw0g = {XR9Xco.button_sms, XR9Xco.button_mms};

    public HicDZW(Activity activity, Gyx10a gyx10a) {
        super(activity, gyx10a);
    }

    @Override // Z0.W7Cnq5
    public CharSequence zDWsfFRp() {
        p065c1.XR9Xco xR9Xco = (p065c1.XR9Xco) osx7Pl0E();
        String[] strArrOsx7Pl0E = xR9Xco.osx7Pl0E();
        String[] strArr = new String[strArrOsx7Pl0E.length];
        for (int i10 = 0; i10 < strArrOsx7Pl0E.length; i10++) {
            strArr[i10] = PhoneNumberUtils.formatNumber(strArrOsx7Pl0E[i10]);
        }
        StringBuilder sb2 = new StringBuilder(50);
        Gyx10a.zDWsfFRp(strArr, sb2);
        Gyx10a.eLbhX59K(xR9Xco.dUI84(), sb2);
        Gyx10a.eLbhX59K(xR9Xco.ivfTYNl(), sb2);
        return sb2.toString();
    }
}
