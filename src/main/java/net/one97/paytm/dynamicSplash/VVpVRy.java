package net.one97.paytm.dynamicSplash;

import android.content.Context;
import android.graphics.Color;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.AXWzg4r;
import com.airbnb.lottie.YcaGN;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFDateUtils;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import net.one97.storefront.view.util.TimerUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy {
    public static boolean ivfTYNl;
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static Pair aXYSYCVY = new Pair("splash_unknown", new JSONObject());
    public static MY3jR eLbhX59K = MY3jR.NOT_STARTED;
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.dynamicSplash.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VVpVRy.zPJpxWz();
        }
    });
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.dynamicSplash.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VVpVRy.yxejkub();
        }
    });
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public enum AAnYcst {
        NOT_STARTED,
        PENDING,
        SUCCESS,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NOT_STARTED,
        STARTED,
        RUNNING,
        FINISHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 {
        public final String aXYSYCVY;
        public final boolean eszJ2B0a;

        public RFQ3AA8(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "SkipButtonStyle(showSkip=" + this.eszJ2B0a + ", textColor=" + this.aXYSYCVY + ")";
        }
    }

    public static final void gOqrBax(com.airbnb.lottie.HicDZW hicDZW) {
        LogUtils.d(XbU7b.INSTANCE.aXYSYCVY(), "Lottie prewarming completed: " + hicDZW);
    }

    public static final void q1ORKN(Function1 function1, com.airbnb.lottie.HicDZW hicDZW) {
        eszJ2B0a.sgXstV("Lottie JSON is valid");
        function1.invoke(Boolean.TRUE);
    }

    public static /* synthetic */ boolean rrOpSI(VVpVRy vVpVRy, JSONObject jSONObject, int i10, int i11, long j10, long j11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            j10 = 0;
        }
        return vVpVRy.m7KrVcu(jSONObject, i10, i13, j10, (i12 & 16) != 0 ? System.currentTimeMillis() : j11);
    }

    public static final void uTIfLNK0(Function1 function1, Throwable th2) {
        function1.invoke(Boolean.FALSE);
    }

    public static final Unit wtGiK9b(JSONObject jSONObject, C6.AAnYcst aAnYcst, Item item, Context context, boolean z10) {
        if (z10) {
            VVpVRy vVpVRy = eszJ2B0a;
            vVpVRy.sgXstV("lottie downloaded successfully, going to save " + jSONObject);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            vVpVRy.htsFy(aAnYcst, string, item, AAnYcst.SUCCESS);
        } else {
            VVpVRy vVpVRy2 = eszJ2B0a;
            vVpVRy2.sgXstV("lottie downloaded failed, not saving");
            vVpVRy2.jAM6dcNA(context, "download_failed", item);
        }
        return Unit.INSTANCE;
    }

    public static final String yxejkub() {
        String string = new JSONObject().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String zPJpxWz() {
        String lowerCase = p763z6.AAnYcst.Provider.eszJ2B0a().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final Integer aNB31q(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return fIz14cTt(item, "launch_daily_frequency");
    }

    public final void akPTh9t(C6.AAnYcst aAnYcst) {
        aAnYcst.eTQUrp("launch_count", 0, false);
        aAnYcst.eTQUrp("daily_launch_count", 0, false);
        aAnYcst.nyeBEo("daily_launch_window_start_ms", 0L, false);
    }

    public final p562sd.HicDZW baBvqf(Context context, FragmentManager fragmentManager, int i10, boolean z10) {
        if (!fk0tr(context)) {
            sgXstV("Splash feature is disabled");
            return null;
        }
        if ("splash_invalid".equals(aXYSYCVY.getFirst())) {
            sgXstV("Invalid splash data, not showing splash");
            if (z10) {
                oqgjooY();
            }
            return null;
        }
        if ("splash_unknown".equals(aXYSYCVY.getFirst())) {
            sgXstV("splash data not init yet, initing  it now");
            hOK23P5(context, false);
        }
        if (!((String) aXYSYCVY.getFirst()).equals("lottie")) {
            sgXstV("Splash type not supported " + aXYSYCVY.getFirst());
            if (z10) {
                oqgjooY();
            }
            return null;
        }
        JSONObject jSONObject = (JSONObject) aXYSYCVY.getSecond();
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        int iRJCQt16 = aAnYcstEszJ2B0a.rJCQt16("launch_count", 0, false);
        boolean zJdF33N = jdF33N(jSONObject);
        int iRJCQt17 = zJdF33N ? aAnYcstEszJ2B0a.rJCQt16("daily_launch_count", 0, false) : 0;
        if (rrOpSI(this, jSONObject, iRJCQt16, iRJCQt17, zJdF33N ? aAnYcstEszJ2B0a.rtsRj("daily_launch_window_start_ms", 0L, false) : 0L, 0L, 16, null)) {
            sgXstV("Showing splash with data = " + jSONObject);
            XbU7b xbU7bIvfTYNl = XbU7b.INSTANCE.ivfTYNl(fragmentManager, i10, jSONObject);
            if (z10) {
                oqgjooY();
            }
            return xbU7bIvfTYNl;
        }
        sgXstV("Frequency cap reached (launch_count=" + iRJCQt16 + ", daily_launch_count=" + iRJCQt17 + "), not showing splash");
        rtsRj(context);
        if (z10) {
            oqgjooY();
        }
        return null;
    }

    public final JSONObject bsO5Vo(Context context) {
        String strBsO5Vo = CPitRVD.eszJ2B0a.eszJ2B0a(context).bsO5Vo("creative_data", eImdmIyv(), false);
        if (strBsO5Vo == null) {
            return null;
        }
        VVpVRy vVpVRy = eszJ2B0a;
        vVpVRy.sgXstV("data from pref = " + strBsO5Vo);
        return vVpVRy.oZ7qYn(strBsO5Vo);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    public final void bzHsCEa(Context context, String str, String str2, long j10, String str3, String str4, String str5, boolean z10, String str6, String str7, String str8, Integer num, Integer num2, Item item, View view) throws JSONException {
        Set set;
        List listSplit$default;
        view.setItemData(true);
        if (!"lottie".equals(str)) {
            jAM6dcNA(context, "response_invalid", item);
            sgXstV("Item type not recognised " + str);
            return;
        }
        if (str6 != null) {
            String lowerCase = str6.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || (listSplit$default = StringsKt.split$default((CharSequence) lowerCase, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                set = null;
            } else {
                set = CollectionsKt.toSet(listSplit$default);
            }
        } else {
            set = null;
        }
        Pair pairGA0EO = gA0EO(set);
        boolean zBooleanValue = ((Boolean) pairGA0EO.component1()).booleanValue();
        String str9 = (String) pairGA0EO.component2();
        if (zBooleanValue) {
            nyeBEo(context, str2 == null ? "" : str2, j10, str3 == null ? "" : str3, str4 == null ? "" : str4, str5 == null ? "" : str5, z10, str7 == null ? "" : str7, str8, num, num2, str, item, view);
            return;
        }
        jAM6dcNA(context, "device_class_invalid", item);
        sgXstV("Device class not matching, skipping splash data update " + str6 + " device = " + str9);
    }

    public final AAnYcst c1pvtY(C6.AAnYcst aAnYcst) {
        String strBsO5Vo = aAnYcst.bsO5Vo("creative_download_status", null, false);
        if (strBsO5Vo == null) {
            return AAnYcst.FAILED;
        }
        try {
            return AAnYcst.valueOf(strBsO5Vo);
        } catch (IllegalArgumentException unused) {
            return AAnYcst.FAILED;
        }
    }

    public final boolean ceTXybVl() {
        return ivfTYNl;
    }

    public final boolean cn2fu(JSONObject newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (!IJQvNt.aXYSYCVY(newData.optString("creative_url"))) {
            String strOptString = newData.optString("creative_url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (StringsKt.endsWith$default(strOptString, ".json", false, 2, (Object) null)) {
                String strOptString2 = newData.optString("creative_aspect_ratio");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (d3penA(strOptString2) && newData.optDouble("creative_duration", -1.0d) > 0.0d) {
                    String strOptString3 = newData.optString("creative_start_date");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    if (f4bPf(strOptString3, true)) {
                        if (!IJQvNt.aXYSYCVY(newData.optString("creative_end_date"))) {
                            String strOptString4 = newData.optString("creative_end_date");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            if (f4bPf(strOptString4, false)) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean d3penA(String optString) {
        Intrinsics.checkNotNullParameter(optString, "optString");
        List listSplit$default = StringsKt.split$default((CharSequence) optString, new String[]{SFMiYa.COLON}, false, 0, 6, (Object) null);
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            if (StringsKt.toIntOrNull((String) it2.next()) == null) {
                return false;
            }
        }
        return listSplit$default.size() == 2 && Integer.parseInt((String) listSplit$default.get(0)) > 0 && Integer.parseInt((String) listSplit$default.get(1)) > 0;
    }

    public final void dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        sgXstV("Clear data called");
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        htsFy(aAnYcstEszJ2B0a, eImdmIyv(), null, AAnYcst.FAILED);
        akPTh9t(aAnYcstEszJ2B0a);
    }

    public final boolean dhljW(boolean z10, boolean z11) {
        return z10 || z11;
    }

    public final String eImdmIyv() {
        return (String) osx7Pl0E.getValue();
    }

    public final long eTQUrp(String str) {
        return TimerUtils.INSTANCE.getTimeDifference(str);
    }

    public final boolean egsKh(JSONObject jSONObject, String str) {
        String strOptString;
        String str2 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("item_id", "")) == null) {
            strOptString = "";
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
        }
        return !Intrinsics.areEqual(strOptString, str2);
    }

    public final boolean f4bPf(String str, boolean z10) {
        Long lSfDateInUTCMillis = SFDateUtils.INSTANCE.sfDateInUTCMillis(str);
        if (lSfDateInUTCMillis == null || lSfDateInUTCMillis.longValue() <= 0) {
            return false;
        }
        return z10 || eTQUrp(str) > 0;
    }

    public final Integer fIz14cTt(Item item, String propertyKey) {
        int intOrDefault;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(propertyKey, "propertyKey");
        SFJsonObject customProperties = item.getCustomProperties();
        if (customProperties != null && customProperties.containsKey((Object) propertyKey) && (intOrDefault = customProperties.getIntOrDefault(propertyKey, -1)) > 0) {
            return Integer.valueOf(intOrDefault);
        }
        return null;
    }

    public final boolean fk0tr(Context context) {
        return true;
    }

    public final Pair gA0EO(Set set) {
        String lowerCase = p763z6.AAnYcst.Provider.eszJ2B0a().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Pair(Boolean.valueOf(set == null || set.isEmpty() || set.contains(lowerCase)), lowerCase);
    }

    public final void gbFHS2(MY3jR status) {
        Intrinsics.checkNotNullParameter(status, "status");
        eLbhX59K = status;
    }

    public final void hOK23P5(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!fk0tr(context)) {
            sgXstV("Splash feature is disabled");
            return;
        }
        Pair pairN84TFkA9 = n84TFkA9(context, z10);
        if (IJQvNt.aXYSYCVY((String) pairN84TFkA9.getFirst()) || pairN84TFkA9.getSecond() == null) {
            aXYSYCVY = new Pair("splash_invalid", new JSONObject());
            return;
        }
        Object first = pairN84TFkA9.getFirst();
        Object second = pairN84TFkA9.getSecond();
        Intrinsics.checkNotNull(second);
        aXYSYCVY = new Pair(first, second);
    }

    public final void htsFy(C6.AAnYcst aAnYcst, String str, Item item, AAnYcst aAnYcst2) {
        aAnYcst.wtGiK9b("creative_data", str, false);
        if (item != null) {
            aAnYcst.wtGiK9b("creative_item", SFGsonUtils.INSTANCE.toJson(item, true), false);
        } else {
            aAnYcst.wtGiK9b("creative_item", null, false);
        }
        oFBLnx7(aAnYcst, aAnYcst2);
    }

    public final void jAM6dcNA(Context context, String msg, Item item) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sgXstV("Firing creative reject  event");
        HashMap map = new HashMap();
        map.put("vertical_name", item != null ? item.getVerticalName() : null);
        map.put("view_id", item != null ? item.getParentId() : null);
        map.put("name", "/-" + (item != null ? item.getParentType() : null));
        map.put("id", item != null ? item.getmId() : null);
        map.put("screenName", item != null ? item.getVerticalName() : null);
        map.put("event_label", eszJ2B0a.sMxPLer());
        map.put("event_category", "ad_killed");
        map.put("event_action", msg);
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
    }

    public final void jNLC3lHE(Context context, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items = view.getItems();
        if (items != null && items.isEmpty()) {
            sgXstV("No items in view");
            return;
        }
        Item item = view.getItems().get(0);
        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
        Item item2 = item;
        SFJsonObject propertiesMap = view.getPropertiesMap();
        Intrinsics.checkNotNullExpressionValue(propertiesMap, "getPropertiesMap(...)");
        String videoUrl = item2.getVideoUrl();
        int intOrDefault = propertiesMap.getIntOrDefault("countdown_timer", -1);
        String string = propertiesMap.getString(SFConstants.ASPECT_RATIO);
        String string2 = propertiesMap.getString("display_time");
        String string3 = propertiesMap.getString("end_time");
        boolean z10 = propertiesMap.getBoolean("skip");
        String string4 = propertiesMap.getString("device_class");
        Item.LayoutData layout = item2.getLayout();
        String bgColor = layout != null ? layout.getBgColor() : null;
        Item.LayoutData layout2 = item2.getLayout();
        String labelColor = layout2 != null ? layout2.getLabelColor() : null;
        Integer numSVizei = sVizei(item2);
        Integer numANB31q = aNB31q(item2);
        if (SFUtils.INSTANCE.parseObject(propertiesMap.getString("disable_cache"))) {
            sgXstV("Deleting splash data");
            dUI84(context);
        } else {
            String itemType = item2.getItemType();
            Intrinsics.checkNotNullExpressionValue(itemType, "getItemType(...)");
            bzHsCEa(context, itemType, videoUrl, intOrDefault, string, string2, string3, z10, string4, bgColor, labelColor, numSVizei, numANB31q, item2, view);
        }
    }

    public final boolean jdF33N(JSONObject creative) {
        Intrinsics.checkNotNullParameter(creative, "creative");
        return myMyVU(creative) == null && rjljd6i(creative) != null;
    }

    public final void kOOHmYh(JSONObject creative, String str) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(creative, "creative");
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            creative.put("creative_skip_text_color", string);
        }
    }

    public final boolean m7KrVcu(JSONObject creative, int i10, int i11, long j10, long j11) {
        Intrinsics.checkNotNullParameter(creative, "creative");
        Integer numMyMyVU = myMyVU(creative);
        if (numMyMyVU != null) {
            if (!z3luKc(i10, numMyMyVU)) {
                return true;
            }
            sgXstV("Launch frequency cap reached (overall): launch_count=" + i10 + ", launch_frequency=" + numMyMyVU);
            return false;
        }
        Integer numRjljd6i = rjljd6i(creative);
        if (numRjljd6i == null) {
            return true;
        }
        int iUYRSwDm = uYRSwDm(i11, j10, j11);
        if (!z3luKc(iUYRSwDm, numRjljd6i)) {
            return true;
        }
        sgXstV("Launch frequency cap reached (daily): effective_daily_launch_count=" + iUYRSwDm + ", daily_launch_count=" + i11 + ", launch_daily_frequency=" + numRjljd6i + ", daily_window_start_ms=" + j10);
        return false;
    }

    public final MY3jR mK94T() {
        return eLbhX59K;
    }

    public final String mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBsO5Vo = CPitRVD.eszJ2B0a.eszJ2B0a(context).bsO5Vo("creative_item", "", false);
        return strBsO5Vo == null ? "" : strBsO5Vo;
    }

    public final Integer myMyVU(JSONObject creative) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(creative, "creative");
        if (creative.has("launch_frequency") && (iOptInt = creative.optInt("launch_frequency", -1)) > 0) {
            return Integer.valueOf(iOptInt);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (eTQUrp(r4) > 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair n84TFkA9(android.content.Context r10, boolean r11) throws org.json.JSONException {
        /*
            r9 = this;
            net.one97.paytm.utils.CPitRVD$MY3jR r0 = net.one97.paytm.utils.CPitRVD.eszJ2B0a
            C6.AAnYcst r0 = r0.eszJ2B0a(r10)
            net.one97.paytm.dynamicSplash.VVpVRy$AAnYcst r0 = r9.c1pvtY(r0)
            net.one97.paytm.dynamicSplash.VVpVRy$AAnYcst r1 = net.one97.paytm.dynamicSplash.VVpVRy.AAnYcst.SUCCESS
            r2 = 0
            java.lang.String r3 = ""
            if (r0 != r1) goto L8f
            org.json.JSONObject r0 = r9.bsO5Vo(r10)
            if (r0 == 0) goto L89
            java.lang.String r1 = "creative_start_date"
            boolean r4 = r0.has(r1)
            if (r4 == 0) goto L89
            java.lang.String r4 = "creative_end_date"
            boolean r5 = r0.has(r4)
            if (r5 == 0) goto L89
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r5 = r9.eTQUrp(r1)
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 >= 0) goto L76
            boolean r1 = p497q7.IJQvNt.aXYSYCVY(r4)
            if (r1 != 0) goto L4d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r5 = r9.eTQUrp(r4)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L76
        L4d:
            java.lang.String r1 = "data is valid, returning data from getCreativeData()"
            r9.sgXstV(r1)
            java.lang.String r1 = "creative_type"
            java.lang.String r1 = r0.getString(r1)
            if (r11 == 0) goto L70
            java.lang.String r11 = "Client has requested for pre-warming"
            r9.sgXstV(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r11 = "creative_url"
            java.lang.String r11 = r0.getString(r11)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            r9.yiLiUsMh(r10, r1, r11)
        L70:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r1, r0)
            return r10
        L76:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r0 = r9.eTQUrp(r4)
            int r11 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r11 > 0) goto L89
            java.lang.String r11 = "Expired data was found , clearing cache"
            r9.sgXstV(r11)
            r9.dUI84(r10)
        L89:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r3, r2)
            return r10
        L8f:
            java.lang.String r10 = "creative is marked dirty"
            r9.sgXstV(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r3, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.dynamicSplash.VVpVRy.n84TFkA9(android.content.Context, boolean):kotlin.Pair");
    }

    public final void nyeBEo(final Context context, String str, long j10, String str2, String str3, String str4, boolean z10, String str5, String str6, Integer num, Integer num2, String str7, final Item item, View view) throws JSONException {
        final C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        String str8 = item.getmId();
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("creative_url", str);
        jSONObject.put("creative_duration", j10);
        jSONObject.put("creative_aspect_ratio", str2);
        jSONObject.put("creative_start_date", str3);
        jSONObject.put("creative_end_date", str4);
        jSONObject.put("show_skip_button", z10);
        jSONObject.put("creative_bg_color", str5);
        eszJ2B0a.kOOHmYh(jSONObject, str6);
        jSONObject.put(SFConstants.CREATIVE_TYPE, str7);
        Long id2 = view.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        jSONObject.put("view_id", id2.longValue());
        jSONObject.put("ad_request_id", view.getAdRequestId());
        jSONObject.put("screen_name", view.getVerticalName());
        jSONObject.put("vertical_name", view.getVerticalName());
        jSONObject.put("view_type", view.getType());
        jSONObject.put("view_title", view.getTitle());
        jSONObject.put("item_id", str8 == null ? "" : str8);
        if (num != null) {
            jSONObject.put("launch_frequency", num.intValue());
        }
        if (num2 != null) {
            jSONObject.put("launch_daily_frequency", num2.intValue());
        }
        if (!cn2fu(jSONObject)) {
            sgXstV("data validation failed, rejecting " + jSONObject);
            jAM6dcNA(context, "response_invalid", item);
            return;
        }
        sgXstV("New Lottie data recieved : " + jSONObject);
        String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo("creative_data", eImdmIyv(), false);
        JSONObject jSONObjectOZ7qYn = oZ7qYn(strBsO5Vo);
        boolean zAreEqual = Intrinsics.areEqual(jSONObjectOZ7qYn != null ? jSONObjectOZ7qYn.optString("creative_url") : null, str);
        boolean z11 = !zAreEqual;
        boolean zEgsKh = egsKh(jSONObjectOZ7qYn, str8);
        sgXstV("url change status = " + z11 + " , data change status = " + (!Intrinsics.areEqual(strBsO5Vo, jSONObject.toString())) + ", adsMeta change status = " + item);
        ydGaB1bU(aAnYcstEszJ2B0a, z11, zEgsKh);
        if (!zAreEqual) {
            sgXstV("Since url is changed, downloading new lottie, will update this value on success");
            qLLw0g(context, str, new Function1() { // from class: net.one97.paytm.dynamicSplash.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VVpVRy.wtGiK9b(jSONObject, aAnYcstEszJ2B0a, item, context, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            sgXstV("Only data change detected, updating the data");
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            htsFy(aAnYcstEszJ2B0a, string, item, AAnYcst.SUCCESS);
        }
    }

    public final void oFBLnx7(C6.AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        aAnYcst.wtGiK9b("creative_download_status", aAnYcst2.name(), false);
    }

    public final JSONObject oZ7qYn(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(str != null ? new JSONObject(str) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            eszJ2B0a.sgXstV("Error parsing previous data: " + thM432exceptionOrNullimpl.getMessage());
        }
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
            eszJ2B0a.sgXstV("String data parsed successfully to JSON");
        }
        return (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public final void oqgjooY() {
        aXYSYCVY = new Pair("splash_unknown", new JSONObject());
        sgXstV("splash data reset");
    }

    public final String oyaOvpOs(String baseAdRequestId, int i10) {
        Intrinsics.checkNotNullParameter(baseAdRequestId, "baseAdRequestId");
        if (i10 <= 0 || baseAdRequestId.length() <= 0) {
            return baseAdRequestId;
        }
        return baseAdRequestId + "_" + i10;
    }

    public final p562sd.HicDZW pXVfQS(Context context, FragmentManager supportFragmentManager, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        ivfTYNl = false;
        p562sd.HicDZW hicDZWBaBvqf = baBvqf(context, supportFragmentManager, i10, z10);
        if (hicDZWBaBvqf == null) {
            return null;
        }
        ivfTYNl = true;
        eszJ2B0a.gbFHS2(MY3jR.STARTED);
        return hicDZWBaBvqf;
    }

    public final void qLLw0g(Context context, String str, final Function1 function1) {
        try {
            AXWzg4r.z3luKc(context, str, XbU7b.INSTANCE.aXYSYCVY()).zDWsfFRp(new YcaGN() { // from class: net.one97.paytm.dynamicSplash.Lx1jI
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    VVpVRy.q1ORKN(function1, (com.airbnb.lottie.HicDZW) obj);
                }
            }).eLbhX59K(new YcaGN() { // from class: net.one97.paytm.dynamicSplash.Bv3FS
                @Override // com.airbnb.lottie.YcaGN
                public final void onResult(Object obj) {
                    VVpVRy.uTIfLNK0(function1, (Throwable) obj);
                }
            });
        } catch (Exception unused) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final int rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CPitRVD.eszJ2B0a.eszJ2B0a(context).rJCQt16("launch_count", 0, false);
    }

    public final Integer rjljd6i(JSONObject creative) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(creative, "creative");
        if (creative.has("launch_daily_frequency") && (iOptInt = creative.optInt("launch_daily_frequency", -1)) > 0) {
            return Integer.valueOf(iOptInt);
        }
        return null;
    }

    public final void rtsRj(Context context) {
        String strMTWLV = mTWLV(context);
        jAM6dcNA(context, "frequency_cap", !IJQvNt.aXYSYCVY(strMTWLV) ? (Item) SFGsonUtils.INSTANCE.getPojoFromJsonWithoutCoroutine(strMTWLV, Item.class, true) : null);
    }

    public final String sMxPLer() {
        return (String) zDWsfFRp.getValue();
    }

    public final Integer sVizei(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return fIz14cTt(item, "launch_frequency");
    }

    public final String supclA(String str) {
        String string;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                try {
                    Color.parseColor(string);
                    return string;
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    public final int uYRSwDm(int i10, long j10, long j11) {
        if (j10 > 0 && j11 - j10 < BonusExtensionDefaults.MILLIS_PER_DAY) {
            return i10;
        }
        return 0;
    }

    public final void wZvYQ(Context context) {
        Long lValueOf;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
        JSONObject jSONObjectOZ7qYn = oZ7qYn(aAnYcstEszJ2B0a.bsO5Vo("creative_data", eImdmIyv(), false));
        boolean z10 = jSONObjectOZ7qYn != null && jdF33N(jSONObjectOZ7qYn);
        if (z10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jRtsRj = aAnYcstEszJ2B0a.rtsRj("daily_launch_window_start_ms", 0L, false);
            lValueOf = Long.valueOf(jRtsRj);
            Integer numValueOf2 = Integer.valueOf(aAnYcstEszJ2B0a.rJCQt16("daily_launch_count", 0, false));
            if (jRtsRj <= 0 || jCurrentTimeMillis - jRtsRj >= BonusExtensionDefaults.MILLIS_PER_DAY) {
                lValueOf = Long.valueOf(jCurrentTimeMillis);
                numValueOf2 = 0;
            }
            int iIntValue = numValueOf2.intValue() + 1;
            numValueOf = Integer.valueOf(iIntValue);
            aAnYcstEszJ2B0a.nyeBEo("daily_launch_window_start_ms", lValueOf.longValue(), false);
            aAnYcstEszJ2B0a.eTQUrp("daily_launch_count", iIntValue, false);
        } else {
            lValueOf = null;
            numValueOf = null;
        }
        int iRJCQt16 = aAnYcstEszJ2B0a.rJCQt16("launch_count", 0, false) + 1;
        aAnYcstEszJ2B0a.eTQUrp("launch_count", iRJCQt16, false);
        if (!z10) {
            sgXstV("Incremented launch_count=" + iRJCQt16 + " after splash visible (daily cap prefs not active)");
            return;
        }
        sgXstV("Incremented launch_count=" + iRJCQt16 + ", daily_launch_count=" + numValueOf + " (window_start=" + lValueOf + ") after splash visible");
    }

    public final void ydGaB1bU(C6.AAnYcst aAnYcst, boolean z10, boolean z11) {
        if (dhljW(z10, z11)) {
            akPTh9t(aAnYcst);
            sgXstV("Reset launch_count and daily launch caps (urlChanged=" + z10 + ", itemIdChanged=" + z11 + ")");
        }
    }

    public final String yiLiUsMh(Context context, String str, String str2) {
        if (!str.equals("lottie")) {
            sgXstV("Creative type not supported for prewarming");
            return "";
        }
        sgXstV("Prewarming lottie with url = " + str2);
        if (IJQvNt.aXYSYCVY(str2)) {
            return "";
        }
        AXWzg4r.fk0tr(context, str2).zDWsfFRp(new YcaGN() { // from class: net.one97.paytm.dynamicSplash.HicDZW
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                VVpVRy.gOqrBax((com.airbnb.lottie.HicDZW) obj);
            }
        });
        return str2;
    }

    public final boolean z3luKc(int i10, Integer num) {
        return num != null && i10 >= num.intValue();
    }

    public final RFQ3AA8 zlPyDfl(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return new RFQ3AA8(json.optBoolean("show_skip_button", false), supclA(json.optString("creative_skip_text_color", "")));
    }

    public final void sgXstV(String str) {
    }
}
