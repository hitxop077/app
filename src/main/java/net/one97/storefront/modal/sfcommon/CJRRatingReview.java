package net.one97.storefront.modal.sfcommon;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CJRRatingReview implements IRatingReviewModel {

    @SerializedName("avgRating")
    private Double avgRating;

    @SerializedName("entityIdentifier")
    private String entityIdentifier;

    @SerializedName(p497q7.SFMiYa.TAG_ENTITY_TYPE)
    private String entityType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private Integer f4092id;

    @SerializedName("levelToRateCount")
    private Map<Integer, Integer> levelToRateCount;

    @SerializedName("seourl")
    private String seourl;

    @SerializedName("totalRatings")
    private Integer totalRatings;

    @SerializedName("totalReview")
    private Integer totalReview;

    public Double getAvgRating() {
        return this.avgRating;
    }

    public String getEntityIdentifier() {
        return this.entityIdentifier;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public Integer getId() {
        return this.f4092id;
    }

    public Map<Integer, Integer> getLevelToRateCount() {
        return this.levelToRateCount;
    }

    public String getSeourl() {
        return this.seourl;
    }

    public Integer getTotalRatings() {
        return this.totalRatings;
    }

    public Integer getTotalReview() {
        return this.totalReview;
    }

    @Override // net.one97.storefront.modal.ratingreview.IRatingReviewModel
    public int getViewType() {
        return 100;
    }

    public void setAvgRating(Double d10) {
        this.avgRating = d10;
    }

    public void setEntityIdentifier(String str) {
        if (!TextUtils.isEmpty(this.entityIdentifier) || TextUtils.isEmpty(str)) {
            return;
        }
        this.entityIdentifier = str;
    }

    public void setEntityType(String str) {
        if (!TextUtils.isEmpty(this.entityType) || TextUtils.isEmpty(str)) {
            return;
        }
        this.entityType = str;
    }

    public void setId(Integer num) {
        this.f4092id = num;
    }

    public void setLevelToRateCount(Map<Integer, Integer> map) {
        this.levelToRateCount = map;
    }

    public void setSeourl(String str) {
        this.seourl = str;
    }

    public void setTotalRatings(Integer num) {
        this.totalRatings = num;
    }

    public void setTotalReview(Integer num) {
        this.totalReview = num;
    }
}
