package D7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW extends GU39Hcg {
    public final String dUI84;
    public final GU39Hcg osx7Pl0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(GU39Hcg traceGroupInfo, String traceSessionId) {
        super(traceGroupInfo.eLbhX59K(), traceGroupInfo.aXYSYCVY(), traceGroupInfo.ivfTYNl(), traceGroupInfo.eszJ2B0a(), traceGroupInfo.zDWsfFRp());
        Intrinsics.checkNotNullParameter(traceGroupInfo, "traceGroupInfo");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        this.osx7Pl0E = traceGroupInfo;
        this.dUI84 = traceSessionId;
    }

    public static /* synthetic */ HicDZW dUI84(HicDZW hicDZW, GU39Hcg gU39Hcg, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gU39Hcg = hicDZW.osx7Pl0E;
        }
        if ((i10 & 2) != 0) {
            str = hicDZW.dUI84;
        }
        return hicDZW.osx7Pl0E(gU39Hcg, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.osx7Pl0E, hicDZW.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, hicDZW.dUI84);
    }

    public int hashCode() {
        return (this.osx7Pl0E.hashCode() * 31) + this.dUI84.hashCode();
    }

    public final String oZ7qYn() {
        return this.dUI84;
    }

    public final HicDZW osx7Pl0E(GU39Hcg traceGroupInfo, String traceSessionId) {
        Intrinsics.checkNotNullParameter(traceGroupInfo, "traceGroupInfo");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        return new HicDZW(traceGroupInfo, traceSessionId);
    }

    public String toString() {
        return "TraceInfo(traceGroupInfo=" + this.osx7Pl0E + ", traceSessionId=" + this.dUI84 + ")";
    }
}
