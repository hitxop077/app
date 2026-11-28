package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventsItemDetail implements IJRDataModel {

    @SerializedName("count")
    private int count;

    @SerializedName("label")
    private String label;

    @SerializedName("value")
    private double value;

    @SerializedName("valuePerItem")
    private double valuePerItem;

    public int getCount() {
        return this.count;
    }

    public String getLabel() {
        return this.label;
    }

    public double getValue() {
        return this.value;
    }

    public double getValuePerItem() {
        return this.valuePerItem;
    }
}
