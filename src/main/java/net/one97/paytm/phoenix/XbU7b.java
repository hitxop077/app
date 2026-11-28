package net.one97.paytm.phoenix;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.phoenix.util.PhoenixDomainControlHelper;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final String aXYSYCVY(ArrayList arrayList, HashMap map) {
        Object obj;
        int i10 = 0;
        LinkedTreeMap linkedTreeMap = null;
        loop0: while (true) {
            String str = "";
            while (true) {
                if (i10 >= arrayList.size()) {
                    break loop0;
                }
                str = str + arrayList.get(i10);
                int i11 = i10 + 1;
                if (linkedTreeMap == null || linkedTreeMap.isEmpty()) {
                    if (map != null && map.containsKey(str)) {
                        obj = map.get(str);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                        break;
                    }
                    if (i11 < arrayList.size()) {
                        str = str + arrayList.get(i11);
                        i10 += 2;
                    } else {
                        i10 = i11;
                    }
                } else {
                    if (linkedTreeMap.containsKey(str)) {
                        obj = linkedTreeMap.get(str);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.internal.LinkedTreeMap<*, *>");
                        break;
                    }
                    if (i11 < arrayList.size()) {
                        str = str + arrayList.get(i11);
                        i10 += 2;
                    } else {
                        i10 = i11;
                    }
                }
            }
            linkedTreeMap = (LinkedTreeMap) obj;
            i10 += 2;
        }
        Object obj2 = linkedTreeMap != null ? linkedTreeMap.get("aid") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    public final HashMap eLbhX59K() {
        String strZPJpxWz = PhoenixDomainControlHelper.zPJpxWz(PhoenixDomainControlHelper.eszJ2B0a, null, 1, null);
        YcaGN.eszJ2B0a.eszJ2B0a("UHI Deeplink", "map from app manager json " + strZPJpxWz);
        Object objFromJson = new Gson().fromJson(strZPJpxWz, (Class<Object>) HashMap.class);
        if (objFromJson instanceof HashMap) {
            return (HashMap) objFromJson;
        }
        return null;
    }

    public final String eszJ2B0a(String deeplinkData, String str) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        byte[] bytes = ("{\"params\":\"?deeplink_data=" + URLEncoder.encode(deeplinkData, "UTF-8") + "\",\"sparams\" : { \"mergeParams\" : true }}").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String str2 = "paytmmp://mini-app?aId=" + str + "&data=" + Base64.encodeToString(bytes, 0) + "&source=External_Deeplink";
        YcaGN.eszJ2B0a.eszJ2B0a("UHI Deeplink", "deeplink created " + str2);
        return str2;
    }

    public final String ivfTYNl(Context context, String deeplinkData) {
        String host;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        if (deeplinkData.length() > 0 && Uri.parse(deeplinkData).getHost() != null && (host = Uri.parse(deeplinkData).getHost()) != null && host.equals("phr.abdm.gov.in") && UjGBKKw.qLLw0g().ivfTYNl(context, deeplinkData)) {
            UjGBKKw.qLLw0g().jAM6dcNA(context, deeplinkData);
            return "";
        }
        HashMap mapELbhX59K = eLbhX59K();
        ArrayList arrayListZDWsfFRp = zDWsfFRp(deeplinkData);
        if (arrayListZDWsfFRp.isEmpty()) {
            return "";
        }
        String strAXYSYCVY = aXYSYCVY(arrayListZDWsfFRp, mapELbhX59K);
        return !TextUtils.isEmpty(strAXYSYCVY) ? eszJ2B0a(deeplinkData, strAXYSYCVY) : "";
    }

    public final ArrayList zDWsfFRp(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            URI uri = new URI(str);
            String path = uri.getPath();
            String host = uri.getHost();
            String scheme = uri.getScheme();
            if (!TextUtils.isEmpty(scheme)) {
                arrayList.add(scheme);
                arrayList.add("://");
            }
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
            YcaGN.eszJ2B0a.eszJ2B0a("UHI Deeplink", "getUrlComponents " + e10.getMessage());
            return new ArrayList();
        }
    }
}
