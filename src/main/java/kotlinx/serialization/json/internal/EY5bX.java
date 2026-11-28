package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX extends RFQ3AA8 {
    public final JsonElement oZ7qYn;

    public /* synthetic */ EY5bX(Db.AAnYcst aAnYcst, JsonElement jsonElement, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, jsonElement, (i10 & 4) != 0 ? null : str);
    }

    @Override // Bb.RFQ3AA8
    public int c1pvtY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return 0;
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    public JsonElement e13FQ6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag == "primitive") {
            return sgCXktTD();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    public JsonElement sgCXktTD() {
        return this.oZ7qYn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY5bX(Db.AAnYcst json, JsonElement value, String str) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.oZ7qYn = value;
        dhljW("primitive");
    }
}
