package p254i8;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H8UuVVi extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("jsonData")
    public String f3827a;

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public final PBNetworkDataModel parseResponse(String str, Gson gson) {
        this.f3827a = str;
        return this;
    }
}
