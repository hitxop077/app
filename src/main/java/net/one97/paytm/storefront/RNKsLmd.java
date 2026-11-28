package net.one97.paytm.storefront;

import android.os.Build;
import android.text.TextUtils;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        public MY3jR(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String strOptString = json.optString("title");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.eszJ2B0a = strOptString;
            String strOptString2 = json.optString("subtitle");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            this.aXYSYCVY = strOptString2;
            String strOptString3 = json.optString("deeplink");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            this.eLbhX59K = strOptString3;
            String strOptString4 = json.optString("timestamp");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            this.zDWsfFRp = strOptString4;
            String strOptString5 = json.optString("date");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            this.ivfTYNl = strOptString5;
        }

        public final String aXYSYCVY() {
            return this.ivfTYNl;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final String ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    public final String aXYSYCVY(Map map) {
        long j10 = 0;
        String str = null;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String strZDWsfFRp = ((MY3jR) entry.getValue()).zDWsfFRp();
            if (strZDWsfFRp != null) {
                try {
                    long j11 = Long.parseLong(strZDWsfFRp);
                    if (j11 > j10) {
                        str = str2;
                        j10 = j11;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str;
    }

    public final void dUI84(Item item, String str, String str2, String str3) {
        if (str != null && str.length() != 0) {
            item.setmTitle(str);
            item.setItemType(SFConstants.ITEM_TYPE_TRAVEL_SD);
        }
        if (str2 != null && str2.length() != 0) {
            item.setItemSubtitle(str2);
        }
        if (str3 == null || str3.length() == 0) {
            return;
        }
        item.setmUrl(str3);
    }

    public final boolean eLbhX59K(String str, LocalDate localDate, DateTimeFormatter dateTimeFormatter) {
        if (Build.VERSION.SDK_INT < 26 || str == null || localDate == null || str.length() <= 0) {
            return true;
        }
        try {
            return eszJ2B0a(str, localDate, LocalDate.parse(str, dateTimeFormatter));
        } catch (Exception e10) {
            e10.getMessage();
            return true;
        }
    }

    public final boolean eszJ2B0a(String str, LocalDate localDate, LocalDate localDate2) {
        if (localDate != null && localDate2 != null && str != null && str.length() != 0 && Build.VERSION.SDK_INT >= 26) {
            if (!localDate2.isAfter(p440ob.AfGFIA.eszJ2B0a(localDate)) && localDate2.isBefore(p440ob.AfGFIA.eszJ2B0a(localDate))) {
                System.out.getClass();
                return false;
            }
            System.out.getClass();
        }
        return true;
    }

    public final ArrayList ivfTYNl(String str, View originalView) {
        Intrinsics.checkNotNullParameter(originalView, "originalView");
        if (str != null) {
            try {
                if (str.length() != 0) {
                    Map mapZDWsfFRp = zDWsfFRp(new JSONObject(str));
                    return osx7Pl0E(originalView.getItems(), mapZDWsfFRp, aXYSYCVY(mapZDWsfFRp), originalView);
                }
            } catch (Exception e10) {
                e10.getMessage();
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    public final ArrayList osx7Pl0E(List list, Map map, String str, View view) {
        DateTimeFormatter dateTimeFormatterOfPattern;
        LocalDate localDateNow;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return new ArrayList();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            localDateNow = LocalDate.now();
        } else {
            dateTimeFormatterOfPattern = null;
            localDateNow = null;
        }
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            Item item = (Item) list.get(i10);
            String tag = item.getTag();
            if (!TextUtils.isEmpty(tag)) {
                boolean zELbhX59K = true;
                if (StringsKt.equals(tag, str, true)) {
                    HashMap<Object, Object> stateMap = view.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                    stateMap.put("recent_travel_tab", Integer.valueOf(i10));
                }
                Intrinsics.checkNotNull(tag);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = tag.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                MY3jR mY3jR = (MY3jR) map.get(lowerCase);
                if (Build.VERSION.SDK_INT >= 26 && mY3jR != null) {
                    zELbhX59K = eLbhX59K(mY3jR.aXYSYCVY(), localDateNow, dateTimeFormatterOfPattern);
                }
                if (mY3jR != null && zELbhX59K) {
                    dUI84(item, mY3jR.ivfTYNl(), mY3jR.eLbhX59K(), mY3jR.eszJ2B0a());
                }
            }
            arrayList.add(item);
        }
        return arrayList;
    }

    public final Map zDWsfFRp(JSONObject jSONObject) {
        HashMap map = new HashMap();
        String[] strArr = {SFConstants.TAG_FLIGHT, SFConstants.TAG_TRAIN, SFConstants.TAG_BUS, SFConstants.TAG_HOTEL};
        for (int i10 = 0; i10 < 4; i10++) {
            String str = strArr[i10];
            if (jSONObject.has(str)) {
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                    Intrinsics.checkNotNull(jSONObject2);
                    map.put(str, new MY3jR(jSONObject2));
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }
}
