package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB%\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"LXp/GU39Hcg;", "", "", "seen0", "", "status", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "aXYSYCVY", "(LXp/GU39Hcg;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/lang/String;", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getStatus$annotations", "()V", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public String status;

    /* JADX INFO: renamed from: Xp.GU39Hcg$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR implements GMtmhHQ {
        private static final Ab.XbU7b descriptor;
        public static final MY3jR eszJ2B0a;

        static {
            MY3jR mY3jR = new MY3jR();
            eszJ2B0a = mY3jR;
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.BulkTagScratchCardInfoItem", mY3jR, 1);
            kpPYc30.uYRSwDm("status", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final GU39Hcg deserialize(Bb.N1vNRFSd decoder) {
            String str;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            int i10 = 1;
            FjjWA4N fjjWA4N = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, null);
            } else {
                boolean z10 = true;
                int i11 = 0;
                str = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    if (iC1pvtY == -1) {
                        z10 = false;
                    } else {
                        if (iC1pvtY != 0) {
                            throw new p739yb.AXWzg4r(iC1pvtY);
                        }
                        str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, str);
                        i11 = 1;
                    }
                }
                i10 = i11;
            }
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new GU39Hcg(i10, str, fjjWA4N);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(HUwff.eszJ2B0a)};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, GU39Hcg value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            GU39Hcg.aXYSYCVY(value, lNd998wELbhX59K, xbU7b);
            lNd998wELbhX59K.aXYSYCVY(xbU7b);
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }

        @Override // Cb.GMtmhHQ
        public p739yb.AAnYcst[] typeParametersSerializers() {
            return GMtmhHQ.MY3jR.eszJ2B0a(this);
        }
    }

    public /* synthetic */ GU39Hcg(int i10, String str, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.status = null;
        } else {
            this.status = str;
        }
    }

    public static final /* synthetic */ void aXYSYCVY(GU39Hcg self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (!output.rtsRj(serialDesc, 0) && self.status == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.status);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getStatus() {
        return this.status;
    }
}
