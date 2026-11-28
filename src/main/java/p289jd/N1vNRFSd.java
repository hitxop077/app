package p289jd;

import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends GU39Hcg {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public transient XbU7b eszJ2B0a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(XbU7b homeEventType) {
        this(homeEventType, null, null, 6, null);
        Intrinsics.checkNotNullParameter(homeEventType, "homeEventType");
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final XbU7b eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ N1vNRFSd(XbU7b xbU7b, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public N1vNRFSd(XbU7b homeEventType, String str, String str2) {
        Intrinsics.checkNotNullParameter(homeEventType, "homeEventType");
        this.eszJ2B0a = homeEventType;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
    }
}
