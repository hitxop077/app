package net.one97.paytm.common.entity.movies;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMovieLoyaltyTermsContent implements IJRDataModel {

    @SerializedName("headLine")
    private String headLine;

    @SerializedName("subPoints")
    private ArrayList<String> subPoints;

    public String getHeadLine() {
        return this.headLine;
    }

    public ArrayList<String> getSubpoints() {
        return this.subPoints;
    }
}
