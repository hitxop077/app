package net.one97.paytm.common.entity.movies;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMovieLoyaltyTerms implements IJRDataModel {

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    @SerializedName("content")
    private ArrayList<CJRMovieLoyaltyTermsContent> mContent;

    public ArrayList<CJRMovieLoyaltyTermsContent> getContent() {
        return this.mContent;
    }

    public String getHeading() {
        return this.heading;
    }
}
