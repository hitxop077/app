package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR6\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/referral/model/NUIvmoc;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/referral/model/GU39Hcg;", "Lkotlin/collections/ArrayList;", "errors", "Ljava/util/ArrayList;", "getErrors", "()Ljava/util/ArrayList;", "setErrors", "(Ljava/util/ArrayList;)V", "Lnet/one97/paytm/referral/model/O5Z56VT6;", "data", "Lnet/one97/paytm/referral/model/O5Z56VT6;", "getData", "()Lnet/one97/paytm/referral/model/O5Z56VT6;", "setData", "(Lnet/one97/paytm/referral/model/O5Z56VT6;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("data")
    private O5Z56VT6 data;

    @SerializedName("errors")
    private ArrayList<GU39Hcg> errors;

    @SerializedName("status")
    private String status;

    public final O5Z56VT6 getData() {
        return this.data;
    }

    public final ArrayList<GU39Hcg> getErrors() {
        return this.errors;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setData(O5Z56VT6 o5z56vt6) {
        this.data = o5z56vt6;
    }

    public final void setErrors(ArrayList<GU39Hcg> arrayList) {
        this.errors = arrayList;
    }

    public final void setStatus(String str) {
        this.status = str;
    }
}
