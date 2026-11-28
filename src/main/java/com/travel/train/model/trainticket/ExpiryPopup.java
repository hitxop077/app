package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/travel/train/model/trainticket/ExpiryPopup;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "expiryAlertTitle", "", "expiryAlertDesc", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getExpiryAlertTitle", "()Ljava/lang/String;", "setExpiryAlertTitle", "(Ljava/lang/String;)V", "getExpiryAlertDesc", "setExpiryAlertDesc", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExpiryPopup extends IJRPaytmDataModel {

    @SerializedName("expiry_alert_desc")
    private String expiryAlertDesc;

    @SerializedName("expiry_alert_title")
    private String expiryAlertTitle;

    public ExpiryPopup() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExpiryPopup copy$default(ExpiryPopup expiryPopup, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = expiryPopup.expiryAlertTitle;
        }
        if ((i10 & 2) != 0) {
            str2 = expiryPopup.expiryAlertDesc;
        }
        return expiryPopup.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpiryAlertTitle() {
        return this.expiryAlertTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpiryAlertDesc() {
        return this.expiryAlertDesc;
    }

    public final ExpiryPopup copy(String expiryAlertTitle, String expiryAlertDesc) {
        return new ExpiryPopup(expiryAlertTitle, expiryAlertDesc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiryPopup)) {
            return false;
        }
        ExpiryPopup expiryPopup = (ExpiryPopup) other;
        return Intrinsics.areEqual(this.expiryAlertTitle, expiryPopup.expiryAlertTitle) && Intrinsics.areEqual(this.expiryAlertDesc, expiryPopup.expiryAlertDesc);
    }

    public final String getExpiryAlertDesc() {
        return this.expiryAlertDesc;
    }

    public final String getExpiryAlertTitle() {
        return this.expiryAlertTitle;
    }

    public int hashCode() {
        String str = this.expiryAlertTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expiryAlertDesc;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setExpiryAlertDesc(String str) {
        this.expiryAlertDesc = str;
    }

    public final void setExpiryAlertTitle(String str) {
        this.expiryAlertTitle = str;
    }

    public /* synthetic */ ExpiryPopup(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public String toString() {
        return "ExpiryPopup(expiryAlertTitle=" + this.expiryAlertTitle + ", expiryAlertDesc=" + this.expiryAlertDesc + fsCaRAQgJwKsm.pfCiCKyKWsHKlf;
    }

    public ExpiryPopup(String str, String str2) {
        this.expiryAlertTitle = str;
        this.expiryAlertDesc = str2;
    }
}
