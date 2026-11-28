package com.paytm.android.pd.tomobilenew.reminders.usecase;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.usecase.Gyx10a, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/reminders/usecase/Gyx10a;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "source", "eventValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/android/pd/tomobilenew/reminders/usecase/Gyx10a;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSource", "getEventValue", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReminderPulseData implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("eventValue")
    private final String eventValue;

    @SerializedName("source")
    private final String source;

    public ReminderPulseData(String source, String eventValue) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        this.source = source;
        this.eventValue = eventValue;
    }

    public static /* synthetic */ ReminderPulseData copy$default(ReminderPulseData reminderPulseData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = reminderPulseData.source;
        }
        if ((i10 & 2) != 0) {
            str2 = reminderPulseData.eventValue;
        }
        return reminderPulseData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventValue() {
        return this.eventValue;
    }

    public final ReminderPulseData copy(String source, String eventValue) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        return new ReminderPulseData(source, eventValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderPulseData)) {
            return false;
        }
        ReminderPulseData reminderPulseData = (ReminderPulseData) other;
        return Intrinsics.areEqual(this.source, reminderPulseData.source) && Intrinsics.areEqual(this.eventValue, reminderPulseData.eventValue);
    }

    public final String getEventValue() {
        return this.eventValue;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.eventValue.hashCode();
    }

    public String toString() {
        return "ReminderPulseData(source=" + this.source + ", eventValue=" + this.eventValue + ")";
    }
}
