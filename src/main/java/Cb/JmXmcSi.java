package Cb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi implements p739yb.AAnYcst {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();
    public static final Ab.XbU7b aXYSYCVY = new AjKBk("kotlin.time.Duration", Ab.N1vNRFSd.HicDZW.eszJ2B0a);

    public long aXYSYCVY(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Duration.INSTANCE.m1902parseIsoStringUwyO8pc(decoder.jAM6dcNA());
    }

    @Override // p739yb.MY3jR
    public /* bridge */ /* synthetic */ Object deserialize(Bb.N1vNRFSd n1vNRFSd) {
        return Duration.m1807boximpl(aXYSYCVY(n1vNRFSd));
    }

    public void eLbhX59K(Bb.XbU7b encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.rJCQt16(Duration.m1847toIsoStringimpl(j10));
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return aXYSYCVY;
    }

    @Override // p739yb.VI3TfJlk
    public /* bridge */ /* synthetic */ void serialize(Bb.XbU7b xbU7b, Object obj) {
        eLbhX59K(xbU7b, ((Duration) obj).getRawValue());
    }
}
