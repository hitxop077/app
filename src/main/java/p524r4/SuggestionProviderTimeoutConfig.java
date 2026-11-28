package p524r4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: r4.RkdvoZ, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lr4/RkdvoZ;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "chats", "contacts", "reminders", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/Long;", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lr4/RkdvoZ;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getChats", "getContacts", "getReminders", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuggestionProviderTimeoutConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("chats")
    private final Long chats;

    @SerializedName("coms")
    private final Long contacts;

    @SerializedName("reminders")
    private final Long reminders;

    public SuggestionProviderTimeoutConfig() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SuggestionProviderTimeoutConfig copy$default(SuggestionProviderTimeoutConfig suggestionProviderTimeoutConfig, Long l10, Long l11, Long l12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = suggestionProviderTimeoutConfig.chats;
        }
        if ((i10 & 2) != 0) {
            l11 = suggestionProviderTimeoutConfig.contacts;
        }
        if ((i10 & 4) != 0) {
            l12 = suggestionProviderTimeoutConfig.reminders;
        }
        return suggestionProviderTimeoutConfig.copy(l10, l11, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getChats() {
        return this.chats;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getContacts() {
        return this.contacts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getReminders() {
        return this.reminders;
    }

    public final SuggestionProviderTimeoutConfig copy(Long chats, Long contacts, Long reminders) {
        return new SuggestionProviderTimeoutConfig(chats, contacts, reminders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionProviderTimeoutConfig)) {
            return false;
        }
        SuggestionProviderTimeoutConfig suggestionProviderTimeoutConfig = (SuggestionProviderTimeoutConfig) other;
        return Intrinsics.areEqual(this.chats, suggestionProviderTimeoutConfig.chats) && Intrinsics.areEqual(this.contacts, suggestionProviderTimeoutConfig.contacts) && Intrinsics.areEqual(this.reminders, suggestionProviderTimeoutConfig.reminders);
    }

    public final Long getChats() {
        return this.chats;
    }

    public final Long getContacts() {
        return this.contacts;
    }

    public final Long getReminders() {
        return this.reminders;
    }

    public int hashCode() {
        Long l10 = this.chats;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.contacts;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.reminders;
        return iHashCode2 + (l12 != null ? l12.hashCode() : 0);
    }

    public String toString() {
        return "SuggestionProviderTimeoutConfig(chats=" + this.chats + ", contacts=" + this.contacts + ", reminders=" + this.reminders + ")";
    }

    public SuggestionProviderTimeoutConfig(Long l10, Long l11, Long l12) {
        this.chats = l10;
        this.contacts = l11;
        this.reminders = l12;
    }

    public /* synthetic */ SuggestionProviderTimeoutConfig(Long l10, Long l11, Long l12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11, (i10 & 4) != 0 ? null : l12);
    }
}
