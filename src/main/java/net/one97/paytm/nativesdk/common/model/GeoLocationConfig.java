package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/GeoLocationConfig;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "status", "", "rules", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PostpaidRules;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getStatus", "()Ljava/lang/String;", "getRules", "()Ljava/util/ArrayList;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeoLocationConfig extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("rules")
    private final ArrayList<PostpaidRules> rules;

    @SerializedName("status")
    private final String status;

    public GeoLocationConfig(String str, ArrayList<PostpaidRules> arrayList) {
        this.status = str;
        this.rules = arrayList;
    }

    public final ArrayList<PostpaidRules> getRules() {
        return this.rules;
    }

    public final String getStatus() {
        return this.status;
    }
}
