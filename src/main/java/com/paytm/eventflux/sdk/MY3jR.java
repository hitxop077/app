package com.paytm.eventflux.sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public GU39Hcg aXYSYCVY;
    public JQAVH eLbhX59K;
    public HicDZW eszJ2B0a;

    public MY3jR(HicDZW type, GU39Hcg gU39Hcg, JQAVH publisher) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        this.eszJ2B0a = type;
        this.aXYSYCVY = gU39Hcg;
        this.eLbhX59K = publisher;
    }

    public final JQAVH aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final HicDZW eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final GU39Hcg eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        return ((iHashCode + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Event(type=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", publisher=" + this.eLbhX59K + ")";
    }
}
