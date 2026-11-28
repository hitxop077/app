package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassRedeemDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "step", "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStep", "()Ljava/lang/String;", "setStep", "(Ljava/lang/String;)V", "getImage", "setImage", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMoviePassRedeemDataModel implements IJRDataModel {

    @SerializedName("image")
    private String image;

    @SerializedName("step")
    private String step;

    public CJRMoviePassRedeemDataModel(String step, String image) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(image, "image");
        this.step = step;
        this.image = image;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getStep() {
        return this.step;
    }

    public final void setImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.image = str;
    }

    public final void setStep(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.step = str;
    }
}
