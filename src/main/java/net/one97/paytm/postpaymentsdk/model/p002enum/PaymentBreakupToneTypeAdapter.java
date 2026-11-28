package net.one97.paytm.postpaymentsdk.model.p002enum;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupToneTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "<init>", "()V", SFMiYa.WRITE, "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", SFMiYa.READ, "reader", "Lcom/google/gson/stream/JsonReader;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentBreakupToneTypeAdapter extends TypeAdapter<PaymentBreakupTone> {
    public static final int $stable = 0;

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public PaymentBreakupTone read2(JsonReader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() != JsonToken.NULL) {
            return PaymentBreakupTone.INSTANCE.from(reader.nextString());
        }
        reader.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, PaymentBreakupTone value) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        if (value == null) {
            out.nullValue();
        } else {
            out.value(value.name());
        }
    }
}
