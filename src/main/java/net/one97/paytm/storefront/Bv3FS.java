package net.one97.paytm.storefront;

import android.text.TextUtils;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFCacheUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final HashSet aXYSYCVY = SetsKt.hashSetOf("PAYTM_FIRST_COINS", "PAYTM_GOLD_COINS", "CB_CHECKNOW", "GOLD_CHECKNOW");
    public static final int eLbhX59K = 8;

    public final ArrayList aXYSYCVY(ArrayList arrayList, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        SfUPILiteUtils sfUPILiteUtils = new SfUPILiteUtils();
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Item item = (Item) it2.next();
                item.getTag();
                Objects.toString(map);
                String str = item.mTag;
                if (str == null || !StringsKt.equals("PAYTM_FIRST_COINS", str, true) || TextUtils.isEmpty((CharSequence) map.get("PAYTM_FIRST_COINS"))) {
                    String str2 = item.mTag;
                    if (str2 != null && StringsKt.equals("CB_CHECKNOW", str2, true) && TextUtils.isEmpty((CharSequence) map.get("PAYTM_FIRST_COINS"))) {
                        item.toString();
                        arrayList2.add(item);
                    } else {
                        String str3 = item.mTag;
                        if (str3 == null || !StringsKt.equals("PAYTM_GOLD_COINS", str3, true) || TextUtils.isEmpty((CharSequence) map.get("PAYTM_GOLD_COINS"))) {
                            String str4 = item.mTag;
                            if (str4 != null && StringsKt.equals("GOLD_CHECKNOW", str4, true) && TextUtils.isEmpty((CharSequence) map.get("PAYTM_GOLD_COINS"))) {
                                item.toString();
                                arrayList2.add(item);
                            } else {
                                String str5 = item.mTag;
                                if (str5 == null || !aXYSYCVY.contains(str5)) {
                                    arrayList2.add(item);
                                }
                            }
                        } else {
                            Objects.toString(map.get("PAYTM_GOLD_COINS"));
                            item.toString();
                            item.setLayout(sfUPILiteUtils.aXYSYCVY(item, SfUPILiteUtils.dUI84((String) map.get("PAYTM_GOLD_COINS"))));
                            arrayList2.add(item);
                        }
                    }
                } else {
                    Objects.toString(map.get("PAYTM_FIRST_COINS"));
                    item.toString();
                    item.setLayout(sfUPILiteUtils.aXYSYCVY(item, SfUPILiteUtils.dUI84((String) map.get("PAYTM_FIRST_COINS"))));
                    arrayList2.add(item);
                }
            }
        }
        return arrayList2;
    }

    public final List eLbhX59K(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (StringsKt.equals(((Item) items.get(i10)).getTag(), "PAYTM_FIRST_COINS", true)) {
                ((Item) items.get(i10)).setmTitle((String) SFCacheUtils.INSTANCE.getVerticalData("PAYTM_FIRST_COINS"));
            } else if (StringsKt.equals(((Item) items.get(i10)).getTag(), "EXPIRYPOINTS", true)) {
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                Objects.toString(companion.getVerticalData("EXPIRYPOINTS"));
                ((Item) items.get(i10)).setmTitle((String) companion.getVerticalData("EXPIRYPOINTS"));
            } else if (StringsKt.equals(((Item) items.get(i10)).getTag(), "PAYTM_GOLD_COINS", true)) {
                SFCacheUtils.Companion companion2 = SFCacheUtils.INSTANCE;
                Objects.toString(companion2.getVerticalData("PAYTM_GOLD_COINS"));
                ((Item) items.get(i10)).setmTitle((String) companion2.getVerticalData("PAYTM_GOLD_COINS"));
            }
        }
        return items;
    }

    public final boolean eszJ2B0a(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return ivfTYNl(new JSONArray(new Gson().toJson(obj)));
        } catch (JSONException unused) {
            return false;
        }
    }

    public final HashSet zDWsfFRp() {
        return aXYSYCVY;
    }

    public final boolean ivfTYNl(JSONArray jSONArray) {
        String str = lOwuPvixBgDWa.uqukGckoKTjC;
        try {
            int length = jSONArray.length();
            boolean z10 = false;
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (Intrinsics.areEqual("PAYTM_FIRST_COINS", jSONObject.getString(str))) {
                        z10 = true;
                    }
                    if (Intrinsics.areEqual("EXPIRYPOINTS", jSONObject.getString(str))) {
                        z10 = true;
                    }
                    if (Intrinsics.areEqual("PAYTM_GOLD_COINS", jSONObject.getString(str))) {
                        z10 = true;
                    }
                } catch (JSONException unused) {
                    return z10;
                }
            }
            return z10;
        } catch (JSONException unused2) {
            return false;
        }
    }
}
