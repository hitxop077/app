package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.f, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00060\u0001j\u0002`\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u001b\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010%\u001a\u0004\b\u001b\u0010&\"\u0004\b\u001b\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b \u0010\u0012\"\u0004\b)\u0010\u001f¨\u0006*"}, d2 = {"Lcom/paytmbank/walletnew/f;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "type", "Lcom/paytmbank/walletnew/THffL;", "vdc", "Lcom/paytmbank/walletnew/AQgXmd6m;", "cardState", "listOfCardsResponse", "<init>", "(Ljava/lang/String;Lcom/paytmbank/walletnew/THffL;Lcom/paytmbank/walletnew/AQgXmd6m;Ljava/lang/String;)V", "response", "Lcom/google/gson/Gson;", "gson", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "b", "Lcom/paytmbank/walletnew/THffL;", "c", "()Lcom/paytmbank/walletnew/THffL;", "(Lcom/paytmbank/walletnew/THffL;)V", "Lcom/paytmbank/walletnew/AQgXmd6m;", "()Lcom/paytmbank/walletnew/AQgXmd6m;", "(Lcom/paytmbank/walletnew/AQgXmd6m;)V", "d", "setListOfCardsResponse", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AMWalletCard extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("type")
    private String type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("vdc")
    private AMWalletCardDetails vdc;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public AQgXmd6m cardState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public String listOfCardsResponse;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.f$a */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001¨\u0006\u0005"}, d2 = {"com/paytmbank/walletnew/f$a", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/f;", "Lkotlin/collections/ArrayList;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<ArrayList<AMWalletCard>> {
    }

    public AMWalletCard() {
        this(null, null, null, null, 15, null);
    }

    public final void a(AMWalletCardDetails aMWalletCardDetails) {
        this.vdc = aMWalletCardDetails;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getListOfCardsResponse() {
        return this.listOfCardsResponse;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AMWalletCardDetails getVdc() {
        return this.vdc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMWalletCard)) {
            return false;
        }
        AMWalletCard aMWalletCard = (AMWalletCard) other;
        return Intrinsics.areEqual(this.type, aMWalletCard.type) && Intrinsics.areEqual(this.vdc, aMWalletCard.vdc) && this.cardState == aMWalletCard.cardState && Intrinsics.areEqual(this.listOfCardsResponse, aMWalletCard.listOfCardsResponse);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AMWalletCardDetails aMWalletCardDetails = this.vdc;
        int iHashCode2 = (iHashCode + (aMWalletCardDetails == null ? 0 : aMWalletCardDetails.hashCode())) * 31;
        AQgXmd6m aQgXmd6m = this.cardState;
        int iHashCode3 = (iHashCode2 + (aQgXmd6m == null ? 0 : aQgXmd6m.hashCode())) * 31;
        String str2 = this.listOfCardsResponse;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String response, Gson gson) {
        if (response == null || response.length() == 0) {
            return new AMWalletCard(null, null, null, null, 15, null);
        }
        if (gson == null) {
            try {
                gson = new Gson();
            } catch (Exception e10) {
                e10.printStackTrace();
                return new AMWalletCard(null, null, null, null, 15, null);
            }
        }
        Object objFromJson = gson.fromJson(response, new a().getType());
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.ArrayList<com.paytmbank.walletnew.walletaddmoney.walletcard.models.AMWalletCard>");
        Object objFirst = CollectionsKt.first((List<? extends Object>) objFromJson);
        ((AMWalletCard) objFirst).listOfCardsResponse = response;
        return (PBNetworkDataModel) objFirst;
    }

    public String toString() {
        return "AMWalletCard(type=" + this.type + ", vdc=" + this.vdc + ", cardState=" + this.cardState + ", listOfCardsResponse=" + this.listOfCardsResponse + ")";
    }

    public /* synthetic */ AMWalletCard(String str, AMWalletCardDetails aMWalletCardDetails, AQgXmd6m aQgXmd6m, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aMWalletCardDetails, (i10 & 4) != 0 ? null : aQgXmd6m, (i10 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AQgXmd6m getCardState() {
        return this.cardState;
    }

    public AMWalletCard(String str, AMWalletCardDetails aMWalletCardDetails, AQgXmd6m aQgXmd6m, String str2) {
        this.type = str;
        this.vdc = aMWalletCardDetails;
        this.cardState = aQgXmd6m;
        this.listOfCardsResponse = str2;
    }

    public final void a(AQgXmd6m aQgXmd6m) {
        this.cardState = aQgXmd6m;
    }
}
