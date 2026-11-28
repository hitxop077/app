package Cb;

import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PI2oT3rO extends BcXKTU implements p739yb.AAnYcst {
    public static final PI2oT3rO eLbhX59K = new PI2oT3rO();

    public PI2oT3rO() {
        super(p768zb.MY3jR.rJCQt16(UByte.INSTANCE));
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ void bsO5Vo(Bb.LNd998w lNd998w, Object obj, int i10) {
        eTQUrp(lNd998w, ((UByteArray) obj).getStorage(), i10);
    }

    public byte[] c1pvtY() {
        return UByteArray.m499constructorimpl(0);
    }

    @Override // Cb.VI3TfJlk, Cb.MY3jR
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, IDClkQ0 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.ivfTYNl(UByte.m447constructorimpl(decoder.mTWLV(getDescriptor(), i10).ceTXybVl()));
    }

    public void eTQUrp(Bb.LNd998w encoder, byte[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.n84TFkA9(getDescriptor(), i11).osx7Pl0E(UByteArray.m505getw2LRezQ(content, i11));
        }
    }

    public IDClkQ0 mK94T(byte[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new IDClkQ0(toBuilder, null);
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ int osx7Pl0E(Object obj) {
        return sMxPLer(((UByteArray) obj).getStorage());
    }

    @Override // Cb.MY3jR
    public /* bridge */ /* synthetic */ Object q1ORKN(Object obj) {
        return mK94T(((UByteArray) obj).getStorage());
    }

    @Override // Cb.BcXKTU
    public /* bridge */ /* synthetic */ Object rtsRj() {
        return UByteArray.m498boximpl(c1pvtY());
    }

    public int sMxPLer(byte[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UByteArray.m506getSizeimpl(collectionSize);
    }
}
