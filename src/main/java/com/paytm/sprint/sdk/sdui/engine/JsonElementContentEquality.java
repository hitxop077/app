package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/JsonElementContentEquality;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonElement;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "b", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;)Z", "LDb/AAnYcst;", "canonicalJson", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonElementContentEquality {
    public static final JsonElementContentEquality INSTANCE = new JsonElementContentEquality();
    private static final Db.AAnYcst canonicalJson = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.WU4rYI
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return JsonElementContentEquality.canonicalJson$lambda$0((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private JsonElementContentEquality() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit canonicalJson$lambda$0(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.zDWsfFRp(true);
        Json.dUI84(false);
        return Unit.INSTANCE;
    }

    public final boolean equals(JsonElement a10, JsonElement b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Db.AAnYcst aAnYcst = canonicalJson;
        JsonElement.Companion companion = JsonElement.INSTANCE;
        return Intrinsics.areEqual(aAnYcst.aXYSYCVY(companion.serializer(), a10), aAnYcst.aXYSYCVY(companion.serializer(), b10));
    }
}
