package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD extends UjGBKKw {
    public final JsonObject q1ORKN;
    public final List uTIfLNK0;
    public final int uYRSwDm;
    public int yxejkub;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(Db.AAnYcst json, JsonObject value) {
        super(json, value, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.q1ORKN = value;
        List list = CollectionsKt.toList(sgCXktTD().keySet());
        this.uTIfLNK0 = list;
        this.uYRSwDm = list.size() * 2;
        this.yxejkub = -1;
    }

    @Override // kotlinx.serialization.json.internal.UjGBKKw, kotlinx.serialization.json.internal.RFQ3AA8, Bb.RFQ3AA8
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.UjGBKKw, Bb.RFQ3AA8
    public int c1pvtY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.yxejkub;
        if (i10 >= this.uYRSwDm - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.yxejkub = i11;
        return i11;
    }

    @Override // kotlinx.serialization.json.internal.UjGBKKw, kotlinx.serialization.json.internal.RFQ3AA8
    public JsonElement e13FQ6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.yxejkub % 2 == 0 ? Db.JQAVH.eLbhX59K(tag) : (JsonElement) MapsKt.getValue(sgCXktTD(), tag);
    }

    @Override // kotlinx.serialization.json.internal.UjGBKKw, kotlinx.serialization.json.internal.RFQ3AA8
    /* JADX INFO: renamed from: oG3PNj, reason: merged with bridge method [inline-methods] */
    public JsonObject sgCXktTD() {
        return this.q1ORKN;
    }

    @Override // kotlinx.serialization.json.internal.UjGBKKw, Cb.Kuh1mAB7
    public String zlPyDfl(Ab.XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (String) this.uTIfLNK0.get(i10 / 2);
    }
}
