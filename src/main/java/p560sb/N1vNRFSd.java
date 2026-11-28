package p560sb;

import Ab.Bv3FS;
import Ab.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import p440ob.Ctz0A;
import p440ob.JQAVH;
import p739yb.AAnYcst;
import p739yb.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements AAnYcst {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final XbU7b aXYSYCVY = Bv3FS.eLbhX59K("kotlinx.datetime.FixedOffsetTimeZone", Ab.N1vNRFSd.HicDZW.eszJ2B0a);

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public JQAVH deserialize(Bb.N1vNRFSd decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Ctz0A ctz0AAXYSYCVY = Ctz0A.INSTANCE.aXYSYCVY(decoder.jAM6dcNA());
        if (ctz0AAXYSYCVY instanceof JQAVH) {
            return (JQAVH) ctz0AAXYSYCVY;
        }
        throw new U080F("Timezone identifier '" + ctz0AAXYSYCVY + "' does not correspond to a fixed-offset timezone");
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, JQAVH value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.rJCQt16(value.eszJ2B0a());
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return aXYSYCVY;
    }
}
