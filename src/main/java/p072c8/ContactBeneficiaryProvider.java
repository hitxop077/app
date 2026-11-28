package p072c8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: c8.LzHtV, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001e\u0010\u0007\u001a\u001a\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0005j\f\u0012\b\u0012\u00060\u0001j\u0002`\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R,\u0010\u0007\u001a\u001a\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0005j\f\u0012\b\u0012\u00060\u0001j\u0002`\u0002`\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R:\u0010\u001c\u001a\u001a\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0005j\f\u0012\b\u0012\u00060\u0001j\u0002`\u0002`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lc8/LzHtV;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PIJRDataModel;", "", "isMore", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "data", "<init>", "(ZLjava/util/LinkedHashSet;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Z", "b", "Ljava/util/LinkedHashSet;", "c", "()Ljava/util/LinkedHashSet;", "setBeneficiariesList", "(Ljava/util/LinkedHashSet;)V", "beneficiariesList", "d", "isLoadMore", "()Z", "setLoadMore", "(Z)V", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContactBeneficiaryProvider implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isMore")
    private final boolean isMore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("data")
    private final LinkedHashSet<IJRDataModel> data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("beneficiariesList")
    private LinkedHashSet<IJRDataModel> beneficiariesList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isLoadMore")
    private boolean isLoadMore;

    public ContactBeneficiaryProvider(boolean z10, LinkedHashSet data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.isMore = z10;
        this.data = data;
        this.beneficiariesList = data;
        this.isLoadMore = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LinkedHashSet getBeneficiariesList() {
        return this.beneficiariesList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactBeneficiaryProvider)) {
            return false;
        }
        ContactBeneficiaryProvider contactBeneficiaryProvider = (ContactBeneficiaryProvider) other;
        return this.isMore == contactBeneficiaryProvider.isMore && Intrinsics.areEqual(this.data, contactBeneficiaryProvider.data);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isMore) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "ContactBeneficiaryProvider(isMore=" + this.isMore + ", data=" + this.data + ")";
    }
}
