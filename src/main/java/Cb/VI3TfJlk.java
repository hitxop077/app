package Cb;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk extends MY3jR {
    public final p739yb.AAnYcst eszJ2B0a;

    public /* synthetic */ VI3TfJlk(p739yb.AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public abstract Ab.XbU7b getDescriptor();

    @Override // Cb.MY3jR
    public final void oZ7qYn(Bb.RFQ3AA8 decoder, Object obj, int i10, int i11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            rjljd6i(decoder, i10 + i12, obj, false);
        }
    }

    @Override // Cb.MY3jR
    public void rjljd6i(Bb.RFQ3AA8 decoder, int i10, Object obj, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        yxejkub(obj, i10, Bb.RFQ3AA8.eImdmIyv(decoder, getDescriptor(), i10, this.eszJ2B0a, null, 8, null));
    }

    @Override // p739yb.VI3TfJlk
    public void serialize(Bb.XbU7b encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iOsx7Pl0E = osx7Pl0E(obj);
        Ab.XbU7b descriptor = getDescriptor();
        Bb.LNd998w lNd998wEgsKh = encoder.egsKh(descriptor, iOsx7Pl0E);
        Iterator itIvfTYNl = ivfTYNl(obj);
        for (int i10 = 0; i10 < iOsx7Pl0E; i10++) {
            lNd998wEgsKh.wtGiK9b(getDescriptor(), i10, this.eszJ2B0a, itIvfTYNl.next());
        }
        lNd998wEgsKh.aXYSYCVY(descriptor);
    }

    public abstract void yxejkub(Object obj, int i10, Object obj2);

    public VI3TfJlk(p739yb.AAnYcst aAnYcst) {
        super(null);
        this.eszJ2B0a = aAnYcst;
    }
}
