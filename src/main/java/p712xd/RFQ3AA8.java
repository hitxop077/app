package p712xd;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 implements IJRDataModel {

    @SerializedName("allow3PCookie")
    private Boolean allow3PCookie;

    @SerializedName("category_id")
    private String categoryId;

    @SerializedName("category_name")
    private String categoryName;

    @SerializedName("loader_type")
    private String loaderType;

    @SerializedName("lcl_btch_prt")
    private Boolean localBatchPriority;

    @SerializedName("sender_id")
    public List<String> senderId;

    @SerializedName("startup_params")
    private LNd998w startupParams;

    @SerializedName("subtitle")
    private String subtitle;

    @SerializedName("title")
    private String title;

    @SerializedName("url")
    private N1vNRFSd urlMetaInfo;

    public Boolean getAllow3PCookie() {
        return this.allow3PCookie;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getLoaderType() {
        return this.loaderType;
    }

    public Boolean getLocalBatchPriority() {
        return this.localBatchPriority;
    }

    public List<String> getSenderId() {
        return this.senderId;
    }

    public LNd998w getStartupParams() {
        return this.startupParams;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public N1vNRFSd getUrlMetaInfo() {
        return this.urlMetaInfo;
    }

    public void set3PCookie(Boolean bool) {
        this.allow3PCookie = bool;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setLoaderType(String str) {
        this.loaderType = str;
    }

    public void setLocalBatchPriority(Boolean bool) {
        this.localBatchPriority = bool;
    }

    public void setSenderId(List<String> list) {
        this.senderId = list;
    }

    public void setStartupParams(LNd998w lNd998w) {
        this.startupParams = lNd998w;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrlMetaInfo(N1vNRFSd n1vNRFSd) {
        this.urlMetaInfo = n1vNRFSd;
    }

    public String toString() {
        return "H5AppMetaInfoModel{title='" + this.title + "', subtitle='" + this.subtitle + "', urlMetaInfo=" + this.urlMetaInfo + ", categoryId='" + this.categoryId + "', startupParams=" + this.startupParams + ", categoryName='" + this.categoryName + "', sender_id=" + this.senderId + ", loaderType='" + this.loaderType + "', allow3PCookie='" + this.allow3PCookie + "', localBatchPriority='" + this.localBatchPriority + "'}";
    }
}
