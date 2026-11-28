package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.S8cdo, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b\u0018\u0010#R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b$\u0010\u001fR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b\u0018\u0010(¨\u0006)"}, d2 = {"Lcom/paytmbank/walletnew/S8cdo;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "id", "", "title", "", "showShimmerLoader", "cardImageURL", "", "Lcom/paytmbank/walletnew/f;", "walletCards", "<init>", "(JLjava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "J", "b", "()J", "Ljava/lang/String;", "d", "setTitle", "(Ljava/lang/String;)V", "c", "Z", "()Z", "(Z)V", "setCardImageURL", "e", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletTransitCardItem extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("id")
    private final long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public boolean showShimmerLoader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public String cardImageURL;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public List walletCards;

    public /* synthetic */ WalletTransitCardItem(long j10, String str, boolean z10, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? new ArrayList() : list);
    }

    public final void a(boolean z10) {
        this.showShimmerLoader = z10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getShowShimmerLoader() {
        return this.showShimmerLoader;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getWalletCards() {
        return this.walletCards;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletTransitCardItem)) {
            return false;
        }
        WalletTransitCardItem walletTransitCardItem = (WalletTransitCardItem) other;
        return this.id == walletTransitCardItem.id && Intrinsics.areEqual(this.title, walletTransitCardItem.title) && this.showShimmerLoader == walletTransitCardItem.showShimmerLoader && Intrinsics.areEqual(this.cardImageURL, walletTransitCardItem.cardImageURL) && Intrinsics.areEqual(this.walletCards, walletTransitCardItem.walletCards);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.showShimmerLoader)) * 31) + this.cardImageURL.hashCode()) * 31) + this.walletCards.hashCode();
    }

    public String toString() {
        return "WalletTransitCardItem(id=" + this.id + ", title=" + this.title + ", showShimmerLoader=" + this.showShimmerLoader + ", cardImageURL=" + this.cardImageURL + ", walletCards=" + this.walletCards + ")";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCardImageURL() {
        return this.cardImageURL;
    }

    public WalletTransitCardItem(long j10, String title, boolean z10, String cardImageURL, List walletCards) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cardImageURL, "cardImageURL");
        Intrinsics.checkNotNullParameter(walletCards, "walletCards");
        this.id = j10;
        this.title = title;
        this.showShimmerLoader = z10;
        this.cardImageURL = cardImageURL;
        this.walletCards = walletCards;
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.walletCards = list;
    }
}
