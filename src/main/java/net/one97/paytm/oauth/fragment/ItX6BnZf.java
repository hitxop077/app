package net.one97.paytm.oauth.fragment;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ItX6BnZf implements u7rjw8k1.O5Z56VT6 {
    public final HashMap eszJ2B0a = new HashMap();

    public static ItX6BnZf fromBundle(Bundle bundle) {
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        bundle.setClassLoader(ItX6BnZf.class.getClassLoader());
        if (bundle.containsKey("mobileNumber")) {
            itX6BnZf.eszJ2B0a.put("mobileNumber", bundle.getString("mobileNumber"));
        } else {
            itX6BnZf.eszJ2B0a.put("mobileNumber", null);
        }
        if (!bundle.containsKey("stateToken")) {
            itX6BnZf.eszJ2B0a.put("stateToken", null);
            return itX6BnZf;
        }
        itX6BnZf.eszJ2B0a.put("stateToken", bundle.getString("stateToken"));
        return itX6BnZf;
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
        ItX6BnZf itX6BnZf = (ItX6BnZf) obj;
        if (this.eszJ2B0a.containsKey("mobileNumber") != itX6BnZf.eszJ2B0a.containsKey("mobileNumber")) {
            return false;
        }
        if (eszJ2B0a() == null ? itX6BnZf.eszJ2B0a() != null : !eszJ2B0a().equals(itX6BnZf.eszJ2B0a())) {
            return false;
        }
        if (this.eszJ2B0a.containsKey("stateToken") != itX6BnZf.eszJ2B0a.containsKey("stateToken")) {
            return false;
        }
        return aXYSYCVY() == null ? itX6BnZf.aXYSYCVY() == null : aXYSYCVY().equals(itX6BnZf.aXYSYCVY());
    }

    public String eszJ2B0a() {
        return (String) this.eszJ2B0a.get("mobileNumber");
    }

    public int hashCode() {
        return (((eszJ2B0a() != null ? eszJ2B0a().hashCode() : 0) + 31) * 31) + (aXYSYCVY() != null ? aXYSYCVY().hashCode() : 0);
    }

    public String toString() {
        return "SetNewPasswordFragmentArgs{mobileNumber=" + eszJ2B0a() + ", stateToken=" + aXYSYCVY() + "}";
    }
}
