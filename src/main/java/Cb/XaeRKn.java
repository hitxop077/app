package Cb;

import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XaeRKn implements p739yb.AAnYcst {
    public static final XaeRKn eszJ2B0a = new XaeRKn();
    public static final Ab.XbU7b aXYSYCVY = EY5bX.eszJ2B0a("kotlin.UShort", p768zb.MY3jR.wtGiK9b(ShortCompanionObject.INSTANCE));

    public short aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UShort.m710constructorimpl(decoder.gA0EO(getDescriptor()).zPJpxWz());
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        return UShort.m704boximpl(aXYSYCVY(n1vNRFSd));
    }

    public void eLbhX59K(Bb.XbU7b encoder, short s10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.sMxPLer(getDescriptor()).oZ7qYn(s10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((UShort) obj).getData());
    }
}
