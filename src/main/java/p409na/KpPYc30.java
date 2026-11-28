package p409na;

import Ab.Bv3FS;
import Ab.N1vNRFSd;
import Ab.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import p739yb.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class KpPYc30 implements AAnYcst {
    public static final KpPYc30 eszJ2B0a = new KpPYc30();
    public static final XbU7b aXYSYCVY = Bv3FS.eLbhX59K("io.ktor.http.Url", N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public TPlO3 deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return ECK8f.eLbhX59K(decoder.jAM6dcNA());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, TPlO3 value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.rJCQt16(value.getUrlString());
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
