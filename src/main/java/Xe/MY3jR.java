package Xe;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;
    private String flowName;
    private String screenName;
    private String verticalName;

    public MY3jR(String str, String str2, String str3) {
        this.flowName = str;
        this.screenName = str2;
        this.verticalName = str3;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.flowName;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.screenName;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.verticalName;
        }
        return mY3jR.copy(str, str2, str3);
    }

    public final String component1() {
        return this.flowName;
    }

    public final String component2() {
        return this.screenName;
    }

    public final String component3() {
        return this.verticalName;
    }

    public final MY3jR copy(String str, String str2, String str3) {
        return new MY3jR(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.flowName, mY3jR.flowName) && Intrinsics.areEqual(this.screenName, mY3jR.screenName) && Intrinsics.areEqual(this.verticalName, mY3jR.verticalName);
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public int hashCode() {
        String str = this.flowName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.verticalName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setFlowName(String str) {
        this.flowName = str;
    }

    public final void setScreenName(String str) {
        this.screenName = str;
    }

    public final void setVerticalName(String str) {
        this.verticalName = str;
    }

    public String toString() {
        return "DeviceBindingConfig(flowName=" + this.flowName + ", screenName=" + this.screenName + ", verticalName=" + this.verticalName + ")";
    }
}
