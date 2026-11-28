package net.one97.paytm.ups.db;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0003H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J=\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lnet/one97/paytm/ups/db/ConsentItem;", "", "consentKey", "", "consentValue", "syncedWithServer", "", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "syncTimestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;J)V", "getConsentKey", "()Ljava/lang/String;", "setConsentKey", "(Ljava/lang/String;)V", "getConsentValue", "setConsentValue", "getSyncedWithServer", "()Z", "setSyncedWithServer", "(Z)V", "getVerticalId", "setVerticalId", "getSyncTimestamp", "()J", "setSyncTimestamp", "(J)V", "toString", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentItem {

    @SerializedName("consentKey")
    private String consentKey;

    @SerializedName("value")
    private String consentValue;

    @SerializedName("syncTimestamp")
    private long syncTimestamp;

    @SerializedName("syncedWithServer")
    private boolean syncedWithServer;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    private String verticalId;

    public ConsentItem(String consentKey, String str, boolean z10, String verticalId, long j10) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.consentKey = consentKey;
        this.consentValue = str;
        this.syncedWithServer = z10;
        this.verticalId = verticalId;
        this.syncTimestamp = j10;
    }

    public static /* synthetic */ ConsentItem copy$default(ConsentItem consentItem, String str, String str2, boolean z10, String str3, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentItem.consentKey;
        }
        if ((i10 & 2) != 0) {
            str2 = consentItem.consentValue;
        }
        if ((i10 & 4) != 0) {
            z10 = consentItem.syncedWithServer;
        }
        if ((i10 & 8) != 0) {
            str3 = consentItem.verticalId;
        }
        if ((i10 & 16) != 0) {
            j10 = consentItem.syncTimestamp;
        }
        long j11 = j10;
        return consentItem.copy(str, str2, z10, str3, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConsentKey() {
        return this.consentKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConsentValue() {
        return this.consentValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSyncedWithServer() {
        return this.syncedWithServer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSyncTimestamp() {
        return this.syncTimestamp;
    }

    public final ConsentItem copy(String consentKey, String consentValue, boolean syncedWithServer, String verticalId, long syncTimestamp) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new ConsentItem(consentKey, consentValue, syncedWithServer, verticalId, syncTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentItem)) {
            return false;
        }
        ConsentItem consentItem = (ConsentItem) other;
        return Intrinsics.areEqual(this.consentKey, consentItem.consentKey) && Intrinsics.areEqual(this.consentValue, consentItem.consentValue) && this.syncedWithServer == consentItem.syncedWithServer && Intrinsics.areEqual(this.verticalId, consentItem.verticalId) && this.syncTimestamp == consentItem.syncTimestamp;
    }

    public final String getConsentKey() {
        return this.consentKey;
    }

    public final String getConsentValue() {
        return this.consentValue;
    }

    public final long getSyncTimestamp() {
        return this.syncTimestamp;
    }

    public final boolean getSyncedWithServer() {
        return this.syncedWithServer;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        int iHashCode = this.consentKey.hashCode() * 31;
        String str = this.consentValue;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.syncedWithServer)) * 31) + this.verticalId.hashCode()) * 31) + Long.hashCode(this.syncTimestamp);
    }

    public final void setConsentKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.consentKey = str;
    }

    public final void setConsentValue(String str) {
        this.consentValue = str;
    }

    public final void setSyncTimestamp(long j10) {
        this.syncTimestamp = j10;
    }

    public final void setSyncedWithServer(boolean z10) {
        this.syncedWithServer = z10;
    }

    public final void setVerticalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verticalId = str;
    }

    public String toString() {
        return "Key Name " + this.consentKey + " Value = " + this.consentValue;
    }

    public /* synthetic */ ConsentItem(String str, String str2, boolean z10, String str3, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, (i10 & 8) != 0 ? "-1" : str3, (i10 & 16) != 0 ? new Date().getTime() : j10);
    }
}
