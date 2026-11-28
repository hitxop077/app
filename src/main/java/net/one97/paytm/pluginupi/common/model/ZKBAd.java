package net.one97.paytm.pluginupi.common.model;

import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ZKBAd implements Serializable {
    public static final int $stable = 8;
    private String cmID;
    private String defaultBankAccRefId;
    private Boolean isLinkBankAccount;
    private Boolean isMpinSet;
    private Boolean isRetry;
    private Boolean isUpiUser;
    private String primaryBankLogo;
    private String primaryBankMaskedAccountNumber;
    private String primaryBankName;
    private String primaryVpa;
    private String primaryVpaQrCodeImage;

    public ZKBAd() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ ZKBAd copy$default(ZKBAd zKBAd, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = zKBAd.isUpiUser;
        }
        if ((i10 & 2) != 0) {
            bool2 = zKBAd.isLinkBankAccount;
        }
        if ((i10 & 4) != 0) {
            str = zKBAd.primaryVpa;
        }
        if ((i10 & 8) != 0) {
            str2 = zKBAd.primaryBankName;
        }
        if ((i10 & 16) != 0) {
            str3 = zKBAd.primaryBankLogo;
        }
        if ((i10 & 32) != 0) {
            str4 = zKBAd.primaryVpaQrCodeImage;
        }
        if ((i10 & 64) != 0) {
            str5 = zKBAd.primaryBankMaskedAccountNumber;
        }
        if ((i10 & 128) != 0) {
            str6 = zKBAd.cmID;
        }
        if ((i10 & 256) != 0) {
            bool3 = zKBAd.isMpinSet;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            bool4 = zKBAd.isRetry;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str7 = zKBAd.defaultBankAccRefId;
        }
        Boolean bool5 = bool4;
        String str8 = str7;
        String str9 = str6;
        Boolean bool6 = bool3;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        String str13 = str;
        return zKBAd.copy(bool, bool2, str13, str2, str12, str10, str11, str9, bool6, bool5, str8);
    }

    public final Boolean component1() {
        return this.isUpiUser;
    }

    public final Boolean component10() {
        return this.isRetry;
    }

    public final String component11() {
        return this.defaultBankAccRefId;
    }

    public final Boolean component2() {
        return this.isLinkBankAccount;
    }

    public final String component3() {
        return this.primaryVpa;
    }

    public final String component4() {
        return this.primaryBankName;
    }

    public final String component5() {
        return this.primaryBankLogo;
    }

    public final String component6() {
        return this.primaryVpaQrCodeImage;
    }

    public final String component7() {
        return this.primaryBankMaskedAccountNumber;
    }

    public final String component8() {
        return this.cmID;
    }

    public final Boolean component9() {
        return this.isMpinSet;
    }

    public final ZKBAd copy(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, String str7) {
        return new ZKBAd(bool, bool2, str, str2, str3, str4, str5, str6, bool3, bool4, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return Intrinsics.areEqual(this.isUpiUser, zKBAd.isUpiUser) && Intrinsics.areEqual(this.isLinkBankAccount, zKBAd.isLinkBankAccount) && Intrinsics.areEqual(this.primaryVpa, zKBAd.primaryVpa) && Intrinsics.areEqual(this.primaryBankName, zKBAd.primaryBankName) && Intrinsics.areEqual(this.primaryBankLogo, zKBAd.primaryBankLogo) && Intrinsics.areEqual(this.primaryVpaQrCodeImage, zKBAd.primaryVpaQrCodeImage) && Intrinsics.areEqual(this.primaryBankMaskedAccountNumber, zKBAd.primaryBankMaskedAccountNumber) && Intrinsics.areEqual(this.cmID, zKBAd.cmID) && Intrinsics.areEqual(this.isMpinSet, zKBAd.isMpinSet) && Intrinsics.areEqual(this.isRetry, zKBAd.isRetry) && Intrinsics.areEqual(this.defaultBankAccRefId, zKBAd.defaultBankAccRefId);
    }

    public final String getCmID() {
        return this.cmID;
    }

    public final String getDefaultBankAccRefId() {
        return this.defaultBankAccRefId;
    }

    public final String getPrimaryBankLogo() {
        return this.primaryBankLogo;
    }

    public final String getPrimaryBankMaskedAccountNumber() {
        return this.primaryBankMaskedAccountNumber;
    }

    public final String getPrimaryBankName() {
        return this.primaryBankName;
    }

    public final String getPrimaryVpa() {
        return this.primaryVpa;
    }

    public final String getPrimaryVpaQrCodeImage() {
        return this.primaryVpaQrCodeImage;
    }

    public int hashCode() {
        Boolean bool = this.isUpiUser;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isLinkBankAccount;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.primaryVpa;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.primaryBankName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryBankLogo;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryVpaQrCodeImage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.primaryBankMaskedAccountNumber;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cmID;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool3 = this.isMpinSet;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isRetry;
        int iHashCode10 = (iHashCode9 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str7 = this.defaultBankAccRefId;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final Boolean isLinkBankAccount() {
        return this.isLinkBankAccount;
    }

    public final Boolean isMpinSet() {
        return this.isMpinSet;
    }

    public final Boolean isRetry() {
        return this.isRetry;
    }

    public final Boolean isUpiUser() {
        return this.isUpiUser;
    }

    public final void setCmID(String str) {
        this.cmID = str;
    }

    public final void setDefaultBankAccRefId(String str) {
        this.defaultBankAccRefId = str;
    }

    public final void setLinkBankAccount(Boolean bool) {
        this.isLinkBankAccount = bool;
    }

    public final void setMpinSet(Boolean bool) {
        this.isMpinSet = bool;
    }

    public final void setPrimaryBankLogo(String str) {
        this.primaryBankLogo = str;
    }

    public final void setPrimaryBankMaskedAccountNumber(String str) {
        this.primaryBankMaskedAccountNumber = str;
    }

    public final void setPrimaryBankName(String str) {
        this.primaryBankName = str;
    }

    public final void setPrimaryVpa(String str) {
        this.primaryVpa = str;
    }

    public final void setPrimaryVpaQrCodeImage(String str) {
        this.primaryVpaQrCodeImage = str;
    }

    public final void setRetry(Boolean bool) {
        this.isRetry = bool;
    }

    public final void setUpiUser(Boolean bool) {
        this.isUpiUser = bool;
    }

    public String toString() {
        return "UpiProfileQRData(isUpiUser=" + this.isUpiUser + ", isLinkBankAccount=" + this.isLinkBankAccount + ", primaryVpa=" + this.primaryVpa + ", primaryBankName=" + this.primaryBankName + ", primaryBankLogo=" + this.primaryBankLogo + ", primaryVpaQrCodeImage=" + this.primaryVpaQrCodeImage + ", primaryBankMaskedAccountNumber=" + this.primaryBankMaskedAccountNumber + ", cmID=" + this.cmID + ", isMpinSet=" + this.isMpinSet + ", isRetry=" + this.isRetry + ", defaultBankAccRefId=" + this.defaultBankAccRefId + ")";
    }

    public ZKBAd(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, String str7) {
        this.isUpiUser = bool;
        this.isLinkBankAccount = bool2;
        this.primaryVpa = str;
        this.primaryBankName = str2;
        this.primaryBankLogo = str3;
        this.primaryVpaQrCodeImage = str4;
        this.primaryBankMaskedAccountNumber = str5;
        this.cmID = str6;
        this.isMpinSet = bool3;
        this.isRetry = bool4;
        this.defaultBankAccRefId = str7;
    }

    public /* synthetic */ ZKBAd(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : bool3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7);
    }
}
