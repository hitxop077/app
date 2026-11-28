package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b%\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001e\"\u0004\b-\u0010 R \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R \u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R,\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPMataDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "ticketNotPresent", "", "moviePassPresent", SFMiYa.CUSTOMER_ID_KEY, "", "passenger", "Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPPassengerModel;", "movie_pass", "Lnet/one97/paytm/common/entity/movies/moviepass/CJRPrevalidateMoviePassModel;", "taxInfo", "Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPTaxInfoModel;", "isPostFBPresent", "postFBOrder", SFMiYa.URL_TYPE_MOVIE_ORDER_SUMMARY, "uber_available", "instructions", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPPassengerModel;Lnet/one97/paytm/common/entity/movies/moviepass/CJRPrevalidateMoviePassModel;Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPTaxInfoModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "getTicketNotPresent", "()Ljava/lang/Boolean;", "setTicketNotPresent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMoviePassPresent", "setMoviePassPresent", "getCustomer_id", "()Ljava/lang/String;", "setCustomer_id", "(Ljava/lang/String;)V", "getPassenger", "()Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPPassengerModel;", "setPassenger", "(Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPPassengerModel;)V", "getMovie_pass", "()Lnet/one97/paytm/common/entity/movies/moviepass/CJRPrevalidateMoviePassModel;", "setMovie_pass", "(Lnet/one97/paytm/common/entity/movies/moviepass/CJRPrevalidateMoviePassModel;)V", "getTaxInfo", "()Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPTaxInfoModel;", "setTaxInfo", "(Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPTaxInfoModel;)V", "setPostFBPresent", "getPostFBOrder", "setPostFBOrder", "getMovie_order_summary", "setMovie_order_summary", "getUber_available", "setUber_available", "getInstructions", "()Ljava/util/Map;", "setInstructions", "(Ljava/util/Map;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMPMataDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.CUSTOMER_ID_KEY)
    private String customer_id;

    @SerializedName("instructions")
    private Map<String, ? extends Object> instructions;

    @SerializedName("isPostFBPresent")
    private String isPostFBPresent;

    @SerializedName("moviePassPresent")
    private Boolean moviePassPresent;

    @SerializedName(SFMiYa.URL_TYPE_MOVIE_ORDER_SUMMARY)
    private String movie_order_summary;

    @SerializedName("movie_pass")
    private CJRPrevalidateMoviePassModel movie_pass;

    @SerializedName("passenger")
    private CJRMPPassengerModel passenger;

    @SerializedName("postFBOrder")
    private String postFBOrder;

    @SerializedName("taxInfo")
    private CJRMPTaxInfoModel taxInfo;

    @SerializedName("ticketNotPresent")
    private Boolean ticketNotPresent;

    @SerializedName("uber_available")
    private Boolean uber_available;

    public CJRMPMataDataModel(Boolean bool, Boolean bool2, String str, CJRMPPassengerModel cJRMPPassengerModel, CJRPrevalidateMoviePassModel cJRPrevalidateMoviePassModel, CJRMPTaxInfoModel cJRMPTaxInfoModel, String str2, String str3, String str4, Boolean bool3, Map<String, ? extends Object> map) {
        this.ticketNotPresent = bool;
        this.moviePassPresent = bool2;
        this.customer_id = str;
        this.passenger = cJRMPPassengerModel;
        this.movie_pass = cJRPrevalidateMoviePassModel;
        this.taxInfo = cJRMPTaxInfoModel;
        this.isPostFBPresent = str2;
        this.postFBOrder = str3;
        this.movie_order_summary = str4;
        this.uber_available = bool3;
        this.instructions = map;
    }

    public final String getCustomer_id() {
        return this.customer_id;
    }

    public final Map<String, Object> getInstructions() {
        return this.instructions;
    }

    public final Boolean getMoviePassPresent() {
        return this.moviePassPresent;
    }

    public final String getMovie_order_summary() {
        return this.movie_order_summary;
    }

    public final CJRPrevalidateMoviePassModel getMovie_pass() {
        return this.movie_pass;
    }

    public final CJRMPPassengerModel getPassenger() {
        return this.passenger;
    }

    public final String getPostFBOrder() {
        return this.postFBOrder;
    }

    public final CJRMPTaxInfoModel getTaxInfo() {
        return this.taxInfo;
    }

    public final Boolean getTicketNotPresent() {
        return this.ticketNotPresent;
    }

    public final Boolean getUber_available() {
        return this.uber_available;
    }

    /* JADX INFO: renamed from: isPostFBPresent, reason: from getter */
    public final String getIsPostFBPresent() {
        return this.isPostFBPresent;
    }

    public final void setCustomer_id(String str) {
        this.customer_id = str;
    }

    public final void setInstructions(Map<String, ? extends Object> map) {
        this.instructions = map;
    }

    public final void setMoviePassPresent(Boolean bool) {
        this.moviePassPresent = bool;
    }

    public final void setMovie_order_summary(String str) {
        this.movie_order_summary = str;
    }

    public final void setMovie_pass(CJRPrevalidateMoviePassModel cJRPrevalidateMoviePassModel) {
        this.movie_pass = cJRPrevalidateMoviePassModel;
    }

    public final void setPassenger(CJRMPPassengerModel cJRMPPassengerModel) {
        this.passenger = cJRMPPassengerModel;
    }

    public final void setPostFBOrder(String str) {
        this.postFBOrder = str;
    }

    public final void setPostFBPresent(String str) {
        this.isPostFBPresent = str;
    }

    public final void setTaxInfo(CJRMPTaxInfoModel cJRMPTaxInfoModel) {
        this.taxInfo = cJRMPTaxInfoModel;
    }

    public final void setTicketNotPresent(Boolean bool) {
        this.ticketNotPresent = bool;
    }

    public final void setUber_available(Boolean bool) {
        this.uber_available = bool;
    }

    public /* synthetic */ CJRMPMataDataModel(Boolean bool, Boolean bool2, String str, CJRMPPassengerModel cJRMPPassengerModel, CJRPrevalidateMoviePassModel cJRPrevalidateMoviePassModel, CJRMPTaxInfoModel cJRMPTaxInfoModel, String str2, String str3, String str4, Boolean bool3, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, (i10 & 2) != 0 ? Boolean.TRUE : bool2, str, cJRMPPassengerModel, cJRPrevalidateMoviePassModel, cJRMPTaxInfoModel, str2, str3, str4, bool3, map);
    }
}
