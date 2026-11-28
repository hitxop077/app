package p656vg;

import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final AAnYcst ivfTYNl = new AAnYcst(false, null, null, 6, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(Intent intent) {
            return eszJ2B0a(intent != null ? intent.getExtras() : null);
        }

        public final AAnYcst eszJ2B0a(Bundle bundle) {
            String string = bundle != null ? bundle.getString("oauth_login_referrer_name") : null;
            if (string == null) {
                string = "";
            }
            String string2 = StringsKt.trim((CharSequence) string).toString();
            String string3 = bundle != null ? bundle.getString("oauth_login_referral_code") : null;
            String string4 = StringsKt.trim((CharSequence) (string3 != null ? string3 : "")).toString();
            boolean z10 = true;
            if ((bundle == null || !bundle.getBoolean("oauth_login_referral_active", false)) && string2.length() <= 0 && string4.length() <= 0) {
                z10 = false;
            }
            return new AAnYcst(z10, string2, string4);
        }

        public MY3jR() {
        }
    }

    public AAnYcst(boolean z10, String referrerName, String referralCode) {
        Intrinsics.checkNotNullParameter(referrerName, "referrerName");
        Intrinsics.checkNotNullParameter(referralCode, "referralCode");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = referrerName;
        this.eLbhX59K = referralCode;
    }

    public final Bundle aXYSYCVY() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("oauth_login_referral_active", this.eszJ2B0a);
        bundle.putString("oauth_login_referrer_name", this.aXYSYCVY);
        bundle.putString("oauth_login_referral_code", this.eLbhX59K);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "LoginClientParams(referralActive=" + this.eszJ2B0a + ", referrerName=" + this.aXYSYCVY + ", referralCode=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ AAnYcst(boolean z10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2);
    }
}
