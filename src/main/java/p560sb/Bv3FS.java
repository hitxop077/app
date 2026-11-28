package p560sb;

import Ab.N1vNRFSd;
import Ab.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import p440ob.Ctz0A;
import p739yb.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS implements AAnYcst {
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final XbU7b aXYSYCVY = Ab.Bv3FS.eLbhX59K("kotlinx.datetime.TimeZone", N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Ctz0A deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Ctz0A.INSTANCE.aXYSYCVY(decoder.jAM6dcNA());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, Ctz0A value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.rJCQt16(value.eszJ2B0a());
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
