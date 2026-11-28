package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lh2/IJQvNt;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "shimmerCount", "shimmerCTABasis", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getShimmerCount", "()Ljava/lang/Integer;", "getShimmerCTABasis", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IJQvNt implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("shimmerCTABasis")
    private final Integer shimmerCTABasis;

    @SerializedName("shimmerCount")
    private final Integer shimmerCount;

    public IJQvNt() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Integer getShimmerCTABasis() {
        return this.shimmerCTABasis;
    }

    public final Integer getShimmerCount() {
        return this.shimmerCount;
    }

    public IJQvNt(Integer num, Integer num2) {
        this.shimmerCount = num;
        this.shimmerCTABasis = num2;
    }

    public /* synthetic */ IJQvNt(Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2);
    }
}
