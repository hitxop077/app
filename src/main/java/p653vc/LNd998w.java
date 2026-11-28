package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b$\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u007f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0010\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lvc/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "offerName", "offerDeepLink", "displayName", "merchantName", "offerIconImage", "shortDescription", CJRQRScanResultModel.KEY_MERCHANT_TRANS_ID, "txnId", TxnTagBottomSheetV3.STREAM_SOURCE, "txnDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getOfferName", "()Ljava/lang/String;", "setOfferName", "(Ljava/lang/String;)V", "getOfferDeepLink", "setOfferDeepLink", "getDisplayName", "setDisplayName", "getMerchantName", "setMerchantName", "getOfferIconImage", "setOfferIconImage", "getShortDescription", "setShortDescription", "getMerchantTransId", "setMerchantTransId", "getTxnId", "setTxnId", "getStreamSource", "setStreamSource", "getTxnDate", "setTxnDate", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LNd998w extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("merchantName")
    private String merchantName;

    @SerializedName(CJRQRScanResultModel.KEY_MERCHANT_TRANS_ID)
    private String merchantTransId;

    @SerializedName("offerDeepLink")
    private String offerDeepLink;

    @SerializedName("offerIconImage")
    private String offerIconImage;

    @SerializedName("offerName")
    private String offerName;

    @SerializedName("shortDescription")
    private String shortDescription;

    @SerializedName(TxnTagBottomSheetV3.STREAM_SOURCE)
    private String streamSource;

    @SerializedName("txnDate")
    private String txnDate;

    @SerializedName("txnId")
    private String txnId;

    public LNd998w() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getMerchantTransId() {
        return this.merchantTransId;
    }

    public final String getOfferDeepLink() {
        return this.offerDeepLink;
    }

    public final String getOfferIconImage() {
        return this.offerIconImage;
    }

    public final String getOfferName() {
        return this.offerName;
    }

    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final String getStreamSource() {
        return this.streamSource;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setMerchantName(String str) {
        this.merchantName = str;
    }

    public final void setMerchantTransId(String str) {
        this.merchantTransId = str;
    }

    public final void setOfferDeepLink(String str) {
        this.offerDeepLink = str;
    }

    public final void setOfferIconImage(String str) {
        this.offerIconImage = str;
    }

    public final void setOfferName(String str) {
        this.offerName = str;
    }

    public final void setShortDescription(String str) {
        this.shortDescription = str;
    }

    public final void setStreamSource(String str) {
        this.streamSource = str;
    }

    public final void setTxnDate(String str) {
        this.txnDate = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10);
    }

    public LNd998w(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.offerName = str;
        this.offerDeepLink = str2;
        this.displayName = str3;
        this.merchantName = str4;
        this.offerIconImage = str5;
        this.shortDescription = str6;
        this.merchantTransId = str7;
        this.txnId = str8;
        this.streamSource = str9;
        this.txnDate = str10;
    }
}
