package p024al;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: al.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010%R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010%R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\"\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u0010%¨\u00064"}, d2 = {"Lal/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "rocketStartDelay", "rocketTranslationY", "rocketAnimDuration", "timeTookLlDuration", "cashbackStartDelay", "cashbackTranslationY", "cashbackAnimDuration", "cashbackTopObjectAnimDuration", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lal/MY3jR;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getRocketStartDelay", "setRocketStartDelay", "(Ljava/lang/Integer;)V", "getRocketTranslationY", "setRocketTranslationY", "getRocketAnimDuration", "setRocketAnimDuration", "getTimeTookLlDuration", "setTimeTookLlDuration", "getCashbackStartDelay", "setCashbackStartDelay", "getCashbackTranslationY", "setCashbackTranslationY", "getCashbackAnimDuration", "setCashbackAnimDuration", "getCashbackTopObjectAnimDuration", "setCashbackTopObjectAnimDuration", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashbackStripAnimConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cashback_anim_duration")
    private Integer cashbackAnimDuration;

    @SerializedName("cashback_start_delay")
    private Integer cashbackStartDelay;

    @SerializedName("cashback_top_object_anim_duration")
    private Integer cashbackTopObjectAnimDuration;

    @SerializedName("cashback_translation_y")
    private Integer cashbackTranslationY;

    @SerializedName("rocket_anim_duration")
    private Integer rocketAnimDuration;

    @SerializedName("rocket_start_delay")
    private Integer rocketStartDelay;

    @SerializedName("rocket_translation_y")
    private Integer rocketTranslationY;

    @SerializedName("time_took_ll_duration")
    private Integer timeTookLlDuration;

    public CashbackStripAnimConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CashbackStripAnimConfig copy$default(CashbackStripAnimConfig cashbackStripAnimConfig, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cashbackStripAnimConfig.rocketStartDelay;
        }
        if ((i10 & 2) != 0) {
            num2 = cashbackStripAnimConfig.rocketTranslationY;
        }
        if ((i10 & 4) != 0) {
            num3 = cashbackStripAnimConfig.rocketAnimDuration;
        }
        if ((i10 & 8) != 0) {
            num4 = cashbackStripAnimConfig.timeTookLlDuration;
        }
        if ((i10 & 16) != 0) {
            num5 = cashbackStripAnimConfig.cashbackStartDelay;
        }
        if ((i10 & 32) != 0) {
            num6 = cashbackStripAnimConfig.cashbackTranslationY;
        }
        if ((i10 & 64) != 0) {
            num7 = cashbackStripAnimConfig.cashbackAnimDuration;
        }
        if ((i10 & 128) != 0) {
            num8 = cashbackStripAnimConfig.cashbackTopObjectAnimDuration;
        }
        Integer num9 = num7;
        Integer num10 = num8;
        Integer num11 = num5;
        Integer num12 = num6;
        return cashbackStripAnimConfig.copy(num, num2, num3, num4, num11, num12, num9, num10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRocketStartDelay() {
        return this.rocketStartDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRocketTranslationY() {
        return this.rocketTranslationY;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRocketAnimDuration() {
        return this.rocketAnimDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTimeTookLlDuration() {
        return this.timeTookLlDuration;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCashbackStartDelay() {
        return this.cashbackStartDelay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCashbackTranslationY() {
        return this.cashbackTranslationY;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getCashbackAnimDuration() {
        return this.cashbackAnimDuration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCashbackTopObjectAnimDuration() {
        return this.cashbackTopObjectAnimDuration;
    }

    public final CashbackStripAnimConfig copy(Integer rocketStartDelay, Integer rocketTranslationY, Integer rocketAnimDuration, Integer timeTookLlDuration, Integer cashbackStartDelay, Integer cashbackTranslationY, Integer cashbackAnimDuration, Integer cashbackTopObjectAnimDuration) {
        return new CashbackStripAnimConfig(rocketStartDelay, rocketTranslationY, rocketAnimDuration, timeTookLlDuration, cashbackStartDelay, cashbackTranslationY, cashbackAnimDuration, cashbackTopObjectAnimDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashbackStripAnimConfig)) {
            return false;
        }
        CashbackStripAnimConfig cashbackStripAnimConfig = (CashbackStripAnimConfig) other;
        return Intrinsics.areEqual(this.rocketStartDelay, cashbackStripAnimConfig.rocketStartDelay) && Intrinsics.areEqual(this.rocketTranslationY, cashbackStripAnimConfig.rocketTranslationY) && Intrinsics.areEqual(this.rocketAnimDuration, cashbackStripAnimConfig.rocketAnimDuration) && Intrinsics.areEqual(this.timeTookLlDuration, cashbackStripAnimConfig.timeTookLlDuration) && Intrinsics.areEqual(this.cashbackStartDelay, cashbackStripAnimConfig.cashbackStartDelay) && Intrinsics.areEqual(this.cashbackTranslationY, cashbackStripAnimConfig.cashbackTranslationY) && Intrinsics.areEqual(this.cashbackAnimDuration, cashbackStripAnimConfig.cashbackAnimDuration) && Intrinsics.areEqual(this.cashbackTopObjectAnimDuration, cashbackStripAnimConfig.cashbackTopObjectAnimDuration);
    }

    public final Integer getCashbackAnimDuration() {
        return this.cashbackAnimDuration;
    }

    public final Integer getCashbackStartDelay() {
        return this.cashbackStartDelay;
    }

    public final Integer getCashbackTopObjectAnimDuration() {
        return this.cashbackTopObjectAnimDuration;
    }

    public final Integer getCashbackTranslationY() {
        return this.cashbackTranslationY;
    }

    public final Integer getRocketAnimDuration() {
        return this.rocketAnimDuration;
    }

    public final Integer getRocketStartDelay() {
        return this.rocketStartDelay;
    }

    public final Integer getRocketTranslationY() {
        return this.rocketTranslationY;
    }

    public final Integer getTimeTookLlDuration() {
        return this.timeTookLlDuration;
    }

    public int hashCode() {
        Integer num = this.rocketStartDelay;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rocketTranslationY;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.rocketAnimDuration;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.timeTookLlDuration;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.cashbackStartDelay;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.cashbackTranslationY;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.cashbackAnimDuration;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.cashbackTopObjectAnimDuration;
        return iHashCode7 + (num8 != null ? num8.hashCode() : 0);
    }

    public final void setCashbackAnimDuration(Integer num) {
        this.cashbackAnimDuration = num;
    }

    public final void setCashbackStartDelay(Integer num) {
        this.cashbackStartDelay = num;
    }

    public final void setCashbackTopObjectAnimDuration(Integer num) {
        this.cashbackTopObjectAnimDuration = num;
    }

    public final void setCashbackTranslationY(Integer num) {
        this.cashbackTranslationY = num;
    }

    public final void setRocketAnimDuration(Integer num) {
        this.rocketAnimDuration = num;
    }

    public final void setRocketStartDelay(Integer num) {
        this.rocketStartDelay = num;
    }

    public final void setRocketTranslationY(Integer num) {
        this.rocketTranslationY = num;
    }

    public final void setTimeTookLlDuration(Integer num) {
        this.timeTookLlDuration = num;
    }

    public String toString() {
        return "CashbackStripAnimConfig(rocketStartDelay=" + this.rocketStartDelay + ", rocketTranslationY=" + this.rocketTranslationY + ", rocketAnimDuration=" + this.rocketAnimDuration + ", timeTookLlDuration=" + this.timeTookLlDuration + ", cashbackStartDelay=" + this.cashbackStartDelay + ", cashbackTranslationY=" + this.cashbackTranslationY + ", cashbackAnimDuration=" + this.cashbackAnimDuration + ", cashbackTopObjectAnimDuration=" + this.cashbackTopObjectAnimDuration + ")";
    }

    public CashbackStripAnimConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8) {
        this.rocketStartDelay = num;
        this.rocketTranslationY = num2;
        this.rocketAnimDuration = num3;
        this.timeTookLlDuration = num4;
        this.cashbackStartDelay = num5;
        this.cashbackTranslationY = num6;
        this.cashbackAnimDuration = num7;
        this.cashbackTopObjectAnimDuration = num8;
    }

    public /* synthetic */ CashbackStripAnimConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : num5, (i10 & 32) != 0 ? null : num6, (i10 & 64) != 0 ? null : num7, (i10 & 128) != 0 ? null : num8);
    }
}
