package com.paytm.contactsSdk.models.responses.searchresponse;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "statusInfo", "Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchStatusInfo;", "response", "Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichmentContactResponse;", "requestId", "", "(Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchStatusInfo;Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichmentContactResponse;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getResponse", "()Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichmentContactResponse;", "getStatusInfo", "()Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchStatusInfo;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SearchContactResponse extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("response")
    private final EnrichmentContactResponse response;

    @SerializedName("statusInfo")
    private final SearchStatusInfo statusInfo;

    public SearchContactResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SearchContactResponse copy$default(SearchContactResponse searchContactResponse, SearchStatusInfo searchStatusInfo, EnrichmentContactResponse enrichmentContactResponse, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            searchStatusInfo = searchContactResponse.statusInfo;
        }
        if ((i10 & 2) != 0) {
            enrichmentContactResponse = searchContactResponse.response;
        }
        if ((i10 & 4) != 0) {
            str = searchContactResponse.requestId;
        }
        return searchContactResponse.copy(searchStatusInfo, enrichmentContactResponse, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SearchStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnrichmentContactResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final SearchContactResponse copy(SearchStatusInfo statusInfo, EnrichmentContactResponse response, String requestId) {
        return new SearchContactResponse(statusInfo, response, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContactResponse)) {
            return false;
        }
        SearchContactResponse searchContactResponse = (SearchContactResponse) other;
        return Intrinsics.areEqual(this.statusInfo, searchContactResponse.statusInfo) && Intrinsics.areEqual(this.response, searchContactResponse.response) && Intrinsics.areEqual(this.requestId, searchContactResponse.requestId);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final EnrichmentContactResponse getResponse() {
        return this.response;
    }

    public final SearchStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        SearchStatusInfo searchStatusInfo = this.statusInfo;
        int iHashCode = (searchStatusInfo == null ? 0 : searchStatusInfo.hashCode()) * 31;
        EnrichmentContactResponse enrichmentContactResponse = this.response;
        int iHashCode2 = (iHashCode + (enrichmentContactResponse == null ? 0 : enrichmentContactResponse.hashCode())) * 31;
        String str = this.requestId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SearchContactResponse(statusInfo=" + this.statusInfo + ", response=" + this.response + ", requestId=" + this.requestId + ")";
    }

    public /* synthetic */ SearchContactResponse(SearchStatusInfo searchStatusInfo, EnrichmentContactResponse enrichmentContactResponse, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : searchStatusInfo, (i10 & 2) != 0 ? null : enrichmentContactResponse, (i10 & 4) != 0 ? null : str);
    }

    public SearchContactResponse(SearchStatusInfo searchStatusInfo, EnrichmentContactResponse enrichmentContactResponse, String str) {
        this.statusInfo = searchStatusInfo;
        this.response = enrichmentContactResponse;
        this.requestId = str;
    }
}
