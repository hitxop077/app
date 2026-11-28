package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JmXmcSi implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final JmXmcSi osx7Pl0E = new JmXmcSi("", "", "", "");
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JmXmcSi(String bankDisplayName, String bankLogoUrl, String ifsc, String accRefId) {
        Intrinsics.checkNotNullParameter(bankDisplayName, "bankDisplayName");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.eszJ2B0a = bankDisplayName;
        this.aXYSYCVY = bankLogoUrl;
        this.eLbhX59K = ifsc;
        this.zDWsfFRp = accRefId;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jmXmcSi.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jmXmcSi.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jmXmcSi.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "SelfLinkedBanksUIData(bankDisplayName=" + this.eszJ2B0a + ", bankLogoUrl=" + this.aXYSYCVY + ", ifsc=" + this.eLbhX59K + ", accRefId=" + this.zDWsfFRp + ")";
    }
}
