package p309k2;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lk2/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "Lk2/LNd998w;", "participants", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getParticipants", "()Ljava/util/List;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("participants")
    private final List<LNd998w> participants;

    /* JADX WARN: Multi-variable type inference failed */
    public RFQ3AA8(List<? extends LNd998w> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.participants = participants;
    }

    public final List<LNd998w> getParticipants() {
        return this.participants;
    }
}
