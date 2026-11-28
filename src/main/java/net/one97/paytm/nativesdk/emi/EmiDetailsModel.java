package net.one97.paytm.nativesdk.emi;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bd\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0013\u0012\b\b\u0002\u0010 \u001a\u00020\u0013\u0012\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\"j\n\u0012\u0004\u0012\u00020#\u0018\u0001`$\u0012\b\b\u0002\u0010%\u001a\u00020\u0013\u0012\u0006\u0010&\u001a\u00020'\u0012\b\b\u0002\u0010(\u001a\u00020\u0013\u0012\b\b\u0002\u0010)\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\u0004\b-\u0010.J\u0006\u0010k\u001a\u00020\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0005HÆ\u0003J\t\u0010n\u001a\u00020\u0007HÆ\u0003J\t\u0010o\u001a\u00020\u0007HÆ\u0003J\t\u0010p\u001a\u00020\u0007HÆ\u0003J\t\u0010q\u001a\u00020\u0007HÆ\u0003J\t\u0010r\u001a\u00020\u0007HÆ\u0003J\t\u0010s\u001a\u00020\u0007HÆ\u0003J\t\u0010t\u001a\u00020\u0007HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0007HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010?J\t\u0010y\u001a\u00020\u0013HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0007HÆ\u0003J\t\u0010|\u001a\u00020\u0007HÆ\u0003J\t\u0010}\u001a\u00020\u0007HÆ\u0003J\t\u0010~\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0013HÆ\u0003J\u001e\u0010\u0086\u0001\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\"j\n\u0012\u0004\u0012\u00020#\u0018\u0001`$HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020'HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0013HÆ\u0003J\u0010\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020,0+HÆ\u0003Jò\u0002\u0010\u008c\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u00132\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\"j\n\u0012\u0004\u0012\u00020#\u0018\u0001`$2\b\b\u0002\u0010%\u001a\u00020\u00132\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00132\b\b\u0002\u0010)\u001a\u00020\u00132\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+HÆ\u0001¢\u0006\u0003\u0010\u008d\u0001J\u0007\u0010\u008e\u0001\u001a\u00020\u0005J\u0016\u0010\u008f\u0001\u001a\u00020\u00132\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001HÖ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0005HÖ\u0001J\n\u0010\u0093\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u00104R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00104R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b9\u00104R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u00104R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u00104R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00100R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010AR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00104\"\u0004\bD\u0010ER\u001a\u0010\u0016\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00104\"\u0004\bG\u0010ER\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00104\"\u0004\bI\u0010ER\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00104\"\u0004\bK\u0010ER\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00104\"\u0004\bQ\u0010ER\u001a\u0010\u001c\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00104\"\u0004\bS\u0010ER\u001a\u0010\u001d\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010A\"\u0004\bT\u0010UR\u001a\u0010\u001e\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010A\"\u0004\bV\u0010UR\u001a\u0010\u001f\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010A\"\u0004\bW\u0010UR\u001a\u0010 \u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010A\"\u0004\bY\u0010UR.\u0010!\u001a\u0016\u0012\u0004\u0012\u00020#\u0018\u00010\"j\n\u0012\u0004\u0012\u00020#\u0018\u0001`$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010%\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010A\"\u0004\b^\u0010UR\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010(\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010A\"\u0004\bd\u0010UR\u001a\u0010)\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010A\"\u0004\bf\u0010UR \u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j¨\u0006\u0099\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "Landroid/os/Parcelable;", "planId", "", SFMiYa.AUTOMATIC_INTERVAL, "", "interestRate", "", SDKConstants.KEY_TOTAL_INTEREST, "emiPerMonth", "totalAmountWithInterest", SDKConstants.KEY_PAYABLE_AMOUNT, "loanAmount", SDKConstants.KEY_ORIGINAL_AMOUNT, "processingFee", "apr", "gratificationText", "effectiveAmount", "isSubventionPlan", "", "subventionType", "emiGratificationDiscountAmount", "emiGratificationCashbackAmount", "bankOfferGratificationDiscountAmount", "bankOfferGratificationCashbackAmount", "tenureDetails", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;", "convFee", "pfFee", "isConvFeeFetching", "isConvFeeFetched", "isConvFeeError", "appliedOffer", "itemWiseDetails", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", "isItemBasedOffer", "unifiedOffersBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "showKfsLink", SDKConstants.KEY_SHOW_LENDING_CONSENT, "voucherOffers", "", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "<init>", "(Ljava/lang/String;IDDDDDDDLjava/lang/String;DLjava/lang/String;Ljava/lang/Double;ZLjava/lang/String;DDDDLnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;DDZZZZLjava/util/ArrayList;ZLnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;ZZLjava/util/List;)V", "getPlanId", "()Ljava/lang/String;", "getInterval", "()I", "getInterestRate", "()D", "getTotalInterest", "getEmiPerMonth", "getTotalAmountWithInterest", "getPayableAmount", "getLoanAmount", "getOriginalAmount", "getProcessingFee", "getApr", "getGratificationText", "getEffectiveAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "getSubventionType", "getEmiGratificationDiscountAmount", "setEmiGratificationDiscountAmount", "(D)V", "getEmiGratificationCashbackAmount", "setEmiGratificationCashbackAmount", "getBankOfferGratificationDiscountAmount", "setBankOfferGratificationDiscountAmount", "getBankOfferGratificationCashbackAmount", "setBankOfferGratificationCashbackAmount", "getTenureDetails", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;", "setTenureDetails", "(Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;)V", "getConvFee", "setConvFee", "getPfFee", "setPfFee", "setConvFeeFetching", "(Z)V", "setConvFeeFetched", "setConvFeeError", "getAppliedOffer", "setAppliedOffer", "getItemWiseDetails", "()Ljava/util/ArrayList;", "setItemWiseDetails", "(Ljava/util/ArrayList;)V", "setItemBasedOffer", "getUnifiedOffersBody", "()Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "setUnifiedOffersBody", "(Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;)V", "getShowKfsLink", "setShowKfsLink", "getShowLendingConsent", "setShowLendingConsent", "getVoucherOffers", "()Ljava/util/List;", "setVoucherOffers", "(Ljava/util/List;)V", "emiType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(Ljava/lang/String;IDDDDDDDLjava/lang/String;DLjava/lang/String;Ljava/lang/Double;ZLjava/lang/String;DDDDLnet/one97/paytm/nativesdk/common/model/unifiedOffers/TenureDetail;DDZZZZLjava/util/ArrayList;ZLnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;ZZLjava/util/List;)Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "describeContents", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiDetailsModel implements Parcelable {
    private boolean appliedOffer;
    private final double apr;
    private double bankOfferGratificationCashbackAmount;
    private double bankOfferGratificationDiscountAmount;
    private double convFee;
    private final Double effectiveAmount;
    private double emiGratificationCashbackAmount;
    private double emiGratificationDiscountAmount;
    private final double emiPerMonth;
    private final String gratificationText;
    private final double interestRate;
    private final int interval;
    private boolean isConvFeeError;
    private boolean isConvFeeFetched;
    private boolean isConvFeeFetching;
    private boolean isItemBasedOffer;
    private final boolean isSubventionPlan;
    private ArrayList<EmiItemWiseDetailsModel> itemWiseDetails;
    private final double loanAmount;
    private final double originalAmount;
    private final double payableAmount;
    private double pfFee;
    private final String planId;
    private final String processingFee;
    private boolean showKfsLink;
    private boolean showLendingConsent;
    private final String subventionType;
    private TenureDetail tenureDetails;
    private final double totalAmountWithInterest;
    private final double totalInterest;
    private UnifiedOfferBody unifiedOffersBody;
    private List<AppliedOfferDisplayItem> voucherOffers;
    public static final Parcelable.Creator<EmiDetailsModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EmiDetailsModel> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        @Override // android.os.Parcelable.Creator
        public final EmiDetailsModel createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i10 = parcel.readInt();
            double d10 = parcel.readDouble();
            double d11 = parcel.readDouble();
            double d12 = parcel.readDouble();
            double d13 = parcel.readDouble();
            double d14 = parcel.readDouble();
            double d15 = parcel.readDouble();
            double d16 = parcel.readDouble();
            String string2 = parcel.readString();
            double d17 = parcel.readDouble();
            String string3 = parcel.readString();
            ArrayList arrayList = null;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z11 = true;
                z10 = true;
            } else {
                z10 = true;
            }
            String string4 = parcel.readString();
            boolean z12 = z10;
            double d18 = parcel.readDouble();
            double d19 = parcel.readDouble();
            double d20 = parcel.readDouble();
            double d21 = parcel.readDouble();
            TenureDetail tenureDetailCreateFromParcel = parcel.readInt() == 0 ? null : TenureDetail.CREATOR.createFromParcel(parcel);
            double d22 = parcel.readDouble();
            boolean z13 = false;
            double d23 = parcel.readDouble();
            if (parcel.readInt() != 0) {
                z13 = z12;
            }
            if (parcel.readInt() != 0) {
                z13 = z12;
            }
            if (parcel.readInt() != 0) {
                z13 = z12;
            }
            if (parcel.readInt() != 0) {
                z13 = z12;
            }
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (?? r10 = z13; r10 != i11; r10++) {
                    arrayList2.add(EmiItemWiseDetailsModel.CREATOR.createFromParcel(parcel));
                    i11 = i11;
                }
                arrayList = arrayList2;
            }
            boolean z14 = parcel.readInt() != 0 ? z12 : z13;
            UnifiedOfferBody unifiedOfferBody = (UnifiedOfferBody) parcel.readSerializable();
            boolean z15 = parcel.readInt() != 0 ? z12 : z13;
            boolean z16 = parcel.readInt() != 0 ? z12 : z13;
            int i12 = parcel.readInt();
            ArrayList arrayList3 = arrayList;
            ArrayList arrayList4 = new ArrayList(i12);
            int i13 = 0;
            while (i13 != i12) {
                arrayList4.add(AppliedOfferDisplayItem.CREATOR.createFromParcel(parcel));
                i13++;
                i12 = i12;
            }
            return new EmiDetailsModel(string, i10, d10, d11, d12, d13, d14, d15, d16, string2, d17, string3, dValueOf, z11, string4, d18, d19, d20, d21, tenureDetailCreateFromParcel, d22, d23, z13, z13, z13, z13, arrayList3, z14, unifiedOfferBody, z15, z16, arrayList4);
        }

        @Override // android.os.Parcelable.Creator
        public final EmiDetailsModel[] newArray(int i10) {
            return new EmiDetailsModel[i10];
        }
    }

    public EmiDetailsModel(String planId, int i10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, String processingFee, double d17, String str, Double d18, boolean z10, String str2, double d19, double d20, double d21, double d22, TenureDetail tenureDetail, double d23, double d24, boolean z11, boolean z12, boolean z13, boolean z14, ArrayList<EmiItemWiseDetailsModel> arrayList, boolean z15, UnifiedOfferBody unifiedOffersBody, boolean z16, boolean z17, List<AppliedOfferDisplayItem> voucherOffers) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(processingFee, "processingFee");
        Intrinsics.checkNotNullParameter(unifiedOffersBody, "unifiedOffersBody");
        Intrinsics.checkNotNullParameter(voucherOffers, "voucherOffers");
        this.planId = planId;
        this.interval = i10;
        this.interestRate = d10;
        this.totalInterest = d11;
        this.emiPerMonth = d12;
        this.totalAmountWithInterest = d13;
        this.payableAmount = d14;
        this.loanAmount = d15;
        this.originalAmount = d16;
        this.processingFee = processingFee;
        this.apr = d17;
        this.gratificationText = str;
        this.effectiveAmount = d18;
        this.isSubventionPlan = z10;
        this.subventionType = str2;
        this.emiGratificationDiscountAmount = d19;
        this.emiGratificationCashbackAmount = d20;
        this.bankOfferGratificationDiscountAmount = d21;
        this.bankOfferGratificationCashbackAmount = d22;
        this.tenureDetails = tenureDetail;
        this.convFee = d23;
        this.pfFee = d24;
        this.isConvFeeFetching = z11;
        this.isConvFeeFetched = z12;
        this.isConvFeeError = z13;
        this.appliedOffer = z14;
        this.itemWiseDetails = arrayList;
        this.isItemBasedOffer = z15;
        this.unifiedOffersBody = unifiedOffersBody;
        this.showKfsLink = z16;
        this.showLendingConsent = z17;
        this.voucherOffers = voucherOffers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmiDetailsModel copy$default(EmiDetailsModel emiDetailsModel, String str, int i10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, String str2, double d17, String str3, Double d18, boolean z10, String str4, double d19, double d20, double d21, double d22, TenureDetail tenureDetail, double d23, double d24, boolean z11, boolean z12, boolean z13, boolean z14, ArrayList arrayList, boolean z15, UnifiedOfferBody unifiedOfferBody, boolean z16, boolean z17, List list, int i11, Object obj) {
        List list2;
        boolean z18;
        String str5 = (i11 & 1) != 0 ? emiDetailsModel.planId : str;
        int i12 = (i11 & 2) != 0 ? emiDetailsModel.interval : i10;
        double d25 = (i11 & 4) != 0 ? emiDetailsModel.interestRate : d10;
        double d26 = (i11 & 8) != 0 ? emiDetailsModel.totalInterest : d11;
        double d27 = (i11 & 16) != 0 ? emiDetailsModel.emiPerMonth : d12;
        double d28 = (i11 & 32) != 0 ? emiDetailsModel.totalAmountWithInterest : d13;
        double d29 = (i11 & 64) != 0 ? emiDetailsModel.payableAmount : d14;
        double d30 = (i11 & 128) != 0 ? emiDetailsModel.loanAmount : d15;
        String str6 = str5;
        int i13 = i12;
        double d31 = (i11 & 256) != 0 ? emiDetailsModel.originalAmount : d16;
        String str7 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? emiDetailsModel.processingFee : str2;
        double d32 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? emiDetailsModel.apr : d17;
        String str8 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? emiDetailsModel.gratificationText : str3;
        Double d33 = (i11 & 4096) != 0 ? emiDetailsModel.effectiveAmount : d18;
        String str9 = str8;
        boolean z19 = (i11 & 8192) != 0 ? emiDetailsModel.isSubventionPlan : z10;
        String str10 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? emiDetailsModel.subventionType : str4;
        double d34 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? emiDetailsModel.emiGratificationDiscountAmount : d19;
        double d35 = (i11 & 65536) != 0 ? emiDetailsModel.emiGratificationCashbackAmount : d20;
        double d36 = (i11 & 131072) != 0 ? emiDetailsModel.bankOfferGratificationDiscountAmount : d21;
        double d37 = (i11 & 262144) != 0 ? emiDetailsModel.bankOfferGratificationCashbackAmount : d22;
        TenureDetail tenureDetail2 = (i11 & 524288) != 0 ? emiDetailsModel.tenureDetails : tenureDetail;
        double d38 = (i11 & 1048576) != 0 ? emiDetailsModel.convFee : d23;
        double d39 = (i11 & 2097152) != 0 ? emiDetailsModel.pfFee : d24;
        boolean z20 = (i11 & 4194304) != 0 ? emiDetailsModel.isConvFeeFetching : z11;
        boolean z21 = (i11 & 8388608) != 0 ? emiDetailsModel.isConvFeeFetched : z12;
        boolean z22 = z20;
        boolean z23 = (i11 & 16777216) != 0 ? emiDetailsModel.isConvFeeError : z13;
        boolean z24 = (i11 & 33554432) != 0 ? emiDetailsModel.appliedOffer : z14;
        ArrayList arrayList2 = (i11 & 67108864) != 0 ? emiDetailsModel.itemWiseDetails : arrayList;
        boolean z25 = (i11 & 134217728) != 0 ? emiDetailsModel.isItemBasedOffer : z15;
        UnifiedOfferBody unifiedOfferBody2 = (i11 & 268435456) != 0 ? emiDetailsModel.unifiedOffersBody : unifiedOfferBody;
        boolean z26 = (i11 & 536870912) != 0 ? emiDetailsModel.showKfsLink : z16;
        boolean z27 = (i11 & 1073741824) != 0 ? emiDetailsModel.showLendingConsent : z17;
        if ((i11 & Integer.MIN_VALUE) != 0) {
            z18 = z27;
            list2 = emiDetailsModel.voucherOffers;
        } else {
            list2 = list;
            z18 = z27;
        }
        return emiDetailsModel.copy(str6, i13, d25, d26, d27, d28, d29, d30, d31, str7, d32, str9, d33, z19, str10, d34, d35, d36, d37, tenureDetail2, d38, d39, z22, z21, z23, z24, arrayList2, z25, unifiedOfferBody2, z26, z18, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getProcessingFee() {
        return this.processingFee;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getApr() {
        return this.apr;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGratificationText() {
        return this.gratificationText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsSubventionPlan() {
        return this.isSubventionPlan;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getEmiGratificationDiscountAmount() {
        return this.emiGratificationDiscountAmount;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final double getEmiGratificationCashbackAmount() {
        return this.emiGratificationCashbackAmount;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final double getBankOfferGratificationDiscountAmount() {
        return this.bankOfferGratificationDiscountAmount;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final double getBankOfferGratificationCashbackAmount() {
        return this.bankOfferGratificationCashbackAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TenureDetail getTenureDetails() {
        return this.tenureDetails;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final double getConvFee() {
        return this.convFee;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final double getPfFee() {
        return this.pfFee;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsConvFeeFetching() {
        return this.isConvFeeFetching;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getIsConvFeeFetched() {
        return this.isConvFeeFetched;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsConvFeeError() {
        return this.isConvFeeError;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getAppliedOffer() {
        return this.appliedOffer;
    }

    public final ArrayList<EmiItemWiseDetailsModel> component27() {
        return this.itemWiseDetails;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getIsItemBasedOffer() {
        return this.isItemBasedOffer;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final UnifiedOfferBody getUnifiedOffersBody() {
        return this.unifiedOffersBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getInterestRate() {
        return this.interestRate;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getShowKfsLink() {
        return this.showKfsLink;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final boolean getShowLendingConsent() {
        return this.showLendingConsent;
    }

    public final List<AppliedOfferDisplayItem> component32() {
        return this.voucherOffers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTotalInterest() {
        return this.totalInterest;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getEmiPerMonth() {
        return this.emiPerMonth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTotalAmountWithInterest() {
        return this.totalAmountWithInterest;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getPayableAmount() {
        return this.payableAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getLoanAmount() {
        return this.loanAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getOriginalAmount() {
        return this.originalAmount;
    }

    public final EmiDetailsModel copy(String planId, int interval, double interestRate, double totalInterest, double emiPerMonth, double totalAmountWithInterest, double payableAmount, double loanAmount, double originalAmount, String processingFee, double apr, String gratificationText, Double effectiveAmount, boolean isSubventionPlan, String subventionType, double emiGratificationDiscountAmount, double emiGratificationCashbackAmount, double bankOfferGratificationDiscountAmount, double bankOfferGratificationCashbackAmount, TenureDetail tenureDetails, double convFee, double pfFee, boolean isConvFeeFetching, boolean isConvFeeFetched, boolean isConvFeeError, boolean appliedOffer, ArrayList<EmiItemWiseDetailsModel> itemWiseDetails, boolean isItemBasedOffer, UnifiedOfferBody unifiedOffersBody, boolean showKfsLink, boolean showLendingConsent, List<AppliedOfferDisplayItem> voucherOffers) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(processingFee, "processingFee");
        Intrinsics.checkNotNullParameter(unifiedOffersBody, "unifiedOffersBody");
        Intrinsics.checkNotNullParameter(voucherOffers, "voucherOffers");
        return new EmiDetailsModel(planId, interval, interestRate, totalInterest, emiPerMonth, totalAmountWithInterest, payableAmount, loanAmount, originalAmount, processingFee, apr, gratificationText, effectiveAmount, isSubventionPlan, subventionType, emiGratificationDiscountAmount, emiGratificationCashbackAmount, bankOfferGratificationDiscountAmount, bankOfferGratificationCashbackAmount, tenureDetails, convFee, pfFee, isConvFeeFetching, isConvFeeFetched, isConvFeeError, appliedOffer, itemWiseDetails, isItemBasedOffer, unifiedOffersBody, showKfsLink, showLendingConsent, voucherOffers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String emiType() {
        return this.isSubventionPlan ? SDKConstants.SUBVENTION : SDKConstants.STANDARD;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiDetailsModel)) {
            return false;
        }
        EmiDetailsModel emiDetailsModel = (EmiDetailsModel) other;
        return Intrinsics.areEqual(this.planId, emiDetailsModel.planId) && this.interval == emiDetailsModel.interval && Double.compare(this.interestRate, emiDetailsModel.interestRate) == 0 && Double.compare(this.totalInterest, emiDetailsModel.totalInterest) == 0 && Double.compare(this.emiPerMonth, emiDetailsModel.emiPerMonth) == 0 && Double.compare(this.totalAmountWithInterest, emiDetailsModel.totalAmountWithInterest) == 0 && Double.compare(this.payableAmount, emiDetailsModel.payableAmount) == 0 && Double.compare(this.loanAmount, emiDetailsModel.loanAmount) == 0 && Double.compare(this.originalAmount, emiDetailsModel.originalAmount) == 0 && Intrinsics.areEqual(this.processingFee, emiDetailsModel.processingFee) && Double.compare(this.apr, emiDetailsModel.apr) == 0 && Intrinsics.areEqual(this.gratificationText, emiDetailsModel.gratificationText) && Intrinsics.areEqual((Object) this.effectiveAmount, (Object) emiDetailsModel.effectiveAmount) && this.isSubventionPlan == emiDetailsModel.isSubventionPlan && Intrinsics.areEqual(this.subventionType, emiDetailsModel.subventionType) && Double.compare(this.emiGratificationDiscountAmount, emiDetailsModel.emiGratificationDiscountAmount) == 0 && Double.compare(this.emiGratificationCashbackAmount, emiDetailsModel.emiGratificationCashbackAmount) == 0 && Double.compare(this.bankOfferGratificationDiscountAmount, emiDetailsModel.bankOfferGratificationDiscountAmount) == 0 && Double.compare(this.bankOfferGratificationCashbackAmount, emiDetailsModel.bankOfferGratificationCashbackAmount) == 0 && Intrinsics.areEqual(this.tenureDetails, emiDetailsModel.tenureDetails) && Double.compare(this.convFee, emiDetailsModel.convFee) == 0 && Double.compare(this.pfFee, emiDetailsModel.pfFee) == 0 && this.isConvFeeFetching == emiDetailsModel.isConvFeeFetching && this.isConvFeeFetched == emiDetailsModel.isConvFeeFetched && this.isConvFeeError == emiDetailsModel.isConvFeeError && this.appliedOffer == emiDetailsModel.appliedOffer && Intrinsics.areEqual(this.itemWiseDetails, emiDetailsModel.itemWiseDetails) && this.isItemBasedOffer == emiDetailsModel.isItemBasedOffer && Intrinsics.areEqual(this.unifiedOffersBody, emiDetailsModel.unifiedOffersBody) && this.showKfsLink == emiDetailsModel.showKfsLink && this.showLendingConsent == emiDetailsModel.showLendingConsent && Intrinsics.areEqual(this.voucherOffers, emiDetailsModel.voucherOffers);
    }

    public final boolean getAppliedOffer() {
        return this.appliedOffer;
    }

    public final double getApr() {
        return this.apr;
    }

    public final double getBankOfferGratificationCashbackAmount() {
        return this.bankOfferGratificationCashbackAmount;
    }

    public final double getBankOfferGratificationDiscountAmount() {
        return this.bankOfferGratificationDiscountAmount;
    }

    public final double getConvFee() {
        return this.convFee;
    }

    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final double getEmiGratificationCashbackAmount() {
        return this.emiGratificationCashbackAmount;
    }

    public final double getEmiGratificationDiscountAmount() {
        return this.emiGratificationDiscountAmount;
    }

    public final double getEmiPerMonth() {
        return this.emiPerMonth;
    }

    public final String getGratificationText() {
        return this.gratificationText;
    }

    public final double getInterestRate() {
        return this.interestRate;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final ArrayList<EmiItemWiseDetailsModel> getItemWiseDetails() {
        return this.itemWiseDetails;
    }

    public final double getLoanAmount() {
        return this.loanAmount;
    }

    public final double getOriginalAmount() {
        return this.originalAmount;
    }

    public final double getPayableAmount() {
        return this.payableAmount;
    }

    public final double getPfFee() {
        return this.pfFee;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getProcessingFee() {
        return this.processingFee;
    }

    public final boolean getShowKfsLink() {
        return this.showKfsLink;
    }

    public final boolean getShowLendingConsent() {
        return this.showLendingConsent;
    }

    public final String getSubventionType() {
        return this.subventionType;
    }

    public final TenureDetail getTenureDetails() {
        return this.tenureDetails;
    }

    public final double getTotalAmountWithInterest() {
        return this.totalAmountWithInterest;
    }

    public final double getTotalInterest() {
        return this.totalInterest;
    }

    public final UnifiedOfferBody getUnifiedOffersBody() {
        return this.unifiedOffersBody;
    }

    public final List<AppliedOfferDisplayItem> getVoucherOffers() {
        return this.voucherOffers;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.planId.hashCode() * 31) + Integer.hashCode(this.interval)) * 31) + Double.hashCode(this.interestRate)) * 31) + Double.hashCode(this.totalInterest)) * 31) + Double.hashCode(this.emiPerMonth)) * 31) + Double.hashCode(this.totalAmountWithInterest)) * 31) + Double.hashCode(this.payableAmount)) * 31) + Double.hashCode(this.loanAmount)) * 31) + Double.hashCode(this.originalAmount)) * 31) + this.processingFee.hashCode()) * 31) + Double.hashCode(this.apr)) * 31;
        String str = this.gratificationText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d10 = this.effectiveAmount;
        int iHashCode3 = (((iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31) + Boolean.hashCode(this.isSubventionPlan)) * 31;
        String str2 = this.subventionType;
        int iHashCode4 = (((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Double.hashCode(this.emiGratificationDiscountAmount)) * 31) + Double.hashCode(this.emiGratificationCashbackAmount)) * 31) + Double.hashCode(this.bankOfferGratificationDiscountAmount)) * 31) + Double.hashCode(this.bankOfferGratificationCashbackAmount)) * 31;
        TenureDetail tenureDetail = this.tenureDetails;
        int iHashCode5 = (((((((((((((iHashCode4 + (tenureDetail == null ? 0 : tenureDetail.hashCode())) * 31) + Double.hashCode(this.convFee)) * 31) + Double.hashCode(this.pfFee)) * 31) + Boolean.hashCode(this.isConvFeeFetching)) * 31) + Boolean.hashCode(this.isConvFeeFetched)) * 31) + Boolean.hashCode(this.isConvFeeError)) * 31) + Boolean.hashCode(this.appliedOffer)) * 31;
        ArrayList<EmiItemWiseDetailsModel> arrayList = this.itemWiseDetails;
        return ((((((((((iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + Boolean.hashCode(this.isItemBasedOffer)) * 31) + this.unifiedOffersBody.hashCode()) * 31) + Boolean.hashCode(this.showKfsLink)) * 31) + Boolean.hashCode(this.showLendingConsent)) * 31) + this.voucherOffers.hashCode();
    }

    public final boolean isConvFeeError() {
        return this.isConvFeeError;
    }

    public final boolean isConvFeeFetched() {
        return this.isConvFeeFetched;
    }

    public final boolean isConvFeeFetching() {
        return this.isConvFeeFetching;
    }

    public final boolean isItemBasedOffer() {
        return this.isItemBasedOffer;
    }

    public final boolean isSubventionPlan() {
        return this.isSubventionPlan;
    }

    public final void setAppliedOffer(boolean z10) {
        this.appliedOffer = z10;
    }

    public final void setBankOfferGratificationCashbackAmount(double d10) {
        this.bankOfferGratificationCashbackAmount = d10;
    }

    public final void setBankOfferGratificationDiscountAmount(double d10) {
        this.bankOfferGratificationDiscountAmount = d10;
    }

    public final void setConvFee(double d10) {
        this.convFee = d10;
    }

    public final void setConvFeeError(boolean z10) {
        this.isConvFeeError = z10;
    }

    public final void setConvFeeFetched(boolean z10) {
        this.isConvFeeFetched = z10;
    }

    public final void setConvFeeFetching(boolean z10) {
        this.isConvFeeFetching = z10;
    }

    public final void setEmiGratificationCashbackAmount(double d10) {
        this.emiGratificationCashbackAmount = d10;
    }

    public final void setEmiGratificationDiscountAmount(double d10) {
        this.emiGratificationDiscountAmount = d10;
    }

    public final void setItemBasedOffer(boolean z10) {
        this.isItemBasedOffer = z10;
    }

    public final void setItemWiseDetails(ArrayList<EmiItemWiseDetailsModel> arrayList) {
        this.itemWiseDetails = arrayList;
    }

    public final void setPfFee(double d10) {
        this.pfFee = d10;
    }

    public final void setShowKfsLink(boolean z10) {
        this.showKfsLink = z10;
    }

    public final void setShowLendingConsent(boolean z10) {
        this.showLendingConsent = z10;
    }

    public final void setTenureDetails(TenureDetail tenureDetail) {
        this.tenureDetails = tenureDetail;
    }

    public final void setUnifiedOffersBody(UnifiedOfferBody unifiedOfferBody) {
        Intrinsics.checkNotNullParameter(unifiedOfferBody, "<set-?>");
        this.unifiedOffersBody = unifiedOfferBody;
    }

    public final void setVoucherOffers(List<AppliedOfferDisplayItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.voucherOffers = list;
    }

    public String toString() {
        return "EmiDetailsModel(planId=" + this.planId + ", interval=" + this.interval + ", interestRate=" + this.interestRate + ", totalInterest=" + this.totalInterest + ", emiPerMonth=" + this.emiPerMonth + ", totalAmountWithInterest=" + this.totalAmountWithInterest + ", payableAmount=" + this.payableAmount + ", loanAmount=" + this.loanAmount + ", originalAmount=" + this.originalAmount + ", processingFee=" + this.processingFee + ", apr=" + this.apr + ", gratificationText=" + this.gratificationText + ", effectiveAmount=" + this.effectiveAmount + ", isSubventionPlan=" + this.isSubventionPlan + ", subventionType=" + this.subventionType + ", emiGratificationDiscountAmount=" + this.emiGratificationDiscountAmount + ", emiGratificationCashbackAmount=" + this.emiGratificationCashbackAmount + ", bankOfferGratificationDiscountAmount=" + this.bankOfferGratificationDiscountAmount + ", bankOfferGratificationCashbackAmount=" + this.bankOfferGratificationCashbackAmount + ", tenureDetails=" + this.tenureDetails + ", convFee=" + this.convFee + ", pfFee=" + this.pfFee + ", isConvFeeFetching=" + this.isConvFeeFetching + ", isConvFeeFetched=" + this.isConvFeeFetched + ", isConvFeeError=" + this.isConvFeeError + ", appliedOffer=" + this.appliedOffer + ", itemWiseDetails=" + this.itemWiseDetails + ", isItemBasedOffer=" + this.isItemBasedOffer + ", unifiedOffersBody=" + this.unifiedOffersBody + ", showKfsLink=" + this.showKfsLink + ", showLendingConsent=" + this.showLendingConsent + ", voucherOffers=" + this.voucherOffers + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.planId);
        dest.writeInt(this.interval);
        dest.writeDouble(this.interestRate);
        dest.writeDouble(this.totalInterest);
        dest.writeDouble(this.emiPerMonth);
        dest.writeDouble(this.totalAmountWithInterest);
        dest.writeDouble(this.payableAmount);
        dest.writeDouble(this.loanAmount);
        dest.writeDouble(this.originalAmount);
        dest.writeString(this.processingFee);
        dest.writeDouble(this.apr);
        dest.writeString(this.gratificationText);
        Double d10 = this.effectiveAmount;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        dest.writeInt(this.isSubventionPlan ? 1 : 0);
        dest.writeString(this.subventionType);
        dest.writeDouble(this.emiGratificationDiscountAmount);
        dest.writeDouble(this.emiGratificationCashbackAmount);
        dest.writeDouble(this.bankOfferGratificationDiscountAmount);
        dest.writeDouble(this.bankOfferGratificationCashbackAmount);
        TenureDetail tenureDetail = this.tenureDetails;
        if (tenureDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tenureDetail.writeToParcel(dest, flags);
        }
        dest.writeDouble(this.convFee);
        dest.writeDouble(this.pfFee);
        dest.writeInt(this.isConvFeeFetching ? 1 : 0);
        dest.writeInt(this.isConvFeeFetched ? 1 : 0);
        dest.writeInt(this.isConvFeeError ? 1 : 0);
        dest.writeInt(this.appliedOffer ? 1 : 0);
        ArrayList<EmiItemWiseDetailsModel> arrayList = this.itemWiseDetails;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<EmiItemWiseDetailsModel> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeInt(this.isItemBasedOffer ? 1 : 0);
        dest.writeSerializable(this.unifiedOffersBody);
        dest.writeInt(this.showKfsLink ? 1 : 0);
        dest.writeInt(this.showLendingConsent ? 1 : 0);
        List<AppliedOfferDisplayItem> list = this.voucherOffers;
        dest.writeInt(list.size());
        Iterator<AppliedOfferDisplayItem> it3 = list.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ EmiDetailsModel(String str, int i10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, String str2, double d17, String str3, Double d18, boolean z10, String str4, double d19, double d20, double d21, double d22, TenureDetail tenureDetail, double d23, double d24, boolean z11, boolean z12, boolean z13, boolean z14, ArrayList arrayList, boolean z15, UnifiedOfferBody unifiedOfferBody, boolean z16, boolean z17, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, d10, d11, d12, d13, d14, d15, d16, str2, d17, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str3, (i11 & 4096) != 0 ? null : d18, z10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str4, (32768 & i11) != 0 ? 0.0d : d19, (65536 & i11) != 0 ? 0.0d : d20, (131072 & i11) != 0 ? 0.0d : d21, (262144 & i11) != 0 ? 0.0d : d22, (524288 & i11) != 0 ? null : tenureDetail, (1048576 & i11) != 0 ? 0.0d : d23, (2097152 & i11) != 0 ? 0.0d : d24, (4194304 & i11) != 0 ? false : z11, (8388608 & i11) != 0 ? false : z12, (16777216 & i11) != 0 ? false : z13, (33554432 & i11) != 0 ? false : z14, (67108864 & i11) != 0 ? null : arrayList, (134217728 & i11) != 0 ? false : z15, unifiedOfferBody, (536870912 & i11) != 0 ? false : z16, (1073741824 & i11) != 0 ? false : z17, (i11 & Integer.MIN_VALUE) != 0 ? CollectionsKt.emptyList() : list);
    }
}
