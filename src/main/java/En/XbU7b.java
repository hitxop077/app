package En;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements p739yb.AAnYcst {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("FlexibleString", Ab.N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public String deserialize(Bb.N1vNRFSd decoder) {
        String strDUI84;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonPrimitive jsonPrimitiveAXYSYCVY = MY3jR.aXYSYCVY(decoder);
        return (jsonPrimitiveAXYSYCVY == null || (strDUI84 = jsonPrimitiveAXYSYCVY.dUI84()) == null) ? "" : strDUI84;
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, String value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.rJCQt16(value);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
