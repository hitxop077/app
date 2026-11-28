package com.paytm.sprint.sdk.template;

import Db.JQAVH;
import Db.Jg4Z0Io9;
import Db.N1vNRFSd;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import com.paytm.sprint.sdk.sdui.engine.LayoutParser;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleParser;", "", "<init>", "()V", "", "bundleJson", "Lcom/paytm/sprint/sdk/template/BundleParseResult;", "parse", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/template/BundleParseResult;", "LDb/AAnYcst;", "json", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleParser {
    public static final BundleParser INSTANCE = new BundleParser();
    private static final Db.AAnYcst json = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.template.AAnYcst
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BundleParser.json$lambda$0((N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private BundleParser() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    public final BundleParseResult parse(String bundleJson) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        JsonPrimitive jsonPrimitiveMTWLV;
        Intrinsics.checkNotNullParameter(bundleJson, "bundleJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(JQAVH.yxejkub(json.oZ7qYn(bundleJson)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            throw new IllegalArgumentException("Bundle JSON not a JsonObject", thM432exceptionOrNullimpl);
        }
        JsonObject jsonObject = (JsonObject) objM429constructorimpl;
        JsonElement jsonElement = (JsonElement) jsonObject.get("schemaVersion");
        Integer numUTIfLNK0 = (jsonElement == null || (jsonPrimitiveMTWLV = JQAVH.mTWLV(jsonElement)) == null) ? null : JQAVH.uTIfLNK0(jsonPrimitiveMTWLV);
        Object obj = jsonObject.get("nodes");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 == null) {
            throw new IllegalArgumentException("Bundle JSON missing 'nodes' object");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            JsonObject jsonObject3 = value instanceof JsonObject ? (JsonObject) value : null;
            if (jsonObject3 == null) {
                SprintLogger sprintLogger = SprintLogger.INSTANCE;
                SprintLogger.Level level = SprintLogger.Level.WARN;
                if (sprintLogger.isEnabled(level)) {
                    sprintLogger.log(level, "BundleParser", "node '" + key + "' is not a JsonObject — skipping");
                }
            } else {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    LayoutParser layoutParser = LayoutParser.INSTANCE;
                    JsonElement jsonElementNormalizeReservedKeys$sprint_sdk_release = layoutParser.normalizeReservedKeys$sprint_sdk_release(jsonObject3, key);
                    Intrinsics.checkNotNull(jsonElementNormalizeReservedKeys$sprint_sdk_release, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                    objM429constructorimpl2 = Result.m429constructorimpl(layoutParser.parseComponent((JsonObject) jsonElementNormalizeReservedKeys$sprint_sdk_release));
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                    objM429constructorimpl2 = null;
                }
                LayoutComponent layoutComponent = (LayoutComponent) objM429constructorimpl2;
                if (layoutComponent == null) {
                    SprintLogger sprintLogger2 = SprintLogger.INSTANCE;
                    SprintLogger.Level level2 = SprintLogger.Level.WARN;
                    if (sprintLogger2.isEnabled(level2)) {
                        sprintLogger2.log(level2, "BundleParser", "node '" + key + "' failed to parse — skipping");
                    }
                } else {
                    linkedHashMap.put(key, layoutComponent);
                }
            }
        }
        return new BundleParseResult(numUTIfLNK0, linkedHashMap, BundleNodeContract.INSTANCE.parseAll((JsonElement) jsonObject.get("contracts")));
    }
}
