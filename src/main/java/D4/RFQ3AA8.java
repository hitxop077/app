package D4;

import android.graphics.Bitmap;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;
    private final String avtarUrl;
    private final String cmID;
    private final String defaultBankAccRefId;
    private final Boolean isLinkBankAccount;
    private final Boolean isMpinSet;
    private final Boolean isRetry;
    private final Boolean isUpiUser;
    private final String primaryBankLogo;
    private final String primaryBankMaskedAccountNumber;
    private final String primaryBankName;
    private final String primaryVpa;
    private final String primaryVpaQrCodeImage;
    private final Bitmap qrCodeImage;
    private final boolean showAvatarTooltip;
    private final String userName;

    public RFQ3AA8() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 32767, null);
    }

    public final Boolean component1() {
        return this.isUpiUser;
    }

    public final Boolean component10() {
        return this.isRetry;
    }

    public final Bitmap component11() {
        return this.qrCodeImage;
    }

    public final String component12() {
        return this.userName;
    }

    public final String component13() {
        return this.avtarUrl;
    }

    public final String component14() {
        return this.defaultBankAccRefId;
    }

    public final boolean component15() {
        return this.showAvatarTooltip;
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

    public final RFQ3AA8 copy(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, Bitmap bitmap, String str7, String str8, String str9, boolean z10) {
        return new RFQ3AA8(bool, bool2, str, str2, str3, str4, str5, str6, bool3, bool4, bitmap, str7, str8, str9, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.isUpiUser, rfq3aa8.isUpiUser) && Intrinsics.areEqual(this.isLinkBankAccount, rfq3aa8.isLinkBankAccount) && Intrinsics.areEqual(this.primaryVpa, rfq3aa8.primaryVpa) && Intrinsics.areEqual(this.primaryBankName, rfq3aa8.primaryBankName) && Intrinsics.areEqual(this.primaryBankLogo, rfq3aa8.primaryBankLogo) && Intrinsics.areEqual(this.primaryVpaQrCodeImage, rfq3aa8.primaryVpaQrCodeImage) && Intrinsics.areEqual(this.primaryBankMaskedAccountNumber, rfq3aa8.primaryBankMaskedAccountNumber) && Intrinsics.areEqual(this.cmID, rfq3aa8.cmID) && Intrinsics.areEqual(this.isMpinSet, rfq3aa8.isMpinSet) && Intrinsics.areEqual(this.isRetry, rfq3aa8.isRetry) && Intrinsics.areEqual(this.qrCodeImage, rfq3aa8.qrCodeImage) && Intrinsics.areEqual(this.userName, rfq3aa8.userName) && Intrinsics.areEqual(this.avtarUrl, rfq3aa8.avtarUrl) && Intrinsics.areEqual(this.defaultBankAccRefId, rfq3aa8.defaultBankAccRefId) && this.showAvatarTooltip == rfq3aa8.showAvatarTooltip;
    }

    public final String getAvtarUrl() {
        return this.avtarUrl;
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

    public final Bitmap getQrCodeImage() {
        return this.qrCodeImage;
    }

    public final boolean getShowAvatarTooltip() {
        return this.showAvatarTooltip;
    }

    public final String getUserName() {
        return this.userName;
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
        Bitmap bitmap = this.qrCodeImage;
        int iHashCode11 = (iHashCode10 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str7 = this.userName;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.avtarUrl;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.defaultBankAccRefId;
        return ((iHashCode13 + (str9 != null ? str9.hashCode() : 0)) * 31) + Boolean.hashCode(this.showAvatarTooltip);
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

    public String toString() {
        return "PDProfileQRData(isUpiUser=" + this.isUpiUser + ", isLinkBankAccount=" + this.isLinkBankAccount + ", primaryVpa=" + this.primaryVpa + ", primaryBankName=" + this.primaryBankName + ", primaryBankLogo=" + this.primaryBankLogo + ", primaryVpaQrCodeImage=" + this.primaryVpaQrCodeImage + ", primaryBankMaskedAccountNumber=" + this.primaryBankMaskedAccountNumber + ", cmID=" + this.cmID + ", isMpinSet=" + this.isMpinSet + ", isRetry=" + this.isRetry + ", qrCodeImage=" + this.qrCodeImage + ", userName=" + this.userName + ", avtarUrl=" + this.avtarUrl + ", defaultBankAccRefId=" + this.defaultBankAccRefId + ", showAvatarTooltip=" + this.showAvatarTooltip + ")";
    }

    public RFQ3AA8(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, Bitmap bitmap, String str7, String str8, String str9, boolean z10) {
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
        this.qrCodeImage = bitmap;
        this.userName = str7;
        this.avtarUrl = str8;
        this.defaultBankAccRefId = str9;
        this.showAvatarTooltip = z10;
    }

    public /* synthetic */ RFQ3AA8(Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool3, Boolean bool4, Bitmap bitmap, String str7, String str8, String str9, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, (i10 & 4) != 0 ? "" : str, (i10 & 8) == 0 ? str2 : "", (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : bool3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bitmap, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str7, (i10 & 4096) != 0 ? null : str8, (i10 & 8192) == 0 ? str9 : null, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z10);
    }
}
