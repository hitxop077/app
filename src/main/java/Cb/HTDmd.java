package Cb;

import kotlin.UInt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HTDmd implements p739yb.AAnYcst {
    public static final HTDmd eszJ2B0a = new HTDmd();
    public static final Ab.XbU7b aXYSYCVY = EY5bX.eszJ2B0a("kotlin.UInt", p768zb.MY3jR.eTQUrp(IntCompanionObject.INSTANCE));

    public int aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UInt.m524constructorimpl(decoder.gA0EO(getDescriptor()).sMxPLer());
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        return UInt.m518boximpl(aXYSYCVY(n1vNRFSd));
    }

    public void eLbhX59K(Bb.XbU7b encoder, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.sMxPLer(getDescriptor()).mTWLV(i10);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((UInt) obj).getData());
    }
}
