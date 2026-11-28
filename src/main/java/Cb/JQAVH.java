package Cb;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH extends BcXKTU implements p739yb.AAnYcst {
    public static final JQAVH eLbhX59K = new JQAVH();

    public JQAVH() {
        super(p768zb.MY3jR.sMxPLer(ByteCompanionObject.INSTANCE));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public byte[] rtsRj() {
        return new byte[0];
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, HicDZW builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(decoder.rJCQt16(getDescriptor(), i10));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(Bb.LNd998w encoder, byte[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.z3luKc(getDescriptor(), i11, content[i11]);
        }
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public HicDZW q1ORKN(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new HicDZW(bArr);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }
}
