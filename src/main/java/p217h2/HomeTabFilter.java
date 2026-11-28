package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.H8UuVVi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ8\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lh2/H8UuVVi;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "name", "nameKey", "", "customTypeList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lh2/H8UuVVi;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getNameKey", "Ljava/util/List;", "getCustomTypeList", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HomeTabFilter implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("custType")
    private final List<String> customTypeList;

    @SerializedName("name")
    private final String name;

    @SerializedName("name_key")
    private final String nameKey;

    public HomeTabFilter(String str, String str2, List<String> customTypeList) {
        Intrinsics.checkNotNullParameter(customTypeList, "customTypeList");
        this.name = str;
        this.nameKey = str2;
        this.customTypeList = customTypeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeTabFilter copy$default(HomeTabFilter homeTabFilter, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = homeTabFilter.name;
        }
        if ((i10 & 2) != 0) {
            str2 = homeTabFilter.nameKey;
        }
        if ((i10 & 4) != 0) {
            list = homeTabFilter.customTypeList;
        }
        return homeTabFilter.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameKey() {
        return this.nameKey;
    }

    public final List<String> component3() {
        return this.customTypeList;
    }

    public final HomeTabFilter copy(String name, String nameKey, List<String> customTypeList) {
        Intrinsics.checkNotNullParameter(customTypeList, "customTypeList");
        return new HomeTabFilter(name, nameKey, customTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeTabFilter)) {
            return false;
        }
        HomeTabFilter homeTabFilter = (HomeTabFilter) other;
        return Intrinsics.areEqual(this.name, homeTabFilter.name) && Intrinsics.areEqual(this.nameKey, homeTabFilter.nameKey) && Intrinsics.areEqual(this.customTypeList, homeTabFilter.customTypeList);
    }

    public final List<String> getCustomTypeList() {
        return this.customTypeList;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameKey() {
        return this.nameKey;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nameKey;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.customTypeList.hashCode();
    }

    public String toString() {
        return "HomeTabFilter(name=" + this.name + ", nameKey=" + this.nameKey + ", customTypeList=" + this.customTypeList + ")";
    }
}
