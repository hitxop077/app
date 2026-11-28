package p731y3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, d2 = {"Ly3/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ly3/MY3jR;", "data", "<init>", "(Ly3/MY3jR;)V", "Ly3/MY3jR;", "getData", "()Ly3/MY3jR;", "setData", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("data")
    private EMQXAuthData data;

    public AAnYcst() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final EMQXAuthData getData() {
        return this.data;
    }

    public final void setData(EMQXAuthData eMQXAuthData) {
        this.data = eMQXAuthData;
    }

    public /* synthetic */ AAnYcst(EMQXAuthData eMQXAuthData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : eMQXAuthData);
    }

    public AAnYcst(EMQXAuthData eMQXAuthData) {
        this.data = eMQXAuthData;
    }
}
