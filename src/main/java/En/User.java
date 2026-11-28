package En;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: En.O5Z56VT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*+B%\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u001eR4\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0!8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010#\u0012\u0004\b'\u0010 \u001a\u0004\b\u001a\u0010$\"\u0004\b%\u0010&¨\u0006,"}, d2 = {"LEn/O5Z56VT6;", "", "", "seen0", "", "userId", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "zDWsfFRp", "(LEn/O5Z56VT6;LBb/LNd998w;LAb/XbU7b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "setUserId", "(Ljava/lang/String;)V", "getUserId$annotations", "()V", "", "Lkotlinx/serialization/json/JsonElement;", "Ljava/util/Map;", "()Ljava/util/Map;", "eLbhX59K", "(Ljava/util/Map;)V", "getExtras$annotations", p497q7.SFMiYa.EXTRAS, "Companion", "MY3jR", "AAnYcst", "sf-multiplatform_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class User {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public Map extras;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    public String userId;

    /* JADX INFO: renamed from: En.O5Z56VT6$AAnYcst, reason: from kotlin metadata */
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

    /* JADX INFO: renamed from: En.O5Z56VT6$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR implements GMtmhHQ {
        private static final Ab.XbU7b descriptor;
        public static final MY3jR eszJ2B0a;

        static {
            MY3jR mY3jR = new MY3jR();
            eszJ2B0a = mY3jR;
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.storefront.multiplatform.model.User", mY3jR, 1);
            kpPYc30.uYRSwDm("user_id", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final User deserialize(Bb.N1vNRFSd decoder) {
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
            return new User(i10, str, fjjWA4N);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(HUwff.eszJ2B0a)};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, User value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            User.zDWsfFRp(value, lNd998wELbhX59K, xbU7b);
            lNd998wELbhX59K.aXYSYCVY(xbU7b);
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ User(int i10, String str, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.userId = null;
        } else {
            this.userId = str;
        }
        this.extras = new LinkedHashMap();
    }

    public static final /* synthetic */ void zDWsfFRp(User self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (!output.rtsRj(serialDesc, 0) && self.userId == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.userId);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final void eLbhX59K(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extras = map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof User) && Intrinsics.areEqual(this.userId, ((User) other).userId);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Map getExtras() {
        return this.extras;
    }

    public int hashCode() {
        String str = this.userId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "User(userId=" + this.userId + ")";
    }
}
