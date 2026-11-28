package net.one97.paytm.oauth.sprint.login.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XaeRKn {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final XaeRKn oZ7qYn = new XaeRKn("sprint-auth/oauth_login.layout.json", "sprint-auth/oauth_login.data.json", "ol_l", "ol_d", "oauth_login_l_", "oauth_login_d_");
    public static final XaeRKn rjljd6i = new XaeRKn("sprint-auth/oauth_login_country_picker.layout.json", "sprint-auth/oauth_login_country_picker.data.json", "ocp_l", "ocp_d", "oauth_login_country_picker_l_", "oauth_login_country_picker_d_");
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XaeRKn aXYSYCVY() {
            return XaeRKn.oZ7qYn;
        }

        public final XaeRKn eszJ2B0a() {
            return XaeRKn.rjljd6i;
        }

        public MY3jR() {
        }
    }

    public XaeRKn(String layoutAsset, String dataAsset, String bundledLayoutCacheTag, String bundledDataCacheTag, String remoteLayoutCacheTagPrefix, String remoteDataCacheTagPrefix) {
        Intrinsics.checkNotNullParameter(layoutAsset, "layoutAsset");
        Intrinsics.checkNotNullParameter(dataAsset, "dataAsset");
        Intrinsics.checkNotNullParameter(bundledLayoutCacheTag, "bundledLayoutCacheTag");
        Intrinsics.checkNotNullParameter(bundledDataCacheTag, "bundledDataCacheTag");
        Intrinsics.checkNotNullParameter(remoteLayoutCacheTagPrefix, "remoteLayoutCacheTagPrefix");
        Intrinsics.checkNotNullParameter(remoteDataCacheTagPrefix, "remoteDataCacheTagPrefix");
        this.eszJ2B0a = layoutAsset;
        this.aXYSYCVY = dataAsset;
        this.eLbhX59K = bundledLayoutCacheTag;
        this.zDWsfFRp = bundledDataCacheTag;
        this.ivfTYNl = remoteLayoutCacheTagPrefix;
        this.osx7Pl0E = remoteDataCacheTagPrefix;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XaeRKn)) {
            return false;
        }
        XaeRKn xaeRKn = (XaeRKn) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xaeRKn.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xaeRKn.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xaeRKn.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xaeRKn.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xaeRKn.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xaeRKn.osx7Pl0E);
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "LoginSprintScreenJsonAssets(layoutAsset=" + this.eszJ2B0a + ", dataAsset=" + this.aXYSYCVY + ", bundledLayoutCacheTag=" + this.eLbhX59K + ", bundledDataCacheTag=" + this.zDWsfFRp + ", remoteLayoutCacheTagPrefix=" + this.ivfTYNl + ", remoteDataCacheTagPrefix=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
