package En;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements p739yb.AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Ab.XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("FlexibleBoolean", Ab.N1vNRFSd.MY3jR.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonPrimitive jsonPrimitiveAXYSYCVY = MY3jR.aXYSYCVY(decoder);
        if (jsonPrimitiveAXYSYCVY == null) {
            return Boolean.FALSE;
        }
        Boolean boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(jsonPrimitiveAXYSYCVY);
        if (boolOsx7Pl0E != null) {
            return boolOsx7Pl0E;
        }
        String lowerCase = StringsKt.trim((CharSequence) jsonPrimitiveAXYSYCVY.dUI84()).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        return Boolean.valueOf(iHashCode == 49 ? lowerCase.equals("1") : iHashCode == 48563 ? lowerCase.equals("1.0") : iHashCode == 119527 ? lowerCase.equals("yes") : iHashCode == 3569038 && lowerCase.equals("true"));
    }

    public void eLbhX59K(Bb.XbU7b encoder, boolean z10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.rjljd6i(z10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Boolean) obj).booleanValue());
    }
}
