package p702x3;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final Integer dUI84;
    public final Boolean eLbhX59K;
    public final String eszJ2B0a;
    public final Integer ivfTYNl;
    public final Integer oZ7qYn;
    public final Integer osx7Pl0E;
    public final Long q1ORKN;
    public final Integer qLLw0g;
    public final Integer rjljd6i;
    public final Map uTIfLNK0;
    public final Boolean zDWsfFRp;
    public final Long zPJpxWz;

    public AAnYcst(String userName, String password, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Long l10, Integer num6, Long l11, Map map) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(password, "password");
        this.eszJ2B0a = userName;
        this.aXYSYCVY = password;
        this.eLbhX59K = bool;
        this.zDWsfFRp = bool2;
        this.ivfTYNl = num;
        this.osx7Pl0E = num2;
        this.dUI84 = num3;
        this.oZ7qYn = num4;
        this.rjljd6i = num5;
        this.zPJpxWz = l10;
        this.qLLw0g = num6;
        this.q1ORKN = l11;
        this.uTIfLNK0 = map;
    }

    public final Integer aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final Integer dUI84() {
        return this.dUI84;
    }

    public final Integer eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aAnYcst.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, aAnYcst.uTIfLNK0);
    }

    public final Boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        Boolean bool = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.rjljd6i;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l10 = this.zPJpxWz;
        int iHashCode9 = (iHashCode8 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num6 = this.qLLw0g;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l11 = this.q1ORKN;
        int iHashCode11 = (iHashCode10 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Map map = this.uTIfLNK0;
        return iHashCode11 + (map != null ? map.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.oZ7qYn;
    }

    public final Integer oZ7qYn() {
        return this.rjljd6i;
    }

    public final Map osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public final Long q1ORKN() {
        return this.zPJpxWz;
    }

    public final Integer qLLw0g() {
        return this.qLLw0g;
    }

    public final Long rjljd6i() {
        return this.q1ORKN;
    }

    public String toString() {
        return "EMQXConnectionOption(userName=" + this.eszJ2B0a + ", password=" + this.aXYSYCVY + ", automaticReconnect=" + this.eLbhX59K + ", cleanStart=" + this.zDWsfFRp + ", automaticReconnectMinDelaySec=" + this.ivfTYNl + ", automaticReconnectMaxDelaySec=" + this.osx7Pl0E + ", keepAliveIntervalSec=" + this.dUI84 + ", connectionTimeoutSec=" + this.oZ7qYn + ", maxReconnectDelayMillis=" + this.rjljd6i + ", sessionExpiryIntervalSec=" + this.zPJpxWz + ", receiveMaximum=" + this.qLLw0g + ", maximumPacketSize=" + this.q1ORKN + ", customWebSocketHeaders=" + this.uTIfLNK0 + ")";
    }

    public final String uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final Boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final String zPJpxWz() {
        return this.aXYSYCVY;
    }
}
