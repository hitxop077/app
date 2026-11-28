package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.SFMiYa, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"LHg/SFMiYa;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "lightModeValue", "darkModeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)LHg/SFMiYa;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLightModeValue", "getDarkModeValue", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LightDarkModel implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("darkModeValue")
    private final String darkModeValue;

    @SerializedName("lightModeValue")
    private final String lightModeValue;

    public LightDarkModel(String str, String str2) {
        this.lightModeValue = str;
        this.darkModeValue = str2;
    }

    public static /* synthetic */ LightDarkModel copy$default(LightDarkModel lightDarkModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lightDarkModel.lightModeValue;
        }
        if ((i10 & 2) != 0) {
            str2 = lightDarkModel.darkModeValue;
        }
        return lightDarkModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLightModeValue() {
        return this.lightModeValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDarkModeValue() {
        return this.darkModeValue;
    }

    public final LightDarkModel copy(String lightModeValue, String darkModeValue) {
        return new LightDarkModel(lightModeValue, darkModeValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightDarkModel)) {
            return false;
        }
        LightDarkModel lightDarkModel = (LightDarkModel) other;
        return Intrinsics.areEqual(this.lightModeValue, lightDarkModel.lightModeValue) && Intrinsics.areEqual(this.darkModeValue, lightDarkModel.darkModeValue);
    }

    public final String getDarkModeValue() {
        return this.darkModeValue;
    }

    public final String getLightModeValue() {
        return this.lightModeValue;
    }

    public int hashCode() {
        String str = this.lightModeValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.darkModeValue;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LightDarkModel(lightModeValue=" + this.lightModeValue + ", darkModeValue=" + this.darkModeValue + ")";
    }
}
