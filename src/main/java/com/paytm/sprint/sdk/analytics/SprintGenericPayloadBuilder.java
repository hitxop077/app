package com.paytm.sprint.sdk.analytics;

import Db.Jg4Z0Io9;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.jql.JQLUtils;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b \u0010!J=\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b#\u0010$J5\u0010%\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b%\u0010\u001dJ5\u0010&\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b&\u0010\u001dJ5\u0010'\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b'\u0010\u001dJ5\u0010(\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b(\u0010\u001dJ5\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002¢\u0006\u0004\b*\u0010+J#\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060,2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u000f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\bH\u0086@¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u0004\u0018\u0001082\u0006\u00100\u001a\u00020/H\u0096@¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/SprintGenericPayloadBuilder;", "Lcom/paytm/sprint/sdk/analytics/SprintCustomPayloadBuilder;", "Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;", "schemaDelegate", "<init>", "(Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;)V", "", "message", "", "log", "(Ljava/lang/String;)V", Item.KEY_TAG, "Lkotlinx/serialization/json/JsonObject;", "getOrParseSchema", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/serialization/json/JsonElement;", "element", "contextJson", "", "", p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE, "resolveElement", "(Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonPrimitive;", "primitive", "resolvePrimitive", "(Lkotlinx/serialization/json/JsonPrimitive;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lkotlinx/serialization/json/JsonElement;", "obj", "resolveObject", "(Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonArray;", "array", "resolveArray", "(Lkotlinx/serialization/json/JsonArray;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lkotlinx/serialization/json/JsonElement;", "op", "executeOperation", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Lkotlinx/serialization/json/JsonElement;", "executeTemplateOp", "executeAddOp", "executeCountOp", "executeConcatOp", "template", "resolveJqlTemplate", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;)Ljava/lang/String;", "", "jsonObjectToStringMap", "(Lkotlinx/serialization/json/JsonObject;)Ljava/util/Map;", "Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;", "context", "buildContextJson", "(Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;)Lkotlinx/serialization/json/JsonElement;", "Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "buildInteractionInfo", "(Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;)Lcom/paytm/sprint/sdk/analytics/InteractionInfo;", "clearSchemaCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "buildPayload", "(Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/analytics/SprintPayloadSchemaDelegate;", "LDb/AAnYcst;", "json", "LDb/AAnYcst;", "schemaCache", "Ljava/util/Map;", "Llb/MY3jR;", "schemaCacheMutex", "Llb/MY3jR;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintGenericPayloadBuilder implements SprintCustomPayloadBuilder {
    public static final int $stable = 8;
    private final Db.AAnYcst json;
    private final Map<String, JsonObject> schemaCache;
    private final p349lb.MY3jR schemaCacheMutex;
    private final SprintPayloadSchemaDelegate schemaDelegate;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder$buildPayload$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder", f = "SprintGenericPayloadBuilder.kt", i = {0, 0}, l = {Constants.ACTION_PASSWORD_VIEWER}, m = "buildPayload", n = {"this", "context"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintGenericPayloadBuilder.this.buildPayload(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder$clearSchemaCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder", f = "SprintGenericPayloadBuilder.kt", i = {0, 0}, l = {ConstantsKt.MINIMUM_BLOCK_SIZE}, m = "clearSchemaCache", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class C24781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24781(Continuation<? super C24781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintGenericPayloadBuilder.this.clearSchemaCache(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder$getOrParseSchema$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.SprintGenericPayloadBuilder", f = "SprintGenericPayloadBuilder.kt", i = {0, 0, 0, 1, 1, 1}, l = {ConstantsKt.MINIMUM_BLOCK_SIZE, 115}, m = "getOrParseSchema", n = {"this", Item.KEY_TAG, "$this$withLock_u24default$iv", "this", Item.KEY_TAG, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C24791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24791(Continuation<? super C24791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintGenericPayloadBuilder.this.getOrParseSchema(null, this);
        }
    }

    public SprintGenericPayloadBuilder(SprintPayloadSchemaDelegate schemaDelegate) {
        Intrinsics.checkNotNullParameter(schemaDelegate, "schemaDelegate");
        this.schemaDelegate = schemaDelegate;
        this.json = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.analytics.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintGenericPayloadBuilder.json$lambda$0((Db.N1vNRFSd) obj);
            }
        }, 1, null);
        this.schemaCache = new LinkedHashMap();
        this.schemaCacheMutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final InteractionInfo buildInteractionInfo(CustomPayloadContext context) {
        String string;
        String string2;
        String type = context.getInteractionData().getType();
        switch (type.hashCode()) {
            case -1411068523:
                if (type.equals("appear")) {
                    return InteractionInfo.Appear.INSTANCE;
                }
                break;
            case -1361636432:
                if (type.equals("change")) {
                    Object obj = context.getInteractionData().getValues().get("value");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    return new InteractionInfo.Change(string, string.length());
                }
                break;
            case -907680051:
                if (type.equals("scroll")) {
                    Object obj2 = context.getInteractionData().getValues().get("position");
                    Number number = obj2 instanceof Number ? (Number) obj2 : null;
                    int iIntValue = number != null ? number.intValue() : 0;
                    Object obj3 = context.getInteractionData().getValues().get("delta");
                    Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                    return new InteractionInfo.Scroll(iIntValue, number2 != null ? number2.intValue() : 0);
                }
                break;
            case -891535336:
                if (type.equals(DirectFormItemType.SUBMIT)) {
                    return InteractionInfo.Submit.INSTANCE;
                }
                break;
            case -868304044:
                if (type.equals(SFMenuAdapter.ITEM_TYPE_TOGGLE_STRING)) {
                    Object obj4 = context.getInteractionData().getValues().get("value");
                    Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    return new InteractionInfo.Toggle(zBooleanValue, !zBooleanValue);
                }
                break;
            case -177721437:
                if (type.equals("disappear")) {
                    return InteractionInfo.Disappear.INSTANCE;
                }
                break;
            case 3027047:
                if (type.equals("blur")) {
                    return InteractionInfo.Blur.INSTANCE;
                }
                break;
            case 3327206:
                if (type.equals("load")) {
                    return InteractionInfo.Load.INSTANCE;
                }
                break;
            case 94750088:
                if (type.equals(SFConstants.CLICK)) {
                    return InteractionInfo.Click.INSTANCE;
                }
                break;
            case 97604824:
                if (type.equals("focus")) {
                    return InteractionInfo.Focus.INSTANCE;
                }
                break;
            case 108404047:
                if (type.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET)) {
                    return InteractionInfo.Reset.INSTANCE;
                }
                break;
            case 109854522:
                if (type.equals("swipe")) {
                    Object obj5 = context.getInteractionData().getValues().get("direction");
                    if (obj5 == null || (string2 = obj5.toString()) == null) {
                        string2 = SDKConstants.UNKNOWN;
                    }
                    Object obj6 = context.getInteractionData().getValues().get("distance");
                    Number number3 = obj6 instanceof Number ? (Number) obj6 : null;
                    return new InteractionInfo.Swipe(string2, number3 != null ? number3.floatValue() : 0.0f);
                }
                break;
            case 114203431:
                if (type.equals("longPress")) {
                    return InteractionInfo.LongPress.INSTANCE;
                }
                break;
            case 2127711797:
                if (type.equals("itemClick")) {
                    Object obj7 = context.getInteractionData().getValues().get("itemIndex");
                    Number number4 = obj7 instanceof Number ? (Number) obj7 : null;
                    int iIntValue2 = number4 != null ? number4.intValue() : 0;
                    JsonElement dataJson = context.getDataJson();
                    if (dataJson == null) {
                        dataJson = new JsonObject(MapsKt.emptyMap());
                    }
                    return new InteractionInfo.ItemClick(iIntValue2, dataJson);
                }
                break;
        }
        return InteractionInfo.Click.INSTANCE;
    }

    private final JsonElement executeAddOp(JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonPrimitive jsonPrimitiveMTWLV2;
        Integer numUTIfLNK0;
        JsonElement jsonElement = (JsonElement) obj.get("value");
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) {
            return Db.JQAVH.aXYSYCVY(0);
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("addend");
        int iIntValue = (jsonElement2 == null || (jsonPrimitiveMTWLV2 = Db.JQAVH.mTWLV(jsonElement2)) == null || (numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveMTWLV2)) == null) ? 0 : numUTIfLNK0.intValue();
        String strResolveJqlTemplate = resolveJqlTemplate(strDUI84, contextJson, cache);
        Integer intOrNull = StringsKt.toIntOrNull(strResolveJqlTemplate);
        if (intOrNull == null) {
            log("$op add: '" + strDUI84 + "' resolved to '" + strResolveJqlTemplate + "', which is not numeric - using 0");
        }
        return Db.JQAVH.aXYSYCVY(Integer.valueOf((intOrNull != null ? intOrNull.intValue() : 0) + iIntValue));
    }

    private final JsonElement executeConcatOp(JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        JsonArray jsonArrayUYRSwDm;
        String string;
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonElement jsonElement = (JsonElement) obj.get("values");
        if (jsonElement == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement)) == null) {
            return Db.JQAVH.eLbhX59K("");
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("separator");
        String str = (jsonElement2 == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement2)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) ? "" : strDUI84;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayUYRSwDm, 10));
        for (JsonElement jsonElement3 : jsonArrayUYRSwDm) {
            if (jsonElement3 instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement3;
                string = (jsonPrimitive.qLLw0g() && StringsKt.contains$default((CharSequence) jsonPrimitive.dUI84(), (CharSequence) "{$.", false, 2, (Object) null)) ? resolveJqlTemplate(jsonPrimitive.dUI84(), contextJson, cache) : jsonPrimitive.dUI84();
            } else {
                string = resolveElement(jsonElement3, contextJson, cache).toString();
            }
            arrayList.add(string);
        }
        return Db.JQAVH.eLbhX59K(CollectionsKt.joinToString$default(arrayList, str, null, null, 0, null, null, 62, null));
    }

    private final JsonElement executeCountOp(JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonElement jsonElement = (JsonElement) obj.get("path");
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) {
            return Db.JQAVH.aXYSYCVY(0);
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("\\{\\$\\.([^}]+)\\}"), strDUI84, 0, 2, null);
        if (matchResultFind$default == null) {
            return Db.JQAVH.aXYSYCVY(0);
        }
        Object objResolve = JQLUtils.INSTANCE.resolve(contextJson, "$." + ((Object) matchResultFind$default.getGroupValues().get(1)), cache);
        if (objResolve instanceof JsonArray) {
            return Db.JQAVH.aXYSYCVY(Integer.valueOf(((JsonArray) objResolve).size()));
        }
        return objResolve instanceof List ? Db.JQAVH.aXYSYCVY(Integer.valueOf(((List) objResolve).size())) : Db.JQAVH.aXYSYCVY(0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final JsonElement executeOperation(String op2, JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        switch (op2.hashCode()) {
            case -1354795244:
                if (op2.equals("concat")) {
                    return executeConcatOp(obj, contextJson, cache);
                }
                break;
            case -1321546630:
                if (op2.equals("template")) {
                    return executeTemplateOp(obj, contextJson, cache);
                }
                break;
            case 96417:
                if (op2.equals("add")) {
                    return executeAddOp(obj, contextJson, cache);
                }
                break;
            case 94851343:
                if (op2.equals("count")) {
                    return executeCountOp(obj, contextJson, cache);
                }
                break;
        }
        log("Unknown operation: " + op2);
        return Db.JQAVH.eLbhX59K("");
    }

    private final JsonElement executeTemplateOp(JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        JsonPrimitive jsonPrimitiveMTWLV;
        String strDUI84;
        JsonArray jsonArrayUYRSwDm;
        String string;
        JsonElement jsonElement = (JsonElement) obj.get("format");
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (strDUI84 = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) {
            return Db.JQAVH.eLbhX59K("");
        }
        JsonElement jsonElement2 = (JsonElement) obj.get("args");
        if (jsonElement2 == null || (jsonArrayUYRSwDm = Db.JQAVH.uYRSwDm(jsonElement2)) == null) {
            return Db.JQAVH.eLbhX59K(strDUI84);
        }
        String strReplace$default = strDUI84;
        int i10 = 0;
        for (JsonElement jsonElement3 : jsonArrayUYRSwDm) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement4 = jsonElement3;
            if (jsonElement4 instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement4;
                string = (jsonPrimitive.qLLw0g() && StringsKt.contains$default((CharSequence) jsonPrimitive.dUI84(), (CharSequence) "{$.", false, 2, (Object) null)) ? resolveJqlTemplate(jsonPrimitive.dUI84(), contextJson, cache) : jsonPrimitive.dUI84();
            } else {
                string = jsonElement4 instanceof JsonObject ? resolveElement(jsonElement4, contextJson, cache).toString() : jsonElement4.toString();
            }
            strReplace$default = StringsKt.replace$default(strReplace$default, "{" + i10 + "}", string, false, 4, (Object) null);
            i10 = i11;
        }
        return Db.JQAVH.eLbhX59K(strReplace$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0090 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0035, B:31:0x008c, B:33:0x0090, B:35:0x00ac, B:36:0x00b2, B:38:0x00b6, B:41:0x00bd, B:42:0x00d7, B:44:0x00df), top: B:56:0x0035, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0035, B:31:0x008c, B:33:0x0090, B:35:0x00ac, B:36:0x00b2, B:38:0x00b6, B:41:0x00bd, B:42:0x00d7, B:44:0x00df), top: B:56:0x0035, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0035, B:31:0x008c, B:33:0x0090, B:35:0x00ac, B:36:0x00b2, B:38:0x00b6, B:41:0x00bd, B:42:0x00d7, B:44:0x00df), top: B:56:0x0035, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0035, B:31:0x008c, B:33:0x0090, B:35:0x00ac, B:36:0x00b2, B:38:0x00b6, B:41:0x00bd, B:42:0x00d7, B:44:0x00df), top: B:56:0x0035, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0090, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00bd, please report this as an issue */
    public final Object getOrParseSchema(String str, Continuation<? super JsonObject> continuation) throws Throwable {
        C24791 c24791;
        p349lb.MY3jR mY3jR;
        SprintGenericPayloadBuilder sprintGenericPayloadBuilder;
        Throwable th2;
        p349lb.MY3jR mY3jR2;
        JsonObject jsonObject;
        String str2;
        SprintGenericPayloadBuilder sprintGenericPayloadBuilder2;
        String str3;
        JsonElement jsonElementOZ7qYn;
        if (continuation instanceof C24791) {
            c24791 = (C24791) continuation;
            int i10 = c24791.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24791.label = i10 - Integer.MIN_VALUE;
            } else {
                c24791 = new C24791(continuation);
            }
        } else {
            c24791 = new C24791(continuation);
        }
        Object obj = c24791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24791.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = this.schemaCacheMutex;
                c24791.L$0 = this;
                c24791.L$1 = str;
                c24791.L$2 = mY3jR;
                c24791.label = 1;
                if (mY3jR.osx7Pl0E(null, c24791) != coroutine_suspended) {
                    sprintGenericPayloadBuilder = this;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR2 = (p349lb.MY3jR) c24791.L$2;
                str2 = (String) c24791.L$1;
                sprintGenericPayloadBuilder2 = (SprintGenericPayloadBuilder) c24791.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str3 = (String) obj;
                    if (str3 != null) {
                        try {
                            jsonElementOZ7qYn = sprintGenericPayloadBuilder2.json.oZ7qYn(str3);
                            if (jsonElementOZ7qYn instanceof JsonObject) {
                                jsonObject = (JsonObject) jsonElementOZ7qYn;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject == null) {
                                sprintGenericPayloadBuilder2.log("Schema for tag '" + str2 + "' is not a valid JSON object");
                            } else {
                                sprintGenericPayloadBuilder2.schemaCache.put(str2, jsonObject);
                                mY3jR = mY3jR2;
                            }
                        } catch (Exception e10) {
                            sprintGenericPayloadBuilder2.log("Error parsing schema JSON for tag '" + str2 + "': " + e10.getMessage());
                        }
                        mY3jR.dUI84(null);
                        return jsonObject;
                    }
                    sprintGenericPayloadBuilder2.log("Schema not found for tag '" + str2 + "', falling back to default builder");
                    mY3jR = mY3jR2;
                    jsonObject = null;
                    mY3jR.dUI84(null);
                    return jsonObject;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR2.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) c24791.L$2;
            String str4 = (String) c24791.L$1;
            sprintGenericPayloadBuilder = (SprintGenericPayloadBuilder) c24791.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR3;
            str = str4;
            jsonObject = sprintGenericPayloadBuilder.schemaCache.get(str);
            if (jsonObject == null) {
                SprintPayloadSchemaDelegate sprintPayloadSchemaDelegate = sprintGenericPayloadBuilder.schemaDelegate;
                c24791.L$0 = sprintGenericPayloadBuilder;
                c24791.L$1 = str;
                c24791.L$2 = mY3jR;
                c24791.label = 2;
                Object schemaForTag = sprintPayloadSchemaDelegate.getSchemaForTag(str, c24791);
                if (schemaForTag != coroutine_suspended) {
                    str2 = str;
                    mY3jR2 = mY3jR;
                    obj = schemaForTag;
                    sprintGenericPayloadBuilder2 = sprintGenericPayloadBuilder;
                    str3 = (String) obj;
                    if (str3 != null) {
                        sprintGenericPayloadBuilder2.log("Schema not found for tag '" + str2 + "', falling back to default builder");
                    } else {
                        jsonElementOZ7qYn = sprintGenericPayloadBuilder2.json.oZ7qYn(str3);
                        if (jsonElementOZ7qYn instanceof JsonObject) {
                            jsonObject = (JsonObject) jsonElementOZ7qYn;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            sprintGenericPayloadBuilder2.log("Schema for tag '" + str2 + "' is not a valid JSON object");
                        } else {
                            sprintGenericPayloadBuilder2.schemaCache.put(str2, jsonObject);
                            mY3jR = mY3jR2;
                        }
                    }
                    mY3jR = mY3jR2;
                    jsonObject = null;
                }
                return coroutine_suspended;
            }
            mY3jR.dUI84(null);
            return jsonObject;
        } catch (Throwable th4) {
            p349lb.MY3jR mY3jR4 = mY3jR;
            th2 = th4;
            mY3jR2 = mY3jR4;
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    private final Map<String, String> jsonObjectToStringMap(JsonObject obj) {
        Set<Map.Entry<String, JsonElement>> setEntrySet = obj.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            Pair pair = TuplesKt.to(str, jsonElement instanceof JsonPrimitive ? ((JsonPrimitive) jsonElement).dUI84() : jsonElement.toString());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final void log(String message) {
        SprintLogger.INSTANCE.d("SprintGenericPayloadBuilder", message);
    }

    private final JsonElement resolveArray(JsonArray array, JsonElement contextJson, Map<String, Object> cache) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(array, 10));
        Iterator<JsonElement> it2 = array.iterator();
        while (it2.hasNext()) {
            arrayList.add(resolveElement(it2.next(), contextJson, cache));
        }
        return new JsonArray(arrayList);
    }

    private final JsonElement resolveElement(JsonElement element, JsonElement contextJson, Map<String, Object> cache) {
        if (element instanceof JsonPrimitive) {
            return resolvePrimitive((JsonPrimitive) element, contextJson, cache);
        }
        if (element instanceof JsonObject) {
            return resolveObject((JsonObject) element, contextJson, cache);
        }
        return element instanceof JsonArray ? resolveArray((JsonArray) element, contextJson, cache) : element;
    }

    private final String resolveJqlTemplate(String template, final JsonElement contextJson, final Map<String, Object> cache) {
        return !StringsKt.contains$default((CharSequence) template, (CharSequence) "{$.", false, 2, (Object) null) ? template : new Regex("\\{\\$\\.([^}]+)\\}").replace(template, new Function1() { // from class: com.paytm.sprint.sdk.analytics.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SprintGenericPayloadBuilder.resolveJqlTemplate$lambda$8(contextJson, cache, this, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveJqlTemplate$lambda$8(JsonElement jsonElement, Map map, SprintGenericPayloadBuilder sprintGenericPayloadBuilder, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String str = "$." + ((Object) matchResult.getGroupValues().get(1));
        Object objResolve = JQLUtils.INSTANCE.resolve(jsonElement, str, map);
        if (objResolve instanceof JsonPrimitive) {
            return ((JsonPrimitive) objResolve).dUI84();
        }
        if (objResolve != null) {
            return objResolve.toString();
        }
        sprintGenericPayloadBuilder.log("Unresolved schema path '" + str + "' - emitting empty string");
        return "";
    }

    private final JsonElement resolveObject(JsonObject obj, JsonElement contextJson, Map<String, Object> cache) {
        JsonPrimitive jsonPrimitiveMTWLV;
        JsonElement jsonElement = (JsonElement) obj.get("$op");
        String strDUI84 = (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null) ? null : Db.JQAVH.dUI84(jsonPrimitiveMTWLV);
        if (strDUI84 != null) {
            return executeOperation(strDUI84, obj, contextJson, cache);
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = obj.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Pair pair = TuplesKt.to((String) entry.getKey(), resolveElement((JsonElement) entry.getValue(), contextJson, cache));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new JsonObject(linkedHashMap);
    }

    private final JsonElement resolvePrimitive(JsonPrimitive primitive, JsonElement contextJson, Map<String, Object> cache) {
        if (primitive.qLLw0g()) {
            String strDUI84 = primitive.dUI84();
            if (StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) "{$.", false, 2, (Object) null)) {
                String strResolveJqlTemplate = resolveJqlTemplate(strDUI84, contextJson, cache);
                if (StringsKt.toIntOrNull(strResolveJqlTemplate) != null) {
                    return Db.JQAVH.aXYSYCVY(Integer.valueOf(Integer.parseInt(strResolveJqlTemplate)));
                }
                if (StringsKt.toLongOrNull(strResolveJqlTemplate) != null) {
                    return Db.JQAVH.aXYSYCVY(Long.valueOf(Long.parseLong(strResolveJqlTemplate)));
                }
                if (StringsKt.toDoubleOrNull(strResolveJqlTemplate) != null) {
                    return Db.JQAVH.aXYSYCVY(Double.valueOf(Double.parseDouble(strResolveJqlTemplate)));
                }
                if (Intrinsics.areEqual(strResolveJqlTemplate, "true")) {
                    return Db.JQAVH.eszJ2B0a(Boolean.TRUE);
                }
                return Intrinsics.areEqual(strResolveJqlTemplate, SDKConstants.FALSE) ? Db.JQAVH.eszJ2B0a(Boolean.FALSE) : Db.JQAVH.eLbhX59K(strResolveJqlTemplate);
            }
        }
        return primitive;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clearSchemaCache(Continuation<? super Unit> continuation) {
        C24781 c24781;
        SprintGenericPayloadBuilder sprintGenericPayloadBuilder;
        p349lb.MY3jR mY3jR;
        if (continuation instanceof C24781) {
            c24781 = (C24781) continuation;
            int i10 = c24781.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24781.label = i10 - Integer.MIN_VALUE;
            } else {
                c24781 = new C24781(continuation);
            }
        } else {
            c24781 = new C24781(continuation);
        }
        Object obj = c24781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24781.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = this.schemaCacheMutex;
            c24781.L$0 = this;
            c24781.L$1 = mY3jR2;
            c24781.label = 1;
            if (mY3jR2.osx7Pl0E(null, c24781) == coroutine_suspended) {
                return coroutine_suspended;
            }
            sprintGenericPayloadBuilder = this;
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p349lb.MY3jR) c24781.L$1;
            sprintGenericPayloadBuilder = (SprintGenericPayloadBuilder) c24781.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            sprintGenericPayloadBuilder.schemaCache.clear();
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.sprint.sdk.analytics.SprintCustomPayloadBuilder
    public Object buildPayload(CustomPayloadContext customPayloadContext, Continuation<? super AnalyticsPayload> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        SprintGenericPayloadBuilder sprintGenericPayloadBuilder;
        CustomPayloadContext customPayloadContext2;
        String eventName;
        JsonPrimitive jsonPrimitiveMTWLV;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object orParseSchema = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(orParseSchema);
            String payloadTag = customPayloadContext.getPayloadTag();
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = customPayloadContext;
            anonymousClass1.label = 1;
            orParseSchema = getOrParseSchema(payloadTag, anonymousClass1);
            if (orParseSchema == coroutine_suspended) {
                return coroutine_suspended;
            }
            sprintGenericPayloadBuilder = this;
            customPayloadContext2 = customPayloadContext;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            customPayloadContext2 = (CustomPayloadContext) anonymousClass1.L$1;
            sprintGenericPayloadBuilder = (SprintGenericPayloadBuilder) anonymousClass1.L$0;
            ResultKt.throwOnFailure(orParseSchema);
        }
        JsonObject jsonObject = (JsonObject) orParseSchema;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElementBuildContextJson = sprintGenericPayloadBuilder.buildContextJson(customPayloadContext2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonElement jsonElement = (JsonElement) jsonObject.get(tqdchUKWAvwgVj.HHTqQrGXnUrer);
        if (jsonElement == null || (jsonPrimitiveMTWLV = Db.JQAVH.mTWLV(jsonElement)) == null || (eventName = Db.JQAVH.dUI84(jsonPrimitiveMTWLV)) == null) {
            eventName = customPayloadContext2.getEventName();
        }
        String str = eventName;
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("output");
        if (jsonElement2 == null) {
            jsonElement2 = (JsonElement) jsonObject.get("properties");
        }
        JsonElement jsonElementResolveElement = jsonElement2 != null ? sprintGenericPayloadBuilder.resolveElement(jsonElement2, jsonElementBuildContextJson, linkedHashMap) : new JsonObject(MapsKt.emptyMap());
        boolean z10 = jsonElementResolveElement instanceof JsonObject;
        Map<String, String> mapJsonObjectToStringMap = z10 ? sprintGenericPayloadBuilder.jsonObjectToStringMap((JsonObject) jsonElementResolveElement) : MapsKt.emptyMap();
        InteractionInfo interactionInfoBuildInteractionInfo = sprintGenericPayloadBuilder.buildInteractionInfo(customPayloadContext2);
        String eventType = customPayloadContext2.getEventType();
        long timestamp = customPayloadContext2.getTimestamp();
        ComponentInfo componentInfo = new ComponentInfo(customPayloadContext2.getComponentId(), customPayloadContext2.getComponentType(), customPayloadContext2.getComponentPath());
        JsonElement dataJson = z10 ? (JsonObject) jsonElementResolveElement : null;
        if (dataJson == null) {
            dataJson = customPayloadContext2.getDataJson();
        }
        return new AnalyticsPayload(str, eventType, timestamp, componentInfo, interactionInfoBuildInteractionInfo, mapJsonObjectToStringMap, dataJson);
    }

    private final JsonElement buildContextJson(CustomPayloadContext context) {
        JsonElement jsonElementELbhX59K;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("payloadTag", Db.JQAVH.eLbhX59K(context.getPayloadTag()));
        mapCreateMapBuilder.put("eventType", Db.JQAVH.eLbhX59K(context.getEventType()));
        mapCreateMapBuilder.put("eventName", Db.JQAVH.eLbhX59K(context.getEventName()));
        mapCreateMapBuilder.put("timestamp", Db.JQAVH.aXYSYCVY(Long.valueOf(context.getTimestamp())));
        String componentId = context.getComponentId();
        String str = "";
        if (componentId == null) {
            componentId = "";
        }
        mapCreateMapBuilder.put("componentId", Db.JQAVH.eLbhX59K(componentId));
        mapCreateMapBuilder.put("componentType", Db.JQAVH.eLbhX59K(context.getComponentType()));
        mapCreateMapBuilder.put(zkhTrzmEWKTQ.gWwQQef, Db.JQAVH.eLbhX59K(context.getComponentPath()));
        String screenUrl = context.getScreenUrl();
        if (screenUrl != null) {
            str = screenUrl;
        }
        mapCreateMapBuilder.put("screenUrl", Db.JQAVH.eLbhX59K(str));
        JsonElement dataJson = context.getDataJson();
        if (dataJson != null) {
        }
        JsonElement pageContext = context.getPageContext();
        if (pageContext != null) {
        }
        Map<String, String> configProperties = context.getConfigProperties();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(configProperties.size()));
        Iterator<T> it2 = configProperties.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), Db.JQAVH.eLbhX59K((String) entry.getValue()));
        }
        mapCreateMapBuilder.put("configProperties", new JsonObject(linkedHashMap));
        AnalyticsItemScope itemScope = context.getItemScope();
        if (itemScope != null) {
            JsonElement parentItem = itemScope.getParentItem();
            if (parentItem != null) {
                mapCreateMapBuilder.put("parentItem", parentItem);
            }
            if (!itemScope.getAncestorItems().isEmpty()) {
                mapCreateMapBuilder.put("parentItems", new JsonArray(itemScope.getAncestorItems()));
            }
            Integer itemIndex = itemScope.getItemIndex();
            if (itemIndex != null) {
            }
            Integer itemCount = itemScope.getItemCount();
            if (itemCount != null) {
            }
            Integer parentItemIndex = itemScope.getParentItemIndex();
            if (parentItemIndex != null) {
            }
            Integer parentItemCount = itemScope.getParentItemCount();
            if (parentItemCount != null) {
            }
        }
        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
        mapCreateMapBuilder2.put("type", Db.JQAVH.eLbhX59K(context.getInteractionData().getType()));
        Map<String, Object> values = context.getInteractionData().getValues();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(values.size()));
        Iterator<T> it3 = values.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof String) {
                jsonElementELbhX59K = Db.JQAVH.eLbhX59K((String) value);
            } else if (value instanceof Number) {
                jsonElementELbhX59K = Db.JQAVH.aXYSYCVY((Number) value);
            } else if (value instanceof Boolean) {
                jsonElementELbhX59K = Db.JQAVH.eszJ2B0a((Boolean) value);
            } else if (value == null) {
                jsonElementELbhX59K = JsonNull.INSTANCE;
            } else {
                jsonElementELbhX59K = Db.JQAVH.eLbhX59K(value.toString());
            }
            linkedHashMap2.put(key, jsonElementELbhX59K);
        }
        mapCreateMapBuilder2.put("values", new JsonObject(linkedHashMap2));
        mapCreateMapBuilder.put("interactionData", new JsonObject(MapsKt.build(mapCreateMapBuilder2)));
        return new JsonObject(MapsKt.build(mapCreateMapBuilder));
    }
}
