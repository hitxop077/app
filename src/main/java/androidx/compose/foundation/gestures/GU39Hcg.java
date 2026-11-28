package androidx.compose.foundation.gestures;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public static final int aXYSYCVY = androidx.compose.runtime.collection.AAnYcst.zYD7SXW6;
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new Lx1jI.MY3jR[16], 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Lx1jI.MY3jR $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI.MY3jR mY3jR) {
            super(1);
            this.$request = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            GU39Hcg.this.eszJ2B0a.nyeBEo(this.$request);
        }
    }

    public final void aXYSYCVY(Throwable th2) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        kotlinx.coroutines.SFMiYa[] sFMiYaArr = new kotlinx.coroutines.SFMiYa[iBsO5Vo];
        for (int i10 = 0; i10 < iBsO5Vo; i10++) {
            sFMiYaArr[i10] = ((Lx1jI.MY3jR) aAnYcst.oyaOvpOs()[i10]).eszJ2B0a();
        }
        for (int i11 = 0; i11 < iBsO5Vo; i11++) {
            sFMiYaArr[i11].osx7Pl0E(th2);
        }
        if (!this.eszJ2B0a.c1pvtY()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public final boolean eLbhX59K(Lx1jI.MY3jR mY3jR) {
        fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) mY3jR.aXYSYCVY().invoke();
        if (hicDZW == null) {
            kotlinx.coroutines.SFMiYa sFMiYaEszJ2B0a = mY3jR.eszJ2B0a();
            Result.Companion companion = Result.INSTANCE;
            sFMiYaEszJ2B0a.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            return false;
        }
        mY3jR.eszJ2B0a().wtGiK9b(new MY3jR(mY3jR));
        IntRange intRange = new IntRange(0, this.eszJ2B0a.bsO5Vo() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                fu36n3.HicDZW hicDZW2 = (fu36n3.HicDZW) ((Lx1jI.MY3jR) this.eszJ2B0a.oyaOvpOs()[last]).aXYSYCVY().invoke();
                if (hicDZW2 != null) {
                    fu36n3.HicDZW hicDZWMTWLV = hicDZW.mTWLV(hicDZW2);
                    if (!Intrinsics.areEqual(hicDZWMTWLV, hicDZW)) {
                        if (!Intrinsics.areEqual(hicDZWMTWLV, hicDZW2)) {
                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                            int iBsO5Vo = this.eszJ2B0a.bsO5Vo() - 1;
                            if (iBsO5Vo <= last) {
                                while (true) {
                                    ((Lx1jI.MY3jR) this.eszJ2B0a.oyaOvpOs()[last]).eszJ2B0a().osx7Pl0E(cancellationException);
                                    if (iBsO5Vo == last) {
                                        break;
                                    }
                                    iBsO5Vo++;
                                }
                            }
                        }
                    } else {
                        this.eszJ2B0a.aXYSYCVY(last + 1, mY3jR);
                        return true;
                    }
                }
                if (last != first) {
                    last--;
                }
            }
        }
        this.eszJ2B0a.aXYSYCVY(0, mY3jR);
        return true;
    }

    public final void zDWsfFRp() {
        IntRange intRange = new IntRange(0, this.eszJ2B0a.bsO5Vo() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                ((Lx1jI.MY3jR) this.eszJ2B0a.oyaOvpOs()[first]).eszJ2B0a().resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.eszJ2B0a.q1ORKN();
    }
}
