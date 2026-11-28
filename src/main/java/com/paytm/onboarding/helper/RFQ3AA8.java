package com.paytm.onboarding.helper;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public NUIvmoc eszJ2B0a;
    public boolean ivfTYNl;
    public boolean zDWsfFRp;

    public RFQ3AA8(NUIvmoc medium, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(medium, "medium");
        this.eszJ2B0a = medium;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
    }

    public final NUIvmoc aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        return toString().equals(toString());
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return Objects.hash(this.eszJ2B0a, Boolean.valueOf(this.aXYSYCVY), Boolean.valueOf(this.eLbhX59K), Boolean.valueOf(this.zDWsfFRp), Boolean.valueOf(this.ivfTYNl));
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "[" + this.eszJ2B0a + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.aXYSYCVY + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.eLbhX59K + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.zDWsfFRp + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + this.ivfTYNl + "]";
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
