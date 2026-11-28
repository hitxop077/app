package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "platformFee", "", "platformFeeLabel", "", "platformFeeInfo", "convenienceFeeLabel", "convenienceFeeInfo", "bankOfferLabel", "upiSubPayModeConvFee", "Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;)V", "getPlatformFee", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPlatformFeeLabel", "()Ljava/lang/String;", "getPlatformFeeInfo", "getConvenienceFeeLabel", "getConvenienceFeeInfo", "getBankOfferLabel", "getUpiSubPayModeConvFee", "()Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/UPISubPayModeConvFee;)Lnet/one97/paytm/nativesdk/common/model/VerticalFeeDisplayModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VerticalFeeDisplayModel extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("bankOfferLabel")
    private final String bankOfferLabel;

    @SerializedName("convenienceFeeInfo")
    private final String convenienceFeeInfo;

    @SerializedName("convenienceFeeLabel")
    private final String convenienceFeeLabel;

    @SerializedName("platformFee")
    private final Double platformFee;

    @SerializedName("platformFeeInfo")
    private final String platformFeeInfo;

    @SerializedName("platformFeeLabel")
    private final String platformFeeLabel;

    @SerializedName("convenienceUPISubModeLabel")
    private final UPISubPayModeConvFee upiSubPayModeConvFee;

    public /* synthetic */ VerticalFeeDisplayModel(Double d10, String str, String str2, String str3, String str4, String str5, UPISubPayModeConvFee uPISubPayModeConvFee, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, str, str2, str3, str4, str5, (i10 & 64) != 0 ? null : uPISubPayModeConvFee);
    }

    public static /* synthetic */ VerticalFeeDisplayModel copy$default(VerticalFeeDisplayModel verticalFeeDisplayModel, Double d10, String str, String str2, String str3, String str4, String str5, UPISubPayModeConvFee uPISubPayModeConvFee, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = verticalFeeDisplayModel.platformFee;
        }
        if ((i10 & 2) != 0) {
            str = verticalFeeDisplayModel.platformFeeLabel;
        }
        if ((i10 & 4) != 0) {
            str2 = verticalFeeDisplayModel.platformFeeInfo;
        }
        if ((i10 & 8) != 0) {
            str3 = verticalFeeDisplayModel.convenienceFeeLabel;
        }
        if ((i10 & 16) != 0) {
            str4 = verticalFeeDisplayModel.convenienceFeeInfo;
        }
        if ((i10 & 32) != 0) {
            str5 = verticalFeeDisplayModel.bankOfferLabel;
        }
        if ((i10 & 64) != 0) {
            uPISubPayModeConvFee = verticalFeeDisplayModel.upiSubPayModeConvFee;
        }
        String str6 = str5;
        UPISubPayModeConvFee uPISubPayModeConvFee2 = uPISubPayModeConvFee;
        String str7 = str4;
        String str8 = str2;
        return verticalFeeDisplayModel.copy(d10, str, str8, str3, str7, str6, uPISubPayModeConvFee2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getPlatformFee() {
        return this.platformFee;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlatformFeeInfo() {
        return this.platformFeeInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConvenienceFeeInfo() {
        return this.convenienceFeeInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBankOfferLabel() {
        return this.bankOfferLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UPISubPayModeConvFee getUpiSubPayModeConvFee() {
        return this.upiSubPayModeConvFee;
    }

    public final VerticalFeeDisplayModel copy(Double platformFee, String platformFeeLabel, String platformFeeInfo, String convenienceFeeLabel, String convenienceFeeInfo, String bankOfferLabel, UPISubPayModeConvFee upiSubPayModeConvFee) {
        return new VerticalFeeDisplayModel(platformFee, platformFeeLabel, platformFeeInfo, convenienceFeeLabel, convenienceFeeInfo, bankOfferLabel, upiSubPayModeConvFee);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeeDisplayModel)) {
            return false;
        }
        VerticalFeeDisplayModel verticalFeeDisplayModel = (VerticalFeeDisplayModel) other;
        return Intrinsics.areEqual((Object) this.platformFee, (Object) verticalFeeDisplayModel.platformFee) && Intrinsics.areEqual(this.platformFeeLabel, verticalFeeDisplayModel.platformFeeLabel) && Intrinsics.areEqual(this.platformFeeInfo, verticalFeeDisplayModel.platformFeeInfo) && Intrinsics.areEqual(this.convenienceFeeLabel, verticalFeeDisplayModel.convenienceFeeLabel) && Intrinsics.areEqual(this.convenienceFeeInfo, verticalFeeDisplayModel.convenienceFeeInfo) && Intrinsics.areEqual(this.bankOfferLabel, verticalFeeDisplayModel.bankOfferLabel) && Intrinsics.areEqual(this.upiSubPayModeConvFee, verticalFeeDisplayModel.upiSubPayModeConvFee);
    }

    public final String getBankOfferLabel() {
        return this.bankOfferLabel;
    }

    public final String getConvenienceFeeInfo() {
        return this.convenienceFeeInfo;
    }

    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    public final Double getPlatformFee() {
        return this.platformFee;
    }

    public final String getPlatformFeeInfo() {
        return this.platformFeeInfo;
    }

    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    public final UPISubPayModeConvFee getUpiSubPayModeConvFee() {
        return this.upiSubPayModeConvFee;
    }

    public int hashCode() {
        Double d10 = this.platformFee;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.platformFeeLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.platformFeeInfo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.convenienceFeeLabel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.convenienceFeeInfo;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bankOfferLabel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UPISubPayModeConvFee uPISubPayModeConvFee = this.upiSubPayModeConvFee;
        return iHashCode6 + (uPISubPayModeConvFee != null ? uPISubPayModeConvFee.hashCode() : 0);
    }

    public String toString() {
        return "VerticalFeeDisplayModel(platformFee=" + this.platformFee + ", platformFeeLabel=" + this.platformFeeLabel + ", platformFeeInfo=" + this.platformFeeInfo + ", convenienceFeeLabel=" + this.convenienceFeeLabel + ", convenienceFeeInfo=" + this.convenienceFeeInfo + ", bankOfferLabel=" + this.bankOfferLabel + ", upiSubPayModeConvFee=" + this.upiSubPayModeConvFee + ")";
    }

    public VerticalFeeDisplayModel(Double d10, String str, String str2, String str3, String str4, String str5, UPISubPayModeConvFee uPISubPayModeConvFee) {
        this.platformFee = d10;
        this.platformFeeLabel = str;
        this.platformFeeInfo = str2;
        this.convenienceFeeLabel = str3;
        this.convenienceFeeInfo = str4;
        this.bankOfferLabel = str5;
        this.upiSubPayModeConvFee = uPISubPayModeConvFee;
    }
}
