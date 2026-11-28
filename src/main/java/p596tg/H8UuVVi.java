package p596tg;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.credentials.Credential;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.OAuthUtils;
import yhxg440f.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public final String eszJ2B0a(int i10, Intent intent, Context context, W7Cnq5 country) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(country, "country");
        if (i10 != -1 || intent == null) {
            return null;
        }
        if (OAuthUtils.gA0EO().booleanValue()) {
            Credential credential = (Credential) intent.getParcelableExtra("com.google.android.gms.credentials.Credential");
            strRjljd6i = credential != null ? credential.egsKh() : null;
        } else {
            try {
                strRjljd6i = MY3jR.aXYSYCVY(context).rjljd6i(intent);
            } catch (Exception unused) {
            }
        }
        if (strRjljd6i == null || StringsKt.isBlank(strRjljd6i)) {
            return null;
        }
        String strZDWsfFRp = VVpVRy.eszJ2B0a.zDWsfFRp(strRjljd6i, country.ivfTYNl(), country.eLbhX59K());
        if (strZDWsfFRp.length() > 0) {
            return strZDWsfFRp;
        }
        return null;
    }
}
