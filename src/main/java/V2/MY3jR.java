package V2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiaryWithAccRefId;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LV2/MY3jR;", "LV2/Bv3FS;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;", "data", "<init>", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;", "getData", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends Bv3FS {
    public static final int $stable = 8;

    @SerializedName("data")
    private final ChatBankBeneficiaryWithAccRefId data;

    public MY3jR(ChatBankBeneficiaryWithAccRefId data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final ChatBankBeneficiaryWithAccRefId getData() {
        return this.data;
    }
}
