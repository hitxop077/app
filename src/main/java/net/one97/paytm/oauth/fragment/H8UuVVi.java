package net.one97.paytm.oauth.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.DeadObjectException;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.ACCESS_FINE_LOCATION") || com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public final boolean dUI84(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if ((str2 == null || !Intrinsics.areEqual(str2, "91")) && eszJ2B0a(context, str)) {
            return aXYSYCVY(context);
        }
        return true;
    }

    public final boolean eLbhX59K(Context activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (OauthModule.q1ORKN().rtsRj() || !z10) {
            return com.paytm.utility.permission.VVpVRy.eLbhX59K(activity, "android.permission.READ_PHONE_STATE");
        }
        return true;
    }

    public final boolean eszJ2B0a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (uchv3v.N1vNRFSd.jAM6dcNA().rjljd6i(context) != 0) {
                return false;
            }
        } catch (DeadObjectException e10) {
            e10.toString();
        } catch (RuntimeException e11) {
            e11.toString();
        }
        if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str) || !OauthModule.q1ORKN().rJCQt16()) {
            return false;
        }
        String strFIz14cTt = p261ig.LNd998w.bsO5Vo().fIz14cTt();
        Intrinsics.checkNotNullExpressionValue(strFIz14cTt, "getLocationRollOutSet(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strFIz14cTt, "\\s", "", false, 4, (Object) null), "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
        }
        return osx7Pl0E(context) && arrayList.contains(Integer.valueOf(new BigInteger(str).mod(BigInteger.valueOf(20L)).intValue()));
    }

    public final boolean ivfTYNl(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return dUI84(activity, str, str2) && eLbhX59K(activity, false) && zDWsfFRp(activity, false);
    }

    public final boolean osx7Pl0E(Context context) {
        return OAuthUtils.nyeBEo(context, p261ig.LNd998w.bsO5Vo().aNB31q());
    }

    public final boolean zDWsfFRp(Activity activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (OauthModule.q1ORKN().n84TFkA9() || !z10) {
            return com.paytm.utility.permission.VVpVRy.eLbhX59K(activity, "android.permission.SEND_SMS") && com.paytm.utility.permission.VVpVRy.eLbhX59K(activity, "android.permission.READ_SMS") && com.paytm.utility.permission.VVpVRy.eLbhX59K(activity, "android.permission.RECEIVE_SMS");
        }
        return true;
    }
}
