package p778zm;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("ErrorMsg")
    private String errorMessage;

    @SerializedName("NUMBER_OF_RECORDS")
    private int numberOfRecords;

    @SerializedName("STATUS")
    private String status;

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public int getNumberOfRecords() {
        return this.numberOfRecords;
    }

    public String getStatus() {
        return this.status;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setNumberOfRecords(int i10) {
        this.numberOfRecords = i10;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
