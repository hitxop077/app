package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class U080F extends IJRPaytmDataModel {

    @SerializedName("customError")
    private NetworkCustomError customError;

    @SerializedName("responseModel")
    private IJRPaytmDataModel responseModel;

    @SerializedName("status")
    private int status;

    public U080F(int i10, IJRPaytmDataModel iJRPaytmDataModel) {
        this.status = i10;
        this.responseModel = iJRPaytmDataModel;
    }

    public NetworkCustomError getCustomError() {
        return this.customError;
    }

    public int getStatus() {
        return this.status;
    }

    public U080F(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        this.status = i10;
        this.responseModel = iJRPaytmDataModel;
        this.customError = networkCustomError;
    }
}
