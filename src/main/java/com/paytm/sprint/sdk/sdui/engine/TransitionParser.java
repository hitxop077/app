package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001a\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J$\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J$\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¨\u0006\u001e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/TransitionParser;", "", "<init>", "()V", "parseTransitions", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionList;", "element", "Lkotlinx/serialization/json/JsonElement;", "parseTransitionSugar", "parseEntry", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionConfig;", "obj", "Lkotlinx/serialization/json/JsonObject;", "parseProperty", "", "Lcom/paytm/sprint/sdk/sdui/engine/AnimatableProperty;", "parseSpec", "Lcom/paytm/sprint/sdk/sdui/engine/TransitionSpec;", "parseKeyframes", "Lcom/paytm/sprint/sdk/sdui/engine/Keyframe;", "arr", "Lkotlinx/serialization/json/JsonArray;", "parseLoop", "Lcom/paytm/sprint/sdk/sdui/engine/LoopConfig;", "enterPresetValues", "Lkotlin/Triple;", "", "name", "", "exitPresetValues", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransitionParser {
    public static final int $stable = 0;
    public static final TransitionParser INSTANCE = new TransitionParser();

    private TransitionParser() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Triple<AnimatableProperty, Double, Double> enterPresetValues(String name) {
        int iHashCode = name.hashCode();
        Double dValueOf = Double.valueOf(1.0d);
        Double dValueOf2 = Double.valueOf(40.0d);
        Double dValueOf3 = Double.valueOf(-40.0d);
        Double dValueOf4 = Double.valueOf(0.0d);
        switch (iHashCode) {
            case -1939101345:
                if (!name.equals("expandIn")) {
                    return null;
                }
                break;
            case -1282133823:
                if (name.equals("fadeIn")) {
                    return new Triple<>(AnimatableProperty.Alpha, dValueOf4, dValueOf);
                }
                return null;
            case -1219171208:
                if (name.equals("slideInDown")) {
                    return new Triple<>(AnimatableProperty.OffsetY, dValueOf3, dValueOf4);
                }
                return null;
            case -1218943011:
                if (name.equals("slideInLeft")) {
                    return new Triple<>(AnimatableProperty.OffsetX, dValueOf2, dValueOf4);
                }
                return null;
            case -796797967:
                if (name.equals("slideInUp")) {
                    return new Triple<>(AnimatableProperty.OffsetY, dValueOf2, dValueOf4);
                }
                return null;
            case 873133318:
                if (name.equals("slideInRight")) {
                    return new Triple<>(AnimatableProperty.OffsetX, dValueOf3, dValueOf4);
                }
                return null;
            case 1910892559:
                if (!name.equals("scaleIn")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        return new Triple<>(AnimatableProperty.Scale, dValueOf4, dValueOf);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Triple<AnimatableProperty, Double, Double> exitPresetValues(String name) {
        int iHashCode = name.hashCode();
        Double dValueOf = Double.valueOf(1.0d);
        Double dValueOf2 = Double.valueOf(40.0d);
        Double dValueOf3 = Double.valueOf(-40.0d);
        Double dValueOf4 = Double.valueOf(0.0d);
        switch (iHashCode) {
            case -1091436750:
                if (name.equals("fadeOut")) {
                    return new Triple<>(AnimatableProperty.Alpha, dValueOf, dValueOf4);
                }
                return null;
            case -891866716:
                if (!name.equals("scaleOut")) {
                    return null;
                }
                break;
            case 371935365:
                if (!name.equals("shrinkOut")) {
                    return null;
                }
                break;
            case 1074845528:
                if (name.equals("slideOutUp")) {
                    return new Triple<>(AnimatableProperty.OffsetY, dValueOf4, dValueOf3);
                }
                return null;
            case 1739056191:
                if (name.equals("slideOutRight")) {
                    return new Triple<>(AnimatableProperty.OffsetX, dValueOf4, dValueOf2);
                }
                return null;
            case 2133897759:
                if (name.equals("slideOutDown")) {
                    return new Triple<>(AnimatableProperty.OffsetY, dValueOf4, dValueOf2);
                }
                return null;
            case 2134125956:
                if (name.equals("slideOutLeft")) {
                    return new Triple<>(AnimatableProperty.OffsetX, dValueOf4, dValueOf3);
                }
                return null;
            default:
                return null;
        }
        return new Triple<>(AnimatableProperty.Scale, dValueOf, dValueOf4);
    }

    private final TransitionConfig parseEntry(JsonObject obj) {
        ArrayList arrayList;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV;
        Boolean boolOsx7Pl0E;
        JsonPrimitive jsonPrimitiveMTWLV2;
        JsonPrimitive jsonPrimitiveMTWLV3;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV7;
        JsonPrimitive jsonPrimitiveMTWLV8;
        JsonPrimitive jsonPrimitiveMTWLV9;
        List<AnimatableProperty> property = parseProperty((JsonElement) obj.get("property"));
        String strDUI85 = null;
        List<AnimatableProperty> list = !property.isEmpty() ? property : null;
        if (list == null) {
            return null;
        }
        TransitionTrigger.Companion companion = TransitionTrigger.INSTANCE;
        JsonElement jsonElement = (JsonElement) obj.get("trigger");
        TransitionTrigger transitionTriggerFromJson = companion.fromJson((jsonElement == null || (jsonPrimitiveMTWLV9 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV9));
        Object obj2 = obj.get("spec");
        TransitionSpec spec = parseSpec(obj2 instanceof JsonObject ? (JsonObject) obj2 : null);
        Object obj3 = obj.get("values");
        JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                if (jsonPrimitive != null) {
                    arrayList2.add(jsonPrimitive);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Object obj4 = obj.get("keyframes");
        List<Keyframe> keyframes = parseKeyframes(obj4 instanceof JsonArray ? (JsonArray) obj4 : null);
        TextInterpolator.Companion companion2 = TextInterpolator.INSTANCE;
        JsonElement jsonElement3 = (JsonElement) obj.get("interpolator");
        TextInterpolator textInterpolatorFromJson = companion2.fromJson((jsonElement3 == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement3)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV8));
        JsonElement jsonElement4 = (JsonElement) obj.get("numberFormat");
        String strDUI86 = (jsonElement4 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement4)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV7);
        LoopConfig loop = parseLoop((JsonElement) obj.get(SFConstants.LOOP));
        JsonElement jsonElement5 = (JsonElement) obj.get("delay");
        int iIntValue = (jsonElement5 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement5)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) ? 0 : numUTIfLNK0.intValue();
        JsonElement jsonElement6 = (JsonElement) obj.get("staggerIndex");
        String strDUI87 = (jsonElement6 == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement6)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV5);
        JsonElement jsonElement7 = (JsonElement) obj.get("target");
        if (jsonElement7 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement7)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV4)) == null) {
            strDUI84 = "self";
        }
        String str = strDUI84;
        JsonElement jsonElement8 = (JsonElement) obj.get("id");
        String strDUI88 = (jsonElement8 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement8)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV3);
        JsonElement jsonElement9 = (JsonElement) obj.get("onFinish");
        JsonElement jsonElement10 = (JsonElement) obj.get("skipWhen");
        if (jsonElement10 != null && (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement10)) != null) {
            strDUI85 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV2);
        }
        String str2 = strDUI85;
        JsonElement jsonElement11 = (JsonElement) obj.get("respectReducedMotion");
        return new TransitionConfig(list, transitionTriggerFromJson, spec, arrayList, keyframes, textInterpolatorFromJson, strDUI86, loop, iIntValue, strDUI87, str, strDUI88, jsonElement9, str2, (jsonElement11 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement11)) == null || (boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveMTWLV)) == null) ? true : boolOsx7Pl0E.booleanValue());
    }

    private final List<Keyframe> parseKeyframes(JsonArray arr) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveMTWLV;
        Float fQLLw0g;
        JsonPrimitive jsonPrimitiveMTWLV2;
        String strDUI84;
        if (arr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = arr.iterator();
        while (it2.hasNext()) {
            JsonElement jsonElement2 = (JsonElement) it2.next();
            JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get("at")) != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) != null && (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV)) != null) {
                float fFloatValue = fQLLw0g.floatValue();
                Object obj = jsonObject.get("value");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive != null) {
                    JsonElement jsonElement3 = (JsonElement) jsonObject.get("easing");
                    arrayList.add(new Keyframe(fFloatValue, jsonPrimitive, (jsonElement3 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement3)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV2)) == null) ? null : TransitionEasing.INSTANCE.fromJson(strDUI84)));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private final LoopConfig parseLoop(JsonElement element) {
        JsonPrimitive jsonPrimitiveMTWLV;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV2;
        if (element == null) {
            return LoopConfig.None.INSTANCE;
        }
        if (element instanceof JsonPrimitive) {
            String strDUI84 = Db.JQAVH.dUI84((JsonPrimitive) element);
            if (Intrinsics.areEqual(strDUI84, "forever")) {
                return LoopConfig.Forever.INSTANCE;
            }
            return Intrinsics.areEqual(strDUI84, "reverseInfinite") ? LoopConfig.ReverseInfinite.INSTANCE : LoopConfig.None.INSTANCE;
        }
        if (!(element instanceof JsonObject)) {
            return LoopConfig.None.INSTANCE;
        }
        JsonObject jsonObject = (JsonObject) element;
        JsonElement jsonElement = (JsonElement) jsonObject.get("type");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV2);
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("n");
        if (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV)) == null) {
            return LoopConfig.None.INSTANCE;
        }
        int iIntValue = numUTIfLNK0.intValue();
        if (Intrinsics.areEqual(strDUI85, "count")) {
            return new LoopConfig.Count(iIntValue);
        }
        return Intrinsics.areEqual(strDUI85, "reverseCount") ? new LoopConfig.ReverseCount(iIntValue) : LoopConfig.None.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<AnimatableProperty> parseProperty(JsonElement element) {
        if (element == 0) {
            return CollectionsKt.emptyList();
        }
        if (element instanceof JsonPrimitive) {
            return CollectionsKt.listOfNotNull(AnimatableProperty.INSTANCE.fromJson(Db.JQAVH.dUI84((JsonPrimitive) element)));
        }
        if (!(element instanceof JsonArray)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (Iterable) element) {
            AnimatableProperty.Companion companion = AnimatableProperty.INSTANCE;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            AnimatableProperty animatablePropertyFromJson = companion.fromJson(jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null);
            if (animatablePropertyFromJson != null) {
                arrayList.add(animatablePropertyFromJson);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final TransitionSpec parseSpec(JsonObject obj) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Float fQLLw0g;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Float fQLLw0g2;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        JsonPrimitive jsonPrimitiveMTWLV6;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV7;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV8;
        Float fQLLw0g3 = null;
        strDUI84 = null;
        String strDUI84 = null;
        fQLLw0g = null;
        Float fQLLw0g4 = null;
        fQLLw0g3 = null;
        if (obj == null) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) obj.get("type");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV8 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV8);
        if (strDUI85 != null) {
            int iHashCode = strDUI85.hashCode();
            if (iHashCode != -895679987) {
                if (iHashCode != 95459258) {
                    if (iHashCode == 110773867 && strDUI85.equals("tween")) {
                        JsonElement jsonElement2 = (JsonElement) obj.get("duration");
                        int iIntValue = (jsonElement2 == null || (jsonPrimitiveMTWLV7 = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV7)) == null) ? 300 : numUTIfLNK1.intValue();
                        JsonElement jsonElement3 = (JsonElement) obj.get("delay");
                        int iIntValue2 = (jsonElement3 == null || (jsonPrimitiveMTWLV6 = Db.JQAVH.mTWLV(jsonElement3)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV6)) == null) ? 0 : numUTIfLNK0.intValue();
                        TransitionEasing.Companion companion = TransitionEasing.INSTANCE;
                        JsonElement jsonElement4 = (JsonElement) obj.get("easing");
                        if (jsonElement4 != null && (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement4)) != null) {
                            strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV5);
                        }
                        return new TransitionSpec.Tween(iIntValue, iIntValue2, companion.fromJson(strDUI84));
                    }
                } else if (strDUI85.equals("decay")) {
                    JsonElement jsonElement5 = (JsonElement) obj.get("initialVelocity");
                    if (jsonElement5 != null && (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement5)) != null) {
                        fQLLw0g4 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV4);
                    }
                    return new TransitionSpec.Decay(fQLLw0g4);
                }
            } else if (strDUI85.equals("spring")) {
                JsonElement jsonElement6 = (JsonElement) obj.get("dampingRatio");
                float fFloatValue = (jsonElement6 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement6)) == null || (fQLLw0g2 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV3)) == null) ? 0.75f : fQLLw0g2.floatValue();
                JsonElement jsonElement7 = (JsonElement) obj.get("stiffness");
                float fFloatValue2 = (jsonElement7 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement7)) == null || (fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV2)) == null) ? 380.0f : fQLLw0g.floatValue();
                JsonElement jsonElement8 = (JsonElement) obj.get("initialVelocity");
                if (jsonElement8 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement8)) != null) {
                    fQLLw0g3 = Db.JQAVH.qLLw0g(jsonPrimitiveMTWLV);
                }
                return new TransitionSpec.Spring(fFloatValue, fFloatValue2, fQLLw0g3);
            }
        }
        return null;
    }

    public final TransitionList parseTransitionSugar(JsonElement element) {
        Triple<AnimatableProperty, Double, Double> tripleExitPresetValues;
        Triple<AnimatableProperty, Double, Double> tripleEnterPresetValues;
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK0;
        JsonPrimitive jsonPrimitiveMTWLV3;
        Integer numUTIfLNK1;
        JsonPrimitive jsonPrimitiveMTWLV4;
        JsonPrimitive jsonPrimitiveMTWLV5;
        String strDUI84 = null;
        JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
        if (jsonObject == null) {
            return TransitionList.INSTANCE.getEMPTY();
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get("enter");
        String strDUI85 = (jsonElement == null || (jsonPrimitiveMTWLV5 = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV5);
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("exit");
        String strDUI86 = (jsonElement2 == null || (jsonPrimitiveMTWLV4 = Db.JQAVH.mTWLV(jsonElement2)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV4);
        if (strDUI85 == null && strDUI86 == null) {
            return TransitionList.INSTANCE.getEMPTY();
        }
        JsonElement jsonElement3 = (JsonElement) jsonObject.get("duration");
        int iIntValue = (jsonElement3 == null || (jsonPrimitiveMTWLV3 = Db.JQAVH.mTWLV(jsonElement3)) == null || (numUTIfLNK1 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV3)) == null) ? 300 : numUTIfLNK1.intValue();
        JsonElement jsonElement4 = (JsonElement) jsonObject.get("delay");
        int iIntValue2 = (jsonElement4 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement4)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? 0 : numUTIfLNK0.intValue();
        TransitionEasing.Companion companion = TransitionEasing.INSTANCE;
        JsonElement jsonElement5 = (JsonElement) jsonObject.get("easing");
        if (jsonElement5 != null && (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement5)) != null) {
            strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV);
        }
        TransitionSpec.Tween tween = new TransitionSpec.Tween(iIntValue, iIntValue2, companion.fromJson(strDUI84));
        ArrayList arrayList = new ArrayList();
        if (strDUI85 != null && (tripleEnterPresetValues = enterPresetValues(strDUI85)) != null) {
            arrayList.add(new TransitionConfig(CollectionsKt.listOf(tripleEnterPresetValues.getFirst()), TransitionTrigger.OnAppear, tween, CollectionsKt.listOf((Object[]) new JsonPrimitive[]{Db.JQAVH.aXYSYCVY(tripleEnterPresetValues.getSecond()), Db.JQAVH.aXYSYCVY(tripleEnterPresetValues.getThird())}), null, null, null, null, 0, null, null, null, null, null, false, 32752, null));
        }
        if (strDUI86 != null && (tripleExitPresetValues = exitPresetValues(strDUI86)) != null) {
            arrayList.add(new TransitionConfig(CollectionsKt.listOf(tripleExitPresetValues.getFirst()), TransitionTrigger.OnDisappear, tween, CollectionsKt.listOf((Object[]) new JsonPrimitive[]{Db.JQAVH.aXYSYCVY(tripleExitPresetValues.getSecond()), Db.JQAVH.aXYSYCVY(tripleExitPresetValues.getThird())}), null, null, null, null, 0, null, null, null, null, null, false, 32752, null));
        }
        return arrayList.isEmpty() ? TransitionList.INSTANCE.getEMPTY() : new TransitionList(arrayList);
    }

    public final TransitionList parseTransitions(JsonElement element) {
        TransitionConfig entry;
        if (element == null || !(element instanceof JsonArray)) {
            return TransitionList.INSTANCE.getEMPTY();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (JsonArray) element) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject != null && (entry = parseEntry(jsonObject)) != null) {
                arrayList.add(entry);
            }
        }
        return arrayList.isEmpty() ? TransitionList.INSTANCE.getEMPTY() : new TransitionList(arrayList);
    }
}
