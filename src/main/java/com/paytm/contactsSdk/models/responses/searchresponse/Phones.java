package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/Phones;", "", "primaryMobile", "", "secondaryMobile", "", "(Ljava/lang/String;Ljava/util/List;)V", "getPrimaryMobile", "()Ljava/lang/String;", "getSecondaryMobile", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Phones {
    private final String primaryMobile;
    private final List<String> secondaryMobile;

    public Phones(String primaryMobile, List<String> secondaryMobile) {
        Intrinsics.checkNotNullParameter(primaryMobile, "primaryMobile");
        Intrinsics.checkNotNullParameter(secondaryMobile, "secondaryMobile");
        this.primaryMobile = primaryMobile;
        this.secondaryMobile = secondaryMobile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Phones copy$default(Phones phones, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = phones.primaryMobile;
        }
        if ((i10 & 2) != 0) {
            list = phones.secondaryMobile;
        }
        return phones.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryMobile() {
        return this.primaryMobile;
    }

    public final List<String> component2() {
        return this.secondaryMobile;
    }

    public final Phones copy(String primaryMobile, List<String> secondaryMobile) {
        Intrinsics.checkNotNullParameter(primaryMobile, "primaryMobile");
        Intrinsics.checkNotNullParameter(secondaryMobile, "secondaryMobile");
        return new Phones(primaryMobile, secondaryMobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Phones)) {
            return false;
        }
        Phones phones = (Phones) other;
        return Intrinsics.areEqual(this.primaryMobile, phones.primaryMobile) && Intrinsics.areEqual(this.secondaryMobile, phones.secondaryMobile);
    }

    public final String getPrimaryMobile() {
        return this.primaryMobile;
    }

    public final List<String> getSecondaryMobile() {
        return this.secondaryMobile;
    }

    public int hashCode() {
        return this.secondaryMobile.hashCode() + (this.primaryMobile.hashCode() * 31);
    }

    public String toString() {
        return "Phones(primaryMobile=" + this.primaryMobile + ", secondaryMobile=" + this.secondaryMobile + ")";
    }
}
