package net.one97.paytm.postpaymentsdk.view.custom;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class SvaBAkIt {
    public final androidx.compose.ui.text.font.VI3TfJlk aXYSYCVY;
    public final androidx.compose.ui.text.font.VI3TfJlk eLbhX59K;
    public final androidx.compose.ui.text.font.VI3TfJlk eszJ2B0a;
    public final androidx.compose.ui.text.font.VI3TfJlk zDWsfFRp;

    public SvaBAkIt(androidx.compose.ui.text.font.VI3TfJlk rupee, androidx.compose.ui.text.font.VI3TfJlk currencyCode, androidx.compose.ui.text.font.VI3TfJlk integer, androidx.compose.ui.text.font.VI3TfJlk fraction) {
        Intrinsics.checkNotNullParameter(rupee, "rupee");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(integer, "integer");
        Intrinsics.checkNotNullParameter(fraction, "fraction");
        this.eszJ2B0a = rupee;
        this.aXYSYCVY = currencyCode;
        this.eLbhX59K = integer;
        this.zDWsfFRp = fraction;
    }

    public final androidx.compose.ui.text.font.VI3TfJlk aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final androidx.compose.ui.text.font.VI3TfJlk eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SvaBAkIt)) {
            return false;
        }
        SvaBAkIt svaBAkIt = (SvaBAkIt) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, svaBAkIt.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, svaBAkIt.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, svaBAkIt.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, svaBAkIt.zDWsfFRp);
    }

    public final androidx.compose.ui.text.font.VI3TfJlk eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "PrimaryCardRevampAmountFontFamilies(rupee=" + this.eszJ2B0a + ", currencyCode=" + this.aXYSYCVY + ", integer=" + this.eLbhX59K + ", fraction=" + this.zDWsfFRp + ")";
    }

    public final androidx.compose.ui.text.font.VI3TfJlk zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
