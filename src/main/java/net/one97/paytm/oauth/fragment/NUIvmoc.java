package net.one97.paytm.oauth.fragment;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NUIvmoc implements u7rjw8k1.O5Z56VT6 {
    public final HashMap eszJ2B0a = new HashMap();

    public static NUIvmoc fromBundle(Bundle bundle) {
        NUIvmoc nUIvmoc = new NUIvmoc();
        bundle.setClassLoader(NUIvmoc.class.getClassLoader());
        if (bundle.containsKey("mobileNumber")) {
            nUIvmoc.eszJ2B0a.put("mobileNumber", bundle.getString("mobileNumber"));
        } else {
            nUIvmoc.eszJ2B0a.put("mobileNumber", null);
        }
        if (!bundle.containsKey("stateToken")) {
            nUIvmoc.eszJ2B0a.put("stateToken", null);
            return nUIvmoc;
        }
        nUIvmoc.eszJ2B0a.put("stateToken", bundle.getString("stateToken"));
        return nUIvmoc;
    }

    public String aXYSYCVY() {
        return (String) this.eszJ2B0a.get("stateToken");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        if (this.eszJ2B0a.containsKey("mobileNumber") != nUIvmoc.eszJ2B0a.containsKey("mobileNumber")) {
            return false;
        }
        if (eszJ2B0a() == null ? nUIvmoc.eszJ2B0a() != null : !eszJ2B0a().equals(nUIvmoc.eszJ2B0a())) {
            return false;
        }
        if (this.eszJ2B0a.containsKey("stateToken") != nUIvmoc.eszJ2B0a.containsKey("stateToken")) {
            return false;
        }
        return aXYSYCVY() == null ? nUIvmoc.aXYSYCVY() == null : aXYSYCVY().equals(nUIvmoc.aXYSYCVY());
    }

    public String eszJ2B0a() {
        return (String) this.eszJ2B0a.get("mobileNumber");
    }

    public int hashCode() {
        return (((eszJ2B0a() != null ? eszJ2B0a().hashCode() : 0) + 31) * 31) + (aXYSYCVY() != null ? aXYSYCVY().hashCode() : 0);
    }

    public String toString() {
        return "ForgotEnterOtpFragmentArgs{mobileNumber=" + eszJ2B0a() + ", stateToken=" + aXYSYCVY() + "}";
    }
}
