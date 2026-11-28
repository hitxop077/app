package net.one97.paytm.phoenix;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public static boolean aXYSYCVY;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final int eLbhX59K = 8;

    public final boolean aXYSYCVY(String str, String str2, Context context) {
        String strANB31q = p497q7.Lx1jI.aNB31q(context);
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        return eLbhX59K(strANB31q, str, str2);
    }

    public final String dUI84(Context context, Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("aId");
            HashMap mapUYRSwDm = PaytmPhoenixCommonUtil.eszJ2B0a.uYRSwDm();
            Objects.toString(mapUYRSwDm);
            if (mapUYRSwDm != null && mapUYRSwDm.containsKey(queryParameter)) {
                Object obj = mapUYRSwDm.get(queryParameter);
                LinkedTreeMap linkedTreeMap = obj instanceof LinkedTreeMap ? (LinkedTreeMap) obj : null;
                Objects.toString(linkedTreeMap);
                Object obj2 = linkedTreeMap != null ? linkedTreeMap.get("aid") : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = linkedTreeMap != null ? linkedTreeMap.get("minVer") : null;
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = linkedTreeMap != null ? linkedTreeMap.get("maxVer") : null;
                if (!aXYSYCVY(str2, obj4 instanceof String ? (String) obj4 : null, context)) {
                    return "";
                }
                String strOsx7Pl0E = osx7Pl0E(linkedTreeMap, uri);
                Map mapIvfTYNl = ivfTYNl(uri);
                Objects.toString(mapIvfTYNl);
                return zDWsfFRp(str, strOsx7Pl0E, mapIvfTYNl);
            }
            return "";
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return "";
        }
    }

    public final boolean eLbhX59K(String str, String str2, String str3) {
        if ((str2 != null && str2.length() != 0) || (str3 != null && str3.length() != 0)) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            int iIntValue2 = ((Number) arrayList.get(1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(2)).intValue();
            if (str2 != null && str3 != null) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new char[]{'.'}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it3 = listSplit$default2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it3.next())));
                }
                int iIntValue4 = ((Number) arrayList2.get(0)).intValue();
                int iIntValue5 = ((Number) arrayList2.get(1)).intValue();
                int iIntValue6 = ((Number) arrayList2.get(2)).intValue();
                List listSplit$default3 = StringsKt.split$default((CharSequence) str3, new char[]{'.'}, false, 0, 6, (Object) null);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default3, 10));
                Iterator it4 = listSplit$default3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(Integer.valueOf(Integer.parseInt((String) it4.next())));
                }
                int iIntValue7 = ((Number) arrayList3.get(0)).intValue();
                int iIntValue8 = ((Number) arrayList3.get(1)).intValue();
                int iIntValue9 = ((Number) arrayList3.get(2)).intValue();
                if (iIntValue < iIntValue4 || iIntValue > iIntValue7) {
                    return false;
                }
                if (iIntValue == iIntValue4 && iIntValue2 < iIntValue5) {
                    return false;
                }
                if (iIntValue == iIntValue7 && iIntValue2 > iIntValue8) {
                    return false;
                }
                if (iIntValue == iIntValue4 && iIntValue2 == iIntValue5 && iIntValue3 < iIntValue6) {
                    return false;
                }
                return (iIntValue == iIntValue7 && iIntValue2 == iIntValue8 && iIntValue3 > iIntValue9) ? false : true;
            }
            if (str2 != null) {
                List listSplit$default4 = StringsKt.split$default((CharSequence) str2, new char[]{'.'}, false, 0, 6, (Object) null);
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default4, 10));
                Iterator it5 = listSplit$default4.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(Integer.valueOf(Integer.parseInt((String) it5.next())));
                }
                int iIntValue10 = ((Number) arrayList4.get(0)).intValue();
                int iIntValue11 = ((Number) arrayList4.get(1)).intValue();
                return iIntValue > iIntValue10 || (iIntValue == iIntValue10 && iIntValue2 > iIntValue11) || (iIntValue == iIntValue10 && iIntValue2 == iIntValue11 && iIntValue3 >= ((Number) arrayList4.get(2)).intValue());
            }
            if (str3 != null) {
                List listSplit$default5 = StringsKt.split$default((CharSequence) str3, new char[]{'.'}, false, 0, 6, (Object) null);
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default5, 10));
                Iterator it6 = listSplit$default5.iterator();
                while (it6.hasNext()) {
                    arrayList5.add(Integer.valueOf(Integer.parseInt((String) it6.next())));
                }
                int iIntValue12 = ((Number) arrayList5.get(0)).intValue();
                int iIntValue13 = ((Number) arrayList5.get(1)).intValue();
                int iIntValue14 = ((Number) arrayList5.get(2)).intValue();
                if (iIntValue >= iIntValue12 && ((iIntValue != iIntValue12 || iIntValue2 >= iIntValue13) && (iIntValue != iIntValue12 || iIntValue2 != iIntValue13 || iIntValue3 > iIntValue14))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final Uri eszJ2B0a(Context context, Uri deeplinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        String strDUI84 = dUI84(context, deeplinkData);
        int length = strDUI84.length();
        Object obj = strDUI84;
        if (length == 0) {
            obj = deeplinkData;
        }
        Objects.toString(obj);
        aXYSYCVY = !Intrinsics.areEqual(obj, deeplinkData.toString());
        if (!TextUtils.isEmpty(obj.toString())) {
            return Uri.parse(obj.toString());
        }
        Ac.HicDZW.zDWsfFRp(new Exception("Deeplink is null or empty. Original deeplink " + deeplinkData));
        return null;
    }

    public final Map ivfTYNl(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            String str = (String) obj;
            if (!Intrinsics.areEqual(str, "aId") && !Intrinsics.areEqual(str, "data")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            String queryParameter = uri.getQueryParameter(str2);
            Pair pair = queryParameter != null ? TuplesKt.to(str2, queryParameter) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return MapsKt.toMap(arrayList2);
    }

    public final void oZ7qYn(DeepLinkData deeplinkUri) {
        Intrinsics.checkNotNullParameter(deeplinkUri, "deeplinkUri");
        UjGBKKw.qLLw0g().eImdmIyv(deeplinkUri, "Aid modified " + aXYSYCVY);
    }

    public final String osx7Pl0E(LinkedTreeMap linkedTreeMap, Uri uri) {
        Object obj = linkedTreeMap != null ? linkedTreeMap.get("metaData") : null;
        LinkedTreeMap linkedTreeMap2 = obj instanceof LinkedTreeMap ? (LinkedTreeMap) obj : null;
        Objects.toString(linkedTreeMap2);
        if (linkedTreeMap2 == null || linkedTreeMap2.isEmpty()) {
            String queryParameter = uri.getQueryParameter("data");
            if (queryParameter != null) {
                return queryParameter;
            }
            return null;
        }
        String string = new JSONObject(linkedTreeMap2).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 0);
    }

    public final String zDWsfFRp(String str, String str2, Map map) {
        StringBuilder sb2 = new StringBuilder("paytmmp://mini-app?");
        sb2.append("aId=" + str);
        if (str2 != null && str2.length() != 0) {
            sb2.append("&data=" + str2);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                sb2.append("&" + ((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue()));
            }
        }
        sb2.append("&isMod=true");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
