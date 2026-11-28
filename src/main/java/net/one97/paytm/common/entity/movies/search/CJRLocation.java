package net.one97.paytm.common.entity.movies.search;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLocation implements IJRDataModel {

    @SerializedName("label")
    private String mLabel;

    @SerializedName("mLastSelectedValue")
    private String mLastSelectedValue;

    @SerializedName("searchKeys")
    private ArrayList<String> mSearchKey;

    @SerializedName("value")
    private String mValue;

    public String getLabel() {
        return this.mLabel;
    }

    public String getLastSelected() {
        return this.mLastSelectedValue;
    }

    public String getValue() {
        return this.mValue;
    }

    public ArrayList<String> getmSearchKey() {
        return this.mSearchKey;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setLastSelected(String str) {
        this.mLastSelectedValue = str;
    }

    public void setValue(String str) {
        this.mValue = str;
    }

    public void setmSearchKey(ArrayList<String> arrayList) {
        this.mSearchKey = arrayList;
    }
}
