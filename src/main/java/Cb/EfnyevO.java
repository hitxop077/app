package Cb;

import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EfnyevO extends BcXKTU implements p739yb.AAnYcst {
    public static final EfnyevO eLbhX59K = new EfnyevO();

    public EfnyevO() {
        super(p768zb.MY3jR.rtsRj(ULong.INSTANCE));
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ void bsO5Vo(Bb.LNd998w lNd998w, Object obj, int i10) {
        eTQUrp(lNd998w, ((ULongArray) obj).getStorage(), i10);
    }

    public long[] c1pvtY() {
        return ULongArray.m657constructorimpl(0);
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, GJpNs6 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(ULong.m603constructorimpl(decoder.mTWLV(getDescriptor(), i10).oZ7qYn()));
    }

    public void eTQUrp(Bb.LNd998w encoder, long[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.n84TFkA9(getDescriptor(), i11).eImdmIyv(ULongArray.m663getsVKNKU(content, i11));
        }
    }

    public GJpNs6 mK94T(long[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new GJpNs6(toBuilder, null);
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ int osx7Pl0E(Object obj) {
        return sMxPLer(((ULongArray) obj).getStorage());
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ Object q1ORKN(Object obj) {
        return mK94T(((ULongArray) obj).getStorage());
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ Object rtsRj() {
        return ULongArray.m656boximpl(c1pvtY());
    }

    public int sMxPLer(long[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return ULongArray.m664getSizeimpl(collectionSize);
    }
}
