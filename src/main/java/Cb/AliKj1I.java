package Cb;

import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AliKj1I extends BcXKTU implements p739yb.AAnYcst {
    public static final AliKj1I eLbhX59K = new AliKj1I();

    public AliKj1I() {
        super(p768zb.MY3jR.mK94T(FloatCompanionObject.INSTANCE));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public float[] rtsRj() {
        return new float[0];
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, PGzD6265 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(decoder.uTIfLNK0(getDescriptor(), i10));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(Bb.LNd998w encoder, float[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.zPJpxWz(getDescriptor(), i11, content[i11]);
        }
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public PGzD6265 q1ORKN(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return new PGzD6265(fArr);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }
}
