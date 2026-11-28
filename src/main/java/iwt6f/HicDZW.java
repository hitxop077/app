package iwt6f;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p524r4.SuggestionCacheConfig;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final HashMap aXYSYCVY = new HashMap();
    public static final HashMap eLbhX59K = new HashMap();
    public static final String zDWsfFRp = O5Z56VT6.q1ORKN().getPackageName();
    public static final SharedPreferences ivfTYNl = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
    public static final SharedPreferences osx7Pl0E = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final void aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = ivfTYNl;
            long j10 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j10 == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j10 > 604800) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }

    public static final ArrayList dUI84(Context context, Object obj) {
        HicDZW hicDZW;
        Class clsZDWsfFRp;
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            if (obj != null && (clsZDWsfFRp = (hicDZW = eszJ2B0a).zDWsfFRp(context, "com.android.vending.billing.IInAppBillingService")) != null && hicDZW.ivfTYNl(clsZDWsfFRp, "getPurchaseHistory") != null) {
                return hicDZW.eLbhX59K(hicDZW.osx7Pl0E(context, obj, "inapp"));
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final Object eszJ2B0a(Context context, IBinder iBinder) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            return eszJ2B0a.uYRSwDm(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final Map qLLw0g(Context context, ArrayList skuList, Object obj, boolean z10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(skuList, "skuList");
            Map mapMTWLV = eszJ2B0a.mTWLV(skuList);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = skuList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!mapMTWLV.containsKey(str)) {
                    arrayList.add(str);
                }
            }
            mapMTWLV.putAll(eszJ2B0a.q1ORKN(context, arrayList, obj, z10));
            return mapMTWLV;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final ArrayList rjljd6i(Context context, Object obj) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            HicDZW hicDZW = eszJ2B0a;
            return hicDZW.eLbhX59K(hicDZW.oZ7qYn(context, obj, "inapp"));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final ArrayList zPJpxWz(Context context, Object obj) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            HicDZW hicDZW = eszJ2B0a;
            return hicDZW.eLbhX59K(hicDZW.oZ7qYn(context, obj, "subs"));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public final ArrayList eLbhX59K(ArrayList arrayList) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor editorEdit = osx7Pl0E.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString(SFMiYa.FAV_PRODUCT_ID);
                    long j10 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j10 / 1000) <= SuggestionCacheConfig.DEFAULT_TTL_SECONDS && !Intrinsics.areEqual(osx7Pl0E.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    public final Method ivfTYNl(Class cls, String str) {
        Class[] clsArr;
        Method methodELbhX59K;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            HashMap map = aXYSYCVY;
            Method method = (Method) map.get(str);
            if (method != null) {
                return method;
            }
            Class TYPE = Integer.TYPE;
            switch (str) {
                case "getPurchases":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            if (clsArr == null) {
                methodELbhX59K = VVpVRy.eLbhX59K(cls, str, null);
            } else {
                VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                methodELbhX59K = VVpVRy.eLbhX59K(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            }
            if (methodELbhX59K != null) {
                map.put(str, methodELbhX59K);
            }
            return methodELbhX59K;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final Map mTWLV(ArrayList arrayList) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String sku = (String) it2.next();
                String string = ivfTYNl.getString(sku, null);
                if (string != null) {
                    List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{";"}, false, 2, 2, (Object) null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listSplit$default.get(0)) < 43200) {
                        Intrinsics.checkNotNullExpressionValue(sku, "sku");
                        linkedHashMap.put(sku, listSplit$default.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    public final ArrayList oZ7qYn(Context context, Object obj, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && yxejkub(context, obj, str)) {
                int size = 0;
                String string = null;
                while (true) {
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object objUYRSwDm = uYRSwDm(context2, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj2, new Object[]{3, zDWsfFRp, str, string});
                        if (objUYRSwDm == null) {
                            string = null;
                            if (size >= 30) {
                                break;
                            }
                            break;
                            break;
                        }
                        Bundle bundle = (Bundle) objUYRSwDm;
                        if (bundle.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                        if (size >= 30 || string == null) {
                            break;
                        }
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        btgy23u.MY3jR.aXYSYCVY(th, this);
                        return null;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    public final ArrayList osx7Pl0E(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (yxejkub(context, obj, str)) {
                int i10 = 0;
                String string = null;
                boolean z10 = false;
                do {
                    Object objUYRSwDm = uYRSwDm(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, zDWsfFRp, str, string, new Bundle()});
                    if (objUYRSwDm != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) objUYRSwDm;
                        if (bundle.getInt("RESPONSE_CODE") != 0 || (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) == null) {
                            string = null;
                        } else {
                            for (String str2 : stringArrayList) {
                                try {
                                    if (jCurrentTimeMillis - (new JSONObject(str2).getLong("purchaseTime") / 1000) > 1200) {
                                        z10 = true;
                                        break;
                                    }
                                    arrayList.add(str2);
                                    i10++;
                                } catch (JSONException unused) {
                                }
                            }
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        }
                    } else {
                        string = null;
                    }
                    if (i10 >= 30 || string == null) {
                        break;
                    }
                } while (!z10);
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final Map q1ORKN(Context context, ArrayList arrayList, Object obj, boolean z10) {
        int size;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                try {
                    Object objUYRSwDm = uYRSwDm(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, zDWsfFRp, z10 ? "subs" : "inapp", bundle});
                    if (objUYRSwDm != null) {
                        Bundle bundle2 = (Bundle) objUYRSwDm;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size() && (size = arrayList.size() - 1) >= 0) {
                                int i10 = 0;
                                while (true) {
                                    int i11 = i10 + 1;
                                    Object obj2 = arrayList.get(i10);
                                    Intrinsics.checkNotNullExpressionValue(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i10);
                                    Intrinsics.checkNotNullExpressionValue(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                    if (i11 > size) {
                                        break;
                                    }
                                    i10 = i11;
                                }
                            }
                            rJCQt16(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    btgy23u.MY3jR.aXYSYCVY(th, this);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th3) {
            th = th3;
            btgy23u.MY3jR.aXYSYCVY(th, this);
            return null;
        }
    }

    public final void rJCQt16(Map map) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = ivfTYNl.edit();
            for (Map.Entry entry : map.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final boolean uTIfLNK0(String skuDetail) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(skuDetail, "skuDetail");
            try {
                String strOptString = new JSONObject(skuDetail).optString("freeTrialPeriod");
                return strOptString != null && strOptString.length() > 0;
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final Object uYRSwDm(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodIvfTYNl;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Class clsZDWsfFRp = zDWsfFRp(context, str);
            if (clsZDWsfFRp == null || (methodIvfTYNl = ivfTYNl(clsZDWsfFRp, str2)) == null) {
                return null;
            }
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            return VVpVRy.ivfTYNl(clsZDWsfFRp, methodIvfTYNl, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean yxejkub(Context context, Object obj, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this) || obj == null) {
            return false;
        }
        try {
            try {
                Object objUYRSwDm = uYRSwDm(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, zDWsfFRp, str});
                return objUYRSwDm != null && ((Integer) objUYRSwDm).intValue() == 0;
            } catch (Throwable th2) {
                th = th2;
                btgy23u.MY3jR.aXYSYCVY(th, this);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Class zDWsfFRp(Context context, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            HashMap map = eLbhX59K;
            Class cls = (Class) map.get(str);
            if (cls != null) {
                return cls;
            }
            Class clsAXYSYCVY = VVpVRy.aXYSYCVY(context, str);
            if (clsAXYSYCVY == null) {
                return clsAXYSYCVY;
            }
            map.put(str, clsAXYSYCVY);
            return clsAXYSYCVY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }
}
