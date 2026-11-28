package net.one97.paytm.oauth.sprint.login.handoff;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final p596tg.W7Cnq5 rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public LNd998w(String mobileRaw, String countryIso, String countryIsd, String mobileNumberSource, String mobileFieldState, boolean z10, boolean z11, boolean z12, p596tg.W7Cnq5 selectedCountry, String str) {
        Intrinsics.checkNotNullParameter(mobileRaw, "mobileRaw");
        Intrinsics.checkNotNullParameter(countryIso, "countryIso");
        Intrinsics.checkNotNullParameter(countryIsd, "countryIsd");
        Intrinsics.checkNotNullParameter(mobileNumberSource, "mobileNumberSource");
        Intrinsics.checkNotNullParameter(mobileFieldState, "mobileFieldState");
        Intrinsics.checkNotNullParameter(selectedCountry, "selectedCountry");
        this.eszJ2B0a = mobileRaw;
        this.aXYSYCVY = countryIso;
        this.eLbhX59K = countryIsd;
        this.zDWsfFRp = mobileNumberSource;
        this.ivfTYNl = mobileFieldState;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
        this.oZ7qYn = z12;
        this.rjljd6i = selectedCountry;
        this.zPJpxWz = str;
        if (StringsKt.isBlank(mobileRaw)) {
            throw new IllegalArgumentException("mobileRaw required");
        }
        if (StringsKt.isBlank(countryIso)) {
            throw new IllegalArgumentException("countryIso required");
        }
        if (StringsKt.isBlank(countryIsd)) {
            throw new IllegalArgumentException("countryIsd required");
        }
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final p596tg.W7Cnq5 dUI84() {
        return this.rjljd6i;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && this.osx7Pl0E == lNd998w.osx7Pl0E && this.dUI84 == lNd998w.dUI84 && this.oZ7qYn == lNd998w.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, lNd998w.zPJpxWz);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
        String str = this.zPJpxWz;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean oZ7qYn() {
        return this.dUI84;
    }

    public final String osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final boolean rjljd6i() {
        return this.oZ7qYn;
    }

    public String toString() {
        return "LoginNativeLandingHandoffPayload(mobileRaw=" + this.eszJ2B0a + ", countryIso=" + this.aXYSYCVY + ", countryIsd=" + this.eLbhX59K + ", mobileNumberSource=" + this.zDWsfFRp + ", mobileFieldState=" + this.ivfTYNl + ", upsConsentProvided=" + this.osx7Pl0E + ", tncCreditConsentProvided=" + this.dUI84 + ", upsConsentBoxVisible=" + this.oZ7qYn + ", selectedCountry=" + this.rjljd6i + ", referralLink=" + this.zPJpxWz + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final boolean zPJpxWz() {
        return this.osx7Pl0E;
    }
}
