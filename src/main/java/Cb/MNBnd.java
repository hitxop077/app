package Cb;

import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MNBnd extends BcXKTU implements p739yb.AAnYcst {
    public static final MNBnd eLbhX59K = new MNBnd();

    public MNBnd() {
        super(p768zb.MY3jR.oyaOvpOs(UShort.INSTANCE));
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ void bsO5Vo(Bb.LNd998w lNd998w, Object obj, int i10) {
        eTQUrp(lNd998w, ((UShortArray) obj).getStorage(), i10);
    }

    public short[] c1pvtY() {
        return UShortArray.m762constructorimpl(0);
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, C7hy1o builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(UShort.m710constructorimpl(decoder.mTWLV(getDescriptor(), i10).zPJpxWz()));
    }

    public void eTQUrp(Bb.LNd998w encoder, short[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.n84TFkA9(getDescriptor(), i11).oZ7qYn(UShortArray.m768getMh2AYeg(content, i11));
        }
    }

    public C7hy1o mK94T(short[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new C7hy1o(toBuilder, null);
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ int osx7Pl0E(Object obj) {
        return sMxPLer(((UShortArray) obj).getStorage());
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ Object q1ORKN(Object obj) {
        return mK94T(((UShortArray) obj).getStorage());
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ Object rtsRj() {
        return UShortArray.m761boximpl(c1pvtY());
    }

    public int sMxPLer(short[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UShortArray.m769getSizeimpl(collectionSize);
    }
}
