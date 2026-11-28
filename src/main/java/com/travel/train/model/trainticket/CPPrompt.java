package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003Jg\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00067"}, d2 = {"Lcom/travel/train/model/trainticket/CPPrompt;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "show", "", "cancellationInsuranceOpted", "", "preSelectedCp", "popupIcon", "popupDesc", "actionText", "link", "Lcom/travel/train/model/trainticket/Link;", "getPolicyApi", "Lcom/travel/train/model/trainticket/GetPolicyApi;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/travel/train/model/trainticket/Link;Lcom/travel/train/model/trainticket/GetPolicyApi;)V", "getShow", "()Z", "setShow", "(Z)V", "getCancellationInsuranceOpted", "()Ljava/lang/String;", "setCancellationInsuranceOpted", "(Ljava/lang/String;)V", "getPreSelectedCp", "setPreSelectedCp", "getPopupIcon", "setPopupIcon", "getPopupDesc", "setPopupDesc", "getActionText", "setActionText", "getLink", "()Lcom/travel/train/model/trainticket/Link;", "setLink", "(Lcom/travel/train/model/trainticket/Link;)V", "getGetPolicyApi", "()Lcom/travel/train/model/trainticket/GetPolicyApi;", "setGetPolicyApi", "(Lcom/travel/train/model/trainticket/GetPolicyApi;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CPPrompt extends IJRPaytmDataModel {

    @SerializedName("action_text")
    private String actionText;

    @SerializedName("cancellation_insurance_opted")
    private String cancellationInsuranceOpted;

    @SerializedName("get_policy_api")
    private GetPolicyApi getPolicyApi;

    @SerializedName("link")
    private Link link;

    @SerializedName("popup_desc")
    private String popupDesc;

    @SerializedName("popup_icon")
    private String popupIcon;

    @SerializedName("pre_selected_cp")
    private String preSelectedCp;

    @SerializedName("show")
    private boolean show;

    public CPPrompt() {
        this(false, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CPPrompt copy$default(CPPrompt cPPrompt, boolean z10, String str, String str2, String str3, String str4, String str5, Link link, GetPolicyApi getPolicyApi, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cPPrompt.show;
        }
        if ((i10 & 2) != 0) {
            str = cPPrompt.cancellationInsuranceOpted;
        }
        if ((i10 & 4) != 0) {
            str2 = cPPrompt.preSelectedCp;
        }
        if ((i10 & 8) != 0) {
            str3 = cPPrompt.popupIcon;
        }
        if ((i10 & 16) != 0) {
            str4 = cPPrompt.popupDesc;
        }
        if ((i10 & 32) != 0) {
            str5 = cPPrompt.actionText;
        }
        if ((i10 & 64) != 0) {
            link = cPPrompt.link;
        }
        if ((i10 & 128) != 0) {
            getPolicyApi = cPPrompt.getPolicyApi;
        }
        Link link2 = link;
        GetPolicyApi getPolicyApi2 = getPolicyApi;
        String str6 = str4;
        String str7 = str5;
        return cPPrompt.copy(z10, str, str2, str3, str6, str7, link2, getPolicyApi2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCancellationInsuranceOpted() {
        return this.cancellationInsuranceOpted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreSelectedCp() {
        return this.preSelectedCp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPopupIcon() {
        return this.popupIcon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPopupDesc() {
        return this.popupDesc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GetPolicyApi getGetPolicyApi() {
        return this.getPolicyApi;
    }

    public final CPPrompt copy(boolean show, String cancellationInsuranceOpted, String preSelectedCp, String popupIcon, String popupDesc, String actionText, Link link, GetPolicyApi getPolicyApi) {
        return new CPPrompt(show, cancellationInsuranceOpted, preSelectedCp, popupIcon, popupDesc, actionText, link, getPolicyApi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CPPrompt)) {
            return false;
        }
        CPPrompt cPPrompt = (CPPrompt) other;
        return this.show == cPPrompt.show && Intrinsics.areEqual(this.cancellationInsuranceOpted, cPPrompt.cancellationInsuranceOpted) && Intrinsics.areEqual(this.preSelectedCp, cPPrompt.preSelectedCp) && Intrinsics.areEqual(this.popupIcon, cPPrompt.popupIcon) && Intrinsics.areEqual(this.popupDesc, cPPrompt.popupDesc) && Intrinsics.areEqual(this.actionText, cPPrompt.actionText) && Intrinsics.areEqual(this.link, cPPrompt.link) && Intrinsics.areEqual(this.getPolicyApi, cPPrompt.getPolicyApi);
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getCancellationInsuranceOpted() {
        return this.cancellationInsuranceOpted;
    }

    public final GetPolicyApi getGetPolicyApi() {
        return this.getPolicyApi;
    }

    public final Link getLink() {
        return this.link;
    }

    public final String getPopupDesc() {
        return this.popupDesc;
    }

    public final String getPopupIcon() {
        return this.popupIcon;
    }

    public final String getPreSelectedCp() {
        return this.preSelectedCp;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.show) * 31;
        String str = this.cancellationInsuranceOpted;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.preSelectedCp;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.popupIcon;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.popupDesc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actionText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Link link = this.link;
        int iHashCode7 = (iHashCode6 + (link == null ? 0 : link.hashCode())) * 31;
        GetPolicyApi getPolicyApi = this.getPolicyApi;
        return iHashCode7 + (getPolicyApi != null ? getPolicyApi.hashCode() : 0);
    }

    public final void setActionText(String str) {
        this.actionText = str;
    }

    public final void setCancellationInsuranceOpted(String str) {
        this.cancellationInsuranceOpted = str;
    }

    public final void setGetPolicyApi(GetPolicyApi getPolicyApi) {
        this.getPolicyApi = getPolicyApi;
    }

    public final void setLink(Link link) {
        this.link = link;
    }

    public final void setPopupDesc(String str) {
        this.popupDesc = str;
    }

    public final void setPopupIcon(String str) {
        this.popupIcon = str;
    }

    public final void setPreSelectedCp(String str) {
        this.preSelectedCp = str;
    }

    public final void setShow(boolean z10) {
        this.show = z10;
    }

    public String toString() {
        return "CPPrompt(show=" + this.show + ", cancellationInsuranceOpted=" + this.cancellationInsuranceOpted + ", preSelectedCp=" + this.preSelectedCp + ", popupIcon=" + this.popupIcon + ", popupDesc=" + this.popupDesc + ", actionText=" + this.actionText + ", link=" + this.link + ", getPolicyApi=" + this.getPolicyApi + ")";
    }

    public /* synthetic */ CPPrompt(boolean z10, String str, String str2, String str3, String str4, String str5, Link link, GetPolicyApi getPolicyApi, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : link, (i10 & 128) != 0 ? null : getPolicyApi);
    }

    public CPPrompt(boolean z10, String str, String str2, String str3, String str4, String str5, Link link, GetPolicyApi getPolicyApi) {
        this.show = z10;
        this.cancellationInsuranceOpted = str;
        this.preSelectedCp = str2;
        this.popupIcon = str3;
        this.popupDesc = str4;
        this.actionText = str5;
        this.link = link;
        this.getPolicyApi = getPolicyApi;
    }
}
