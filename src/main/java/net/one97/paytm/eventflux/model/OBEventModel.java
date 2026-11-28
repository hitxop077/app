package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/eventflux/model/OBEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "result", "featureType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getResult", "()Ljava/lang/String;", "getFeatureType", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OBEventModel extends GU39Hcg {

    @SerializedName("featureType")
    private final String featureType;

    @SerializedName("result")
    private final String result;

    public OBEventModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final String getFeatureType() {
        return this.featureType;
    }

    public final String getResult() {
        return this.result;
    }

    public /* synthetic */ OBEventModel(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public OBEventModel(String str, String str2) {
        this.result = str;
        this.featureType = str2;
    }
}
