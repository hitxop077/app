package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final AXWzg4r ivfTYNl;
    public final MY3jR osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String appId, String deviceModel, String sessionSdkVersion, String osVersion, AXWzg4r logEnvironment, MY3jR androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.eszJ2B0a = appId;
        this.aXYSYCVY = deviceModel;
        this.eLbhX59K = sessionSdkVersion;
        this.zDWsfFRp = osVersion;
        this.ivfTYNl = logEnvironment;
        this.osx7Pl0E = androidAppInfo;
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
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E);
    }

    public final MY3jR eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "ApplicationInfo(appId=" + this.eszJ2B0a + ", deviceModel=" + this.aXYSYCVY + ", sessionSdkVersion=" + this.eLbhX59K + ", osVersion=" + this.zDWsfFRp + ", logEnvironment=" + this.ivfTYNl + ", androidAppInfo=" + this.osx7Pl0E + ')';
    }

    public final AXWzg4r zDWsfFRp() {
        return this.ivfTYNl;
    }
}
