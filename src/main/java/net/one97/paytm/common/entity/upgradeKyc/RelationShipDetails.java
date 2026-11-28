package net.one97.paytm.common.entity.upgradeKyc;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/common/entity/upgradeKyc/RelationShipDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "relationShip", "", SFMiYa.KEY_SIGN_UP_FIRST_NAME, "action", SFMiYa.KEY_SIGN_UP_LAST_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRelationShip", "()Ljava/lang/String;", "setRelationShip", "(Ljava/lang/String;)V", "getFirstName", "setFirstName", "getAction", "setAction", "getLastName", "setLastName", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RelationShipDetails implements IJRDataModel {

    @SerializedName("action")
    private String action;

    @SerializedName(SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private String firstName;

    @SerializedName(SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private String lastName;

    @SerializedName("relationShip")
    private String relationShip;

    public RelationShipDetails() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RelationShipDetails copy$default(RelationShipDetails relationShipDetails, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = relationShipDetails.relationShip;
        }
        if ((i10 & 2) != 0) {
            str2 = relationShipDetails.firstName;
        }
        if ((i10 & 4) != 0) {
            str3 = relationShipDetails.action;
        }
        if ((i10 & 8) != 0) {
            str4 = relationShipDetails.lastName;
        }
        return relationShipDetails.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRelationShip() {
        return this.relationShip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final RelationShipDetails copy(String relationShip, String firstName, String action, String lastName) {
        return new RelationShipDetails(relationShip, firstName, action, lastName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RelationShipDetails)) {
            return false;
        }
        RelationShipDetails relationShipDetails = (RelationShipDetails) other;
        return Intrinsics.areEqual(this.relationShip, relationShipDetails.relationShip) && Intrinsics.areEqual(this.firstName, relationShipDetails.firstName) && Intrinsics.areEqual(this.action, relationShipDetails.action) && Intrinsics.areEqual(this.lastName, relationShipDetails.lastName);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getRelationShip() {
        return this.relationShip;
    }

    public int hashCode() {
        String str = this.relationShip;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.action;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final void setRelationShip(String str) {
        this.relationShip = str;
    }

    public String toString() {
        return "RelationShipDetails(relationShip=" + this.relationShip + ", firstName=" + this.firstName + ", action=" + this.action + ", lastName=" + this.lastName + ")";
    }

    public RelationShipDetails(String str, String str2, String str3, String str4) {
        this.relationShip = str;
        this.firstName = str2;
        this.action = str3;
        this.lastName = str4;
    }

    public /* synthetic */ RelationShipDetails(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
