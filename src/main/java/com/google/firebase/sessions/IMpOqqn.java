package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn {
    public final ZKBAd aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final HicDZW eszJ2B0a;

    public IMpOqqn(HicDZW eventType, ZKBAd sessionData, AAnYcst applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.eszJ2B0a = eventType;
        this.aXYSYCVY = sessionData;
        this.eLbhX59K = applicationInfo;
    }

    public final HicDZW aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final ZKBAd eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        return this.eszJ2B0a == iMpOqqn.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, iMpOqqn.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, iMpOqqn.eLbhX59K);
    }

    public final AAnYcst eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "SessionEvent(eventType=" + this.eszJ2B0a + ", sessionData=" + this.aXYSYCVY + ", applicationInfo=" + this.eLbhX59K + ')';
    }
}
