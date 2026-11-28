package net.one97.paytm.nativesdk.dataSource.models;

import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/models/CardRequestModel;", "Lnet/one97/paytm/nativesdk/dataSource/models/PaymentRequestModel;", "paymentMode", "", "paymentFlow", "newCardNumber", SFMiYa.AUTOMATIC_SAVED_CARD_ID, "cardCvv", "cardExpiry", SDKConstants.KEY_BANK_CODE, "channelCode", "authMode", "emiPlanId", "shouldSaveCard", "", "isSingleClickEnable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getPaymentMode", "()Ljava/lang/String;", "getNewCardNumber", "getSavedCardId", "getCardCvv", "getCardExpiry", "getBankCode", "getChannelCode", "getAuthMode", "getEmiPlanId", "getShouldSaveCard", "()Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardRequestModel extends PaymentRequestModel {
    public static final int $stable = 0;
    private final String authMode;
    private final String bankCode;
    private final String cardCvv;
    private final String cardExpiry;
    private final String channelCode;
    private final String emiPlanId;
    private final boolean isSingleClickEnable;
    private final String newCardNumber;
    private final String paymentMode;
    private final String savedCardId;
    private final boolean shouldSaveCard;

    public /* synthetic */ CardRequestModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z11);
    }

    public final String getAuthMode() {
        return this.authMode;
    }

    public final String getBankCode() {
        return this.bankCode;
    }

    public final String getCardCvv() {
        return this.cardCvv;
    }

    public final String getCardExpiry() {
        return this.cardExpiry;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getEmiPlanId() {
        return this.emiPlanId;
    }

    public final String getNewCardNumber() {
        return this.newCardNumber;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getSavedCardId() {
        return this.savedCardId;
    }

    public final boolean getShouldSaveCard() {
        return this.shouldSaveCard;
    }

    /* JADX INFO: renamed from: isSingleClickEnable, reason: from getter */
    public final boolean getIsSingleClickEnable() {
        return this.isSingleClickEnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardRequestModel(String paymentMode, String paymentFlow, String str, String str2, String cardCvv, String str3, String str4, String str5, String authMode, String str6, boolean z10, boolean z11) {
        super(paymentFlow);
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(cardCvv, "cardCvv");
        Intrinsics.checkNotNullParameter(authMode, "authMode");
        this.paymentMode = paymentMode;
        this.newCardNumber = str;
        this.savedCardId = str2;
        this.cardCvv = cardCvv;
        this.cardExpiry = str3;
        this.bankCode = str4;
        this.channelCode = str5;
        this.authMode = authMode;
        this.emiPlanId = str6;
        this.shouldSaveCard = z10;
        this.isSingleClickEnable = z11;
    }
}
