package p560sb;

import Ab.Bv3FS;
import Ab.XbU7b;
import Bb.N1vNRFSd;
import Bb.RFQ3AA8;
import Cb.RNKsLmd;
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
import p739yb.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements AAnYcst {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: sb.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2237MY3jR extends Lambda implements Function1 {
            public static final C2237MY3jR INSTANCE = new C2237MY3jR();

            public C2237MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Ab.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Ab.MY3jR buildClassSerialDescriptor) {
                Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                buildClassSerialDescriptor.eszJ2B0a("days", RNKsLmd.eszJ2B0a.getDescriptor(), CollectionsKt.emptyList(), false);
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final XbU7b invoke() {
            return Bv3FS.zDWsfFRp("kotlinx.datetime.DayBased", new XbU7b[0], C2237MY3jR.INSTANCE);
        }
    }

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ob.LNd998w.RFQ3AA8 deserialize(N1vNRFSd decoder) {
        int iIvfTYNl;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        XbU7b descriptor = getDescriptor();
        RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(descriptor);
        boolean z10 = true;
        if (!rfq3aa8ELbhX59K.rjljd6i()) {
            iIvfTYNl = 0;
            boolean z11 = false;
            while (true) {
                LNd998w lNd998w = eszJ2B0a;
                int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(lNd998w.getDescriptor());
                if (iC1pvtY == -1) {
                    z10 = z11;
                    break;
                }
                if (iC1pvtY != 0) {
                    RFQ3AA8.eszJ2B0a(iC1pvtY);
                    throw new KotlinNothingValueException();
                }
                iIvfTYNl = rfq3aa8ELbhX59K.ivfTYNl(lNd998w.getDescriptor(), 0);
                z11 = true;
            }
        } else {
            iIvfTYNl = rfq3aa8ELbhX59K.ivfTYNl(eszJ2B0a.getDescriptor(), 0);
        }
        Unit unit = Unit.INSTANCE;
        rfq3aa8ELbhX59K.aXYSYCVY(descriptor);
        if (z10) {
            return new ob.LNd998w.RFQ3AA8(iIvfTYNl);
        }
        throw new p739yb.RFQ3AA8("days", getDescriptor().oZ7qYn());
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, ob.LNd998w.RFQ3AA8 value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        XbU7b descriptor = getDescriptor();
        Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(descriptor);
        lNd998wELbhX59K.eTQUrp(eszJ2B0a.getDescriptor(), 0, value.getDays());
        lNd998wELbhX59K.aXYSYCVY(descriptor);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public XbU7b getDescriptor() {
        return (XbU7b) aXYSYCVY.getValue();
    }
}
