package p146en;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p482pn.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0019R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0019¨\u0006#"}, d2 = {"Len/AAnYcst;", "Lpn/JQAVH;", "", "idDeviceSmsDb", "smsBody", "", "smsDateTime", "smsSenderID", "smsReceiver", "smsOperator", "", "smsRecSubId", "smsId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getIdDeviceSmsDb", "()Ljava/lang/String;", "getSmsBody", "J", "getSmsDateTime", "()J", "getSmsSenderID", "getSmsReceiver", "setSmsReceiver", "(Ljava/lang/String;)V", "getSmsOperator", "setSmsOperator", "I", "getSmsRecSubId", "()I", "setSmsRecSubId", "(I)V", "getSmsId", "setSmsId", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AAnYcst extends JQAVH {

    @SerializedName("idDeviceSmsDb")
    private final transient String idDeviceSmsDb;

    @SerializedName("smsBody")
    private final String smsBody;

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

    public AAnYcst(String idDeviceSmsDb, String smsBody, long j10, String smsSenderID, String smsReceiver, String smsOperator, int i10, String smsId) {
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(smsSenderID, "smsSenderID");
        Intrinsics.checkNotNullParameter(smsReceiver, "smsReceiver");
        Intrinsics.checkNotNullParameter(smsOperator, "smsOperator");
        Intrinsics.checkNotNullParameter(smsId, "smsId");
        this.idDeviceSmsDb = idDeviceSmsDb;
        this.smsBody = smsBody;
        this.smsDateTime = j10;
        this.smsSenderID = smsSenderID;
        this.smsReceiver = smsReceiver;
        this.smsOperator = smsOperator;
        this.smsRecSubId = i10;
        this.smsId = smsId;
    }

    public final String getIdDeviceSmsDb() {
        return this.idDeviceSmsDb;
    }

    public final String getSmsBody() {
        return this.smsBody;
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
}
