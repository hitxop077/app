package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJz\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0018\u0010\u000f¨\u0006+"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRPayTypeSupported;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "cc", "", ScanNPayPaymentsConstants.EMI, "nb", SFMiYa.PPIAbrr, "cod", "escrow", "paytmDigitalCredit", "dc", "upi", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCc", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEmi", "getNb", "getPpi", "getCod", "getEscrow", "getPaytmDigitalCredit", "getDc", "getUpi", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lnet/one97/paytm/recharge/model/v4/CJRPayTypeSupported;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPayTypeSupported implements IJRDataModel {

    @SerializedName("cc")
    private final Integer cc;

    @SerializedName("cod")
    private final Integer cod;

    @SerializedName("dc")
    private final Integer dc;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    private final Integer emi;

    @SerializedName("escrow")
    private final Integer escrow;

    @SerializedName("nb")
    private final Integer nb;

    @SerializedName("paytmDigitalCredit")
    private final Integer paytmDigitalCredit;

    @SerializedName(SFMiYa.PPIAbrr)
    private final Integer ppi;

    @SerializedName("upi")
    private final Integer upi;

    public CJRPayTypeSupported() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ CJRPayTypeSupported copy$default(CJRPayTypeSupported cJRPayTypeSupported, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cJRPayTypeSupported.cc;
        }
        if ((i10 & 2) != 0) {
            num2 = cJRPayTypeSupported.emi;
        }
        if ((i10 & 4) != 0) {
            num3 = cJRPayTypeSupported.nb;
        }
        if ((i10 & 8) != 0) {
            num4 = cJRPayTypeSupported.ppi;
        }
        if ((i10 & 16) != 0) {
            num5 = cJRPayTypeSupported.cod;
        }
        if ((i10 & 32) != 0) {
            num6 = cJRPayTypeSupported.escrow;
        }
        if ((i10 & 64) != 0) {
            num7 = cJRPayTypeSupported.paytmDigitalCredit;
        }
        if ((i10 & 128) != 0) {
            num8 = cJRPayTypeSupported.dc;
        }
        if ((i10 & 256) != 0) {
            num9 = cJRPayTypeSupported.upi;
        }
        Integer num10 = num8;
        Integer num11 = num9;
        Integer num12 = num6;
        Integer num13 = num7;
        Integer num14 = num5;
        Integer num15 = num3;
        return cJRPayTypeSupported.copy(num, num2, num15, num4, num14, num12, num13, num10, num11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCc() {
        return this.cc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEmi() {
        return this.emi;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getNb() {
        return this.nb;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPpi() {
        return this.ppi;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCod() {
        return this.cod;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getEscrow() {
        return this.escrow;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPaytmDigitalCredit() {
        return this.paytmDigitalCredit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getDc() {
        return this.dc;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getUpi() {
        return this.upi;
    }

    public final CJRPayTypeSupported copy(Integer cc2, Integer emi, Integer nb2, Integer ppi, Integer cod, Integer escrow, Integer paytmDigitalCredit, Integer dc2, Integer upi) {
        return new CJRPayTypeSupported(cc2, emi, nb2, ppi, cod, escrow, paytmDigitalCredit, dc2, upi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPayTypeSupported)) {
            return false;
        }
        CJRPayTypeSupported cJRPayTypeSupported = (CJRPayTypeSupported) other;
        return Intrinsics.areEqual(this.cc, cJRPayTypeSupported.cc) && Intrinsics.areEqual(this.emi, cJRPayTypeSupported.emi) && Intrinsics.areEqual(this.nb, cJRPayTypeSupported.nb) && Intrinsics.areEqual(this.ppi, cJRPayTypeSupported.ppi) && Intrinsics.areEqual(this.cod, cJRPayTypeSupported.cod) && Intrinsics.areEqual(this.escrow, cJRPayTypeSupported.escrow) && Intrinsics.areEqual(this.paytmDigitalCredit, cJRPayTypeSupported.paytmDigitalCredit) && Intrinsics.areEqual(this.dc, cJRPayTypeSupported.dc) && Intrinsics.areEqual(this.upi, cJRPayTypeSupported.upi);
    }

    public final Integer getCc() {
        return this.cc;
    }

    public final Integer getCod() {
        return this.cod;
    }

    public final Integer getDc() {
        return this.dc;
    }

    public final Integer getEmi() {
        return this.emi;
    }

    public final Integer getEscrow() {
        return this.escrow;
    }

    public final Integer getNb() {
        return this.nb;
    }

    public final Integer getPaytmDigitalCredit() {
        return this.paytmDigitalCredit;
    }

    public final Integer getPpi() {
        return this.ppi;
    }

    public final Integer getUpi() {
        return this.upi;
    }

    public int hashCode() {
        Integer num = this.cc;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.emi;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.nb;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.ppi;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.cod;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.escrow;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.paytmDigitalCredit;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.dc;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.upi;
        return iHashCode8 + (num9 != null ? num9.hashCode() : 0);
    }

    public String toString() {
        return "CJRPayTypeSupported(cc=" + this.cc + ", emi=" + this.emi + ", nb=" + this.nb + ", ppi=" + this.ppi + ", cod=" + this.cod + ", escrow=" + this.escrow + ", paytmDigitalCredit=" + this.paytmDigitalCredit + ", dc=" + this.dc + ", upi=" + this.upi + ")";
    }

    public CJRPayTypeSupported(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9) {
        this.cc = num;
        this.emi = num2;
        this.nb = num3;
        this.ppi = num4;
        this.cod = num5;
        this.escrow = num6;
        this.paytmDigitalCredit = num7;
        this.dc = num8;
        this.upi = num9;
    }

    public /* synthetic */ CJRPayTypeSupported(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : num5, (i10 & 32) != 0 ? null : num6, (i10 & 64) != 0 ? null : num7, (i10 & 128) != 0 ? null : num8, (i10 & 256) != 0 ? null : num9);
    }
}
