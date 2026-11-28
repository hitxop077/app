package net.one97.paytm.phoenix.analytics;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.ContainerType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final String eszJ2B0a = "Domain Access Control";
    public final String aXYSYCVY = "custom_event";
    public final String eLbhX59K = "Domain Blacklisted";
    public final String zDWsfFRp = "Domain Redirection Denied";
    public final String ivfTYNl = "Checkbox Selected";
    public final String osx7Pl0E = "Checkbox Not Selected";
    public final String dUI84 = "Deeplink Redirection Allowed";
    public final String oZ7qYn = "Deeplink Redirection Denied";

    public final String aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public final W7Cnq5 eszJ2B0a(String appName, String appCategory, String str, String str2, String appUniqueId, ContainerType containerType) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appCategory, "appCategory");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        return new W7Cnq5(this.eszJ2B0a, appUniqueId, containerType).eLbhX59K(appName).osx7Pl0E(appCategory).dUI84(String.valueOf(str)).oZ7qYn(String.valueOf(str2)).eszJ2B0a(this.aXYSYCVY).mTWLV(this.aXYSYCVY);
    }

    public final String ivfTYNl() {
        return this.oZ7qYn;
    }

    public final void oZ7qYn(String eventAction, String eventLabel5, W7Cnq5 data, net.one97.paytm.phoenix.N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel5, "eventLabel5");
        Intrinsics.checkNotNullParameter(data, "data");
        data.aXYSYCVY(eventAction).rjljd6i(eventLabel5);
        if (n1vNRFSd != null) {
            n1vNRFSd.dUI84(data);
        }
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }
}
