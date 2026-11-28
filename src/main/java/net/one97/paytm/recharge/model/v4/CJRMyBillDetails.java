package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bHÆ\u0003J=\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR*\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRMyBillDetails;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "pdfUrl", "", "isWebView", "", "imageUrls", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;ZLjava/util/ArrayList;)V", "getPdfUrl", "()Ljava/lang/String;", "()Z", "getImageUrls", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRMyBillDetails extends IJRPaytmDataModel {

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private final ArrayList<String> imageUrls;

    @SerializedName("isWebView")
    private final boolean isWebView;

    @SerializedName("pdfUrl")
    private final String pdfUrl;

    public CJRMyBillDetails() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRMyBillDetails copy$default(CJRMyBillDetails cJRMyBillDetails, String str, boolean z10, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRMyBillDetails.pdfUrl;
        }
        if ((i10 & 2) != 0) {
            z10 = cJRMyBillDetails.isWebView;
        }
        if ((i10 & 4) != 0) {
            arrayList = cJRMyBillDetails.imageUrls;
        }
        return cJRMyBillDetails.copy(str, z10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPdfUrl() {
        return this.pdfUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsWebView() {
        return this.isWebView;
    }

    public final ArrayList<String> component3() {
        return this.imageUrls;
    }

    public final CJRMyBillDetails copy(String pdfUrl, boolean isWebView, ArrayList<String> imageUrls) {
        return new CJRMyBillDetails(pdfUrl, isWebView, imageUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRMyBillDetails)) {
            return false;
        }
        CJRMyBillDetails cJRMyBillDetails = (CJRMyBillDetails) other;
        return Intrinsics.areEqual(this.pdfUrl, cJRMyBillDetails.pdfUrl) && this.isWebView == cJRMyBillDetails.isWebView && Intrinsics.areEqual(this.imageUrls, cJRMyBillDetails.imageUrls);
    }

    public final ArrayList<String> getImageUrls() {
        return this.imageUrls;
    }

    public final String getPdfUrl() {
        return this.pdfUrl;
    }

    public int hashCode() {
        String str = this.pdfUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isWebView)) * 31;
        ArrayList<String> arrayList = this.imageUrls;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final boolean isWebView() {
        return this.isWebView;
    }

    public String toString() {
        return "CJRMyBillDetails(pdfUrl=" + this.pdfUrl + ", isWebView=" + this.isWebView + ", imageUrls=" + this.imageUrls + ")";
    }

    public /* synthetic */ CJRMyBillDetails(String str, boolean z10, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : arrayList);
    }

    public CJRMyBillDetails(String str, boolean z10, ArrayList<String> arrayList) {
        this.pdfUrl = str;
        this.isWebView = z10;
        this.imageUrls = arrayList;
    }
}
