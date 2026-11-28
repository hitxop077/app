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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#$B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0014\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"LXp/AXWzg4r;", "", "", "seen0", "LXp/O5Z56VT6;", "scratchCard", "", "bucketName", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILXp/O5Z56VT6;Ljava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "eszJ2B0a", "(LXp/AXWzg4r;LBb/LNd998w;LAb/XbU7b;)V", "LXp/O5Z56VT6;", "getScratchCard", "()LXp/O5Z56VT6;", "setScratchCard", "(LXp/O5Z56VT6;)V", "getScratchCard$annotations", "()V", "aXYSYCVY", "Ljava/lang/String;", "getBucketName", "()Ljava/lang/String;", "setBucketName", "(Ljava/lang/String;)V", "getBucketName$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public String bucketName;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public O5Z56VT6 scratchCard;

    /* JADX INFO: renamed from: Xp.AXWzg4r$AAnYcst, reason: from kotlin metadata */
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
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.SupercashGameStageGratificationModel", mY3jR, 2);
            kpPYc30.uYRSwDm("scratchcard", true);
            kpPYc30.uYRSwDm("bucket_name", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final AXWzg4r deserialize(Bb.N1vNRFSd decoder) {
            O5Z56VT6 o5z56vt6;
            String str;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            FjjWA4N fjjWA4N = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                o5z56vt6 = (O5Z56VT6) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, O5Z56VT6.MY3jR.eszJ2B0a, null);
                str = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, HUwff.eszJ2B0a, null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                o5z56vt6 = null;
                String str2 = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    if (iC1pvtY == -1) {
                        z10 = false;
                    } else if (iC1pvtY == 0) {
                        o5z56vt6 = (O5Z56VT6) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, O5Z56VT6.MY3jR.eszJ2B0a, o5z56vt6);
                        i11 |= 1;
                    } else {
                        if (iC1pvtY != 1) {
                            throw new p739yb.AXWzg4r(iC1pvtY);
                        }
                        str2 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, HUwff.eszJ2B0a, str2);
                        i11 |= 2;
                    }
                }
                str = str2;
                i10 = i11;
            }
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new AXWzg4r(i10, o5z56vt6, str, fjjWA4N);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(O5Z56VT6.MY3jR.eszJ2B0a), p768zb.MY3jR.mTWLV(HUwff.eszJ2B0a)};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, AXWzg4r value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            AXWzg4r.eszJ2B0a(value, lNd998wELbhX59K, xbU7b);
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

    public /* synthetic */ AXWzg4r(int i10, O5Z56VT6 o5z56vt6, String str, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.scratchCard = null;
        } else {
            this.scratchCard = o5z56vt6;
        }
        if ((i10 & 2) == 0) {
            this.bucketName = null;
        } else {
            this.bucketName = str;
        }
    }

    public static final /* synthetic */ void eszJ2B0a(AXWzg4r self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || self.scratchCard != null) {
            output.uTIfLNK0(serialDesc, 0, O5Z56VT6.MY3jR.eszJ2B0a, self.scratchCard);
        }
        if (!output.rtsRj(serialDesc, 1) && self.bucketName == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.bucketName);
    }
}
