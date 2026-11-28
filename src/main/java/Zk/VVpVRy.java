package Zk;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 22\u00020\u0001:\u00013BÇ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b#\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b'\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b(\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b)\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b,\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b-\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b*\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b/\u0010\u0016R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b.\u0010\u0016¨\u00064"}, d2 = {"LZk/VVpVRy;", "", "", "type", "payeeName", "payeeUpiId", "payeeAppName", "payeeIdentifier", "payeeAccountNumber", "payeeBankName", "payeeBankLogo", "payerName", "payerAccountNumber", "payerInstrument", "payerInstrumentLogoUrl", "payerBankLogo", "amountInWords", "timestamp", "rrn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getType", "aXYSYCVY", "osx7Pl0E", "eLbhX59K", "dUI84", "zDWsfFRp", "ivfTYNl", "getPayeeAccountNumber", "getPayeeBankName", "oZ7qYn", "rjljd6i", "q1ORKN", "zPJpxWz", "qLLw0g", "uTIfLNK0", "uYRSwDm", "yxejkub", "mTWLV", "rJCQt16", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VVpVRy {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("payeeName")
    private final String payeeName;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    @SerializedName("payeeBankName")
    private final String payeeBankName;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("payeeUpiId")
    private final String payeeUpiId;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("payeeIdentifier")
    private final String payeeIdentifier;

    /* JADX INFO: renamed from: mTWLV, reason: from kotlin metadata */
    @SerializedName("rrn")
    private final String rrn;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    @SerializedName("payeeBankLogo")
    private final String payeeBankLogo;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    @SerializedName("payeeAccountNumber")
    private final String payeeAccountNumber;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    @SerializedName("payerInstrumentLogoUrl")
    private final String payerInstrumentLogoUrl;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    @SerializedName("payerInstrument")
    private final String payerInstrument;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    @SerializedName("payerName")
    private final String payerName;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    @SerializedName("payerBankLogo")
    private final String payerBankLogo;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    @SerializedName("amountInWords")
    private final String amountInWords;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    @SerializedName("timestamp")
    private final String timestamp;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("payeeAppName")
    private final String payeeAppName;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    @SerializedName("payerAccountNumber")
    private final String payerAccountNumber;

    /* JADX INFO: renamed from: rJCQt16, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Gson jAM6dcNA = new Gson();

    /* JADX INFO: renamed from: Zk.VVpVRy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy eszJ2B0a(Map map) {
            Object objM429constructorimpl;
            if (map == null || map.isEmpty()) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl((VVpVRy) VVpVRy.jAM6dcNA.fromJson(VVpVRy.jAM6dcNA.toJson(map), VVpVRy.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (VVpVRy) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        public Companion() {
        }
    }

    public VVpVRy() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getAmountInWords() {
        return this.amountInWords;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final String getPayeeUpiId() {
        return this.payeeUpiId;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getPayeeAppName() {
        return this.payeeAppName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) other;
        return Intrinsics.areEqual(this.type, vVpVRy.type) && Intrinsics.areEqual(this.payeeName, vVpVRy.payeeName) && Intrinsics.areEqual(this.payeeUpiId, vVpVRy.payeeUpiId) && Intrinsics.areEqual(this.payeeAppName, vVpVRy.payeeAppName) && Intrinsics.areEqual(this.payeeIdentifier, vVpVRy.payeeIdentifier) && Intrinsics.areEqual(this.payeeAccountNumber, vVpVRy.payeeAccountNumber) && Intrinsics.areEqual(this.payeeBankName, vVpVRy.payeeBankName) && Intrinsics.areEqual(this.payeeBankLogo, vVpVRy.payeeBankLogo) && Intrinsics.areEqual(this.payerName, vVpVRy.payerName) && Intrinsics.areEqual(this.payerAccountNumber, vVpVRy.payerAccountNumber) && Intrinsics.areEqual(this.payerInstrument, vVpVRy.payerInstrument) && Intrinsics.areEqual(this.payerInstrumentLogoUrl, vVpVRy.payerInstrumentLogoUrl) && Intrinsics.areEqual(this.payerBankLogo, vVpVRy.payerBankLogo) && Intrinsics.areEqual(this.amountInWords, vVpVRy.amountInWords) && Intrinsics.areEqual(this.timestamp, vVpVRy.timestamp) && Intrinsics.areEqual(this.rrn, vVpVRy.rrn);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payeeName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeUpiId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payeeAppName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeIdentifier;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeAccountNumber;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.payeeBankName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payeeBankLogo;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payerName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.payerAccountNumber;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.payerInstrument;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.payerInstrumentLogoUrl;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.payerBankLogo;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.amountInWords;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.timestamp;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.rrn;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getPayeeIdentifier() {
        return this.payeeIdentifier;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getPayerAccountNumber() {
        return this.payerAccountNumber;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: q1ORKN, reason: from getter */
    public final String getPayerName() {
        return this.payerName;
    }

    /* JADX INFO: renamed from: qLLw0g, reason: from getter */
    public final String getPayerInstrumentLogoUrl() {
        return this.payerInstrumentLogoUrl;
    }

    /* JADX INFO: renamed from: rjljd6i, reason: from getter */
    public final String getPayerBankLogo() {
        return this.payerBankLogo;
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: uYRSwDm, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getPayeeBankLogo() {
        return this.payeeBankLogo;
    }

    /* JADX INFO: renamed from: zPJpxWz, reason: from getter */
    public final String getPayerInstrument() {
        return this.payerInstrument;
    }

    public VVpVRy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.type = str;
        this.payeeName = str2;
        this.payeeUpiId = str3;
        this.payeeAppName = str4;
        this.payeeIdentifier = str5;
        this.payeeAccountNumber = str6;
        this.payeeBankName = str7;
        this.payeeBankLogo = str8;
        this.payerName = str9;
        this.payerAccountNumber = str10;
        this.payerInstrument = str11;
        this.payerInstrumentLogoUrl = str12;
        this.payerBankLogo = str13;
        this.amountInWords = str14;
        this.timestamp = str15;
        this.rrn = str16;
    }

    public String toString() {
        return "ShareReceipt(type=" + this.type + ", payeeName=" + this.payeeName + ", payeeUpiId=" + this.payeeUpiId + ", payeeAppName=" + this.payeeAppName + ", payeeIdentifier=" + this.payeeIdentifier + ", payeeAccountNumber=" + this.payeeAccountNumber + ", payeeBankName=" + this.payeeBankName + ", payeeBankLogo=" + this.payeeBankLogo + ", payerName=" + this.payerName + ", payerAccountNumber=" + this.payerAccountNumber + DxFIWmn.hjRMlHzIGDwHmv + this.payerInstrument + ", payerInstrumentLogoUrl=" + this.payerInstrumentLogoUrl + ", payerBankLogo=" + this.payerBankLogo + ", amountInWords=" + this.amountInWords + ", timestamp=" + this.timestamp + ", rrn=" + this.rrn + ")";
    }

    public /* synthetic */ VVpVRy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str16);
    }
}
