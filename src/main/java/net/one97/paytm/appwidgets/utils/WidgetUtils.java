package net.one97.paytm.appwidgets.utils;

import C6.AAnYcst;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appwidgets.singleservice.SingleServiceWidgetProvider;
import net.one97.paytm.appwidgets.singleservice.SingleServiceWidgetProviderTwo;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.SFCacheUtils;
import p075cc.MY3jR;
import p497q7.SFMiYa;
import p497q7.U080F;
import p740yc.RFQ3AA8;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class WidgetUtils {
    public static final WidgetUtils eszJ2B0a = new WidgetUtils();
    public static final int aXYSYCVY = 8;

    public final String aXYSYCVY(String action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (action.hashCode()) {
            case -1544869189:
                return !action.equals("Refresh") ? SFMiYa.SCAN_DEEP_LINKING_URL : "paytmmp://hamburger";
            case -632789429:
                if (!action.equals("Scan & Pay")) {
                    return SFMiYa.SCAN_DEEP_LINKING_URL;
                }
                if (Intrinsics.areEqual(str, "payGrid")) {
                    return "paytmmp://pay-scanqr?utm_source=scan_and_pay_large&utm_medium=scan_grid_os_widget&fs=home";
                }
                Intrinsics.areEqual(str, "scanQR");
                return "paytmmp://pay-scanqr?utm_source=scan_and_pay_large&utm_medium=scan_small_os_widget&fs=home";
            case 464419905:
                return !action.equals("Recharge & Pay Bills") ? SFMiYa.SCAN_DEEP_LINKING_URL : "paytmmp://mini-app?aId=dfad1cb37f834ce3b3d6300307278a72&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsICJwYXl0bUNoYW5nZVN0YXR1c0JhckNvbG9yIjoiI2Y1ZjlmZSJ9LCJwYXRoIjoiL2g1LW15LWJpbGxzL3YxL2luZGV4Lmh0bWwifQ==";
            case 926551211:
                return !action.equals("A/C Balance & History") ? SFMiYa.SCAN_DEEP_LINKING_URL : "paytmmp://cash_wallet?featuretype=cash_ledger";
            case 982264360:
                return !action.equals("Send Money") ? SFMiYa.SCAN_DEEP_LINKING_URL : "paytmmp://discovery?featuretype=standalone_tomobile&keyboard_state=0&keyboard_type=0&url=https://storefront.paytm.com/v2/h/mt-to-mobile-fullscreen&source=appshortcuts&login_required=true";
            case 2052006150:
                return !action.equals("Scan & Pay Large") ? SFMiYa.SCAN_DEEP_LINKING_URL : "paytmmp://pay-scanqr?utm_source=scan_and_pay_large&utm_medium=scan_large_os_widget&fs=home";
            default:
                return SFMiYa.SCAN_DEEP_LINKING_URL;
        }
    }

    public final int dUI84(Context context, Class cls) {
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) cls));
        Objects.toString(cls);
        int length = appWidgetIds != null ? appWidgetIds.length : 0;
        Objects.toString(cls);
        return length;
    }

    public final String eLbhX59K(Context context, String action, String dynamicUrl) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dynamicUrl, "dynamicUrl");
        if (Intrinsics.areEqual("A/C Balance & History", action)) {
            return dynamicUrl.length() > 0 ? dynamicUrl : "paytmmp://cash_wallet?featuretype=cash_ledger";
        }
        if (Intrinsics.areEqual("Refresh", action)) {
            String strOZ7qYn = RFQ3AA8.aXYSYCVY().oZ7qYn(context, "osQrUrl");
            return (strOZ7qYn == null || strOZ7qYn.length() == 0) ? "paytmmp://cash_wallet?url=https://storefront.paytm.com/v2/h/receive-money-qr&featuretype=receive_money_qr" : strOZ7qYn;
        }
        if (!Intrinsics.areEqual("QR_Card_Click", action)) {
            return SFMiYa.SCAN_DEEP_LINKING_URL;
        }
        String strOZ7qYn2 = RFQ3AA8.aXYSYCVY().oZ7qYn(context, "osQrUrl");
        return (strOZ7qYn2 == null || strOZ7qYn2.length() == 0) ? "paytmmp://cash_wallet?url=https://storefront.paytm.com/v2/h/receive-money-qr&featuretype=receive_money_qr" : strOZ7qYn2;
    }

    public final void eszJ2B0a(AAnYcst aAnYcst, ArrayList arrayList) {
        aAnYcst.wtGiK9b("widget_event", new Gson().toJson(arrayList), false);
    }

    public final ArrayList ivfTYNl(AAnYcst prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        ArrayList arrayList = (ArrayList) new Gson().fromJson(prefs.bsO5Vo("widget_event", "", false), new TypeToken<ArrayList<MY3jR>>() { // from class: net.one97.paytm.appwidgets.utils.WidgetUtils$getSavedDataFromPref$widgetList$1
        }.getType());
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final void oZ7qYn(Context context, Class widgetClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        if (Intrinsics.areEqual(widgetClass, SingleServiceWidgetProvider.class) || Intrinsics.areEqual(widgetClass, SingleServiceWidgetProviderTwo.class)) {
            uYRSwDm(context, widgetClass);
        } else {
            uTIfLNK0(context, widgetClass);
        }
    }

    public final void osx7Pl0E(String str, Context context, Class className) {
        Intrinsics.checkNotNullParameter(className, "className");
        if (Intrinsics.areEqual(str, "android.appwidget.action.APPWIDGET_UPDATE") || Intrinsics.areEqual(str, "android.appwidget.action.APPWIDGET_DELETED")) {
            q1ORKN(context, className);
        }
    }

    public final void q1ORKN(Context context, Class cls) {
        if (context != null) {
            eszJ2B0a.oZ7qYn(context, cls);
        }
    }

    public final void rjljd6i(Context context, String key, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).wtGiK9b(key, value, false);
    }

    public final void uTIfLNK0(Context context, Class cls) {
        SFCacheDataType.StringTypeSF stringTypeSF;
        int iDUI84 = dUI84(context, cls);
        if (iDUI84 >= 1) {
            String strValueOf = String.valueOf(iDUI84);
            stringTypeSF = new SFCacheDataType.StringTypeSF(strValueOf != null ? strValueOf : "0");
        } else {
            stringTypeSF = new SFCacheDataType.StringTypeSF("0");
        }
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData("qr_widget", stringTypeSF, true), true);
    }

    public final void uYRSwDm(Context context, Class cls) {
        SFCacheDataType.StringTypeSF stringTypeSF;
        int iDUI84 = dUI84(context, SingleServiceWidgetProvider.class) + dUI84(context, SingleServiceWidgetProviderTwo.class);
        if (iDUI84 >= 1) {
            String strValueOf = String.valueOf(iDUI84);
            stringTypeSF = new SFCacheDataType.StringTypeSF(strValueOf != null ? strValueOf : "0");
        } else {
            stringTypeSF = new SFCacheDataType.StringTypeSF("0");
        }
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData("add_scan_widget", stringTypeSF, true), true);
    }

    public final String zDWsfFRp(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(key, "", false);
    }

    public final void zPJpxWz(String widgetName, boolean z10, boolean z11, Context context, AAnYcst prefs) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        ArrayList arrayListIvfTYNl = ivfTYNl(prefs);
        if (arrayListIvfTYNl.isEmpty()) {
            arrayListIvfTYNl.add(new MY3jR(widgetName, z10, z11));
        } else {
            Iterator it2 = arrayListIvfTYNl.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            boolean z12 = false;
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MY3jR mY3jR = (MY3jR) next;
                if (widgetName.equals(mY3jR.eszJ2B0a())) {
                    mY3jR.eLbhX59K(z10);
                    mY3jR.zDWsfFRp(z11);
                    z12 = true;
                }
            }
            if (!z12) {
                arrayListIvfTYNl.add(new MY3jR(widgetName, z10, z11));
            }
        }
        eszJ2B0a(prefs, arrayListIvfTYNl);
    }

    public final void qLLw0g(Context context, ArrayList widgetList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetList, "widgetList");
        if (widgetList.isEmpty()) {
            return;
        }
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, HKdYpEQOaC.GOraCCkxxfeNBk);
        AAnYcst aAnYcstDUI84 = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
        Iterator it2 = widgetList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MY3jR mY3jR2 = (MY3jR) next;
            if (!mY3jR2.aXYSYCVY()) {
                GaHandler.getInstance().sendClickEventForWidgets(mY3jR2.eszJ2B0a(), "home_widget_added", "", "home_OSwidget");
                mY3jR2.zDWsfFRp(true);
            }
        }
        eszJ2B0a(aAnYcstDUI84, widgetList);
    }
}
