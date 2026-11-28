package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r implements p739yb.AAnYcst {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Double", Ab.N1vNRFSd.LNd998w.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Double deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.q1ORKN());
    }

    public void eLbhX59K(Bb.XbU7b encoder, double d10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.jAM6dcNA(d10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Number) obj).doubleValue());
    }
}
