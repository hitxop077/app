package I2;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.bean.jsonbean.U080F;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: I2.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ@\u0010\r\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"LI2/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "", "Lcom/paytm/android/chat/bean/jsonbean/U080F;", "userDTOMap", "", "ttlConfig", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "component2", "copy", "(Ljava/util/Map;Ljava/util/Map;)LI2/AAnYcst;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getUserDTOMap", "setUserDTOMap", "(Ljava/util/Map;)V", "getTtlConfig", "setTtlConfig", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserInfoByIdsData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ttlConfig")
    private Map<String, Long> ttlConfig;

    @SerializedName("userDTOMap")
    private Map<String, U080F> userDTOMap;

    public UserInfoByIdsData(Map<String, U080F> map, Map<String, Long> map2) {
        this.userDTOMap = map;
        this.ttlConfig = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserInfoByIdsData copy$default(UserInfoByIdsData userInfoByIdsData, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = userInfoByIdsData.userDTOMap;
        }
        if ((i10 & 2) != 0) {
            map2 = userInfoByIdsData.ttlConfig;
        }
        return userInfoByIdsData.copy(map, map2);
    }

    public final Map<String, U080F> component1() {
        return this.userDTOMap;
    }

    public final Map<String, Long> component2() {
        return this.ttlConfig;
    }

    public final UserInfoByIdsData copy(Map<String, U080F> userDTOMap, Map<String, Long> ttlConfig) {
        return new UserInfoByIdsData(userDTOMap, ttlConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfoByIdsData)) {
            return false;
        }
        UserInfoByIdsData userInfoByIdsData = (UserInfoByIdsData) other;
        return Intrinsics.areEqual(this.userDTOMap, userInfoByIdsData.userDTOMap) && Intrinsics.areEqual(this.ttlConfig, userInfoByIdsData.ttlConfig);
    }

    public final Map<String, Long> getTtlConfig() {
        return this.ttlConfig;
    }

    public final Map<String, U080F> getUserDTOMap() {
        return this.userDTOMap;
    }

    public int hashCode() {
        Map<String, U080F> map = this.userDTOMap;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Long> map2 = this.ttlConfig;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final void setTtlConfig(Map<String, Long> map) {
        this.ttlConfig = map;
    }

    public final void setUserDTOMap(Map<String, U080F> map) {
        this.userDTOMap = map;
    }

    public String toString() {
        return "UserInfoByIdsData(userDTOMap=" + this.userDTOMap + ", ttlConfig=" + this.ttlConfig + ")";
    }
}
