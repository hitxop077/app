package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/Meta;", "", "extendedInfo", "Lcom/paytm/contactsSdk/models/responses/searchresponse/ExtendedInfo;", "(Lcom/paytm/contactsSdk/models/responses/searchresponse/ExtendedInfo;)V", "getExtendedInfo", "()Lcom/paytm/contactsSdk/models/responses/searchresponse/ExtendedInfo;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Meta {
    private final ExtendedInfo extendedInfo;

    public Meta(ExtendedInfo extendedInfo) {
        Intrinsics.checkNotNullParameter(extendedInfo, "extendedInfo");
        this.extendedInfo = extendedInfo;
    }

    public static /* synthetic */ Meta copy$default(Meta meta, ExtendedInfo extendedInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            extendedInfo = meta.extendedInfo;
        }
        return meta.copy(extendedInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public final Meta copy(ExtendedInfo extendedInfo) {
        Intrinsics.checkNotNullParameter(extendedInfo, "extendedInfo");
        return new Meta(extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Meta) && Intrinsics.areEqual(this.extendedInfo, ((Meta) other).extendedInfo);
    }

    public final ExtendedInfo getExtendedInfo() {
        return this.extendedInfo;
    }

    public int hashCode() {
        return this.extendedInfo.hashCode();
    }

    public String toString() {
        return "Meta(extendedInfo=" + this.extendedInfo + ")";
    }
}
