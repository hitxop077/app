package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001c"}, d2 = {"Lr4/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "cta", "", "show", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lr4/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCta", "Ljava/lang/Boolean;", "getShow", "Companion", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTAConfig implements IJRDataModel {
    public static final int $stable = 0;
    public static final String FAVOURITE_CTA = "favCta";
    public static final String REMINDER_CTA = "reminderCta";

    @SerializedName("cta")
    private final String cta;

    @SerializedName("show")
    private final Boolean show;

    public CTAConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CTAConfig copy$default(CTAConfig cTAConfig, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cTAConfig.cta;
        }
        if ((i10 & 2) != 0) {
            bool = cTAConfig.show;
        }
        return cTAConfig.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getShow() {
        return this.show;
    }

    public final CTAConfig copy(String cta, Boolean show) {
        return new CTAConfig(cta, show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAConfig)) {
            return false;
        }
        CTAConfig cTAConfig = (CTAConfig) other;
        return Intrinsics.areEqual(this.cta, cTAConfig.cta) && Intrinsics.areEqual(this.show, cTAConfig.show);
    }

    public final String getCta() {
        return this.cta;
    }

    public final Boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        String str = this.cta;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.show;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "CTAConfig(cta=" + this.cta + ", show=" + this.show + ")";
    }

    public CTAConfig(String str, Boolean bool) {
        this.cta = str;
        this.show = bool;
    }

    public /* synthetic */ CTAConfig(String str, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool);
    }
}
