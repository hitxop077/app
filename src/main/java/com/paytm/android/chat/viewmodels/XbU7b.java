package com.paytm.android.chat.viewmodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final int aXYSYCVY;
    public final p217h2.LNd998w eLbhX59K;
    public final p217h2.ZKBAd eszJ2B0a;

    public XbU7b(p217h2.ZKBAd onboardingConfig, int i10, p217h2.LNd998w bankDetailsConfig) {
        Intrinsics.checkNotNullParameter(onboardingConfig, "onboardingConfig");
        Intrinsics.checkNotNullParameter(bankDetailsConfig, "bankDetailsConfig");
        this.eszJ2B0a = onboardingConfig;
        this.aXYSYCVY = i10;
        this.eLbhX59K = bankDetailsConfig;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final p217h2.ZKBAd eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && this.aXYSYCVY == xbU7b.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K);
    }

    public final p217h2.LNd998w eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "ProfileUIConfig(onboardingConfig=" + this.eszJ2B0a + ", maxGroupMembers=" + this.aXYSYCVY + ", bankDetailsConfig=" + this.eLbhX59K + ")";
    }
}
