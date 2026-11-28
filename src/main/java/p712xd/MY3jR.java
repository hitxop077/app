package p712xd;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("aid_data_source")
    public String aid_data_source;

    @SerializedName("allowed_bridges")
    private List<Object> allowedBridges;

    @SerializedName("app_id")
    private String appId;

    @SerializedName("name")
    private String appName;

    @SerializedName("app_type")
    private String appType;
    private boolean cacheHitStatus = false;

    @SerializedName("client_id")
    public String clientId;

    @SerializedName("domainControl")
    private H5DomainControlModel domainControl;

    @SerializedName("meta_info")
    private RFQ3AA8 metaInfo;

    @SerializedName("phoenix_status")
    private Boolean phoenixStatus;

    @SerializedName("vertical_name")
    private String verticalName;

    public List<Object> getAllowedBridges() {
        return this.allowedBridges;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getClientId() {
        return this.clientId;
    }

    public H5DomainControlModel getDomainControl() {
        return this.domainControl;
    }

    public RFQ3AA8 getMetaInfo() {
        return this.metaInfo;
    }

    public Boolean getPhoenixStatus() {
        return this.phoenixStatus;
    }

    public Boolean getServerCacheStatus() {
        return Boolean.valueOf(this.cacheHitStatus);
    }

    public String getVerticalName() {
        return this.verticalName;
    }

    public void setAllowedBridges(List<Object> list) {
        this.allowedBridges = list;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDomainControl(H5DomainControlModel h5DomainControlModel) {
        this.domainControl = h5DomainControlModel;
    }

    public void setMetaInfo(RFQ3AA8 rfq3aa8) {
        this.metaInfo = rfq3aa8;
    }

    public void setPhoenixStatus(Boolean bool) {
        this.phoenixStatus = bool;
    }

    public void setServerCacheStatus(Boolean bool) {
        this.cacheHitStatus = bool.booleanValue();
    }

    public String toString() {
        return "H5AppDataResponseModel{appId='" + this.appId + "', appName='" + this.appName + "', metaInfo=" + this.metaInfo + ", allowedBridges=" + this.allowedBridges + ", phoenixStatus=" + this.phoenixStatus + '}';
    }
}
