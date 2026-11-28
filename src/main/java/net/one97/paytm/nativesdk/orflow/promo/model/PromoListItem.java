package net.one97.paytm.nativesdk.orflow.promo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0001_B¹\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u0018\u0010\u001cJ\b\u0010G\u001a\u00020\u0012H\u0016J\u0018\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u0012H\u0016J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0013\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010T\u001a\u00020\u0010HÆ\u0003J\t\u0010U\u001a\u00020\u0012HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J»\u0001\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010[\u001a\u00020\u00102\b\u0010\\\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010]\u001a\u00020\u0012HÖ\u0001J\t\u0010^\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u00105\"\u0004\b6\u00107R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001e\"\u0004\b=\u0010 R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010 R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010 R\u001c\u0010D\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010 ¨\u0006`"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem;", "Landroid/os/Parcelable;", "code", "", "redemptionType", "terms", "offerText", "validUpto", "offer", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Offer;", "gratifications", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Gratification;", "paymentFilters", "", "isFlashSale", "", "freebieListId", "", "freebieListUrl", "freebies", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Freebie;", "campaignType", "termsUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/orflow/promo/model/Offer;Ljava/util/List;Ljava/lang/Object;ZILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "source", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getRedemptionType", "setRedemptionType", "getTerms", "setTerms", "getOfferText", "setOfferText", "getValidUpto", "setValidUpto", "getOffer", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/Offer;", "setOffer", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/Offer;)V", "getGratifications", "()Ljava/util/List;", "setGratifications", "(Ljava/util/List;)V", "getPaymentFilters", "()Ljava/lang/Object;", "setPaymentFilters", "(Ljava/lang/Object;)V", "()Z", "setFlashSale", "(Z)V", "getFreebieListId", "()I", "setFreebieListId", "(I)V", "getFreebieListUrl", "setFreebieListUrl", "getFreebies", "setFreebies", "getCampaignType", "setCampaignType", "getTermsUrl", "setTermsUrl", "promoErrorMsg", "getPromoErrorMsg", "setPromoErrorMsg", "describeContents", "writeToParcel", "", "dest", "flags", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PromoListItem implements Parcelable {
    private String campaignType;
    private String code;
    private int freebieListId;
    private String freebieListUrl;
    private List<? extends Freebie> freebies;
    private List<Gratification> gratifications;
    private boolean isFlashSale;
    private Offer offer;
    private String offerText;
    private Object paymentFilters;
    private String promoErrorMsg;
    private String redemptionType;
    private String terms;
    private String termsUrl;
    private String validUpto;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final Parcelable.Creator<PromoListItem> CREATOR = new Parcelable.Creator<PromoListItem>() { // from class: net.one97.paytm.nativesdk.orflow.promo.model.PromoListItem$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public PromoListItem createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new PromoListItem(source);
        }

        @Override // android.os.Parcelable.Creator
        public PromoListItem[] newArray(int size) {
            return new PromoListItem[size];
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J(\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\tj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001`\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem;", "jsonObject", "Lorg/json/JSONObject;", "createPromoArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "jsonArray", "Lorg/json/JSONArray;", "CREATOR", "Landroid/os/Parcelable$Creator;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoListItem create(JSONObject jsonObject) {
            if (jsonObject == null) {
                return null;
            }
            PromoListItem promoListItem = new PromoListItem(null, null, null, null, null, null, null, null, false, 0, null, null, null, null, 16383, null);
            promoListItem.setCode(jsonObject.optString("code"));
            promoListItem.setRedemptionType(jsonObject.optString("redemptionType"));
            promoListItem.setOffer(Offer.INSTANCE.create(jsonObject.optJSONObject("offer")));
            promoListItem.setGratifications(Gratification.INSTANCE.createGratificationArray(jsonObject.optJSONArray("gratifications")));
            promoListItem.setPaymentFilters(JsonUtils.INSTANCE.getObject(jsonObject, "paymentFilters"));
            promoListItem.setTerms(jsonObject.optString("terms"));
            promoListItem.setOfferText(jsonObject.optString("offerText"));
            promoListItem.setValidUpto(jsonObject.optString("valid_upto"));
            promoListItem.setFlashSale(jsonObject.optBoolean("isFlashCode"));
            promoListItem.setFreebieListId(jsonObject.optInt("freebieList"));
            promoListItem.setFreebieListUrl(jsonObject.optString("freebieListUrl"));
            promoListItem.setCampaignType(jsonObject.optString("campaignType"));
            promoListItem.setTermsUrl(jsonObject.optString("termsUrl"));
            return promoListItem;
        }

        public final ArrayList<PromoListItem> createPromoArray(JSONArray jsonArray) {
            if (jsonArray == null) {
                return null;
            }
            ArrayList<PromoListItem> arrayList = new ArrayList<>();
            int length = jsonArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(create(jsonArray.getJSONObject(i10)));
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public PromoListItem() {
        this(null, null, null, null, null, null, null, null, false, 0, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getFreebieListId() {
        return this.freebieListId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFreebieListUrl() {
        return this.freebieListUrl;
    }

    public final List<Freebie> component12() {
        return this.freebies;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCampaignType() {
        return this.campaignType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTermsUrl() {
        return this.termsUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRedemptionType() {
        return this.redemptionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValidUpto() {
        return this.validUpto;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Offer getOffer() {
        return this.offer;
    }

    public final List<Gratification> component7() {
        return this.gratifications;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Object getPaymentFilters() {
        return this.paymentFilters;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsFlashSale() {
        return this.isFlashSale;
    }

    public final PromoListItem copy(String code, String redemptionType, String terms, String offerText, String validUpto, Offer offer, List<Gratification> gratifications, Object paymentFilters, boolean isFlashSale, int freebieListId, String freebieListUrl, List<? extends Freebie> freebies, String campaignType, String termsUrl) {
        return new PromoListItem(code, redemptionType, terms, offerText, validUpto, offer, gratifications, paymentFilters, isFlashSale, freebieListId, freebieListUrl, freebies, campaignType, termsUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromoListItem)) {
            return false;
        }
        PromoListItem promoListItem = (PromoListItem) other;
        return Intrinsics.areEqual(this.code, promoListItem.code) && Intrinsics.areEqual(this.redemptionType, promoListItem.redemptionType) && Intrinsics.areEqual(this.terms, promoListItem.terms) && Intrinsics.areEqual(this.offerText, promoListItem.offerText) && Intrinsics.areEqual(this.validUpto, promoListItem.validUpto) && Intrinsics.areEqual(this.offer, promoListItem.offer) && Intrinsics.areEqual(this.gratifications, promoListItem.gratifications) && Intrinsics.areEqual(this.paymentFilters, promoListItem.paymentFilters) && this.isFlashSale == promoListItem.isFlashSale && this.freebieListId == promoListItem.freebieListId && Intrinsics.areEqual(this.freebieListUrl, promoListItem.freebieListUrl) && Intrinsics.areEqual(this.freebies, promoListItem.freebies) && Intrinsics.areEqual(this.campaignType, promoListItem.campaignType) && Intrinsics.areEqual(this.termsUrl, promoListItem.termsUrl);
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getFreebieListId() {
        return this.freebieListId;
    }

    public final String getFreebieListUrl() {
        return this.freebieListUrl;
    }

    public final List<Freebie> getFreebies() {
        return this.freebies;
    }

    public final List<Gratification> getGratifications() {
        return this.gratifications;
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final Object getPaymentFilters() {
        return this.paymentFilters;
    }

    public final String getPromoErrorMsg() {
        return this.promoErrorMsg;
    }

    public final String getRedemptionType() {
        return this.redemptionType;
    }

    public final String getTerms() {
        return this.terms;
    }

    public final String getTermsUrl() {
        return this.termsUrl;
    }

    public final String getValidUpto() {
        return this.validUpto;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.redemptionType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.terms;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.validUpto;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Offer offer = this.offer;
        int iHashCode6 = (iHashCode5 + (offer == null ? 0 : offer.hashCode())) * 31;
        List<Gratification> list = this.gratifications;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.paymentFilters;
        int iHashCode8 = (((((iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31) + Boolean.hashCode(this.isFlashSale)) * 31) + Integer.hashCode(this.freebieListId)) * 31;
        String str6 = this.freebieListUrl;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<? extends Freebie> list2 = this.freebies;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str7 = this.campaignType;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.termsUrl;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isFlashSale() {
        return this.isFlashSale;
    }

    public final void setCampaignType(String str) {
        this.campaignType = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setFlashSale(boolean z10) {
        this.isFlashSale = z10;
    }

    public final void setFreebieListId(int i10) {
        this.freebieListId = i10;
    }

    public final void setFreebieListUrl(String str) {
        this.freebieListUrl = str;
    }

    public final void setFreebies(List<? extends Freebie> list) {
        this.freebies = list;
    }

    public final void setGratifications(List<Gratification> list) {
        this.gratifications = list;
    }

    public final void setOffer(Offer offer) {
        this.offer = offer;
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setPaymentFilters(Object obj) {
        this.paymentFilters = obj;
    }

    public final void setPromoErrorMsg(String str) {
        this.promoErrorMsg = str;
    }

    public final void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public final void setTerms(String str) {
        this.terms = str;
    }

    public final void setTermsUrl(String str) {
        this.termsUrl = str;
    }

    public final void setValidUpto(String str) {
        this.validUpto = str;
    }

    public String toString() {
        return "PromoListItem(code=" + this.code + ", redemptionType=" + this.redemptionType + ", terms=" + this.terms + ", offerText=" + this.offerText + ", validUpto=" + this.validUpto + ", offer=" + this.offer + ", gratifications=" + this.gratifications + ", paymentFilters=" + this.paymentFilters + ", isFlashSale=" + this.isFlashSale + ", freebieListId=" + this.freebieListId + ", freebieListUrl=" + this.freebieListUrl + ", freebies=" + this.freebies + ", campaignType=" + this.campaignType + ", termsUrl=" + this.termsUrl + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.redemptionType);
        dest.writeString(this.terms);
        dest.writeString(this.offerText);
        dest.writeString(this.validUpto);
        dest.writeParcelable(this.offer, 0);
        dest.writeTypedList(this.gratifications);
        dest.writeValue(this.paymentFilters);
        dest.writeInt(this.isFlashSale ? 1 : 0);
        dest.writeInt(this.freebieListId);
        dest.writeString(this.freebieListUrl);
        dest.writeTypedList(this.freebies);
        dest.writeString(this.campaignType);
        dest.writeString(this.termsUrl);
    }

    public PromoListItem(String str, String str2, String str3, String str4, String str5, Offer offer, List<Gratification> list, Object obj, boolean z10, int i10, String str6, List<? extends Freebie> list2, String str7, String str8) {
        this.code = str;
        this.redemptionType = str2;
        this.terms = str3;
        this.offerText = str4;
        this.validUpto = str5;
        this.offer = offer;
        this.gratifications = list;
        this.paymentFilters = obj;
        this.isFlashSale = z10;
        this.freebieListId = i10;
        this.freebieListUrl = str6;
        this.freebies = list2;
        this.campaignType = str7;
        this.termsUrl = str8;
    }

    public /* synthetic */ PromoListItem(String str, String str2, String str3, String str4, String str5, Offer offer, List list, Object obj, boolean z10, int i10, String str6, List list2, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : offer, (i11 & 64) != 0 ? null : list, (i11 & 128) != 0 ? null : obj, (i11 & 256) != 0 ? false : z10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? -1 : i10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : list2, (i11 & 4096) != 0 ? null : str7, (i11 & 8192) != 0 ? null : str8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromoListItem(Parcel source) {
        this(source.readString(), source.readString(), source.readString(), source.readString(), source.readString(), (Offer) source.readParcelable(Offer.class.getClassLoader()), source.createTypedArrayList(Gratification.INSTANCE), source.readValue(Object.class.getClassLoader()), source.readInt() == 1, source.readInt(), source.readString(), source.createTypedArrayList(Freebie.CREATOR), source.readString(), source.readString());
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
