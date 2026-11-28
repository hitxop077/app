package net.one97.paytm.moneytransfer.postpayment.ppsback;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.postpayment.ppsback.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR;", "", "Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;", SFMiYa.URL_TYPE_SCAN, "goldCoin", "<init>", "(Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;", "aXYSYCVY", "()Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;", "eLbhX59K", "AAnYcst", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PpsBackRedirectConfig {

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("gold_coin")
    private final SegmentConfig goldCoin;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(SFMiYa.URL_TYPE_SCAN)
    private final SegmentConfig scan;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.postpayment.ppsback.MY3jR$AAnYcst, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/ppsback/MY3jR$AAnYcst;", "", "", "txnCount", "days", "", "txnTypes", "<init>", "(IILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "I", "aXYSYCVY", "eLbhX59K", "Ljava/util/List;", "()Ljava/util/List;", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SegmentConfig {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("days")
        private final int days;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName("txnTypes")
        private final List<Integer> txnTypes;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("txnCount")
        private final int txnCount;

        public SegmentConfig() {
            this(0, 0, null, 7, null);
        }

        /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
        public final int getTxnCount() {
            return this.txnCount;
        }

        /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
        public final List getTxnTypes() {
            return this.txnTypes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SegmentConfig)) {
                return false;
            }
            SegmentConfig segmentConfig = (SegmentConfig) other;
            return this.txnCount == segmentConfig.txnCount && this.days == segmentConfig.days && Intrinsics.areEqual(this.txnTypes, segmentConfig.txnTypes);
        }

        /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
        public final int getDays() {
            return this.days;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.txnCount) * 31) + Integer.hashCode(this.days)) * 31;
            List<Integer> list = this.txnTypes;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "SegmentConfig(txnCount=" + this.txnCount + ", days=" + this.days + ", txnTypes=" + this.txnTypes + ")";
        }

        public SegmentConfig(int i10, int i11, List list) {
            this.txnCount = i10;
            this.days = i11;
            this.txnTypes = list;
        }

        public /* synthetic */ SegmentConfig(int i10, int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : list);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.postpayment.ppsback.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PpsBackRedirectConfig eszJ2B0a(String str) {
            if (str != null && !StringsKt.isBlank(str)) {
                try {
                    return (PpsBackRedirectConfig) new Gson().fromJson(str, PpsBackRedirectConfig.class);
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    public PpsBackRedirectConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final SegmentConfig getScan() {
        return this.scan;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PpsBackRedirectConfig)) {
            return false;
        }
        PpsBackRedirectConfig ppsBackRedirectConfig = (PpsBackRedirectConfig) other;
        return Intrinsics.areEqual(this.scan, ppsBackRedirectConfig.scan) && Intrinsics.areEqual(this.goldCoin, ppsBackRedirectConfig.goldCoin);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final SegmentConfig getGoldCoin() {
        return this.goldCoin;
    }

    public int hashCode() {
        SegmentConfig segmentConfig = this.scan;
        int iHashCode = (segmentConfig == null ? 0 : segmentConfig.hashCode()) * 31;
        SegmentConfig segmentConfig2 = this.goldCoin;
        return iHashCode + (segmentConfig2 != null ? segmentConfig2.hashCode() : 0);
    }

    public String toString() {
        return "PpsBackRedirectConfig(scan=" + this.scan + ", goldCoin=" + this.goldCoin + ")";
    }

    public PpsBackRedirectConfig(SegmentConfig segmentConfig, SegmentConfig segmentConfig2) {
        this.scan = segmentConfig;
        this.goldCoin = segmentConfig2;
    }

    public /* synthetic */ PpsBackRedirectConfig(SegmentConfig segmentConfig, SegmentConfig segmentConfig2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : segmentConfig, (i10 & 2) != 0 ? null : segmentConfig2);
    }
}
