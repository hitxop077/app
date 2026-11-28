package En;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements p739yb.AAnYcst {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("FlexibleInt", Ab.N1vNRFSd.XbU7b.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Integer deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonPrimitive jsonPrimitiveAXYSYCVY = MY3jR.aXYSYCVY(decoder);
        if (jsonPrimitiveAXYSYCVY == null) {
            return 0;
        }
        Integer numUTIfLNK0 = Db.JQAVH.uTIfLNK0(jsonPrimitiveAXYSYCVY);
        if (numUTIfLNK0 != null) {
            return Integer.valueOf(numUTIfLNK0.intValue());
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) jsonPrimitiveAXYSYCVY.dUI84()).toString());
        return Integer.valueOf(doubleOrNull != null ? (int) doubleOrNull.doubleValue() : 0);
    }

    public void eLbhX59K(Bb.XbU7b encoder, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.mTWLV(i10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Number) obj).intValue());
    }
}
