package Cb;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class BgOcqi extends MY3jR {
    public final p739yb.AAnYcst aXYSYCVY;
    public final p739yb.AAnYcst eszJ2B0a;

    public /* synthetic */ BgOcqi(p739yb.AAnYcst aAnYcst, p739yb.AAnYcst aAnYcst2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, aAnYcst2);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public abstract Ab.XbU7b getDescriptor();

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public final void rjljd6i(Bb.RFQ3AA8 decoder, int i10, Map builder, boolean z10) {
        int iC1pvtY;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objEImdmIyv = Bb.RFQ3AA8.eImdmIyv(decoder, getDescriptor(), i10, this.eszJ2B0a, null, 8, null);
        if (z10) {
            iC1pvtY = decoder.c1pvtY(getDescriptor());
            if (iC1pvtY != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iC1pvtY).toString());
            }
        } else {
            iC1pvtY = i10 + 1;
        }
        int i11 = iC1pvtY;
        builder.put(objEImdmIyv, (!builder.containsKey(objEImdmIyv) || (this.aXYSYCVY.getDescriptor().getKind() instanceof Ab.N1vNRFSd)) ? Bb.RFQ3AA8.eImdmIyv(decoder, getDescriptor(), i11, this.aXYSYCVY, null, 8, null) : decoder.oyaOvpOs(getDescriptor(), i11, this.aXYSYCVY, MapsKt.getValue(builder, objEImdmIyv)));
    }

    @Override // p739yb.VI3TfJlk
    public void serialize(Bb.XbU7b encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iOsx7Pl0E = osx7Pl0E(obj);
        Ab.XbU7b descriptor = getDescriptor();
        Bb.LNd998w lNd998wEgsKh = encoder.egsKh(descriptor, iOsx7Pl0E);
        Iterator itIvfTYNl = ivfTYNl(obj);
        int i10 = 0;
        while (itIvfTYNl.hasNext()) {
            Map.Entry entry = (Map.Entry) itIvfTYNl.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            lNd998wEgsKh.wtGiK9b(getDescriptor(), i10, uYRSwDm(), key);
            i10 += 2;
            lNd998wEgsKh.wtGiK9b(getDescriptor(), i11, yxejkub(), value);
        }
        lNd998wEgsKh.aXYSYCVY(descriptor);
    }

    public final p739yb.AAnYcst uYRSwDm() {
        return this.eszJ2B0a;
    }

    public final p739yb.AAnYcst yxejkub() {
        return this.aXYSYCVY;
    }

    public BgOcqi(p739yb.AAnYcst aAnYcst, p739yb.AAnYcst aAnYcst2) {
        super(null);
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = aAnYcst2;
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final void oZ7qYn(Bb.RFQ3AA8 decoder, Map builder, int i10, int i11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException(YiyAhAFssd.mfuJltU);
        }
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, i11 * 2), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            rjljd6i(decoder, i10 + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }
}
