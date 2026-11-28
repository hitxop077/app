package p340l2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AAnYcst implements IJRDataModel {

    @SerializedName("channelURL")
    @Expose
    private String channelURL;

    @SerializedName("splitData")
    @Expose
    private List<MY3jR> splitData;

    @SerializedName("splitName")
    @Expose
    private String splitName;

    @SerializedName(CJRQRScanResultModel.KEY_TOTAL_AMOUNT)
    @Expose
    private String totalAmount;

    public AAnYcst(String str, String str2, String str3, List<MY3jR> list) {
        this.channelURL = str;
        this.totalAmount = str2;
        this.splitName = str3;
        this.splitData = list;
    }

    public String getChannelURL() {
        return this.channelURL;
    }

    public List<MY3jR> getSplitData() {
        return this.splitData;
    }

    public String getSplitName() {
        return this.splitName;
    }

    public String getTotalAmount() {
        return this.totalAmount;
    }

    public void setChannelURL(String str) {
        this.channelURL = str;
    }

    public void setSplitData(List<MY3jR> list) {
        this.splitData = list;
    }

    public void setSplitName(String str) {
        this.splitName = str;
    }

    public void setTotalAmount(String str) {
        this.totalAmount = str;
    }

    public AAnYcst(String str, String str2, List<MY3jR> list) {
        this.channelURL = str;
        this.totalAmount = str2;
        this.splitData = list;
    }
}
