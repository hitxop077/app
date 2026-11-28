package p098d4;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String dUI84;
    public final MPCChatChannel eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final TintedDrawable oZ7qYn;
    public final String osx7Pl0E;
    public final boolean q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final boolean uTIfLNK0;
    public final boolean uYRSwDm;
    public final boolean yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public AAnYcst(String channelUrl, String customType, MPCChatChannel chatChannel, String str, String str2, String initials, String title, TintedDrawable tintedDrawable, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = customType;
        this.eLbhX59K = chatChannel;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = initials;
        this.dUI84 = title;
        this.oZ7qYn = tintedDrawable;
        this.rjljd6i = str3;
        this.zPJpxWz = str4;
        this.qLLw0g = str5;
        this.q1ORKN = z10;
        this.uTIfLNK0 = z11;
        this.uYRSwDm = z12;
        this.yxejkub = z13;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String dUI84() {
        return this.zPJpxWz;
    }

    public final MPCChatChannel eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && this.q1ORKN == aAnYcst.q1ORKN && this.uTIfLNK0 == aAnYcst.uTIfLNK0 && this.uYRSwDm == aAnYcst.uYRSwDm && this.yxejkub == aAnYcst.yxejkub;
    }

    public final boolean eszJ2B0a() {
        return this.yxejkub;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31;
        TintedDrawable tintedDrawable = this.oZ7qYn;
        int iHashCode4 = (iHashCode3 + (tintedDrawable == null ? 0 : tintedDrawable.hashCode())) * 31;
        String str3 = this.rjljd6i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zPJpxWz;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.qLLw0g;
        return ((((((((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31) + Boolean.hashCode(this.yxejkub);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final TintedDrawable oZ7qYn() {
        return this.oZ7qYn;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final boolean q1ORKN() {
        return this.q1ORKN;
    }

    public final boolean qLLw0g() {
        return this.uTIfLNK0;
    }

    public final String rjljd6i() {
        return this.qLLw0g;
    }

    public String toString() {
        return "RecentChannelItem(channelUrl=" + this.eszJ2B0a + ", customType=" + this.aXYSYCVY + ", chatChannel=" + this.eLbhX59K + ", refId=" + this.zDWsfFRp + ", logoUrl=" + this.ivfTYNl + ", initials=" + this.osx7Pl0E + ", title=" + this.dUI84 + ", prefixIcon=" + this.oZ7qYn + ", subtitle=" + this.rjljd6i + ", message=" + this.zPJpxWz + ", readableMessage=" + this.qLLw0g + ", showVerifiedTick=" + this.q1ORKN + ", showBusinessTag=" + this.uTIfLNK0 + ", isInwardTxn=" + this.uYRSwDm + ", canShowInwardTxnIcon=" + this.yxejkub + ")";
    }

    public final String uTIfLNK0() {
        return this.rjljd6i;
    }

    public final String uYRSwDm() {
        return this.dUI84;
    }

    public final boolean yxejkub() {
        return this.uYRSwDm;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final String zPJpxWz() {
        return this.zDWsfFRp;
    }
}
