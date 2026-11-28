package p183g;

import an89d.NUIvmoc;
import android.content.Context;
import android.text.TextUtils;
import f5zilcb.Lx1jI;
import f5zilcb.U080F;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public String aXYSYCVY;
        public String dUI84;
        public String eLbhX59K;
        public String eszJ2B0a;
        public String ivfTYNl;
        public String osx7Pl0E;
        public String zDWsfFRp;

        public AAnYcst aXYSYCVY(String str) {
            this.eszJ2B0a = VVpVRy.oZ7qYn(str, "ApiKey must be set.");
            return this;
        }

        public AAnYcst eLbhX59K(String str) {
            this.aXYSYCVY = VVpVRy.oZ7qYn(str, "ApplicationId must be set.");
            return this;
        }

        public VI3TfJlk eszJ2B0a() {
            return new VI3TfJlk(this.aXYSYCVY, this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }

        public AAnYcst ivfTYNl(String str) {
            this.dUI84 = str;
            return this;
        }

        public AAnYcst zDWsfFRp(String str) {
            this.ivfTYNl = str;
            return this;
        }
    }

    public static VI3TfJlk eszJ2B0a(Context context) {
        U080F u080f = new U080F(context);
        String strEszJ2B0a = u080f.eszJ2B0a("google_app_id");
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return null;
        }
        return new VI3TfJlk(strEszJ2B0a, u080f.eszJ2B0a("google_api_key"), u080f.eszJ2B0a("firebase_database_url"), u080f.eszJ2B0a("ga_trackingId"), u080f.eszJ2B0a("gcm_defaultSenderId"), u080f.eszJ2B0a("google_storage_bucket"), u080f.eszJ2B0a("project_id"));
    }

    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Lx1jI.eszJ2B0a(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && Lx1jI.eszJ2B0a(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && Lx1jI.eszJ2B0a(this.eLbhX59K, vI3TfJlk.eLbhX59K) && Lx1jI.eszJ2B0a(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && Lx1jI.eszJ2B0a(this.ivfTYNl, vI3TfJlk.ivfTYNl) && Lx1jI.eszJ2B0a(this.osx7Pl0E, vI3TfJlk.osx7Pl0E) && Lx1jI.eszJ2B0a(this.dUI84, vI3TfJlk.dUI84);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.aXYSYCVY, this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
    }

    public String ivfTYNl() {
        return this.dUI84;
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("applicationId", this.aXYSYCVY).eszJ2B0a("apiKey", this.eszJ2B0a).eszJ2B0a("databaseUrl", this.eLbhX59K).eszJ2B0a("gcmSenderId", this.ivfTYNl).eszJ2B0a("storageBucket", this.osx7Pl0E).eszJ2B0a("projectId", this.dUI84).toString();
    }

    public String zDWsfFRp() {
        return this.ivfTYNl;
    }

    public VI3TfJlk(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        VVpVRy.jAM6dcNA(!NUIvmoc.eszJ2B0a(str), "ApplicationId must be set.");
        this.aXYSYCVY = str;
        this.eszJ2B0a = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
        this.osx7Pl0E = str6;
        this.dUI84 = str7;
    }
}
