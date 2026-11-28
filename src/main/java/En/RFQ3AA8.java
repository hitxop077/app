package En;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements p739yb.AAnYcst {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("FlexibleFloat", Ab.N1vNRFSd.C0001N1vNRFSd.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Float deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonPrimitive jsonPrimitiveAXYSYCVY = MY3jR.aXYSYCVY(decoder);
        if (jsonPrimitiveAXYSYCVY == null) {
            return Float.valueOf(0.0f);
        }
        Float fQLLw0g = Db.JQAVH.qLLw0g(jsonPrimitiveAXYSYCVY);
        if (fQLLw0g != null) {
            return Float.valueOf(fQLLw0g.floatValue());
        }
        Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) jsonPrimitiveAXYSYCVY.dUI84()).toString());
        return Float.valueOf(floatOrNull != null ? floatOrNull.floatValue() : 0.0f);
    }

    public void eLbhX59K(Bb.XbU7b encoder, float f10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.qLLw0g(f10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Number) obj).floatValue());
    }
}
