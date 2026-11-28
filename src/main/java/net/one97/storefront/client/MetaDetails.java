package net.one97.storefront.client;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/client/MetaDetails;", "", "verticalIdentifier", "", "<init>", "(Ljava/lang/String;)V", "cornerRadii", "", "(Ljava/lang/String;Ljava/lang/Float;)V", "getVerticalIdentifier", "()Ljava/lang/String;", "setVerticalIdentifier", "getCornerRadii", "()Ljava/lang/Float;", "setCornerRadii", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "darkModeEnabled", "", "getDarkModeEnabled", "()Z", "setDarkModeEnabled", "(Z)V", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetaDetails {
    public static final int $stable = 8;
    private Float cornerRadii;
    private boolean darkModeEnabled;
    private String verticalIdentifier;

    public MetaDetails(String str) {
        this.verticalIdentifier = str;
    }

    public static /* synthetic */ MetaDetails copy$default(MetaDetails metaDetails, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = metaDetails.verticalIdentifier;
        }
        return metaDetails.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVerticalIdentifier() {
        return this.verticalIdentifier;
    }

    public final MetaDetails copy(String verticalIdentifier) {
        return new MetaDetails(verticalIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MetaDetails) && Intrinsics.areEqual(this.verticalIdentifier, ((MetaDetails) other).verticalIdentifier);
    }

    public final Float getCornerRadii() {
        return this.cornerRadii;
    }

    public final boolean getDarkModeEnabled() {
        return this.darkModeEnabled;
    }

    public final String getVerticalIdentifier() {
        return this.verticalIdentifier;
    }

    public int hashCode() {
        String str = this.verticalIdentifier;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setCornerRadii(Float f10) {
        this.cornerRadii = f10;
    }

    public final void setDarkModeEnabled(boolean z10) {
        this.darkModeEnabled = z10;
    }

    public final void setVerticalIdentifier(String str) {
        this.verticalIdentifier = str;
    }

    public String toString() {
        return "MetaDetails(verticalIdentifier=" + this.verticalIdentifier + ")";
    }

    public MetaDetails(String str, Float f10) {
        this(str);
        this.cornerRadii = f10;
    }
}
