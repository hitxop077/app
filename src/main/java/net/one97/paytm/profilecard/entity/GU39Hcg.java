package net.one97.paytm.profilecard.entity;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public final boolean aXYSYCVY;
    public final String dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String oZ7qYn;
    public final Bitmap osx7Pl0E;
    public final String rjljd6i;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public GU39Hcg(String defaultBankName, boolean z10, boolean z11, boolean z12, boolean z13, Bitmap bitmap, String vpaAddress, String maskedAccountNumber, String upiNumber, String bankLogoUrl) {
        Intrinsics.checkNotNullParameter(defaultBankName, "defaultBankName");
        Intrinsics.checkNotNullParameter(vpaAddress, "vpaAddress");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        Intrinsics.checkNotNullParameter(upiNumber, "upiNumber");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        this.eszJ2B0a = defaultBankName;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = bitmap;
        this.dUI84 = vpaAddress;
        this.oZ7qYn = maskedAccountNumber;
        this.rjljd6i = upiNumber;
        this.zPJpxWz = bankLogoUrl;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && this.zDWsfFRp == gU39Hcg.zDWsfFRp && this.ivfTYNl == gU39Hcg.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && Intrinsics.areEqual(this.oZ7qYn, gU39Hcg.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, gU39Hcg.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, gU39Hcg.zPJpxWz);
    }

    public final String eszJ2B0a() {
        return this.zPJpxWz;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31;
        Bitmap bitmap = this.osx7Pl0E;
        return ((((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode();
    }

    public final String ivfTYNl() {
        return this.rjljd6i;
    }

    public final boolean oZ7qYn() {
        return this.eLbhX59K;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "UserQRProfileData(defaultBankName=" + this.eszJ2B0a + ", isLinkBankAccount=" + this.aXYSYCVY + ", isRetry=" + this.eLbhX59K + ", isUPIUser=" + this.zDWsfFRp + ", isUpiProfileExist=" + this.ivfTYNl + ", qrCodeImage=" + this.osx7Pl0E + ", vpaAddress=" + this.dUI84 + ", maskedAccountNumber=" + this.oZ7qYn + ", upiNumber=" + this.rjljd6i + ", bankLogoUrl=" + this.zPJpxWz + ")";
    }

    public final Bitmap zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final boolean zPJpxWz() {
        return this.ivfTYNl;
    }
}
