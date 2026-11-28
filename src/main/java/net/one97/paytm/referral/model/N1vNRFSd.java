package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class N1vNRFSd extends IJRPaytmDataModel {

    @SerializedName("colour")
    private String colour;

    @SerializedName("comsExpression")
    private HashMap<String, Object> comsExpression;

    @SerializedName("coms_string")
    private String coms_string;

    @SerializedName("filterLabel")
    private String filterLabel;

    @SerializedName(Item.KEY_TAG)
    private String tag;

    public String getColour() {
        return this.colour;
    }

    public HashMap<String, Object> getComsExpression() {
        return this.comsExpression;
    }

    public String getComs_string() {
        return this.coms_string;
    }

    public String getFilterLabel() {
        return this.filterLabel;
    }

    public String getTag() {
        return this.tag;
    }

    public void setColour(String str) {
        this.colour = str;
    }

    public void setComsExpression(HashMap<String, Object> map) {
        this.comsExpression = map;
    }

    public void setComs_string(String str) {
        this.coms_string = str;
    }

    public void setFilterLabel(String str) {
        this.filterLabel = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }
}
