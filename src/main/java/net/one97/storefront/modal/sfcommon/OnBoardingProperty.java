package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R,\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR,\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/OnBoardingProperty;", "Ljava/io/Serializable;", "<init>", "()V", "userStates", "", "", "getUserStates", "()Ljava/util/Map;", "setUserStates", "(Ljava/util/Map;)V", "actionsUniverse", "Lnet/one97/storefront/modal/sfcommon/OnBoardingAid;", "getActionsUniverse", "setActionsUniverse", "experiments", "", "Lnet/one97/storefront/modal/sfcommon/OnboardingExperiments;", "getExperiments", "()Ljava/util/List;", "setExperiments", "(Ljava/util/List;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingProperty implements Serializable {
    public static final int $stable = 8;

    @SerializedName("actions_universe")
    private Map<String, OnBoardingAid> actionsUniverse;

    @SerializedName("experiments")
    private List<OnboardingExperiments> experiments;

    @SerializedName("user_states")
    private Map<String, String> userStates;

    public final Map<String, OnBoardingAid> getActionsUniverse() {
        return this.actionsUniverse;
    }

    public final List<OnboardingExperiments> getExperiments() {
        return this.experiments;
    }

    public final Map<String, String> getUserStates() {
        return this.userStates;
    }

    public final void setActionsUniverse(Map<String, OnBoardingAid> map) {
        this.actionsUniverse = map;
    }

    public final void setExperiments(List<OnboardingExperiments> list) {
        this.experiments = list;
    }

    public final void setUserStates(Map<String, String> map) {
        this.userStates = map;
    }
}
