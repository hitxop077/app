package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0005H\u0016R \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR<\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/OnboardingExperiments;", "", "<init>", "()V", "value", "", "expId", "getExpId", "()Ljava/lang/String;", "expName", "getExpName", "startKey", "getStartKey", "", "Lnet/one97/storefront/modal/sfcommon/OnBoardingAction;", "actions", "getActions", "()Ljava/util/Map;", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardingExperiments {
    public static final int $stable = 8;

    @SerializedName("actions")
    private Map<String, OnBoardingAction> actions;

    @SerializedName("exp_id")
    private String expId = "";

    @SerializedName("exp_name")
    private String expName = "";

    @SerializedName("start-key")
    private String startKey = "";

    public final Map<String, OnBoardingAction> getActions() {
        return this.actions;
    }

    public final String getExpId() {
        return this.expId;
    }

    public final String getExpName() {
        return this.expName;
    }

    public final String getStartKey() {
        return this.startKey;
    }

    public String toString() {
        return "OnboardingExperiments(expId='" + this.expId + "', expName='" + this.expName + "', startKey='" + this.startKey + "', actions=" + this.actions + ")";
    }
}
