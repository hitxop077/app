package p217h2;

import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk {
    public final String aXYSYCVY;
    public final Long dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final String q1ORKN;
    public final boolean qLLw0g;
    public final MPCMessagePreview rjljd6i;
    public final RFQ3AA8 zDWsfFRp;
    public final String zPJpxWz;

    public VI3TfJlk(String channelUrl, String title, String profilePic, RFQ3AA8 rfq3aa8, int i10, boolean z10, Long l10, String str, MPCMessagePreview mPCMessagePreview, String str2, boolean z11, String str3) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(profilePic, "profilePic");
        this.eszJ2B0a = channelUrl;
        this.aXYSYCVY = title;
        this.eLbhX59K = profilePic;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = i10;
        this.osx7Pl0E = z10;
        this.dUI84 = l10;
        this.oZ7qYn = str;
        this.rjljd6i = mPCMessagePreview;
        this.zPJpxWz = str2;
        this.qLLw0g = z11;
        this.q1ORKN = str3;
    }

    public static /* synthetic */ VI3TfJlk aXYSYCVY(VI3TfJlk vI3TfJlk, String str, String str2, String str3, RFQ3AA8 rfq3aa8, int i10, boolean z10, Long l10, String str4, MPCMessagePreview mPCMessagePreview, String str5, boolean z11, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vI3TfJlk.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            str2 = vI3TfJlk.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            str3 = vI3TfJlk.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            rfq3aa8 = vI3TfJlk.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            i10 = vI3TfJlk.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            z10 = vI3TfJlk.osx7Pl0E;
        }
        if ((i11 & 64) != 0) {
            l10 = vI3TfJlk.dUI84;
        }
        if ((i11 & 128) != 0) {
            str4 = vI3TfJlk.oZ7qYn;
        }
        if ((i11 & 256) != 0) {
            mPCMessagePreview = vI3TfJlk.rjljd6i;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str5 = vI3TfJlk.zPJpxWz;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z11 = vI3TfJlk.qLLw0g;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str6 = vI3TfJlk.q1ORKN;
        }
        boolean z12 = z11;
        String str7 = str6;
        MPCMessagePreview mPCMessagePreview2 = mPCMessagePreview;
        String str8 = str5;
        Long l11 = l10;
        String str9 = str4;
        int i12 = i10;
        boolean z13 = z10;
        return vI3TfJlk.eszJ2B0a(str, str2, str3, rfq3aa8, i12, z13, l11, str9, mPCMessagePreview2, str8, z12, str7);
    }

    public final String dUI84() {
        return this.zPJpxWz;
    }

    public final RFQ3AA8 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, vI3TfJlk.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && this.ivfTYNl == vI3TfJlk.ivfTYNl && this.osx7Pl0E == vI3TfJlk.osx7Pl0E && Intrinsics.areEqual(this.dUI84, vI3TfJlk.dUI84) && Intrinsics.areEqual(this.oZ7qYn, vI3TfJlk.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, vI3TfJlk.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, vI3TfJlk.zPJpxWz) && this.qLLw0g == vI3TfJlk.qLLw0g && Intrinsics.areEqual(this.q1ORKN, vI3TfJlk.q1ORKN);
    }

    public final VI3TfJlk eszJ2B0a(String channelUrl, String title, String profilePic, RFQ3AA8 rfq3aa8, int i10, boolean z10, Long l10, String str, MPCMessagePreview mPCMessagePreview, String str2, boolean z11, String str3) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(profilePic, "profilePic");
        return new VI3TfJlk(channelUrl, title, profilePic, rfq3aa8, i10, z10, l10, str, mPCMessagePreview, str2, z11, str3);
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        int iHashCode2 = (((((iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
        Long l10 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.oZ7qYn;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        MPCMessagePreview mPCMessagePreview = this.rjljd6i;
        int iHashCode5 = (iHashCode4 + (mPCMessagePreview == null ? 0 : mPCMessagePreview.hashCode())) * 31;
        String str2 = this.zPJpxWz;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.qLLw0g)) * 31;
        String str3 = this.q1ORKN;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.q1ORKN;
    }

    public final String oZ7qYn() {
        return this.eLbhX59K;
    }

    public final MPCMessagePreview osx7Pl0E() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final boolean zPJpxWz() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "ChatHomeChannel(channelUrl=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", profilePic=" + this.eLbhX59K + ", avatarColor=" + this.zDWsfFRp + ", unreadMessageCount=" + this.ivfTYNl + ", isPinned=" + this.osx7Pl0E + ", createdAt=" + this.dUI84 + ", channelPinnedDisplayDate=" + this.oZ7qYn + ", lastMessagePreview=" + this.rjljd6i + lLImZ.xOdPOGOEInnSyx + this.zPJpxWz + ", isPushEnabled=" + this.qLLw0g + ", identifierLine=" + this.q1ORKN + ")";
    }
}
