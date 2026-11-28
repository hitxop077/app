package net.one97.paytm.recharge.model.automatic;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.model.CJRAutomaticSubscriptionHistory;
import p481pm.AAnYcst;
import p497q7.SFMiYa;
import p777zl.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010G\u001a\u0004\u0018\u00010\tJ\u0006\u0010H\u001a\u00020\tJ\u0006\u0010I\u001a\u00020\u000eJ\u000e\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020LJ\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020\tJ\b\u0010P\u001a\u0004\u0018\u00010\tJ\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0006HÆ\u0003J\t\u0010S\u001a\u00020\u0006HÆ\u0003J\t\u0010T\u001a\u00020\tHÆ\u0003J\t\u0010U\u001a\u00020\tHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010W\u001a\u00020\tHÆ\u0003J\t\u0010X\u001a\u00020\u000eHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010Z\u001a\u00020\u0006HÆ\u0003J\t\u0010[\u001a\u00020\u0012HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\t\u0010^\u001a\u00020\tHÆ\u0003J\t\u0010_\u001a\u00020\u000eHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003JÑ\u0001\u0010c\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010d\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010gHÖ\u0003J\t\u0010h\u001a\u00020\u000eHÖ\u0001J\t\u0010i\u001a\u00020\tHÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R \u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010%\"\u0004\b(\u0010)R\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010%\"\u0004\b+\u0010)R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010%\"\u0004\b1\u0010)R\u001e\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\"\"\u0004\b3\u00104R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010%\"\u0004\b<\u0010)R\u001e\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010%\"\u0004\b>\u0010)R\u001e\u0010\u0017\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010-\"\u0004\b@\u0010/R \u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010%\"\u0004\bB\u0010)R \u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010%\"\u0004\bD\u0010)R \u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010%\"\u0004\bF\u0010)¨\u0006j"}, d2 = {"Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionItemModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", SFMiYa.CASHBACK_SCREEN_HISTORY, "", "Lnet/one97/paytm/recharge/model/CJRAutomaticSubscriptionHistory;", "parentOrderId", "", SFMiYa.SUBSCRIPTION_ID, "pgSubscriptionId", "", SFMiYa.FAV_RECHARGE_NUMBER, "dueDate", "creationDate", "status", "", "dueAmt", SFMiYa.FAV_PRODUCT_ID, "product", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionProductModel;", "paymentInfo", "Lnet/one97/paytm/recharge/model/automatic/AutomaticProductInfo;", SFMiYa.NICKNAME, "paymentMode", "daysBeforeRenewal", "paymentDate", "paymentBank", "issuerDisplayName", "<init>", "(Ljava/util/List;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JLnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionProductModel;Lnet/one97/paytm/recharge/model/automatic/AutomaticProductInfo;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHistory", "()Ljava/util/List;", "setHistory", "(Ljava/util/List;)V", "getParentOrderId", "()J", "getSubscriptionId", "getPgSubscriptionId", "()Ljava/lang/String;", "getRechargeNumber", "getDueDate", "setDueDate", "(Ljava/lang/String;)V", "getCreationDate", "setCreationDate", "getStatus", "()I", "setStatus", "(I)V", "getDueAmt", "setDueAmt", "getProductId", "setProductId", "(J)V", "getProduct", "()Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionProductModel;", "getPaymentInfo", "()Lnet/one97/paytm/recharge/model/automatic/AutomaticProductInfo;", "setPaymentInfo", "(Lnet/one97/paytm/recharge/model/automatic/AutomaticProductInfo;)V", "getNickname", "setNickname", "getPaymentMode", "setPaymentMode", "getDaysBeforeRenewal", "setDaysBeforeRenewal", "getPaymentDate", "setPaymentDate", "getPaymentBank", "setPaymentBank", "getIssuerDisplayName", "setIssuerDisplayName", "getLastBillPaidDate", "getLastBillPaidAmount", "getPaymentStatusCode", "getAutomaticPaymentStatusMessage", "context", "Landroid/content/Context;", "toggleStatus", "", "getOperatorNameWithCircle", "getPayType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRAutomaticSubscriptionItemModel implements IJRDataModel {

    @SerializedName("creation_date")
    private String creationDate;

    @SerializedName(SFMiYa.DAYS_BEFORE_RENEWAL)
    private int daysBeforeRenewal;

    @SerializedName("due_amt")
    private String dueAmt;

    @SerializedName("due_date")
    private String dueDate;

    @SerializedName(SFMiYa.CASHBACK_SCREEN_HISTORY)
    private List<CJRAutomaticSubscriptionHistory> history;

    @SerializedName("issuerDisplayName")
    private String issuerDisplayName;

    @SerializedName(SFMiYa.NICKNAME)
    private String nickname;

    @SerializedName("parent_order_id")
    private final long parentOrderId;

    @SerializedName("payment_bank")
    private String paymentBank;

    @SerializedName("payment_date")
    private String paymentDate;

    @SerializedName("paymentInfo")
    private AutomaticProductInfo paymentInfo;

    @SerializedName("pay_mode")
    private String paymentMode;

    @SerializedName("pg_subscription_id")
    private final String pgSubscriptionId;

    @SerializedName("product")
    private final CJRAutomaticSubscriptionProductModel product;

    @SerializedName("product_id")
    private long productId;

    @SerializedName("recharge_number")
    private final String rechargeNumber;

    @SerializedName("status")
    private int status;

    @SerializedName(SDKConstants.GA_SUBS_ID)
    private final long subscriptionId;

    public CJRAutomaticSubscriptionItemModel(List<CJRAutomaticSubscriptionHistory> list, long j10, long j11, String pgSubscriptionId, String rechargeNumber, String str, String creationDate, int i10, String str2, long j12, CJRAutomaticSubscriptionProductModel product, AutomaticProductInfo automaticProductInfo, String nickname, String paymentMode, int i11, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(pgSubscriptionId, "pgSubscriptionId");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        Intrinsics.checkNotNullParameter(creationDate, "creationDate");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        this.history = list;
        this.parentOrderId = j10;
        this.subscriptionId = j11;
        this.pgSubscriptionId = pgSubscriptionId;
        this.rechargeNumber = rechargeNumber;
        this.dueDate = str;
        this.creationDate = creationDate;
        this.status = i10;
        this.dueAmt = str2;
        this.productId = j12;
        this.product = product;
        this.paymentInfo = automaticProductInfo;
        this.nickname = nickname;
        this.paymentMode = paymentMode;
        this.daysBeforeRenewal = i11;
        this.paymentDate = str3;
        this.paymentBank = str4;
        this.issuerDisplayName = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRAutomaticSubscriptionItemModel copy$default(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel, List list, long j10, long j11, String str, String str2, String str3, String str4, int i10, String str5, long j12, CJRAutomaticSubscriptionProductModel cJRAutomaticSubscriptionProductModel, AutomaticProductInfo automaticProductInfo, String str6, String str7, int i11, String str8, String str9, String str10, int i12, Object obj) {
        String str11;
        String str12;
        List list2 = (i12 & 1) != 0 ? cJRAutomaticSubscriptionItemModel.history : list;
        long j13 = (i12 & 2) != 0 ? cJRAutomaticSubscriptionItemModel.parentOrderId : j10;
        long j14 = (i12 & 4) != 0 ? cJRAutomaticSubscriptionItemModel.subscriptionId : j11;
        String str13 = (i12 & 8) != 0 ? cJRAutomaticSubscriptionItemModel.pgSubscriptionId : str;
        String str14 = (i12 & 16) != 0 ? cJRAutomaticSubscriptionItemModel.rechargeNumber : str2;
        String str15 = (i12 & 32) != 0 ? cJRAutomaticSubscriptionItemModel.dueDate : str3;
        String str16 = (i12 & 64) != 0 ? cJRAutomaticSubscriptionItemModel.creationDate : str4;
        int i13 = (i12 & 128) != 0 ? cJRAutomaticSubscriptionItemModel.status : i10;
        String str17 = (i12 & 256) != 0 ? cJRAutomaticSubscriptionItemModel.dueAmt : str5;
        long j15 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cJRAutomaticSubscriptionItemModel.productId : j12;
        CJRAutomaticSubscriptionProductModel cJRAutomaticSubscriptionProductModel2 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? cJRAutomaticSubscriptionItemModel.product : cJRAutomaticSubscriptionProductModel;
        List list3 = list2;
        AutomaticProductInfo automaticProductInfo2 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? cJRAutomaticSubscriptionItemModel.paymentInfo : automaticProductInfo;
        String str18 = (i12 & 4096) != 0 ? cJRAutomaticSubscriptionItemModel.nickname : str6;
        String str19 = (i12 & 8192) != 0 ? cJRAutomaticSubscriptionItemModel.paymentMode : str7;
        int i14 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? cJRAutomaticSubscriptionItemModel.daysBeforeRenewal : i11;
        String str20 = (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? cJRAutomaticSubscriptionItemModel.paymentDate : str8;
        String str21 = (i12 & 65536) != 0 ? cJRAutomaticSubscriptionItemModel.paymentBank : str9;
        if ((i12 & 131072) != 0) {
            str12 = str21;
            str11 = cJRAutomaticSubscriptionItemModel.issuerDisplayName;
        } else {
            str11 = str10;
            str12 = str21;
        }
        return cJRAutomaticSubscriptionItemModel.copy(list3, j13, j14, str13, str14, str15, str16, i13, str17, j15, cJRAutomaticSubscriptionProductModel2, automaticProductInfo2, str18, str19, i14, str20, str12, str11);
    }

    public final List<CJRAutomaticSubscriptionHistory> component1() {
        return this.history;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CJRAutomaticSubscriptionProductModel getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AutomaticProductInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getDaysBeforeRenewal() {
        return this.daysBeforeRenewal;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPaymentDate() {
        return this.paymentDate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPaymentBank() {
        return this.paymentBank;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIssuerDisplayName() {
        return this.issuerDisplayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getParentOrderId() {
        return this.parentOrderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPgSubscriptionId() {
        return this.pgSubscriptionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRechargeNumber() {
        return this.rechargeNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDueDate() {
        return this.dueDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreationDate() {
        return this.creationDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDueAmt() {
        return this.dueAmt;
    }

    public final CJRAutomaticSubscriptionItemModel copy(List<CJRAutomaticSubscriptionHistory> history, long parentOrderId, long subscriptionId, String pgSubscriptionId, String rechargeNumber, String dueDate, String creationDate, int status, String dueAmt, long productId, CJRAutomaticSubscriptionProductModel product, AutomaticProductInfo paymentInfo, String nickname, String paymentMode, int daysBeforeRenewal, String paymentDate, String paymentBank, String issuerDisplayName) {
        Intrinsics.checkNotNullParameter(pgSubscriptionId, "pgSubscriptionId");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        Intrinsics.checkNotNullParameter(creationDate, "creationDate");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        return new CJRAutomaticSubscriptionItemModel(history, parentOrderId, subscriptionId, pgSubscriptionId, rechargeNumber, dueDate, creationDate, status, dueAmt, productId, product, paymentInfo, nickname, paymentMode, daysBeforeRenewal, paymentDate, paymentBank, issuerDisplayName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRAutomaticSubscriptionItemModel)) {
            return false;
        }
        CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel = (CJRAutomaticSubscriptionItemModel) other;
        return Intrinsics.areEqual(this.history, cJRAutomaticSubscriptionItemModel.history) && this.parentOrderId == cJRAutomaticSubscriptionItemModel.parentOrderId && this.subscriptionId == cJRAutomaticSubscriptionItemModel.subscriptionId && Intrinsics.areEqual(this.pgSubscriptionId, cJRAutomaticSubscriptionItemModel.pgSubscriptionId) && Intrinsics.areEqual(this.rechargeNumber, cJRAutomaticSubscriptionItemModel.rechargeNumber) && Intrinsics.areEqual(this.dueDate, cJRAutomaticSubscriptionItemModel.dueDate) && Intrinsics.areEqual(this.creationDate, cJRAutomaticSubscriptionItemModel.creationDate) && this.status == cJRAutomaticSubscriptionItemModel.status && Intrinsics.areEqual(this.dueAmt, cJRAutomaticSubscriptionItemModel.dueAmt) && this.productId == cJRAutomaticSubscriptionItemModel.productId && Intrinsics.areEqual(this.product, cJRAutomaticSubscriptionItemModel.product) && Intrinsics.areEqual(this.paymentInfo, cJRAutomaticSubscriptionItemModel.paymentInfo) && Intrinsics.areEqual(this.nickname, cJRAutomaticSubscriptionItemModel.nickname) && Intrinsics.areEqual(this.paymentMode, cJRAutomaticSubscriptionItemModel.paymentMode) && this.daysBeforeRenewal == cJRAutomaticSubscriptionItemModel.daysBeforeRenewal && Intrinsics.areEqual(this.paymentDate, cJRAutomaticSubscriptionItemModel.paymentDate) && Intrinsics.areEqual(this.paymentBank, cJRAutomaticSubscriptionItemModel.paymentBank) && Intrinsics.areEqual(this.issuerDisplayName, cJRAutomaticSubscriptionItemModel.issuerDisplayName);
    }

    public final String getAutomaticPaymentStatusMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.dueDate != null && this.paymentDate != null && !TextUtils.isEmpty(this.dueAmt)) {
            XbU7b.MY3jR mY3jR = XbU7b.eszJ2B0a;
            String str = this.dueAmt;
            Intrinsics.checkNotNull(str);
            if (mY3jR.ivfTYNl(str)) {
                int i10 = Gyx10a.subscription_amount_due;
                String str2 = this.dueAmt;
                Intrinsics.checkNotNull(str2);
                String string = context.getString(i10, mY3jR.eszJ2B0a(str2), this.dueDate);
                Intrinsics.checkNotNull(string);
                return string;
            }
        }
        List<CJRAutomaticSubscriptionHistory> list = this.history;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<CJRAutomaticSubscriptionHistory> list2 = this.history;
                Intrinsics.checkNotNull(list2);
                int i11 = list2.get(0).payStatusCode;
                if (i11 == 1) {
                    String string2 = context.getString(Gyx10a.automatic_subscription_pending_msg, XbU7b.eszJ2B0a.zDWsfFRp(getLastBillPaidAmount()));
                    Intrinsics.checkNotNull(string2);
                    return string2;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        String string3 = context.getString(Gyx10a.automatic_subscription_success_msg, XbU7b.eszJ2B0a.zDWsfFRp(getLastBillPaidAmount()), getLastBillPaidDate());
                        Intrinsics.checkNotNull(string3);
                        return string3;
                    }
                    if (i11 != 4) {
                        String string4 = context.getString(Gyx10a.last_bill_paid_amount_on_date, XbU7b.eszJ2B0a.zDWsfFRp(getLastBillPaidAmount()), getLastBillPaidDate());
                        Intrinsics.checkNotNull(string4);
                        return string4;
                    }
                }
                Date time = Calendar.getInstance().getTime();
                Locale locale = Locale.ENGLISH;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", locale);
                String str3 = null;
                try {
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(context.getString(Gyx10a.data_format_yy_mm_dd_hh_mm_ss), locale);
                    Date date = simpleDateFormat.parse(simpleDateFormat.format(time));
                    if (!TextUtils.isEmpty(this.dueDate)) {
                        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
                        Date date2 = simpleDateFormat.parse(simpleDateFormat.format(simpleDateFormat2.parse(this.dueDate)));
                        str3 = simpleDateFormat.format(simpleDateFormat2.parse(simpleDateFormat2.format(date2)));
                        if (date != null && date2 != null && date.compareTo(date2) > 0 && !TextUtils.isEmpty(str3)) {
                            String string5 = context.getString(Gyx10a.automatic_subscription_late_payment_failed_msg, XbU7b.eszJ2B0a.zDWsfFRp(getLastBillPaidAmount()), str3);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            return string5;
                        }
                    }
                } catch (ParseException | Exception unused) {
                }
                if (TextUtils.isEmpty(str3)) {
                    String string6 = context.getString(Gyx10a.automatic_subscription_payment_attempted_msg, getLastBillPaidDate());
                    Intrinsics.checkNotNull(string6);
                    return string6;
                }
                String string7 = context.getString(Gyx10a.automatic_subscription_payment_failed_msg, XbU7b.eszJ2B0a.zDWsfFRp(getLastBillPaidAmount()), str3);
                Intrinsics.checkNotNull(string7);
                return string7;
            }
        }
        String string8 = context.getString(Gyx10a.bill_and_due_date_to_be_generated);
        Intrinsics.checkNotNull(string8);
        return string8;
    }

    public final String getCreationDate() {
        return this.creationDate;
    }

    public final int getDaysBeforeRenewal() {
        return this.daysBeforeRenewal;
    }

    public final String getDueAmt() {
        return this.dueAmt;
    }

    public final String getDueDate() {
        return this.dueDate;
    }

    public final List<CJRAutomaticSubscriptionHistory> getHistory() {
        return this.history;
    }

    public final String getIssuerDisplayName() {
        return this.issuerDisplayName;
    }

    public final String getLastBillPaidAmount() {
        List<CJRAutomaticSubscriptionHistory> list = this.history;
        if (list == null || !(!list.isEmpty())) {
            return "";
        }
        List<CJRAutomaticSubscriptionHistory> list2 = this.history;
        Intrinsics.checkNotNull(list2);
        String payAmount = list2.get(0).payAmount;
        Intrinsics.checkNotNullExpressionValue(payAmount, "payAmount");
        return payAmount;
    }

    public final String getLastBillPaidDate() {
        List<CJRAutomaticSubscriptionHistory> list = this.history;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<CJRAutomaticSubscriptionHistory> list2 = this.history;
        Intrinsics.checkNotNull(list2);
        return list2.get(0).getDate();
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getOperatorNameWithCircle() {
        String str;
        if (TextUtils.isEmpty(this.product.getPaytype())) {
            str = "";
        } else {
            str = AAnYcst.eszJ2B0a.eLbhX59K(this.product.getPaytype()) + ",";
        }
        if (!TextUtils.isEmpty(this.product.getOperator())) {
            str = str + " " + this.product.getOperator();
        }
        if (TextUtils.isEmpty(this.product.getCircle())) {
            return str;
        }
        return str + " " + this.product.getCircle();
    }

    public final long getParentOrderId() {
        return this.parentOrderId;
    }

    public final String getPayType() {
        return this.product.getPaytype();
    }

    public final String getPaymentBank() {
        return this.paymentBank;
    }

    public final String getPaymentDate() {
        return this.paymentDate;
    }

    public final AutomaticProductInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final int getPaymentStatusCode() {
        List<CJRAutomaticSubscriptionHistory> list = this.history;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        List<CJRAutomaticSubscriptionHistory> list2 = this.history;
        Intrinsics.checkNotNull(list2);
        return list2.get(0).getPaymentStatusCode();
    }

    public final String getPgSubscriptionId() {
        return this.pgSubscriptionId;
    }

    public final CJRAutomaticSubscriptionProductModel getProduct() {
        return this.product;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final String getRechargeNumber() {
        return this.rechargeNumber;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        List<CJRAutomaticSubscriptionHistory> list = this.history;
        int iHashCode = (((((((((list == null ? 0 : list.hashCode()) * 31) + Long.hashCode(this.parentOrderId)) * 31) + Long.hashCode(this.subscriptionId)) * 31) + this.pgSubscriptionId.hashCode()) * 31) + this.rechargeNumber.hashCode()) * 31;
        String str = this.dueDate;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.creationDate.hashCode()) * 31) + Integer.hashCode(this.status)) * 31;
        String str2 = this.dueAmt;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.productId)) * 31) + this.product.hashCode()) * 31;
        AutomaticProductInfo automaticProductInfo = this.paymentInfo;
        int iHashCode4 = (((((((iHashCode3 + (automaticProductInfo == null ? 0 : automaticProductInfo.hashCode())) * 31) + this.nickname.hashCode()) * 31) + this.paymentMode.hashCode()) * 31) + Integer.hashCode(this.daysBeforeRenewal)) * 31;
        String str3 = this.paymentDate;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentBank;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.issuerDisplayName;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setCreationDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationDate = str;
    }

    public final void setDaysBeforeRenewal(int i10) {
        this.daysBeforeRenewal = i10;
    }

    public final void setDueAmt(String str) {
        this.dueAmt = str;
    }

    public final void setDueDate(String str) {
        this.dueDate = str;
    }

    public final void setHistory(List<CJRAutomaticSubscriptionHistory> list) {
        this.history = list;
    }

    public final void setIssuerDisplayName(String str) {
        this.issuerDisplayName = str;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setPaymentBank(String str) {
        this.paymentBank = str;
    }

    public final void setPaymentDate(String str) {
        this.paymentDate = str;
    }

    public final void setPaymentInfo(AutomaticProductInfo automaticProductInfo) {
        this.paymentInfo = automaticProductInfo;
    }

    public final void setPaymentMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymentMode = str;
    }

    public final void setProductId(long j10) {
        this.productId = j10;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public String toString() {
        return "CJRAutomaticSubscriptionItemModel(history=" + this.history + ", parentOrderId=" + this.parentOrderId + ", subscriptionId=" + this.subscriptionId + ", pgSubscriptionId=" + this.pgSubscriptionId + ", rechargeNumber=" + this.rechargeNumber + ", dueDate=" + this.dueDate + ", creationDate=" + this.creationDate + ", status=" + this.status + ", dueAmt=" + this.dueAmt + ", productId=" + this.productId + ", product=" + this.product + ", paymentInfo=" + this.paymentInfo + ", nickname=" + this.nickname + ", paymentMode=" + this.paymentMode + ", daysBeforeRenewal=" + this.daysBeforeRenewal + ", paymentDate=" + this.paymentDate + ", paymentBank=" + this.paymentBank + ", issuerDisplayName=" + this.issuerDisplayName + ")";
    }

    public final void toggleStatus() {
        this.status = this.status == 0 ? 1 : 0;
    }
}
