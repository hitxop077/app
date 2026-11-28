package net.one97.paytm.storefront;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.one97.paytm.R;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SfUPILiteUtils {
    public static String dUI84(String str) {
        try {
            long j10 = (long) Double.parseDouble(str);
            NumberFormat numberInstance = NumberFormat.getNumberInstance(new Locale("en", "IN"));
            numberInstance.setMaximumFractionDigits(0);
            return numberInstance.format(j10);
        } catch (NumberFormatException unused) {
            return str;
        }
    }

    public static List zDWsfFRp(List list) {
        Gson mGson = SFGsonUtils.INSTANCE.getMGson();
        return (List) mGson.fromJson(mGson.toJson(list), new TypeToken<List<View>>() { // from class: net.one97.paytm.storefront.SfUPILiteUtils.1
        }.getType());
    }

    public Item.LayoutData aXYSYCVY(Item item, String str) {
        Item.LayoutData layout = item.getLayout() != null ? item.getLayout() : new Item.LayoutData();
        layout.setmLabel(str);
        return layout;
    }

    public List bsO5Vo(ArrayList arrayList, String str) {
        ArrayList arrayListC1pvtY = c1pvtY(arrayList, str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayListC1pvtY);
        return arrayList2;
    }

    public final ArrayList c1pvtY(ArrayList arrayList, String str) {
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String tag = ((Item) arrayList.get(i10)).getTag();
            if (!hashSet.contains(tag)) {
                if (tag != null && SFConstants.UPI_TICKER.equalsIgnoreCase(str) && SFConstants.UPI_TICKER.equalsIgnoreCase(str) && Bv3FS.eszJ2B0a.zDWsfFRp().contains(tag)) {
                    arrayList2.add((Item) arrayList.get(i10));
                }
                if (tag != null && tag.equalsIgnoreCase(SFConstants.LINK_ACCOUNT)) {
                    hashSet.add(tag);
                    arrayList2.add((Item) arrayList.get(i10));
                } else if (tag != null && tag.equalsIgnoreCase("title")) {
                    hashSet.add(tag);
                    arrayList2.add((Item) arrayList.get(i10));
                } else if (tag == null && SFConstants.UPI_TICKER.equalsIgnoreCase(str)) {
                    ((Item) arrayList.get(i10)).getmName();
                    arrayList2.add((Item) arrayList.get(i10));
                }
            }
        }
        return arrayList2;
    }

    public boolean eLbhX59K(JSONObject jSONObject) {
        return rjljd6i(jSONObject) != null;
    }

    public final Item eszJ2B0a(Item item, String str) {
        if (!TextUtils.isEmpty(str)) {
            item.setmImageUrl(str);
        }
        return item;
    }

    public List ivfTYNl(boolean z10, boolean z11, ArrayList arrayList, String str, String str2, boolean z12, Context context, boolean z13, String str3, String str4, String str5) {
        String str6 = str2;
        Objects.toString(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (str6.equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) || str6.isEmpty()) {
            arrayList2.addAll(c1pvtY(arrayList, str5));
            return arrayList2;
        }
        HashSet hashSet = new HashSet();
        int i10 = 0;
        boolean zBooleanValue = false;
        Item item = null;
        int size = -1;
        String strDUI84 = str;
        while (i10 < arrayList.size()) {
            String tag = ((Item) arrayList.get(i10)).getTag();
            if (!hashSet.contains(tag)) {
                if (!TextUtils.isEmpty(tag)) {
                    hashSet.add(tag);
                    if (SFConstants.UPI_TICKER.equalsIgnoreCase(str5) && SFConstants.UPI_TICKER.equalsIgnoreCase(str5) && Bv3FS.eszJ2B0a.zDWsfFRp().contains(tag)) {
                        arrayList2.add((Item) arrayList.get(i10));
                    }
                    if (tag.equalsIgnoreCase("PRIMARY_VPA")) {
                        Pair pairUYRSwDm = uYRSwDm(arrayList, str6, i10);
                        arrayList2.add((Item) pairUYRSwDm.first);
                        zBooleanValue = ((Boolean) pairUYRSwDm.second).booleanValue();
                    } else if (tag.equalsIgnoreCase("bankbalance") && SFConstants.UPI_TICKER.equalsIgnoreCase(str5)) {
                        ((Item) arrayList.get(i10)).setLayout(aXYSYCVY((Item) arrayList.get(i10), str4));
                        arrayList2.add(eszJ2B0a((Item) arrayList.get(i10), str3));
                    } else if (tag.equalsIgnoreCase("title")) {
                        size = arrayList2.size();
                        arrayList2.add((Item) arrayList.get(i10));
                    } else if (z12) {
                        if (z10) {
                            if (StringUtils.isEmpty(strDUI84) && tag.equalsIgnoreCase("CHECK_BALANCE")) {
                                arrayList2.add((Item) arrayList.get(i10));
                            } else if (!StringUtils.isEmpty(strDUI84) && tag.equalsIgnoreCase("BALANCE")) {
                                Objects.toString(arrayList.get(i10));
                                if (yxejkub(strDUI84, (Item) arrayList.get(i10))) {
                                    ((Item) arrayList.get(i10)).getStateMap().put(SFConstants.SHOW_ANIMATION, Boolean.TRUE);
                                    item = (Item) arrayList.get(i10);
                                } else {
                                    ((Item) arrayList.get(i10)).getStateMap().put(SFConstants.SHOW_ANIMATION, Boolean.FALSE);
                                    item = null;
                                }
                                strDUI84 = dUI84(strDUI84);
                                ((Item) arrayList.get(i10)).setLayout(aXYSYCVY((Item) arrayList.get(i10), context.getString(R.string.sf_upi_lite_price_container, strDUI84)));
                                arrayList2.add((Item) arrayList.get(i10));
                            }
                        } else if (!z11 && tag.equalsIgnoreCase("WAITLIST")) {
                            arrayList2.add((Item) arrayList.get(i10));
                        } else if (z11) {
                            if (z13 && tag.equalsIgnoreCase("REACTIVATE")) {
                                arrayList2.add((Item) arrayList.get(i10));
                            } else if (!z13 && tag.equalsIgnoreCase("ACTIVATE")) {
                                arrayList2.add((Item) arrayList.get(i10));
                            }
                        }
                    }
                } else if (SFConstants.UPI_TICKER.equalsIgnoreCase(str5)) {
                    ((Item) arrayList.get(i10)).getmName();
                    arrayList2.add((Item) arrayList.get(i10));
                }
            }
            i10++;
            str6 = str2;
        }
        if (zBooleanValue && item != null) {
            item.getStateMap().put(SFConstants.SHOW_ANIMATION, Boolean.FALSE);
        }
        if (size != -1 && arrayList2.size() > 2 && !SFConstants.UPI_TICKER.equalsIgnoreCase(str5)) {
            arrayList2.remove(size);
        }
        arrayList2.size();
        return arrayList2;
    }

    public String jAM6dcNA(String str, Item item) {
        Vf.MY3jR mY3jRIvfTYNl;
        String strAXYSYCVY;
        if (str == null || str.isEmpty() || item == null || item.getCustomProperties() == null || !item.getCustomProperties().containsKey("mask") || !item.getCustomProperties().getBoolean("mask") || (mY3jRIvfTYNl = Vf.AAnYcst.eszJ2B0a.ivfTYNl(str)) == null || (strAXYSYCVY = mY3jRIvfTYNl.aXYSYCVY()) == null) {
            return str;
        }
        item.setEventLabelGA("masked");
        return strAXYSYCVY;
    }

    public boolean mTWLV(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("status");
        return "EXPIRED".equalsIgnoreCase(strOptString) || "EXPIRED_PENDING".equalsIgnoreCase(strOptString);
    }

    public void n84TFkA9(IVerticalCallbackListener iVerticalCallbackListener) {
        iVerticalCallbackListener.onSuccess(new ArrayList());
    }

    public boolean oZ7qYn(JSONObject jSONObject) {
        return jSONObject.optBoolean("liteOnboardEligible");
    }

    public List osx7Pl0E(ArrayList arrayList, String str, String str2) {
        ArrayList arrayList2 = new ArrayList();
        if (str.equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) || str.isEmpty()) {
            arrayList2.addAll(c1pvtY(arrayList, str2));
            return arrayList2;
        }
        HashSet hashSet = new HashSet();
        int size = -1;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String tag = ((Item) arrayList.get(i10)).getTag();
            if (!hashSet.contains(tag)) {
                if (tag != null) {
                    hashSet.add(tag);
                    if (SFConstants.UPI_TICKER.equalsIgnoreCase(str2) && SFConstants.UPI_TICKER.equalsIgnoreCase(str2) && Bv3FS.eszJ2B0a.zDWsfFRp().contains(tag)) {
                        arrayList2.add((Item) arrayList.get(i10));
                    }
                    if (tag.equalsIgnoreCase("PRIMARY_VPA")) {
                        arrayList2.add((Item) uYRSwDm(arrayList, str, i10).first);
                        break;
                    }
                    if (tag.equalsIgnoreCase("bankbalance") && SFConstants.UPI_TICKER.equalsIgnoreCase(str2)) {
                        arrayList2.add((Item) arrayList.get(i10));
                    } else if (tag.equalsIgnoreCase("title")) {
                        size = arrayList2.size();
                        arrayList2.add((Item) arrayList.get(i10));
                    }
                } else if (SFConstants.UPI_TICKER.equalsIgnoreCase(str2)) {
                    ((Item) arrayList.get(i10)).getmName();
                    arrayList2.add((Item) arrayList.get(i10));
                }
            }
        }
        if (size != -1 && arrayList2.size() > 2 && !SFConstants.UPI_TICKER.equalsIgnoreCase(str2)) {
            arrayList2.remove(size);
        }
        arrayList2.size();
        return arrayList2;
    }

    public void oyaOvpOs(IVerticalCallbackListener iVerticalCallbackListener) {
        iVerticalCallbackListener.onSuccess(new ArrayList());
    }

    public String q1ORKN(JSONObject jSONObject) {
        try {
            return jSONObject.optString("last4digits", null);
        } catch (Exception unused) {
            return null;
        }
    }

    public String qLLw0g(JSONObject jSONObject) {
        try {
            return jSONObject.optString("logo-url", null);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean rJCQt16(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("lrnDetails");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optString("status").isEmpty()) {
            return false;
        }
        return jSONObjectOptJSONObject.optString("status").equalsIgnoreCase("ACTIVE");
    }

    public JSONObject rjljd6i(JSONObject jSONObject) {
        return jSONObject.optJSONObject("lrnDetails");
    }

    public List rtsRj(ArrayList arrayList, JSONObject jSONObject, String str, Context context, String str2) {
        boolean zRJCQt16;
        boolean zOZ7qYn;
        boolean z10;
        boolean zMTWLV;
        String str3;
        String strQ1ORKN;
        JSONArray jSONArrayOptJSONArray;
        try {
            Objects.toString(jSONObject);
            JSONObject jSONObjectRjljd6i = rjljd6i(jSONObject);
            if (jSONObjectRjljd6i != null) {
                zOZ7qYn = oZ7qYn(jSONObjectRjljd6i);
                zRJCQt16 = rJCQt16(jSONObject);
                zMTWLV = mTWLV(jSONObjectRjljd6i);
                z10 = true;
            } else {
                zRJCQt16 = false;
                zOZ7qYn = false;
                z10 = false;
                zMTWLV = false;
            }
            if (!SFConstants.UPI_TICKER.equalsIgnoreCase(str2) || (jSONArrayOptJSONArray = jSONObject.optJSONArray("accountDetails")) == null || jSONArrayOptJSONArray.length() <= 0) {
                str3 = null;
                strQ1ORKN = null;
            } else {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0);
                String strQLLw0g = qLLw0g(jSONObject2);
                strQ1ORKN = q1ORKN(jSONObject2);
                str3 = strQLLw0g;
            }
            uTIfLNK0(jSONObject);
            return ivfTYNl(zRJCQt16, zOZ7qYn, arrayList, str, uTIfLNK0(jSONObject), z10, context, zMTWLV, str3, strQ1ORKN, str2);
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return new ArrayList();
        }
    }

    public void sMxPLer(IVerticalCallbackListener iVerticalCallbackListener, ArrayList arrayList, String str) {
        iVerticalCallbackListener.onSuccess(bsO5Vo(arrayList, str));
    }

    public String uTIfLNK0(JSONObject jSONObject) {
        return jSONObject.optString("primaryVpa");
    }

    public final Pair uYRSwDm(ArrayList arrayList, String str, int i10) {
        Item item = (Item) arrayList.get(i10);
        item.getStateMap().put(SFConstants.UPI_LITE_PRIMARY_VPA, str);
        String strJAM6dcNA = jAM6dcNA(str, item);
        item.setLayout(aXYSYCVY((Item) arrayList.get(i10), strJAM6dcNA));
        if (strJAM6dcNA.endsWith(SDKConstants.AT_PAYTM) && !item.isCacheResponse() && item.getCta() != null && item.getCta().getLabel() != null && !item.getCta().getLabel().isEmpty()) {
            HashMap<Object, Object> stateMap = item.getStateMap();
            Boolean bool = Boolean.TRUE;
            stateMap.put(SFConstants.SHOW_ANIMATION, bool);
            return new Pair(item, bool);
        }
        HashMap<Object, Object> stateMap2 = item.getStateMap();
        Boolean bool2 = Boolean.FALSE;
        stateMap2.put(SFConstants.SHOW_ANIMATION, bool2);
        item.setCta(null);
        return new Pair(item, bool2);
    }

    public final boolean yxejkub(String str, Item item) {
        boolean z10;
        boolean z11;
        if (item != null && item.getCustomProperties() != null && !item.isCacheResponse()) {
            try {
                double d10 = Double.parseDouble(str);
                if (!item.getCustomProperties().containsKey(SFConstants.MAX_THRESHOLD) || item.getCta() == null || item.getCta().getLabel() == null || item.getCta().getLabel().isEmpty()) {
                    z10 = false;
                } else {
                    z10 = d10 < item.getCustomProperties().getDouble(SFConstants.MAX_THRESHOLD);
                    item.getStateMap().put(SFConstants.ADD_MONEY_ANIMATION, Boolean.valueOf(z10));
                }
                if (!item.getCustomProperties().containsKey(SFConstants.THRESHOLD) || item.getItemSubtitle() == null || item.getItemSubtitle().isEmpty()) {
                    z11 = false;
                } else {
                    z11 = d10 < item.getCustomProperties().getDouble(SFConstants.THRESHOLD);
                    item.getStateMap().put(SFConstants.LOW_BALANCE_ANIMATION, Boolean.valueOf(z11));
                }
                return z10 || z11;
            } catch (NumberFormatException e10) {
                e10.getLocalizedMessage();
            }
        }
        return false;
    }

    public List zPJpxWz(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            if (item.getTag() == null) {
                arrayList2.add(item);
            }
        }
        return arrayList2;
    }
}
