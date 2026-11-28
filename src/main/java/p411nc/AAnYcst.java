package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AAnYcst extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("errors")
    private ArrayList<SFMiYa> errors;

    @SerializedName("status")
    private int status;

    public static long getSerialVersionUID() {
        return 1L;
    }

    public ArrayList<SFMiYa> getErrors() {
        return this.errors;
    }

    public int getStatus() {
        return this.status;
    }

    public void setErrors(ArrayList<SFMiYa> arrayList) {
        this.errors = arrayList;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }
}
