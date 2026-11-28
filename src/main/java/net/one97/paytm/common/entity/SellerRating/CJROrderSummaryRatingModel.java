package net.one97.paytm.common.entity.SellerRating;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryRatingModel implements IJRDataModel {

    @SerializedName("rating")
    private boolean mIsRated;

    @SerializedName("item_id")
    private long mItemId;

    @SerializedName(SFMiYa.SELLAR_S3)
    private float mProductDeliveryRating;

    @SerializedName(SFMiYa.SELLAR_S1)
    private float mProductDescRating;

    @SerializedName(SFMiYa.SELLAR_S2)
    private float mProductPackagingRating;

    public boolean getIsRated() {
        return this.mIsRated;
    }

    public long getItemId() {
        return this.mItemId;
    }

    public float getProductDeliveryRating() {
        return this.mProductDeliveryRating;
    }

    public float getProductDescRating() {
        return this.mProductDescRating;
    }

    public float getProductPackagingRating() {
        return this.mProductPackagingRating;
    }

    public void setIsRated(boolean z10) {
        this.mIsRated = z10;
    }

    public void setItemId(long j10) {
        this.mItemId = j10;
    }

    public void setProductDeliveryRating(float f10) {
        this.mProductDeliveryRating = f10;
    }

    public void setProductDescRating(float f10) {
        this.mProductDescRating = f10;
    }

    public void setProductPackagingRating(float f10) {
        this.mProductPackagingRating = f10;
    }
}
