package net.one97.paytm.common.entity.pd;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/common/entity/pd/SuggestedPayeeData;", "", "name", "", "photo", "deeplink", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getPhoto", "getDeeplink", "getSource", "nameInitials", "getNameInitials", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuggestedPayeeData {
    private final String deeplink;
    private final String name;
    private final String nameInitials;
    private final String photo;
    private final String source;

    public SuggestedPayeeData(String name, String str, String deeplink, String source) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(source, "source");
        this.name = name;
        this.photo = str;
        this.deeplink = deeplink;
        this.source = source;
        String strYeAakhkZ = Lx1jI.yeAakhkZ(name);
        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
        this.nameInitials = strYeAakhkZ;
    }

    public static /* synthetic */ SuggestedPayeeData copy$default(SuggestedPayeeData suggestedPayeeData, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = suggestedPayeeData.name;
        }
        if ((i10 & 2) != 0) {
            str2 = suggestedPayeeData.photo;
        }
        if ((i10 & 4) != 0) {
            str3 = suggestedPayeeData.deeplink;
        }
        if ((i10 & 8) != 0) {
            str4 = suggestedPayeeData.source;
        }
        return suggestedPayeeData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final SuggestedPayeeData copy(String name, String photo, String deeplink, String source) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(source, "source");
        return new SuggestedPayeeData(name, photo, deeplink, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedPayeeData)) {
            return false;
        }
        SuggestedPayeeData suggestedPayeeData = (SuggestedPayeeData) other;
        return Intrinsics.areEqual(this.name, suggestedPayeeData.name) && Intrinsics.areEqual(this.photo, suggestedPayeeData.photo) && Intrinsics.areEqual(this.deeplink, suggestedPayeeData.deeplink) && Intrinsics.areEqual(this.source, suggestedPayeeData.source);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameInitials() {
        return this.nameInitials;
    }

    public final String getPhoto() {
        return this.photo;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.photo;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deeplink.hashCode()) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "SuggestedPayeeData(name=" + this.name + ", photo=" + this.photo + ", deeplink=" + this.deeplink + ", source=" + this.source + ")";
    }
}
