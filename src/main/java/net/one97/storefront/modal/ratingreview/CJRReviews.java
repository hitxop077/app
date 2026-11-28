package net.one97.storefront.modal.ratingreview;

import com.google.gson.annotations.SerializedName;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRReviews implements IRatingReviewModel {

    @SerializedName("entityIdentifier")
    private String entityIdentifier;

    @SerializedName(SFMiYa.TAG_ENTITY_TYPE)
    private String entityType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f4090id;
    private boolean isLastItem;

    @SerializedName("customerName")
    private String name;

    @SerializedName("rating")
    private int rating;

    @SerializedName("reviewDate")
    private String reviewDate;

    @SerializedName("reviewDTO")
    private CJRReviewDetail reviewDetail;

    public String getEntityIdentifier() {
        return this.entityIdentifier;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public String getId() {
        return this.f4090id;
    }

    public String getName() {
        return this.name;
    }

    public int getRating() {
        return this.rating;
    }

    public String getReviewDate() {
        return this.reviewDate;
    }

    public CJRReviewDetail getReviewDetail() {
        return this.reviewDetail;
    }

    @Override // net.one97.storefront.modal.ratingreview.IRatingReviewModel
    public int getViewType() {
        return 101;
    }

    public boolean isLastItem() {
        return this.isLastItem;
    }

    @Override // net.one97.storefront.modal.ratingreview.IRatingReviewModel
    public void setLastItem(boolean z10) {
        this.isLastItem = z10;
    }
}
