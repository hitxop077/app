package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ItX6BnZf implements p739yb.AAnYcst {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.Float", Ab.N1vNRFSd.C0001N1vNRFSd.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Float deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Float.valueOf(decoder.nyeBEo());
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
