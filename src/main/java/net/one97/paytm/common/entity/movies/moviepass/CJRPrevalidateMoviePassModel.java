package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/movies/moviepass/CJRPrevalidateMoviePassModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "passId", "", "paytmCityId", "totalChargedPrice", "data", "Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassModel;)V", "getPassId", "()Ljava/lang/String;", "setPassId", "(Ljava/lang/String;)V", "getPaytmCityId", "setPaytmCityId", "getTotalChargedPrice", "setTotalChargedPrice", "getData", "()Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassModel;", "setData", "(Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassModel;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPrevalidateMoviePassModel implements IJRDataModel {

    @SerializedName("data")
    private CJRMoviePassModel data;

    @SerializedName("passId")
    private String passId;

    @SerializedName("paytmCityId")
    private String paytmCityId;

    @SerializedName("totalChargedPrice")
    private String totalChargedPrice;

    public CJRPrevalidateMoviePassModel(String str, String str2, String str3, CJRMoviePassModel cJRMoviePassModel) {
        this.passId = str;
        this.paytmCityId = str2;
        this.totalChargedPrice = str3;
        this.data = cJRMoviePassModel;
    }

    public final CJRMoviePassModel getData() {
        return this.data;
    }

    public final String getPassId() {
        return this.passId;
    }

    public final String getPaytmCityId() {
        return this.paytmCityId;
    }

    public final String getTotalChargedPrice() {
        return this.totalChargedPrice;
    }

    public final void setData(CJRMoviePassModel cJRMoviePassModel) {
        this.data = cJRMoviePassModel;
    }

    public final void setPassId(String str) {
        this.passId = str;
    }

    public final void setPaytmCityId(String str) {
        this.paytmCityId = str;
    }

    public final void setTotalChargedPrice(String str) {
        this.totalChargedPrice = str;
    }
}
