package Cb;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class F2eIDhA8 implements p739yb.AAnYcst {
    public static final F2eIDhA8 aXYSYCVY = new F2eIDhA8();
    public final /* synthetic */ B7egvu eszJ2B0a = new B7egvu("kotlin.Unit", Unit.INSTANCE);

    public void aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.eszJ2B0a.deserialize(decoder);
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        aXYSYCVY(n1vNRFSd);
        return Unit.INSTANCE;
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, Unit value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a.serialize(encoder, value);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return this.eszJ2B0a.getDescriptor();
    }
}
