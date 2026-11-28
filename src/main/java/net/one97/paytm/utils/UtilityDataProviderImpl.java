package net.one97.paytm.utils;

import android.content.Context;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u0000 62\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001f\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0081\u0001\u0010*\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`%2\b\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00042\u001a\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`%H\u0016¢\u0006\u0004\b*\u0010+JE\u0010/\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010,\u001a\u0004\u0018\u00010\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040-2\b\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u000bJ\u0011\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b:\u0010;JI\u0010>\u001a\u00020\u00122\u001a\u0010<\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`%2\u0006\u0010=\u001a\u00020\u00042\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002¢\u0006\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lnet/one97/paytm/utils/UtilityDataProviderImpl;", "Lq7/KpPYc30;", "<init>", "()V", "", "key", "defaultValue", "eLbhX59K", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "zDWsfFRp", "()Z", "const", "", "", Item.CTA_URL_TYPE_MAP, "Landroid/content/Context;", "context", "", "sendCustomEventWithMap", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "getApplicationContext", "()Landroid/content/Context;", "dUI84", "(Ljava/lang/String;)Z", "", "getGTMInt", "(Ljava/lang/String;I)I", "customMessage", "errorMessage", "flowName", "ivfTYNl", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "category", "action", "value", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", "verticalName", "highCardinalities", "aXYSYCVY", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", AddMoneyConstants.THIRD_PARTY_ERROR, "", "permissionList", "oZ7qYn", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "screenName1", "screenName2", "activity", "sendOpenScreenWithDeviceInfo", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "eszJ2B0a", "()Ljava/lang/String;", "rjljd6i", "", "osx7Pl0E", "()Ljava/lang/Long;", "events", "gtmEvent", "q1ORKN", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/Map;)V", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UtilityDataProviderImpl implements p497q7.KpPYc30 {
    public static UtilityDataProviderImpl aXYSYCVY;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.utils.UtilityDataProviderImpl$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (UtilityDataProviderImpl.aXYSYCVY == null) {
                UtilityDataProviderImpl.aXYSYCVY = new UtilityDataProviderImpl();
            }
            p497q7.FtRxP0tp.ivfTYNl(UtilityDataProviderImpl.aXYSYCVY);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void initUtilityModule() {
        INSTANCE.eszJ2B0a();
    }

    @Override // p497q7.KpPYc30
    public void aXYSYCVY(Context context, String category, String action, String value, ArrayList labels, String screenName, String verticalName, ArrayList highCardinalities) {
        Intrinsics.checkNotNullParameter(action, "action");
        Objects.toString(labels);
        if (labels == null) {
            new ArrayList();
        }
        if (highCardinalities == null) {
            new ArrayList();
        }
        HashMap map = new HashMap();
        map.put("event_category", category);
        map.put("event_action", action);
        map.put("event_value", value);
        map.put("screenName", screenName);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "VERTICAL_NAME".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, verticalName);
        q1ORKN(labels, "event_label", map);
        q1ORKN(highCardinalities, "pulse_hc", map);
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p497q7.KpPYc30
    public boolean dUI84(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return GTMLoader.pGHyP().mK94T(key, false);
        } catch (Exception e10) {
            Ac.HicDZW.eLbhX59K("UtilityDataProviderImpl : " + key + " - " + e10.getMessage());
            return false;
        }
    }

    @Override // p497q7.KpPYc30
    public String eLbhX59K(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    @Override // p497q7.KpPYc30
    public String eszJ2B0a() {
        String strBsO5Vo = CPitRVD.eszJ2B0a.eszJ2B0a(getApplicationContext()).bsO5Vo("home_ui_variant", "", false);
        return strBsO5Vo == null ? "" : strBsO5Vo;
    }

    @Override // p497q7.KpPYc30
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // p497q7.KpPYc30
    public int getGTMInt(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
    }

    @Override // p497q7.KpPYc30
    public void ivfTYNl(Context context, String customMessage, String errorMessage, String flowName) {
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.pfHToxF(errorMessage);
        n1vNRFSd.pIeOLUO0(customMessage);
        n1vNRFSd.tV9jQB5(flowName);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // p497q7.KpPYc30
    public void oZ7qYn(Context context, String error, List permissionList, String screenName, String verticalName) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(verticalName);
        n1vNRFSd.qTUhfZ(screenName);
        n1vNRFSd.pIeOLUO0(error);
        n1vNRFSd.pfHToxF("Exception");
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // p497q7.KpPYc30
    public Long osx7Pl0E() {
        return GAJbYy.eszJ2B0a.zPJpxWz();
    }

    public final void q1ORKN(ArrayList events, String gtmEvent, Map map) {
        String string;
        if (events == null || events.size() <= 0) {
            map.put(gtmEvent, "");
            return;
        }
        Iterator it2 = events.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        int i10 = 1;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (i10 == 1) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                string = sb2.toString();
            }
            map.put(gtmEvent + string, str);
            i10++;
        }
    }

    @Override // p497q7.KpPYc30
    public boolean rjljd6i() {
        return net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.ceTXybVl();
    }

    @Override // p497q7.KpPYc30
    public void sendCustomEventWithMap(String str, Map map, Context context) {
        Intrinsics.checkNotNullParameter(str, "const");
        Intrinsics.checkNotNullParameter(map, "map");
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map, context);
    }

    @Override // p497q7.KpPYc30
    public void sendOpenScreenWithDeviceInfo(String screenName1, String screenName2, Context activity) {
        Intrinsics.checkNotNullParameter(screenName1, "screenName1");
        Intrinsics.checkNotNullParameter(screenName2, "screenName2");
        Intrinsics.checkNotNullParameter(activity, "activity");
        net.one97.paytm.gtm.LNd998w.wsnPLH(screenName1, screenName2, activity);
    }

    @Override // p497q7.KpPYc30
    public boolean zDWsfFRp() {
        return true;
    }
}
