package com.google.firebase.sessions.settings;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final Double aXYSYCVY;
    public final Integer eLbhX59K;
    public final Boolean eszJ2B0a;
    public final Long ivfTYNl;
    public final Integer zDWsfFRp;

    public N1vNRFSd(Boolean bool, Double d10, Integer num, Integer num2, Long l10) {
        this.eszJ2B0a = bool;
        this.aXYSYCVY = d10;
        this.eLbhX59K = num;
        this.zDWsfFRp = num2;
        this.ivfTYNl = l10;
    }

    public final Long aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final Boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual((Object) this.aXYSYCVY, (Object) n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl);
    }

    public final Integer eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        Boolean bool = this.eszJ2B0a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.ivfTYNl;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final Double ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "SessionConfigs(sessionEnabled=" + this.eszJ2B0a + ", sessionSamplingRate=" + this.aXYSYCVY + ", sessionRestartTimeout=" + this.eLbhX59K + ", cacheDuration=" + this.zDWsfFRp + ", cacheUpdatedTime=" + this.ivfTYNl + ')';
    }

    public final Integer zDWsfFRp() {
        return this.eLbhX59K;
    }
}
