package net.one97.paytm.upi.transaction.common.combinationV2.models;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p634uo.PaymentCombinationRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/combinationV2/models/PaymentCombinationRequestSerializer;", "Lcom/google/gson/JsonSerializer;", "Luo/MY3jR;", "<init>", "()V", "obj", "Ljava/lang/reflect/Type;", "type", "Lcom/google/gson/JsonSerializationContext;", "jsc", "Lcom/google/gson/JsonElement;", "eszJ2B0a", "(Luo/MY3jR;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentCombinationRequestSerializer implements JsonSerializer<PaymentCombinationRequest> {
    @Override // com.google.gson.JsonSerializer
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public JsonElement serialize(PaymentCombinationRequest obj, Type type, JsonSerializationContext jsc) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jsc, "jsc");
        JsonElement jsonTree = new Gson().toJsonTree(obj);
        Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
        JsonObject jsonObject = (JsonObject) jsonTree;
        String receiverIfsc = obj.getReceiverIfsc();
        if (receiverIfsc == null || StringsKt.isBlank(receiverIfsc)) {
            jsonObject.remove("receiverAccountNumber");
        }
        String receiverAccountNo = obj.getReceiverAccountNo();
        if (receiverAccountNo != null && !StringsKt.isBlank(receiverAccountNo)) {
            return jsonObject;
        }
        jsonObject.remove("receiverIfsc");
        return jsonObject;
    }
}
