package p289jd;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Ljd/LNd998w;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "flow", "Lcom/google/gson/JsonObject;", "queryParam", "data", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;)V", "eszJ2B0a", "Ljava/lang/String;", "getFlow", "()Ljava/lang/String;", "aXYSYCVY", "Lcom/google/gson/JsonObject;", "getQueryParam", "()Lcom/google/gson/JsonObject;", "eLbhX59K", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LNd998w extends GU39Hcg {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("queryParam")
    private final JsonObject queryParam;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("data")
    private final JsonObject data;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("flow")
    private final String flow;

    public LNd998w() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    public final String getFlow() {
        return this.flow;
    }

    public /* synthetic */ LNd998w(String str, JsonObject jsonObject, JsonObject jsonObject2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : jsonObject, (i10 & 4) != 0 ? null : jsonObject2);
    }

    public LNd998w(String str, JsonObject jsonObject, JsonObject jsonObject2) {
        this.flow = str;
        this.queryParam = jsonObject;
        this.data = jsonObject2;
    }
}
