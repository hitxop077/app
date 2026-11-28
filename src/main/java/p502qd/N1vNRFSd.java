package p502qd;

import android.content.Context;
import android.net.Uri;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.Bv3FS;
import p497q7.IJQvNt;
import p574sp.AAnYcst;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static boolean ivfTYNl;
    public static boolean osx7Pl0E;
    public static boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return N1vNRFSd.aXYSYCVY;
        }

        public final void dUI84(boolean z10) {
            N1vNRFSd.aXYSYCVY = z10;
        }

        public final boolean eLbhX59K() {
            return N1vNRFSd.eLbhX59K;
        }

        public final boolean eszJ2B0a() {
            return N1vNRFSd.osx7Pl0E;
        }

        public final boolean ivfTYNl() {
            return N1vNRFSd.zDWsfFRp;
        }

        public final void oZ7qYn(boolean z10) {
            N1vNRFSd.eLbhX59K = z10;
        }

        public final void osx7Pl0E(boolean z10) {
            N1vNRFSd.osx7Pl0E = z10;
        }

        public final void rjljd6i(boolean z10) {
            N1vNRFSd.ivfTYNl = z10;
        }

        public final boolean zDWsfFRp() {
            return N1vNRFSd.ivfTYNl;
        }

        public final void zPJpxWz(boolean z10) {
            N1vNRFSd.zDWsfFRp = z10;
        }

        public MY3jR() {
        }
    }

    public final void bsO5Vo() {
        aXYSYCVY = false;
    }

    public final void c1pvtY(String response, String creative, Context context, String screenName, String verticalName) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        HashMap map = new HashMap();
        map.put("name", "profile_building");
        map.put(GAUtil.CREATIVE, creative);
        map.put("response", response);
        RFQ3AA8.eLbhX59K().zDWsfFRp(context.getApplicationContext(), screenName, verticalName, map);
    }

    public final String jAM6dcNA(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file + ".json";
    }

    public final String mTWLV(boolean z10, String fileName, String value) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(value, "value");
        if (z10) {
            return fileName + "_bottom_tab_primary" + value + ".txt";
        }
        return fileName + "_bottom_tab_secondary" + value + ".txt";
    }

    public final void n84TFkA9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!RFQ3AA8.aXYSYCVY().aXYSYCVY(context)) {
            RFQ3AA8.aXYSYCVY().checkDeepLinking(context, "paytmmp://login?screen=setAppLock&requestCode=5556");
        } else if (zDWsfFRp) {
            RFQ3AA8.aXYSYCVY().checkDeepLinking(context, "paytmmp://login?screen=deactivateAppLock&requestCode=5554");
        } else {
            RFQ3AA8.aXYSYCVY().checkDeepLinking(context, "paytmmp://login?screen=activateAppLock&requestCode=5555");
        }
    }

    public final String oyaOvpOs(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file + ".txt";
    }

    public final void q1ORKN(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DrawerLayout drawerLayoutOZ7qYn = RFQ3AA8.eLbhX59K().oZ7qYn(activity);
        if (drawerLayoutOZ7qYn == null || !drawerLayoutOZ7qYn.wtGiK9b(8388611)) {
            return;
        }
        LogUtils.d("LeftFlyoutFragment", "Closing Flyout on deeplink trigger/ back button press");
        drawerLayoutOZ7qYn.zDWsfFRp(8388611);
    }

    public final void qLLw0g(String url, Context context) {
        String lastPathSegment;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse(url);
        if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
            return;
        }
        String strRJCQt16 = rJCQt16(lastPathSegment, true);
        if (strRJCQt16 != null) {
            net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a.eszJ2B0a(context, oyaOvpOs(strRJCQt16));
        }
        String strRJCQt17 = rJCQt16(lastPathSegment, false);
        if (strRJCQt17 != null) {
            net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a.eszJ2B0a(context, oyaOvpOs(strRJCQt17));
        }
    }

    public final String rJCQt16(String str, boolean z10) {
        if (!z10) {
            return str;
        }
        return str + "_dark";
    }

    public final String rtsRj(Context context, String flyoutType) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flyoutType, "flyoutType");
        String strOZ7qYn = RFQ3AA8.aXYSYCVY().oZ7qYn(context, flyoutType);
        if (IJQvNt.aXYSYCVY(strOZ7qYn)) {
            if (Intrinsics.areEqual(flyoutType, "home_banner_url")) {
                str = "https://storefront.paytm.com/v2/h/flyout";
            } else {
                str = Intrinsics.areEqual(flyoutType, "flyout_logout_url") ? "https://storefront.paytm.com/v2/h/logout_flyout" : "";
            }
            strOZ7qYn = str;
        }
        return strOZ7qYn + Bv3FS.eLbhX59K(context, false);
    }

    public final void sMxPLer(String url, HomeResponse homeResponse, Context context, String str) {
        HomeResponse homeResponse2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse(url);
        String strRJCQt16 = rJCQt16(uri != null ? uri.getLastPathSegment() : null, osx7Pl0E);
        if (strRJCQt16 == null || homeResponse == null) {
            return;
        }
        try {
            String rawResponse = homeResponse.getRawResponse();
            if (rawResponse == null || (homeResponse2 = (HomeResponse) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, rawResponse, HomeResponse.class, false, 4, null)) == null) {
                return;
            }
            net.one97.paytm.homepage.utils.N1vNRFSd.eszJ2B0a.osx7Pl0E(context, homeResponse2, oyaOvpOs(strRJCQt16), "leftFlyout");
        } catch (Exception e10) {
            e10.toString();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void uTIfLNK0(Context context, String eventAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        p740yc.MY3jR mY3jRAXYSYCVY = RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("event_action", eventAction);
        map.put("screenName", SFConstants.GTM_SCREEN_NAME_FLYOUT);
        map.put("vertical_name", "/");
        map.put("event_category", Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY);
        map.put("is_dark", Boolean.valueOf(osx7Pl0E));
        Unit unit = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, context);
    }

    public final void uYRSwDm(Context context) {
        if (context != null) {
            AAnYcst.aXYSYCVY(context, Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, "hamburger_closed", "/");
        }
    }

    public final void yxejkub(Context context) {
        if (context != null) {
            RFQ3AA8.eLbhX59K().n84TFkA9(context.getApplicationContext(), SFConstants.GTM_SCREEN_NAME_FLYOUT, "/", "profile_building", zDWsfFRp ? "security_shield_on" : "security_shield_off");
            HashMap map = new HashMap();
            map.put(GAUtil.EVENT, UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
            map.put("screenName", SFConstants.GTM_SCREEN_NAME_FLYOUT);
            map.put("vertical_name", "/");
            map.put("is_dark", Boolean.valueOf(osx7Pl0E));
            RFQ3AA8.eLbhX59K().rtsRj(context.getApplicationContext(), map, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, false, true, false, false);
        }
    }
}
