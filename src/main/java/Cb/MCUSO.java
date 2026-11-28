package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MCUSO implements p739yb.AAnYcst {
    public static final MCUSO eszJ2B0a = new MCUSO();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Short", Ab.N1vNRFSd.GU39Hcg.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Short deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Short.valueOf(decoder.zPJpxWz());
    }

    public void eLbhX59K(Bb.XbU7b encoder, short s10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.oZ7qYn(s10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Number) obj).shortValue());
    }
}
