package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.SprintModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class EY5bX {
    public static final AAnYcst eszJ2B0a = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EY5bX aXYSYCVY(String str, String str2) {
            return eszJ2B0a(OhhnIqrf.eszJ2B0a.uTIfLNK0(XaeRKn.dUI84.aXYSYCVY(), str, str2));
        }

        public final EY5bX eszJ2B0a(OhhnIqrf ohhnIqrf) {
            if (ohhnIqrf instanceof OhhnIqrf.MY3jR) {
                return MY3jR.aXYSYCVY;
            }
            if (ohhnIqrf instanceof OhhnIqrf.RFQ3AA8) {
                return new RFQ3AA8(((OhhnIqrf.RFQ3AA8) ohhnIqrf).zDWsfFRp());
            }
            if (ohhnIqrf instanceof OhhnIqrf.LNd998w) {
                return new LNd998w(((OhhnIqrf.LNd998w) ohhnIqrf).zDWsfFRp());
            }
            if (!(ohhnIqrf instanceof OhhnIqrf.N1vNRFSd)) {
                throw new NoWhenBranchMatchedException();
            }
            OhhnIqrf.N1vNRFSd n1vNRFSd = (OhhnIqrf.N1vNRFSd) ohhnIqrf;
            return new N1vNRFSd(n1vNRFSd.osx7Pl0E(), n1vNRFSd.zDWsfFRp());
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends EY5bX {
        public final String aXYSYCVY;
        public final String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.aXYSYCVY = url;
            this.eLbhX59K = OhhnIqrf.eszJ2B0a.qLLw0g(url, XaeRKn.dUI84.aXYSYCVY());
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.aXYSYCVY, ((LNd998w) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "RemoteData(url=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends EY5bX {
        public static final MY3jR aXYSYCVY = new MY3jR();

        public MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends EY5bX {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String layoutUrl, String dataUrl) {
            super(null);
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            this.aXYSYCVY = layoutUrl;
            this.eLbhX59K = dataUrl;
            OhhnIqrf.AAnYcst aAnYcst = OhhnIqrf.eszJ2B0a;
            XaeRKn.MY3jR mY3jR = XaeRKn.dUI84;
            this.zDWsfFRp = aAnYcst.q1ORKN(layoutUrl, mY3jR.aXYSYCVY());
            this.ivfTYNl = aAnYcst.qLLw0g(dataUrl, mY3jR.aXYSYCVY());
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "RemoteLayoutAndData(layoutUrl=" + this.aXYSYCVY + ", dataUrl=" + this.eLbhX59K + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends EY5bX {
        public final String aXYSYCVY;
        public final String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.aXYSYCVY = url;
            this.eLbhX59K = OhhnIqrf.eszJ2B0a.q1ORKN(url, XaeRKn.dUI84.aXYSYCVY());
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.aXYSYCVY, ((RFQ3AA8) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Remote(url=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ EY5bX(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SprintModel aXYSYCVY() {
        return eszJ2B0a().aXYSYCVY(XaeRKn.dUI84.aXYSYCVY());
    }

    public final OhhnIqrf eszJ2B0a() {
        if (Intrinsics.areEqual(this, MY3jR.aXYSYCVY)) {
            return new OhhnIqrf.MY3jR(XaeRKn.dUI84.aXYSYCVY());
        }
        if (this instanceof RFQ3AA8) {
            return new OhhnIqrf.RFQ3AA8(((RFQ3AA8) this).eLbhX59K(), XaeRKn.dUI84.aXYSYCVY());
        }
        if (this instanceof LNd998w) {
            return new OhhnIqrf.LNd998w(((LNd998w) this).eLbhX59K(), XaeRKn.dUI84.aXYSYCVY());
        }
        if (!(this instanceof N1vNRFSd)) {
            throw new NoWhenBranchMatchedException();
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) this;
        return new OhhnIqrf.N1vNRFSd(n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K(), XaeRKn.dUI84.aXYSYCVY());
    }

    public EY5bX() {
    }
}
