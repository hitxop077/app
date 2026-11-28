package p466p6;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p496q6.RFQ3AA8;

/* JADX INFO: renamed from: p6.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b(\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001?Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00103\u001a\u0004\b-\u00104\"\u0004\b5\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u00107\u001a\u0004\b \u00108\"\u0004\b9\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010;\u001a\u0004\b%\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lp6/HicDZW;", "", "", "methodType", "Lp6/RFQ3AA8;", "config", "Lp6/Lx1jI;", "signalEvent", "userId", "", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "Lq6/RFQ3AA8;", "locationCallback", "<init>", "(Ljava/lang/String;Lp6/RFQ3AA8;Lp6/Lx1jI;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;[ILq6/RFQ3AA8;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "zDWsfFRp", "q1ORKN", "(Ljava/lang/String;)V", "aXYSYCVY", "Lp6/RFQ3AA8;", "()Lp6/RFQ3AA8;", "rjljd6i", "(Lp6/RFQ3AA8;)V", "eLbhX59K", "Lp6/Lx1jI;", "dUI84", "()Lp6/Lx1jI;", "yxejkub", "(Lp6/Lx1jI;)V", "oZ7qYn", "mTWLV", "ivfTYNl", "Ljava/lang/Integer;", "osx7Pl0E", "()Ljava/lang/Integer;", "uYRSwDm", "(Ljava/lang/Integer;)V", "[Ljava/lang/String;", "()[Ljava/lang/String;", "uTIfLNK0", "([Ljava/lang/String;)V", "[I", "()[I", "zPJpxWz", "([I)V", "Lq6/RFQ3AA8;", "()Lq6/RFQ3AA8;", "qLLw0g", "(Lq6/RFQ3AA8;)V", "MY3jR", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MethodQueueObject {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("config")
    private RFQ3AA8 config;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("grantResults")
    private int[] grantResults;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("signalEvent")
    private Lx1jI signalEvent;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("methodType")
    private String methodType;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName(CJRWalletConstants.REQUEST_CODE)
    private Integer requestCode;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("locationCallback")
    private RFQ3AA8 locationCallback;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("permissions")
    private String[] permissions;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("userId")
    private String userId;

    public MethodQueueObject() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final int[] getGrantResults() {
        return this.grantResults;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Lx1jI getSignalEvent() {
        return this.signalEvent;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final RFQ3AA8 getLocationCallback() {
        return this.locationCallback;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MethodQueueObject)) {
            return false;
        }
        MethodQueueObject methodQueueObject = (MethodQueueObject) other;
        return Intrinsics.areEqual(this.methodType, methodQueueObject.methodType) && Intrinsics.areEqual(this.config, methodQueueObject.config) && Intrinsics.areEqual(this.signalEvent, methodQueueObject.signalEvent) && Intrinsics.areEqual(this.userId, methodQueueObject.userId) && Intrinsics.areEqual(this.requestCode, methodQueueObject.requestCode) && Intrinsics.areEqual(this.permissions, methodQueueObject.permissions) && Intrinsics.areEqual(this.grantResults, methodQueueObject.grantResults) && Intrinsics.areEqual(this.locationCallback, methodQueueObject.locationCallback);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final RFQ3AA8 getConfig() {
        return this.config;
    }

    public int hashCode() {
        String str = this.methodType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RFQ3AA8 rfq3aa8 = this.config;
        int iHashCode2 = (iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        Lx1jI lx1jI = this.signalEvent;
        int iHashCode3 = (iHashCode2 + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31;
        String str2 = this.userId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.requestCode;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String[] strArr = this.permissions;
        int iHashCode6 = (iHashCode5 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        int[] iArr = this.grantResults;
        int iHashCode7 = (iHashCode6 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        RFQ3AA8 rfq3aa9 = this.locationCallback;
        return iHashCode7 + (rfq3aa9 != null ? rfq3aa9.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String[] getPermissions() {
        return this.permissions;
    }

    public final void mTWLV(String str) {
        this.userId = str;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final Integer getRequestCode() {
        return this.requestCode;
    }

    public final void q1ORKN(String str) {
        this.methodType = str;
    }

    public final void qLLw0g(RFQ3AA8 rfq3aa8) {
        this.locationCallback = rfq3aa8;
    }

    public final void rjljd6i(RFQ3AA8 rfq3aa8) {
        this.config = rfq3aa8;
    }

    public String toString() {
        return "MethodQueueObject(methodType=" + this.methodType + ", config=" + this.config + ", signalEvent=" + this.signalEvent + ", userId=" + this.userId + ", requestCode=" + this.requestCode + ", permissions=" + Arrays.toString(this.permissions) + ", grantResults=" + Arrays.toString(this.grantResults) + ", locationCallback=" + this.locationCallback + ")";
    }

    public final void uTIfLNK0(String[] strArr) {
        this.permissions = strArr;
    }

    public final void uYRSwDm(Integer num) {
        this.requestCode = num;
    }

    public final void yxejkub(Lx1jI lx1jI) {
        this.signalEvent = lx1jI;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getMethodType() {
        return this.methodType;
    }

    public final void zPJpxWz(int[] iArr) {
        this.grantResults = iArr;
    }

    public MethodQueueObject(String str, RFQ3AA8 rfq3aa8, Lx1jI lx1jI, String str2, Integer num, String[] strArr, int[] iArr, RFQ3AA8 rfq3aa9) {
        this.methodType = str;
        this.config = rfq3aa8;
        this.signalEvent = lx1jI;
        this.userId = str2;
        this.requestCode = num;
        this.permissions = strArr;
        this.grantResults = iArr;
        this.locationCallback = rfq3aa9;
    }

    public /* synthetic */ MethodQueueObject(String str, RFQ3AA8 rfq3aa8, Lx1jI lx1jI, String str2, Integer num, String[] strArr, int[] iArr, RFQ3AA8 rfq3aa9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : rfq3aa8, (i10 & 4) != 0 ? null : lx1jI, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : strArr, (i10 & 64) != 0 ? null : iArr, (i10 & 128) != 0 ? null : rfq3aa9);
    }
}
