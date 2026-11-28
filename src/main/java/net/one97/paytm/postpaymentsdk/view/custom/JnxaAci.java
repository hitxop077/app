package net.one97.paytm.postpaymentsdk.view.custom;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JnxaAci {
    public final Function1 aXYSYCVY;
    public final Function0 eLbhX59K;
    public final Function2 eszJ2B0a;
    public final Function0 ivfTYNl;
    public final Function1 osx7Pl0E;
    public final Function0 zDWsfFRp;

    public JnxaAci(Function2 onCtaClick, Function1 onCopyReference, Function0 onRendered, Function0 onConvenienceFeeShown, Function0 onConversionDetailsClick, Function1 onPaymentDetailsExpandToggled) {
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Intrinsics.checkNotNullParameter(onCopyReference, "onCopyReference");
        Intrinsics.checkNotNullParameter(onRendered, "onRendered");
        Intrinsics.checkNotNullParameter(onConvenienceFeeShown, "onConvenienceFeeShown");
        Intrinsics.checkNotNullParameter(onConversionDetailsClick, "onConversionDetailsClick");
        Intrinsics.checkNotNullParameter(onPaymentDetailsExpandToggled, "onPaymentDetailsExpandToggled");
        this.eszJ2B0a = onCtaClick;
        this.aXYSYCVY = onCopyReference;
        this.eLbhX59K = onRendered;
        this.zDWsfFRp = onConvenienceFeeShown;
        this.ivfTYNl = onConversionDetailsClick;
        this.osx7Pl0E = onPaymentDetailsExpandToggled;
    }

    public final Function0 aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final Function1 eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JnxaAci)) {
            return false;
        }
        JnxaAci jnxaAci = (JnxaAci) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jnxaAci.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jnxaAci.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jnxaAci.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jnxaAci.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, jnxaAci.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, jnxaAci.osx7Pl0E);
    }

    public final Function0 eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final Function1 ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final Function0 osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "PrimaryCardRevampCallbacks(onCtaClick=" + this.eszJ2B0a + ", onCopyReference=" + this.aXYSYCVY + ", onRendered=" + this.eLbhX59K + ", onConvenienceFeeShown=" + this.zDWsfFRp + ", onConversionDetailsClick=" + this.ivfTYNl + ", onPaymentDetailsExpandToggled=" + this.osx7Pl0E + ")";
    }

    public final Function2 zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
