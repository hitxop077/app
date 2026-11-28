package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J`\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016¨\u0006+"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "", "type", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "primaryInfo", "", "secondaryInfo", "isDisabled", "", "errorMessage", "isLimitExhaust", "subText", "<init>", "(Ljava/lang/Integer;Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V", "getIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "getPrimaryInfo", "()Ljava/lang/String;", "setPrimaryInfo", "(Ljava/lang/String;)V", "getSecondaryInfo", "()Z", "getErrorMessage", "getSubText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GridPaymentOptionItem {
    public static final int $stable = 8;
    private final String errorMessage;
    private final Integer icon;
    private final boolean isDisabled;
    private final boolean isLimitExhaust;
    private String primaryInfo;
    private final String secondaryInfo;
    private final String subText;
    private final PaytmBaseView type;

    public GridPaymentOptionItem(Integer num, PaytmBaseView type, String primaryInfo, String secondaryInfo, boolean z10, String errorMessage, boolean z11, String subText) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
        Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(subText, "subText");
        this.icon = num;
        this.type = type;
        this.primaryInfo = primaryInfo;
        this.secondaryInfo = secondaryInfo;
        this.isDisabled = z10;
        this.errorMessage = errorMessage;
        this.isLimitExhaust = z11;
        this.subText = subText;
    }

    public static /* synthetic */ GridPaymentOptionItem copy$default(GridPaymentOptionItem gridPaymentOptionItem, Integer num, PaytmBaseView paytmBaseView, String str, String str2, boolean z10, String str3, boolean z11, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = gridPaymentOptionItem.icon;
        }
        if ((i10 & 2) != 0) {
            paytmBaseView = gridPaymentOptionItem.type;
        }
        if ((i10 & 4) != 0) {
            str = gridPaymentOptionItem.primaryInfo;
        }
        if ((i10 & 8) != 0) {
            str2 = gridPaymentOptionItem.secondaryInfo;
        }
        if ((i10 & 16) != 0) {
            z10 = gridPaymentOptionItem.isDisabled;
        }
        if ((i10 & 32) != 0) {
            str3 = gridPaymentOptionItem.errorMessage;
        }
        if ((i10 & 64) != 0) {
            z11 = gridPaymentOptionItem.isLimitExhaust;
        }
        if ((i10 & 128) != 0) {
            str4 = gridPaymentOptionItem.subText;
        }
        boolean z12 = z11;
        String str5 = str4;
        boolean z13 = z10;
        String str6 = str3;
        return gridPaymentOptionItem.copy(num, paytmBaseView, str, str2, z13, str6, z12, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaytmBaseView getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryInfo() {
        return this.primaryInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryInfo() {
        return this.secondaryInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsLimitExhaust() {
        return this.isLimitExhaust;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    public final GridPaymentOptionItem copy(Integer icon, PaytmBaseView type, String primaryInfo, String secondaryInfo, boolean isDisabled, String errorMessage, boolean isLimitExhaust, String subText) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
        Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(subText, "subText");
        return new GridPaymentOptionItem(icon, type, primaryInfo, secondaryInfo, isDisabled, errorMessage, isLimitExhaust, subText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridPaymentOptionItem)) {
            return false;
        }
        GridPaymentOptionItem gridPaymentOptionItem = (GridPaymentOptionItem) other;
        return Intrinsics.areEqual(this.icon, gridPaymentOptionItem.icon) && Intrinsics.areEqual(this.type, gridPaymentOptionItem.type) && Intrinsics.areEqual(this.primaryInfo, gridPaymentOptionItem.primaryInfo) && Intrinsics.areEqual(this.secondaryInfo, gridPaymentOptionItem.secondaryInfo) && this.isDisabled == gridPaymentOptionItem.isDisabled && Intrinsics.areEqual(this.errorMessage, gridPaymentOptionItem.errorMessage) && this.isLimitExhaust == gridPaymentOptionItem.isLimitExhaust && Intrinsics.areEqual(this.subText, gridPaymentOptionItem.subText);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final String getPrimaryInfo() {
        return this.primaryInfo;
    }

    public final String getSecondaryInfo() {
        return this.secondaryInfo;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final PaytmBaseView getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.icon;
        return ((((((((((((((num == null ? 0 : num.hashCode()) * 31) + this.type.hashCode()) * 31) + this.primaryInfo.hashCode()) * 31) + this.secondaryInfo.hashCode()) * 31) + Boolean.hashCode(this.isDisabled)) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.isLimitExhaust)) * 31) + this.subText.hashCode();
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public final boolean isLimitExhaust() {
        return this.isLimitExhaust;
    }

    public final void setPrimaryInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryInfo = str;
    }

    public String toString() {
        return "GridPaymentOptionItem(icon=" + this.icon + ", type=" + this.type + ", primaryInfo=" + this.primaryInfo + ", secondaryInfo=" + this.secondaryInfo + ", isDisabled=" + this.isDisabled + ", errorMessage=" + this.errorMessage + ", isLimitExhaust=" + this.isLimitExhaust + ", subText=" + this.subText + ")";
    }

    public /* synthetic */ GridPaymentOptionItem(Integer num, PaytmBaseView paytmBaseView, String str, String str2, boolean z10, String str3, boolean z11, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, paytmBaseView, str, str2, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? "" : str3, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? "" : str4);
    }
}
