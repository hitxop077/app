package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainFareDetail extends IJRPaytmDataModel implements Comparable<CJRTrainFareDetail> {

    @SerializedName(SFMiYa.EXTRA_DATA_BACKGROUND_COLOR_REQUIRED)
    private String backgroundColor;

    @SerializedName(Item.KEY_CTA_BORDER_COLOR)
    private String borderColor;

    @SerializedName("child")
    private List<CJRTrainFareDetail> childList;

    @SerializedName("displayName")
    private List<CJRTrainDisplayName> displayName;

    @SerializedName("image")
    private String imageUrl;

    @SerializedName("key")
    private int key;

    @SerializedName("type")
    private String type;

    @SerializedName("value")
    private List<CJRTrainValue> value;

    @SerializedName("visibility")
    private boolean visibility;

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public ArrayList<CJRTrainFareDetail> getChildList() {
        return (ArrayList) this.childList;
    }

    public List<CJRTrainDisplayName> getDisplayName() {
        return this.displayName;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getKey() {
        return this.key;
    }

    public String getType() {
        return this.type;
    }

    public List<CJRTrainValue> getValue() {
        return this.value;
    }

    public boolean getVisibility() {
        return this.visibility;
    }

    public void setChildList(List<CJRTrainFareDetail> list) {
        this.childList = list;
    }

    public void setDisplayName(List<CJRTrainDisplayName> list) {
        this.displayName = list;
    }

    public void setKey(int i10) {
        this.key = i10;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(List<CJRTrainValue> list) {
        this.value = list;
    }

    public void setVisibility(boolean z10) {
        this.visibility = z10;
    }

    @Override // java.lang.Comparable
    public int compareTo(CJRTrainFareDetail cJRTrainFareDetail) {
        return this.key - cJRTrainFareDetail.getKey();
    }
}
