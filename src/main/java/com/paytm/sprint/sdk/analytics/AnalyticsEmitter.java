package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.jql.JQLUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJt\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001fJ1\u0010!\u001a\u0004\u0018\u00010\t2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0%H\u0000¢\u0006\u0002\b&J!\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b*J#\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010\u00052\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u00101R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsEmitter;", "", "<init>", "()V", "MAX_ANCESTOR_ITEMS", "", "log", "", "message", "", "eventTypeKey", "eventType", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "emit", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "componentPath", "analyticsEngine", "Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "interactionValue", "itemIndex", "analyticsConfig", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "screenUrl", "emitKeyGeneration", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/Object;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveEventConfig", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "eventConfig", "resolveEventConfig$sprint_sdk_release", "EMIT_KEY_SEPARATOR", "buildEmitKeyGeneration", "emitKey", "", "resolveElement", "Lkotlin/Function1;", "buildEmitKeyGeneration$sprint_sdk_release", "resolveDataPath", "Lkotlinx/serialization/json/JsonElement;", "dataPath", "resolveDataPath$sprint_sdk_release", "captureItemScope", "Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "captureItemScope$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/lang/Integer;)Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "intOrNull", "value", "(Ljava/lang/Object;)Ljava/lang/Integer;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsEmitter {
    public static final int $stable = 0;
    private static final String EMIT_KEY_SEPARATOR = "|";
    public static final AnalyticsEmitter INSTANCE = new AnalyticsEmitter();
    private static final int MAX_ANCESTOR_ITEMS = 4;

    private AnalyticsEmitter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildEmitKeyGeneration$lambda$5(Function1 function1, String raw) {
        String str;
        Intrinsics.checkNotNullParameter(raw, "raw");
        try {
            str = (String) function1.invoke(raw);
        } catch (Exception e10) {
            INSTANCE.log("Error resolving emitKey element '" + raw + "': " + e10.getMessage());
            str = "";
        }
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        INSTANCE.log("emitKey element '" + raw + "' resolved blank - it cannot re-arm the emission; check the path");
        return "";
    }

    public static /* synthetic */ Object emit$default(AnalyticsEmitter analyticsEmitter, ActionEvent actionEvent, LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, Object obj, Integer num, AnalyticsConfig analyticsConfig, String str2, String str3, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 32) != 0) {
            obj = null;
        }
        if ((i10 & 64) != 0) {
            num = null;
        }
        if ((i10 & 128) != 0) {
            analyticsConfig = null;
        }
        if ((i10 & 256) != 0) {
            str2 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str3 = null;
        }
        return analyticsEmitter.emit(actionEvent, layoutComponent, str, analyticsEngine, bindsValue, obj, num, analyticsConfig, str2, str3, continuation);
    }

    private final Integer intOrNull(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        return value instanceof Number ? Integer.valueOf(((Number) value).intValue()) : StringsKt.toIntOrNull(value.toString());
    }

    private final void log(String message) {
        SprintLogger.INSTANCE.d("AnalyticsEmitter", message);
    }

    public final String buildEmitKeyGeneration$sprint_sdk_release(List<String> emitKey, final Function1<? super String, String> resolveElement) {
        Intrinsics.checkNotNullParameter(emitKey, "emitKey");
        Intrinsics.checkNotNullParameter(resolveElement, "resolveElement");
        if (emitKey.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(emitKey, EMIT_KEY_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.analytics.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnalyticsEmitter.buildEmitKeyGeneration$lambda$5(resolveElement, (String) obj);
            }
        }, 30, null);
    }

    public final AnalyticsItemScope captureItemScope$sprint_sdk_release(BindsValue bindValue, Integer itemIndex) {
        JsonElement jsonElementAncestorItemContext$sprint_sdk_release;
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 5 && (jsonElementAncestorItemContext$sprint_sdk_release = bindValue.ancestorItemContext$sprint_sdk_release(i10)) != null; i10++) {
            arrayList.add(jsonElementAncestorItemContext$sprint_sdk_release);
        }
        AnalyticsItemScope analyticsItemScope = new AnalyticsItemScope(itemIndex, intOrNull(bindValue.getValue("ITEM_COUNT")), arrayList, intOrNull(bindValue.getValue("PARENT_ITEM_INDEX")), intOrNull(bindValue.getValue("PARENT_ITEM_COUNT")));
        if (analyticsItemScope.isEmpty()) {
            return null;
        }
        return analyticsItemScope;
    }

    public final Object emit(ActionEvent actionEvent, LayoutComponent layoutComponent, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, Object obj, Integer num, AnalyticsConfig analyticsConfig, String str2, String str3, Continuation<? super Unit> continuation) {
        AnalyticsConfig analytics;
        Integer num2;
        if (analyticsEngine == null) {
            return Unit.INSTANCE;
        }
        if (analyticsConfig == null) {
            analytics = layoutComponent.getAnalytics();
            if (analytics == null) {
                return Unit.INSTANCE;
            }
        } else {
            analytics = analyticsConfig;
        }
        EventConfig eventConfig = analytics.getEvents().get(eventTypeKey(actionEvent));
        if (eventConfig == null) {
            return Unit.INSTANCE;
        }
        EventConfig eventConfigResolveEventConfig$sprint_sdk_release = resolveEventConfig$sprint_sdk_release(eventConfig, bindsValue);
        JsonElement jsonElementResolveDataPath$sprint_sdk_release = resolveDataPath$sprint_sdk_release(analytics.getDataPath(), bindsValue);
        if (num == null) {
            Object valueForObservation = bindsValue.getValueForObservation("itemIndex");
            Integer numIntOrNull = valueForObservation instanceof Integer ? (Integer) valueForObservation : null;
            if (numIntOrNull == null) {
                numIntOrNull = intOrNull(bindsValue.getValue("ITEM_INDEX"));
            }
            num2 = numIntOrNull;
        } else {
            num2 = num;
        }
        Object objOnInteraction = analyticsEngine.onInteraction(new AnalyticsState(actionEvent, layoutComponent, eventConfigResolveEventConfig$sprint_sdk_release, jsonElementResolveDataPath$sprint_sdk_release, obj, str, num2, captureItemScope$sprint_sdk_release(bindsValue, num2), str3), str2, bindsValue.getJsonRoot(), bindsValue, continuation);
        return objOnInteraction == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnInteraction : Unit.INSTANCE;
    }

    public final String eventTypeKey(ActionEvent eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String lowerCase = eventType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(lowerCase, (CharSequence) "on_"), new String[]{"_"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        int i10 = 0;
        for (Object obj : listSplit$default) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i10 != 0 && str.length() > 0) {
                char upperCase = Character.toUpperCase(str.charAt(0));
                String strSubstring = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = upperCase + strSubstring;
            }
            arrayList.add(str);
            i10 = i11;
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public final JsonElement resolveDataPath$sprint_sdk_release(String dataPath, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (dataPath == null) {
            return null;
        }
        try {
            String string = StringsKt.trim((CharSequence) StringsKt.removeSurrounding(dataPath, (CharSequence) "{", (CharSequence) "}")).toString();
            if (!Intrinsics.areEqual(string, TooltipItemAddressModel.TYPE_ITEM) && !Intrinsics.areEqual(string, "$item")) {
                JsonElement jsonRoot = bindValue.getJsonRoot();
                if (jsonRoot == null) {
                    return null;
                }
                if (!StringsKt.startsWith$default(string, "$", false, 2, (Object) null)) {
                    string = "$" + string;
                }
                Object objResolve$default = JQLUtils.resolve$default(JQLUtils.INSTANCE, jsonRoot, string, null, 4, null);
                if (objResolve$default instanceof JsonElement) {
                    return (JsonElement) objResolve$default;
                }
                return null;
            }
            return bindValue.effectiveItemContextForItemPaths$sprint_sdk_release();
        } catch (Exception e10) {
            log("Error resolving dataPath '" + dataPath + "': " + e10.getMessage());
            return null;
        }
    }

    public final EventConfig resolveEventConfig$sprint_sdk_release(EventConfig eventConfig, BindsValue bindValue) {
        boolean z10;
        Map properties;
        String eventName;
        Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Collection<String> collectionValues = eventConfig.getProperties().values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it2 = collectionValues.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                if (StringsKt.contains$default((CharSequence) it2.next(), '{', false, 2, (Object) null)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        String eventName2 = eventConfig.getEventName();
        boolean z11 = eventName2 != null && StringsKt.contains$default((CharSequence) eventName2, '{', false, 2, (Object) null);
        if (!z10 && !z11) {
            return eventConfig;
        }
        if (z10) {
            Map<String, String> properties2 = eventConfig.getProperties();
            properties = new LinkedHashMap(MapsKt.mapCapacity(properties2.size()));
            Iterator<T> it3 = properties2.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                String strResolveString = (String) entry.getValue();
                if (StringsKt.contains$default((CharSequence) strResolveString, '{', false, 2, (Object) null)) {
                    try {
                        strResolveString = bindValue.resolveString(strResolveString);
                    } catch (Exception e10) {
                        INSTANCE.log("Error resolving analytics property '" + str + "' ('" + strResolveString + "'): " + e10.getMessage());
                    }
                }
                properties.put(key, strResolveString);
            }
        } else {
            properties = eventConfig.getProperties();
        }
        if (z11) {
            try {
                String eventName3 = eventConfig.getEventName();
                Intrinsics.checkNotNull(eventName3);
                String strResolveString2 = bindValue.resolveString(eventName3);
                eventName = StringsKt.isBlank(strResolveString2) ? null : strResolveString2;
                if (eventName == null) {
                    eventName = eventConfig.getEventName();
                }
            } catch (Exception e11) {
                log("Error resolving analytics eventName '" + eventConfig.getEventName() + "': " + e11.getMessage());
                eventName = eventConfig.getEventName();
            }
        } else {
            eventName = eventConfig.getEventName();
        }
        return EventConfig.copy$default(eventConfig, eventName, null, properties, null, null, null, null, 122, null);
    }
}
