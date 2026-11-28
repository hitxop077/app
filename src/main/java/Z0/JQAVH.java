package Z0;

import S0.XR9Xco;
import android.app.Activity;
import android.telephony.PhoneNumberUtils;
import p065c1.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends W7Cnq5 {
    public static final int[] qLLw0g = {XR9Xco.button_dial, XR9Xco.button_add_contact};

    public JQAVH(Activity activity, Gyx10a gyx10a) {
        super(activity, gyx10a);
    }

    @Override // Z0.W7Cnq5
    public CharSequence zDWsfFRp() {
        return PhoneNumberUtils.formatNumber(osx7Pl0E().eszJ2B0a().replace("\r", ""));
    }
}
