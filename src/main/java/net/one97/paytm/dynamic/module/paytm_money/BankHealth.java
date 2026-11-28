package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/BankHealth;", "", "category", "", "displayMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDisplayMsg", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankHealth {
    public static final int $stable = 0;

    @SerializedName("category")
    private final String category;

    @SerializedName("displayMsg")
    private final String displayMsg;

    public BankHealth(String category, String displayMsg) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(displayMsg, "displayMsg");
        this.category = category;
        this.displayMsg = displayMsg;
    }

    public static /* synthetic */ BankHealth copy$default(BankHealth bankHealth, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankHealth.category;
        }
        if ((i10 & 2) != 0) {
            str2 = bankHealth.displayMsg;
        }
        return bankHealth.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayMsg() {
        return this.displayMsg;
    }

    public final BankHealth copy(String category, String displayMsg) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(displayMsg, "displayMsg");
        return new BankHealth(category, displayMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankHealth)) {
            return false;
        }
        BankHealth bankHealth = (BankHealth) other;
        return Intrinsics.areEqual(this.category, bankHealth.category) && Intrinsics.areEqual(this.displayMsg, bankHealth.displayMsg);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDisplayMsg() {
        return this.displayMsg;
    }

    public int hashCode() {
        return (this.category.hashCode() * 31) + this.displayMsg.hashCode();
    }

    public String toString() {
        return "BankHealth(category=" + this.category + ", displayMsg=" + this.displayMsg + ")";
    }
}
