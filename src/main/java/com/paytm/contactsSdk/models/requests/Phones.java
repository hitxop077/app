package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0003J/\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/Phones;", "", "primaryMobile", "", "secondaryMobile", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getPrimaryMobile", "()Ljava/lang/String;", "getSecondaryMobile", "()Ljava/util/ArrayList;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Phones {
    private final String primaryMobile;
    private final ArrayList<String> secondaryMobile;

    public Phones(String str, ArrayList<String> secondaryMobile) {
        Intrinsics.checkNotNullParameter(secondaryMobile, "secondaryMobile");
        this.primaryMobile = str;
        this.secondaryMobile = secondaryMobile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Phones copy$default(Phones phones, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = phones.primaryMobile;
        }
        if ((i10 & 2) != 0) {
            arrayList = phones.secondaryMobile;
        }
        return phones.copy(str, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryMobile() {
        return this.primaryMobile;
    }

    public final ArrayList<String> component2() {
        return this.secondaryMobile;
    }

    public final Phones copy(String primaryMobile, ArrayList<String> secondaryMobile) {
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

    public final ArrayList<String> getSecondaryMobile() {
        return this.secondaryMobile;
    }

    public int hashCode() {
        String str = this.primaryMobile;
        return this.secondaryMobile.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "Phones(primaryMobile=" + this.primaryMobile + ", secondaryMobile=" + this.secondaryMobile + ")";
    }
}
