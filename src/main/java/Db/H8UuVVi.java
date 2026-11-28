package Db;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi implements p739yb.AAnYcst {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("kotlinx.serialization.json.JsonLiteral", Ab.N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public XR9Xco deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElement jsonElementBsO5Vo = NUIvmoc.zDWsfFRp(decoder).bsO5Vo();
        if (jsonElementBsO5Vo instanceof XR9Xco) {
            return (XR9Xco) jsonElementBsO5Vo;
        }
        throw kotlinx.serialization.json.internal.AliKj1I.osx7Pl0E(-1, "Unexpected JSON element, expected JsonLiteral, had " + Reflection.getOrCreateKotlinClass(jsonElementBsO5Vo.getClass()), jsonElementBsO5Vo.toString());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, XR9Xco value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        NUIvmoc.oZ7qYn(encoder);
        if (value.qLLw0g()) {
            encoder.rJCQt16(value.dUI84());
            return;
        }
        if (value.q1ORKN() != null) {
            encoder.sMxPLer(value.q1ORKN()).rJCQt16(value.dUI84());
            return;
        }
        Long longOrNull = StringsKt.toLongOrNull(value.dUI84());
        if (longOrNull != null) {
            encoder.eImdmIyv(longOrNull.longValue());
            return;
        }
        ULong uLongOrNull = UStringsKt.toULongOrNull(value.dUI84());
        if (uLongOrNull != null) {
            encoder.sMxPLer(p768zb.MY3jR.rtsRj(ULong.INSTANCE).getDescriptor()).eImdmIyv(uLongOrNull.getData());
            return;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(value.dUI84());
        if (doubleOrNull != null) {
            encoder.jAM6dcNA(doubleOrNull.doubleValue());
            return;
        }
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(value.dUI84());
        if (booleanStrictOrNull != null) {
            encoder.rjljd6i(booleanStrictOrNull.booleanValue());
        } else {
            encoder.rJCQt16(value.dUI84());
        }
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
