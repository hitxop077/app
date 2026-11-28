package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/BankHealth;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "category", "", "displayMsg", "displayMsgRegional", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getDisplayMsg", "setDisplayMsg", "getDisplayMsgRegional", "setDisplayMsgRegional", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankHealth extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("category")
    private String category;

    @SerializedName("displayMsg")
    private String displayMsg;

    @SerializedName("displayMsgRegional")
    private String displayMsgRegional;

    public BankHealth(String str, String str2, String str3) {
        this.category = str;
        this.displayMsg = str2;
        this.displayMsgRegional = str3;
    }

    public static /* synthetic */ BankHealth copy$default(BankHealth bankHealth, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankHealth.category;
        }
        if ((i10 & 2) != 0) {
            str2 = bankHealth.displayMsg;
        }
        if ((i10 & 4) != 0) {
            str3 = bankHealth.displayMsgRegional;
        }
        return bankHealth.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayMsg() {
        return this.displayMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayMsgRegional() {
        return this.displayMsgRegional;
    }

    public final BankHealth copy(String category, String displayMsg, String displayMsgRegional) {
        return new BankHealth(category, displayMsg, displayMsgRegional);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankHealth)) {
            return false;
        }
        BankHealth bankHealth = (BankHealth) other;
        return Intrinsics.areEqual(this.category, bankHealth.category) && Intrinsics.areEqual(this.displayMsg, bankHealth.displayMsg) && Intrinsics.areEqual(this.displayMsgRegional, bankHealth.displayMsgRegional);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDisplayMsg() {
        return this.displayMsg;
    }

    public final String getDisplayMsgRegional() {
        return this.displayMsgRegional;
    }

    public int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayMsg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayMsgRegional;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setDisplayMsg(String str) {
        this.displayMsg = str;
    }

    public final void setDisplayMsgRegional(String str) {
        this.displayMsgRegional = str;
    }

    public String toString() {
        return "BankHealth(category=" + this.category + ", displayMsg=" + this.displayMsg + ", displayMsgRegional=" + this.displayMsgRegional + ")";
    }
}
