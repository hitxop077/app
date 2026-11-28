package bcbyb2;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Y90ykx {
    public final RwTuuqnz eszJ2B0a;

    public Y90ykx(RwTuuqnz rwTuuqnz) {
        this.eszJ2B0a = rwTuuqnz;
    }

    public final void aXYSYCVY(String str, Bundle bundle) {
        String string;
        this.eszJ2B0a.qLLw0g().q1ORKN();
        if (this.eszJ2B0a.uYRSwDm()) {
            return;
        }
        if (bundle == null || bundle.isEmpty()) {
            string = null;
        } else {
            if (str == null || str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.eszJ2B0a.jdF33N().eImdmIyv.aXYSYCVY(string);
        this.eszJ2B0a.jdF33N().mK94T.aXYSYCVY(this.eszJ2B0a.zzb().currentTimeMillis());
    }

    public final void eLbhX59K() {
        if (zDWsfFRp() && ivfTYNl()) {
            this.eszJ2B0a.jdF33N().eImdmIyv.aXYSYCVY(null);
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.qLLw0g().q1ORKN();
        if (zDWsfFRp()) {
            if (ivfTYNl()) {
                this.eszJ2B0a.jdF33N().eImdmIyv.aXYSYCVY(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", SDKConstants.PUSH_FROM_INTENT);
                bundle.putLong("_cc", 1L);
                this.eszJ2B0a.fk0tr().ixFdeR("auto", "_cmpx", bundle);
            } else {
                String strEszJ2B0a = this.eszJ2B0a.jdF33N().eImdmIyv.eszJ2B0a();
                if (TextUtils.isEmpty(strEszJ2B0a)) {
                    this.eszJ2B0a.dUI84().z3luKc().eszJ2B0a("Cache still valid but referrer not found");
                } else {
                    long jEszJ2B0a = ((this.eszJ2B0a.jdF33N().mK94T.eszJ2B0a() / BonusExtensionDefaults.MILLIS_PER_HOUR) - 1) * BonusExtensionDefaults.MILLIS_PER_HOUR;
                    Uri uri = Uri.parse(strEszJ2B0a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jEszJ2B0a);
                    Object obj = pair.first;
                    this.eszJ2B0a.fk0tr().ixFdeR(obj == null ? CJRConstants.APP : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.eszJ2B0a.jdF33N().eImdmIyv.aXYSYCVY(null);
            }
            this.eszJ2B0a.jdF33N().mK94T.aXYSYCVY(0L);
        }
    }

    public final boolean ivfTYNl() {
        return zDWsfFRp() && this.eszJ2B0a.zzb().currentTimeMillis() - this.eszJ2B0a.jdF33N().mK94T.eszJ2B0a() > this.eszJ2B0a.c1pvtY().eTQUrp(null, Qq2TyU2J.bzHsCEa);
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a.jdF33N().mK94T.eszJ2B0a() > 0;
    }
}
