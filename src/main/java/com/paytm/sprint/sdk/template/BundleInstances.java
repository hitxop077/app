package com.paytm.sprint.sdk.template;

import Db.JQAVH;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DataProviderResolutionEngine;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.engine.SprintEventPayload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.utils.GAUtil;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ&\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\rH\u0002J(\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0002J(\u0010#\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 J.\u0010$\u001a\u00020\u00172\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)H\u0002J\u000e\u0010.\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010/\u001a\u0004\u0018\u00010\u001a2\u0006\u00100\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u00101\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rJ\u0010\u00102\u001a\u0004\u0018\u00010\u00012\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u00063"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleInstances;", "", "<init>", "()V", "SELF", "", "FROM_CALLER_KEY", "callerMarkToken", "getCallerMarkToken$sprint_sdk_release", "()Ljava/lang/String;", "instanceKeyFor", "pathHint", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "nestedInstanceKeyFor", "scopeFor", "caller", "ref", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$RefNode;", "resolved", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "instanceKey", "notifyIfCallerChanged", "", "scope", "inst", "Lcom/paytm/sprint/sdk/template/BundleInstance;", "createScope", "parseOn", "", "Lkotlinx/serialization/json/JsonObject;", "contract", "Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "warn", "", "applyProps", "putProp", "out", "", "name", "value", "Lkotlinx/serialization/json/JsonElement;", "effectiveEventActions", "component", "markCallerActions", "element", "callerView", "strictEmitViolation", GAUtil.EVENT, "isInstanceRoot", "plainValue", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleInstances {
    public static final int $stable = 0;
    public static final String FROM_CALLER_KEY = "$fromCaller";
    public static final BundleInstances INSTANCE = new BundleInstances();
    public static final String SELF = "$self";
    private static final String callerMarkToken;

    static {
        Random.Companion companion = Random.INSTANCE;
        callerMarkToken = UStringsKt.m1795toStringJSWoG40(ULong.m603constructorimpl(companion.nextLong()), 36) + UStringsKt.m1795toStringJSWoG40(ULong.m603constructorimpl(companion.nextLong()), 36);
    }

    private BundleInstances() {
    }

    private final BindsValue createScope(BindsValue caller, LayoutComponent.RefNode ref, LayoutComponent resolved, String instanceKey) {
        String deprecated;
        Map<String, BundleNodeContract> contracts;
        TemplateBundleRegistry templateBundleRegistry = TemplateBundleRegistry.INSTANCE;
        LoadState loadStatePeek = templateBundleRegistry.peek(ref.getBundle());
        BundleNodeContract bundleNodeContract = null;
        LoadState.Cached cached = loadStatePeek instanceof LoadState.Cached ? (LoadState.Cached) loadStatePeek : null;
        if (cached != null && (contracts = cached.getContracts()) != null) {
            bundleNodeContract = contracts.get(ref.getNode());
        }
        BundleNodeContract bundleNodeContract2 = bundleNodeContract;
        if (bundleNodeContract2 != null && (deprecated = bundleNodeContract2.getDeprecated()) != null) {
            SprintLogger sprintLogger = SprintLogger.INSTANCE;
            SprintLogger.Level level = SprintLogger.Level.WARN;
            if (sprintLogger.isEnabled(level)) {
                sprintLogger.log(level, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + " is deprecated: " + deprecated);
            }
        }
        BindsValue bindsValue = new BindsValue(caller, null, null, null, null, null, 62, null);
        bindsValue.setBundleInstance(new BundleInstance(ref.getBundle(), ref.getNode(), instanceKey, resolved, parseOn(ref, bundleNodeContract2, true), bundleNodeContract2, templateBundleRegistry.isNetwork(ref.getBundle())));
        return bindsValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject effectiveEventActions$lambda$14(BindsValue bindsValue, JsonObject handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        JsonElement jsonElementResolveJsonTemplates = DataProviderResolutionEngine.INSTANCE.resolveJsonTemplates(handlers, bindsValue);
        JsonObject jsonObject = jsonElementResolveJsonTemplates instanceof JsonObject ? (JsonObject) jsonElementResolveJsonTemplates : null;
        if (jsonObject != null) {
            handlers = jsonObject;
        }
        JsonElement jsonElementMarkCallerActions = INSTANCE.markCallerActions(handlers);
        Intrinsics.checkNotNull(jsonElementMarkCallerActions, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        return (JsonObject) jsonElementMarkCallerActions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final JsonElement markCallerActions(JsonElement element) {
        if (element instanceof JsonArray) {
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(markCallerActions((JsonElement) it2.next()));
            }
            return new JsonArray(arrayList);
        }
        if (!(element instanceof JsonObject)) {
            return element;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) element).entrySet()) {
            linkedHashMap.put(entry.getKey(), INSTANCE.markCallerActions((JsonElement) entry.getValue()));
        }
        Object obj = ((JsonObject) element).get("type");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && jsonPrimitive.qLLw0g()) {
            linkedHashMap.put(FROM_CALLER_KEY, JQAVH.eLbhX59K(callerMarkToken));
        }
        return new JsonObject(linkedHashMap);
    }

    private final void notifyIfCallerChanged(BindsValue scope, BundleInstance inst, BindsValue caller) {
        Pair<Long, Long> pair = TuplesKt.to(caller.getObservation().getValue(), caller.getRootScope().getJsonGraphRevision().getValue());
        Pair<Long, Long> callerRevision$sprint_sdk_release = inst.getCallerRevision$sprint_sdk_release();
        inst.setCallerRevision$sprint_sdk_release(pair);
        if (callerRevision$sprint_sdk_release == null || Intrinsics.areEqual(callerRevision$sprint_sdk_release, pair)) {
            return;
        }
        scope.notifyObservers$sprint_sdk_release();
    }

    private final Map<String, JsonObject> parseOn(LayoutComponent.RefNode ref, BundleNodeContract contract, boolean warn) {
        JsonObject on2 = ref.getOn();
        if (on2 == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : on2.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            JsonObject jsonObject = value instanceof JsonObject ? (JsonObject) value : null;
            if (jsonObject != null) {
                List<String> exposes = contract != null ? contract.getExposes() : null;
                if (Intrinsics.areEqual(key, SELF) || exposes == null || exposes.contains(key)) {
                    linkedHashMap.put(key, jsonObject);
                } else if (warn) {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.WARN;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + ": '" + key + "' is not an exposed child — ignored");
                    }
                }
            } else if (warn) {
                SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                SprintLogger.Level level2 = SprintLogger.Level.WARN;
                if (sprintLogger2.isEnabled(level2)) {
                    sprintLogger2.log(level2, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + ": on['" + key + "'] is not an object — ignored");
                }
            }
        }
        return linkedHashMap;
    }

    private final void putProp(Map<String, Object> out, String name, JsonElement value) {
        String str = BindsValue.PROPS_PREFIX + name;
        if ((value instanceof JsonPrimitive) || (value instanceof JsonNull)) {
            out.put(str, plainValue(value));
        } else {
            out.put(str, value);
            SprintEventPayload.INSTANCE.flattenInto(out, str, value);
        }
    }

    public final BindsValue callerView(BindsValue bindValue) {
        BindsValue bindsValueNearestInstanceScope;
        BindsValue parentBindsValue;
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (bindValue.getIsCallerView() || (bindsValueNearestInstanceScope = bindValue.nearestInstanceScope()) == null || (parentBindsValue = bindsValueNearestInstanceScope.getParentBindsValue()) == null) {
            return bindValue;
        }
        BindsValue bindsValue = new BindsValue(parentBindsValue, null, null, null, null, null, 62, null);
        bindsValue.setValues(bindValue.eventValuesBelow$sprint_sdk_release(bindsValueNearestInstanceScope));
        bindsValue.setEventSink(bindValue.resolveEventSink());
        bindsValue.setCallerView$sprint_sdk_release(true);
        return bindsValue;
    }

    public final JsonElement effectiveEventActions(LayoutComponent component, BindsValue bindValue) {
        BundleInstance bundleInstance;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        JsonElement eventActions = component.getEventActions();
        final BindsValue bindsValueNearestInstanceScope = bindValue.nearestInstanceScope();
        if (bindsValueNearestInstanceScope != null && (bundleInstance = bindsValueNearestInstanceScope.getBundleInstance()) != null) {
            JsonObject jsonObject = bundleInstance.getRoot() == component ? bundleInstance.getOn().get(SELF) : null;
            String id2 = component.getId();
            JsonObject jsonObject2 = id2 != null ? bundleInstance.getOn().get(id2) : null;
            if (jsonObject != null || jsonObject2 != null) {
                BindsValue parentBindsValue = bindsValueNearestInstanceScope.getParentBindsValue();
                if (parentBindsValue != null) {
                    bindsValueNearestInstanceScope = parentBindsValue;
                }
                Function1 function1 = new Function1() { // from class: com.paytm.sprint.sdk.template.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BundleInstances.effectiveEventActions$lambda$14(bindsValueNearestInstanceScope, (JsonObject) obj);
                    }
                };
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObject3 = eventActions instanceof JsonObject ? (JsonObject) eventActions : null;
                if (jsonObject3 != null) {
                    linkedHashMap.putAll(jsonObject3);
                }
                if (jsonObject != null) {
                    linkedHashMap.putAll((Map) function1.invoke(jsonObject));
                }
                if (jsonObject2 != null) {
                    linkedHashMap.putAll((Map) function1.invoke(jsonObject2));
                }
                return new JsonObject(linkedHashMap);
            }
        }
        return eventActions;
    }

    public final String getCallerMarkToken$sprint_sdk_release() {
        return callerMarkToken;
    }

    public final String instanceKeyFor(String pathHint, BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(pathHint, "pathHint");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Object value = bindValue.getValue("ITEM_INDEX");
        String string = value != null ? value.toString() : null;
        if (string == null) {
            string = "";
        }
        Object value2 = bindValue.getValue("PARENT_ITEM_INDEX");
        String string2 = value2 != null ? value2.toString() : null;
        return pathHint + "|" + string + "|" + (string2 != null ? string2 : "");
    }

    public final boolean isInstanceRoot(LayoutComponent component, BindsValue bindValue) {
        BundleInstance bundleInstance;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        BindsValue bindsValueNearestInstanceScope = bindValue.nearestInstanceScope();
        return ((bindsValueNearestInstanceScope == null || (bundleInstance = bindsValueNearestInstanceScope.getBundleInstance()) == null) ? null : bundleInstance.getRoot()) == component;
    }

    public final String nestedInstanceKeyFor(String pathHint, BindsValue bindValue) {
        BundleInstance bundleInstance;
        Intrinsics.checkNotNullParameter(pathHint, "pathHint");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        BindsValue bindsValueNearestInstanceScope = bindValue.nearestInstanceScope();
        String instanceKey = (bindsValueNearestInstanceScope == null || (bundleInstance = bindsValueNearestInstanceScope.getBundleInstance()) == null) ? null : bundleInstance.getInstanceKey();
        if (instanceKey != null) {
            pathHint = instanceKey + "/" + pathHint;
        }
        return instanceKeyFor(pathHint, bindValue);
    }

    public final Object plainValue(JsonElement value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof JsonNull) {
            return "";
        }
        JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
        if (jsonPrimitive == null) {
            return value;
        }
        if (jsonPrimitive.qLLw0g()) {
            return jsonPrimitive.dUI84();
        }
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(jsonPrimitive.dUI84());
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull;
        }
        Long longOrNull = StringsKt.toLongOrNull(jsonPrimitive.dUI84());
        if (longOrNull != null) {
            return Long.valueOf(longOrNull.longValue());
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(jsonPrimitive.dUI84());
        return doubleOrNull != null ? Double.valueOf(doubleOrNull.doubleValue()) : jsonPrimitive.dUI84();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    public final BindsValue scopeFor(BindsValue caller, LayoutComponent.RefNode ref, LayoutComponent resolved, String instanceKey) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        Intrinsics.checkNotNullParameter(instanceKey, "instanceKey");
        Map<String, BindsValue> mapInstanceScopeCache$sprint_sdk_release = caller.instanceScopeCache$sprint_sdk_release();
        BindsValue bindsValueCreateScope = mapInstanceScopeCache$sprint_sdk_release.get(instanceKey);
        if (bindsValueCreateScope == null || !bindsValueCreateScope.parentScopeIs$sprint_sdk_release(caller)) {
            bindsValueCreateScope = createScope(caller, ref, resolved, instanceKey);
            mapInstanceScopeCache$sprint_sdk_release.put(instanceKey, bindsValueCreateScope);
        } else {
            BundleInstance bundleInstance = bindsValueCreateScope.getBundleInstance();
            if ((bundleInstance != null ? bundleInstance.getRoot() : null) != resolved) {
                bindsValueCreateScope = createScope(caller, ref, resolved, instanceKey);
                mapInstanceScopeCache$sprint_sdk_release.put(instanceKey, bindsValueCreateScope);
            } else {
                BundleInstance bundleInstance2 = bindsValueCreateScope.getBundleInstance();
                Map<String, JsonObject> on2 = bundleInstance2 != null ? bundleInstance2.getOn() : null;
                BundleInstance bundleInstance3 = bindsValueCreateScope.getBundleInstance();
                if (!Intrinsics.areEqual(on2, parseOn(ref, bundleInstance3 != null ? bundleInstance3.getContract() : null, false))) {
                    bindsValueCreateScope = createScope(caller, ref, resolved, instanceKey);
                    mapInstanceScopeCache$sprint_sdk_release.put(instanceKey, bindsValueCreateScope);
                }
            }
        }
        BundleInstance bundleInstance4 = bindsValueCreateScope.getBundleInstance();
        applyProps(bindsValueCreateScope, caller, ref, bundleInstance4 != null ? bundleInstance4.getContract() : null);
        BundleInstance bundleInstance5 = bindsValueCreateScope.getBundleInstance();
        if (bundleInstance5 != null) {
            INSTANCE.notifyIfCallerChanged(bindsValueCreateScope, bundleInstance5, caller);
        }
        return bindsValueCreateScope;
    }

    public final BundleInstance strictEmitViolation(String event, BindsValue bindValue) {
        BundleInstance bundleInstance;
        Map<String, JsonElement> events;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        BindsValue bindsValueNearestInstanceScope = bindValue.nearestInstanceScope();
        if (bindsValueNearestInstanceScope == null || (bundleInstance = bindsValueNearestInstanceScope.getBundleInstance()) == null || !bundleInstance.getIsNetwork()) {
            return null;
        }
        BundleNodeContract contract = bundleInstance.getContract();
        if (contract == null || (events = contract.getEvents()) == null || !events.containsKey(event)) {
            return bundleInstance;
        }
        return null;
    }

    public final void applyProps(BindsValue scope, BindsValue caller, LayoutComponent.RefNode ref, BundleNodeContract contract) {
        Map<String, BundlePropSpec> props;
        BundlePropSpec bundlePropSpec;
        String strTypeMismatch$sprint_sdk_release;
        Map<String, BundlePropSpec> props2;
        BindsValue caller2 = caller;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(caller2, "caller");
        Intrinsics.checkNotNullParameter(ref, "ref");
        JsonObject props3 = ref.getProps();
        if (props3 == null) {
            props3 = new JsonObject(MapsKt.emptyMap());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (contract != null && (props2 = contract.getProps()) != null) {
            for (Map.Entry<String, BundlePropSpec> entry : props2.entrySet()) {
                String key = entry.getKey();
                BundlePropSpec value = entry.getValue();
                if (!props3.containsKey(key)) {
                    JsonElement jsonElement = value.getDefault();
                    if (jsonElement != null) {
                        INSTANCE.putProp(linkedHashMap, key, jsonElement);
                    } else if (value.getRequired()) {
                        SprintLogger sprintLogger = SprintLogger.INSTANCE;
                        SprintLogger.Level level = SprintLogger.Level.WARN;
                        if (sprintLogger.isEnabled(level)) {
                            sprintLogger.log(level, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + ": required prop '" + key + zkhTrzmEWKTQ.kaoEKQde);
                        }
                    }
                }
            }
        }
        for (Map.Entry entry2 : props3.entrySet()) {
            String str = (String) entry2.getKey();
            JsonElement jsonElement2 = (JsonElement) entry2.getValue();
            if (contract == null || contract.getProps().containsKey(str)) {
                JsonElement jsonElementResolveJsonTemplates = DataProviderResolutionEngine.INSTANCE.resolveJsonTemplates(jsonElement2, caller2);
                if (contract != null && (props = contract.getProps()) != null && (bundlePropSpec = props.get(str)) != null && (strTypeMismatch$sprint_sdk_release = bundlePropSpec.typeMismatch$sprint_sdk_release(jsonElementResolveJsonTemplates)) != null) {
                    SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                    SprintLogger.Level level2 = SprintLogger.Level.WARN;
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + ": prop '" + str + "' expects " + ((BundlePropSpec) MapsKt.getValue(contract.getProps(), str)).getType() + ", got " + strTypeMismatch$sprint_sdk_release + " (" + StringsKt.take(jsonElementResolveJsonTemplates.toString(), 60) + ")");
                    }
                }
                putProp(linkedHashMap, str, jsonElementResolveJsonTemplates);
                caller2 = caller;
            } else {
                SprintLogger sprintLogger3 = SprintLogger.INSTANCE;
                SprintLogger.Level level3 = SprintLogger.Level.WARN;
                if (sprintLogger3.isEnabled(level3)) {
                    sprintLogger3.log(level3, "BundleInstances", ref.getBundle() + "/" + ref.getNode() + ": unknown prop '" + str + "' — ignored");
                }
            }
        }
        scope.setPropsIfChanged$sprint_sdk_release(linkedHashMap);
    }
}
