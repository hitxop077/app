package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VX4rr implements p739yb.AAnYcst {
    public final Ab.XbU7b aXYSYCVY;
    public final p739yb.AAnYcst eszJ2B0a;

    public VX4rr(p739yb.AAnYcst serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.eszJ2B0a = serializer;
        this.aXYSYCVY = new ZIAa4n(serializer.getDescriptor());
    }

    @Override // p739yb.MY3jR
    public Object deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.egsKh() ? decoder.mK94T(this.eszJ2B0a) : decoder.osx7Pl0E();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && VX4rr.class == obj.getClass() && Intrinsics.areEqual(this.eszJ2B0a, ((VX4rr) obj).eszJ2B0a);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    @Override // p739yb.VI3TfJlk
    public void serialize(Bb.XbU7b encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj == null) {
            encoder.mK94T();
        } else {
            encoder.fk0tr();
            encoder.q1ORKN(this.eszJ2B0a, obj);
        }
    }
}
