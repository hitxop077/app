package net.one97.paytm.phoenix;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.internal.LinkedTreeMap;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final String aXYSYCVY = SFMiYa.class.getSimpleName();
    public static final String eLbhX59K = "__h5_universal_link__";
    public static final String zDWsfFRp = "paytminsurance.co.in";
    public static final String ivfTYNl = "h5_universal_miniapp_map";
    public static final String osx7Pl0E = "universal_applink_flow";
    public static final Gson dUI84 = new GsonBuilder().disableHtmlEscaping().create();
    public static final String oZ7qYn = "noapp";
    public static final int rjljd6i = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public LinkedTreeMap dUI84;
        public String eLbhX59K;
        public Boolean eszJ2B0a;
        public LinkedTreeMap ivfTYNl;
        public String osx7Pl0E;
        public LinkedTreeMap zDWsfFRp;

        public final LinkedTreeMap aXYSYCVY() {
            return this.dUI84;
        }

        public final String dUI84() {
            return this.osx7Pl0E;
        }

        public final LinkedTreeMap eLbhX59K() {
            return this.ivfTYNl;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public final Boolean ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final void oZ7qYn(String str) {
            this.aXYSYCVY = str;
        }

        public final LinkedTreeMap osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public final String zDWsfFRp() {
            return this.eLbhX59K;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(LinkedTreeMap config) {
            Intrinsics.checkNotNullParameter(config, "config");
            V v10 = config.get(DxFIWmn.oIKx);
            this.eszJ2B0a = v10 instanceof Boolean ? (Boolean) v10 : null;
            V v11 = config.get("aid");
            this.aXYSYCVY = v11 instanceof String ? (String) v11 : null;
            V v12 = config.get("deeplink");
            this.eLbhX59K = v12 instanceof String ? (String) v12 : null;
            V v13 = config.get("paths");
            this.zDWsfFRp = v13 instanceof LinkedTreeMap ? (LinkedTreeMap) v13 : null;
            V v14 = config.get("data");
            this.ivfTYNl = v14 instanceof LinkedTreeMap ? (LinkedTreeMap) v14 : null;
            V v15 = config.get("source");
            this.osx7Pl0E = v15 instanceof String ? (String) v15 : null;
            V v16 = config.get("custom");
            this.dUI84 = v16 instanceof LinkedTreeMap ? (LinkedTreeMap) v16 : null;
        }
    }

    public final String aXYSYCVY(URI uri, MY3jR mY3jR, ArrayList urlComponentsArray) {
        String strEszJ2B0a;
        String strOsx7Pl0E;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(urlComponentsArray, "urlComponentsArray");
        if (mY3jR == null || (strEszJ2B0a = mY3jR.eszJ2B0a()) == null || strEszJ2B0a.length() == 0) {
            return "";
        }
        String host = uri.getHost();
        String str = zDWsfFRp;
        if (Intrinsics.areEqual(host, str)) {
            strOsx7Pl0E = zDWsfFRp(uri, urlComponentsArray);
        } else {
            Uri uri2 = Uri.parse(uri.toString());
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            strOsx7Pl0E = osx7Pl0E(uri2, mY3jR);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("paytmmp://mini-app?aId=");
        sb2.append(strEszJ2B0a);
        sb2.append("&data=");
        sb2.append(strOsx7Pl0E);
        if (p480pl.MY3jR.mTWLV()) {
            Intrinsics.areEqual(str, uri.getHost());
        }
        Uri.Builder builderBuildUpon = Uri.parse("paytmmp://mini-app?aId=" + strEszJ2B0a + "&data=" + strOsx7Pl0E).buildUpon();
        String strDUI84 = mY3jR.dUI84();
        if (strDUI84 == null) {
            strDUI84 = osx7Pl0E;
        }
        if (strDUI84.length() != 0) {
            builderBuildUpon.appendQueryParameter("source", strDUI84);
        }
        LinkedTreeMap linkedTreeMapAXYSYCVY = mY3jR.aXYSYCVY();
        if (linkedTreeMapAXYSYCVY != null && !linkedTreeMapAXYSYCVY.isEmpty()) {
            Iterator it2 = linkedTreeMapAXYSYCVY.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                builderBuildUpon.appendQueryParameter((String) key, entry.getValue().toString());
            }
        }
        Objects.toString(builderBuildUpon);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Pair dUI84(ArrayList urlComponentsArray, HashMap map) {
        Intrinsics.checkNotNullParameter(urlComponentsArray, "urlComponentsArray");
        int i10 = 0;
        MY3jR mY3jR = null;
        MY3jR mY3jR2 = null;
        while (true) {
            String str = "";
            while (i10 < urlComponentsArray.size()) {
                str = str + urlComponentsArray.get(i10);
                int i11 = i10 + 1;
                if (mY3jR2 != null) {
                    LinkedTreeMap linkedTreeMapOsx7Pl0E = mY3jR2.osx7Pl0E();
                    if (linkedTreeMapOsx7Pl0E != null && linkedTreeMapOsx7Pl0E.containsKey(str)) {
                        LinkedTreeMap linkedTreeMapOsx7Pl0E2 = mY3jR2.osx7Pl0E();
                        Object obj = linkedTreeMapOsx7Pl0E2 != null ? linkedTreeMapOsx7Pl0E2.get(str) : null;
                        LinkedTreeMap linkedTreeMap = obj instanceof LinkedTreeMap ? (LinkedTreeMap) obj : null;
                        if (linkedTreeMap != null) {
                            mY3jR2 = new MY3jR(linkedTreeMap);
                            if (linkedTreeMap.containsKey("aid")) {
                                mY3jR = mY3jR2;
                            }
                            i10 += 2;
                        }
                    } else if (i11 < urlComponentsArray.size()) {
                        str = str + urlComponentsArray.get(i11);
                        i10 += 2;
                    }
                    i10 = i11;
                } else if (map != null && map.containsKey(str)) {
                    Object obj2 = map.get(str);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                    LinkedTreeMap linkedTreeMap2 = (LinkedTreeMap) obj2;
                    MY3jR mY3jR3 = new MY3jR(linkedTreeMap2);
                    if (linkedTreeMap2.containsKey("aid")) {
                        mY3jR = mY3jR3;
                    }
                    i10 += 2;
                    mY3jR2 = mY3jR3;
                } else if (i11 < urlComponentsArray.size()) {
                    str = str + urlComponentsArray.get(i11);
                    i10 += 2;
                } else {
                    i10 = i11;
                }
            }
            return new Pair(mY3jR, mY3jR2);
        }
    }

    public final String eLbhX59K(Context context, URI uri, ArrayList arrayList, HashMap map) {
        Pair pairDUI84 = dUI84(arrayList, map);
        Objects.toString(pairDUI84);
        MY3jR mY3jR = (MY3jR) pairDUI84.getSecond();
        if (mY3jR != null ? Intrinsics.areEqual(mY3jR.ivfTYNl(), Boolean.TRUE) : false) {
            Uri uri2 = Uri.parse(uri.toString());
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            rjljd6i(context, uri2);
            return "";
        }
        MY3jR mY3jR2 = (MY3jR) pairDUI84.getSecond();
        if ((mY3jR2 != null ? mY3jR2.eszJ2B0a() : null) != null) {
            Objects.toString(pairDUI84.getSecond());
            return aXYSYCVY(uri, (MY3jR) pairDUI84.getSecond(), arrayList);
        }
        MY3jR mY3jR3 = (MY3jR) pairDUI84.getSecond();
        if ((mY3jR3 != null ? mY3jR3.zDWsfFRp() : null) != null) {
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, eszJ2B0a(uri, pairDUI84), null, null, 8, null);
            return "";
        }
        MY3jR mY3jR4 = (MY3jR) pairDUI84.getFirst();
        if ((mY3jR4 != null ? mY3jR4.eszJ2B0a() : null) == null) {
            return "";
        }
        MY3jR mY3jR5 = (MY3jR) pairDUI84.getSecond();
        if (mY3jR5 != null) {
            MY3jR mY3jR6 = (MY3jR) pairDUI84.getFirst();
            mY3jR5.oZ7qYn(mY3jR6 != null ? mY3jR6.eszJ2B0a() : null);
        }
        return aXYSYCVY(uri, (MY3jR) pairDUI84.getSecond(), arrayList);
    }

    public final String eszJ2B0a(URI uri, Pair pair) {
        MY3jR mY3jR = (MY3jR) pair.getSecond();
        String strZDWsfFRp = mY3jR != null ? mY3jR.zDWsfFRp() : null;
        Objects.toString(pair.getSecond());
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0 || StringsKt.startsWith$default(strZDWsfFRp, "http", false, 2, (Object) null) || StringsKt.startsWith$default(strZDWsfFRp, "https", false, 2, (Object) null)) {
            return "";
        }
        String string = Uri.parse(strZDWsfFRp).buildUpon().appendQueryParameter(eLbhX59K, uri.toString()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final HashMap ivfTYNl() {
        Object objFromJson = new Gson().fromJson(PhoenixDomainControlHelper.eszJ2B0a.rjljd6i(ivfTYNl), (Class<Object>) HashMap.class);
        if (objFromJson instanceof HashMap) {
            return (HashMap) objFromJson;
        }
        return null;
    }

    public final ArrayList oZ7qYn(URI uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String host = uri.getHost();
        String path = uri.getPath();
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(host)) {
                Intrinsics.checkNotNull(host);
                if (StringsKt.contains$default((CharSequence) host, (CharSequence) ".", false, 2, (Object) null)) {
                    List listSplit$default = StringsKt.split$default((CharSequence) host, new String[]{"."}, false, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                    List listAsMutableList = TypeIntrinsics.asMutableList(listSplit$default);
                    int size = listAsMutableList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        arrayList.add(listAsMutableList.get(i10));
                        arrayList.add(".");
                    }
                    Intrinsics.checkNotNull(arrayList.remove(arrayList.size() - 1));
                } else {
                    arrayList.add(host);
                }
            }
            if (!TextUtils.isEmpty(path)) {
                Intrinsics.checkNotNull(path);
                List listSplit$default2 = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
                Intrinsics.checkNotNull(listSplit$default2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                List listAsMutableList2 = TypeIntrinsics.asMutableList(listSplit$default2);
                listAsMutableList2.remove(0);
                int size2 = listAsMutableList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayList.add("/");
                    arrayList.add(listAsMutableList2.get(i11));
                }
            }
            return arrayList;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("INS Deeplink", "getUrlComponents " + e10.getMessage());
            return null;
        }
    }

    public final String osx7Pl0E(Uri uri, MY3jR mY3jR) {
        LinkedTreeMap linkedTreeMapELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        Map mapQLLw0g = qLLw0g(uri, linkedTreeMapELbhX59K != null ? linkedTreeMapELbhX59K : null);
        mapQLLw0g.put(eLbhX59K, uri.toString());
        mapQLLw0g.toString();
        String json = dUI84.toJson(mapQLLw0g);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final Map qLLw0g(Uri uri, LinkedTreeMap linkedTreeMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedTreeMap linkedTreeMap2 = (LinkedTreeMap) (linkedTreeMap != null ? linkedTreeMap.get("sparams") : null);
        if (linkedTreeMap2 != null && !linkedTreeMap2.isEmpty()) {
            linkedHashMap.put("sparams", dUI84.toJson(linkedTreeMap2));
        }
        String str = eLbhX59K + p497q7.SFMiYa.EQUAL_TO + Uri.encode(uri.toString());
        Object obj = linkedTreeMap != null ? linkedTreeMap.get("params") : null;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("params", str2);
        }
        if (str.length() > 0) {
            if (str2 != null && str2.length() != 0) {
                str = str2 + "&" + str;
            }
            linkedHashMap.put("params", str);
        }
        return linkedHashMap;
    }

    public final void rjljd6i(Context context, Uri uri) {
        List listEmptyList;
        Objects.toString(uri);
        if (context != null) {
            try {
                if (Build.VERSION.SDK_INT < 33) {
                    Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
                    intentMakeMainSelectorActivity.setData(uri);
                    context.startActivity(intentMakeMainSelectorActivity);
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (listEmptyList = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L))) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Objects.toString(listEmptyList);
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    String str = ((ResolveInfo) it2.next()).activityInfo.packageName;
                    if (!Intrinsics.areEqual(str, context.getApplicationContext().getPackageName())) {
                        intent.setPackage(str);
                        context.startActivity(intent);
                        return;
                    }
                }
                String str2 = aXYSYCVY;
                PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
                n1vNRFSd.tV9jQB5(str2);
                n1vNRFSd.pIeOLUO0("intent not resolvable, browser not found");
                PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
            } catch (Exception e10) {
                e10.getMessage();
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public final String zDWsfFRp(URI uri, ArrayList arrayList) {
        String strSubstring;
        String path = uri.getPath();
        String str = "";
        if (path == null || path.length() == 0 || path.length() <= 0) {
            strSubstring = "";
        } else {
            strSubstring = path.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String query = uri.getQuery();
        if (query != null && query.length() != 0) {
            str = "?" + query;
        }
        byte[] bytes = ("{\"params\":\"" + str + "\",\"path\" :\"" + strSubstring + "\", \"sparams\" : { \"mergeParams\" : true ,\"pullRefresh\" : false, \"canPullDown\" : false,\"showTitleBar\": " + ((arrayList.contains("life-product") || arrayList.contains("health-product") || arrayList.contains("motor")) ? false : true) + "}}").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String zPJpxWz(Context context, String mDeepLink) {
        Intrinsics.checkNotNullParameter(mDeepLink, "mDeepLink");
        HashMap mapIvfTYNl = ivfTYNl();
        URI uri = new URI(mDeepLink);
        ArrayList arrayListOZ7qYn = oZ7qYn(uri);
        if (arrayListOZ7qYn == null || arrayListOZ7qYn.isEmpty()) {
            return "";
        }
        arrayListOZ7qYn.toString();
        return eLbhX59K(context, uri, arrayListOZ7qYn, mapIvfTYNl);
    }
}
