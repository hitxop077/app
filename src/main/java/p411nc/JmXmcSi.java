package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JmXmcSi extends IJRPaytmDataModel {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3867id;

    @SerializedName(SFConstants.VIEW_TAG_STAGE)
    private String stage;

    public String getId() {
        return this.f3867id;
    }

    public String getStage() {
        return this.stage;
    }

    public void setId(String str) {
        this.f3867id = str;
    }

    public void setStage(String str) {
        this.stage = str;
    }
}
