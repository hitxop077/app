package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\u0019\u00108\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010<\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0082\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\f\u0010!\"\u0004\b'\u0010#R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006E"}, d2 = {"Lcom/paytm/contactsSdk/models/ComsExpressionModel;", "", "And", "Lcom/paytm/contactsSdk/models/And;", "Or", "Lcom/paytm/contactsSdk/models/Or;", "Not", "Lcom/paytm/contactsSdk/models/Not;", "keywords", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "isFavourites", "", "hasProfilePic", "hasWhatsapp", "minScore", "", SFMiYa.KEY_PARAM_BUS_SEARCH_ORDER_BY, "(Lcom/paytm/contactsSdk/models/And;Lcom/paytm/contactsSdk/models/Or;Lcom/paytm/contactsSdk/models/Not;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;)V", "getAnd", "()Lcom/paytm/contactsSdk/models/And;", "setAnd", "(Lcom/paytm/contactsSdk/models/And;)V", "getNot", "()Lcom/paytm/contactsSdk/models/Not;", "setNot", "(Lcom/paytm/contactsSdk/models/Not;)V", "getOr", "()Lcom/paytm/contactsSdk/models/Or;", "setOr", "(Lcom/paytm/contactsSdk/models/Or;)V", "getHasProfilePic", "()Ljava/lang/Boolean;", "setHasProfilePic", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getHasWhatsapp", "setHasWhatsapp", "setFavourites", "getKeywords", "()Ljava/util/ArrayList;", "setKeywords", "(Ljava/util/ArrayList;)V", "getMinScore", "()Ljava/lang/Double;", "setMinScore", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getOrderBy", "()Ljava/lang/String;", "setOrderBy", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/paytm/contactsSdk/models/And;Lcom/paytm/contactsSdk/models/Or;Lcom/paytm/contactsSdk/models/Not;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/String;)Lcom/paytm/contactsSdk/models/ComsExpressionModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ComsExpressionModel {
    private And And;
    private Not Not;
    private Or Or;
    private Boolean hasProfilePic;
    private Boolean hasWhatsapp;
    private Boolean isFavourites;
    private ArrayList<String> keywords;
    private Double minScore;
    private String orderBy;

    public ComsExpressionModel() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComsExpressionModel copy$default(ComsExpressionModel comsExpressionModel, And and, Or or2, Not not, ArrayList arrayList, Boolean bool, Boolean bool2, Boolean bool3, Double d10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            and = comsExpressionModel.And;
        }
        if ((i10 & 2) != 0) {
            or2 = comsExpressionModel.Or;
        }
        if ((i10 & 4) != 0) {
            not = comsExpressionModel.Not;
        }
        if ((i10 & 8) != 0) {
            arrayList = comsExpressionModel.keywords;
        }
        if ((i10 & 16) != 0) {
            bool = comsExpressionModel.isFavourites;
        }
        if ((i10 & 32) != 0) {
            bool2 = comsExpressionModel.hasProfilePic;
        }
        if ((i10 & 64) != 0) {
            bool3 = comsExpressionModel.hasWhatsapp;
        }
        if ((i10 & 128) != 0) {
            d10 = comsExpressionModel.minScore;
        }
        if ((i10 & 256) != 0) {
            str = comsExpressionModel.orderBy;
        }
        Double d11 = d10;
        String str2 = str;
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        Boolean bool6 = bool;
        Not not2 = not;
        return comsExpressionModel.copy(and, or2, not2, arrayList, bool6, bool4, bool5, d11, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final And getAnd() {
        return this.And;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Or getOr() {
        return this.Or;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Not getNot() {
        return this.Not;
    }

    public final ArrayList<String> component4() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsFavourites() {
        return this.isFavourites;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasProfilePic() {
        return this.hasProfilePic;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getMinScore() {
        return this.minScore;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderBy() {
        return this.orderBy;
    }

    public final ComsExpressionModel copy(And And, Or Or2, Not Not, ArrayList<String> keywords, Boolean isFavourites, Boolean hasProfilePic, Boolean hasWhatsapp, Double minScore, String orderBy) {
        Intrinsics.checkNotNullParameter(And, "And");
        Intrinsics.checkNotNullParameter(Or2, "Or");
        Intrinsics.checkNotNullParameter(Not, "Not");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        return new ComsExpressionModel(And, Or2, Not, keywords, isFavourites, hasProfilePic, hasWhatsapp, minScore, orderBy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComsExpressionModel)) {
            return false;
        }
        ComsExpressionModel comsExpressionModel = (ComsExpressionModel) other;
        return Intrinsics.areEqual(this.And, comsExpressionModel.And) && Intrinsics.areEqual(this.Or, comsExpressionModel.Or) && Intrinsics.areEqual(this.Not, comsExpressionModel.Not) && Intrinsics.areEqual(this.keywords, comsExpressionModel.keywords) && Intrinsics.areEqual(this.isFavourites, comsExpressionModel.isFavourites) && Intrinsics.areEqual(this.hasProfilePic, comsExpressionModel.hasProfilePic) && Intrinsics.areEqual(this.hasWhatsapp, comsExpressionModel.hasWhatsapp) && Intrinsics.areEqual((Object) this.minScore, (Object) comsExpressionModel.minScore) && Intrinsics.areEqual(this.orderBy, comsExpressionModel.orderBy);
    }

    public final And getAnd() {
        return this.And;
    }

    public final Boolean getHasProfilePic() {
        return this.hasProfilePic;
    }

    public final Boolean getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    public final ArrayList<String> getKeywords() {
        return this.keywords;
    }

    public final Double getMinScore() {
        return this.minScore;
    }

    public final Not getNot() {
        return this.Not;
    }

    public final Or getOr() {
        return this.Or;
    }

    public final String getOrderBy() {
        return this.orderBy;
    }

    public int hashCode() {
        int iHashCode = (this.keywords.hashCode() + ((this.Not.hashCode() + ((this.Or.hashCode() + (this.And.hashCode() * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.isFavourites;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasProfilePic;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasWhatsapp;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Double d10 = this.minScore;
        int iHashCode5 = (iHashCode4 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.orderBy;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isFavourites() {
        return this.isFavourites;
    }

    public final void setAnd(And and) {
        Intrinsics.checkNotNullParameter(and, "<set-?>");
        this.And = and;
    }

    public final void setFavourites(Boolean bool) {
        this.isFavourites = bool;
    }

    public final void setHasProfilePic(Boolean bool) {
        this.hasProfilePic = bool;
    }

    public final void setHasWhatsapp(Boolean bool) {
        this.hasWhatsapp = bool;
    }

    public final void setKeywords(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.keywords = arrayList;
    }

    public final void setMinScore(Double d10) {
        this.minScore = d10;
    }

    public final void setNot(Not not) {
        Intrinsics.checkNotNullParameter(not, "<set-?>");
        this.Not = not;
    }

    public final void setOr(Or or2) {
        Intrinsics.checkNotNullParameter(or2, "<set-?>");
        this.Or = or2;
    }

    public final void setOrderBy(String str) {
        this.orderBy = str;
    }

    public String toString() {
        return "ComsExpressionModel(And=" + this.And + ", Or=" + this.Or + ", Not=" + this.Not + ", keywords=" + this.keywords + ", isFavourites=" + this.isFavourites + ", hasProfilePic=" + this.hasProfilePic + ", hasWhatsapp=" + this.hasWhatsapp + ", minScore=" + this.minScore + ", orderBy=" + this.orderBy + ")";
    }

    public ComsExpressionModel(And And, Or Or2, Not Not, ArrayList<String> keywords, Boolean bool, Boolean bool2, Boolean bool3, Double d10, String str) {
        Intrinsics.checkNotNullParameter(And, "And");
        Intrinsics.checkNotNullParameter(Or2, "Or");
        Intrinsics.checkNotNullParameter(Not, "Not");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        this.And = And;
        this.Or = Or2;
        this.Not = Not;
        this.keywords = keywords;
        this.isFavourites = bool;
        this.hasProfilePic = bool2;
        this.hasWhatsapp = bool3;
        this.minScore = d10;
        this.orderBy = str;
    }

    public /* synthetic */ ComsExpressionModel(And and, Or or2, Not not, ArrayList arrayList, Boolean bool, Boolean bool2, Boolean bool3, Double d10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new And(0L, 0L, 0L, 0L, 15, null) : and, (i10 & 2) != 0 ? new Or(0L, 0L, 0L, 0L, 15, null) : or2, (i10 & 4) != 0 ? new Not(0L, 0L, 0L, 0L, 15, null) : not, (i10 & 8) != 0 ? new ArrayList() : arrayList, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2, (i10 & 64) != 0 ? null : bool3, (i10 & 128) != 0 ? null : d10, (i10 & 256) != 0 ? null : str);
    }
}
