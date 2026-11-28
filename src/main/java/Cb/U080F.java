package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F implements p739yb.AAnYcst {
    public static final U080F eszJ2B0a = new U080F();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Char", Ab.N1vNRFSd.RFQ3AA8.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Character deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Character.valueOf(decoder.uYRSwDm());
    }

    public void eLbhX59K(Bb.XbU7b encoder, char c10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.gA0EO(c10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Character) obj).charValue());
    }
}
