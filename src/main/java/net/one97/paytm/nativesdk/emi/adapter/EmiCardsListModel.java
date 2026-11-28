package net.one97.paytm.nativesdk.emi.adapter;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.CardDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiCardsListModel;", "", "cardId", "", "cardDetails", "Lnet/one97/paytm/nativesdk/common/model/CardDetails;", Constants.EVENTS_BANK_NAME, "issuingBank", "channelCode", "subventionType", "isNewCard", "", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/CardDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCardId", "()Ljava/lang/String;", "getCardDetails", "()Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "getBankName", "getIssuingBank", "getChannelCode", "getSubventionType", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiCardsListModel {
    public static final int $stable = 8;
    private final String bankName;
    private final CardDetails cardDetails;
    private final String cardId;
    private final String channelCode;
    private final boolean isNewCard;
    private final String issuingBank;
    private final String subventionType;

    public EmiCardsListModel(String cardId, CardDetails cardDetails, String bankName, String issuingBank, String channelCode, String subventionType, boolean z10) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(issuingBank, "issuingBank");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(subventionType, "subventionType");
        this.cardId = cardId;
        this.cardDetails = cardDetails;
        this.bankName = bankName;
        this.issuingBank = issuingBank;
        this.channelCode = channelCode;
        this.subventionType = subventionType;
        this.isNewCard = z10;
    }

    public static /* synthetic */ EmiCardsListModel copy$default(EmiCardsListModel emiCardsListModel, String str, CardDetails cardDetails, String str2, String str3, String str4, String str5, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emiCardsListModel.cardId;
        }
        if ((i10 & 2) != 0) {
            cardDetails = emiCardsListModel.cardDetails;
        }
        if ((i10 & 4) != 0) {
            str2 = emiCardsListModel.bankName;
        }
        if ((i10 & 8) != 0) {
            str3 = emiCardsListModel.issuingBank;
        }
        if ((i10 & 16) != 0) {
            str4 = emiCardsListModel.channelCode;
        }
        if ((i10 & 32) != 0) {
            str5 = emiCardsListModel.subventionType;
        }
        if ((i10 & 64) != 0) {
            z10 = emiCardsListModel.isNewCard;
        }
        String str6 = str5;
        boolean z11 = z10;
        String str7 = str4;
        String str8 = str2;
        return emiCardsListModel.copy(str, cardDetails, str8, str3, str7, str6, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIssuingBank() {
        return this.issuingBank;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsNewCard() {
        return this.isNewCard;
    }

    public final EmiCardsListModel copy(String cardId, CardDetails cardDetails, String bankName, String issuingBank, String channelCode, String subventionType, boolean isNewCard) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(issuingBank, "issuingBank");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(subventionType, "subventionType");
        return new EmiCardsListModel(cardId, cardDetails, bankName, issuingBank, channelCode, subventionType, isNewCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiCardsListModel)) {
            return false;
        }
        EmiCardsListModel emiCardsListModel = (EmiCardsListModel) other;
        return Intrinsics.areEqual(this.cardId, emiCardsListModel.cardId) && Intrinsics.areEqual(this.cardDetails, emiCardsListModel.cardDetails) && Intrinsics.areEqual(this.bankName, emiCardsListModel.bankName) && Intrinsics.areEqual(this.issuingBank, emiCardsListModel.issuingBank) && Intrinsics.areEqual(this.channelCode, emiCardsListModel.channelCode) && Intrinsics.areEqual(this.subventionType, emiCardsListModel.subventionType) && this.isNewCard == emiCardsListModel.isNewCard;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getIssuingBank() {
        return this.issuingBank;
    }

    public final String getSubventionType() {
        return this.subventionType;
    }

    public int hashCode() {
        return (((((((((((this.cardId.hashCode() * 31) + this.cardDetails.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.issuingBank.hashCode()) * 31) + this.channelCode.hashCode()) * 31) + this.subventionType.hashCode()) * 31) + Boolean.hashCode(this.isNewCard);
    }

    public final boolean isNewCard() {
        return this.isNewCard;
    }

    public String toString() {
        return "EmiCardsListModel(cardId=" + this.cardId + ", cardDetails=" + this.cardDetails + ", bankName=" + this.bankName + ", issuingBank=" + this.issuingBank + ", channelCode=" + this.channelCode + ", subventionType=" + this.subventionType + ", isNewCard=" + this.isNewCard + ")";
    }
}
