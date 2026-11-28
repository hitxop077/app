package net.one97.storefront.modal.sfcommon;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004:\u0001\u001fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002J\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0002J\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0002J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0015J\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001c2\u0006\u0010\t\u001a\u00020\u0002J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\u0002¨\u0006 "}, d2 = {"Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "<init>", "()V", "toString", "getString", "key", "getLongArray", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getInt", "", "getIntOrDefault", "defaultValue", "getDouble", "", "getBoolean", "", "getBooleanWithDefValue", "defValue", "getStringArray", "", "(Ljava/lang/String;)[Ljava/lang/String;", "getList", "", "Lnet/one97/storefront/modal/sfcommon/OnboardingExperiments;", "getJsonObject", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFJsonObject extends HashMap<String, Object> {
    public static final int $stable = 0;
    private static final Set<String> specialKey;

    static {
        Locale locale = Locale.ROOT;
        String lowerCase = SFConstants.X_PERC.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = SFConstants.Y_PERC.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String lowerCase3 = SFConstants.WIDTH_PERC.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        specialKey = SetsKt.setOf((Object[]) new String[]{lowerCase, lowerCase2, lowerCase3});
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    public final boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return SFUtils.INSTANCE.parseObject(get((Object) key));
    }

    public final boolean getBooleanWithDefValue(String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return SFUtils.INSTANCE.parseObjectWithDefaultValue(get((Object) key), defValue);
    }

    public final double getDouble(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = getString(key);
        try {
            Intrinsics.checkNotNull(string);
            return Double.parseDouble(string);
        } catch (Exception e10) {
            LogUtils.e("SFJsonObject", "Error parsing getDouble for key: " + key, e10);
            if (key.equals("viewItems_doodle_visibility")) {
                return 0.2d;
            }
            return StringsKt.equals(key, SFConstants.ASPECT_RATIO, true) ? -1.0d : 0.0d;
        }
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set<String> set = specialKey;
        String lowerCase = key.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return getIntOrDefault(key, set.contains(lowerCase) ? -1 : 0);
    }

    public final int getIntOrDefault(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = getString(key);
        if (string != null) {
            try {
                return (int) Double.parseDouble(string);
            } catch (Exception e10) {
                e10.getStackTrace();
            }
        }
        return defaultValue;
    }

    public final SFJsonObject getJsonObject(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (get((Object) key) == null) {
                return null;
            }
            SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
            return (SFJsonObject) sFGsonUtils.getMGson().fromJson((JsonElement) sFGsonUtils.getMGson().toJsonTree(get((Object) key)).getAsJsonObject(), SFJsonObject.class);
        } catch (Exception e10) {
            LogUtils.e("SFJsonObject", "Unexpected exception", e10);
            return null;
        }
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public final List<OnboardingExperiments> getList(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = get((Object) key);
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            try {
                for (Object obj2 : arrayList) {
                    SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                    arrayList2.add((OnboardingExperiments) sFGsonUtils.getMGson().fromJson((JsonElement) sFGsonUtils.getMGson().toJsonTree(obj2).getAsJsonObject(), OnboardingExperiments.class));
                }
            } catch (Exception e10) {
                LogUtils.e("SFJsonObject", "Unexpected exception", e10);
            }
        }
        return arrayList2;
    }

    public final ArrayList<Long> getLongArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = get((Object) key);
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        ArrayList<Long> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            try {
                for (Object obj2 : arrayList) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
                    arrayList2.add(Long.valueOf((long) ((Double) obj2).doubleValue()));
                }
            } catch (Exception e10) {
                LogUtils.e("SFJsonObject", "Error parsing getLongArray for key: " + key, e10);
                return null;
            }
        }
        return arrayList2;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, obj2);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = get((Object) key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj != null ? obj.toString() : (String) obj;
    }

    public final String[] getStringArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = get((Object) key);
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        boolean z10 = arrayList != null;
        if (z10 && arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!(it2.next() instanceof String)) {
                    z10 = false;
                }
            }
        }
        if (z10) {
            try {
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                return (String[]) arrayList.toArray(new String[0]);
            } catch (Exception e10) {
                LogUtils.e("SFJsonObject", "Error parsing getStringArray for key: " + key, e10);
            }
        }
        return null;
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        String json = SFGsonUtils.INSTANCE.getMGson().toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, obj);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && obj2 != null) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
