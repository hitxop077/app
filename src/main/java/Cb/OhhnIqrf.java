package Cb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class OhhnIqrf extends BcXKTU implements p739yb.AAnYcst {
    public static final OhhnIqrf eLbhX59K = new OhhnIqrf();

    public OhhnIqrf() {
        super(p768zb.MY3jR.wtGiK9b(ShortCompanionObject.INSTANCE));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public short[] rtsRj() {
        return new short[0];
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, Ctz0A builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(decoder.qLLw0g(getDescriptor(), i10));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(Bb.LNd998w encoder, short[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.oyaOvpOs(getDescriptor(), i11, content[i11]);
        }
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public Ctz0A q1ORKN(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return new Ctz0A(sArr);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }
}
