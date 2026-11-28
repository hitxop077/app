package p146en;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0017\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Len/MY3jR;", "Len/AAnYcst;", "", "idDeviceSmsDb", "smsBody", "", "smsDateTime", "smsSenderID", "smsReceiver", "smsOperator", "", "smsRecSubId", "smsId", "", "probabilities", "predictedClass", "modelVersion", "vocabVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "[F", "getProbabilities", "()[F", "setProbabilities", "([F)V", "Ljava/lang/Integer;", "getPredictedClass", "()Ljava/lang/Integer;", "setPredictedClass", "(Ljava/lang/Integer;)V", "getModelVersion", "setModelVersion", "getVocabVersion", "setVocabVersion", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends AAnYcst {

    @SerializedName("modelVersion")
    private Integer modelVersion;

    @SerializedName("predictedClass")
    private Integer predictedClass;

    @SerializedName("probabilities")
    private float[] probabilities;

    @SerializedName("vocabVersion")
    private Integer vocabVersion;

    public /* synthetic */ MY3jR(String str, String str2, long j10, String str3, String str4, String str5, int i10, String str6, float[] fArr, Integer num, Integer num2, Integer num3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10, str3, str4, str5, i10, str6, (i11 & 256) != 0 ? null : fArr, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : num2, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : num3);
    }

    public final Integer getModelVersion() {
        return this.modelVersion;
    }

    public final Integer getPredictedClass() {
        return this.predictedClass;
    }

    public final float[] getProbabilities() {
        return this.probabilities;
    }

    public final Integer getVocabVersion() {
        return this.vocabVersion;
    }

    public final void setModelVersion(Integer num) {
        this.modelVersion = num;
    }

    public final void setPredictedClass(Integer num) {
        this.predictedClass = num;
    }

    public final void setProbabilities(float[] fArr) {
        this.probabilities = fArr;
    }

    public final void setVocabVersion(Integer num) {
        this.vocabVersion = num;
    }

    public String toString() {
        String string;
        String idDeviceSmsDb = getIdDeviceSmsDb();
        String smsBody = getSmsBody();
        long smsDateTime = getSmsDateTime();
        String smsSenderID = getSmsSenderID();
        String smsReceiver = getSmsReceiver();
        String smsOperator = getSmsOperator();
        int smsRecSubId = getSmsRecSubId();
        String smsId = getSmsId();
        float[] fArr = this.probabilities;
        if (fArr != null) {
            string = Arrays.toString(fArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        return "idDeviceSmsDb: " + idDeviceSmsDb + "\nsmsBody: " + smsBody + "\nsmsDateTime: " + smsDateTime + "\nsmsSenderID: " + smsSenderID + "\nsmsReceiver: " + smsReceiver + "\nsmsOperator: " + smsOperator + "\nsmsRecSubId: " + smsRecSubId + "\nsmsId: " + smsId + "\nprobabilities: " + string + "\npredictedClass: " + this.predictedClass + "\nmodelVersion: " + this.modelVersion + "\nvocabVersion: " + this.vocabVersion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(String idDeviceSmsDb, String smsBody, long j10, String smsSenderID, String smsReceiver, String smsOperator, int i10, String smsId, float[] fArr, Integer num, Integer num2, Integer num3) {
        super(idDeviceSmsDb, smsBody, j10, smsSenderID, smsReceiver, smsOperator, i10, smsId);
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(smsSenderID, "smsSenderID");
        Intrinsics.checkNotNullParameter(smsReceiver, "smsReceiver");
        Intrinsics.checkNotNullParameter(smsOperator, "smsOperator");
        Intrinsics.checkNotNullParameter(smsId, "smsId");
        this.probabilities = fArr;
        this.predictedClass = num;
        this.modelVersion = num2;
        this.vocabVersion = num3;
    }
}
