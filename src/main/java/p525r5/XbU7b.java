package p525r5;

import com.paytm.eventflux.sdk.HicDZW;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final MY3jR eszJ2B0a;
    public final String aXYSYCVY = "|";
    public final int eLbhX59K = 500;
    public final String zDWsfFRp = SFMiYa.ELLIPSIZE;

    public XbU7b(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static final CharSequence qLLw0g(HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return String.valueOf(it2.getValue());
    }

    public static final CharSequence rjljd6i(HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return String.valueOf(it2.getValue());
    }

    public final void dUI84(String publisherName, HicDZW eventType, String exceptionMessage) {
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.PARSING_ERROR, publisherName, String.valueOf(eventType.getValue()), exceptionMessage, null, 16, null));
        }
    }

    public final void eLbhX59K(String publisherName, String subscriberName, HicDZW eventType) {
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.CYCLE_DETECTION, publisherName, String.valueOf(eventType.getValue()), publisherName + "|" + subscriberName, null, 16, null));
        }
    }

    public final void ivfTYNl(String publisherName, HicDZW type) {
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        Intrinsics.checkNotNullParameter(type, "type");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.POST_EVENT, publisherName, String.valueOf(type.getValue()), null, null, 24, null));
        }
    }

    public final void oZ7qYn(String publisherName, List eventTypes) {
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        Intrinsics.checkNotNullParameter(eventTypes, "eventTypes");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.PUBLISHER_REGISTRATION, publisherName, CollectionsKt.joinToString$default(eventTypes, this.aXYSYCVY, null, null, this.eLbhX59K, this.zDWsfFRp, new Function1() { // from class: r5.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XbU7b.rjljd6i((HicDZW) obj);
                }
            }, 6, null), null, null, 24, null));
        }
    }

    public final void osx7Pl0E(String publisherName, int i10) {
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.INVALID_EVENT, publisherName, String.valueOf(i10), "Invalid Event Id", null, 16, null));
        }
    }

    public final void zDWsfFRp(String subscriberName, String publisherName, HicDZW type, boolean z10) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        Intrinsics.checkNotNullParameter(type, "type");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.HANDLE_EVENT, subscriberName, String.valueOf(type.getValue()), publisherName, String.valueOf(z10)));
        }
    }

    public final void zPJpxWz(String subscriberName, List eventTypes) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Intrinsics.checkNotNullParameter(eventTypes, "eventTypes");
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(new AAnYcst(RFQ3AA8.SUBSCRIBER_REGISTRATION, subscriberName, CollectionsKt.joinToString$default(eventTypes, this.aXYSYCVY, null, null, this.eLbhX59K, this.zDWsfFRp, new Function1() { // from class: r5.N1vNRFSd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XbU7b.qLLw0g((HicDZW) obj);
                }
            }, 6, null), null, null, 24, null));
        }
    }
}
