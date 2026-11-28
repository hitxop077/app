package p524r4;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lr4/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "duration", "", "scaleX", "scaleY", "translateX", "translateY", "<init>", "(JFFFF)V", "J", "getDuration", "()J", "F", "getScaleX", "()F", "getScaleY", "getTranslateX", "getTranslateY", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("duration")
    private final long duration;

    @SerializedName("scaleX")
    private final float scaleX;

    @SerializedName("scaleY")
    private final float scaleY;

    @SerializedName("translateX")
    private final float translateX;

    @SerializedName("translateY")
    private final float translateY;

    public AAnYcst(long j10, float f10, float f11, float f12, float f13) {
        this.duration = j10;
        this.scaleX = f10;
        this.scaleY = f11;
        this.translateX = f12;
        this.translateY = f13;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getTranslateX() {
        return this.translateX;
    }

    public final float getTranslateY() {
        return this.translateY;
    }

    public /* synthetic */ AAnYcst(long j10, float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? 150.0f : f10, (i10 & 4) != 0 ? 150.0f : f11, (i10 & 8) != 0 ? -15.0f : f12, (i10 & 16) != 0 ? 10.0f : f13);
    }
}
