package net.one97.paytm.recharge.common.utils;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ItX6BnZf {
    public static JSONObject ivfTYNl;
    public static CJROrderSummary zDWsfFRp;
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.recharge.common.utils.PGzD6265
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.rjljd6i();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.recharge.common.utils.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.oZ7qYn();
        }
    });
    public static ArrayList osx7Pl0E = new ArrayList();
    public static ArrayList dUI84 = new ArrayList();

    public static final HashMap oZ7qYn() {
        HashMap map = new HashMap();
        map.put("17", "mobile-prepaid");
        map.put("18", "DTH");
        map.put("19", p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_2);
        map.put("21", "mobile-postpaid");
        map.put("23", p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_2);
        map.put("26", "utility");
        map.put("75505", "utility");
        map.put(Ac.RFQ3AA8.GTM_WATER_CATEGORY_ID, "utility");
        map.put(p497q7.SFMiYa.GAS_CATEGORY_ID, "utility");
        map.put(p497q7.SFMiYa.CATEGORY_ID_GOOGLE_PLAY, "utility");
        map.put("1567805", "utility");
        map.put("123988", "utility");
        map.put(p497q7.SFMiYa.CYLINDER_CATEGORY_ID, "utility");
        map.put("131865", "utility");
        map.put("101950", "utility");
        map.put(p497q7.SFMiYa.CATEGORY_ID_EDUCATION, "utility");
        map.put("46006", "utility");
        map.put("107730", "utility");
        map.put("77409", "utility");
        map.put("100253", "utility");
        map.put("64739", "utility");
        map.put("75505", "utility");
        map.put("156705", "utility");
        map.put("37217", "utility");
        map.put("289829", "mymonthlypayment");
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            map.put("131651", "utility");
            map.put("106971", "utility");
            map.put("132343", "utility_donation");
            map.put("166260", "fastag-recharge");
            map.put("205763", "utility");
            map.put("93659", "utility");
            map.put("93590", "utility");
            map.put("93645", "challan");
            map.put("213935", "ottsubscription-recharge");
            return map;
        }
        map.put("132935", "utility");
        map.put("127781", "utility");
        map.put("205763", "utility");
        map.put("204854", "utility_donation");
        map.put("207075", "fastag-recharge");
        map.put("219876", "ottsubscription-recharge");
        map.put("262072", "mymonthlypayment");
        map.put("107730", "utility");
        map.put("101950", "utility");
        return map;
    }

    public static final HashMap rjljd6i() {
        HashMap map = new HashMap();
        map.put("17", "https://catalog.paytm.com/v1/mobile/mobile-prepaid/17");
        map.put("18", "https://catalog.paytm.com/v1/mobile/DTH/18");
        map.put("19", "https://catalog.paytm.com/v1/mobile/datacard-prepaid/19");
        map.put("21", "https://catalog.paytm.com/v1/mobile/mobile-postpaid/21");
        map.put("23", "https://catalog.paytm.com/v1/mobile/datacard-postpaid/23");
        map.put("26", "https://catalog.paytm.com/v1/mobile/getproductlist/26?group=brand");
        map.put("75505", "https://catalog.paytm.com/v1/mobile/getproductlist/75505?group=brand");
        map.put(Ac.RFQ3AA8.GTM_WATER_CATEGORY_ID, "https://catalog.paytm.com/v1//mobile/getproductlist/68869?group=brand");
        map.put(p497q7.SFMiYa.GAS_CATEGORY_ID, "https://catalog.paytm.com/v1/mobile/getproductlist/78640");
        map.put(p497q7.SFMiYa.CATEGORY_ID_GOOGLE_PLAY, "https://catalog.paytm.com/v1/mobile/getproductlist/99932?group=brand");
        map.put("1567805", "https://catalog.paytm.com/v2/mobile/getproductlist/156705");
        map.put("123988", "https://catalog.paytm.com/v2/mobile/getproductlist/123988");
        map.put("101950", "https://catalog.paytm.com/v1/mobile/getproductlist/101950");
        map.put(p497q7.SFMiYa.CATEGORY_ID_EDUCATION, "https://catalog.paytm.com/v1/mobile/getproductlist/46007?group=brand");
        map.put("46006", "https://catalog.paytm.com/v1/mobile/getproductlist/46006?group=brand");
        map.put("107730", "https://catalog.paytm.com/v2/mobile/getproductlist/107730");
        map.put("77409", "https://catalog.paytm.com/v1/mobile/getproductlist/77409?group=brand");
        map.put("100253", "https://catalog.paytm.com/v1/mobile/getproductlist/100253?group=brand");
        map.put("64739", "https://catalog.paytm.com/v1/mobile/getproductlist/64739?group=brand");
        map.put("75505", "https://catalog.paytm.com/v1/mobile/getproductlist/75505?group=brand");
        map.put("156705", "https://catalog.paytm.com/v2/mobile/getproductlist/156705");
        map.put(p497q7.SFMiYa.CYLINDER_CATEGORY_ID, "https://catalog.paytm.com/v2/mobile/getproductlist/166690");
        map.put("37217", "https://catalog.paytm.com/v1/mobile/getproductlist/37217");
        map.put("289829", "https://catalog.paytm.com/v1/mobile/getproductlist/289829");
        if (!StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            map.put("132935", "https://catalog.paytm.com/v2/mobile/getproductlist/132935");
            map.put("127781", "https://catalog.paytm.com/v2/mobile/getproductlist/127781");
            map.put("204854", "https://catalog.paytm.com/v1/mobile/getproductlist/204854");
            map.put("207075", "https://catalog.paytm.com/v1/mobile/getproductlist/207075");
            map.put("205763", "https://catalog.paytm.com/v1/mobile/getproductlist/205763");
            map.put("219876", "https://paytm.com/ott/v1/index.html");
            map.put("262072", "https://paytm.com/rentalservices/v1/index.html");
            map.put("107730", "https://catalog.paytm.com/v2/mobile/getproductlist/107730");
            map.put("101950", "https://catalog.paytm.com/v2/mobile/getproductlist/101950");
            return map;
        }
        map.put("131651", "https://catalog.paytm.com/v2/mobile/getproductlist/131651");
        map.put("106971", "https://catalog.paytm.com/v2/mobile/getproductlist/106971");
        map.put("132343", "https://catalog.paytm.com/v1/mobile/getproductlist/132343");
        map.put("166260", "https://catalog.paytm.com/v1/mobile/getproductlist/166260");
        map.put("205763", "https://catalog.paytm.com/v2/mobile/getproductlist/205763");
        map.put("93659", "https://catalog.paytm.com/v2/mobile/getproductlist/93659");
        map.put("93590", "https://catalog.paytm.com/v2/mobile/getproductlist/93590");
        map.put("93645", "https://catalog.paytm.com/v2/mobile/getproductlist/104154");
        map.put("213935", "https://staging.paytm.com/ott/v1/index.html");
        map.put("215903", "https://staging.paytm.com/rentalservices/v1/index.html");
        return map;
    }

    public final JSONObject dUI84() {
        return ivfTYNl;
    }

    public final ArrayList eLbhX59K() {
        return osx7Pl0E;
    }

    public final HashMap ivfTYNl() {
        return (HashMap) eLbhX59K.getValue();
    }

    public final CJROrderSummary osx7Pl0E() {
        return zDWsfFRp;
    }

    public final void qLLw0g(JSONObject jSONObject) {
        ivfTYNl = jSONObject;
    }

    public final HashMap zDWsfFRp() {
        return (HashMap) aXYSYCVY.getValue();
    }

    public final void zPJpxWz(CJROrderSummary cJROrderSummary) {
        zDWsfFRp = cJROrderSummary;
    }
}
