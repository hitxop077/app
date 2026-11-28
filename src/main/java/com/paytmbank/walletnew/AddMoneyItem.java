package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytmbank.walletnew.Uax1Qkb, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002BË\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010+\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010.R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010.R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010.R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010.R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b-\u0010\u001f\"\u0004\b9\u0010.R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010:\u001a\u0004\b1\u0010;\"\u0004\b/\u0010<R\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b7\u0010\u001f\"\u0004\b=\u0010.R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010>\u001a\u0004\b?\u0010@\"\u0004\b'\u0010AR\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b4\u0010\u001f\"\u0004\b2\u0010.R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010+\u001a\u0004\b2\u0010\u001f\"\u0004\b)\u0010.R\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b/\u0010\u001f\"\u0004\b'\u0010.R\"\u0010\u0014\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b9\u0010\u001f\"\u0004\b8\u0010.R\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010+\u001a\u0004\b=\u0010\u001f\"\u0004\b5\u0010.R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010+\u001a\u0004\b5\u0010\u001f\"\u0004\b/\u0010.R\"\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010:\u001a\u0004\b8\u0010;\"\u0004\b)\u0010<R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010:\u001a\u0004\b\u0018\u0010;\"\u0004\bC\u0010<R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b'\u0010F\"\u0004\b'\u0010GR\"\u0010\u001b\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010:\u001a\u0004\bB\u0010;\"\u0004\b'\u0010<¨\u0006I"}, d2 = {"Lcom/paytmbank/walletnew/Uax1Qkb;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "id", "", "title", "viewId", "prefilledAmount", "prefilledValueId", "prefilledCtCampaignId", "", "prefilledDisableImpression", "prefilledBannerId", "", "Lcom/paytmbank/walletnew/TcB7WRNu;", "suggestionAmountList", SDKConstants.OFFER_ID, "offerCtCampaignId", "offerBannerId", "offerName", "offerImageUrl", "offerDeeplink", "offerDisableImpression", "isShowAddMoneyDestination", "Lcom/paytmbank/walletnew/IGmZk;", "destinationType", "isAAMSubscribed", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/paytmbank/walletnew/IGmZk;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "J", "b", "()J", "Ljava/lang/String;", "o", "k", "(Ljava/lang/String;)V", "c", "p", "l", "d", "getPrefilledAmount", "g", "e", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "j", "f", "i", "Z", "()Z", "(Z)V", "h", "Ljava/util/List;", "n", "()Ljava/util/List;", "(Ljava/util/List;)V", "q", "setShowAddMoneyDestination", "r", "Lcom/paytmbank/walletnew/IGmZk;", "()Lcom/paytmbank/walletnew/IGmZk;", "(Lcom/paytmbank/walletnew/IGmZk;)V", "s", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AddMoneyItem extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("id")
    private final long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public String viewId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public String prefilledAmount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public String prefilledValueId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public String prefilledCtCampaignId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean prefilledDisableImpression;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public String prefilledBannerId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public List suggestionAmountList;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerCtCampaignId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerBannerId;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerName;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerImageUrl;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    public String offerDeeplink;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean offerDisableImpression;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isShowAddMoneyDestination;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    public IGmZk destinationType;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isAAMSubscribed;

    public /* synthetic */ AddMoneyItem(long j10, String str, String str2, String str3, String str4, String str5, boolean z10, String str6, List list, String str7, String str8, String str9, String str10, String str11, String str12, boolean z11, boolean z12, IGmZk iGmZk, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? new ArrayList() : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? "" : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? "" : str8, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str9, (i10 & 4096) != 0 ? "" : str10, (i10 & 8192) != 0 ? "" : str11, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str12, (32768 & i10) != 0 ? false : z11, (65536 & i10) != 0 ? false : z12, (131072 & i10) != 0 ? null : iGmZk, (i10 & 262144) != 0 ? false : z13);
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.suggestionAmountList = list;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final void c(boolean z10) {
        this.prefilledDisableImpression = z10;
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerId = str;
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerImageUrl = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddMoneyItem)) {
            return false;
        }
        AddMoneyItem addMoneyItem = (AddMoneyItem) other;
        return this.id == addMoneyItem.id && Intrinsics.areEqual(this.title, addMoneyItem.title) && Intrinsics.areEqual(this.viewId, addMoneyItem.viewId) && Intrinsics.areEqual(this.prefilledAmount, addMoneyItem.prefilledAmount) && Intrinsics.areEqual(this.prefilledValueId, addMoneyItem.prefilledValueId) && Intrinsics.areEqual(this.prefilledCtCampaignId, addMoneyItem.prefilledCtCampaignId) && this.prefilledDisableImpression == addMoneyItem.prefilledDisableImpression && Intrinsics.areEqual(this.prefilledBannerId, addMoneyItem.prefilledBannerId) && Intrinsics.areEqual(this.suggestionAmountList, addMoneyItem.suggestionAmountList) && Intrinsics.areEqual(this.offerId, addMoneyItem.offerId) && Intrinsics.areEqual(this.offerCtCampaignId, addMoneyItem.offerCtCampaignId) && Intrinsics.areEqual(this.offerBannerId, addMoneyItem.offerBannerId) && Intrinsics.areEqual(this.offerName, addMoneyItem.offerName) && Intrinsics.areEqual(this.offerImageUrl, addMoneyItem.offerImageUrl) && Intrinsics.areEqual(this.offerDeeplink, addMoneyItem.offerDeeplink) && this.offerDisableImpression == addMoneyItem.offerDisableImpression && this.isShowAddMoneyDestination == addMoneyItem.isShowAddMoneyDestination && this.destinationType == addMoneyItem.destinationType && this.isAAMSubscribed == addMoneyItem.isAAMSubscribed;
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerName = str;
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prefilledAmount = str;
    }

    public final void h(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prefilledBannerId = str;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.viewId.hashCode()) * 31) + this.prefilledAmount.hashCode()) * 31) + this.prefilledValueId.hashCode()) * 31) + this.prefilledCtCampaignId.hashCode()) * 31) + Boolean.hashCode(this.prefilledDisableImpression)) * 31) + this.prefilledBannerId.hashCode()) * 31) + this.suggestionAmountList.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.offerCtCampaignId.hashCode()) * 31) + this.offerBannerId.hashCode()) * 31) + this.offerName.hashCode()) * 31) + this.offerImageUrl.hashCode()) * 31) + this.offerDeeplink.hashCode()) * 31) + Boolean.hashCode(this.offerDisableImpression)) * 31) + Boolean.hashCode(this.isShowAddMoneyDestination)) * 31;
        IGmZk iGmZk = this.destinationType;
        return ((iHashCode + (iGmZk == null ? 0 : iGmZk.hashCode())) * 31) + Boolean.hashCode(this.isAAMSubscribed);
    }

    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prefilledCtCampaignId = str;
    }

    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prefilledValueId = str;
    }

    public final void k(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void l(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewId = str;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getPrefilledValueId() {
        return this.prefilledValueId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getSuggestionAmountList() {
        return this.suggestionAmountList;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsAAMSubscribed() {
        return this.isAAMSubscribed;
    }

    public String toString() {
        return "AddMoneyItem(id=" + this.id + ", title=" + this.title + ", viewId=" + this.viewId + ", prefilledAmount=" + this.prefilledAmount + ", prefilledValueId=" + this.prefilledValueId + ", prefilledCtCampaignId=" + this.prefilledCtCampaignId + ", prefilledDisableImpression=" + this.prefilledDisableImpression + ", prefilledBannerId=" + this.prefilledBannerId + ", suggestionAmountList=" + this.suggestionAmountList + ", offerId=" + this.offerId + ", offerCtCampaignId=" + this.offerCtCampaignId + ", offerBannerId=" + this.offerBannerId + ", offerName=" + this.offerName + ", offerImageUrl=" + this.offerImageUrl + ", offerDeeplink=" + this.offerDeeplink + ", offerDisableImpression=" + this.offerDisableImpression + ", isShowAddMoneyDestination=" + this.isShowAddMoneyDestination + ", destinationType=" + this.destinationType + ", isAAMSubscribed=" + this.isAAMSubscribed + ")";
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerBannerId = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerCtCampaignId = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOfferBannerId() {
        return this.offerBannerId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOfferCtCampaignId() {
        return this.offerCtCampaignId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOfferDeeplink() {
        return this.offerDeeplink;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getOfferDisableImpression() {
        return this.offerDisableImpression;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOfferImageUrl() {
        return this.offerImageUrl;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getOfferName() {
        return this.offerName;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPrefilledBannerId() {
        return this.prefilledBannerId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPrefilledCtCampaignId() {
        return this.prefilledCtCampaignId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getPrefilledDisableImpression() {
        return this.prefilledDisableImpression;
    }

    public AddMoneyItem(long j10, String title, String viewId, String prefilledAmount, String prefilledValueId, String prefilledCtCampaignId, boolean z10, String prefilledBannerId, List suggestionAmountList, String offerId, String offerCtCampaignId, String offerBannerId, String offerName, String offerImageUrl, String offerDeeplink, boolean z11, boolean z12, IGmZk iGmZk, boolean z13) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(prefilledAmount, "prefilledAmount");
        Intrinsics.checkNotNullParameter(prefilledValueId, "prefilledValueId");
        Intrinsics.checkNotNullParameter(prefilledCtCampaignId, "prefilledCtCampaignId");
        Intrinsics.checkNotNullParameter(prefilledBannerId, "prefilledBannerId");
        Intrinsics.checkNotNullParameter(suggestionAmountList, "suggestionAmountList");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerCtCampaignId, "offerCtCampaignId");
        Intrinsics.checkNotNullParameter(offerBannerId, "offerBannerId");
        Intrinsics.checkNotNullParameter(offerName, "offerName");
        Intrinsics.checkNotNullParameter(offerImageUrl, "offerImageUrl");
        Intrinsics.checkNotNullParameter(offerDeeplink, "offerDeeplink");
        this.id = j10;
        this.title = title;
        this.viewId = viewId;
        this.prefilledAmount = prefilledAmount;
        this.prefilledValueId = prefilledValueId;
        this.prefilledCtCampaignId = prefilledCtCampaignId;
        this.prefilledDisableImpression = z10;
        this.prefilledBannerId = prefilledBannerId;
        this.suggestionAmountList = suggestionAmountList;
        this.offerId = offerId;
        this.offerCtCampaignId = offerCtCampaignId;
        this.offerBannerId = offerBannerId;
        this.offerName = offerName;
        this.offerImageUrl = offerImageUrl;
        this.offerDeeplink = offerDeeplink;
        this.offerDisableImpression = z11;
        this.isShowAddMoneyDestination = z12;
        this.destinationType = iGmZk;
        this.isAAMSubscribed = z13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final IGmZk getDestinationType() {
        return this.destinationType;
    }

    public final void b(boolean z10) {
        this.offerDisableImpression = z10;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.offerDeeplink = str;
    }

    public final void a(IGmZk iGmZk) {
        this.destinationType = iGmZk;
    }

    public final void a(boolean z10) {
        this.isAAMSubscribed = z10;
    }
}
