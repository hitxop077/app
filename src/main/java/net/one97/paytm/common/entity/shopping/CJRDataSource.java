package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRDataSource implements IJRDataModel {

    @SerializedName(SFMiYa.CONTAINER_ID)
    private String mContainerID;

    @SerializedName("container_instance_id")
    private String mContainerInstanceID;

    @SerializedName("list_id")
    private String mListId;

    @SerializedName("type")
    private String mType;

    public String getmContainerID() {
        return this.mContainerID;
    }

    public String getmContainerInstanceID() {
        return this.mContainerInstanceID;
    }

    public String getmListId() {
        return this.mListId;
    }

    public String getmType() {
        return this.mType;
    }

    public void setmContainerID(String str) {
        this.mContainerID = str;
    }

    public void setmContainerInstanceID(String str) {
        this.mContainerInstanceID = str;
    }

    public void setmListId(String str) {
        this.mListId = str;
    }

    public void setmType(String str) {
        this.mType = str;
    }
}
