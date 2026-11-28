package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R2\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/VocherCodeModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "res", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "Lkotlin/collections/ArrayList;", "getRes", "()Ljava/util/ArrayList;", "setRes", "(Ljava/util/ArrayList;)V", "msg", "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocherCodeModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("msg")
    private String msg;

    @SerializedName("res")
    private ArrayList<MyVoucherDetailsResData> res;

    public final String getMsg() {
        return this.msg;
    }

    public final ArrayList<MyVoucherDetailsResData> getRes() {
        return this.res;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setRes(ArrayList<MyVoucherDetailsResData> arrayList) {
        this.res = arrayList;
    }
}
