package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b-\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001d\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\tHÆ\u0003J\u001d\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J¦\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00032\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u000eHÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0013\"\u0004\b\u0016\u0010\u0015R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR2\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR2\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\"\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR \u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001a¨\u0006?"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", PayUtility.IS_UPI_CREDIT_LINE, "", "isPostpaidUser", PayUtility.LRN, "", "allowedMCC", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "notAllowedMCC", SDKConstants.PG_BIO_AUTH_REF, "primaryVpaId", "circleId", "", "purposeCode", "circleLimit", "<init>", "(ZZLjava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "setUpiCreditLine", "(Z)V", "setPostpaidUser", "getLrn", "()Ljava/lang/String;", "setLrn", "(Ljava/lang/String;)V", "getAllowedMCC", "()Ljava/util/HashSet;", "setAllowedMCC", "(Ljava/util/HashSet;)V", "getNotAllowedMCC", "setNotAllowedMCC", "getBioAuthRef", "setBioAuthRef", "getPrimaryVpaId", "setPrimaryVpaId", "getCircleId", "()Ljava/lang/Integer;", "setCircleId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPurposeCode", "setPurposeCode", "getCircleLimit", "setCircleLimit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZZLjava/lang/String;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceMeta;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourceMeta extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("allowedMCC")
    private HashSet<String> allowedMCC;

    @SerializedName(SDKConstants.PG_BIO_AUTH_REF)
    private String bioAuthRef;

    @SerializedName("circleId")
    private Integer circleId;

    @SerializedName("circleLimit")
    private String circleLimit;

    @SerializedName("isPostpaidUser")
    private boolean isPostpaidUser;

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private boolean isUpiCreditLine;

    @SerializedName(PayUtility.LRN)
    private String lrn;

    @SerializedName("notAllowedMCC")
    private HashSet<String> notAllowedMCC;

    @SerializedName("primaryVpaId")
    private String primaryVpaId;

    @SerializedName("purposeCode")
    private String purposeCode;

    public SourceMeta() {
        this(false, false, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceMeta copy$default(SourceMeta sourceMeta, boolean z10, boolean z11, String str, HashSet hashSet, HashSet hashSet2, String str2, String str3, Integer num, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = sourceMeta.isUpiCreditLine;
        }
        if ((i10 & 2) != 0) {
            z11 = sourceMeta.isPostpaidUser;
        }
        if ((i10 & 4) != 0) {
            str = sourceMeta.lrn;
        }
        if ((i10 & 8) != 0) {
            hashSet = sourceMeta.allowedMCC;
        }
        if ((i10 & 16) != 0) {
            hashSet2 = sourceMeta.notAllowedMCC;
        }
        if ((i10 & 32) != 0) {
            str2 = sourceMeta.bioAuthRef;
        }
        if ((i10 & 64) != 0) {
            str3 = sourceMeta.primaryVpaId;
        }
        if ((i10 & 128) != 0) {
            num = sourceMeta.circleId;
        }
        if ((i10 & 256) != 0) {
            str4 = sourceMeta.purposeCode;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str5 = sourceMeta.circleLimit;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Integer num2 = num;
        HashSet hashSet3 = hashSet2;
        String str9 = str2;
        return sourceMeta.copy(z10, z11, str, hashSet, hashSet3, str9, str8, num2, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCircleLimit() {
        return this.circleLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPostpaidUser() {
        return this.isPostpaidUser;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    public final HashSet<String> component4() {
        return this.allowedMCC;
    }

    public final HashSet<String> component5() {
        return this.notAllowedMCC;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrimaryVpaId() {
        return this.primaryVpaId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCircleId() {
        return this.circleId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public final SourceMeta copy(boolean isUpiCreditLine, boolean isPostpaidUser, String lrn, HashSet<String> allowedMCC, HashSet<String> notAllowedMCC, String bioAuthRef, String primaryVpaId, Integer circleId, String purposeCode, String circleLimit) {
        return new SourceMeta(isUpiCreditLine, isPostpaidUser, lrn, allowedMCC, notAllowedMCC, bioAuthRef, primaryVpaId, circleId, purposeCode, circleLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceMeta)) {
            return false;
        }
        SourceMeta sourceMeta = (SourceMeta) other;
        return this.isUpiCreditLine == sourceMeta.isUpiCreditLine && this.isPostpaidUser == sourceMeta.isPostpaidUser && Intrinsics.areEqual(this.lrn, sourceMeta.lrn) && Intrinsics.areEqual(this.allowedMCC, sourceMeta.allowedMCC) && Intrinsics.areEqual(this.notAllowedMCC, sourceMeta.notAllowedMCC) && Intrinsics.areEqual(this.bioAuthRef, sourceMeta.bioAuthRef) && Intrinsics.areEqual(this.primaryVpaId, sourceMeta.primaryVpaId) && Intrinsics.areEqual(this.circleId, sourceMeta.circleId) && Intrinsics.areEqual(this.purposeCode, sourceMeta.purposeCode) && Intrinsics.areEqual(this.circleLimit, sourceMeta.circleLimit);
    }

    public final HashSet<String> getAllowedMCC() {
        return this.allowedMCC;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final Integer getCircleId() {
        return this.circleId;
    }

    public final String getCircleLimit() {
        return this.circleLimit;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final HashSet<String> getNotAllowedMCC() {
        return this.notAllowedMCC;
    }

    public final String getPrimaryVpaId() {
        return this.primaryVpaId;
    }

    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isUpiCreditLine) * 31) + Boolean.hashCode(this.isPostpaidUser)) * 31;
        String str = this.lrn;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HashSet<String> hashSet = this.allowedMCC;
        int iHashCode3 = (iHashCode2 + (hashSet == null ? 0 : hashSet.hashCode())) * 31;
        HashSet<String> hashSet2 = this.notAllowedMCC;
        int iHashCode4 = (iHashCode3 + (hashSet2 == null ? 0 : hashSet2.hashCode())) * 31;
        String str2 = this.bioAuthRef;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryVpaId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.circleId;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.purposeCode;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.circleLimit;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setAllowedMCC(HashSet<String> hashSet) {
        this.allowedMCC = hashSet;
    }

    public final void setBioAuthRef(String str) {
        this.bioAuthRef = str;
    }

    public final void setCircleId(Integer num) {
        this.circleId = num;
    }

    public final void setCircleLimit(String str) {
        this.circleLimit = str;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setNotAllowedMCC(HashSet<String> hashSet) {
        this.notAllowedMCC = hashSet;
    }

    public final void setPostpaidUser(boolean z10) {
        this.isPostpaidUser = z10;
    }

    public final void setPrimaryVpaId(String str) {
        this.primaryVpaId = str;
    }

    public final void setPurposeCode(String str) {
        this.purposeCode = str;
    }

    public final void setUpiCreditLine(boolean z10) {
        this.isUpiCreditLine = z10;
    }

    public String toString() {
        return "SourceMeta(isUpiCreditLine=" + this.isUpiCreditLine + ", isPostpaidUser=" + this.isPostpaidUser + ", lrn=" + this.lrn + ", allowedMCC=" + this.allowedMCC + ", notAllowedMCC=" + this.notAllowedMCC + ", bioAuthRef=" + this.bioAuthRef + ", primaryVpaId=" + this.primaryVpaId + ", circleId=" + this.circleId + ", purposeCode=" + this.purposeCode + ", circleLimit=" + this.circleLimit + ")";
    }

    public /* synthetic */ SourceMeta(boolean z10, boolean z11, String str, HashSet hashSet, HashSet hashSet2, String str2, String str3, Integer num, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : hashSet, (i10 & 16) != 0 ? null : hashSet2, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : num, (i10 & 256) != 0 ? null : str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5);
    }

    public SourceMeta(boolean z10, boolean z11, String str, HashSet<String> hashSet, HashSet<String> hashSet2, String str2, String str3, Integer num, String str4, String str5) {
        this.isUpiCreditLine = z10;
        this.isPostpaidUser = z11;
        this.lrn = str;
        this.allowedMCC = hashSet;
        this.notAllowedMCC = hashSet2;
        this.bioAuthRef = str2;
        this.primaryVpaId = str3;
        this.circleId = num;
        this.purposeCode = str4;
        this.circleLimit = str5;
    }
}
