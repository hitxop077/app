package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final LNd998w aXYSYCVY;
    public final double eLbhX59K;
    public final LNd998w eszJ2B0a;

    public N1vNRFSd(LNd998w performance, LNd998w crashlytics, double d10) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.eszJ2B0a = performance;
        this.aXYSYCVY = crashlytics;
        this.eLbhX59K = d10;
    }

    public final LNd998w aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final double eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && Double.compare(this.eLbhX59K, n1vNRFSd.eLbhX59K) == 0;
    }

    public final LNd998w eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Double.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "DataCollectionStatus(performance=" + this.eszJ2B0a + ", crashlytics=" + this.aXYSYCVY + ", sessionSamplingRate=" + this.eLbhX59K + ')';
    }
}
