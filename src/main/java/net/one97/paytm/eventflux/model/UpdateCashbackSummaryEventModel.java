package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/eventflux/model/UpdateCashbackSummaryEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "data", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getData", "()Ljava/lang/String;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpdateCashbackSummaryEventModel extends GU39Hcg {

    @SerializedName("data")
    private final String data;

    public UpdateCashbackSummaryEventModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final String getData() {
        return this.data;
    }

    public UpdateCashbackSummaryEventModel(String str) {
        this.data = str;
    }

    public /* synthetic */ UpdateCashbackSummaryEventModel(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
