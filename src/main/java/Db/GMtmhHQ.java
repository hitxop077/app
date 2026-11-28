package Db;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ implements p739yb.AAnYcst {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.oZ7qYn("kotlinx.serialization.json.JsonPrimitive", Ab.N1vNRFSd.HicDZW.eszJ2B0a, new Ab.XbU7b[0], null, 8, null);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public JsonPrimitive deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElement jsonElementBsO5Vo = NUIvmoc.zDWsfFRp(decoder).bsO5Vo();
        if (jsonElementBsO5Vo instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElementBsO5Vo;
        }
        throw kotlinx.serialization.json.internal.AliKj1I.osx7Pl0E(-1, "Unexpected JSON element, expected JsonPrimitive, had " + Reflection.getOrCreateKotlinClass(jsonElementBsO5Vo.getClass()), jsonElementBsO5Vo.toString());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, JsonPrimitive value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        NUIvmoc.oZ7qYn(encoder);
        if (value instanceof JsonNull) {
            encoder.q1ORKN(IMpOqqn.eszJ2B0a, JsonNull.INSTANCE);
        } else {
            encoder.q1ORKN(H8UuVVi.eszJ2B0a, (XR9Xco) value);
        }
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
