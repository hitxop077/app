package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p289jd.Bv3FS;
import p289jd.PassbookEventFluxBankModel;
import p289jd.UTHInstrument;
import p289jd.VVpVRy;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b5\u0010-J\u0010\u00106\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b6\u0010-J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010-J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010-J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010-J\u0010\u0010:\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b:\u0010-J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010-J\u0010\u0010<\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bB\u0010-J\u0010\u0010C\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bE\u0010-J\u0012\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bF\u0010-J\u0012\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bG\u0010-J\u0010\u0010H\u001a\u00020!HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010-J\u0012\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bK\u0010-J\u0012\u0010L\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bN\u00102Jº\u0002\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bQ\u0010-J\u0010\u0010R\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bR\u0010SJ\u001a\u0010V\u001a\u00020!2\b\u0010U\u001a\u0004\u0018\u00010THÖ\u0003¢\u0006\u0004\bV\u0010WR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010X\u001a\u0004\bY\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b[\u0010-R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\\\u001a\u0004\b]\u0010/R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010Z\u001a\u0004\b^\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010_\u001a\u0004\b`\u00102R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010a\u001a\u0004\bb\u00104R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010Z\u001a\u0004\bc\u0010-R\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Z\u001a\u0004\bd\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010Z\u001a\u0004\be\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\bf\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Z\u001a\u0004\bg\u0010-R\u001a\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010Z\u001a\u0004\bh\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Z\u001a\u0004\bi\u0010-R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010j\u001a\u0004\bk\u0010=R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010l\u001a\u0004\bm\u0010?\"\u0004\bn\u0010oR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010p\u001a\u0004\bq\u0010A\"\u0004\br\u0010sR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010Z\u001a\u0004\bt\u0010-\"\u0004\bu\u0010vR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010w\u001a\u0004\bx\u0010D\"\u0004\by\u0010zR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010Z\u001a\u0004\b{\u0010-\"\u0004\b|\u0010vR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010Z\u001a\u0004\b}\u0010-R\u001c\u0010 \u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Z\u001a\u0004\b~\u0010-R\u001a\u0010\"\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u007f\u001a\u0004\b\"\u0010IR\u001d\u0010#\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b#\u0010Z\u001a\u0005\b\u0080\u0001\u0010-R\u001d\u0010$\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010Z\u001a\u0005\b\u0081\u0001\u0010-R\u001e\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010MR\u001d\u0010'\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b'\u0010_\u001a\u0005\b\u0084\u0001\u00102¨\u0006\u0085\u0001"}, d2 = {"Lnet/one97/paytm/eventflux/model/PassbookEventFluxGenericModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Ljd/Bv3FS;", "statusKey", "", "amount", "", "Ljd/U080F;", "uthInstrumentList", "instrumentImgUrl", "", "instrumentResId", "", "txnDate", "txnId", "secondPartyName", "secondPartyPhone", "secondPartyImgUrl", "secondPartyVpa", "firstPartyName", "firstPartyVpa", "Ljd/VVpVRy;", "txnIndicator", "Ljd/SFMiYa;", "txnMode", "Lnet/one97/paytm/eventflux/model/MY3jR;", "dedupeCategory", "message", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "metaData", "remarks", "repeatPaymentUrl", "", "isSelfTransfer", "secondPartyIdentifierType", "secondPartyIdentifier", "Ljd/HicDZW;", "secondPartyBankDetail", "txnType", "<init>", "(Ljd/Bv3FS;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljd/VVpVRy;Ljd/SFMiYa;Lnet/one97/paytm/eventflux/model/MY3jR;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljd/HicDZW;Ljava/lang/Integer;)V", "component1", "()Ljd/Bv3FS;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "component5", "()Ljava/lang/Integer;", "component6", "()J", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Ljd/VVpVRy;", "component15", "()Ljd/SFMiYa;", "component16", "()Lnet/one97/paytm/eventflux/model/MY3jR;", "component17", "component18", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "component19", "component20", "component21", "component22", "()Z", "component23", "component24", "component25", "()Ljd/HicDZW;", "component26", "copy", "(Ljd/Bv3FS;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljd/VVpVRy;Ljd/SFMiYa;Lnet/one97/paytm/eventflux/model/MY3jR;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljd/HicDZW;Ljava/lang/Integer;)Lnet/one97/paytm/eventflux/model/PassbookEventFluxGenericModel;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljd/Bv3FS;", "getStatusKey", "Ljava/lang/String;", "getAmount", "Ljava/util/List;", "getUthInstrumentList", "getInstrumentImgUrl", "Ljava/lang/Integer;", "getInstrumentResId", "J", "getTxnDate", "getTxnId", "getSecondPartyName", "getSecondPartyPhone", "getSecondPartyImgUrl", "getSecondPartyVpa", "getFirstPartyName", "getFirstPartyVpa", "Ljd/VVpVRy;", "getTxnIndicator", "Ljd/SFMiYa;", "getTxnMode", "setTxnMode", "(Ljd/SFMiYa;)V", "Lnet/one97/paytm/eventflux/model/MY3jR;", "getDedupeCategory", "setDedupeCategory", "(Lnet/one97/paytm/eventflux/model/MY3jR;)V", "getMessage", "setMessage", "(Ljava/lang/String;)V", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getVerticalId", "setVerticalId", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "getMetaData", "setMetaData", "getRemarks", "getRepeatPaymentUrl", "Z", "getSecondPartyIdentifierType", "getSecondPartyIdentifier", "Ljd/HicDZW;", "getSecondPartyBankDetail", "getTxnType", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PassbookEventFluxGenericModel extends GU39Hcg {

    @SerializedName("amount")
    private final String amount;

    @SerializedName("dedupeCategory")
    private MY3jR dedupeCategory;

    @SerializedName("firstPartyName")
    private final String firstPartyName;

    @SerializedName("firstPartyVpa")
    private final String firstPartyVpa;

    @SerializedName("instrumentImgUrl")
    private final String instrumentImgUrl;

    @SerializedName("instrumentResId")
    private final Integer instrumentResId;

    @SerializedName("isSelfTransfer")
    private final boolean isSelfTransfer;

    @SerializedName("message")
    private String message;

    @SerializedName("metaData")
    private String metaData;

    @SerializedName("remarks")
    private final String remarks;

    @SerializedName("repeatPaymentUrl")
    private final String repeatPaymentUrl;

    @SerializedName("secondPartyBankDetail")
    private final PassbookEventFluxBankModel secondPartyBankDetail;

    @SerializedName("secondPartyIdentifier")
    private final String secondPartyIdentifier;

    @SerializedName("secondPartyIdentifierType")
    private final String secondPartyIdentifierType;

    @SerializedName("secondPartyImgUrl")
    private final String secondPartyImgUrl;

    @SerializedName("secondPartyName")
    private final String secondPartyName;

    @SerializedName("secondPartyPhone")
    private final String secondPartyPhone;

    @SerializedName("secondPartyVpa")
    private final String secondPartyVpa;

    @SerializedName("statusKey")
    private final Bv3FS statusKey;

    @SerializedName("txnDate")
    private final long txnDate;

    @SerializedName("txnId")
    private final String txnId;

    @SerializedName("txnIndicator")
    private final VVpVRy txnIndicator;

    @SerializedName("txnMode")
    private p289jd.SFMiYa txnMode;

    @SerializedName("txnType")
    private final Integer txnType;

    @SerializedName("instrument")
    private final List<UTHInstrument> uthInstrumentList;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    private CJRCommonNetworkCall.VerticalId verticalId;

    public /* synthetic */ PassbookEventFluxGenericModel(Bv3FS bv3FS, String str, List list, String str2, Integer num, long j10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, VVpVRy vVpVRy, p289jd.SFMiYa sFMiYa, MY3jR mY3jR, String str10, CJRCommonNetworkCall.VerticalId verticalId, String str11, String str12, String str13, boolean z10, String str14, String str15, PassbookEventFluxBankModel passbookEventFluxBankModel, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bv3FS, str, list, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : num, j10, str3, str4, (i10 & 256) != 0 ? null : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, str8, (i10 & 4096) != 0 ? null : str9, vVpVRy, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? p289jd.SFMiYa.DEFAULT : sFMiYa, (32768 & i10) != 0 ? MY3jR.RFQ3AA8.aXYSYCVY : mY3jR, str10, verticalId, (262144 & i10) != 0 ? null : str11, (524288 & i10) != 0 ? null : str12, (1048576 & i10) != 0 ? null : str13, (2097152 & i10) != 0 ? false : z10, (4194304 & i10) != 0 ? null : str14, (8388608 & i10) != 0 ? null : str15, (16777216 & i10) != 0 ? null : passbookEventFluxBankModel, (i10 & 33554432) != 0 ? null : num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PassbookEventFluxGenericModel copy$default(PassbookEventFluxGenericModel passbookEventFluxGenericModel, Bv3FS bv3FS, String str, List list, String str2, Integer num, long j10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, VVpVRy vVpVRy, p289jd.SFMiYa sFMiYa, MY3jR mY3jR, String str10, CJRCommonNetworkCall.VerticalId verticalId, String str11, String str12, String str13, boolean z10, String str14, String str15, PassbookEventFluxBankModel passbookEventFluxBankModel, Integer num2, int i10, Object obj) {
        Integer num3;
        PassbookEventFluxBankModel passbookEventFluxBankModel2;
        Bv3FS bv3FS2 = (i10 & 1) != 0 ? passbookEventFluxGenericModel.statusKey : bv3FS;
        String str16 = (i10 & 2) != 0 ? passbookEventFluxGenericModel.amount : str;
        List list2 = (i10 & 4) != 0 ? passbookEventFluxGenericModel.uthInstrumentList : list;
        String str17 = (i10 & 8) != 0 ? passbookEventFluxGenericModel.instrumentImgUrl : str2;
        Integer num4 = (i10 & 16) != 0 ? passbookEventFluxGenericModel.instrumentResId : num;
        long j11 = (i10 & 32) != 0 ? passbookEventFluxGenericModel.txnDate : j10;
        String str18 = (i10 & 64) != 0 ? passbookEventFluxGenericModel.txnId : str3;
        String str19 = (i10 & 128) != 0 ? passbookEventFluxGenericModel.secondPartyName : str4;
        String str20 = (i10 & 256) != 0 ? passbookEventFluxGenericModel.secondPartyPhone : str5;
        String str21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? passbookEventFluxGenericModel.secondPartyImgUrl : str6;
        String str22 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? passbookEventFluxGenericModel.secondPartyVpa : str7;
        String str23 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? passbookEventFluxGenericModel.firstPartyName : str8;
        String str24 = (i10 & 4096) != 0 ? passbookEventFluxGenericModel.firstPartyVpa : str9;
        Bv3FS bv3FS3 = bv3FS2;
        VVpVRy vVpVRy2 = (i10 & 8192) != 0 ? passbookEventFluxGenericModel.txnIndicator : vVpVRy;
        p289jd.SFMiYa sFMiYa2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? passbookEventFluxGenericModel.txnMode : sFMiYa;
        MY3jR mY3jR2 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? passbookEventFluxGenericModel.dedupeCategory : mY3jR;
        String str25 = (i10 & 65536) != 0 ? passbookEventFluxGenericModel.message : str10;
        CJRCommonNetworkCall.VerticalId verticalId2 = (i10 & 131072) != 0 ? passbookEventFluxGenericModel.verticalId : verticalId;
        String str26 = (i10 & 262144) != 0 ? passbookEventFluxGenericModel.metaData : str11;
        String str27 = (i10 & 524288) != 0 ? passbookEventFluxGenericModel.remarks : str12;
        String str28 = (i10 & 1048576) != 0 ? passbookEventFluxGenericModel.repeatPaymentUrl : str13;
        boolean z11 = (i10 & 2097152) != 0 ? passbookEventFluxGenericModel.isSelfTransfer : z10;
        String str29 = (i10 & 4194304) != 0 ? passbookEventFluxGenericModel.secondPartyIdentifierType : str14;
        String str30 = (i10 & 8388608) != 0 ? passbookEventFluxGenericModel.secondPartyIdentifier : str15;
        PassbookEventFluxBankModel passbookEventFluxBankModel3 = (i10 & 16777216) != 0 ? passbookEventFluxGenericModel.secondPartyBankDetail : passbookEventFluxBankModel;
        if ((i10 & 33554432) != 0) {
            passbookEventFluxBankModel2 = passbookEventFluxBankModel3;
            num3 = passbookEventFluxGenericModel.txnType;
        } else {
            num3 = num2;
            passbookEventFluxBankModel2 = passbookEventFluxBankModel3;
        }
        return passbookEventFluxGenericModel.copy(bv3FS3, str16, list2, str17, num4, j11, str18, str19, str20, str21, str22, str23, str24, vVpVRy2, sFMiYa2, mY3jR2, str25, verticalId2, str26, str27, str28, z11, str29, str30, passbookEventFluxBankModel2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bv3FS getStatusKey() {
        return this.statusKey;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSecondPartyImgUrl() {
        return this.secondPartyImgUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondPartyVpa() {
        return this.secondPartyVpa;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFirstPartyName() {
        return this.firstPartyName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFirstPartyVpa() {
        return this.firstPartyVpa;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final VVpVRy getTxnIndicator() {
        return this.txnIndicator;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final p289jd.SFMiYa getTxnMode() {
        return this.txnMode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MY3jR getDedupeCategory() {
        return this.dedupeCategory;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getRemarks() {
        return this.remarks;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getRepeatPaymentUrl() {
        return this.repeatPaymentUrl;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSecondPartyIdentifierType() {
        return this.secondPartyIdentifierType;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSecondPartyIdentifier() {
        return this.secondPartyIdentifier;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final PassbookEventFluxBankModel getSecondPartyBankDetail() {
        return this.secondPartyBankDetail;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getTxnType() {
        return this.txnType;
    }

    public final List<UTHInstrument> component3() {
        return this.uthInstrumentList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstrumentImgUrl() {
        return this.instrumentImgUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getInstrumentResId() {
        return this.instrumentResId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSecondPartyName() {
        return this.secondPartyName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSecondPartyPhone() {
        return this.secondPartyPhone;
    }

    public final PassbookEventFluxGenericModel copy(Bv3FS statusKey, String amount, List<UTHInstrument> uthInstrumentList, String instrumentImgUrl, Integer instrumentResId, long txnDate, String txnId, String secondPartyName, String secondPartyPhone, String secondPartyImgUrl, String secondPartyVpa, String firstPartyName, String firstPartyVpa, VVpVRy txnIndicator, p289jd.SFMiYa txnMode, MY3jR dedupeCategory, String message, CJRCommonNetworkCall.VerticalId verticalId, String metaData, String remarks, String repeatPaymentUrl, boolean isSelfTransfer, String secondPartyIdentifierType, String secondPartyIdentifier, PassbookEventFluxBankModel secondPartyBankDetail, Integer txnType) {
        Intrinsics.checkNotNullParameter(statusKey, "statusKey");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(uthInstrumentList, "uthInstrumentList");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(secondPartyName, "secondPartyName");
        Intrinsics.checkNotNullParameter(firstPartyName, "firstPartyName");
        Intrinsics.checkNotNullParameter(txnIndicator, "txnIndicator");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new PassbookEventFluxGenericModel(statusKey, amount, uthInstrumentList, instrumentImgUrl, instrumentResId, txnDate, txnId, secondPartyName, secondPartyPhone, secondPartyImgUrl, secondPartyVpa, firstPartyName, firstPartyVpa, txnIndicator, txnMode, dedupeCategory, message, verticalId, metaData, remarks, repeatPaymentUrl, isSelfTransfer, secondPartyIdentifierType, secondPartyIdentifier, secondPartyBankDetail, txnType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassbookEventFluxGenericModel)) {
            return false;
        }
        PassbookEventFluxGenericModel passbookEventFluxGenericModel = (PassbookEventFluxGenericModel) other;
        return this.statusKey == passbookEventFluxGenericModel.statusKey && Intrinsics.areEqual(this.amount, passbookEventFluxGenericModel.amount) && Intrinsics.areEqual(this.uthInstrumentList, passbookEventFluxGenericModel.uthInstrumentList) && Intrinsics.areEqual(this.instrumentImgUrl, passbookEventFluxGenericModel.instrumentImgUrl) && Intrinsics.areEqual(this.instrumentResId, passbookEventFluxGenericModel.instrumentResId) && this.txnDate == passbookEventFluxGenericModel.txnDate && Intrinsics.areEqual(this.txnId, passbookEventFluxGenericModel.txnId) && Intrinsics.areEqual(this.secondPartyName, passbookEventFluxGenericModel.secondPartyName) && Intrinsics.areEqual(this.secondPartyPhone, passbookEventFluxGenericModel.secondPartyPhone) && Intrinsics.areEqual(this.secondPartyImgUrl, passbookEventFluxGenericModel.secondPartyImgUrl) && Intrinsics.areEqual(this.secondPartyVpa, passbookEventFluxGenericModel.secondPartyVpa) && Intrinsics.areEqual(this.firstPartyName, passbookEventFluxGenericModel.firstPartyName) && Intrinsics.areEqual(this.firstPartyVpa, passbookEventFluxGenericModel.firstPartyVpa) && this.txnIndicator == passbookEventFluxGenericModel.txnIndicator && this.txnMode == passbookEventFluxGenericModel.txnMode && Intrinsics.areEqual(this.dedupeCategory, passbookEventFluxGenericModel.dedupeCategory) && Intrinsics.areEqual(this.message, passbookEventFluxGenericModel.message) && this.verticalId == passbookEventFluxGenericModel.verticalId && Intrinsics.areEqual(this.metaData, passbookEventFluxGenericModel.metaData) && Intrinsics.areEqual(this.remarks, passbookEventFluxGenericModel.remarks) && Intrinsics.areEqual(this.repeatPaymentUrl, passbookEventFluxGenericModel.repeatPaymentUrl) && this.isSelfTransfer == passbookEventFluxGenericModel.isSelfTransfer && Intrinsics.areEqual(this.secondPartyIdentifierType, passbookEventFluxGenericModel.secondPartyIdentifierType) && Intrinsics.areEqual(this.secondPartyIdentifier, passbookEventFluxGenericModel.secondPartyIdentifier) && Intrinsics.areEqual(this.secondPartyBankDetail, passbookEventFluxGenericModel.secondPartyBankDetail) && Intrinsics.areEqual(this.txnType, passbookEventFluxGenericModel.txnType);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final MY3jR getDedupeCategory() {
        return this.dedupeCategory;
    }

    public final String getFirstPartyName() {
        return this.firstPartyName;
    }

    public final String getFirstPartyVpa() {
        return this.firstPartyVpa;
    }

    public final String getInstrumentImgUrl() {
        return this.instrumentImgUrl;
    }

    public final Integer getInstrumentResId() {
        return this.instrumentResId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMetaData() {
        return this.metaData;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public final String getRepeatPaymentUrl() {
        return this.repeatPaymentUrl;
    }

    public final PassbookEventFluxBankModel getSecondPartyBankDetail() {
        return this.secondPartyBankDetail;
    }

    public final String getSecondPartyIdentifier() {
        return this.secondPartyIdentifier;
    }

    public final String getSecondPartyIdentifierType() {
        return this.secondPartyIdentifierType;
    }

    public final String getSecondPartyImgUrl() {
        return this.secondPartyImgUrl;
    }

    public final String getSecondPartyName() {
        return this.secondPartyName;
    }

    public final String getSecondPartyPhone() {
        return this.secondPartyPhone;
    }

    public final String getSecondPartyVpa() {
        return this.secondPartyVpa;
    }

    public final Bv3FS getStatusKey() {
        return this.statusKey;
    }

    public final long getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final VVpVRy getTxnIndicator() {
        return this.txnIndicator;
    }

    public final p289jd.SFMiYa getTxnMode() {
        return this.txnMode;
    }

    public final Integer getTxnType() {
        return this.txnType;
    }

    public final List<UTHInstrument> getUthInstrumentList() {
        return this.uthInstrumentList;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        int iHashCode = ((((this.statusKey.hashCode() * 31) + this.amount.hashCode()) * 31) + this.uthInstrumentList.hashCode()) * 31;
        String str = this.instrumentImgUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.instrumentResId;
        int iHashCode3 = (((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.txnDate)) * 31) + this.txnId.hashCode()) * 31) + this.secondPartyName.hashCode()) * 31;
        String str2 = this.secondPartyPhone;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secondPartyImgUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondPartyVpa;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.firstPartyName.hashCode()) * 31;
        String str5 = this.firstPartyVpa;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.txnIndicator.hashCode()) * 31;
        p289jd.SFMiYa sFMiYa = this.txnMode;
        int iHashCode8 = (iHashCode7 + (sFMiYa == null ? 0 : sFMiYa.hashCode())) * 31;
        MY3jR mY3jR = this.dedupeCategory;
        int iHashCode9 = (iHashCode8 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str6 = this.message;
        int iHashCode10 = (((iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.verticalId.hashCode()) * 31;
        String str7 = this.metaData;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.remarks;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.repeatPaymentUrl;
        int iHashCode13 = (((iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isSelfTransfer)) * 31;
        String str10 = this.secondPartyIdentifierType;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.secondPartyIdentifier;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        PassbookEventFluxBankModel passbookEventFluxBankModel = this.secondPartyBankDetail;
        int iHashCode16 = (iHashCode15 + (passbookEventFluxBankModel == null ? 0 : passbookEventFluxBankModel.hashCode())) * 31;
        Integer num2 = this.txnType;
        return iHashCode16 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setDedupeCategory(MY3jR mY3jR) {
        this.dedupeCategory = mY3jR;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMetaData(String str) {
        this.metaData = str;
    }

    public final void setTxnMode(p289jd.SFMiYa sFMiYa) {
        this.txnMode = sFMiYa;
    }

    public final void setVerticalId(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.verticalId = verticalId;
    }

    public String toString() {
        return "PassbookEventFluxGenericModel(statusKey=" + this.statusKey + ", amount=" + this.amount + ", uthInstrumentList=" + this.uthInstrumentList + ", instrumentImgUrl=" + this.instrumentImgUrl + ", instrumentResId=" + this.instrumentResId + ", txnDate=" + this.txnDate + ", txnId=" + this.txnId + ", secondPartyName=" + this.secondPartyName + ", secondPartyPhone=" + this.secondPartyPhone + ", secondPartyImgUrl=" + this.secondPartyImgUrl + ", secondPartyVpa=" + this.secondPartyVpa + ", firstPartyName=" + this.firstPartyName + ", firstPartyVpa=" + this.firstPartyVpa + ", txnIndicator=" + this.txnIndicator + ", txnMode=" + this.txnMode + ", dedupeCategory=" + this.dedupeCategory + ", message=" + this.message + ", verticalId=" + this.verticalId + ", metaData=" + this.metaData + ", remarks=" + this.remarks + ", repeatPaymentUrl=" + this.repeatPaymentUrl + ", isSelfTransfer=" + this.isSelfTransfer + ", secondPartyIdentifierType=" + this.secondPartyIdentifierType + ", secondPartyIdentifier=" + this.secondPartyIdentifier + ", secondPartyBankDetail=" + this.secondPartyBankDetail + ", txnType=" + this.txnType + ")";
    }

    public PassbookEventFluxGenericModel(Bv3FS statusKey, String amount, List<UTHInstrument> uthInstrumentList, String str, Integer num, long j10, String txnId, String secondPartyName, String str2, String str3, String str4, String firstPartyName, String str5, VVpVRy txnIndicator, p289jd.SFMiYa sFMiYa, MY3jR mY3jR, String str6, CJRCommonNetworkCall.VerticalId verticalId, String str7, String str8, String str9, boolean z10, String str10, String str11, PassbookEventFluxBankModel passbookEventFluxBankModel, Integer num2) {
        Intrinsics.checkNotNullParameter(statusKey, "statusKey");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(uthInstrumentList, "uthInstrumentList");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(secondPartyName, "secondPartyName");
        Intrinsics.checkNotNullParameter(firstPartyName, "firstPartyName");
        Intrinsics.checkNotNullParameter(txnIndicator, "txnIndicator");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.statusKey = statusKey;
        this.amount = amount;
        this.uthInstrumentList = uthInstrumentList;
        this.instrumentImgUrl = str;
        this.instrumentResId = num;
        this.txnDate = j10;
        this.txnId = txnId;
        this.secondPartyName = secondPartyName;
        this.secondPartyPhone = str2;
        this.secondPartyImgUrl = str3;
        this.secondPartyVpa = str4;
        this.firstPartyName = firstPartyName;
        this.firstPartyVpa = str5;
        this.txnIndicator = txnIndicator;
        this.txnMode = sFMiYa;
        this.dedupeCategory = mY3jR;
        this.message = str6;
        this.verticalId = verticalId;
        this.metaData = str7;
        this.remarks = str8;
        this.repeatPaymentUrl = str9;
        this.isSelfTransfer = z10;
        this.secondPartyIdentifierType = str10;
        this.secondPartyIdentifier = str11;
        this.secondPartyBankDetail = passbookEventFluxBankModel;
        this.txnType = num2;
    }
}
