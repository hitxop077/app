package Cb;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FOuNY implements p739yb.AAnYcst {
    public static final FOuNY eszJ2B0a = new FOuNY();
    public static final Ab.XbU7b aXYSYCVY = EY5bX.eszJ2B0a("kotlin.ULong", p768zb.MY3jR.nyeBEo(LongCompanionObject.INSTANCE));

    public long aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return ULong.m603constructorimpl(decoder.gA0EO(getDescriptor()).oZ7qYn());
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        return ULong.m597boximpl(aXYSYCVY(n1vNRFSd));
    }

    public void eLbhX59K(Bb.XbU7b encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.sMxPLer(getDescriptor()).eImdmIyv(j10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((ULong) obj).getData());
    }
}
