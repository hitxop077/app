package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lpg/ZKBAd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "Ljava/util/ArrayList;", "Lpg/GMtmhHQ;", "Lkotlin/collections/ArrayList;", "tokens", "Ljava/util/ArrayList;", "getTokens", "()Ljava/util/ArrayList;", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("tokens")
    private final ArrayList<GMtmhHQ> tokens = new ArrayList<>();

    public final ArrayList<GMtmhHQ> getTokens() {
        return this.tokens;
    }
}
