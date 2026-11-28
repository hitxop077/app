package Fn;

import En.SfResponseData;
import En.VI3TfJlk;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public final List aXYSYCVY;
    public final String dUI84;
    public final List eLbhX59K;
    public final SfResponseData eszJ2B0a;
    public final List ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final N1vNRFSd q1ORKN;
    public final VI3TfJlk qLLw0g;
    public final Long rjljd6i;
    public final Hn.RFQ3AA8 uTIfLNK0;
    public final List zDWsfFRp;
    public final String zPJpxWz;

    public XbU7b(SfResponseData cleaned, List widgets, List sfWidgets, List nonUiWidgets, List walkthrough, String str, String str2, String str3, Long l10, String str4, VI3TfJlk platform, N1vNRFSd meta, Hn.RFQ3AA8 intents) {
        Intrinsics.checkNotNullParameter(cleaned, "cleaned");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUiWidgets, "nonUiWidgets");
        Intrinsics.checkNotNullParameter(walkthrough, "walkthrough");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(intents, "intents");
        this.eszJ2B0a = cleaned;
        this.aXYSYCVY = widgets;
        this.eLbhX59K = sfWidgets;
        this.zDWsfFRp = nonUiWidgets;
        this.ivfTYNl = walkthrough;
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
        this.rjljd6i = l10;
        this.zPJpxWz = str4;
        this.qLLw0g = platform;
        this.q1ORKN = meta;
        this.uTIfLNK0 = intents;
    }

    public final String aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final List eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84) && Intrinsics.areEqual(this.oZ7qYn, xbU7b.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, xbU7b.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, xbU7b.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0);
    }

    public final SfResponseData eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
        String str = this.osx7Pl0E;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oZ7qYn;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.rjljd6i;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str4 = this.zPJpxWz;
        return ((((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode();
    }

    public final List ivfTYNl() {
        return this.eLbhX59K;
    }

    public final List osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "SanitizedResult(cleaned=" + this.eszJ2B0a + ", widgets=" + this.aXYSYCVY + ", sfWidgets=" + this.eLbhX59K + ", nonUiWidgets=" + this.zDWsfFRp + ", walkthrough=" + this.ivfTYNl + ", tooltipType=" + this.osx7Pl0E + ", storefrontUiType=" + this.dUI84 + ", dataParsingUiType=" + this.oZ7qYn + ", pageId=" + this.rjljd6i + ", langId=" + this.zPJpxWz + ", platform=" + this.qLLw0g + ", meta=" + this.q1ORKN + ", intents=" + this.uTIfLNK0 + ")";
    }

    public final VI3TfJlk zDWsfFRp() {
        return this.qLLw0g;
    }
}
