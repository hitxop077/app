package p381mc;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final Map rjljd6i;
    public final String zDWsfFRp;

    public MY3jR(String tenant, String org2, String businessVertical, String scenario, String scenarioSubType, String channel, String partner, String subOrg, Map scenarioData) {
        Intrinsics.checkNotNullParameter(tenant, "tenant");
        Intrinsics.checkNotNullParameter(org2, "org");
        Intrinsics.checkNotNullParameter(businessVertical, "businessVertical");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(scenarioSubType, "scenarioSubType");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(subOrg, "subOrg");
        Intrinsics.checkNotNullParameter(scenarioData, "scenarioData");
        this.eszJ2B0a = tenant;
        this.aXYSYCVY = org2;
        this.eLbhX59K = businessVertical;
        this.zDWsfFRp = scenario;
        this.ivfTYNl = scenarioSubType;
        this.osx7Pl0E = channel;
        this.dUI84 = partner;
        this.oZ7qYn = subOrg;
        this.rjljd6i = scenarioData;
    }

    public final String aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode();
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String oZ7qYn() {
        return this.oZ7qYn;
    }

    public final Map osx7Pl0E() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "AgenticBotConfig(tenant=" + this.eszJ2B0a + ", org=" + this.aXYSYCVY + ", businessVertical=" + this.eLbhX59K + ", scenario=" + this.zDWsfFRp + ", scenarioSubType=" + this.ivfTYNl + ", channel=" + this.osx7Pl0E + ", partner=" + this.dUI84 + ", subOrg=" + this.oZ7qYn + ", scenarioData=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }
}
