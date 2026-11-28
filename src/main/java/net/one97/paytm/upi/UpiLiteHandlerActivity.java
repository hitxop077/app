package net.one97.paytm.upi;

import Mj.UpiLrnDetails;
import X7.bmQ.LXsi;
import android.content.Intent;
import android.os.Bundle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.moneytransfer.MoneyTransferImplProvider;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.model.UpiPluginLRNDetails;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor;
import net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.lite.XVd5q;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\fDEFGHIJKLMNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011Jg\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010!J-\u0010#\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$J1\u0010'\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0016\u0010&\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060%\"\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b'\u0010(J#\u0010,\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J#\u0010.\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b.\u0010-J\u0019\u0010/\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b/\u00100J%\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0006022\u0006\u0010&\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00172\b\u0010+\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u00100R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010;R#\u0010C\u001a\n >*\u0004\u0018\u00010=0=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006P"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "obj", "", "ytgMq", "(Ljava/lang/Object;)Ljava/lang/String;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "c7YX1WU9", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "txnId", PayUtility.LRN, "topUpAmount", SDKConstants.PAYEE_VPA, "payeeName", "", "isInitialTopUp", "logoUrl", "flowName", SDKConstants.PG_BIO_AUTH_REF, "xDFeab8G", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "accRef", "xmlPayload", "tEbMphw", "(Ljava/lang/String;Ljava/lang/String;)V", "vpa", "gWHlGdCk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "data", "sRtu3PUY", "(Ljava/lang/String;[Ljava/lang/String;)Z", "identity", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "fdmP9GD", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "iKLSkMU1", "tsE7SX", "(Ljava/lang/String;)V", "Lnet/one97/paytm/upi/UjGBKKw;", "Lkotlin/Pair;", "xnFvJEz", "(Lnet/one97/paytm/upi/UjGBKKw;)Lkotlin/Pair;", "success", "qLTwSRg", "(ZLjava/lang/String;)V", "result", "vzUOf", "njNibPNp", "Ljava/lang/String;", RkpDetection.RKP_TAG, "Lrk/W7Cnq5;", "kotlin.jvm.PlatformType", "vo5p9AUA", "Lkotlin/Lazy;", "i2VlO", "()Lrk/W7Cnq5;", "npciServices", "AAnYcst", "LNd998w", "XbU7b", "RFQ3AA8", "W7Cnq5", "HicDZW", "GU39Hcg", "MY3jR", "Bv3FS", "Lx1jI", "JQAVH", "N1vNRFSd", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiLiteHandlerActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "CL_LIB";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy npciServices = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.upi.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiLiteHandlerActivity.nhkrxQ();
        }
    });

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$AAnYcst, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$AAnYcst;", "", "", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        public Error(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$Bv3FS, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$Bv3FS;", "", "", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserRegistered {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public UserRegistered(boolean z10, String str) {
            this.success = z10;
            this.error = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserRegistered)) {
                return false;
            }
            UserRegistered userRegistered = (UserRegistered) other;
            return this.success == userRegistered.success && Intrinsics.areEqual(this.error, userRegistered.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UserRegistered(success=" + this.success + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$GU39Hcg, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$GU39Hcg;", "", "", "success", "", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getData", "eLbhX59K", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SyncLite {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("data")
        private final String data;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public SyncLite(boolean z10, String str, String str2) {
            this.success = z10;
            this.data = str;
            this.error = str2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SyncLite)) {
                return false;
            }
            SyncLite syncLite = (SyncLite) other;
            return this.success == syncLite.success && Intrinsics.areEqual(this.data, syncLite.data) && Intrinsics.areEqual(this.error, syncLite.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.data;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SyncLite(success=" + this.success + ", data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$HicDZW, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$HicDZW;", "", "", "success", "", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getData", "eLbhX59K", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TopUpResponse {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("data")
        private final String data;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public TopUpResponse(boolean z10, String str, String str2) {
            this.success = z10;
            this.data = str;
            this.error = str2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopUpResponse)) {
                return false;
            }
            TopUpResponse topUpResponse = (TopUpResponse) other;
            return this.success == topUpResponse.success && Intrinsics.areEqual(this.data, topUpResponse.data) && Intrinsics.areEqual(this.error, topUpResponse.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.data;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "TopUpResponse(success=" + this.success + ", data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$JQAVH;", "", "", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class JQAVH {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
        @SerializedName("success")
        private final boolean success;

        public JQAVH(boolean z10, String str) {
            this.success = z10;
            this.error = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) other;
            return this.success == jqavh.success && Intrinsics.areEqual(this.error, jqavh.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.error;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return LXsi.KgF + this.success + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$LNd998w, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$LNd998w;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IsSupportedResponse {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public IsSupportedResponse(boolean z10) {
            this.success = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsSupportedResponse) && this.success == ((IsSupportedResponse) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return "IsSupportedResponse(success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$Lx1jI, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$Lx1jI;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserBackPress {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public UserBackPress(boolean z10) {
            this.success = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserBackPress) && this.success == ((UserBackPress) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return "UserBackPress(success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$MY3jR;", "", "", SFConstants.UPI_LITE_BALANCE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getBalance", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CheckBalanceResponse {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName(SFConstants.UPI_LITE_BALANCE)
        private final String balance;

        public CheckBalanceResponse(String str) {
            this.balance = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckBalanceResponse) && Intrinsics.areEqual(this.balance, ((CheckBalanceResponse) other).balance);
        }

        public int hashCode() {
            String str = this.balance;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "CheckBalanceResponse(balance=" + this.balance + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$N1vNRFSd, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$N1vNRFSd;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IsSyncRequiredResult {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public IsSyncRequiredResult(boolean z10) {
            this.success = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsSyncRequiredResult) && this.success == ((IsSyncRequiredResult) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return "IsSyncRequiredResult(success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$RFQ3AA8, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$RFQ3AA8;", "", "", "success", "", "credential", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getCredential", "eLbhX59K", "getError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IdentityResponse {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("credential")
        private final String credential;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public IdentityResponse(boolean z10, String str, String str2) {
            this.success = z10;
            this.credential = str;
            this.error = str2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityResponse)) {
                return false;
            }
            IdentityResponse identityResponse = (IdentityResponse) other;
            return this.success == identityResponse.success && Intrinsics.areEqual(this.credential, identityResponse.credential) && Intrinsics.areEqual(this.error, identityResponse.error);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.credential;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "IdentityResponse(success=" + this.success + ", credential=" + this.credential + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class SFMiYa extends FunctionReferenceImpl implements Function2 {
        public SFMiYa(Object obj) {
            super(2, obj, UpiLiteHandlerActivity.class, "topUpLiteCallback", "topUpLiteCallback(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/network/UpiPluginCustomVolleyError;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            ((UpiLiteHandlerActivity) this.receiver).iKLSkMU1(str, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VVpVRy extends FunctionReferenceImpl implements Function2 {
        public VVpVRy(Object obj) {
            super(2, obj, UpiLiteHandlerActivity.class, "credential", "credential(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/network/UpiPluginCustomVolleyError;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            ((UpiLiteHandlerActivity) this.receiver).fdmP9GD(str, n1vNRFSd);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$W7Cnq5, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$W7Cnq5;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RegisterUpiResponse {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public RegisterUpiResponse(boolean z10) {
            this.success = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RegisterUpiResponse) && this.success == ((RegisterUpiResponse) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return "RegisterUpiResponse(success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.UpiLiteHandlerActivity$XbU7b, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/upi/UpiLiteHandlerActivity$XbU7b;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IsUpiLiteBinded {

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        public IsUpiLiteBinded(boolean z10) {
            this.success = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsUpiLiteBinded) && this.success == ((IsUpiLiteBinded) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return "IsUpiLiteBinded(success=" + this.success + ")";
        }
    }

    private final void c7YX1WU9(Intent intent) {
        UpiLiteHandlerActivity upiLiteHandlerActivity;
        final UpiLiteHandlerActivity upiLiteHandlerActivity2;
        if (!intent.hasExtra("action")) {
            vzUOf(ytgMq(new Error("action (bridge name) is null ")));
            return;
        }
        String stringExtra = intent.getStringExtra("action");
        String stringExtra2 = intent.getStringExtra("accRef");
        String stringExtra3 = intent.getStringExtra("xmlPayload");
        String stringExtra4 = intent.getStringExtra("amount");
        boolean booleanExtra = intent.getBooleanExtra("initialTopUp", false);
        String stringExtra5 = intent.getStringExtra("txnId");
        String stringExtra6 = intent.getStringExtra(SDKConstants.PAYEE_VPA);
        String stringExtra7 = intent.getStringExtra(SDKConstants.PAYER_VPA);
        String stringExtra8 = intent.getStringExtra("payerName");
        String stringExtra9 = intent.getStringExtra(SDKConstants.LRN_BLOCK);
        String stringExtra10 = intent.getStringExtra(PayUtility.LRN);
        String stringExtra11 = intent.getStringExtra("upi-lite-txn-logo-url");
        String stringExtra12 = intent.getStringExtra("flowName");
        String stringExtra13 = intent.getStringExtra(Constants.EVENTS_BANK_NAME);
        String stringExtra14 = intent.getStringExtra("txnBridgeData");
        String stringExtra15 = intent.getStringExtra(SDKConstants.PG_BIO_AUTH_REF);
        String str = stringExtra9;
        Iterator it2 = MapsKt.mapOf(TuplesKt.to("action", stringExtra), TuplesKt.to("accRefID", stringExtra2), TuplesKt.to("xmlPayLoadData", stringExtra3), TuplesKt.to("topUpAmount", stringExtra4), TuplesKt.to("isInitialTopUp", Boolean.valueOf(booleanExtra)), TuplesKt.to("txnId", stringExtra5), TuplesKt.to(SDKConstants.PAYEE_VPA, stringExtra6), TuplesKt.to(SDKConstants.PAYER_VPA, stringExtra7), TuplesKt.to("payeeName", stringExtra8), TuplesKt.to(SDKConstants.LRN_BLOCK, str), TuplesKt.to(PayUtility.LRN, stringExtra10), TuplesKt.to("logoUrl", stringExtra11), TuplesKt.to(Constants.EVENTS_BANK_NAME, stringExtra13), TuplesKt.to("flowName", stringExtra12), TuplesKt.to("txnBridgeData", stringExtra14), TuplesKt.to(SDKConstants.PG_BIO_AUTH_REF, stringExtra14)).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            Iterator it3 = it2;
            if (value != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(value);
                sb2.append("\n");
            }
            it2 = it3;
            str = str;
        }
        String str3 = str;
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -2024935076:
                    upiLiteHandlerActivity = this;
                    if (stringExtra.equals(SDKConstants.KEY_SYNC_LITE_REMOTELY)) {
                        upiLiteHandlerActivity.gWHlGdCk(stringExtra2, stringExtra10, stringExtra7);
                    }
                    break;
                case -1009717231:
                    upiLiteHandlerActivity = this;
                    if (stringExtra.equals("userBackPress")) {
                        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new UserBackPress(UPILiteSDKInteractor.eszJ2B0a.eS7gMnr(upiLiteHandlerActivity, stringExtra12 == null ? "" : stringExtra12))));
                    }
                    break;
                case -503983708:
                    upiLiteHandlerActivity = this;
                    if (stringExtra.equals("isSyncRequired")) {
                        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new IsSyncRequiredResult(net.one97.paytm.pluginupi.common.utils.VVpVRy.jdF33N(upiLiteHandlerActivity).booleanValue() || net.one97.paytm.pluginupi.common.utils.VVpVRy.gA0EO(upiLiteHandlerActivity).booleanValue())));
                    }
                    break;
                case -451944536:
                    upiLiteHandlerActivity = this;
                    if (stringExtra.equals("checkBalanceUpiLite")) {
                        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new CheckBalanceResponse(UpiPluginUPILiteInteractor.eszJ2B0a.bYzRfh(stringExtra2))));
                    }
                    break;
                case -376447271:
                    upiLiteHandlerActivity = this;
                    if (stringExtra.equals("registerUpiLite")) {
                        upiLiteHandlerActivity.tEbMphw(stringExtra2, stringExtra3);
                    }
                    break;
                case -293427700:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("topUpUpiLite")) {
                        upiLiteHandlerActivity2.xDFeab8G(stringExtra5, str3, stringExtra4, stringExtra6, stringExtra8, booleanExtra, stringExtra11, stringExtra12, stringExtra15);
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 182432476:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("liteTxn")) {
                        upiLiteHandlerActivity2.tsE7SX(stringExtra14);
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 489933486:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("isUPILiteBinded")) {
                        UpiPluginUPILiteInteractor.eszJ2B0a.hdY4U1I(stringExtra2, new Function1() { // from class: net.one97.paytm.upi.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UpiLiteHandlerActivity.jac3rpKK(this.njNibPNp, ((Boolean) obj).booleanValue());
                            }
                        });
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 954368408:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("fetchIdentity")) {
                        if (stringExtra2 == null || stringExtra2.length() == 0 || stringExtra7 == null || stringExtra7.length() == 0 || stringExtra13 == null || stringExtra13.length() == 0) {
                            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                            n1vNRFSd.setAlertMessage("Acc ref or vpa or bank name is null or empty");
                            Unit unit = Unit.INSTANCE;
                            upiLiteHandlerActivity2.fdmP9GD(null, n1vNRFSd);
                        } else {
                            UpiPluginUPILiteInteractor.eszJ2B0a.cSo0B(stringExtra2, stringExtra7, stringExtra13, new VVpVRy(upiLiteHandlerActivity2));
                        }
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 1097438301:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("syncSilently")) {
                        UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(upiLiteHandlerActivity2);
                        upiLiteHandlerActivity2.vzUOf(upiLiteHandlerActivity2.ytgMq(new Error("no need to handle call back for action -> " + stringExtra)));
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 1158616740:
                    upiLiteHandlerActivity2 = this;
                    if (stringExtra.equals("isSupported")) {
                        upiLiteHandlerActivity2.vzUOf(upiLiteHandlerActivity2.ytgMq(new IsSupportedResponse(UpiPluginUPILiteInteractor.eszJ2B0a.wsnPLH())));
                    }
                    upiLiteHandlerActivity = upiLiteHandlerActivity2;
                    break;
                case 1680829559:
                    if (!stringExtra.equals("isUserRegistered")) {
                        upiLiteHandlerActivity = this;
                    } else {
                        UpiPluginUPILiteInteractor.eszJ2B0a.mdZSo(this, new Function2() { // from class: net.one97.paytm.upi.ZKBAd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return UpiLiteHandlerActivity.unpHX(this.njNibPNp, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                            }
                        });
                    }
                    break;
                default:
                    upiLiteHandlerActivity = this;
                    break;
            }
            return;
        }
        upiLiteHandlerActivity = this;
        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new Error("Invalid action (bridge name) -> " + stringExtra)));
    }

    public static final Unit jac3rpKK(UpiLiteHandlerActivity upiLiteHandlerActivity, boolean z10) {
        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new IsUpiLiteBinded(z10)));
        return Unit.INSTANCE;
    }

    public static final Unit jjhZYMmG(UpiLiteHandlerActivity upiLiteHandlerActivity, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        String alertMessage;
        String str2 = "";
        if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
            str = "";
        }
        if (n1vNRFSd != null && (alertMessage = n1vNRFSd.getAlertMessage()) != null) {
            str2 = alertMessage;
        }
        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new SyncLite(z10, str, str2)));
        return Unit.INSTANCE;
    }

    public static final p539rk.W7Cnq5 nhkrxQ() {
        return Vj.MY3jR.aXYSYCVY(null, null);
    }

    public static final Unit qfNLGfG(UpiLiteHandlerActivity upiLiteHandlerActivity, String str, String str2, UpiLrnDetails upiLrnDetails, String str3, String str4, boolean z10, String str5, String str6, String str7, String str8) {
        String str9 = upiLiteHandlerActivity.TAG;
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(upiLrnDetails);
        String str10 = str3 == null ? "" : str3;
        Intrinsics.checkNotNull(str4);
        Intrinsics.checkNotNull(str5);
        upiPluginUPILiteInteractor.eGN7m5(upiLiteHandlerActivity, str, str2, upiLrnDetails, str10, str4, z10, str5, str8 == null ? "" : str8, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, str6 == null ? "" : str6, "H5_Top_Up_page", str7, new SFMiYa(upiLiteHandlerActivity));
        return Unit.INSTANCE;
    }

    public static final Unit rNBr2J6(UpiLiteHandlerActivity upiLiteHandlerActivity) {
        upiLiteHandlerActivity.qLTwSRg(true, null);
        return Unit.INSTANCE;
    }

    public static final Unit unpHX(UpiLiteHandlerActivity upiLiteHandlerActivity, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        upiLiteHandlerActivity.vzUOf(upiLiteHandlerActivity.ytgMq(new UserRegistered(z10, n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null)));
        return Unit.INSTANCE;
    }

    private final String ytgMq(Object obj) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void fdmP9GD(String identity, net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(new IdentityResponse(true ^ (identity == null || identity.length() == 0), identity, error != null ? error.getAlertMessage() : null));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        vzUOf(json);
    }

    public final void gWHlGdCk(String accRef, String lrn, String vpa) {
        if (lrn == null || lrn.length() == 0 || accRef == null || accRef.length() == 0 || vpa == null || vpa.length() == 0) {
            vzUOf(ytgMq(new SyncLite(false, XVd5q.eszJ2B0a.ajI4U(), "accref or lrn or vpa is null or empty")));
        } else {
            UpiPluginUPILiteInteractor.eszJ2B0a.xaBTL6e(this, accRef, lrn, vpa, new Function2() { // from class: net.one97.paytm.upi.I1KGSb0S
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpiLiteHandlerActivity.jjhZYMmG(this.njNibPNp, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
    }

    public final p539rk.W7Cnq5 i2VlO() {
        return (p539rk.W7Cnq5) this.npciServices.getValue();
    }

    public final void iKLSkMU1(String data, net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        boolean z10 = false;
        if (data != null && data.equals(XVd5q.eszJ2B0a.supclA())) {
            z10 = true;
        }
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(new TopUpResponse(z10, data, error != null ? error.getAlertMessage() : null));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        vzUOf(json);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        i2VlO().hOK23P5(this);
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.uTIfLNK0();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c7YX1WU9(intent);
    }

    public final void qLTwSRg(boolean success, String error) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(new JQAVH(success, error));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        vzUOf(json);
    }

    public final boolean sRtu3PUY(String lrn, String... data) {
        boolean z10;
        String accRefId;
        int length = data.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = true;
                break;
            }
            String str = data[i10];
            if (str == null || StringsKt.isBlank(str)) {
                z10 = false;
                break;
            }
            i10++;
        }
        if (z10) {
            try {
                UpiPluginLRNDetails upiPluginLRNDetails = (UpiPluginLRNDetails) new Gson().fromJson(lrn, UpiPluginLRNDetails.class);
                String lrn2 = upiPluginLRNDetails.getLrn();
                if (lrn2 == null || StringsKt.isBlank(lrn2) || (accRefId = upiPluginLRNDetails.getAccRefId()) == null || StringsKt.isBlank(accRefId) || upiPluginLRNDetails.getUpiPluginCredsAllowed().isEmpty()) {
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return z10;
    }

    public final void tEbMphw(String accRef, String xmlPayload) {
        if (accRef == null || xmlPayload == null) {
            vzUOf(ytgMq(new RegisterUpiResponse(false)));
        } else {
            vzUOf(ytgMq(new RegisterUpiResponse(UpiPluginUPILiteInteractor.eszJ2B0a.znIff(accRef, xmlPayload))));
        }
    }

    public final void tsE7SX(String data) {
        if (data == null || StringsKt.isBlank(data)) {
            qLTwSRg(false, "txnBridgeData is null or empty");
            return;
        }
        try {
            UpiLiteTxnBridgeData upiLiteTxnBridgeData = (UpiLiteTxnBridgeData) new Gson().fromJson(data, UpiLiteTxnBridgeData.class);
            Intrinsics.checkNotNull(upiLiteTxnBridgeData);
            Pair pairXnFvJEz = xnFvJEz(upiLiteTxnBridgeData);
            boolean zBooleanValue = ((Boolean) pairXnFvJEz.component1()).booleanValue();
            String str = (String) pairXnFvJEz.component2();
            if (!zBooleanValue) {
                qLTwSRg(zBooleanValue, str);
                return;
            }
            String txnId = upiLiteTxnBridgeData.getTxnId();
            if (txnId == null || StringsKt.isBlank(txnId)) {
                upiLiteTxnBridgeData.setTxnId(ZTkvew3.fIz14cTt());
            }
            MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a = MoneyTransferImplProvider.INSTANCE.eszJ2B0a();
            if (moneyTransferImplProviderEszJ2B0a != null) {
                Intrinsics.checkNotNull(upiLiteTxnBridgeData);
                moneyTransferImplProviderEszJ2B0a.k1RnCK1W(this, upiLiteTxnBridgeData, new Function0() { // from class: net.one97.paytm.upi.AfGFIA
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpiLiteHandlerActivity.rNBr2J6(this.njNibPNp);
                    }
                });
            }
        } catch (Exception e10) {
            qLTwSRg(false, "unable to parse txnBridgeData. exception -> " + e10.getMessage());
        }
    }

    public final void vzUOf(String result) {
        setResult(-1, new Intent().putExtra("payload", result));
        finish();
    }

    public final void xDFeab8G(final String txnId, String lrn, final String topUpAmount, final String payeeVpa, final String payeeName, final boolean isInitialTopUp, final String logoUrl, final String flowName, final String bioAuthRef) {
        if (sRtu3PUY(lrn, txnId, topUpAmount, payeeName, logoUrl)) {
            final UpiLrnDetails upiLrnDetails = (UpiLrnDetails) new Gson().fromJson(lrn, UpiLrnDetails.class);
            UpiPluginAuthHelper upiPluginAuthHelper = UpiPluginAuthHelper.eszJ2B0a;
            String accRefId = upiLrnDetails.getAccRefId();
            Intrinsics.checkNotNull(accRefId);
            upiPluginAuthHelper.nyeBEo(accRefId, new Function1() { // from class: net.one97.paytm.upi.RNKsLmd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiLiteHandlerActivity.qfNLGfG(this.njNibPNp, txnId, topUpAmount, upiLrnDetails, payeeVpa, payeeName, isInitialTopUp, logoUrl, flowName, bioAuthRef, (String) obj);
                }
            });
            return;
        }
        String strAjI4U = XVd5q.eszJ2B0a.ajI4U();
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage("H5 passing data is invalid");
        Unit unit = Unit.INSTANCE;
        iKLSkMU1(strAjI4U, n1vNRFSd);
    }

    public final Pair xnFvJEz(UpiLiteTxnBridgeData data) {
        String lrn;
        String accRefId;
        String status;
        for (Map.Entry entry : MapsKt.mapOf(TuplesKt.to("txnType", data.getTxnType()), TuplesKt.to("pspName", data.getPspName()), TuplesKt.to(SDKConstants.PAYER_VPA, data.getPayerVpa()), TuplesKt.to("payerMobileNo", data.getPayerMobileNo()), TuplesKt.to(SDKConstants.PAYEE_VPA, data.getPayeeVpa()), TuplesKt.to(CJRQRScanResultModel.KEY_PAYEE_TYPE, data.getPayeeType()), TuplesKt.to("payeeName", data.getPayeeName()), TuplesKt.to("amount", data.getAmount()), TuplesKt.to("checkStatusPolling", data.getCheckStatusPolling())).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 == null || str2.length() == 0) {
                return new Pair(Boolean.FALSE, str + " is mandatory.");
            }
        }
        UpiLrnDetails lrnBlock = data.getLrnBlock();
        return (lrnBlock == null || (lrn = lrnBlock.getLrn()) == null || StringsKt.isBlank(lrn) || (accRefId = lrnBlock.getAccRefId()) == null || StringsKt.isBlank(accRefId) || (status = lrnBlock.getStatus()) == null || StringsKt.isBlank(status) || lrnBlock.getUpiCredsAllowed().isEmpty()) ? new Pair(Boolean.FALSE, "Invalid or missing lrnBlock data.") : new Pair(Boolean.TRUE, null);
    }
}
