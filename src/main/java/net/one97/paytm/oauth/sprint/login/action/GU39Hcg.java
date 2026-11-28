package net.one97.paytm.oauth.sprint.login.action;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "Snapshot(countBeforeIncrement=" + this.eszJ2B0a + ", freshLogin=" + this.aXYSYCVY + ")";
        }
    }

    public final MY3jR eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("oauth_native_landing_analytics", 0);
        int i10 = sharedPreferences.getInt("login_page_opened", 0);
        boolean z10 = i10 == 0;
        sharedPreferences.edit().putInt("login_page_opened", i10 + 1).apply();
        return new MY3jR(i10, z10);
    }
}
