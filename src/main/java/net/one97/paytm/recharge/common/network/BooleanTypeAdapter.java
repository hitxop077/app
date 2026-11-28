package net.one97.paytm.recharge.common.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/recharge/common/network/BooleanTypeAdapter;", "Lcom/google/gson/JsonDeserializer;", "", "<init>", "()V", "Lcom/google/gson/JsonElement;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", "eszJ2B0a", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/lang/Boolean;", "", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BooleanTypeAdapter implements JsonDeserializer<Boolean> {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final String TAG = Reflection.getOrCreateKotlinClass(BooleanTypeAdapter.class).getSimpleName();

    @Override // com.google.gson.JsonDeserializer
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        if (json == null) {
            return null;
        }
        try {
            JsonPrimitive jsonPrimitive = json instanceof JsonPrimitive ? (JsonPrimitive) json : null;
            if (jsonPrimitive != null && jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(((JsonPrimitive) json).getAsBoolean());
            }
            JsonPrimitive jsonPrimitive2 = json instanceof JsonPrimitive ? (JsonPrimitive) json : null;
            if (jsonPrimitive2 != null && jsonPrimitive2.isString()) {
                String asString = ((JsonPrimitive) json).getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                if (!StringsKt.equals(asString, "1", true) && !StringsKt.equals(asString, "true", true)) {
                    if (!StringsKt.equals(asString, "0", true) && !StringsKt.equals(asString, SDKConstants.FALSE, true)) {
                        return null;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.TRUE;
            }
            JsonPrimitive jsonPrimitive3 = json instanceof JsonPrimitive ? (JsonPrimitive) json : null;
            if (jsonPrimitive3 == null || !jsonPrimitive3.isNumber()) {
                return null;
            }
            int asInt = ((JsonPrimitive) json).getAsInt();
            if (asInt == 0) {
                return Boolean.FALSE;
            }
            if (asInt != 1) {
                return null;
            }
            return Boolean.TRUE;
        } catch (Exception e10) {
            e10.getMessage();
            e10.printStackTrace();
            return null;
        }
    }
}
