package com.paytm.sprint.sdk.sdui.jql;

import Db.AAnYcst;
import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import com.paytm.sprint.sdk.debug.JqlDiagnostics;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JQLUtils;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonElement;", "json", "", "path", "", SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "resolve", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;", "jsonString", "resolveFromString", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;", "defaultValue", "resolveString", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "", "resolveInt", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;I)I", "", "resolveBoolean", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;Z)Z", "T", "", "resolveList", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "exists", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;)Z", "paths", "", "resolveMultiple", "(Lkotlinx/serialization/json/JsonElement;Ljava/util/List;)Ljava/util/Map;", "isValidPath", "(Ljava/lang/String;)Z", "LDb/AAnYcst;", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQLUtils {
    public static final JQLUtils INSTANCE = new JQLUtils();
    private static final AAnYcst json = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.jql.MY3jR
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return JQLUtils.json$lambda$0((N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private JQLUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean exists$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        return jQLUtils.exists(jsonElement, str, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object resolve$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        return jQLUtils.resolve(jsonElement, str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean resolveBoolean$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return jQLUtils.resolveBoolean(jsonElement, str, map, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object resolveFromString$default(JQLUtils jQLUtils, String str, String str2, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        return jQLUtils.resolveFromString(str, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int resolveInt$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map = null;
        }
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return jQLUtils.resolveInt(jsonElement, str, map, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List resolveList$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        return jQLUtils.resolveList(jsonElement, str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String resolveString$default(JQLUtils jQLUtils, JsonElement jsonElement, String str, Map map, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = null;
        }
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        return jQLUtils.resolveString(jsonElement, str, map, str2);
    }

    public final boolean exists(JsonElement json2, String path, Map<String, Object> cache) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        return resolve(json2, path, cache) != null;
    }

    public final boolean isValidPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            new JsonPathParser(path).parse();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final Object resolve(JsonElement json2, String path, Map<String, Object> cache) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return JsonPathEngine.INSTANCE.resolve(path, json2, cache);
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "JQLUtils", "Error resolving path '" + path + "': " + e10.getMessage());
            }
            Function2<String, String, Unit> sink = JqlDiagnostics.INSTANCE.getSink();
            if (sink == null) {
                return null;
            }
            String message = e10.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(e10.getClass()).getSimpleName()) == null) {
                message = AddMoneyConstants.THIRD_PARTY_ERROR;
            }
            sink.invoke(path, message);
            return null;
        }
    }

    public final boolean resolveBoolean(JsonElement json2, String path, Map<String, Object> cache, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        Object objResolve = resolve(json2, path, cache);
        if (objResolve instanceof Boolean) {
            return ((Boolean) objResolve).booleanValue();
        }
        if (objResolve instanceof String) {
            String lowerCase = ((String) objResolve).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return Intrinsics.areEqual(lowerCase, "true");
        }
        if (objResolve instanceof Number) {
            return ((Number) objResolve).intValue() != 0;
        }
        return defaultValue;
    }

    public final Object resolveFromString(String jsonString, String path, Map<String, Object> cache) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return resolve(json.oZ7qYn(jsonString), path, cache);
        } catch (Exception e10) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.ERROR;
            if (!sprintLogger.isEnabled(level)) {
                return null;
            }
            sprintLogger.log(level, "JQLUtils", "Error parsing JSON or resolving path '" + path + "': " + e10.getMessage());
            return null;
        }
    }

    public final int resolveInt(JsonElement json2, String path, Map<String, Object> cache, int defaultValue) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        Object objResolve = resolve(json2, path, cache);
        if (objResolve instanceof Integer) {
            return ((Number) objResolve).intValue();
        }
        if (objResolve instanceof Long) {
            return (int) ((Number) objResolve).longValue();
        }
        if (objResolve instanceof Number) {
            return ((Number) objResolve).intValue();
        }
        return (!(objResolve instanceof String) || (intOrNull = StringsKt.toIntOrNull((String) objResolve)) == null) ? defaultValue : intOrNull.intValue();
    }

    public final <T> List<T> resolveList(JsonElement json2, String path, Map<String, Object> cache) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        Object objResolve = resolve(json2, path, cache);
        if (!(objResolve instanceof List)) {
            return objResolve == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(objResolve);
        }
        Intrinsics.checkNotNull(objResolve, "null cannot be cast to non-null type kotlin.collections.List<T of com.paytm.sprint.sdk.sdui.jql.JQLUtils.resolveList>");
        return (List) objResolve;
    }

    public final Map<String, Object> resolveMultiple(JsonElement json2, List<String> paths) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(paths, "paths");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = paths;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap2.put(obj, INSTANCE.resolve(json2, (String) obj, linkedHashMap));
        }
        return linkedHashMap2;
    }

    public final String resolveString(JsonElement json2, String path, Map<String, Object> cache, String defaultValue) {
        Intrinsics.checkNotNullParameter(json2, "json");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object objResolve = resolve(json2, path, cache);
        if (objResolve instanceof String) {
            return (String) objResolve;
        }
        if (objResolve instanceof Number) {
            return ((Number) objResolve).toString();
        }
        if (objResolve instanceof Boolean) {
            return String.valueOf(((Boolean) objResolve).booleanValue());
        }
        if (objResolve instanceof List) {
            return CollectionsKt.joinToString$default((Iterable) objResolve, ", ", null, null, 0, null, null, 62, null);
        }
        return objResolve == null ? defaultValue : objResolve.toString();
    }
}
