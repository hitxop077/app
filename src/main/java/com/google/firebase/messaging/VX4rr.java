package com.google.firebase.messaging;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr {
    public static final Pattern zDWsfFRp = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public VX4rr(String str, String str2) {
        this.eszJ2B0a = zDWsfFRp(str2, str);
        this.aXYSYCVY = str;
        this.eLbhX59K = str + "!" + str2;
    }

    public static VX4rr eszJ2B0a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new VX4rr(strArrSplit[0], strArrSplit[1]);
    }

    public static String zDWsfFRp(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2);
            str = str.substring(8);
        }
        if (str == null || !zDWsfFRp.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VX4rr)) {
            return false;
        }
        VX4rr vX4rr = (VX4rr) obj;
        return this.eszJ2B0a.equals(vX4rr.eszJ2B0a) && this.aXYSYCVY.equals(vX4rr.aXYSYCVY);
    }

    public int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.aXYSYCVY, this.eszJ2B0a);
    }

    public String ivfTYNl() {
        return this.eLbhX59K;
    }
}
