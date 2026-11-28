package net.one97.paytm.nativesdk.orflow.promo.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.HasLowSuccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0018\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0018\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J~\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\t\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001e\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R&\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;", "Ljava/io/Serializable;", "binDetail", "Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;", "authModes", "", "", "hasLowSuccessRate", "Lnet/one97/paytm/nativesdk/common/model/HasLowSuccess;", "isEmiAvailable", "", "subventionType", SDKConstants.ICON_URL, SDKConstants.FEE_RATE_PREPAID_CARD_CHECK, "supportedCardSubTypes", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;[Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/HasLowSuccess;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Ljava/lang/String;)V", "getBinDetail", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;", "setBinDetail", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;)V", "getAuthModes", "()[Ljava/lang/String;", "setAuthModes", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getHasLowSuccessRate", "()Lnet/one97/paytm/nativesdk/common/model/HasLowSuccess;", "setHasLowSuccessRate", "(Lnet/one97/paytm/nativesdk/common/model/HasLowSuccess;)V", "()Ljava/lang/Boolean;", "setEmiAvailable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSubventionType", "()Ljava/lang/String;", "setSubventionType", "(Ljava/lang/String;)V", "getIconUrl", "setIconUrl", "getPrepaidCard", "setPrepaidCard", "getSupportedCardSubTypes", "setSupportedCardSubTypes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/BinDetails;[Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/HasLowSuccess;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Ljava/lang/String;)Lnet/one97/paytm/nativesdk/orflow/promo/model/CardDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardDetails implements Serializable {
    public static final int $stable = 8;
    private String[] authModes;
    private BinDetails binDetail;
    private HasLowSuccess hasLowSuccessRate;
    private String iconUrl;
    private Boolean isEmiAvailable;
    private Boolean prepaidCard;
    private String subventionType;
    private String[] supportedCardSubTypes;

    public CardDetails() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CardDetails copy$default(CardDetails cardDetails, BinDetails binDetails, String[] strArr, HasLowSuccess hasLowSuccess, Boolean bool, String str, String str2, Boolean bool2, String[] strArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            binDetails = cardDetails.binDetail;
        }
        if ((i10 & 2) != 0) {
            strArr = cardDetails.authModes;
        }
        if ((i10 & 4) != 0) {
            hasLowSuccess = cardDetails.hasLowSuccessRate;
        }
        if ((i10 & 8) != 0) {
            bool = cardDetails.isEmiAvailable;
        }
        if ((i10 & 16) != 0) {
            str = cardDetails.subventionType;
        }
        if ((i10 & 32) != 0) {
            str2 = cardDetails.iconUrl;
        }
        if ((i10 & 64) != 0) {
            bool2 = cardDetails.prepaidCard;
        }
        if ((i10 & 128) != 0) {
            strArr2 = cardDetails.supportedCardSubTypes;
        }
        Boolean bool3 = bool2;
        String[] strArr3 = strArr2;
        String str3 = str;
        String str4 = str2;
        return cardDetails.copy(binDetails, strArr, hasLowSuccess, bool, str3, str4, bool3, strArr3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BinDetails getBinDetail() {
        return this.binDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getAuthModes() {
        return this.authModes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HasLowSuccess getHasLowSuccessRate() {
        return this.hasLowSuccessRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsEmiAvailable() {
        return this.isEmiAvailable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getPrepaidCard() {
        return this.prepaidCard;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String[] getSupportedCardSubTypes() {
        return this.supportedCardSubTypes;
    }

    public final CardDetails copy(BinDetails binDetail, String[] authModes, HasLowSuccess hasLowSuccessRate, Boolean isEmiAvailable, String subventionType, String iconUrl, Boolean prepaidCard, String[] supportedCardSubTypes) {
        return new CardDetails(binDetail, authModes, hasLowSuccessRate, isEmiAvailable, subventionType, iconUrl, prepaidCard, supportedCardSubTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetails)) {
            return false;
        }
        CardDetails cardDetails = (CardDetails) other;
        return Intrinsics.areEqual(this.binDetail, cardDetails.binDetail) && Intrinsics.areEqual(this.authModes, cardDetails.authModes) && Intrinsics.areEqual(this.hasLowSuccessRate, cardDetails.hasLowSuccessRate) && Intrinsics.areEqual(this.isEmiAvailable, cardDetails.isEmiAvailable) && Intrinsics.areEqual(this.subventionType, cardDetails.subventionType) && Intrinsics.areEqual(this.iconUrl, cardDetails.iconUrl) && Intrinsics.areEqual(this.prepaidCard, cardDetails.prepaidCard) && Intrinsics.areEqual(this.supportedCardSubTypes, cardDetails.supportedCardSubTypes);
    }

    public final String[] getAuthModes() {
        return this.authModes;
    }

    public final BinDetails getBinDetail() {
        return this.binDetail;
    }

    public final HasLowSuccess getHasLowSuccessRate() {
        return this.hasLowSuccessRate;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Boolean getPrepaidCard() {
        return this.prepaidCard;
    }

    public final String getSubventionType() {
        return this.subventionType;
    }

    public final String[] getSupportedCardSubTypes() {
        return this.supportedCardSubTypes;
    }

    public int hashCode() {
        BinDetails binDetails = this.binDetail;
        int iHashCode = (binDetails == null ? 0 : binDetails.hashCode()) * 31;
        String[] strArr = this.authModes;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        HasLowSuccess hasLowSuccess = this.hasLowSuccessRate;
        int iHashCode3 = (iHashCode2 + (hasLowSuccess == null ? 0 : hasLowSuccess.hashCode())) * 31;
        Boolean bool = this.isEmiAvailable;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.subventionType;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.prepaidCard;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String[] strArr2 = this.supportedCardSubTypes;
        return iHashCode7 + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final Boolean isEmiAvailable() {
        return this.isEmiAvailable;
    }

    public final void setAuthModes(String[] strArr) {
        this.authModes = strArr;
    }

    public final void setBinDetail(BinDetails binDetails) {
        this.binDetail = binDetails;
    }

    public final void setEmiAvailable(Boolean bool) {
        this.isEmiAvailable = bool;
    }

    public final void setHasLowSuccessRate(HasLowSuccess hasLowSuccess) {
        this.hasLowSuccessRate = hasLowSuccess;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setPrepaidCard(Boolean bool) {
        this.prepaidCard = bool;
    }

    public final void setSubventionType(String str) {
        this.subventionType = str;
    }

    public final void setSupportedCardSubTypes(String[] strArr) {
        this.supportedCardSubTypes = strArr;
    }

    public String toString() {
        return "CardDetails(binDetail=" + this.binDetail + ", authModes=" + Arrays.toString(this.authModes) + ", hasLowSuccessRate=" + this.hasLowSuccessRate + ", isEmiAvailable=" + this.isEmiAvailable + ", subventionType=" + this.subventionType + ", iconUrl=" + this.iconUrl + ", prepaidCard=" + this.prepaidCard + ", supportedCardSubTypes=" + Arrays.toString(this.supportedCardSubTypes) + ")";
    }

    public CardDetails(BinDetails binDetails, String[] strArr, HasLowSuccess hasLowSuccess, Boolean bool, String str, String str2, Boolean bool2, String[] strArr2) {
        this.binDetail = binDetails;
        this.authModes = strArr;
        this.hasLowSuccessRate = hasLowSuccess;
        this.isEmiAvailable = bool;
        this.subventionType = str;
        this.iconUrl = str2;
        this.prepaidCard = bool2;
        this.supportedCardSubTypes = strArr2;
    }

    public /* synthetic */ CardDetails(BinDetails binDetails, String[] strArr, HasLowSuccess hasLowSuccess, Boolean bool, String str, String str2, Boolean bool2, String[] strArr2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : binDetails, (i10 & 2) != 0 ? null : strArr, (i10 & 4) != 0 ? null : hasLowSuccess, (i10 & 8) != 0 ? Boolean.FALSE : bool, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? Boolean.FALSE : bool2, (i10 & 128) != 0 ? null : strArr2);
    }
}
