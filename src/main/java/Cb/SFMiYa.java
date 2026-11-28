package Cb;

import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa extends BcXKTU implements p739yb.AAnYcst {
    public static final SFMiYa eLbhX59K = new SFMiYa();

    public SFMiYa() {
        super(p768zb.MY3jR.c1pvtY(CharCompanionObject.INSTANCE));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public char[] rtsRj() {
        return new char[0];
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, VVpVRy builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(decoder.yxejkub(getDescriptor(), i10));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(Bb.LNd998w encoder, char[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.bsO5Vo(getDescriptor(), i11, content[i11]);
        }
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public VVpVRy q1ORKN(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new VVpVRy(cArr);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }
}
