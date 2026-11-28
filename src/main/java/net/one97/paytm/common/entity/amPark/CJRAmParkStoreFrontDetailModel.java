package net.one97.paytm.common.entity.amPark;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAmParkStoreFrontDetailModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("items")
    private ArrayList<CJRAmParkStoreFrontItemDetailModel> mBannertems;

    @SerializedName("id")
    private int mId;

    @SerializedName("layout")
    private String mLayout;

    @SerializedName("name")
    private String mName;

    @SerializedName("priority")
    private int mPriority;

    @SerializedName("status")
    private int mStatus;

    public ArrayList<CJRAmParkStoreFrontItemDetailModel> getmBannertems() {
        return this.mBannertems;
    }

    public int getmId() {
        return this.mId;
    }

    public String getmLayout() {
        return this.mLayout;
    }

    public String getmName() {
        return this.mName;
    }

    public int getmPriority() {
        return this.mPriority;
    }

    public int getmStatus() {
        return this.mStatus;
    }

    public void setmBannertems(ArrayList<CJRAmParkStoreFrontItemDetailModel> arrayList) {
        this.mBannertems = arrayList;
    }

    public void setmId(int i10) {
        this.mId = i10;
    }

    public void setmLayout(String str) {
        this.mLayout = str;
    }

    public void setmName(String str) {
        this.mName = str;
    }

    public void setmPriority(int i10) {
        this.mPriority = i10;
    }

    public void setmStatus(int i10) {
        this.mStatus = i10;
    }
}
