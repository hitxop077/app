package net.one97.storefront.mapper;

import android.net.Uri;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ \u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002JF\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002J$\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0018H\u0002¨\u0006\""}, d2 = {"Lnet/one97/storefront/mapper/JSONMapper;", "T", "", "<init>", "()V", "mapReqToResJson", "", "reqJson", "Lorg/json/JSONObject;", "resJson", "isForceDeeplink", "", "clazz", "Ljava/lang/Class;", "getItemJsonObject", "resObj", "reqMapArr", "Lorg/json/JSONArray;", "index", "", "getItems", "dataJSONArr", "mapping", "deeplinkUri", "", "itemDeeplinkArray", "getParsedDeeplink", "obj", "getMapping", "getPath", "getType", "raiseException", "", "msg", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JSONMapper<T> {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v6 */
    private final JSONObject getItemJsonObject(JSONObject resObj, JSONArray reqMapArr, int index) throws JSONException, JsonMapperException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        int length = reqMapArr.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length) {
            JSONObject jSONObject3 = reqMapArr.getJSONObject(i11);
            String string = jSONObject3.getString("type");
            int iOptInt = jSONObject3.optInt("index", i10);
            boolean zEquals = StringsKt.equals(string, "array", true);
            String string2 = jSONObject3.getString("path");
            Intrinsics.checkNotNull(string2);
            List listSplit$default = StringsKt.split$default((CharSequence) string2, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("invalid path ");
                sb2.append(string2);
                sb2.append(" for json ");
                jSONObject = resObj;
                sb2.append(jSONObject);
                raiseException(sb2.toString());
            } else {
                jSONObject = resObj;
            }
            int size = listSplit$default.size() - 1;
            JSONObject jSONObject4 = jSONObject;
            for (int i12 = i10; i12 < size; i12++) {
                jSONObject4 = jSONObject4.getJSONObject((String) listSplit$default.get(i12));
            }
            if (zEquals) {
                JSONObject jSONObject5 = jSONObject4.getJSONArray((String) listSplit$default.get(listSplit$default.size() - 1)).getJSONObject(iOptInt);
                JSONArray jSONArray = jSONObject3.getJSONArray("mapping");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                JSONObject itemJsonObject = getItemJsonObject(jSONObject5, jSONArray, iOptInt);
                Iterator<String> itKeys = itemJsonObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, itemJsonObject.get(next));
                }
            } else {
                String string3 = jSONObject3.getString("field");
                Intrinsics.checkNotNull(string3);
                List listSplit$default2 = StringsKt.split$default((CharSequence) string3, new String[]{"."}, false, 0, 6, (Object) null);
                String str = (String) listSplit$default2.get(i10);
                Object objOptJSONObject = jSONObject2.optJSONObject(str);
                if (objOptJSONObject == null) {
                    objOptJSONObject = new JSONObject();
                }
                if (listSplit$default2.size() > 1) {
                    int size2 = listSplit$default2.size() - 1;
                    ?? r13 = objOptJSONObject;
                    int i13 = 1;
                    while (i13 < size2) {
                        JSONObject jSONObjectOptJSONObject = r13.optJSONObject((String) listSplit$default2.get(i13));
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        r13.put((String) listSplit$default2.get(i13), jSONObjectOptJSONObject);
                        i13++;
                        r13 = jSONObjectOptJSONObject;
                    }
                    r13.put((String) listSplit$default2.get(listSplit$default2.size() - 1), jSONObject4.opt((String) listSplit$default.get(listSplit$default.size() - 1)));
                } else {
                    objOptJSONObject = jSONObject4.opt((String) listSplit$default.get(listSplit$default.size() - 1));
                }
                if (objOptJSONObject != null) {
                    jSONObject2.put(str, objOptJSONObject);
                }
            }
            i11++;
            i10 = 0;
        }
        return jSONObject2;
    }

    private final List<T> getItems(JSONArray dataJSONArr, JSONArray mapping, boolean isForceDeeplink, String deeplinkUri, JSONArray itemDeeplinkArray, Class<T> clazz) throws JSONException, JsonMapperException {
        Object arrayList = new ArrayList();
        if (dataJSONArr != null) {
            JSONArray jSONArray = new JSONArray();
            int length = dataJSONArr.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = dataJSONArr.getJSONObject(i10);
                Intrinsics.checkNotNull(jSONObject);
                JSONObject itemJsonObject = getItemJsonObject(jSONObject, mapping, 0);
                if (isForceDeeplink) {
                    itemJsonObject.put("url", getParsedDeeplink(jSONObject, deeplinkUri, itemDeeplinkArray));
                }
                jSONArray.put(itemJsonObject);
            }
            Type type = TypeToken.getParameterized(List.class, clazz).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            arrayList = new Gson().fromJson(jSONArray.toString(), type);
        }
        return (List) arrayList;
    }

    private final JSONArray getMapping(JSONObject reqJson) throws JSONException, JsonMapperException {
        if (!reqJson.has("mapping")) {
            raiseException("mapping missing in request");
        } else if (!(reqJson.get("mapping") instanceof JSONArray)) {
            raiseException("expected mapping to be JSONArray, found " + reqJson.get("mapping"));
        }
        JSONArray jSONArray = reqJson.getJSONArray("mapping");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        return jSONArray;
    }

    private final String getParsedDeeplink(JSONObject obj, String deeplinkUri, JSONArray itemDeeplinkArray) throws JSONException {
        Uri.Builder builderBuildUpon = Uri.parse(deeplinkUri).buildUpon();
        StringBuilder sb2 = new StringBuilder();
        if (obj != null && itemDeeplinkArray != null) {
            int length = itemDeeplinkArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = itemDeeplinkArray.getJSONObject(i10);
                if (i10 != 0) {
                    sb2.append("&");
                }
                sb2.append(jSONObject.getString("key"));
                sb2.append(SFMiYa.EQUAL_TO);
                if (jSONObject.optBoolean("mutable", false)) {
                    sb2.append(obj.optString(jSONObject.getString("value"), ""));
                } else {
                    sb2.append(jSONObject.getString("value"));
                }
            }
            builderBuildUpon.encodedQuery(sb2.toString());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final List<String> getPath(JSONObject reqJson) throws JSONException, JsonMapperException {
        if (!reqJson.has("path")) {
            raiseException("path missing in request");
        }
        String string = reqJson.getString("path");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.split$default((CharSequence) string, new String[]{"."}, false, 0, 6, (Object) null);
    }

    private final String getType(JSONObject reqJson) throws JSONException, JsonMapperException {
        if (!reqJson.has("type")) {
            raiseException("type missing in request");
        }
        String string = reqJson.getString("type");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void raiseException(String msg) throws JsonMapperException {
        if (msg == null) {
            msg = "";
        }
        throw new JsonMapperException(msg);
    }

    public final List<T> mapReqToResJson(JSONObject reqJson, JSONObject resJson, boolean isForceDeeplink, Class<T> clazz) throws JsonMapperException {
        Exception exc;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(reqJson, "reqJson");
        Intrinsics.checkNotNullParameter(resJson, "resJson");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<T> arrayList = new ArrayList<>();
        try {
            List<String> path = getPath(reqJson);
            String type = getType(reqJson);
            JSONArray mapping = getMapping(reqJson);
            boolean zEquals = StringsKt.equals(type, "array", true);
            if (path.size() <= 0) {
                return arrayList;
            }
            int size = path.size() - 1;
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    String str = path.get(i10);
                    if (str == null || str.length() == 0) {
                        raiseException("expecting non empty path parts, found empty for : " + path + ", index : " + i10);
                    } else if (resJson.has(path.get(i10)) && !(resJson.get(path.get(i10)) instanceof JSONObject)) {
                        raiseException("expecting JSONObject but found : " + resJson.get(path.get(i10)));
                    }
                    resJson = resJson.getJSONObject(path.get(i10));
                } catch (Exception e10) {
                    exc = e10;
                }
            }
            if (zEquals) {
                jSONArray = resJson.getJSONArray(path.get(path.size() - 1));
                Intrinsics.checkNotNull(jSONArray);
            } else {
                jSONArray = new JSONArray().put(resJson.getJSONObject(path.get(path.size() - 1)));
                Intrinsics.checkNotNull(jSONArray);
            }
            JSONArray jSONArray2 = jSONArray;
            String strOptString = reqJson.optString("item_deeplink_root");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            try {
                arrayList = getItems(jSONArray2, mapping, isForceDeeplink, strOptString, reqJson.optJSONArray("item_deeplink_arr"), clazz);
                arrayList.size();
                return arrayList;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        LogUtils.printStackTrace(exc);
        raiseException(exc.getMessage());
        return arrayList;
    }
}
