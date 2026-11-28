package net.one97.storefront.modal.sfcommon;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.BR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0016\u0010\u0007\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006$"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/JWTimerModel;", "Landroidx/databinding/MY3jR;", "Ljava/io/Serializable;", "", "preText", "", "expiryTime", "format", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "component2", "()J", "component3", "()Ljava/lang/String;", "", "decrementExpiryTime", "()V", "getExpiryTime", "getFormat", "setFormat", "(Ljava/lang/String;)V", "component1", "copy", "(Ljava/lang/String;JLjava/lang/String;)Lnet/one97/storefront/modal/sfcommon/JWTimerModel;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPreText", "J", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JWTimerModel extends androidx.databinding.MY3jR implements Serializable {
    public static final int $stable = 8;
    private long expiryTime;
    private String format;
    private final String preText;

    public JWTimerModel(String preText, long j10, String format) {
        Intrinsics.checkNotNullParameter(preText, "preText");
        Intrinsics.checkNotNullParameter(format, "format");
        this.preText = preText;
        this.expiryTime = j10;
        this.format = format;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getFormat() {
        return this.format;
    }

    public static /* synthetic */ JWTimerModel copy$default(JWTimerModel jWTimerModel, String str, long j10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jWTimerModel.preText;
        }
        if ((i10 & 2) != 0) {
            j10 = jWTimerModel.expiryTime;
        }
        if ((i10 & 4) != 0) {
            str2 = jWTimerModel.format;
        }
        return jWTimerModel.copy(str, j10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreText() {
        return this.preText;
    }

    public final void decrementExpiryTime() {
        long j10 = this.expiryTime;
        if (j10 > 0) {
            this.expiryTime = j10 - ((long) 1000);
            notifyChange();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JWTimerModel)) {
            return false;
        }
        JWTimerModel jWTimerModel = (JWTimerModel) other;
        return Intrinsics.areEqual(this.preText, jWTimerModel.preText) && this.expiryTime == jWTimerModel.expiryTime && Intrinsics.areEqual(this.format, jWTimerModel.format);
    }

    public final long getExpiryTime() {
        return this.expiryTime;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getPreText() {
        return this.preText;
    }

    public int hashCode() {
        return (((this.preText.hashCode() * 31) + Long.hashCode(this.expiryTime)) * 31) + this.format.hashCode();
    }

    public final void setFormat(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.format = format;
        notifyPropertyChanged(BR.format);
    }

    public String toString() {
        return "JWTimerModel(preText=" + this.preText + ", expiryTime=" + this.expiryTime + ", format=" + this.format + ")";
    }

    public final JWTimerModel copy(String preText, long expiryTime, String format) {
        Intrinsics.checkNotNullParameter(preText, YXAkFhvmrjl.VFiRclPEngbtg);
        Intrinsics.checkNotNullParameter(format, "format");
        return new JWTimerModel(preText, expiryTime, format);
    }
}
