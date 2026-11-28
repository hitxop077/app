package p560sb;

import Ab.Bv3FS;
import Ab.XbU7b;
import Bb.N1vNRFSd;
import Bb.RFQ3AA8;
import Cb.YcaGN;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p440ob.LNd998w;
import p739yb.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI implements AAnYcst {
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: sb.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2238MY3jR extends Lambda implements Function1 {
            public static final C2238MY3jR INSTANCE = new C2238MY3jR();

            public C2238MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Ab.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Ab.MY3jR buildClassSerialDescriptor) {
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                buildClassSerialDescriptor.eszJ2B0a("nanoseconds", YcaGN.eszJ2B0a.getDescriptor(), CollectionsKt.emptyList(), false);
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final XbU7b invoke() {
            return Bv3FS.zDWsfFRp("kotlinx.datetime.TimeBased", new XbU7b[0], C2238MY3jR.INSTANCE);
        }
    }

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w.N1vNRFSd deserialize(N1vNRFSd decoder) {
        long jRtsRj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        XbU7b descriptor = getDescriptor();
        RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(descriptor);
        boolean z10 = true;
        if (!rfq3aa8ELbhX59K.rjljd6i()) {
            long jRtsRj2 = 0;
            boolean z11 = false;
            while (true) {
                Lx1jI lx1jI = eszJ2B0a;
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(lx1jI.getDescriptor());
                if (iC1pvtY == -1) {
                    z10 = z11;
                    jRtsRj = jRtsRj2;
                    break;
                }
                if (iC1pvtY != 0) {
                    RFQ3AA8.eszJ2B0a(iC1pvtY);
                    throw new KotlinNothingValueException();
                }
                jRtsRj2 = rfq3aa8ELbhX59K.rtsRj(lx1jI.getDescriptor(), 0);
                z11 = true;
            }
        } else {
            jRtsRj = rfq3aa8ELbhX59K.rtsRj(eszJ2B0a.getDescriptor(), 0);
        }
        Unit unit = Unit.INSTANCE;
        rfq3aa8ELbhX59K.aXYSYCVY(descriptor);
        if (z10) {
            return new LNd998w.N1vNRFSd(jRtsRj);
        }
        throw new p739yb.RFQ3AA8("nanoseconds", getDescriptor().oZ7qYn());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, LNd998w.N1vNRFSd value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        XbU7b descriptor = getDescriptor();
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(descriptor);
        lNd998wELbhX59K.jdF33N(eszJ2B0a.getDescriptor(), 0, value.getNanoseconds());
        lNd998wELbhX59K.aXYSYCVY(descriptor);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return (XbU7b) aXYSYCVY.getValue();
    }
}
