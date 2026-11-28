package net.one97.paytm.nativesdk.unified_onus.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/model/EnabledPaymentMode;", "", "mode", "", "banks", "", "channels", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getMode", "()Ljava/lang/String;", "setMode", "(Ljava/lang/String;)V", "getBanks", "()Ljava/util/List;", "setBanks", "(Ljava/util/List;)V", "getChannels", "setChannels", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EnabledPaymentMode {
    public static final int $stable = 8;

    @SerializedName("banks")
    private List<String> banks;

    @SerializedName("channels")
    private List<String> channels;

    @SerializedName("mode")
    private String mode;

    public EnabledPaymentMode(String mode, List<String> banks, List<String> channels) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(banks, "banks");
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.mode = mode;
        this.banks = banks;
        this.channels = channels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnabledPaymentMode copy$default(EnabledPaymentMode enabledPaymentMode, String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = enabledPaymentMode.mode;
        }
        if ((i10 & 2) != 0) {
            list = enabledPaymentMode.banks;
        }
        if ((i10 & 4) != 0) {
            list2 = enabledPaymentMode.channels;
        }
        return enabledPaymentMode.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public final List<String> component2() {
        return this.banks;
    }

    public final List<String> component3() {
        return this.channels;
    }

    public final EnabledPaymentMode copy(String mode, List<String> banks, List<String> channels) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(banks, "banks");
        Intrinsics.checkNotNullParameter(channels, "channels");
        return new EnabledPaymentMode(mode, banks, channels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnabledPaymentMode)) {
            return false;
        }
        EnabledPaymentMode enabledPaymentMode = (EnabledPaymentMode) other;
        return Intrinsics.areEqual(this.mode, enabledPaymentMode.mode) && Intrinsics.areEqual(this.banks, enabledPaymentMode.banks) && Intrinsics.areEqual(this.channels, enabledPaymentMode.channels);
    }

    public final List<String> getBanks() {
        return this.banks;
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public final String getMode() {
        return this.mode;
    }

    public int hashCode() {
        return (((this.mode.hashCode() * 31) + this.banks.hashCode()) * 31) + this.channels.hashCode();
    }

    public final void setBanks(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.banks = list;
    }

    public final void setChannels(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.channels = list;
    }

    public final void setMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mode = str;
    }

    public String toString() {
        return "EnabledPaymentMode(mode=" + this.mode + ", banks=" + this.banks + ", channels=" + this.channels + ")";
    }
}
