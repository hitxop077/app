package p560sb;

import Ab.Bv3FS;
import Ab.N1vNRFSd;
import Ab.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import p440ob.UvR31Td;
import p739yb.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements AAnYcst {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final XbU7b aXYSYCVY = Bv3FS.eLbhX59K("kotlinx.datetime.LocalDate", N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public UvR31Td deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return UvR31Td.Companion.aXYSYCVY(UvR31Td.INSTANCE, decoder.jAM6dcNA(), null, 2, null);
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, UvR31Td value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.rJCQt16(value.toString());
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
