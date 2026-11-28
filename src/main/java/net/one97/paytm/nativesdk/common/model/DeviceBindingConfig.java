package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/DeviceBindingConfig;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "status", "", "rules", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PostpaidRules;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getStatus", "()Ljava/lang/String;", "getRules", "()Ljava/util/ArrayList;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceBindingConfig extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("rules")
    private final ArrayList<PostpaidRules> rules;

    @SerializedName("status")
    private final String status;

    public DeviceBindingConfig(String str, ArrayList<PostpaidRules> arrayList) {
        this.status = str;
        this.rules = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceBindingConfig copy$default(DeviceBindingConfig deviceBindingConfig, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceBindingConfig.status;
        }
        if ((i10 & 2) != 0) {
            arrayList = deviceBindingConfig.rules;
        }
        return deviceBindingConfig.copy(str, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final ArrayList<PostpaidRules> component2() {
        return this.rules;
    }

    public final DeviceBindingConfig copy(String status, ArrayList<PostpaidRules> rules) {
        return new DeviceBindingConfig(status, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceBindingConfig)) {
            return false;
        }
        DeviceBindingConfig deviceBindingConfig = (DeviceBindingConfig) other;
        return Intrinsics.areEqual(this.status, deviceBindingConfig.status) && Intrinsics.areEqual(this.rules, deviceBindingConfig.rules);
    }

    public final ArrayList<PostpaidRules> getRules() {
        return this.rules;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<PostpaidRules> arrayList = this.rules;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "DeviceBindingConfig(status=" + this.status + ", rules=" + this.rules + ")";
    }
}
