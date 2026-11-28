package I3;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"LI3/Lx1jI;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "businessTagCustomType", "", "enableVNTick", "enableVNTickForMerchant", "filterVNCustomType", "mapperVerifiedTick", "mapperBusinessTag", "vpaVerifiedTick", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/util/List;", "getBusinessTagCustomType", "()Ljava/util/List;", "Ljava/lang/Boolean;", "getEnableVNTick", "()Ljava/lang/Boolean;", "getEnableVNTickForMerchant", "getFilterVNCustomType", "getMapperVerifiedTick", "getMapperBusinessTag", "getVpaVerifiedTick", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("businessTagCustomType")
    private final List<String> businessTagCustomType;

    @SerializedName("enableVNTick")
    private final Boolean enableVNTick;

    @SerializedName("enableVNTickForMerchant")
    private final Boolean enableVNTickForMerchant;

    @SerializedName("filterVNCustomType")
    private final List<String> filterVNCustomType;

    @SerializedName("mapperBusinessTag")
    private final Boolean mapperBusinessTag;

    @SerializedName("mapperVerifiedTick")
    private final Boolean mapperVerifiedTick;

    @SerializedName("vpaVerifiedTick")
    private final Boolean vpaVerifiedTick;

    public Lx1jI(List<String> list, Boolean bool, Boolean bool2, List<String> list2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.businessTagCustomType = list;
        this.enableVNTick = bool;
        this.enableVNTickForMerchant = bool2;
        this.filterVNCustomType = list2;
        this.mapperVerifiedTick = bool3;
        this.mapperBusinessTag = bool4;
        this.vpaVerifiedTick = bool5;
    }

    public final List<String> getBusinessTagCustomType() {
        return this.businessTagCustomType;
    }

    public final Boolean getEnableVNTick() {
        return this.enableVNTick;
    }

    public final Boolean getEnableVNTickForMerchant() {
        return this.enableVNTickForMerchant;
    }

    public final List<String> getFilterVNCustomType() {
        return this.filterVNCustomType;
    }

    public final Boolean getMapperBusinessTag() {
        return this.mapperBusinessTag;
    }

    public final Boolean getMapperVerifiedTick() {
        return this.mapperVerifiedTick;
    }

    public final Boolean getVpaVerifiedTick() {
        return this.vpaVerifiedTick;
    }
}
