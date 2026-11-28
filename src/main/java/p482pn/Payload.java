package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p146en.AAnYcst;

/* JADX INFO: renamed from: pn.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J`\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010\u001cJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0013R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010.R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u00104R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010.¨\u00067"}, d2 = {"Lpn/HicDZW;", "Lpn/JQAVH;", "", "idDeviceSmsDb", "smsBody", "", "smsDateTime", "smsSenderID", "smsReceiver", "smsOperator", "", "smsRecSubId", "smsId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Len/AAnYcst;", "toUploadEntity", "()Len/AAnYcst;", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "()I", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lpn/HicDZW;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIdDeviceSmsDb", "getSmsBody", "J", "getSmsDateTime", "getSmsSenderID", "getSmsReceiver", "setSmsReceiver", "(Ljava/lang/String;)V", "getSmsOperator", "setSmsOperator", "I", "getSmsRecSubId", "setSmsRecSubId", "(I)V", "getSmsId", "setSmsId", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Payload extends JQAVH {

    @SerializedName("idDeviceSmsDb")
    private final transient String idDeviceSmsDb;

    /* JADX INFO: renamed from: smsBody, reason: from kotlin metadata and from toString */
    @SerializedName("smsBody")
    private final String ismsBody;

    @SerializedName("smsDateTime")
    private final long smsDateTime;

    @SerializedName("smsId")
    private String smsId;

    @SerializedName("smsOperator")
    private String smsOperator;

    @SerializedName("smsRecSubId")
    private int smsRecSubId;

    @SerializedName("smsReceiver")
    private String smsReceiver;

    @SerializedName("smsSenderID")
    private final String smsSenderID;

    public Payload(String idDeviceSmsDb, String smsBody, long j10, String smsSenderID, String smsReceiver, String smsOperator, int i10, String smsId) {
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(smsSenderID, "smsSenderID");
        Intrinsics.checkNotNullParameter(smsReceiver, "smsReceiver");
        Intrinsics.checkNotNullParameter(smsOperator, "smsOperator");
        Intrinsics.checkNotNullParameter(smsId, "smsId");
        this.idDeviceSmsDb = idDeviceSmsDb;
        this.ismsBody = smsBody;
        this.smsDateTime = j10;
        this.smsSenderID = smsSenderID;
        this.smsReceiver = smsReceiver;
        this.smsOperator = smsOperator;
        this.smsRecSubId = i10;
        this.smsId = smsId;
    }

    public static /* synthetic */ Payload copy$default(Payload payload, String str, String str2, long j10, String str3, String str4, String str5, int i10, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = payload.idDeviceSmsDb;
        }
        if ((i11 & 2) != 0) {
            str2 = payload.ismsBody;
        }
        if ((i11 & 4) != 0) {
            j10 = payload.smsDateTime;
        }
        if ((i11 & 8) != 0) {
            str3 = payload.smsSenderID;
        }
        if ((i11 & 16) != 0) {
            str4 = payload.smsReceiver;
        }
        if ((i11 & 32) != 0) {
            str5 = payload.smsOperator;
        }
        if ((i11 & 64) != 0) {
            i10 = payload.smsRecSubId;
        }
        if ((i11 & 128) != 0) {
            str6 = payload.smsId;
        }
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        long j11 = j10;
        return payload.copy(str, str2, j11, str9, str4, str8, i10, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdDeviceSmsDb() {
        return this.idDeviceSmsDb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIsmsBody() {
        return this.ismsBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSmsDateTime() {
        return this.smsDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSmsReceiver() {
        return this.smsReceiver;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSmsOperator() {
        return this.smsOperator;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSmsRecSubId() {
        return this.smsRecSubId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSmsId() {
        return this.smsId;
    }

    public final Payload copy(String idDeviceSmsDb, String smsBody, long smsDateTime, String smsSenderID, String smsReceiver, String smsOperator, int smsRecSubId, String smsId) {
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(smsSenderID, "smsSenderID");
        Intrinsics.checkNotNullParameter(smsReceiver, "smsReceiver");
        Intrinsics.checkNotNullParameter(smsOperator, "smsOperator");
        Intrinsics.checkNotNullParameter(smsId, "smsId");
        return new Payload(idDeviceSmsDb, smsBody, smsDateTime, smsSenderID, smsReceiver, smsOperator, smsRecSubId, smsId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) other;
        return Intrinsics.areEqual(this.idDeviceSmsDb, payload.idDeviceSmsDb) && Intrinsics.areEqual(this.ismsBody, payload.ismsBody) && this.smsDateTime == payload.smsDateTime && Intrinsics.areEqual(this.smsSenderID, payload.smsSenderID) && Intrinsics.areEqual(this.smsReceiver, payload.smsReceiver) && Intrinsics.areEqual(this.smsOperator, payload.smsOperator) && this.smsRecSubId == payload.smsRecSubId && Intrinsics.areEqual(this.smsId, payload.smsId);
    }

    public final String getIdDeviceSmsDb() {
        return this.idDeviceSmsDb;
    }

    public final String getSmsBody() {
        return this.ismsBody;
    }

    public final long getSmsDateTime() {
        return this.smsDateTime;
    }

    public final String getSmsId() {
        return this.smsId;
    }

    public final String getSmsOperator() {
        return this.smsOperator;
    }

    public final int getSmsRecSubId() {
        return this.smsRecSubId;
    }

    public final String getSmsReceiver() {
        return this.smsReceiver;
    }

    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    public int hashCode() {
        return (((((((((((((this.idDeviceSmsDb.hashCode() * 31) + this.ismsBody.hashCode()) * 31) + Long.hashCode(this.smsDateTime)) * 31) + this.smsSenderID.hashCode()) * 31) + this.smsReceiver.hashCode()) * 31) + this.smsOperator.hashCode()) * 31) + Integer.hashCode(this.smsRecSubId)) * 31) + this.smsId.hashCode();
    }

    public final void setSmsId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.smsId = str;
    }

    public final void setSmsOperator(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.smsOperator = str;
    }

    public final void setSmsRecSubId(int i10) {
        this.smsRecSubId = i10;
    }

    public final void setSmsReceiver(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.smsReceiver = str;
    }

    public String toString() {
        return "Payload(ismsBody='" + this.ismsBody + "', smsDateTime=" + this.smsDateTime + ", smsSenderID='" + this.smsSenderID + "', smsReceiver='" + this.smsReceiver + "')";
    }

    public final AAnYcst toUploadEntity() {
        return new AAnYcst(this.idDeviceSmsDb, this.ismsBody, this.smsDateTime, this.smsSenderID, this.smsReceiver, this.smsOperator, this.smsRecSubId, this.smsId);
    }
}
