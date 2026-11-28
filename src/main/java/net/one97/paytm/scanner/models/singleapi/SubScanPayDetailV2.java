package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/SubScanPayDetailV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "displayName", "", SFConstants.UPI_LITE_BALANCE, SFMiYa.KEY_CONTACT_IMAGEURL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "setDisplayName", "(Ljava/lang/String;)V", "getBalance", "setBalance", "getImageUrl", "setImageUrl", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubScanPayDetailV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private String balance;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String imageUrl;

    public SubScanPayDetailV2() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SubScanPayDetailV2 copy$default(SubScanPayDetailV2 subScanPayDetailV2, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = subScanPayDetailV2.displayName;
        }
        if ((i10 & 2) != 0) {
            str2 = subScanPayDetailV2.balance;
        }
        if ((i10 & 4) != 0) {
            str3 = subScanPayDetailV2.imageUrl;
        }
        return subScanPayDetailV2.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final SubScanPayDetailV2 copy(String displayName, String balance, String imageUrl) {
        return new SubScanPayDetailV2(displayName, balance, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubScanPayDetailV2)) {
            return false;
        }
        SubScanPayDetailV2 subScanPayDetailV2 = (SubScanPayDetailV2) other;
        return Intrinsics.areEqual(this.displayName, subScanPayDetailV2.displayName) && Intrinsics.areEqual(this.balance, subScanPayDetailV2.balance) && Intrinsics.areEqual(this.imageUrl, subScanPayDetailV2.imageUrl);
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        String str = this.displayName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.balance;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setBalance(String str) {
        this.balance = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public String toString() {
        return "SubScanPayDetailV2(displayName=" + this.displayName + ", balance=" + this.balance + ", imageUrl=" + this.imageUrl + ")";
    }

    public /* synthetic */ SubScanPayDetailV2(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public SubScanPayDetailV2(String str, String str2, String str3) {
        this.displayName = str;
        this.balance = str2;
        this.imageUrl = str3;
    }
}
