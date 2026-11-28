package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR;
import com.paytm.android.chat.utils.Jg4Z0Io9;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: h2.DrXCNOo9, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010 \u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J9\u0010\"\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\"\u0010!J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b)\u0010$J\u0012\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010'J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0082\u0001\u0010-\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00112\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00107\u001a\u0004\b8\u0010$R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b9\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\b;\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b<\u0010'R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b=\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b>\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b?\u0010'R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b@\u0010$R\u0017\u0010B\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lh2/DrXCNOo9;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "successCardCtaVisibilityCustomTypes", "validSplitPaymentCTACustomTypes", "", "successCardRolloutPercent", "shouldShowCtaOnLastSuccessCard", "failureCardCtaVisibilityCustomTypes", "failureCardRolloutPercent", "shouldShowCtaOnLastFailureCard", "Lh2/B7egvu;", "inlineCTAActions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "", "canUserSeeCtaOnSuccessCard", "(Ljava/lang/String;)Z", "canUserSeeCtaOnFailureCard", "channelCustomType", "isPayCtaEnabled", "shouldShowCtaOnSuccessCard", "(Ljava/lang/String;ZLjava/lang/String;)Z", "shouldShowCtaOnFailureCard", "(Ljava/lang/String;Ljava/lang/String;)Z", "messageCustomType", "Lcom/paytm/android/chat/view/PayButtonView$Type;", "ctaType", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "receiverUserState", "shouldShowCtaOnAllTransferCard", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/view/PayButtonView$Type;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)Z", "shouldShowCtaOnLastTransferCard", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lh2/DrXCNOo9;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSuccessCardCtaVisibilityCustomTypes", "getValidSplitPaymentCTACustomTypes", "Ljava/lang/Integer;", "getSuccessCardRolloutPercent", "getShouldShowCtaOnLastSuccessCard", "getFailureCardCtaVisibilityCustomTypes", "getFailureCardRolloutPercent", "getShouldShowCtaOnLastFailureCard", "getInlineCTAActions", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefs", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "getSharedPrefs", "()Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransferCardsConfiguration implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("failureCardVisibility")
    private final List<String> failureCardCtaVisibilityCustomTypes;

    @SerializedName("failureRollout")
    private final Integer failureCardRolloutPercent;

    @SerializedName("payment_inline_action_transferFail")
    private final List<TransferFailAction> inlineCTAActions;
    private final MY3jR sharedPrefs;

    @SerializedName("whereToShow_Failure")
    private final Integer shouldShowCtaOnLastFailureCard;

    @SerializedName("whereToShow_Success")
    private final Integer shouldShowCtaOnLastSuccessCard;

    @SerializedName("successCardVisibility")
    private final List<String> successCardCtaVisibilityCustomTypes;

    @SerializedName("successRollout")
    private final Integer successCardRolloutPercent;

    @SerializedName("validSplitPaymentCTA_CustomType")
    private final List<String> validSplitPaymentCTACustomTypes;

    public TransferCardsConfiguration() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    private final boolean canUserSeeCtaOnFailureCard(String customerId) {
        return Jg4Z0Io9.eszJ2B0a.eszJ2B0a(this.failureCardRolloutPercent, customerId);
    }

    public static /* synthetic */ boolean canUserSeeCtaOnFailureCard$default(TransferCardsConfiguration transferCardsConfiguration, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transferCardsConfiguration.sharedPrefs.eImdmIyv();
        }
        return transferCardsConfiguration.canUserSeeCtaOnFailureCard(str);
    }

    private final boolean canUserSeeCtaOnSuccessCard(String customerId) {
        return Jg4Z0Io9.eszJ2B0a.eszJ2B0a(this.successCardRolloutPercent, customerId);
    }

    public static /* synthetic */ boolean canUserSeeCtaOnSuccessCard$default(TransferCardsConfiguration transferCardsConfiguration, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transferCardsConfiguration.sharedPrefs.eImdmIyv();
        }
        return transferCardsConfiguration.canUserSeeCtaOnSuccessCard(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransferCardsConfiguration copy$default(TransferCardsConfiguration transferCardsConfiguration, List list, List list2, Integer num, Integer num2, List list3, Integer num3, Integer num4, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = transferCardsConfiguration.successCardCtaVisibilityCustomTypes;
        }
        if ((i10 & 2) != 0) {
            list2 = transferCardsConfiguration.validSplitPaymentCTACustomTypes;
        }
        if ((i10 & 4) != 0) {
            num = transferCardsConfiguration.successCardRolloutPercent;
        }
        if ((i10 & 8) != 0) {
            num2 = transferCardsConfiguration.shouldShowCtaOnLastSuccessCard;
        }
        if ((i10 & 16) != 0) {
            list3 = transferCardsConfiguration.failureCardCtaVisibilityCustomTypes;
        }
        if ((i10 & 32) != 0) {
            num3 = transferCardsConfiguration.failureCardRolloutPercent;
        }
        if ((i10 & 64) != 0) {
            num4 = transferCardsConfiguration.shouldShowCtaOnLastFailureCard;
        }
        if ((i10 & 128) != 0) {
            list4 = transferCardsConfiguration.inlineCTAActions;
        }
        Integer num5 = num4;
        List list5 = list4;
        List list6 = list3;
        Integer num6 = num3;
        return transferCardsConfiguration.copy(list, list2, num, num2, list6, num6, num5, list5);
    }

    private final boolean shouldShowCtaOnFailureCard(String channelCustomType, String customerId) {
        if (this.failureCardCtaVisibilityCustomTypes.contains(channelCustomType)) {
            return canUserSeeCtaOnFailureCard(customerId);
        }
        return false;
    }

    private final boolean shouldShowCtaOnSuccessCard(String channelCustomType, boolean isPayCtaEnabled, String customerId) {
        if (!this.successCardCtaVisibilityCustomTypes.contains(channelCustomType)) {
            return false;
        }
        if (this.validSplitPaymentCTACustomTypes.contains(channelCustomType) || isPayCtaEnabled) {
            return canUserSeeCtaOnSuccessCard(customerId);
        }
        return false;
    }

    public final List<String> component1() {
        return this.successCardCtaVisibilityCustomTypes;
    }

    public final List<String> component2() {
        return this.validSplitPaymentCTACustomTypes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSuccessCardRolloutPercent() {
        return this.successCardRolloutPercent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getShouldShowCtaOnLastSuccessCard() {
        return this.shouldShowCtaOnLastSuccessCard;
    }

    public final List<String> component5() {
        return this.failureCardCtaVisibilityCustomTypes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getFailureCardRolloutPercent() {
        return this.failureCardRolloutPercent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getShouldShowCtaOnLastFailureCard() {
        return this.shouldShowCtaOnLastFailureCard;
    }

    public final List<TransferFailAction> component8() {
        return this.inlineCTAActions;
    }

    public final TransferCardsConfiguration copy(List<String> successCardCtaVisibilityCustomTypes, List<String> validSplitPaymentCTACustomTypes, Integer successCardRolloutPercent, Integer shouldShowCtaOnLastSuccessCard, List<String> failureCardCtaVisibilityCustomTypes, Integer failureCardRolloutPercent, Integer shouldShowCtaOnLastFailureCard, List<TransferFailAction> inlineCTAActions) {
        Intrinsics.checkNotNullParameter(successCardCtaVisibilityCustomTypes, "successCardCtaVisibilityCustomTypes");
        Intrinsics.checkNotNullParameter(validSplitPaymentCTACustomTypes, "validSplitPaymentCTACustomTypes");
        Intrinsics.checkNotNullParameter(failureCardCtaVisibilityCustomTypes, "failureCardCtaVisibilityCustomTypes");
        return new TransferCardsConfiguration(successCardCtaVisibilityCustomTypes, validSplitPaymentCTACustomTypes, successCardRolloutPercent, shouldShowCtaOnLastSuccessCard, failureCardCtaVisibilityCustomTypes, failureCardRolloutPercent, shouldShowCtaOnLastFailureCard, inlineCTAActions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferCardsConfiguration)) {
            return false;
        }
        TransferCardsConfiguration transferCardsConfiguration = (TransferCardsConfiguration) other;
        return Intrinsics.areEqual(this.successCardCtaVisibilityCustomTypes, transferCardsConfiguration.successCardCtaVisibilityCustomTypes) && Intrinsics.areEqual(this.validSplitPaymentCTACustomTypes, transferCardsConfiguration.validSplitPaymentCTACustomTypes) && Intrinsics.areEqual(this.successCardRolloutPercent, transferCardsConfiguration.successCardRolloutPercent) && Intrinsics.areEqual(this.shouldShowCtaOnLastSuccessCard, transferCardsConfiguration.shouldShowCtaOnLastSuccessCard) && Intrinsics.areEqual(this.failureCardCtaVisibilityCustomTypes, transferCardsConfiguration.failureCardCtaVisibilityCustomTypes) && Intrinsics.areEqual(this.failureCardRolloutPercent, transferCardsConfiguration.failureCardRolloutPercent) && Intrinsics.areEqual(this.shouldShowCtaOnLastFailureCard, transferCardsConfiguration.shouldShowCtaOnLastFailureCard) && Intrinsics.areEqual(this.inlineCTAActions, transferCardsConfiguration.inlineCTAActions);
    }

    public final List<String> getFailureCardCtaVisibilityCustomTypes() {
        return this.failureCardCtaVisibilityCustomTypes;
    }

    public final Integer getFailureCardRolloutPercent() {
        return this.failureCardRolloutPercent;
    }

    public final List<TransferFailAction> getInlineCTAActions() {
        return this.inlineCTAActions;
    }

    public final MY3jR getSharedPrefs() {
        return this.sharedPrefs;
    }

    public final Integer getShouldShowCtaOnLastFailureCard() {
        return this.shouldShowCtaOnLastFailureCard;
    }

    public final Integer getShouldShowCtaOnLastSuccessCard() {
        return this.shouldShowCtaOnLastSuccessCard;
    }

    public final List<String> getSuccessCardCtaVisibilityCustomTypes() {
        return this.successCardCtaVisibilityCustomTypes;
    }

    public final Integer getSuccessCardRolloutPercent() {
        return this.successCardRolloutPercent;
    }

    public final List<String> getValidSplitPaymentCTACustomTypes() {
        return this.validSplitPaymentCTACustomTypes;
    }

    public int hashCode() {
        int iHashCode = ((this.successCardCtaVisibilityCustomTypes.hashCode() * 31) + this.validSplitPaymentCTACustomTypes.hashCode()) * 31;
        Integer num = this.successCardRolloutPercent;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.shouldShowCtaOnLastSuccessCard;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.failureCardCtaVisibilityCustomTypes.hashCode()) * 31;
        Integer num3 = this.failureCardRolloutPercent;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.shouldShowCtaOnLastFailureCard;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<TransferFailAction> list = this.inlineCTAActions;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final boolean shouldShowCtaOnAllTransferCard(String messageCustomType, String channelCustomType, PayButtonView.Type ctaType, String customerId, ReceiverUserState receiverUserState) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(channelCustomType, "channelCustomType");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        if (Intrinsics.areEqual(messageCustomType, "TRANSFER")) {
            return shouldShowCtaOnSuccessCard(channelCustomType, ctaType == PayButtonView.Type.PAY_BUTTON, customerId) && (num2 = this.shouldShowCtaOnLastSuccessCard) != null && num2.intValue() == 0;
        }
        return Intrinsics.areEqual(messageCustomType, "TRANSFER_FAIL") && receiverUserState != ReceiverUserState.DORMANT && shouldShowCtaOnFailureCard(channelCustomType, customerId) && (num = this.shouldShowCtaOnLastFailureCard) != null && num.intValue() == 0;
    }

    public final boolean shouldShowCtaOnLastTransferCard(String messageCustomType, String channelCustomType, PayButtonView.Type ctaType, String customerId, ReceiverUserState receiverUserState) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(channelCustomType, "channelCustomType");
        Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        if (Intrinsics.areEqual(messageCustomType, "TRANSFER")) {
            return shouldShowCtaOnSuccessCard(channelCustomType, ctaType == PayButtonView.Type.PAY_BUTTON, customerId) && (num2 = this.shouldShowCtaOnLastSuccessCard) != null && num2.intValue() == 1;
        }
        return Intrinsics.areEqual(messageCustomType, "TRANSFER_FAIL") && receiverUserState != ReceiverUserState.DORMANT && shouldShowCtaOnFailureCard(channelCustomType, customerId) && (num = this.shouldShowCtaOnLastFailureCard) != null && num.intValue() == 1;
    }

    public String toString() {
        return "TransferCardsConfiguration(successCardCtaVisibilityCustomTypes=" + this.successCardCtaVisibilityCustomTypes + ", validSplitPaymentCTACustomTypes=" + this.validSplitPaymentCTACustomTypes + ", successCardRolloutPercent=" + this.successCardRolloutPercent + ", shouldShowCtaOnLastSuccessCard=" + this.shouldShowCtaOnLastSuccessCard + ", failureCardCtaVisibilityCustomTypes=" + this.failureCardCtaVisibilityCustomTypes + ", failureCardRolloutPercent=" + this.failureCardRolloutPercent + ", shouldShowCtaOnLastFailureCard=" + this.shouldShowCtaOnLastFailureCard + ", inlineCTAActions=" + this.inlineCTAActions + ")";
    }

    public TransferCardsConfiguration(List<String> successCardCtaVisibilityCustomTypes, List<String> validSplitPaymentCTACustomTypes, Integer num, Integer num2, List<String> failureCardCtaVisibilityCustomTypes, Integer num3, Integer num4, List<TransferFailAction> list) {
        Intrinsics.checkNotNullParameter(successCardCtaVisibilityCustomTypes, "successCardCtaVisibilityCustomTypes");
        Intrinsics.checkNotNullParameter(validSplitPaymentCTACustomTypes, "validSplitPaymentCTACustomTypes");
        Intrinsics.checkNotNullParameter(failureCardCtaVisibilityCustomTypes, "failureCardCtaVisibilityCustomTypes");
        this.successCardCtaVisibilityCustomTypes = successCardCtaVisibilityCustomTypes;
        this.validSplitPaymentCTACustomTypes = validSplitPaymentCTACustomTypes;
        this.successCardRolloutPercent = num;
        this.shouldShowCtaOnLastSuccessCard = num2;
        this.failureCardCtaVisibilityCustomTypes = failureCardCtaVisibilityCustomTypes;
        this.failureCardRolloutPercent = num3;
        this.shouldShowCtaOnLastFailureCard = num4;
        this.inlineCTAActions = list;
        this.sharedPrefs = N2.MY3jR.eszJ2B0a().mK94T();
    }

    public /* synthetic */ TransferCardsConfiguration(List list, List list2, Integer num, Integer num2, List list3, Integer num3, Integer num4, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 4) != 0 ? -1 : num, (i10 & 8) != 0 ? -1 : num2, (i10 & 16) != 0 ? CollectionsKt.emptyList() : list3, (i10 & 32) != 0 ? -1 : num3, (i10 & 64) != 0 ? -1 : num4, (i10 & 128) != 0 ? CollectionsKt.listOf(new TransferFailAction("paytmmp://upi_landing", "Reset Pin", 2, CollectionsKt.listOf((Object[]) new String[]{"U30-ZM", "U30-Z6"}), 100, "You can reset your UPI PIN via Aadhar Number")) : list4);
    }
}
