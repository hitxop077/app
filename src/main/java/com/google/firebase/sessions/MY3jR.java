package com.google.firebase.sessions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final JmXmcSi ivfTYNl;
    public final List osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String packageName, String versionName, String appBuildVersion, String deviceManufacturer, JmXmcSi currentProcessDetails, List appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.eszJ2B0a = packageName;
        this.aXYSYCVY = versionName;
        this.eLbhX59K = appBuildVersion;
        this.zDWsfFRp = deviceManufacturer;
        this.ivfTYNl = currentProcessDetails;
        this.osx7Pl0E = appProcessDetails;
    }

    public final List aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final JmXmcSi eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.eszJ2B0a + ", versionName=" + this.aXYSYCVY + ", appBuildVersion=" + this.eLbhX59K + ", deviceManufacturer=" + this.zDWsfFRp + ", currentProcessDetails=" + this.ivfTYNl + ", appProcessDetails=" + this.osx7Pl0E + ')';
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
