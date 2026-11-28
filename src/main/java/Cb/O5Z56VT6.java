package Cb;

import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 extends BcXKTU implements p739yb.AAnYcst {
    public static final O5Z56VT6 eLbhX59K = new O5Z56VT6();

    public O5Z56VT6() {
        super(p768zb.MY3jR.eImdmIyv(DoubleCompanionObject.INSTANCE));
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public double[] rtsRj() {
        return new double[0];
    }

    @Override // Cb.BcXKTU
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(Bb.LNd998w encoder, double[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.uYRSwDm(getDescriptor(), i11, content[i11]);
        }
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public NUIvmoc q1ORKN(double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return new NUIvmoc(dArr);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 rfq3aa8, int i10, NUIvmoc builder, boolean z10) {
        Intrinsics.checkNotNullParameter(rfq3aa8, qYkcJkCHDCbfS.hVOCFXQ);
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(rfq3aa8.eTQUrp(getDescriptor(), i10));
    }
}
