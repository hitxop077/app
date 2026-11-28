package net.one97.paytm.oauth.fragment;

import android.os.Bundle;
import java.util.HashMap;
import u7rjw8k1.Db8eU7XV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Db8eU7XV {
        public final HashMap eszJ2B0a;

        public String aXYSYCVY() {
            return (String) this.eszJ2B0a.get("mobileNumber");
        }

        public String eLbhX59K() {
            return (String) this.eszJ2B0a.get("stateToken");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            if (this.eszJ2B0a.containsKey("mobileNumber") != mY3jR.eszJ2B0a.containsKey("mobileNumber")) {
                return false;
            }
            if (aXYSYCVY() == null ? mY3jR.aXYSYCVY() != null : !aXYSYCVY().equals(mY3jR.aXYSYCVY())) {
                return false;
            }
            if (this.eszJ2B0a.containsKey("stateToken") != mY3jR.eszJ2B0a.containsKey("stateToken")) {
                return false;
            }
            if (eLbhX59K() == null ? mY3jR.eLbhX59K() == null : eLbhX59K().equals(mY3jR.eLbhX59K())) {
                return eszJ2B0a() == mY3jR.eszJ2B0a();
            }
            return false;
        }

        @Override // u7rjw8k1.Db8eU7XV
        public int eszJ2B0a() {
            return p261ig.VI3TfJlk.navActionSetPassword;
        }

        @Override // u7rjw8k1.Db8eU7XV
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.eszJ2B0a.containsKey("mobileNumber")) {
                bundle.putString("mobileNumber", (String) this.eszJ2B0a.get("mobileNumber"));
            } else {
                bundle.putString("mobileNumber", null);
            }
            if (this.eszJ2B0a.containsKey("stateToken")) {
                bundle.putString("stateToken", (String) this.eszJ2B0a.get("stateToken"));
                return bundle;
            }
            bundle.putString("stateToken", null);
            return bundle;
        }

        public int hashCode() {
            return (((((aXYSYCVY() != null ? aXYSYCVY().hashCode() : 0) + 31) * 31) + (eLbhX59K() != null ? eLbhX59K().hashCode() : 0)) * 31) + eszJ2B0a();
        }

        public MY3jR ivfTYNl(String str) {
            this.eszJ2B0a.put("stateToken", str);
            return this;
        }

        public String toString() {
            return "NavActionSetPassword(actionId=" + eszJ2B0a() + "){mobileNumber=" + aXYSYCVY() + ", stateToken=" + eLbhX59K() + "}";
        }

        public MY3jR zDWsfFRp(String str) {
            this.eszJ2B0a.put("mobileNumber", str);
            return this;
        }

        public MY3jR() {
            this.eszJ2B0a = new HashMap();
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }
}
