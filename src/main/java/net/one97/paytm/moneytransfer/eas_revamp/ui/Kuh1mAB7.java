package net.one97.paytm.moneytransfer.eas_revamp.ui;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Kuh1mAB7 {
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final Pair ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean rjljd6i;
    public final boolean zDWsfFRp;

    public Kuh1mAB7(boolean z10, boolean z11, boolean z12, boolean z13, Pair hapticConfig, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(hapticConfig, "hapticConfig");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
        this.ivfTYNl = hapticConfig;
        this.osx7Pl0E = z14;
        this.dUI84 = z15;
        this.oZ7qYn = z16;
        this.rjljd6i = z17;
    }

    public final boolean aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final boolean dUI84() {
        return this.dUI84;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kuh1mAB7)) {
            return false;
        }
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
        return this.eszJ2B0a == kuh1mAB7.eszJ2B0a && this.aXYSYCVY == kuh1mAB7.aXYSYCVY && this.eLbhX59K == kuh1mAB7.eLbhX59K && this.zDWsfFRp == kuh1mAB7.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, kuh1mAB7.ivfTYNl) && this.osx7Pl0E == kuh1mAB7.osx7Pl0E && this.dUI84 == kuh1mAB7.dUI84 && this.oZ7qYn == kuh1mAB7.oZ7qYn && this.rjljd6i == kuh1mAB7.rjljd6i;
    }

    public final Pair eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i);
    }

    public final boolean ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final boolean oZ7qYn() {
        return this.rjljd6i;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "EasComposeGtmUiSnapshot(isAmountAnimationEnabled=" + this.eszJ2B0a + ", isCalculatorAnimationEnabled=" + this.aXYSYCVY + ", isSuggestedMsgEnabled=" + this.eLbhX59K + ", useSmallDecimalFormatting=" + this.zDWsfFRp + ", hapticConfig=" + this.ivfTYNl + ", isAmountInWordsEnabled=" + this.osx7Pl0E + ", isCursorEnabled=" + this.dUI84 + ", p2mPaymentAddressVisibility=" + this.oZ7qYn + ", isProfileSectionNewEnabled=" + this.rjljd6i + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
