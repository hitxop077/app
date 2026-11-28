package net.one97.paytm.moneytransfer.eas.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;
    private Integer count;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f3949id;
    private String lastAction;
    private Integer resetTimeInHrs;
    private Long startTime;

    public AAnYcst() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, Integer num, Long l10, Integer num2, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aAnYcst.f3949id;
        }
        if ((i10 & 2) != 0) {
            num = aAnYcst.resetTimeInHrs;
        }
        if ((i10 & 4) != 0) {
            l10 = aAnYcst.startTime;
        }
        if ((i10 & 8) != 0) {
            num2 = aAnYcst.count;
        }
        if ((i10 & 16) != 0) {
            str2 = aAnYcst.lastAction;
        }
        String str3 = str2;
        Long l11 = l10;
        return aAnYcst.copy(str, num, l11, num2, str3);
    }

    public final String component1() {
        return this.f3949id;
    }

    public final Integer component2() {
        return this.resetTimeInHrs;
    }

    public final Long component3() {
        return this.startTime;
    }

    public final Integer component4() {
        return this.count;
    }

    public final String component5() {
        return this.lastAction;
    }

    public final AAnYcst copy(String str, Integer num, Long l10, Integer num2, String str2) {
        return new AAnYcst(str, num, l10, num2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.f3949id, aAnYcst.f3949id) && Intrinsics.areEqual(this.resetTimeInHrs, aAnYcst.resetTimeInHrs) && Intrinsics.areEqual(this.startTime, aAnYcst.startTime) && Intrinsics.areEqual(this.count, aAnYcst.count) && Intrinsics.areEqual(this.lastAction, aAnYcst.lastAction);
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getId() {
        return this.f3949id;
    }

    public final String getLastAction() {
        return this.lastAction;
    }

    public final Integer getResetTimeInHrs() {
        return this.resetTimeInHrs;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        String str = this.f3949id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.resetTimeInHrs;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.startTime;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num2 = this.count;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.lastAction;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setId(String str) {
        this.f3949id = str;
    }

    public final void setLastAction(String str) {
        this.lastAction = str;
    }

    public final void setResetTimeInHrs(Integer num) {
        this.resetTimeInHrs = num;
    }

    public final void setStartTime(Long l10) {
        this.startTime = l10;
    }

    public String toString() {
        return "CampaignAppCache(id=" + this.f3949id + ", resetTimeInHrs=" + this.resetTimeInHrs + ", startTime=" + this.startTime + ", count=" + this.count + ", lastAction=" + this.lastAction + ")";
    }

    public AAnYcst(String str, Integer num, Long l10, Integer num2, String str2) {
        this.f3949id = str;
        this.resetTimeInHrs = num;
        this.startTime = l10;
        this.count = num2;
        this.lastAction = str2;
    }

    public /* synthetic */ AAnYcst(String str, Integer num, Long l10, Integer num2, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : l10, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : str2);
    }
}
