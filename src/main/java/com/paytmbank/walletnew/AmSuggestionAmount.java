package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: renamed from: com.paytmbank.walletnew.TcB7WRNu, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/walletnew/TcB7WRNu;", "Lcom/paytmbank/walletnew/MYv3LMK;", "", "id", "ctCampaignId", "value", "displayValue", "bannerId", "", "disableImpression", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "e", "b", "c", "f", "d", "Z", "()Z", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AmSuggestionAmount extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(GAUtil.CAMPAIGN_ID)
    private final String ctCampaignId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final String value;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final String displayValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("bannerId")
    private final String bannerId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("disable_impression")
    private final boolean disableImpression;

    public AmSuggestionAmount() {
        this(null, null, null, null, null, false, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBannerId() {
        return this.bannerId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtCampaignId() {
        return this.ctCampaignId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDisableImpression() {
        return this.disableImpression;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDisplayValue() {
        return this.displayValue;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmSuggestionAmount)) {
            return false;
        }
        AmSuggestionAmount amSuggestionAmount = (AmSuggestionAmount) other;
        return Intrinsics.areEqual(this.id, amSuggestionAmount.id) && Intrinsics.areEqual(this.ctCampaignId, amSuggestionAmount.ctCampaignId) && Intrinsics.areEqual(this.value, amSuggestionAmount.value) && Intrinsics.areEqual(this.displayValue, amSuggestionAmount.displayValue) && Intrinsics.areEqual(this.bannerId, amSuggestionAmount.bannerId) && this.disableImpression == amSuggestionAmount.disableImpression;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.ctCampaignId.hashCode()) * 31) + this.value.hashCode()) * 31) + this.displayValue.hashCode()) * 31) + this.bannerId.hashCode()) * 31) + Boolean.hashCode(this.disableImpression);
    }

    public String toString() {
        return "AmSuggestionAmount(id=" + this.id + ", ctCampaignId=" + this.ctCampaignId + ", value=" + this.value + ", displayValue=" + this.displayValue + ", bannerId=" + this.bannerId + ", disableImpression=" + this.disableImpression + ")";
    }

    public /* synthetic */ AmSuggestionAmount(String str, String str2, String str3, String str4, String str5, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? false : z10);
    }

    public AmSuggestionAmount(String id2, String ctCampaignId, String value, String displayValue, String bannerId, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ctCampaignId, "ctCampaignId");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(displayValue, "displayValue");
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        this.id = id2;
        this.ctCampaignId = ctCampaignId;
        this.value = value;
        this.displayValue = displayValue;
        this.bannerId = bannerId;
        this.disableImpression = z10;
    }
}
