package net.one97.paytm.nativesdk.common.model.simplifiedUnified;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.applyOffer.OfferDetails;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003#$%B7\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R2\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers;", "", "items", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$Item;", "Lkotlin/collections/ArrayList;", "promoDetails", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;", "subventionDetails", "Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;", "<init>", "(Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;)V", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "getPromoDetails", "()Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;", "setPromoDetails", "(Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;)V", "getSubventionDetails", "()Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;", "setSubventionDetails", "(Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "Item", "PromoDetails", "SubventionDetails", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimplifiedUnifiedOffers {
    public static final int $stable = 8;

    @SerializedName("items")
    private ArrayList<Item> items;

    @SerializedName("promoDetails")
    private PromoDetails promoDetails;

    @SerializedName("subventionDetails")
    private SubventionDetails subventionDetails;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u00102\u001a\u00020\u0000J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003Jn\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020)2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R \u0010\t\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-¨\u0006B"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$Item;", "", "brandId", "", "categoryId", "id", "price", "", SFMiYa.FAV_PRODUCT_ID, SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "quantity", SDKConstants.KEY_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;)V", "getBrandId", "()Ljava/lang/String;", "setBrandId", "(Ljava/lang/String;)V", "getCategoryId", "setCategoryId", "getId", "setId", "getPrice", "()Ljava/lang/Double;", "setPrice", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getProductId", "setProductId", "getVerticalId", "()Ljava/lang/Object;", "setVerticalId", "(Ljava/lang/Object;)V", "getQuantity", "setQuantity", "getOfferDetails", "()Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;", "setOfferDetails", "(Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;)V", SDKConstants.KEY_AMOUNT_BASED_BANK_OFFER, "", "getAmountBasedBankOffer", "()Ljava/lang/Boolean;", "setAmountBasedBankOffer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", SDKConstants.KEY_AMOUNT_BASED_SUBVENTION_OFFER, "getAmountBasedSubvention", "setAmountBasedSubvention", "copyItem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;)Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$Item;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 8;

        @SerializedName(SDKConstants.KEY_AMOUNT_BASED_BANK_OFFER)
        private Boolean amountBasedBankOffer;

        @SerializedName(SDKConstants.KEY_AMOUNT_BASED_SUBVENTION_OFFER)
        private Boolean amountBasedSubvention;

        @SerializedName("brandId")
        private String brandId;

        @SerializedName("categoryId")
        private String categoryId;

        @SerializedName("id")
        private String id;

        @SerializedName(SDKConstants.KEY_OFFER_DETAILS)
        private OfferDetails offerDetails;

        @SerializedName("price")
        private Double price;

        @SerializedName(SFMiYa.FAV_PRODUCT_ID)
        private String productId;

        @SerializedName("quantity")
        private Object quantity;

        @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
        private Object verticalId;

        public Item(String str, String str2, String str3, Double d10, String str4, Object obj, Object obj2, OfferDetails offerDetails) {
            this.brandId = str;
            this.categoryId = str2;
            this.id = str3;
            this.price = d10;
            this.productId = str4;
            this.verticalId = obj;
            this.quantity = obj2;
            this.offerDetails = offerDetails;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, Double d10, String str4, Object obj, Object obj2, OfferDetails offerDetails, int i10, Object obj3) {
            if ((i10 & 1) != 0) {
                str = item.brandId;
            }
            if ((i10 & 2) != 0) {
                str2 = item.categoryId;
            }
            if ((i10 & 4) != 0) {
                str3 = item.id;
            }
            if ((i10 & 8) != 0) {
                d10 = item.price;
            }
            if ((i10 & 16) != 0) {
                str4 = item.productId;
            }
            if ((i10 & 32) != 0) {
                obj = item.verticalId;
            }
            if ((i10 & 64) != 0) {
                obj2 = item.quantity;
            }
            if ((i10 & 128) != 0) {
                offerDetails = item.offerDetails;
            }
            Object obj4 = obj2;
            OfferDetails offerDetails2 = offerDetails;
            String str5 = str4;
            Object obj5 = obj;
            return item.copy(str, str2, str3, d10, str5, obj5, obj4, offerDetails2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBrandId() {
            return this.brandId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Double getPrice() {
            return this.price;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Object getVerticalId() {
            return this.verticalId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Object getQuantity() {
            return this.quantity;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OfferDetails getOfferDetails() {
            return this.offerDetails;
        }

        public final Item copy(String brandId, String categoryId, String id2, Double price, String productId, Object verticalId, Object quantity, OfferDetails offerDetails) {
            return new Item(brandId, categoryId, id2, price, productId, verticalId, quantity, offerDetails);
        }

        public final Item copyItem() {
            return new Item(this.brandId, this.categoryId, this.id, this.price, this.productId, this.verticalId, this.quantity, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.brandId, item.brandId) && Intrinsics.areEqual(this.categoryId, item.categoryId) && Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual((Object) this.price, (Object) item.price) && Intrinsics.areEqual(this.productId, item.productId) && Intrinsics.areEqual(this.verticalId, item.verticalId) && Intrinsics.areEqual(this.quantity, item.quantity) && Intrinsics.areEqual(this.offerDetails, item.offerDetails);
        }

        public final Boolean getAmountBasedBankOffer() {
            return this.amountBasedBankOffer;
        }

        public final Boolean getAmountBasedSubvention() {
            return this.amountBasedSubvention;
        }

        public final String getBrandId() {
            return this.brandId;
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getId() {
            return this.id;
        }

        public final OfferDetails getOfferDetails() {
            return this.offerDetails;
        }

        public final Double getPrice() {
            return this.price;
        }

        public final String getProductId() {
            return this.productId;
        }

        public final Object getQuantity() {
            return this.quantity;
        }

        public final Object getVerticalId() {
            return this.verticalId;
        }

        public int hashCode() {
            String str = this.brandId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.categoryId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.id;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d10 = this.price;
            int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
            String str4 = this.productId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Object obj = this.verticalId;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.quantity;
            int iHashCode7 = (iHashCode6 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            OfferDetails offerDetails = this.offerDetails;
            return iHashCode7 + (offerDetails != null ? offerDetails.hashCode() : 0);
        }

        public final void setAmountBasedBankOffer(Boolean bool) {
            this.amountBasedBankOffer = bool;
        }

        public final void setAmountBasedSubvention(Boolean bool) {
            this.amountBasedSubvention = bool;
        }

        public final void setBrandId(String str) {
            this.brandId = str;
        }

        public final void setCategoryId(String str) {
            this.categoryId = str;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setOfferDetails(OfferDetails offerDetails) {
            this.offerDetails = offerDetails;
        }

        public final void setPrice(Double d10) {
            this.price = d10;
        }

        public final void setProductId(String str) {
            this.productId = str;
        }

        public final void setQuantity(Object obj) {
            this.quantity = obj;
        }

        public final void setVerticalId(Object obj) {
            this.verticalId = obj;
        }

        public String toString() {
            return "Item(brandId=" + this.brandId + ", categoryId=" + this.categoryId + ", id=" + this.id + ", price=" + this.price + ", productId=" + this.productId + ", verticalId=" + this.verticalId + ", quantity=" + this.quantity + ", offerDetails=" + this.offerDetails + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJV\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\bHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;", "", SDKConstants.KEY_AMOUNT_BASED_BANK_OFFER, "", "applyAvailablePromo", "promoCode", "validatePromo", SDKConstants.OFFER_ID, "", "promoAmount", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;)V", "getAmountBasedBankOffer", "()Ljava/lang/Boolean;", "setAmountBasedBankOffer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getApplyAvailablePromo", "setApplyAvailablePromo", "getPromoCode", "()Ljava/lang/Object;", "setPromoCode", "(Ljava/lang/Object;)V", "getValidatePromo", "setValidatePromo", "getOfferId", "()Ljava/lang/String;", "setOfferId", "(Ljava/lang/String;)V", "getPromoAmount", "()Ljava/lang/Double;", "setPromoAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;)Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$PromoDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PromoDetails {
        public static final int $stable = 8;

        @SerializedName(alternate = {"isAmountBasedBankOffer"}, value = SDKConstants.KEY_AMOUNT_BASED_BANK_OFFER)
        private Boolean amountBasedBankOffer;

        @SerializedName("applyAvailablePromo")
        private Boolean applyAvailablePromo;

        @SerializedName(SDKConstants.OFFER_ID)
        private String offerId;

        @SerializedName("promoAmount")
        private Double promoAmount;

        @SerializedName("promoCode")
        private Object promoCode;

        @SerializedName("validatePromo")
        private Boolean validatePromo;

        public PromoDetails(Boolean bool, Boolean bool2, Object obj, Boolean bool3, String str, Double d10) {
            this.amountBasedBankOffer = bool;
            this.applyAvailablePromo = bool2;
            this.promoCode = obj;
            this.validatePromo = bool3;
            this.offerId = str;
            this.promoAmount = d10;
        }

        public static /* synthetic */ PromoDetails copy$default(PromoDetails promoDetails, Boolean bool, Boolean bool2, Object obj, Boolean bool3, String str, Double d10, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                bool = promoDetails.amountBasedBankOffer;
            }
            if ((i10 & 2) != 0) {
                bool2 = promoDetails.applyAvailablePromo;
            }
            if ((i10 & 4) != 0) {
                obj = promoDetails.promoCode;
            }
            if ((i10 & 8) != 0) {
                bool3 = promoDetails.validatePromo;
            }
            if ((i10 & 16) != 0) {
                str = promoDetails.offerId;
            }
            if ((i10 & 32) != 0) {
                d10 = promoDetails.promoAmount;
            }
            String str2 = str;
            Double d11 = d10;
            return promoDetails.copy(bool, bool2, obj, bool3, str2, d11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getAmountBasedBankOffer() {
            return this.amountBasedBankOffer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getApplyAvailablePromo() {
            return this.applyAvailablePromo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Object getPromoCode() {
            return this.promoCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getValidatePromo() {
            return this.validatePromo;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Double getPromoAmount() {
            return this.promoAmount;
        }

        public final PromoDetails copy(Boolean amountBasedBankOffer, Boolean applyAvailablePromo, Object promoCode, Boolean validatePromo, String offerId, Double promoAmount) {
            return new PromoDetails(amountBasedBankOffer, applyAvailablePromo, promoCode, validatePromo, offerId, promoAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromoDetails)) {
                return false;
            }
            PromoDetails promoDetails = (PromoDetails) other;
            return Intrinsics.areEqual(this.amountBasedBankOffer, promoDetails.amountBasedBankOffer) && Intrinsics.areEqual(this.applyAvailablePromo, promoDetails.applyAvailablePromo) && Intrinsics.areEqual(this.promoCode, promoDetails.promoCode) && Intrinsics.areEqual(this.validatePromo, promoDetails.validatePromo) && Intrinsics.areEqual(this.offerId, promoDetails.offerId) && Intrinsics.areEqual((Object) this.promoAmount, (Object) promoDetails.promoAmount);
        }

        public final Boolean getAmountBasedBankOffer() {
            return this.amountBasedBankOffer;
        }

        public final Boolean getApplyAvailablePromo() {
            return this.applyAvailablePromo;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Double getPromoAmount() {
            return this.promoAmount;
        }

        public final Object getPromoCode() {
            return this.promoCode;
        }

        public final Boolean getValidatePromo() {
            return this.validatePromo;
        }

        public int hashCode() {
            Boolean bool = this.amountBasedBankOffer;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.applyAvailablePromo;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Object obj = this.promoCode;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            Boolean bool3 = this.validatePromo;
            int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str = this.offerId;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Double d10 = this.promoAmount;
            return iHashCode5 + (d10 != null ? d10.hashCode() : 0);
        }

        public final void setAmountBasedBankOffer(Boolean bool) {
            this.amountBasedBankOffer = bool;
        }

        public final void setApplyAvailablePromo(Boolean bool) {
            this.applyAvailablePromo = bool;
        }

        public final void setOfferId(String str) {
            this.offerId = str;
        }

        public final void setPromoAmount(Double d10) {
            this.promoAmount = d10;
        }

        public final void setPromoCode(Object obj) {
            this.promoCode = obj;
        }

        public final void setValidatePromo(Boolean bool) {
            this.validatePromo = bool;
        }

        public String toString() {
            return "PromoDetails(amountBasedBankOffer=" + this.amountBasedBankOffer + ", applyAvailablePromo=" + this.applyAvailablePromo + ", promoCode=" + this.promoCode + ", validatePromo=" + this.validatePromo + ", offerId=" + this.offerId + ", promoAmount=" + this.promoAmount + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;", "", SDKConstants.KEY_AMOUNT_BASED_SUBVENTION_OFFER, "", "custId", "", "selectPlanOnCashierPage", "subventionAmount", "", SDKConstants.OFFER_ID, "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;)V", "getAmountBasedSubvention", "()Ljava/lang/Boolean;", "setAmountBasedSubvention", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCustId", "()Ljava/lang/String;", "setCustId", "(Ljava/lang/String;)V", "getSelectPlanOnCashierPage", "setSelectPlanOnCashierPage", "getSubventionAmount", "()Ljava/lang/Double;", "setSubventionAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getOfferId", "setOfferId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/simplifiedUnified/SimplifiedUnifiedOffers$SubventionDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SubventionDetails {
        public static final int $stable = 8;

        @SerializedName(alternate = {"isAmountBasedSubvention"}, value = SDKConstants.KEY_AMOUNT_BASED_SUBVENTION_OFFER)
        private Boolean amountBasedSubvention;

        @SerializedName("custId")
        private String custId;

        @SerializedName(SDKConstants.OFFER_ID)
        private String offerId;

        @SerializedName("selectPlanOnCashierPage")
        private Boolean selectPlanOnCashierPage;

        @SerializedName("subventionAmount")
        private Double subventionAmount;

        public SubventionDetails(Boolean bool, String str, Boolean bool2, Double d10, String str2) {
            this.amountBasedSubvention = bool;
            this.custId = str;
            this.selectPlanOnCashierPage = bool2;
            this.subventionAmount = d10;
            this.offerId = str2;
        }

        public static /* synthetic */ SubventionDetails copy$default(SubventionDetails subventionDetails, Boolean bool, String str, Boolean bool2, Double d10, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = subventionDetails.amountBasedSubvention;
            }
            if ((i10 & 2) != 0) {
                str = subventionDetails.custId;
            }
            if ((i10 & 4) != 0) {
                bool2 = subventionDetails.selectPlanOnCashierPage;
            }
            if ((i10 & 8) != 0) {
                d10 = subventionDetails.subventionAmount;
            }
            if ((i10 & 16) != 0) {
                str2 = subventionDetails.offerId;
            }
            String str3 = str2;
            Boolean bool3 = bool2;
            return subventionDetails.copy(bool, str, bool3, d10, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getAmountBasedSubvention() {
            return this.amountBasedSubvention;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCustId() {
            return this.custId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getSelectPlanOnCashierPage() {
            return this.selectPlanOnCashierPage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Double getSubventionAmount() {
            return this.subventionAmount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        public final SubventionDetails copy(Boolean amountBasedSubvention, String custId, Boolean selectPlanOnCashierPage, Double subventionAmount, String offerId) {
            return new SubventionDetails(amountBasedSubvention, custId, selectPlanOnCashierPage, subventionAmount, offerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubventionDetails)) {
                return false;
            }
            SubventionDetails subventionDetails = (SubventionDetails) other;
            return Intrinsics.areEqual(this.amountBasedSubvention, subventionDetails.amountBasedSubvention) && Intrinsics.areEqual(this.custId, subventionDetails.custId) && Intrinsics.areEqual(this.selectPlanOnCashierPage, subventionDetails.selectPlanOnCashierPage) && Intrinsics.areEqual((Object) this.subventionAmount, (Object) subventionDetails.subventionAmount) && Intrinsics.areEqual(this.offerId, subventionDetails.offerId);
        }

        public final Boolean getAmountBasedSubvention() {
            return this.amountBasedSubvention;
        }

        public final String getCustId() {
            return this.custId;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public final Boolean getSelectPlanOnCashierPage() {
            return this.selectPlanOnCashierPage;
        }

        public final Double getSubventionAmount() {
            return this.subventionAmount;
        }

        public int hashCode() {
            Boolean bool = this.amountBasedSubvention;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.custId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool2 = this.selectPlanOnCashierPage;
            int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Double d10 = this.subventionAmount;
            int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
            String str2 = this.offerId;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setAmountBasedSubvention(Boolean bool) {
            this.amountBasedSubvention = bool;
        }

        public final void setCustId(String str) {
            this.custId = str;
        }

        public final void setOfferId(String str) {
            this.offerId = str;
        }

        public final void setSelectPlanOnCashierPage(Boolean bool) {
            this.selectPlanOnCashierPage = bool;
        }

        public final void setSubventionAmount(Double d10) {
            this.subventionAmount = d10;
        }

        public String toString() {
            return "SubventionDetails(amountBasedSubvention=" + this.amountBasedSubvention + ", custId=" + this.custId + ", selectPlanOnCashierPage=" + this.selectPlanOnCashierPage + ", subventionAmount=" + this.subventionAmount + ", offerId=" + this.offerId + ")";
        }
    }

    public SimplifiedUnifiedOffers(ArrayList<Item> arrayList, PromoDetails promoDetails, SubventionDetails subventionDetails) {
        this.items = arrayList;
        this.promoDetails = promoDetails;
        this.subventionDetails = subventionDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimplifiedUnifiedOffers copy$default(SimplifiedUnifiedOffers simplifiedUnifiedOffers, ArrayList arrayList, PromoDetails promoDetails, SubventionDetails subventionDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = simplifiedUnifiedOffers.items;
        }
        if ((i10 & 2) != 0) {
            promoDetails = simplifiedUnifiedOffers.promoDetails;
        }
        if ((i10 & 4) != 0) {
            subventionDetails = simplifiedUnifiedOffers.subventionDetails;
        }
        return simplifiedUnifiedOffers.copy(arrayList, promoDetails, subventionDetails);
    }

    public final ArrayList<Item> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PromoDetails getPromoDetails() {
        return this.promoDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SubventionDetails getSubventionDetails() {
        return this.subventionDetails;
    }

    public final SimplifiedUnifiedOffers copy(ArrayList<Item> items, PromoDetails promoDetails, SubventionDetails subventionDetails) {
        return new SimplifiedUnifiedOffers(items, promoDetails, subventionDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimplifiedUnifiedOffers)) {
            return false;
        }
        SimplifiedUnifiedOffers simplifiedUnifiedOffers = (SimplifiedUnifiedOffers) other;
        return Intrinsics.areEqual(this.items, simplifiedUnifiedOffers.items) && Intrinsics.areEqual(this.promoDetails, simplifiedUnifiedOffers.promoDetails) && Intrinsics.areEqual(this.subventionDetails, simplifiedUnifiedOffers.subventionDetails);
    }

    public final ArrayList<Item> getItems() {
        return this.items;
    }

    public final PromoDetails getPromoDetails() {
        return this.promoDetails;
    }

    public final SubventionDetails getSubventionDetails() {
        return this.subventionDetails;
    }

    public int hashCode() {
        ArrayList<Item> arrayList = this.items;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        PromoDetails promoDetails = this.promoDetails;
        int iHashCode2 = (iHashCode + (promoDetails == null ? 0 : promoDetails.hashCode())) * 31;
        SubventionDetails subventionDetails = this.subventionDetails;
        return iHashCode2 + (subventionDetails != null ? subventionDetails.hashCode() : 0);
    }

    public final void setItems(ArrayList<Item> arrayList) {
        this.items = arrayList;
    }

    public final void setPromoDetails(PromoDetails promoDetails) {
        this.promoDetails = promoDetails;
    }

    public final void setSubventionDetails(SubventionDetails subventionDetails) {
        this.subventionDetails = subventionDetails;
    }

    public String toString() {
        return "SimplifiedUnifiedOffers(items=" + this.items + ", promoDetails=" + this.promoDetails + ", subventionDetails=" + this.subventionDetails + ")";
    }
}
