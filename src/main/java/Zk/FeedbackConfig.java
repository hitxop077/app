package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Zk.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"LZk/XbU7b;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "emojiUnicode", "", "isPositive", "", "position", "<init>", "(Ljava/lang/String;ZI)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()I", "copy", "(Ljava/lang/String;ZI)LZk/XbU7b;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmojiUnicode", "Z", "I", "getPosition", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeedbackConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("emojiUnicode")
    private final String emojiUnicode;

    @SerializedName("isPositive")
    private final boolean isPositive;

    @SerializedName("position")
    private final int position;

    public FeedbackConfig(String emojiUnicode, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(emojiUnicode, "emojiUnicode");
        this.emojiUnicode = emojiUnicode;
        this.isPositive = z10;
        this.position = i10;
    }

    public static /* synthetic */ FeedbackConfig copy$default(FeedbackConfig feedbackConfig, String str, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = feedbackConfig.emojiUnicode;
        }
        if ((i11 & 2) != 0) {
            z10 = feedbackConfig.isPositive;
        }
        if ((i11 & 4) != 0) {
            i10 = feedbackConfig.position;
        }
        return feedbackConfig.copy(str, z10, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmojiUnicode() {
        return this.emojiUnicode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPositive() {
        return this.isPositive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final FeedbackConfig copy(String emojiUnicode, boolean isPositive, int position) {
        Intrinsics.checkNotNullParameter(emojiUnicode, "emojiUnicode");
        return new FeedbackConfig(emojiUnicode, isPositive, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackConfig)) {
            return false;
        }
        FeedbackConfig feedbackConfig = (FeedbackConfig) other;
        return Intrinsics.areEqual(this.emojiUnicode, feedbackConfig.emojiUnicode) && this.isPositive == feedbackConfig.isPositive && this.position == feedbackConfig.position;
    }

    public final String getEmojiUnicode() {
        return this.emojiUnicode;
    }

    public final int getPosition() {
        return this.position;
    }

    public int hashCode() {
        return (((this.emojiUnicode.hashCode() * 31) + Boolean.hashCode(this.isPositive)) * 31) + Integer.hashCode(this.position);
    }

    public final boolean isPositive() {
        return this.isPositive;
    }

    public String toString() {
        return "FeedbackConfig(emojiUnicode=" + this.emojiUnicode + ", isPositive=" + this.isPositive + ", position=" + this.position + ")";
    }
}
