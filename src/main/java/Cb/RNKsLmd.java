package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RNKsLmd implements p739yb.AAnYcst {
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Int", Ab.N1vNRFSd.XbU7b.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Integer deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.sMxPLer());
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
