package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcaGN implements p739yb.AAnYcst {
    public static final YcaGN eszJ2B0a = new YcaGN();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Long", Ab.N1vNRFSd.W7Cnq5.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Long deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Long.valueOf(decoder.oZ7qYn());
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
