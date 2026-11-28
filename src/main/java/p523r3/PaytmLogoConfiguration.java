package p523r3;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: r3.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000e¨\u0006,"}, d2 = {"Lr3/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lr3/LNd998w;", ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD, "toSelf", ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS, "easBottomsheet", "paymentRequest", "blockedUsers", "intentBottomsheet", "easBottomSheetTransparent", "<init>", "(Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;)V", "component1", "()Lr3/LNd998w;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;Lr3/LNd998w;)Lr3/RFQ3AA8;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lr3/LNd998w;", "getEbd", "getToSelf", "getEas", "getEasBottomsheet", "getPaymentRequest", "getBlockedUsers", "getIntentBottomsheet", "getEasBottomSheetTransparent", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmLogoConfiguration implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("blockedUsers")
    private final ScreenLogoConfig blockedUsers;

    @SerializedName(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS)
    private final ScreenLogoConfig eas;

    @SerializedName("easBottomSheetTransparent")
    private final ScreenLogoConfig easBottomSheetTransparent;

    @SerializedName("easBottomsheet")
    private final ScreenLogoConfig easBottomsheet;

    @SerializedName(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EBD)
    private final ScreenLogoConfig ebd;

    @SerializedName("intentBottomsheet")
    private final ScreenLogoConfig intentBottomsheet;

    @SerializedName("paymentRequest")
    private final ScreenLogoConfig paymentRequest;

    @SerializedName("toSelf")
    private final ScreenLogoConfig toSelf;

    public PaytmLogoConfiguration(ScreenLogoConfig screenLogoConfig, ScreenLogoConfig screenLogoConfig2, ScreenLogoConfig screenLogoConfig3, ScreenLogoConfig screenLogoConfig4, ScreenLogoConfig screenLogoConfig5, ScreenLogoConfig screenLogoConfig6, ScreenLogoConfig screenLogoConfig7, ScreenLogoConfig screenLogoConfig8) {
        this.ebd = screenLogoConfig;
        this.toSelf = screenLogoConfig2;
        this.eas = screenLogoConfig3;
        this.easBottomsheet = screenLogoConfig4;
        this.paymentRequest = screenLogoConfig5;
        this.blockedUsers = screenLogoConfig6;
        this.intentBottomsheet = screenLogoConfig7;
        this.easBottomSheetTransparent = screenLogoConfig8;
    }

    public static /* synthetic */ PaytmLogoConfiguration copy$default(PaytmLogoConfiguration paytmLogoConfiguration, ScreenLogoConfig screenLogoConfig, ScreenLogoConfig screenLogoConfig2, ScreenLogoConfig screenLogoConfig3, ScreenLogoConfig screenLogoConfig4, ScreenLogoConfig screenLogoConfig5, ScreenLogoConfig screenLogoConfig6, ScreenLogoConfig screenLogoConfig7, ScreenLogoConfig screenLogoConfig8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            screenLogoConfig = paytmLogoConfiguration.ebd;
        }
        if ((i10 & 2) != 0) {
            screenLogoConfig2 = paytmLogoConfiguration.toSelf;
        }
        if ((i10 & 4) != 0) {
            screenLogoConfig3 = paytmLogoConfiguration.eas;
        }
        if ((i10 & 8) != 0) {
            screenLogoConfig4 = paytmLogoConfiguration.easBottomsheet;
        }
        if ((i10 & 16) != 0) {
            screenLogoConfig5 = paytmLogoConfiguration.paymentRequest;
        }
        if ((i10 & 32) != 0) {
            screenLogoConfig6 = paytmLogoConfiguration.blockedUsers;
        }
        if ((i10 & 64) != 0) {
            screenLogoConfig7 = paytmLogoConfiguration.intentBottomsheet;
        }
        if ((i10 & 128) != 0) {
            screenLogoConfig8 = paytmLogoConfiguration.easBottomSheetTransparent;
        }
        ScreenLogoConfig screenLogoConfig9 = screenLogoConfig7;
        ScreenLogoConfig screenLogoConfig10 = screenLogoConfig8;
        ScreenLogoConfig screenLogoConfig11 = screenLogoConfig5;
        ScreenLogoConfig screenLogoConfig12 = screenLogoConfig6;
        return paytmLogoConfiguration.copy(screenLogoConfig, screenLogoConfig2, screenLogoConfig3, screenLogoConfig4, screenLogoConfig11, screenLogoConfig12, screenLogoConfig9, screenLogoConfig10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScreenLogoConfig getEbd() {
        return this.ebd;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScreenLogoConfig getToSelf() {
        return this.toSelf;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScreenLogoConfig getEas() {
        return this.eas;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ScreenLogoConfig getEasBottomsheet() {
        return this.easBottomsheet;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScreenLogoConfig getPaymentRequest() {
        return this.paymentRequest;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ScreenLogoConfig getBlockedUsers() {
        return this.blockedUsers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ScreenLogoConfig getIntentBottomsheet() {
        return this.intentBottomsheet;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ScreenLogoConfig getEasBottomSheetTransparent() {
        return this.easBottomSheetTransparent;
    }

    public final PaytmLogoConfiguration copy(ScreenLogoConfig ebd, ScreenLogoConfig toSelf, ScreenLogoConfig eas, ScreenLogoConfig easBottomsheet, ScreenLogoConfig paymentRequest, ScreenLogoConfig blockedUsers, ScreenLogoConfig intentBottomsheet, ScreenLogoConfig easBottomSheetTransparent) {
        return new PaytmLogoConfiguration(ebd, toSelf, eas, easBottomsheet, paymentRequest, blockedUsers, intentBottomsheet, easBottomSheetTransparent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmLogoConfiguration)) {
            return false;
        }
        PaytmLogoConfiguration paytmLogoConfiguration = (PaytmLogoConfiguration) other;
        return Intrinsics.areEqual(this.ebd, paytmLogoConfiguration.ebd) && Intrinsics.areEqual(this.toSelf, paytmLogoConfiguration.toSelf) && Intrinsics.areEqual(this.eas, paytmLogoConfiguration.eas) && Intrinsics.areEqual(this.easBottomsheet, paytmLogoConfiguration.easBottomsheet) && Intrinsics.areEqual(this.paymentRequest, paytmLogoConfiguration.paymentRequest) && Intrinsics.areEqual(this.blockedUsers, paytmLogoConfiguration.blockedUsers) && Intrinsics.areEqual(this.intentBottomsheet, paytmLogoConfiguration.intentBottomsheet) && Intrinsics.areEqual(this.easBottomSheetTransparent, paytmLogoConfiguration.easBottomSheetTransparent);
    }

    public final ScreenLogoConfig getBlockedUsers() {
        return this.blockedUsers;
    }

    public final ScreenLogoConfig getEas() {
        return this.eas;
    }

    public final ScreenLogoConfig getEasBottomSheetTransparent() {
        return this.easBottomSheetTransparent;
    }

    public final ScreenLogoConfig getEasBottomsheet() {
        return this.easBottomsheet;
    }

    public final ScreenLogoConfig getEbd() {
        return this.ebd;
    }

    public final ScreenLogoConfig getIntentBottomsheet() {
        return this.intentBottomsheet;
    }

    public final ScreenLogoConfig getPaymentRequest() {
        return this.paymentRequest;
    }

    public final ScreenLogoConfig getToSelf() {
        return this.toSelf;
    }

    public int hashCode() {
        ScreenLogoConfig screenLogoConfig = this.ebd;
        int iHashCode = (screenLogoConfig == null ? 0 : screenLogoConfig.hashCode()) * 31;
        ScreenLogoConfig screenLogoConfig2 = this.toSelf;
        int iHashCode2 = (iHashCode + (screenLogoConfig2 == null ? 0 : screenLogoConfig2.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig3 = this.eas;
        int iHashCode3 = (iHashCode2 + (screenLogoConfig3 == null ? 0 : screenLogoConfig3.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig4 = this.easBottomsheet;
        int iHashCode4 = (iHashCode3 + (screenLogoConfig4 == null ? 0 : screenLogoConfig4.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig5 = this.paymentRequest;
        int iHashCode5 = (iHashCode4 + (screenLogoConfig5 == null ? 0 : screenLogoConfig5.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig6 = this.blockedUsers;
        int iHashCode6 = (iHashCode5 + (screenLogoConfig6 == null ? 0 : screenLogoConfig6.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig7 = this.intentBottomsheet;
        int iHashCode7 = (iHashCode6 + (screenLogoConfig7 == null ? 0 : screenLogoConfig7.hashCode())) * 31;
        ScreenLogoConfig screenLogoConfig8 = this.easBottomSheetTransparent;
        return iHashCode7 + (screenLogoConfig8 != null ? screenLogoConfig8.hashCode() : 0);
    }

    public String toString() {
        return "PaytmLogoConfiguration(ebd=" + this.ebd + ", toSelf=" + this.toSelf + ", eas=" + this.eas + ", easBottomsheet=" + this.easBottomsheet + ", paymentRequest=" + this.paymentRequest + ", blockedUsers=" + this.blockedUsers + ", intentBottomsheet=" + this.intentBottomsheet + ", easBottomSheetTransparent=" + this.easBottomSheetTransparent + ")";
    }
}
