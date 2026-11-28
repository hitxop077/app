package net.one97.paytm.scanner.models.singleapi;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bo\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bù\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010&\u001a\u00020\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u000b\u0010{\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010~\u001a\u00020\tHÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001e\u0010\u0082\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0010HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010#HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010rJ\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010rJ\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\u0082\u0003\u0010\u0099\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010&\u001a\u00020\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.HÆ\u0001¢\u0006\u0003\u0010\u009a\u0001J\u0015\u0010\u009b\u0001\u001a\u00020\t2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010)HÖ\u0003J\u000b\u0010\u009d\u0001\u001a\u00030\u009e\u0001HÖ\u0001J\n\u0010\u009f\u0001\u001a\u00020\u0005HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00102R2\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR \u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00102\"\u0004\bN\u00104R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u00102R \u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR \u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00102\"\u0004\bY\u00104R\u001e\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u00109\"\u0004\b[\u0010;R \u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u00102\"\u0004\b]\u00104R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00102R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u00102R \u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u00102\"\u0004\ba\u00104R\u0018\u0010!\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u00102R\u0018\u0010\"\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR \u0010$\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0016\u0010&\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u00109R\u0018\u0010'\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u00102R \u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR \u0010*\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u00102\"\u0004\bp\u00104R\"\u0010+\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010u\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010,\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010u\u001a\u0004\b,\u0010r\"\u0004\bv\u0010tR \u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006 \u0001"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/BodyV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "zeroCostEmi", "", "merchantOfferMessage", "orderId", "nativeJsonRequestSupported", "", "promoCodeData", "Lnet/one97/paytm/scanner/models/singleapi/NativePromoCodeDataV2;", "activeMerchant", "extraParamsMap", "pcfExclusionList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "merchantDetails", "Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;", "userDetails", "Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;", "onTheFlyKYCRequired", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;", "displayMessage", "merchantPayOption", "Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;", "walletOnly", "pcfEnabled", "oneClickMaxAmount", "infoButtonUpdateMessage", "consultFeeResponse", "paymentFlow", "iconBaseUrl", "merchantLimitInfo", "Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;", "cashBackOffers", "Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;", "addDescriptionMandatory", "descriptionTextFormat", "consultDetails", "", "postpaid2FAThresholdValue", "postpaid2FAEnabled", "isDynamicUIApiEnable", "tipDetails", "Lnet/one97/paytm/scanner/models/singleapi/TipDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/scanner/models/singleapi/NativePromoCodeDataV2;ZLjava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/TipDetails;)V", "getZeroCostEmi", "()Ljava/lang/String;", "setZeroCostEmi", "(Ljava/lang/String;)V", "getMerchantOfferMessage", "getOrderId", "setOrderId", "getNativeJsonRequestSupported", "()Z", "setNativeJsonRequestSupported", "(Z)V", "getPromoCodeData", "()Lnet/one97/paytm/scanner/models/singleapi/NativePromoCodeDataV2;", "getActiveMerchant", "setActiveMerchant", "getExtraParamsMap", "getPcfExclusionList", "()Ljava/util/ArrayList;", "setPcfExclusionList", "(Ljava/util/ArrayList;)V", "getMerchantDetails", "()Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;", "setMerchantDetails", "(Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;)V", "getUserDetails", "()Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;", "setUserDetails", "(Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;)V", "getOnTheFlyKYCRequired", "setOnTheFlyKYCRequired", "getResultInfo", "()Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;", "setResultInfo", "(Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;)V", "getDisplayMessage", "getMerchantPayOption", "()Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;", "setMerchantPayOption", "(Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;)V", "getWalletOnly", "setWalletOnly", "getPcfEnabled", "setPcfEnabled", "getOneClickMaxAmount", "setOneClickMaxAmount", "getInfoButtonUpdateMessage", "getConsultFeeResponse", "getPaymentFlow", "setPaymentFlow", "getIconBaseUrl", "getMerchantLimitInfo", "()Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;", "getCashBackOffers", "()Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;", "setCashBackOffers", "(Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;)V", "getAddDescriptionMandatory", "getDescriptionTextFormat", "getConsultDetails", "()Ljava/lang/Object;", "setConsultDetails", "(Ljava/lang/Object;)V", "getPostpaid2FAThresholdValue", "setPostpaid2FAThresholdValue", "getPostpaid2FAEnabled", "()Ljava/lang/Boolean;", "setPostpaid2FAEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setDynamicUIApiEnable", "getTipDetails", "()Lnet/one97/paytm/scanner/models/singleapi/TipDetails;", "setTipDetails", "(Lnet/one97/paytm/scanner/models/singleapi/TipDetails;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/scanner/models/singleapi/NativePromoCodeDataV2;ZLjava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/MerchantDetailsV2;Lnet/one97/paytm/scanner/models/singleapi/UserDetailsV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/TipDetails;)Lnet/one97/paytm/scanner/models/singleapi/BodyV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BodyV2 extends CJRScanPayDataModel implements IJRDataModel, Cloneable {

    @SerializedName("activeMerchant")
    private boolean activeMerchant;

    @SerializedName("addDescriptionMandatory")
    private final boolean addDescriptionMandatory;

    @SerializedName("superCashOffers")
    private CashBackOffers cashBackOffers;

    @SerializedName("consultDetails")
    private Object consultDetails;

    @SerializedName("consultFeeResponse")
    private final String consultFeeResponse;

    @SerializedName("descriptionTextFormat")
    private final String descriptionTextFormat;

    @SerializedName("displayMessage")
    private final String displayMessage;

    @SerializedName("extraParamsMap")
    private final String extraParamsMap;

    @SerializedName("iconBaseUrl")
    private final String iconBaseUrl;

    @SerializedName("infoButtonUpdateMessage")
    private final String infoButtonUpdateMessage;

    @SerializedName("bffLayerEnabled")
    private Boolean isDynamicUIApiEnable;

    @SerializedName("merchantDetails")
    private MerchantDetailsV2 merchantDetails;

    @SerializedName("merchantLimitInfo")
    private final MerchantLimitInfoV2 merchantLimitInfo;

    @SerializedName("merchantOfferMessage")
    private final String merchantOfferMessage;

    @SerializedName("merchantPayOption")
    private MerchantPayOptionV2 merchantPayOption;

    @SerializedName("nativeJsonRequestSupported")
    private boolean nativeJsonRequestSupported;

    @SerializedName("onTheFlyKYCRequired")
    private String onTheFlyKYCRequired;

    @SerializedName("oneClickMaxAmount")
    private String oneClickMaxAmount;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("paymentFlow")
    private String paymentFlow;

    @SerializedName("pcfEnabled")
    private boolean pcfEnabled;

    @SerializedName("pcfExclusionList")
    private ArrayList<String> pcfExclusionList;

    @SerializedName("postpaid2FAEnabled")
    private Boolean postpaid2FAEnabled;

    @SerializedName("postpaid2FAThresholdValue")
    private String postpaid2FAThresholdValue;

    @SerializedName("promoCodeData")
    private final NativePromoCodeDataV2 promoCodeData;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfoV2 resultInfo;

    @SerializedName("tipDetails")
    private TipDetails tipDetails;

    @SerializedName("userDetails")
    private UserDetailsV2 userDetails;

    @SerializedName("walletOnly")
    private String walletOnly;

    @SerializedName("zeroCostEmi")
    private String zeroCostEmi;

    public BodyV2() {
        this(null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 1073741823, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BodyV2 copy$default(BodyV2 bodyV2, String str, String str2, String str3, boolean z10, NativePromoCodeDataV2 nativePromoCodeDataV2, boolean z11, String str4, ArrayList arrayList, MerchantDetailsV2 merchantDetailsV2, UserDetailsV2 userDetailsV2, String str5, ResultInfoV2 resultInfoV2, String str6, MerchantPayOptionV2 merchantPayOptionV2, String str7, boolean z12, String str8, String str9, String str10, String str11, String str12, MerchantLimitInfoV2 merchantLimitInfoV2, CashBackOffers cashBackOffers, boolean z13, String str13, Object obj, String str14, Boolean bool, Boolean bool2, TipDetails tipDetails, int i10, Object obj2) {
        TipDetails tipDetails2;
        Boolean bool3;
        String str15 = (i10 & 1) != 0 ? bodyV2.zeroCostEmi : str;
        String str16 = (i10 & 2) != 0 ? bodyV2.merchantOfferMessage : str2;
        String str17 = (i10 & 4) != 0 ? bodyV2.orderId : str3;
        boolean z14 = (i10 & 8) != 0 ? bodyV2.nativeJsonRequestSupported : z10;
        NativePromoCodeDataV2 nativePromoCodeDataV3 = (i10 & 16) != 0 ? bodyV2.promoCodeData : nativePromoCodeDataV2;
        boolean z15 = (i10 & 32) != 0 ? bodyV2.activeMerchant : z11;
        String str18 = (i10 & 64) != 0 ? bodyV2.extraParamsMap : str4;
        ArrayList arrayList2 = (i10 & 128) != 0 ? bodyV2.pcfExclusionList : arrayList;
        MerchantDetailsV2 merchantDetailsV3 = (i10 & 256) != 0 ? bodyV2.merchantDetails : merchantDetailsV2;
        UserDetailsV2 userDetailsV3 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bodyV2.userDetails : userDetailsV2;
        String str19 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bodyV2.onTheFlyKYCRequired : str5;
        ResultInfoV2 resultInfoV3 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bodyV2.resultInfo : resultInfoV2;
        String str20 = (i10 & 4096) != 0 ? bodyV2.displayMessage : str6;
        MerchantPayOptionV2 merchantPayOptionV3 = (i10 & 8192) != 0 ? bodyV2.merchantPayOption : merchantPayOptionV2;
        String str21 = str15;
        String str22 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? bodyV2.walletOnly : str7;
        boolean z16 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? bodyV2.pcfEnabled : z12;
        String str23 = (i10 & 65536) != 0 ? bodyV2.oneClickMaxAmount : str8;
        String str24 = (i10 & 131072) != 0 ? bodyV2.infoButtonUpdateMessage : str9;
        String str25 = (i10 & 262144) != 0 ? bodyV2.consultFeeResponse : str10;
        String str26 = (i10 & 524288) != 0 ? bodyV2.paymentFlow : str11;
        String str27 = (i10 & 1048576) != 0 ? bodyV2.iconBaseUrl : str12;
        MerchantLimitInfoV2 merchantLimitInfoV3 = (i10 & 2097152) != 0 ? bodyV2.merchantLimitInfo : merchantLimitInfoV2;
        CashBackOffers cashBackOffers2 = (i10 & 4194304) != 0 ? bodyV2.cashBackOffers : cashBackOffers;
        boolean z17 = (i10 & 8388608) != 0 ? bodyV2.addDescriptionMandatory : z13;
        String str28 = (i10 & 16777216) != 0 ? bodyV2.descriptionTextFormat : str13;
        Object obj3 = (i10 & 33554432) != 0 ? bodyV2.consultDetails : obj;
        String str29 = (i10 & 67108864) != 0 ? bodyV2.postpaid2FAThresholdValue : str14;
        Boolean bool4 = (i10 & 134217728) != 0 ? bodyV2.postpaid2FAEnabled : bool;
        Boolean bool5 = (i10 & 268435456) != 0 ? bodyV2.isDynamicUIApiEnable : bool2;
        if ((i10 & 536870912) != 0) {
            bool3 = bool5;
            tipDetails2 = bodyV2.tipDetails;
        } else {
            tipDetails2 = tipDetails;
            bool3 = bool5;
        }
        return bodyV2.copy(str21, str16, str17, z14, nativePromoCodeDataV3, z15, str18, arrayList2, merchantDetailsV3, userDetailsV3, str19, resultInfoV3, str20, merchantPayOptionV3, str22, z16, str23, str24, str25, str26, str27, merchantLimitInfoV3, cashBackOffers2, z17, str28, obj3, str29, bool4, bool3, tipDetails2);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZeroCostEmi() {
        return this.zeroCostEmi;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final UserDetailsV2 getUserDetails() {
        return this.userDetails;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOnTheFlyKYCRequired() {
        return this.onTheFlyKYCRequired;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ResultInfoV2 getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDisplayMessage() {
        return this.displayMessage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final MerchantPayOptionV2 getMerchantPayOption() {
        return this.merchantPayOption;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getWalletOnly() {
        return this.walletOnly;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getPcfEnabled() {
        return this.pcfEnabled;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOneClickMaxAmount() {
        return this.oneClickMaxAmount;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getInfoButtonUpdateMessage() {
        return this.infoButtonUpdateMessage;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getConsultFeeResponse() {
        return this.consultFeeResponse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantOfferMessage() {
        return this.merchantOfferMessage;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getIconBaseUrl() {
        return this.iconBaseUrl;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final MerchantLimitInfoV2 getMerchantLimitInfo() {
        return this.merchantLimitInfo;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final CashBackOffers getCashBackOffers() {
        return this.cashBackOffers;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getAddDescriptionMandatory() {
        return this.addDescriptionMandatory;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getDescriptionTextFormat() {
        return this.descriptionTextFormat;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Object getConsultDetails() {
        return this.consultDetails;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPostpaid2FAThresholdValue() {
        return this.postpaid2FAThresholdValue;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getPostpaid2FAEnabled() {
        return this.postpaid2FAEnabled;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsDynamicUIApiEnable() {
        return this.isDynamicUIApiEnable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final TipDetails getTipDetails() {
        return this.tipDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNativeJsonRequestSupported() {
        return this.nativeJsonRequestSupported;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NativePromoCodeDataV2 getPromoCodeData() {
        return this.promoCodeData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getActiveMerchant() {
        return this.activeMerchant;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    public final ArrayList<String> component8() {
        return this.pcfExclusionList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MerchantDetailsV2 getMerchantDetails() {
        return this.merchantDetails;
    }

    public final BodyV2 copy(String zeroCostEmi, String merchantOfferMessage, String orderId, boolean nativeJsonRequestSupported, NativePromoCodeDataV2 promoCodeData, boolean activeMerchant, String extraParamsMap, ArrayList<String> pcfExclusionList, MerchantDetailsV2 merchantDetails, UserDetailsV2 userDetails, String onTheFlyKYCRequired, ResultInfoV2 resultInfo, String displayMessage, MerchantPayOptionV2 merchantPayOption, String walletOnly, boolean pcfEnabled, String oneClickMaxAmount, String infoButtonUpdateMessage, String consultFeeResponse, String paymentFlow, String iconBaseUrl, MerchantLimitInfoV2 merchantLimitInfo, CashBackOffers cashBackOffers, boolean addDescriptionMandatory, String descriptionTextFormat, Object consultDetails, String postpaid2FAThresholdValue, Boolean postpaid2FAEnabled, Boolean isDynamicUIApiEnable, TipDetails tipDetails) {
        return new BodyV2(zeroCostEmi, merchantOfferMessage, orderId, nativeJsonRequestSupported, promoCodeData, activeMerchant, extraParamsMap, pcfExclusionList, merchantDetails, userDetails, onTheFlyKYCRequired, resultInfo, displayMessage, merchantPayOption, walletOnly, pcfEnabled, oneClickMaxAmount, infoButtonUpdateMessage, consultFeeResponse, paymentFlow, iconBaseUrl, merchantLimitInfo, cashBackOffers, addDescriptionMandatory, descriptionTextFormat, consultDetails, postpaid2FAThresholdValue, postpaid2FAEnabled, isDynamicUIApiEnable, tipDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BodyV2)) {
            return false;
        }
        BodyV2 bodyV2 = (BodyV2) other;
        return Intrinsics.areEqual(this.zeroCostEmi, bodyV2.zeroCostEmi) && Intrinsics.areEqual(this.merchantOfferMessage, bodyV2.merchantOfferMessage) && Intrinsics.areEqual(this.orderId, bodyV2.orderId) && this.nativeJsonRequestSupported == bodyV2.nativeJsonRequestSupported && Intrinsics.areEqual(this.promoCodeData, bodyV2.promoCodeData) && this.activeMerchant == bodyV2.activeMerchant && Intrinsics.areEqual(this.extraParamsMap, bodyV2.extraParamsMap) && Intrinsics.areEqual(this.pcfExclusionList, bodyV2.pcfExclusionList) && Intrinsics.areEqual(this.merchantDetails, bodyV2.merchantDetails) && Intrinsics.areEqual(this.userDetails, bodyV2.userDetails) && Intrinsics.areEqual(this.onTheFlyKYCRequired, bodyV2.onTheFlyKYCRequired) && Intrinsics.areEqual(this.resultInfo, bodyV2.resultInfo) && Intrinsics.areEqual(this.displayMessage, bodyV2.displayMessage) && Intrinsics.areEqual(this.merchantPayOption, bodyV2.merchantPayOption) && Intrinsics.areEqual(this.walletOnly, bodyV2.walletOnly) && this.pcfEnabled == bodyV2.pcfEnabled && Intrinsics.areEqual(this.oneClickMaxAmount, bodyV2.oneClickMaxAmount) && Intrinsics.areEqual(this.infoButtonUpdateMessage, bodyV2.infoButtonUpdateMessage) && Intrinsics.areEqual(this.consultFeeResponse, bodyV2.consultFeeResponse) && Intrinsics.areEqual(this.paymentFlow, bodyV2.paymentFlow) && Intrinsics.areEqual(this.iconBaseUrl, bodyV2.iconBaseUrl) && Intrinsics.areEqual(this.merchantLimitInfo, bodyV2.merchantLimitInfo) && Intrinsics.areEqual(this.cashBackOffers, bodyV2.cashBackOffers) && this.addDescriptionMandatory == bodyV2.addDescriptionMandatory && Intrinsics.areEqual(this.descriptionTextFormat, bodyV2.descriptionTextFormat) && Intrinsics.areEqual(this.consultDetails, bodyV2.consultDetails) && Intrinsics.areEqual(this.postpaid2FAThresholdValue, bodyV2.postpaid2FAThresholdValue) && Intrinsics.areEqual(this.postpaid2FAEnabled, bodyV2.postpaid2FAEnabled) && Intrinsics.areEqual(this.isDynamicUIApiEnable, bodyV2.isDynamicUIApiEnable) && Intrinsics.areEqual(this.tipDetails, bodyV2.tipDetails);
    }

    public final boolean getActiveMerchant() {
        return this.activeMerchant;
    }

    public final boolean getAddDescriptionMandatory() {
        return this.addDescriptionMandatory;
    }

    public final CashBackOffers getCashBackOffers() {
        return this.cashBackOffers;
    }

    public final Object getConsultDetails() {
        return this.consultDetails;
    }

    public final String getConsultFeeResponse() {
        return this.consultFeeResponse;
    }

    public final String getDescriptionTextFormat() {
        return this.descriptionTextFormat;
    }

    public final String getDisplayMessage() {
        return this.displayMessage;
    }

    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    public final String getIconBaseUrl() {
        return this.iconBaseUrl;
    }

    public final String getInfoButtonUpdateMessage() {
        return this.infoButtonUpdateMessage;
    }

    public final MerchantDetailsV2 getMerchantDetails() {
        return this.merchantDetails;
    }

    public final MerchantLimitInfoV2 getMerchantLimitInfo() {
        return this.merchantLimitInfo;
    }

    public final String getMerchantOfferMessage() {
        return this.merchantOfferMessage;
    }

    public final MerchantPayOptionV2 getMerchantPayOption() {
        return this.merchantPayOption;
    }

    public final boolean getNativeJsonRequestSupported() {
        return this.nativeJsonRequestSupported;
    }

    public final String getOnTheFlyKYCRequired() {
        return this.onTheFlyKYCRequired;
    }

    public final String getOneClickMaxAmount() {
        return this.oneClickMaxAmount;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    public final boolean getPcfEnabled() {
        return this.pcfEnabled;
    }

    public final ArrayList<String> getPcfExclusionList() {
        return this.pcfExclusionList;
    }

    public final Boolean getPostpaid2FAEnabled() {
        return this.postpaid2FAEnabled;
    }

    public final String getPostpaid2FAThresholdValue() {
        return this.postpaid2FAThresholdValue;
    }

    public final NativePromoCodeDataV2 getPromoCodeData() {
        return this.promoCodeData;
    }

    public final ResultInfoV2 getResultInfo() {
        return this.resultInfo;
    }

    public final TipDetails getTipDetails() {
        return this.tipDetails;
    }

    public final UserDetailsV2 getUserDetails() {
        return this.userDetails;
    }

    public final String getWalletOnly() {
        return this.walletOnly;
    }

    public final String getZeroCostEmi() {
        return this.zeroCostEmi;
    }

    public int hashCode() {
        String str = this.zeroCostEmi;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantOfferMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderId;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.nativeJsonRequestSupported)) * 31;
        NativePromoCodeDataV2 nativePromoCodeDataV2 = this.promoCodeData;
        int iHashCode4 = (((iHashCode3 + (nativePromoCodeDataV2 == null ? 0 : nativePromoCodeDataV2.hashCode())) * 31) + Boolean.hashCode(this.activeMerchant)) * 31;
        String str4 = this.extraParamsMap;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ArrayList<String> arrayList = this.pcfExclusionList;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        MerchantDetailsV2 merchantDetailsV2 = this.merchantDetails;
        int iHashCode7 = (iHashCode6 + (merchantDetailsV2 == null ? 0 : merchantDetailsV2.hashCode())) * 31;
        UserDetailsV2 userDetailsV2 = this.userDetails;
        int iHashCode8 = (iHashCode7 + (userDetailsV2 == null ? 0 : userDetailsV2.hashCode())) * 31;
        String str5 = this.onTheFlyKYCRequired;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ResultInfoV2 resultInfoV2 = this.resultInfo;
        int iHashCode10 = (iHashCode9 + (resultInfoV2 == null ? 0 : resultInfoV2.hashCode())) * 31;
        String str6 = this.displayMessage;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MerchantPayOptionV2 merchantPayOptionV2 = this.merchantPayOption;
        int iHashCode12 = (iHashCode11 + (merchantPayOptionV2 == null ? 0 : merchantPayOptionV2.hashCode())) * 31;
        String str7 = this.walletOnly;
        int iHashCode13 = (((iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.pcfEnabled)) * 31;
        String str8 = this.oneClickMaxAmount;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.infoButtonUpdateMessage;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.consultFeeResponse;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.paymentFlow;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.iconBaseUrl;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        MerchantLimitInfoV2 merchantLimitInfoV2 = this.merchantLimitInfo;
        int iHashCode19 = (iHashCode18 + (merchantLimitInfoV2 == null ? 0 : merchantLimitInfoV2.hashCode())) * 31;
        CashBackOffers cashBackOffers = this.cashBackOffers;
        int iHashCode20 = (((iHashCode19 + (cashBackOffers == null ? 0 : cashBackOffers.hashCode())) * 31) + Boolean.hashCode(this.addDescriptionMandatory)) * 31;
        String str13 = this.descriptionTextFormat;
        int iHashCode21 = (iHashCode20 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Object obj = this.consultDetails;
        int iHashCode22 = (iHashCode21 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str14 = this.postpaid2FAThresholdValue;
        int iHashCode23 = (iHashCode22 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool = this.postpaid2FAEnabled;
        int iHashCode24 = (iHashCode23 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isDynamicUIApiEnable;
        int iHashCode25 = (iHashCode24 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        TipDetails tipDetails = this.tipDetails;
        return iHashCode25 + (tipDetails != null ? tipDetails.hashCode() : 0);
    }

    public final Boolean isDynamicUIApiEnable() {
        return this.isDynamicUIApiEnable;
    }

    public final void setActiveMerchant(boolean z10) {
        this.activeMerchant = z10;
    }

    public final void setCashBackOffers(CashBackOffers cashBackOffers) {
        this.cashBackOffers = cashBackOffers;
    }

    public final void setConsultDetails(Object obj) {
        this.consultDetails = obj;
    }

    public final void setDynamicUIApiEnable(Boolean bool) {
        this.isDynamicUIApiEnable = bool;
    }

    public final void setMerchantDetails(MerchantDetailsV2 merchantDetailsV2) {
        this.merchantDetails = merchantDetailsV2;
    }

    public final void setMerchantPayOption(MerchantPayOptionV2 merchantPayOptionV2) {
        this.merchantPayOption = merchantPayOptionV2;
    }

    public final void setNativeJsonRequestSupported(boolean z10) {
        this.nativeJsonRequestSupported = z10;
    }

    public final void setOnTheFlyKYCRequired(String str) {
        this.onTheFlyKYCRequired = str;
    }

    public final void setOneClickMaxAmount(String str) {
        this.oneClickMaxAmount = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPaymentFlow(String str) {
        this.paymentFlow = str;
    }

    public final void setPcfEnabled(boolean z10) {
        this.pcfEnabled = z10;
    }

    public final void setPcfExclusionList(ArrayList<String> arrayList) {
        this.pcfExclusionList = arrayList;
    }

    public final void setPostpaid2FAEnabled(Boolean bool) {
        this.postpaid2FAEnabled = bool;
    }

    public final void setPostpaid2FAThresholdValue(String str) {
        this.postpaid2FAThresholdValue = str;
    }

    public final void setResultInfo(ResultInfoV2 resultInfoV2) {
        this.resultInfo = resultInfoV2;
    }

    public final void setTipDetails(TipDetails tipDetails) {
        this.tipDetails = tipDetails;
    }

    public final void setUserDetails(UserDetailsV2 userDetailsV2) {
        this.userDetails = userDetailsV2;
    }

    public final void setWalletOnly(String str) {
        this.walletOnly = str;
    }

    public final void setZeroCostEmi(String str) {
        this.zeroCostEmi = str;
    }

    public /* synthetic */ BodyV2(String str, String str2, String str3, boolean z10, NativePromoCodeDataV2 nativePromoCodeDataV2, boolean z11, String str4, ArrayList arrayList, MerchantDetailsV2 merchantDetailsV2, UserDetailsV2 userDetailsV2, String str5, ResultInfoV2 resultInfoV2, String str6, MerchantPayOptionV2 merchantPayOptionV2, String str7, boolean z12, String str8, String str9, String str10, String str11, String str12, MerchantLimitInfoV2 merchantLimitInfoV2, CashBackOffers cashBackOffers, boolean z13, String str13, Object obj, String str14, Boolean bool, Boolean bool2, TipDetails tipDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : nativePromoCodeDataV2, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : arrayList, (i10 & 256) != 0 ? null : merchantDetailsV2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : userDetailsV2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : resultInfoV2, (i10 & 4096) != 0 ? null : str6, (i10 & 8192) != 0 ? null : merchantPayOptionV2, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str7, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z12, (i10 & 65536) != 0 ? null : str8, (i10 & 131072) != 0 ? null : str9, (i10 & 262144) != 0 ? null : str10, (i10 & 524288) != 0 ? null : str11, (i10 & 1048576) != 0 ? null : str12, (i10 & 2097152) != 0 ? null : merchantLimitInfoV2, (i10 & 4194304) != 0 ? null : cashBackOffers, (i10 & 8388608) != 0 ? false : z13, (i10 & 16777216) != 0 ? null : str13, (i10 & 33554432) != 0 ? null : obj, (i10 & 67108864) != 0 ? null : str14, (i10 & 134217728) != 0 ? Boolean.FALSE : bool, (i10 & 268435456) != 0 ? Boolean.FALSE : bool2, (i10 & 536870912) != 0 ? null : tipDetails);
    }

    public String toString() {
        return "BodyV2(zeroCostEmi=" + this.zeroCostEmi + ", merchantOfferMessage=" + this.merchantOfferMessage + ", orderId=" + this.orderId + ", nativeJsonRequestSupported=" + this.nativeJsonRequestSupported + ", promoCodeData=" + this.promoCodeData + ", activeMerchant=" + this.activeMerchant + ", extraParamsMap=" + this.extraParamsMap + ", pcfExclusionList=" + this.pcfExclusionList + ", merchantDetails=" + this.merchantDetails + ", userDetails=" + this.userDetails + ", onTheFlyKYCRequired=" + this.onTheFlyKYCRequired + ", resultInfo=" + this.resultInfo + ", displayMessage=" + this.displayMessage + ", merchantPayOption=" + this.merchantPayOption + ", walletOnly=" + this.walletOnly + ", pcfEnabled=" + this.pcfEnabled + ", oneClickMaxAmount=" + this.oneClickMaxAmount + ", infoButtonUpdateMessage=" + this.infoButtonUpdateMessage + ", consultFeeResponse=" + this.consultFeeResponse + ", paymentFlow=" + this.paymentFlow + ", iconBaseUrl=" + this.iconBaseUrl + ", merchantLimitInfo=" + this.merchantLimitInfo + ", cashBackOffers=" + this.cashBackOffers + ", addDescriptionMandatory=" + this.addDescriptionMandatory + ", descriptionTextFormat=" + this.descriptionTextFormat + ", consultDetails=" + this.consultDetails + ", postpaid2FAThresholdValue=" + this.postpaid2FAThresholdValue + YXAkFhvmrjl.BTwWEuejJu + this.postpaid2FAEnabled + ", isDynamicUIApiEnable=" + this.isDynamicUIApiEnable + ", tipDetails=" + this.tipDetails + ")";
    }

    public BodyV2(String str, String str2, String str3, boolean z10, NativePromoCodeDataV2 nativePromoCodeDataV2, boolean z11, String str4, ArrayList<String> arrayList, MerchantDetailsV2 merchantDetailsV2, UserDetailsV2 userDetailsV2, String str5, ResultInfoV2 resultInfoV2, String str6, MerchantPayOptionV2 merchantPayOptionV2, String str7, boolean z12, String str8, String str9, String str10, String str11, String str12, MerchantLimitInfoV2 merchantLimitInfoV2, CashBackOffers cashBackOffers, boolean z13, String str13, Object obj, String str14, Boolean bool, Boolean bool2, TipDetails tipDetails) {
        this.zeroCostEmi = str;
        this.merchantOfferMessage = str2;
        this.orderId = str3;
        this.nativeJsonRequestSupported = z10;
        this.promoCodeData = nativePromoCodeDataV2;
        this.activeMerchant = z11;
        this.extraParamsMap = str4;
        this.pcfExclusionList = arrayList;
        this.merchantDetails = merchantDetailsV2;
        this.userDetails = userDetailsV2;
        this.onTheFlyKYCRequired = str5;
        this.resultInfo = resultInfoV2;
        this.displayMessage = str6;
        this.merchantPayOption = merchantPayOptionV2;
        this.walletOnly = str7;
        this.pcfEnabled = z12;
        this.oneClickMaxAmount = str8;
        this.infoButtonUpdateMessage = str9;
        this.consultFeeResponse = str10;
        this.paymentFlow = str11;
        this.iconBaseUrl = str12;
        this.merchantLimitInfo = merchantLimitInfoV2;
        this.cashBackOffers = cashBackOffers;
        this.addDescriptionMandatory = z13;
        this.descriptionTextFormat = str13;
        this.consultDetails = obj;
        this.postpaid2FAThresholdValue = str14;
        this.postpaid2FAEnabled = bool;
        this.isDynamicUIApiEnable = bool2;
        this.tipDetails = tipDetails;
    }
}
