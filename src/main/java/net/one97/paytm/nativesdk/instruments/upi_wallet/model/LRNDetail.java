package net.one97.paytm.nativesdk.instruments.upi_wallet.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0089\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", PayUtility.LRN, "", HicDZW.KEY_ACC_REF_ID, "status", SDKConstants.KEY_PER_TXN_LIMIT, CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/CredsAllowed;", "logo", "title", "subTitle", "vpa", "vpaBankAccountDetail", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "getLrn", "()Ljava/lang/String;", "getAccRefId", "getStatus", "getPerTxnLimit", "getCredsAllowed", "()Ljava/util/List;", "getLogo", "getTitle", "getSubTitle", "getVpa", "getVpaBankAccountDetail", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "setVpaBankAccountDetail", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LRNDetail extends BaseDataModel {
    public static final int $stable = 8;
    private final String accRefId;
    private final List<CredsAllowed> credsAllowed;
    private final String logo;
    private final String lrn;
    private final String perTxnLimit;
    private final String status;
    private final String subTitle;
    private final String title;
    private final String vpa;
    private VpaBankAccountDetail vpaBankAccountDetail;

    public LRNDetail(String str, String str2, String str3, String str4, List<CredsAllowed> list, String str5, String str6, String str7, String str8, VpaBankAccountDetail vpaBankAccountDetail) {
        this.lrn = str;
        this.accRefId = str2;
        this.status = str3;
        this.perTxnLimit = str4;
        this.credsAllowed = list;
        this.logo = str5;
        this.title = str6;
        this.subTitle = str7;
        this.vpa = str8;
        this.vpaBankAccountDetail = vpaBankAccountDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LRNDetail copy$default(LRNDetail lRNDetail, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, VpaBankAccountDetail vpaBankAccountDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lRNDetail.lrn;
        }
        if ((i10 & 2) != 0) {
            str2 = lRNDetail.accRefId;
        }
        if ((i10 & 4) != 0) {
            str3 = lRNDetail.status;
        }
        if ((i10 & 8) != 0) {
            str4 = lRNDetail.perTxnLimit;
        }
        if ((i10 & 16) != 0) {
            list = lRNDetail.credsAllowed;
        }
        if ((i10 & 32) != 0) {
            str5 = lRNDetail.logo;
        }
        if ((i10 & 64) != 0) {
            str6 = lRNDetail.title;
        }
        if ((i10 & 128) != 0) {
            str7 = lRNDetail.subTitle;
        }
        if ((i10 & 256) != 0) {
            str8 = lRNDetail.vpa;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            vpaBankAccountDetail = lRNDetail.vpaBankAccountDetail;
        }
        String str9 = str8;
        VpaBankAccountDetail vpaBankAccountDetail2 = vpaBankAccountDetail;
        String str10 = str6;
        String str11 = str7;
        List list2 = list;
        String str12 = str5;
        return lRNDetail.copy(str, str2, str3, str4, list2, str12, str10, str11, str9, vpaBankAccountDetail2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLrn() {
        return this.lrn;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final VpaBankAccountDetail getVpaBankAccountDetail() {
        return this.vpaBankAccountDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final List<CredsAllowed> component5() {
        return this.credsAllowed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    public final LRNDetail copy(String lrn, String accRefId, String status, String perTxnLimit, List<CredsAllowed> credsAllowed, String logo, String title, String subTitle, String vpa, VpaBankAccountDetail vpaBankAccountDetail) {
        return new LRNDetail(lrn, accRefId, status, perTxnLimit, credsAllowed, logo, title, subTitle, vpa, vpaBankAccountDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LRNDetail)) {
            return false;
        }
        LRNDetail lRNDetail = (LRNDetail) other;
        return Intrinsics.areEqual(this.lrn, lRNDetail.lrn) && Intrinsics.areEqual(this.accRefId, lRNDetail.accRefId) && Intrinsics.areEqual(this.status, lRNDetail.status) && Intrinsics.areEqual(this.perTxnLimit, lRNDetail.perTxnLimit) && Intrinsics.areEqual(this.credsAllowed, lRNDetail.credsAllowed) && Intrinsics.areEqual(this.logo, lRNDetail.logo) && Intrinsics.areEqual(this.title, lRNDetail.title) && Intrinsics.areEqual(this.subTitle, lRNDetail.subTitle) && Intrinsics.areEqual(this.vpa, lRNDetail.vpa) && Intrinsics.areEqual(this.vpaBankAccountDetail, lRNDetail.vpaBankAccountDetail);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final List<CredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public final VpaBankAccountDetail getVpaBankAccountDetail() {
        return this.vpaBankAccountDetail;
    }

    public int hashCode() {
        String str = this.lrn;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accRefId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.perTxnLimit;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<CredsAllowed> list = this.credsAllowed;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.logo;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vpa;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        VpaBankAccountDetail vpaBankAccountDetail = this.vpaBankAccountDetail;
        return iHashCode9 + (vpaBankAccountDetail != null ? vpaBankAccountDetail.hashCode() : 0);
    }

    public final void setVpaBankAccountDetail(VpaBankAccountDetail vpaBankAccountDetail) {
        this.vpaBankAccountDetail = vpaBankAccountDetail;
    }

    public String toString() {
        return "LRNDetail(lrn=" + this.lrn + ", accRefId=" + this.accRefId + ", status=" + this.status + ", perTxnLimit=" + this.perTxnLimit + ", credsAllowed=" + this.credsAllowed + ", logo=" + this.logo + ", title=" + this.title + ", subTitle=" + this.subTitle + ", vpa=" + this.vpa + ", vpaBankAccountDetail=" + this.vpaBankAccountDetail + ")";
    }
}
