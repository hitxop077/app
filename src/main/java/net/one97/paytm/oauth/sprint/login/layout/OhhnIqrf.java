package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class OhhnIqrf {
    public static final AAnYcst eszJ2B0a = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LayoutConfig dUI84(XaeRKn xaeRKn) {
            return new LayoutConfig(xaeRKn.osx7Pl0E(), (String) null, "localjson", xaeRKn.zDWsfFRp(), (Map) null, 18, (DefaultConstructorMarker) null);
        }

        public final SprintModel oZ7qYn(XaeRKn xaeRKn) {
            return new SprintModel(dUI84(xaeRKn), osx7Pl0E(xaeRKn), null, null, null, null, null, null, null, 508, null);
        }

        public final DataConfig osx7Pl0E(XaeRKn xaeRKn) {
            return new DataConfig(xaeRKn.ivfTYNl(), null, "localjson", xaeRKn.eLbhX59K(), null, null, 50, null);
        }

        public final String q1ORKN(String url, XaeRKn assets) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(assets, "assets");
            return assets.oZ7qYn() + Ctz0A.eszJ2B0a.aXYSYCVY(url);
        }

        public final String qLLw0g(String url, XaeRKn assets) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(assets, "assets");
            return assets.dUI84() + Ctz0A.eszJ2B0a.aXYSYCVY(url);
        }

        public final DataConfig rjljd6i(String str, String str2) {
            return new DataConfig(str, null, "network", str2, null, null, 50, null);
        }

        public final OhhnIqrf uTIfLNK0(XaeRKn assets, String str, String str2) {
            Intrinsics.checkNotNullParameter(assets, "assets");
            Ctz0A ctz0A = Ctz0A.eszJ2B0a;
            String strZDWsfFRp = ctz0A.zDWsfFRp(str);
            String strZDWsfFRp2 = ctz0A.zDWsfFRp(str2);
            if (strZDWsfFRp == null && strZDWsfFRp2 == null) {
                return new MY3jR(assets);
            }
            if (strZDWsfFRp != null && strZDWsfFRp2 == null) {
                return new RFQ3AA8(strZDWsfFRp, assets);
            }
            if (strZDWsfFRp == null && strZDWsfFRp2 != null) {
                return new LNd998w(strZDWsfFRp2, assets);
            }
            Intrinsics.checkNotNull(strZDWsfFRp);
            Intrinsics.checkNotNull(strZDWsfFRp2);
            return new N1vNRFSd(strZDWsfFRp, strZDWsfFRp2, assets);
        }

        public final LayoutConfig zPJpxWz(String str, String str2) {
            return new LayoutConfig(str, (String) null, "network", str2, (Map) null, 18, (DefaultConstructorMarker) null);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends OhhnIqrf {
        public final String aXYSYCVY;
        public final XaeRKn eLbhX59K;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String url, XaeRKn assets) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.aXYSYCVY = url;
            this.eLbhX59K = assets;
            this.zDWsfFRp = OhhnIqrf.eszJ2B0a.qLLw0g(url, assets);
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "RemoteData(url=" + this.aXYSYCVY + ", assets=" + this.eLbhX59K + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends OhhnIqrf {
        public final XaeRKn aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(XaeRKn assets) {
            super(null);
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.aXYSYCVY = assets;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Bundled(assets=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends OhhnIqrf {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final String osx7Pl0E;
        public final XaeRKn zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String layoutUrl, String dataUrl, XaeRKn assets) {
            super(null);
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.aXYSYCVY = layoutUrl;
            this.eLbhX59K = dataUrl;
            this.zDWsfFRp = assets;
            AAnYcst aAnYcst = OhhnIqrf.eszJ2B0a;
            this.ivfTYNl = aAnYcst.q1ORKN(layoutUrl, assets);
            this.osx7Pl0E = aAnYcst.qLLw0g(dataUrl, assets);
        }

        public final String eLbhX59K() {
            return this.osx7Pl0E;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp);
        }

        public int hashCode() {
            return (((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public final String osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "RemoteLayoutAndData(layoutUrl=" + this.aXYSYCVY + ", dataUrl=" + this.eLbhX59K + ", assets=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends OhhnIqrf {
        public final String aXYSYCVY;
        public final XaeRKn eLbhX59K;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String url, XaeRKn assets) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(assets, "assets");
            this.aXYSYCVY = url;
            this.eLbhX59K = assets;
            this.zDWsfFRp = OhhnIqrf.eszJ2B0a.q1ORKN(url, assets);
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Remote(url=" + this.aXYSYCVY + ", assets=" + this.eLbhX59K + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public /* synthetic */ OhhnIqrf(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SprintModel aXYSYCVY(XaeRKn assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        if (this instanceof MY3jR) {
            return eszJ2B0a.oZ7qYn(assets);
        }
        if (this instanceof RFQ3AA8) {
            AAnYcst aAnYcst = eszJ2B0a;
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this;
            return new SprintModel(aAnYcst.zPJpxWz(rfq3aa8.zDWsfFRp(), rfq3aa8.eLbhX59K()), aAnYcst.osx7Pl0E(assets), null, null, null, null, null, null, null, 508, null);
        }
        if (this instanceof LNd998w) {
            AAnYcst aAnYcst2 = eszJ2B0a;
            LayoutConfig layoutConfigDUI84 = aAnYcst2.dUI84(assets);
            LNd998w lNd998w = (LNd998w) this;
            return new SprintModel(layoutConfigDUI84, aAnYcst2.rjljd6i(lNd998w.zDWsfFRp(), lNd998w.eLbhX59K()), null, null, null, null, null, null, null, 508, null);
        }
        if (!(this instanceof N1vNRFSd)) {
            throw new NoWhenBranchMatchedException();
        }
        AAnYcst aAnYcst3 = eszJ2B0a;
        N1vNRFSd n1vNRFSd = (N1vNRFSd) this;
        return new SprintModel(aAnYcst3.zPJpxWz(n1vNRFSd.osx7Pl0E(), n1vNRFSd.ivfTYNl()), aAnYcst3.rjljd6i(n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K()), null, null, null, null, null, null, null, 508, null);
    }

    public final SprintModel eszJ2B0a(XaeRKn assets, SprintModel sheetModel) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(sheetModel, "sheetModel");
        if (this instanceof MY3jR) {
            return sheetModel;
        }
        SprintModel sprintModelAXYSYCVY = aXYSYCVY(assets);
        return new SprintModel(sprintModelAXYSYCVY.getLayout(), sprintModelAXYSYCVY.getData(), null, sheetModel.getExtras(), null, null, null, null, null, 500, null);
    }

    public OhhnIqrf() {
    }
}
