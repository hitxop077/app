package Cb;

import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HUx1xD extends BcXKTU implements p739yb.AAnYcst {
    public static final HUx1xD eLbhX59K = new HUx1xD();

    public HUx1xD() {
        super(p768zb.MY3jR.jAM6dcNA(UInt.INSTANCE));
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ void bsO5Vo(Bb.LNd998w lNd998w, Object obj, int i10) {
        eTQUrp(lNd998w, ((UIntArray) obj).getStorage(), i10);
    }

    public int[] c1pvtY() {
        return UIntArray.m578constructorimpl(0);
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, FtzTzIH2 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(UInt.m524constructorimpl(decoder.mTWLV(getDescriptor(), i10).sMxPLer()));
    }

    public void eTQUrp(Bb.LNd998w encoder, int[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.n84TFkA9(getDescriptor(), i11).mTWLV(UIntArray.m584getpVg5ArA(content, i11));
        }
    }

    public FtzTzIH2 mK94T(int[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new FtzTzIH2(toBuilder, null);
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ int osx7Pl0E(Object obj) {
        return sMxPLer(((UIntArray) obj).getStorage());
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ Object q1ORKN(Object obj) {
        return mK94T(((UIntArray) obj).getStorage());
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ Object rtsRj() {
        return UIntArray.m577boximpl(c1pvtY());
    }

    public int sMxPLer(int[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UIntArray.m585getSizeimpl(collectionSize);
    }
}
