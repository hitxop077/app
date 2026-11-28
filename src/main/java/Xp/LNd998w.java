package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\"#B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b \u0010\u001a\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"LXp/LNd998w;", "", "", "seen0", "", "redemptionType", "LXp/GU39Hcg;", "scratchCardInfo", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;LXp/GU39Hcg;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "eLbhX59K", "(LXp/LNd998w;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/lang/String;", "()Ljava/lang/String;", "setRedemptionType", "(Ljava/lang/String;)V", "getRedemptionType$annotations", "()V", "aXYSYCVY", "LXp/GU39Hcg;", "()LXp/GU39Hcg;", "setScratchCardInfo", "(LXp/GU39Hcg;)V", "getScratchCardInfo$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public GU39Hcg scratchCardInfo;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public String redemptionType;

    /* JADX INFO: renamed from: Xp.LNd998w$AAnYcst, reason: from kotlin metadata */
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
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.BulkTagGratificationItem", mY3jR, 2);
            kpPYc30.uYRSwDm("redemptionType", true);
            kpPYc30.uYRSwDm("scratchCardInfo", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final LNd998w deserialize(Bb.N1vNRFSd decoder) {
            String str;
            GU39Hcg gU39Hcg;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            FjjWA4N fjjWA4N = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, null);
                gU39Hcg = (GU39Hcg) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, GU39Hcg.MY3jR.eszJ2B0a, null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                str = null;
                GU39Hcg gU39Hcg2 = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    if (iC1pvtY == -1) {
                        z10 = false;
                    } else if (iC1pvtY == 0) {
                        str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, HUwff.eszJ2B0a, str);
                        i11 |= 1;
                    } else {
                        if (iC1pvtY != 1) {
                            throw new p739yb.AXWzg4r(iC1pvtY);
                        }
                        gU39Hcg2 = (GU39Hcg) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, GU39Hcg.MY3jR.eszJ2B0a, gU39Hcg2);
                        i11 |= 2;
                    }
                }
                gU39Hcg = gU39Hcg2;
                i10 = i11;
            }
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new LNd998w(i10, str, gU39Hcg, fjjWA4N);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(HUwff.eszJ2B0a), p768zb.MY3jR.mTWLV(GU39Hcg.MY3jR.eszJ2B0a)};
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }

        @Override // Cb.GMtmhHQ
        public p739yb.AAnYcst[] typeParametersSerializers() {
            return GMtmhHQ.MY3jR.eszJ2B0a(this);
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b xbU7b, LNd998w value) {
            Intrinsics.checkNotNullParameter(xbU7b, zkhTrzmEWKTQ.JewkNKOUYuMfhU);
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b2 = descriptor;
            Bb.LNd998w lNd998wELbhX59K = xbU7b.eLbhX59K(xbU7b2);
            LNd998w.eLbhX59K(value, lNd998wELbhX59K, xbU7b2);
            lNd998wELbhX59K.aXYSYCVY(xbU7b2);
        }
    }

    public /* synthetic */ LNd998w(int i10, String str, GU39Hcg gU39Hcg, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.redemptionType = null;
        } else {
            this.redemptionType = str;
        }
        if ((i10 & 2) == 0) {
            this.scratchCardInfo = null;
        } else {
            this.scratchCardInfo = gU39Hcg;
        }
    }

    public static final /* synthetic */ void eLbhX59K(LNd998w self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || self.redemptionType != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.redemptionType);
        }
        if (!output.rtsRj(serialDesc, 1) && self.scratchCardInfo == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 1, GU39Hcg.MY3jR.eszJ2B0a, self.scratchCardInfo);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final GU39Hcg getScratchCardInfo() {
        return this.scratchCardInfo;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getRedemptionType() {
        return this.redemptionType;
    }
}
