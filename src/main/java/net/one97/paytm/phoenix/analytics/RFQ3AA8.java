package net.one97.paytm.phoenix.analytics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public boolean osx7Pl0E;
    public Integer zDWsfFRp;

    public RFQ3AA8(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.eszJ2B0a = errorMessage;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean dUI84() {
        return this.osx7Pl0E;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final Integer ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn(String str) {
        this.aXYSYCVY = str;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final void q1ORKN(Integer num) {
        this.zDWsfFRp = num;
    }

    public final void qLLw0g(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final void rjljd6i(String str) {
        this.eLbhX59K = str;
    }

    public String toString() {
        return "LoadErrorData(errorMessage=" + this.eszJ2B0a + ")";
    }

    public final void uTIfLNK0(String str) {
        this.ivfTYNl = str;
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public final void zPJpxWz(String str) {
        this.dUI84 = str;
    }
}
