package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lnet/one97/paytm/common/entity/movies/moviepass/CJRMoviePassGeneralDetail;", "Lnet/one97/paytm/common/entity/IJRDataModel;", ViewHolderFactory.TYPE_TEXT_HEADER, "", "synopsis", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getSynopsis", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMoviePassGeneralDetail implements IJRDataModel {

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private final String heading;

    @SerializedName("synopsis")
    private final String synopsis;

    public CJRMoviePassGeneralDetail(String heading, String synopsis) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(synopsis, "synopsis");
        this.heading = heading;
        this.synopsis = synopsis;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getSynopsis() {
        return this.synopsis;
    }
}
