package p674w4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final String aXYSYCVY;
    public final Integer dUI84;
    public final String eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final AAnYcst zDWsfFRp;

    public GU39Hcg(MY3jR avatarData, String name, String str, AAnYcst aAnYcst, String str2, String str3, Integer num, String viewHistoryDeeplink) {
        Intrinsics.checkNotNullParameter(avatarData, "avatarData");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(viewHistoryDeeplink, "viewHistoryDeeplink");
        this.eszJ2B0a = avatarData;
        this.aXYSYCVY = name;
        this.eLbhX59K = str;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = num;
        this.oZ7qYn = viewHistoryDeeplink;
    }

    public final MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        try {
            String str = this.eLbhX59K;
            if (str == null) {
                return null;
            }
            return N1vNRFSd.aXYSYCVY(Double.valueOf(Double.parseDouble(str)), null, 2, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && Intrinsics.areEqual(this.oZ7qYn, gU39Hcg.oZ7qYn);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AAnYcst aAnYcst = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.dUI84;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + this.oZ7qYn.hashCode();
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final String oZ7qYn() {
        return this.oZ7qYn;
    }

    public final String osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ReminderSuggestionDetails(avatarData=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", amount=" + this.eLbhX59K + ", identifiers=" + this.zDWsfFRp + ", tag=" + this.ivfTYNl + ", lastPaidDateText=" + this.osx7Pl0E + ", recurrenceDay=" + this.dUI84 + ", viewHistoryDeeplink=" + this.oZ7qYn + ")";
    }

    public final AAnYcst zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ GU39Hcg(MY3jR mY3jR, String str, String str2, AAnYcst aAnYcst, String str3, String str4, Integer num, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new MY3jR(null, null, "", 3, null) : mY3jR, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : aAnYcst, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) == 0 ? num : null, (i10 & 128) != 0 ? "" : str5);
    }
}
