package En;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements p739yb.AAnYcst {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("FlexibleLong", Ab.N1vNRFSd.W7Cnq5.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Long deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonPrimitive jsonPrimitiveAXYSYCVY = MY3jR.aXYSYCVY(decoder);
        if (jsonPrimitiveAXYSYCVY == null) {
            return 0L;
        }
        Long lRtsRj = Db.JQAVH.rtsRj(jsonPrimitiveAXYSYCVY);
        if (lRtsRj != null) {
            return Long.valueOf(lRtsRj.longValue());
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) jsonPrimitiveAXYSYCVY.dUI84()).toString());
        return Long.valueOf(doubleOrNull != null ? (long) doubleOrNull.doubleValue() : 0L);
    }

    public void eLbhX59K(Bb.XbU7b encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.eImdmIyv(j10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Number) obj).longValue());
    }
}
