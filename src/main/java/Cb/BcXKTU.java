package Cb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class BcXKTU extends VI3TfJlk {
    public final Ab.XbU7b aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BcXKTU(p739yb.AAnYcst primitiveSerializer) {
        super(primitiveSerializer, null);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.aXYSYCVY = new CPitRVD(primitiveSerializer.getDescriptor());
    }

    public abstract void bsO5Vo(Bb.LNd998w lNd998w, Object obj, int i10);

    @Override // Cb.MY3jR, p739yb.MY3jR
    public final Object deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return dUI84(decoder, null);
    }

    @Override // Cb.VI3TfJlk, p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public final Ab.XbU7b getDescriptor() {
        return this.aXYSYCVY;
    }

    @Override // Cb.MY3jR
    public final Iterator ivfTYNl(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public final void zDWsfFRp(ROakya rOakya, int i10) {
        Intrinsics.checkNotNullParameter(rOakya, "<this>");
        rOakya.aXYSYCVY(i10);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final ROakya aXYSYCVY() {
        return (ROakya) q1ORKN(rtsRj());
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public final Object uTIfLNK0(ROakya rOakya) {
        Intrinsics.checkNotNullParameter(rOakya, "<this>");
        return rOakya.eszJ2B0a();
    }

    @Override // Cb.VI3TfJlk
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public final void yxejkub(ROakya rOakya, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(rOakya, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public final int eLbhX59K(ROakya rOakya) {
        Intrinsics.checkNotNullParameter(rOakya, "<this>");
        return rOakya.zDWsfFRp();
    }

    public abstract Object rtsRj();

    @Override // Cb.VI3TfJlk, p739yb.VI3TfJlk
    public final void serialize(Bb.XbU7b encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iOsx7Pl0E = osx7Pl0E(obj);
        Ab.XbU7b xbU7b = this.aXYSYCVY;
        Bb.LNd998w lNd998wEgsKh = encoder.egsKh(xbU7b, iOsx7Pl0E);
        bsO5Vo(lNd998wEgsKh, obj, iOsx7Pl0E);
        lNd998wEgsKh.aXYSYCVY(xbU7b);
    }
}
