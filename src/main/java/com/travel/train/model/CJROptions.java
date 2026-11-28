package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R2\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/travel/train/model/CJROptions;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "chipText", "getChipText", "setChipText", "defaultSelected", "", "getDefaultSelected", "()Z", "setDefaultSelected", "(Z)V", "classArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getClassArray", "()Ljava/util/ArrayList;", "setClassArray", "(Ljava/util/ArrayList;)V", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJROptions extends IJRPaytmDataModel {

    @SerializedName("chip_text")
    private String chipText;

    @SerializedName("class_array")
    private ArrayList<String> classArray;

    @SerializedName("default_selected")
    private boolean defaultSelected;

    @SerializedName("id")
    private String id;

    public final String getChipText() {
        return this.chipText;
    }

    public final ArrayList<String> getClassArray() {
        return this.classArray;
    }

    public final boolean getDefaultSelected() {
        return this.defaultSelected;
    }

    public final String getId() {
        return this.id;
    }

    public final void setChipText(String str) {
        this.chipText = str;
    }

    public final void setClassArray(ArrayList<String> arrayList) {
        this.classArray = arrayList;
    }

    public final void setDefaultSelected(boolean z10) {
        this.defaultSelected = z10;
    }

    public final void setId(String str) {
        this.id = str;
    }
}
