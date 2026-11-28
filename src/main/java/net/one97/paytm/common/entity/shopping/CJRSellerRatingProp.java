package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSellerRatingProp extends CJRDataModelItem {

    @SerializedName("rating")
    private String mRating;

    @SerializedName("text")
    private String mText;

    public CJRSellerRatingProp(String str, String str2) {
        this.mRating = str;
        this.mText = str2;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getmRating() {
        return this.mRating;
    }

    public String getmText() {
        return this.mText;
    }
}
