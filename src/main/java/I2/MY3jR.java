package I2;

import V2.Bv3FS;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LI2/MY3jR;", "LV2/Bv3FS;", "LI2/AAnYcst;", "data", "<init>", "(LI2/AAnYcst;)V", "LI2/AAnYcst;", "getData", "()LI2/AAnYcst;", "setData", "", "statusCode", "I", "getStatusCode", "()I", "setStatusCode", "(I)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Bv3FS {
    public static final int $stable = 8;

    @SerializedName("data")
    private UserInfoByIdsData data;
    private int statusCode;

    public MY3jR() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final UserInfoByIdsData getData() {
        return this.data;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setData(UserInfoByIdsData userInfoByIdsData) {
        this.data = userInfoByIdsData;
    }

    public final void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public /* synthetic */ MY3jR(UserInfoByIdsData userInfoByIdsData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : userInfoByIdsData);
    }

    public MY3jR(UserInfoByIdsData userInfoByIdsData) {
        this.data = userInfoByIdsData;
    }
}
