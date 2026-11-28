package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UvR31Td extends RFQ3AA8 {
    public final JsonArray oZ7qYn;
    public final int rjljd6i;
    public int zPJpxWz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UvR31Td(Db.AAnYcst json, JsonArray value) {
        super(json, value, null, 4, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.oZ7qYn = value;
        this.rjljd6i = sgCXktTD().size();
        this.zPJpxWz = -1;
    }

    @Override // Bb.RFQ3AA8
    public int c1pvtY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.zPJpxWz;
        if (i10 >= this.rjljd6i - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.zPJpxWz = i11;
        return i11;
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    public JsonElement e13FQ6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return sgCXktTD().get(Integer.parseInt(tag));
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    /* JADX INFO: renamed from: rE2D9ww, reason: merged with bridge method [inline-methods] */
    public JsonArray sgCXktTD() {
        return this.oZ7qYn;
    }

    @Override // Cb.Kuh1mAB7
    public String zlPyDfl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i10);
    }
}
