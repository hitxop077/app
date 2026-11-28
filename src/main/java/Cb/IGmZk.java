package Cb;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IGmZk implements p739yb.AAnYcst {
    public static final IGmZk eszJ2B0a = new IGmZk();
    public static final Ab.XbU7b aXYSYCVY = EY5bX.eszJ2B0a("kotlin.UByte", p768zb.MY3jR.sMxPLer(ByteCompanionObject.INSTANCE));

    public byte aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UByte.m447constructorimpl(decoder.gA0EO(getDescriptor()).ceTXybVl());
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        return UByte.m441boximpl(aXYSYCVY(n1vNRFSd));
    }

    public void eLbhX59K(Bb.XbU7b encoder, byte b10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.sMxPLer(getDescriptor()).osx7Pl0E(b10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((UByte) obj).getData());
    }
}
