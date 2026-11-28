package C2;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public final TintedDrawable aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public GU39Hcg(String name, TintedDrawable tintedDrawable, String colorHex, String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        this.eszJ2B0a = name;
        this.aXYSYCVY = tintedDrawable;
        this.eLbhX59K = colorHex;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = z10;
    }

    public static /* synthetic */ GU39Hcg aXYSYCVY(GU39Hcg gU39Hcg, String str, TintedDrawable tintedDrawable, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gU39Hcg.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            tintedDrawable = gU39Hcg.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str2 = gU39Hcg.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str3 = gU39Hcg.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            str4 = gU39Hcg.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            str5 = gU39Hcg.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            str6 = gU39Hcg.dUI84;
        }
        if ((i10 & 128) != 0) {
            str7 = gU39Hcg.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            str8 = gU39Hcg.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z10 = gU39Hcg.zPJpxWz;
        }
        String str9 = str8;
        boolean z11 = z10;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        return gU39Hcg.eszJ2B0a(str, tintedDrawable, str2, str3, str12, str13, str10, str11, str9, z11);
    }

    public final String dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && Intrinsics.areEqual(this.oZ7qYn, gU39Hcg.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, gU39Hcg.rjljd6i) && this.zPJpxWz == gU39Hcg.zPJpxWz;
    }

    public final GU39Hcg eszJ2B0a(String name, TintedDrawable tintedDrawable, String colorHex, String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        return new GU39Hcg(name, tintedDrawable, colorHex, str, str2, str3, str4, str5, str6, z10);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        TintedDrawable tintedDrawable = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (tintedDrawable == null ? 0 : tintedDrawable.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        return ((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.zPJpxWz);
    }

    public final String ivfTYNl() {
        return this.rjljd6i;
    }

    public final String oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final TintedDrawable rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "UIReplyModel(name=" + this.eszJ2B0a + ", type=" + this.aXYSYCVY + ", colorHex=" + this.eLbhX59K + ", senderReplyText=" + this.zDWsfFRp + ", receiverReplyText=" + this.ivfTYNl + ", localContent=" + this.osx7Pl0E + ", content=" + this.dUI84 + ", messageId=" + this.oZ7qYn + ", displayPicture=" + this.rjljd6i + ", isForward=" + this.zPJpxWz + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }
}
