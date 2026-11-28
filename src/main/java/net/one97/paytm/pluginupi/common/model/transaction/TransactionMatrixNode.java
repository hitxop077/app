package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.ItX6BnZf, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\tj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ8\u0010\u0014\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\tj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\nHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jr\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u000320\b\u0002\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\tj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\nHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010$RJ\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\tj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u0001`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/ItX6BnZf;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "destinationPaymentIdentifier", "combinationName", "Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;", "limits", "paymentMode", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extendedInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;Ljava/lang/String;Ljava/util/HashMap;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;", "component4", "component5", "()Ljava/util/HashMap;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;Ljava/lang/String;Ljava/util/HashMap;)Lnet/one97/paytm/pluginupi/common/model/transaction/ItX6BnZf;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDestinationPaymentIdentifier", "setDestinationPaymentIdentifier", "(Ljava/lang/String;)V", "getCombinationName", "setCombinationName", "Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;", "getLimits", "setLimits", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Bv3FS;)V", "getPaymentMode", "setPaymentMode", "Ljava/util/HashMap;", "getExtendedInfo", "setExtendedInfo", "(Ljava/util/HashMap;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionMatrixNode extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("combinationName")
    private String combinationName;

    @SerializedName("destinationPaymentIdentifier")
    private String destinationPaymentIdentifier;

    @SerializedName("extendedInfo")
    private HashMap<String, String> extendedInfo;

    @SerializedName("limits")
    private Limits limits;

    @SerializedName("paymentMode")
    private String paymentMode;

    public TransactionMatrixNode() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionMatrixNode copy$default(TransactionMatrixNode transactionMatrixNode, String str, String str2, Limits limits, String str3, HashMap map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transactionMatrixNode.destinationPaymentIdentifier;
        }
        if ((i10 & 2) != 0) {
            str2 = transactionMatrixNode.combinationName;
        }
        if ((i10 & 4) != 0) {
            limits = transactionMatrixNode.limits;
        }
        if ((i10 & 8) != 0) {
            str3 = transactionMatrixNode.paymentMode;
        }
        if ((i10 & 16) != 0) {
            map = transactionMatrixNode.extendedInfo;
        }
        HashMap map2 = map;
        Limits limits2 = limits;
        return transactionMatrixNode.copy(str, str2, limits2, str3, map2);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDestinationPaymentIdentifier() {
        return this.destinationPaymentIdentifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCombinationName() {
        return this.combinationName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final HashMap<String, String> component5() {
        return this.extendedInfo;
    }

    public final TransactionMatrixNode copy(String destinationPaymentIdentifier, String combinationName, Limits limits, String paymentMode, HashMap<String, String> extendedInfo) {
        return new TransactionMatrixNode(destinationPaymentIdentifier, combinationName, limits, paymentMode, extendedInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionMatrixNode)) {
            return false;
        }
        TransactionMatrixNode transactionMatrixNode = (TransactionMatrixNode) other;
        return Intrinsics.areEqual(this.destinationPaymentIdentifier, transactionMatrixNode.destinationPaymentIdentifier) && Intrinsics.areEqual(this.combinationName, transactionMatrixNode.combinationName) && Intrinsics.areEqual(this.limits, transactionMatrixNode.limits) && Intrinsics.areEqual(this.paymentMode, transactionMatrixNode.paymentMode) && Intrinsics.areEqual(this.extendedInfo, transactionMatrixNode.extendedInfo);
    }

    public final String getCombinationName() {
        return this.combinationName;
    }

    public final String getDestinationPaymentIdentifier() {
        return this.destinationPaymentIdentifier;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final Limits getLimits() {
        return this.limits;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public int hashCode() {
        String str = this.destinationPaymentIdentifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.combinationName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Limits limits = this.limits;
        int iHashCode3 = (iHashCode2 + (limits == null ? 0 : limits.hashCode())) * 31;
        String str3 = this.paymentMode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final void setCombinationName(String str) {
        this.combinationName = str;
    }

    public final void setDestinationPaymentIdentifier(String str) {
        this.destinationPaymentIdentifier = str;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setLimits(Limits limits) {
        this.limits = limits;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public String toString() {
        return "TransactionMatrixNode(destinationPaymentIdentifier=" + this.destinationPaymentIdentifier + ", combinationName=" + this.combinationName + ", limits=" + this.limits + ", paymentMode=" + this.paymentMode + ", extendedInfo=" + this.extendedInfo + ")";
    }

    public /* synthetic */ TransactionMatrixNode(String str, String str2, Limits limits, String str3, HashMap map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : limits, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : map);
    }

    public TransactionMatrixNode(String str, String str2, Limits limits, String str3, HashMap<String, String> map) {
        this.destinationPaymentIdentifier = str;
        this.combinationName = str2;
        this.limits = limits;
        this.paymentMode = str3;
        this.extendedInfo = map;
    }
}
