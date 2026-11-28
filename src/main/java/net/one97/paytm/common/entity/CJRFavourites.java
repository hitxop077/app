package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFavourites extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("TAG_PAY_TYPE_PREPAID")
    public final String TAG_PAY_TYPE_PREPAID = "prepaid";

    @SerializedName("code")
    private int mCode;

    @SerializedName("data")
    private ArrayList<CJRFrequentOrder> mFavoriteNumberList;

    @SerializedName("message")
    private String mMessage;

    public int getCode() {
        return this.mCode;
    }

    public ArrayList<CJRFrequentOrder> getFavoriteNumberList() {
        return this.mFavoriteNumberList;
    }

    public String getMessage() {
        return this.mMessage;
    }
}
