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
import net.one97.paytm.common.entity.wallet.UserWalletFreezeDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytmbank.walletnew.RwTuuqnz, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b3\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002Bí\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0018\u00010\u001aR\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020 HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u0010'R6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b.\u0010:\"\u0004\b>\u0010<R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010?\u001a\u0004\b@\u0010A\"\u0004\b2\u0010BR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010?\u001a\u0004\bC\u0010A\"\u0004\b.\u0010BR\"\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010/\u001a\u0004\bD\u00101\"\u0004\b.\u0010ER$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010F\u001a\u0004\bG\u0010H\"\u0004\b.\u0010IR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bJ\u0010L\"\u0004\b.\u0010MR*\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010N\u001a\u0004\bO\u0010P\"\u0004\b.\u0010QR(\u0010\u001c\u001a\b\u0018\u00010\u001aR\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010R\u001a\u0004\bS\u0010T\"\u0004\b.\u0010UR\"\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00103\u001a\u0004\b2\u0010'\"\u0004\b.\u0010VR\"\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00103\u001a\u0004\b7\u0010'\"\u0004\b2\u0010VR\"\u0010\u001f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\b=\u0010'\"\u0004\b5\u0010VR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\b5\u0010)\"\u0004\b.\u0010YR$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010Z\u001a\u0004\bW\u0010[\"\u0004\b.\u0010\\¨\u0006]"}, d2 = {"Lcom/paytmbank/walletnew/RwTuuqnz;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "id", "", "title", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/ZIAa4n;", "Lkotlin/collections/ArrayList;", "topCtaItemList", "Lcom/paytmbank/walletnew/UsJDtbp;", "bottomViewItemList", "", "isWalletLoaderVisible", "minKycCashLoadingExpired", "minKycCashLoadingExpiryDate", "", "totalBalance", "", "Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "subWalletList", "Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;", "Lcom/paytmbank/walletnew/walletlibalias/BaseUserWalletFreezeDetails;", "walletFreezeDetails", "Lcom/paytmbank/walletnew/DUbrP2J$MY3jR;", "Lcom/paytmbank/walletnew/DUbrP2J;", "walletFreezeDetailsNew", "cachedFreezeCode", "cachedKycStatus", "cachedUserState", "", "cachedFreezeStatus", "Lcom/paytmbank/walletnew/WNxFDvX;", "walletFreezeType", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;ZZJLjava/lang/Double;Ljava/util/List;Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;Lcom/paytmbank/walletnew/DUbrP2J$MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/paytmbank/walletnew/WNxFDvX;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "J", "f", "()J", "b", "Ljava/lang/String;", "k", "c", "g", "d", "Ljava/util/ArrayList;", "l", "()Ljava/util/ArrayList;", "setTopCtaItemList", "(Ljava/util/ArrayList;)V", "e", "setBottomViewItemList", "Z", "q", "()Z", "(Z)V", "h", "i", "(J)V", "Ljava/lang/Double;", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "()Ljava/lang/Double;", "(Ljava/lang/Double;)V", "j", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;", "n", "()Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;", "(Lnet/one97/paytm/common/entity/wallet/UserWalletFreezeDetails;)V", "Lcom/paytmbank/walletnew/DUbrP2J$MY3jR;", "o", "()Lcom/paytmbank/walletnew/DUbrP2J$MY3jR;", "(Lcom/paytmbank/walletnew/DUbrP2J$MY3jR;)V", "(Ljava/lang/String;)V", "p", "I", "(I)V", "Lcom/paytmbank/walletnew/WNxFDvX;", "()Lcom/paytmbank/walletnew/WNxFDvX;", "(Lcom/paytmbank/walletnew/WNxFDvX;)V", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AmPaytmBalance extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("id")
    private final long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("image_url")
    private final String imageUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("items")
    private ArrayList<AmCta> topCtaItemList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("viewItems")
    private ArrayList<PaytmBalanceWalletInteropCta> bottomViewItemList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean isWalletLoaderVisible;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean minKycCashLoadingExpired;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public long minKycCashLoadingExpiryDate;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public Double totalBalance;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    public List subWalletList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    public UserWalletFreezeDetails walletFreezeDetails;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    public DUbrP2J.MY3jR walletFreezeDetailsNew;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    public String cachedFreezeCode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    public String cachedKycStatus;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    public String cachedUserState;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    public int cachedFreezeStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    public WNxFDvX walletFreezeType;

    public /* synthetic */ AmPaytmBalance(long j10, String str, String str2, ArrayList arrayList, ArrayList arrayList2, boolean z10, boolean z11, long j11, Double d10, List list, UserWalletFreezeDetails userWalletFreezeDetails, DUbrP2J.MY3jR mY3jR, String str3, String str4, String str5, int i10, WNxFDvX wNxFDvX, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, str2, arrayList, arrayList2, (i11 & 32) != 0 ? false : z10, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? 0L : j11, (i11 & 256) != 0 ? null : d10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : list, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : userWalletFreezeDetails, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : mY3jR, (i11 & 4096) != 0 ? "" : str3, (i11 & 8192) != 0 ? "" : str4, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str5, (32768 & i11) != 0 ? 0 : i10, (i11 & 65536) != 0 ? null : wNxFDvX);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ArrayList getBottomViewItemList() {
        return this.bottomViewItemList;
    }

    public final void b(boolean z10) {
        this.isWalletLoaderVisible = z10;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedUserState = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCachedKycStatus() {
        return this.cachedKycStatus;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCachedUserState() {
        return this.cachedUserState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmPaytmBalance)) {
            return false;
        }
        AmPaytmBalance amPaytmBalance = (AmPaytmBalance) other;
        return this.id == amPaytmBalance.id && Intrinsics.areEqual(this.title, amPaytmBalance.title) && Intrinsics.areEqual(this.imageUrl, amPaytmBalance.imageUrl) && Intrinsics.areEqual(this.topCtaItemList, amPaytmBalance.topCtaItemList) && Intrinsics.areEqual(this.bottomViewItemList, amPaytmBalance.bottomViewItemList) && this.isWalletLoaderVisible == amPaytmBalance.isWalletLoaderVisible && this.minKycCashLoadingExpired == amPaytmBalance.minKycCashLoadingExpired && this.minKycCashLoadingExpiryDate == amPaytmBalance.minKycCashLoadingExpiryDate && Intrinsics.areEqual((Object) this.totalBalance, (Object) amPaytmBalance.totalBalance) && Intrinsics.areEqual(this.subWalletList, amPaytmBalance.subWalletList) && Intrinsics.areEqual(this.walletFreezeDetails, amPaytmBalance.walletFreezeDetails) && Intrinsics.areEqual(this.walletFreezeDetailsNew, amPaytmBalance.walletFreezeDetailsNew) && Intrinsics.areEqual(this.cachedFreezeCode, amPaytmBalance.cachedFreezeCode) && Intrinsics.areEqual(this.cachedKycStatus, amPaytmBalance.cachedKycStatus) && Intrinsics.areEqual(this.cachedUserState, amPaytmBalance.cachedUserState) && this.cachedFreezeStatus == amPaytmBalance.cachedFreezeStatus && this.walletFreezeType == amPaytmBalance.walletFreezeType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getMinKycCashLoadingExpired() {
        return this.minKycCashLoadingExpired;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<AmCta> arrayList = this.topCtaItemList;
        int iHashCode4 = (iHashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<PaytmBalanceWalletInteropCta> arrayList2 = this.bottomViewItemList;
        int iHashCode5 = (((((((iHashCode4 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31) + Boolean.hashCode(this.isWalletLoaderVisible)) * 31) + Boolean.hashCode(this.minKycCashLoadingExpired)) * 31) + Long.hashCode(this.minKycCashLoadingExpiryDate)) * 31;
        Double d10 = this.totalBalance;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        List list = this.subWalletList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        UserWalletFreezeDetails userWalletFreezeDetails = this.walletFreezeDetails;
        int iHashCode8 = (iHashCode7 + (userWalletFreezeDetails == null ? 0 : userWalletFreezeDetails.hashCode())) * 31;
        DUbrP2J.MY3jR mY3jR = this.walletFreezeDetailsNew;
        int iHashCode9 = (((((((((iHashCode8 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31) + this.cachedFreezeCode.hashCode()) * 31) + this.cachedKycStatus.hashCode()) * 31) + this.cachedUserState.hashCode()) * 31) + Integer.hashCode(this.cachedFreezeStatus)) * 31;
        WNxFDvX wNxFDvX = this.walletFreezeType;
        return iHashCode9 + (wNxFDvX != null ? wNxFDvX.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getMinKycCashLoadingExpiryDate() {
        return this.minKycCashLoadingExpiryDate;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getSubWalletList() {
        return this.subWalletList;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ArrayList getTopCtaItemList() {
        return this.topCtaItemList;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final UserWalletFreezeDetails getWalletFreezeDetails() {
        return this.walletFreezeDetails;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final DUbrP2J.MY3jR getWalletFreezeDetailsNew() {
        return this.walletFreezeDetailsNew;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final WNxFDvX getWalletFreezeType() {
        return this.walletFreezeType;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsWalletLoaderVisible() {
        return this.isWalletLoaderVisible;
    }

    public String toString() {
        return "AmPaytmBalance(id=" + this.id + ", title=" + this.title + ", imageUrl=" + this.imageUrl + ", topCtaItemList=" + this.topCtaItemList + ", bottomViewItemList=" + this.bottomViewItemList + ", isWalletLoaderVisible=" + this.isWalletLoaderVisible + ", minKycCashLoadingExpired=" + this.minKycCashLoadingExpired + ", minKycCashLoadingExpiryDate=" + this.minKycCashLoadingExpiryDate + ", totalBalance=" + this.totalBalance + ", subWalletList=" + this.subWalletList + ", walletFreezeDetails=" + this.walletFreezeDetails + ", walletFreezeDetailsNew=" + this.walletFreezeDetailsNew + ", cachedFreezeCode=" + this.cachedFreezeCode + ", cachedKycStatus=" + this.cachedKycStatus + ", cachedUserState=" + this.cachedUserState + ", cachedFreezeStatus=" + this.cachedFreezeStatus + ", walletFreezeType=" + this.walletFreezeType + ")";
    }

    public AmPaytmBalance(long j10, String str, String str2, ArrayList arrayList, ArrayList arrayList2, boolean z10, boolean z11, long j11, Double d10, List list, UserWalletFreezeDetails userWalletFreezeDetails, DUbrP2J.MY3jR mY3jR, String cachedFreezeCode, String cachedKycStatus, String cachedUserState, int i10, WNxFDvX wNxFDvX) {
        Intrinsics.checkNotNullParameter(cachedFreezeCode, "cachedFreezeCode");
        Intrinsics.checkNotNullParameter(cachedKycStatus, "cachedKycStatus");
        Intrinsics.checkNotNullParameter(cachedUserState, "cachedUserState");
        this.id = j10;
        this.title = str;
        this.imageUrl = str2;
        this.topCtaItemList = arrayList;
        this.bottomViewItemList = arrayList2;
        this.isWalletLoaderVisible = z10;
        this.minKycCashLoadingExpired = z11;
        this.minKycCashLoadingExpiryDate = j11;
        this.totalBalance = d10;
        this.subWalletList = list;
        this.walletFreezeDetails = userWalletFreezeDetails;
        this.walletFreezeDetailsNew = mY3jR;
        this.cachedFreezeCode = cachedFreezeCode;
        this.cachedKycStatus = cachedKycStatus;
        this.cachedUserState = cachedUserState;
        this.cachedFreezeStatus = i10;
        this.walletFreezeType = wNxFDvX;
    }

    public final void a(boolean z10) {
        this.minKycCashLoadingExpired = z10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCachedFreezeCode() {
        return this.cachedFreezeCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCachedFreezeStatus() {
        return this.cachedFreezeStatus;
    }

    public final void a(long j10) {
        this.minKycCashLoadingExpiryDate = j10;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedKycStatus = str;
    }

    public final void a(Double d10) {
        this.totalBalance = d10;
    }

    public final void a(List list) {
        this.subWalletList = list;
    }

    public final void a(UserWalletFreezeDetails userWalletFreezeDetails) {
        this.walletFreezeDetails = userWalletFreezeDetails;
    }

    public final void a(DUbrP2J.MY3jR mY3jR) {
        this.walletFreezeDetailsNew = mY3jR;
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cachedFreezeCode = str;
    }

    public final void a(int i10) {
        this.cachedFreezeStatus = i10;
    }

    public final void a(WNxFDvX wNxFDvX) {
        this.walletFreezeType = wNxFDvX;
    }
}
