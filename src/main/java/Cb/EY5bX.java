package Cb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GMtmhHQ {
        public final /* synthetic */ p739yb.AAnYcst eszJ2B0a;

        public MY3jR(p739yb.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // Cb.GMtmhHQ
        public p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{this.eszJ2B0a};
        }

        @Override // p739yb.MY3jR
        public Object deserialize(Bb.N1vNRFSd decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public Ab.XbU7b getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // p739yb.VI3TfJlk
        public void serialize(Bb.XbU7b encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }
    }

    public static final Ab.XbU7b eszJ2B0a(String name, p739yb.AAnYcst primitiveSerializer) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new ZKBAd(name, new MY3jR(primitiveSerializer));
    }
}
