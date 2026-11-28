package p779zn;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p482pn.JQAVH;

/* JADX INFO: renamed from: zn.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lzn/MY3jR;", "Lpn/JQAVH;", "", "probabilities", "", "predictedClass", "modelVersion", "vocabVersion", "<init>", "([FIII)V", "component1", "()[F", "component2", "()I", "component3", "component4", "copy", "([FIII)Lzn/MY3jR;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "[F", "getProbabilities", "I", "getPredictedClass", "getModelVersion", "getVocabVersion", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsClassification extends JQAVH {

    @SerializedName("modelVersion")
    private final int modelVersion;

    @SerializedName("predictedClass")
    private final int predictedClass;

    @SerializedName("probabilities")
    private final float[] probabilities;

    @SerializedName("vocabVersion")
    private final int vocabVersion;

    public SmsClassification(float[] probabilities, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(probabilities, "probabilities");
        this.probabilities = probabilities;
        this.predictedClass = i10;
        this.modelVersion = i11;
        this.vocabVersion = i12;
    }

    public static /* synthetic */ SmsClassification copy$default(SmsClassification smsClassification, float[] fArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            fArr = smsClassification.probabilities;
        }
        if ((i13 & 2) != 0) {
            i10 = smsClassification.predictedClass;
        }
        if ((i13 & 4) != 0) {
            i11 = smsClassification.modelVersion;
        }
        if ((i13 & 8) != 0) {
            i12 = smsClassification.vocabVersion;
        }
        return smsClassification.copy(fArr, i10, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float[] getProbabilities() {
        return this.probabilities;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPredictedClass() {
        return this.predictedClass;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModelVersion() {
        return this.modelVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVocabVersion() {
        return this.vocabVersion;
    }

    public final SmsClassification copy(float[] probabilities, int predictedClass, int modelVersion, int vocabVersion) {
        Intrinsics.checkNotNullParameter(probabilities, "probabilities");
        return new SmsClassification(probabilities, predictedClass, modelVersion, vocabVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsClassification)) {
            return false;
        }
        SmsClassification smsClassification = (SmsClassification) other;
        return Intrinsics.areEqual(this.probabilities, smsClassification.probabilities) && this.predictedClass == smsClassification.predictedClass && this.modelVersion == smsClassification.modelVersion && this.vocabVersion == smsClassification.vocabVersion;
    }

    public final int getModelVersion() {
        return this.modelVersion;
    }

    public final int getPredictedClass() {
        return this.predictedClass;
    }

    public final float[] getProbabilities() {
        return this.probabilities;
    }

    public final int getVocabVersion() {
        return this.vocabVersion;
    }

    public int hashCode() {
        return (((((Arrays.hashCode(this.probabilities) * 31) + Integer.hashCode(this.predictedClass)) * 31) + Integer.hashCode(this.modelVersion)) * 31) + Integer.hashCode(this.vocabVersion);
    }

    public String toString() {
        return "SmsClassification(probabilities=" + Arrays.toString(this.probabilities) + ", predictedClass=" + this.predictedClass + ", modelVersion=" + this.modelVersion + ", vocabVersion=" + this.vocabVersion + ")";
    }
}
