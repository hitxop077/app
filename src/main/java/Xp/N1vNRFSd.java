package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.KpPYc30;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B5\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\"\u0010\u001c\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006&"}, d2 = {"LXp/N1vNRFSd;", "", "", "seen0", "", "LXp/Lx1jI;", p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION, "LXp/AAnYcst;", "campaign", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;LXp/AAnYcst;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "zDWsfFRp", "(LXp/N1vNRFSd;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/util/List;", "eLbhX59K", "()Ljava/util/List;", "setTransactions", "(Ljava/util/List;)V", "getTransactions$annotations", "()V", "aXYSYCVY", "LXp/AAnYcst;", "()LXp/AAnYcst;", "setCampaign", "(LXp/AAnYcst;)V", "getCampaign$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] eLbhX59K = {new Cb.N1vNRFSd(Lx1jI.MY3jR.eszJ2B0a), null};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public AAnYcst campaign;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public List transactions;

    /* JADX INFO: renamed from: Xp.N1vNRFSd$AAnYcst, reason: from kotlin metadata */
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
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.BulkTagInfoModel", mY3jR, 2);
            kpPYc30.uYRSwDm(p497q7.SFMiYa.COUNTLY_EVENT_KEY_TRANSACTION, true);
            kpPYc30.uYRSwDm("campaign", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final N1vNRFSd deserialize(Bb.N1vNRFSd decoder) {
            List list;
            AAnYcst aAnYcst;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            p739yb.AAnYcst[] aAnYcstArr = N1vNRFSd.eLbhX59K;
            FjjWA4N fjjWA4N = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                list = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, aAnYcstArr[0], null);
                aAnYcst = (AAnYcst) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, AAnYcst.MY3jR.eszJ2B0a, null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                List list2 = null;
                AAnYcst aAnYcst2 = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    if (iC1pvtY == -1) {
                        z10 = false;
                    } else if (iC1pvtY == 0) {
                        list2 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, aAnYcstArr[0], list2);
                        i11 |= 1;
                    } else {
                        if (iC1pvtY != 1) {
                            throw new p739yb.AXWzg4r(iC1pvtY);
                        }
                        aAnYcst2 = (AAnYcst) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, AAnYcst.MY3jR.eszJ2B0a, aAnYcst2);
                        i11 |= 2;
                    }
                }
                list = list2;
                aAnYcst = aAnYcst2;
                i10 = i11;
            }
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new N1vNRFSd(i10, list, aAnYcst, fjjWA4N);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(N1vNRFSd.eLbhX59K[0]), p768zb.MY3jR.mTWLV(AAnYcst.MY3jR.eszJ2B0a)};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, N1vNRFSd value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            N1vNRFSd.zDWsfFRp(value, lNd998wELbhX59K, xbU7b);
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

    public /* synthetic */ N1vNRFSd(int i10, List list, AAnYcst aAnYcst, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.transactions = null;
        } else {
            this.transactions = list;
        }
        if ((i10 & 2) == 0) {
            this.campaign = null;
        } else {
            this.campaign = aAnYcst;
        }
    }

    public static final /* synthetic */ void zDWsfFRp(N1vNRFSd self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = eLbhX59K;
        if (output.rtsRj(serialDesc, 0) || self.transactions != null) {
            output.uTIfLNK0(serialDesc, 0, aAnYcstArr[0], self.transactions);
        }
        if (!output.rtsRj(serialDesc, 1) && self.campaign == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 1, AAnYcst.MY3jR.eszJ2B0a, self.campaign);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final AAnYcst getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final List getTransactions() {
        return this.transactions;
    }
}
