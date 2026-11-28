package p712xd;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd implements IJRDataModel {

    @SerializedName(CJRConstants.APP)
    private String appDeepLink;

    @SerializedName("cst")
    private String cst;

    @SerializedName("faq")
    private String faq;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName(SFMiYa.OAUTH_LOGOUT)
    private String logout;

    public String getAppDeepLink() {
        return this.appDeepLink;
    }

    public String getCst() {
        return this.cst;
    }

    public String getFaq() {
        return this.faq;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getLogout() {
        return this.logout;
    }

    public void setAppDeepLink(String str) {
        this.appDeepLink = str;
    }

    public void setCst(String str) {
        this.cst = str;
    }

    public void setFaq(String str) {
        this.faq = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setLogout(String str) {
        this.logout = str;
    }

    public String toString() {
        return "MiniAppUrlInfoModel{icon='" + this.icon + "', appDeepLink='" + this.appDeepLink + "', cst='" + this.cst + "', faq='" + this.faq + "', logout='" + this.logout + "'}";
    }
}
