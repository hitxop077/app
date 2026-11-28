package net.one97.paytm.nativesdk.common.viewmodel;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b\u0012\b\b\u0002\u0010 \u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bHÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001bHÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u008f\u0002\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00052\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00052\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\b\b\u0002\u0010 \u001a\u00020\u0003HÆ\u0001J\u0013\u0010P\u001a\u00020\u00032\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\tHÖ\u0001J\t\u0010S\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010#R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010#R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010#R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010#R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010#R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010#R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010#¨\u0006T"}, d2 = {"Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;", "", "isLoaderVisible", "", "loaderMsg", "", "isCashbackVisible", "cashbackMsg", "offerIconRes", "", "isOfferError", "isMultiItemStripVisible", "multiItemStripText", "isViewDetailsVisible", "isDetailCardVisible", "isPlatformFeeVisible", "platformFeeLabel", "platformFeeMsg", "isConvenienceFeeVisible", "convenienceFeeLabel", "convenienceFeeMsg", "isDiscountVisible", "discountLabel", "discountMsg", "showItemWiseDiscountStrip", "itemWiseDiscountText", "itemWiseDetails", "", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "itemWiseEffectivePrice", "appliedOffers", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "isVoucherPayment", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;IZZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Z)V", "()Z", "getLoaderMsg", "()Ljava/lang/String;", "getCashbackMsg", "getOfferIconRes", "()I", "getMultiItemStripText", "getPlatformFeeLabel", "getPlatformFeeMsg", "getConvenienceFeeLabel", "getConvenienceFeeMsg", "getDiscountLabel", "getDiscountMsg", "getShowItemWiseDiscountStrip", "getItemWiseDiscountText", "getItemWiseDetails", "()Ljava/util/List;", "getItemWiseEffectivePrice", "getAppliedOffers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChargesAndOfferUiState {
    public static final int $stable = 8;
    private final List<AppliedOfferDisplayItem> appliedOffers;
    private final String cashbackMsg;
    private final String convenienceFeeLabel;
    private final String convenienceFeeMsg;
    private final String discountLabel;
    private final String discountMsg;
    private final boolean isCashbackVisible;
    private final boolean isConvenienceFeeVisible;
    private final boolean isDetailCardVisible;
    private final boolean isDiscountVisible;
    private final boolean isLoaderVisible;
    private final boolean isMultiItemStripVisible;
    private final boolean isOfferError;
    private final boolean isPlatformFeeVisible;
    private final boolean isViewDetailsVisible;
    private final boolean isVoucherPayment;
    private final List<EmiItemWiseDetailsModel> itemWiseDetails;
    private final String itemWiseDiscountText;
    private final String itemWiseEffectivePrice;
    private final String loaderMsg;
    private final String multiItemStripText;
    private final int offerIconRes;
    private final String platformFeeLabel;
    private final String platformFeeMsg;
    private final boolean showItemWiseDiscountStrip;

    public ChargesAndOfferUiState() {
        this(false, null, false, null, 0, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 33554431, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChargesAndOfferUiState copy$default(ChargesAndOfferUiState chargesAndOfferUiState, boolean z10, String str, boolean z11, String str2, int i10, boolean z12, boolean z13, String str3, boolean z14, boolean z15, boolean z16, String str4, String str5, boolean z17, String str6, String str7, boolean z18, String str8, String str9, boolean z19, String str10, List list, String str11, List list2, boolean z20, int i11, Object obj) {
        boolean z21;
        List list3;
        boolean z22 = (i11 & 1) != 0 ? chargesAndOfferUiState.isLoaderVisible : z10;
        String str12 = (i11 & 2) != 0 ? chargesAndOfferUiState.loaderMsg : str;
        boolean z23 = (i11 & 4) != 0 ? chargesAndOfferUiState.isCashbackVisible : z11;
        String str13 = (i11 & 8) != 0 ? chargesAndOfferUiState.cashbackMsg : str2;
        int i12 = (i11 & 16) != 0 ? chargesAndOfferUiState.offerIconRes : i10;
        boolean z24 = (i11 & 32) != 0 ? chargesAndOfferUiState.isOfferError : z12;
        boolean z25 = (i11 & 64) != 0 ? chargesAndOfferUiState.isMultiItemStripVisible : z13;
        String str14 = (i11 & 128) != 0 ? chargesAndOfferUiState.multiItemStripText : str3;
        boolean z26 = (i11 & 256) != 0 ? chargesAndOfferUiState.isViewDetailsVisible : z14;
        boolean z27 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? chargesAndOfferUiState.isDetailCardVisible : z15;
        boolean z28 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? chargesAndOfferUiState.isPlatformFeeVisible : z16;
        String str15 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? chargesAndOfferUiState.platformFeeLabel : str4;
        String str16 = (i11 & 4096) != 0 ? chargesAndOfferUiState.platformFeeMsg : str5;
        boolean z29 = (i11 & 8192) != 0 ? chargesAndOfferUiState.isConvenienceFeeVisible : z17;
        boolean z30 = z22;
        String str17 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? chargesAndOfferUiState.convenienceFeeLabel : str6;
        String str18 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? chargesAndOfferUiState.convenienceFeeMsg : str7;
        boolean z31 = (i11 & 65536) != 0 ? chargesAndOfferUiState.isDiscountVisible : z18;
        String str19 = (i11 & 131072) != 0 ? chargesAndOfferUiState.discountLabel : str8;
        String str20 = (i11 & 262144) != 0 ? chargesAndOfferUiState.discountMsg : str9;
        boolean z32 = (i11 & 524288) != 0 ? chargesAndOfferUiState.showItemWiseDiscountStrip : z19;
        String str21 = (i11 & 1048576) != 0 ? chargesAndOfferUiState.itemWiseDiscountText : str10;
        List list4 = (i11 & 2097152) != 0 ? chargesAndOfferUiState.itemWiseDetails : list;
        String str22 = (i11 & 4194304) != 0 ? chargesAndOfferUiState.itemWiseEffectivePrice : str11;
        List list5 = (i11 & 8388608) != 0 ? chargesAndOfferUiState.appliedOffers : list2;
        if ((i11 & 16777216) != 0) {
            list3 = list5;
            z21 = chargesAndOfferUiState.isVoucherPayment;
        } else {
            z21 = z20;
            list3 = list5;
        }
        return chargesAndOfferUiState.copy(z30, str12, z23, str13, i12, z24, z25, str14, z26, z27, z28, str15, str16, z29, str17, str18, z31, str19, str20, z32, str21, list4, str22, list3, z21);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoaderVisible() {
        return this.isLoaderVisible;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsDetailCardVisible() {
        return this.isDetailCardVisible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsPlatformFeeVisible() {
        return this.isPlatformFeeVisible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPlatformFeeMsg() {
        return this.platformFeeMsg;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsConvenienceFeeVisible() {
        return this.isConvenienceFeeVisible;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getConvenienceFeeMsg() {
        return this.convenienceFeeMsg;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsDiscountVisible() {
        return this.isDiscountVisible;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getDiscountLabel() {
        return this.discountLabel;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDiscountMsg() {
        return this.discountMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoaderMsg() {
        return this.loaderMsg;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getShowItemWiseDiscountStrip() {
        return this.showItemWiseDiscountStrip;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getItemWiseDiscountText() {
        return this.itemWiseDiscountText;
    }

    public final List<EmiItemWiseDetailsModel> component22() {
        return this.itemWiseDetails;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getItemWiseEffectivePrice() {
        return this.itemWiseEffectivePrice;
    }

    public final List<AppliedOfferDisplayItem> component24() {
        return this.appliedOffers;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsVoucherPayment() {
        return this.isVoucherPayment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCashbackVisible() {
        return this.isCashbackVisible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCashbackMsg() {
        return this.cashbackMsg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOfferIconRes() {
        return this.offerIconRes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOfferError() {
        return this.isOfferError;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMultiItemStripVisible() {
        return this.isMultiItemStripVisible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMultiItemStripText() {
        return this.multiItemStripText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsViewDetailsVisible() {
        return this.isViewDetailsVisible;
    }

    public final ChargesAndOfferUiState copy(boolean isLoaderVisible, String loaderMsg, boolean isCashbackVisible, String cashbackMsg, int offerIconRes, boolean isOfferError, boolean isMultiItemStripVisible, String multiItemStripText, boolean isViewDetailsVisible, boolean isDetailCardVisible, boolean isPlatformFeeVisible, String platformFeeLabel, String platformFeeMsg, boolean isConvenienceFeeVisible, String convenienceFeeLabel, String convenienceFeeMsg, boolean isDiscountVisible, String discountLabel, String discountMsg, boolean showItemWiseDiscountStrip, String itemWiseDiscountText, List<EmiItemWiseDetailsModel> itemWiseDetails, String itemWiseEffectivePrice, List<AppliedOfferDisplayItem> appliedOffers, boolean isVoucherPayment) {
        Intrinsics.checkNotNullParameter(loaderMsg, "loaderMsg");
        Intrinsics.checkNotNullParameter(cashbackMsg, "cashbackMsg");
        Intrinsics.checkNotNullParameter(multiItemStripText, "multiItemStripText");
        Intrinsics.checkNotNullParameter(platformFeeLabel, "platformFeeLabel");
        Intrinsics.checkNotNullParameter(platformFeeMsg, "platformFeeMsg");
        Intrinsics.checkNotNullParameter(convenienceFeeLabel, "convenienceFeeLabel");
        Intrinsics.checkNotNullParameter(convenienceFeeMsg, "convenienceFeeMsg");
        Intrinsics.checkNotNullParameter(discountLabel, "discountLabel");
        Intrinsics.checkNotNullParameter(discountMsg, "discountMsg");
        Intrinsics.checkNotNullParameter(itemWiseDiscountText, "itemWiseDiscountText");
        Intrinsics.checkNotNullParameter(itemWiseDetails, "itemWiseDetails");
        Intrinsics.checkNotNullParameter(itemWiseEffectivePrice, "itemWiseEffectivePrice");
        Intrinsics.checkNotNullParameter(appliedOffers, "appliedOffers");
        return new ChargesAndOfferUiState(isLoaderVisible, loaderMsg, isCashbackVisible, cashbackMsg, offerIconRes, isOfferError, isMultiItemStripVisible, multiItemStripText, isViewDetailsVisible, isDetailCardVisible, isPlatformFeeVisible, platformFeeLabel, platformFeeMsg, isConvenienceFeeVisible, convenienceFeeLabel, convenienceFeeMsg, isDiscountVisible, discountLabel, discountMsg, showItemWiseDiscountStrip, itemWiseDiscountText, itemWiseDetails, itemWiseEffectivePrice, appliedOffers, isVoucherPayment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargesAndOfferUiState)) {
            return false;
        }
        ChargesAndOfferUiState chargesAndOfferUiState = (ChargesAndOfferUiState) other;
        return this.isLoaderVisible == chargesAndOfferUiState.isLoaderVisible && Intrinsics.areEqual(this.loaderMsg, chargesAndOfferUiState.loaderMsg) && this.isCashbackVisible == chargesAndOfferUiState.isCashbackVisible && Intrinsics.areEqual(this.cashbackMsg, chargesAndOfferUiState.cashbackMsg) && this.offerIconRes == chargesAndOfferUiState.offerIconRes && this.isOfferError == chargesAndOfferUiState.isOfferError && this.isMultiItemStripVisible == chargesAndOfferUiState.isMultiItemStripVisible && Intrinsics.areEqual(this.multiItemStripText, chargesAndOfferUiState.multiItemStripText) && this.isViewDetailsVisible == chargesAndOfferUiState.isViewDetailsVisible && this.isDetailCardVisible == chargesAndOfferUiState.isDetailCardVisible && this.isPlatformFeeVisible == chargesAndOfferUiState.isPlatformFeeVisible && Intrinsics.areEqual(this.platformFeeLabel, chargesAndOfferUiState.platformFeeLabel) && Intrinsics.areEqual(this.platformFeeMsg, chargesAndOfferUiState.platformFeeMsg) && this.isConvenienceFeeVisible == chargesAndOfferUiState.isConvenienceFeeVisible && Intrinsics.areEqual(this.convenienceFeeLabel, chargesAndOfferUiState.convenienceFeeLabel) && Intrinsics.areEqual(this.convenienceFeeMsg, chargesAndOfferUiState.convenienceFeeMsg) && this.isDiscountVisible == chargesAndOfferUiState.isDiscountVisible && Intrinsics.areEqual(this.discountLabel, chargesAndOfferUiState.discountLabel) && Intrinsics.areEqual(this.discountMsg, chargesAndOfferUiState.discountMsg) && this.showItemWiseDiscountStrip == chargesAndOfferUiState.showItemWiseDiscountStrip && Intrinsics.areEqual(this.itemWiseDiscountText, chargesAndOfferUiState.itemWiseDiscountText) && Intrinsics.areEqual(this.itemWiseDetails, chargesAndOfferUiState.itemWiseDetails) && Intrinsics.areEqual(this.itemWiseEffectivePrice, chargesAndOfferUiState.itemWiseEffectivePrice) && Intrinsics.areEqual(this.appliedOffers, chargesAndOfferUiState.appliedOffers) && this.isVoucherPayment == chargesAndOfferUiState.isVoucherPayment;
    }

    public final List<AppliedOfferDisplayItem> getAppliedOffers() {
        return this.appliedOffers;
    }

    public final String getCashbackMsg() {
        return this.cashbackMsg;
    }

    public final String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    public final String getConvenienceFeeMsg() {
        return this.convenienceFeeMsg;
    }

    public final String getDiscountLabel() {
        return this.discountLabel;
    }

    public final String getDiscountMsg() {
        return this.discountMsg;
    }

    public final List<EmiItemWiseDetailsModel> getItemWiseDetails() {
        return this.itemWiseDetails;
    }

    public final String getItemWiseDiscountText() {
        return this.itemWiseDiscountText;
    }

    public final String getItemWiseEffectivePrice() {
        return this.itemWiseEffectivePrice;
    }

    public final String getLoaderMsg() {
        return this.loaderMsg;
    }

    public final String getMultiItemStripText() {
        return this.multiItemStripText;
    }

    public final int getOfferIconRes() {
        return this.offerIconRes;
    }

    public final String getPlatformFeeLabel() {
        return this.platformFeeLabel;
    }

    public final String getPlatformFeeMsg() {
        return this.platformFeeMsg;
    }

    public final boolean getShowItemWiseDiscountStrip() {
        return this.showItemWiseDiscountStrip;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.isLoaderVisible) * 31) + this.loaderMsg.hashCode()) * 31) + Boolean.hashCode(this.isCashbackVisible)) * 31) + this.cashbackMsg.hashCode()) * 31) + Integer.hashCode(this.offerIconRes)) * 31) + Boolean.hashCode(this.isOfferError)) * 31) + Boolean.hashCode(this.isMultiItemStripVisible)) * 31) + this.multiItemStripText.hashCode()) * 31) + Boolean.hashCode(this.isViewDetailsVisible)) * 31) + Boolean.hashCode(this.isDetailCardVisible)) * 31) + Boolean.hashCode(this.isPlatformFeeVisible)) * 31) + this.platformFeeLabel.hashCode()) * 31) + this.platformFeeMsg.hashCode()) * 31) + Boolean.hashCode(this.isConvenienceFeeVisible)) * 31) + this.convenienceFeeLabel.hashCode()) * 31) + this.convenienceFeeMsg.hashCode()) * 31) + Boolean.hashCode(this.isDiscountVisible)) * 31) + this.discountLabel.hashCode()) * 31) + this.discountMsg.hashCode()) * 31) + Boolean.hashCode(this.showItemWiseDiscountStrip)) * 31) + this.itemWiseDiscountText.hashCode()) * 31) + this.itemWiseDetails.hashCode()) * 31) + this.itemWiseEffectivePrice.hashCode()) * 31) + this.appliedOffers.hashCode()) * 31) + Boolean.hashCode(this.isVoucherPayment);
    }

    public final boolean isCashbackVisible() {
        return this.isCashbackVisible;
    }

    public final boolean isConvenienceFeeVisible() {
        return this.isConvenienceFeeVisible;
    }

    public final boolean isDetailCardVisible() {
        return this.isDetailCardVisible;
    }

    public final boolean isDiscountVisible() {
        return this.isDiscountVisible;
    }

    public final boolean isLoaderVisible() {
        return this.isLoaderVisible;
    }

    public final boolean isMultiItemStripVisible() {
        return this.isMultiItemStripVisible;
    }

    public final boolean isOfferError() {
        return this.isOfferError;
    }

    public final boolean isPlatformFeeVisible() {
        return this.isPlatformFeeVisible;
    }

    public final boolean isViewDetailsVisible() {
        return this.isViewDetailsVisible;
    }

    public final boolean isVoucherPayment() {
        return this.isVoucherPayment;
    }

    public String toString() {
        return "ChargesAndOfferUiState(isLoaderVisible=" + this.isLoaderVisible + ", loaderMsg=" + this.loaderMsg + ", isCashbackVisible=" + this.isCashbackVisible + ", cashbackMsg=" + this.cashbackMsg + ", offerIconRes=" + this.offerIconRes + ", isOfferError=" + this.isOfferError + ", isMultiItemStripVisible=" + this.isMultiItemStripVisible + ", multiItemStripText=" + this.multiItemStripText + ", isViewDetailsVisible=" + this.isViewDetailsVisible + ", isDetailCardVisible=" + this.isDetailCardVisible + ", isPlatformFeeVisible=" + this.isPlatformFeeVisible + ", platformFeeLabel=" + this.platformFeeLabel + ", platformFeeMsg=" + this.platformFeeMsg + ", isConvenienceFeeVisible=" + this.isConvenienceFeeVisible + ", convenienceFeeLabel=" + this.convenienceFeeLabel + ", convenienceFeeMsg=" + this.convenienceFeeMsg + ", isDiscountVisible=" + this.isDiscountVisible + ", discountLabel=" + this.discountLabel + ", discountMsg=" + this.discountMsg + ", showItemWiseDiscountStrip=" + this.showItemWiseDiscountStrip + ", itemWiseDiscountText=" + this.itemWiseDiscountText + ", itemWiseDetails=" + this.itemWiseDetails + ", itemWiseEffectivePrice=" + this.itemWiseEffectivePrice + ", appliedOffers=" + this.appliedOffers + ", isVoucherPayment=" + this.isVoucherPayment + ")";
    }

    public ChargesAndOfferUiState(boolean z10, String loaderMsg, boolean z11, String cashbackMsg, int i10, boolean z12, boolean z13, String multiItemStripText, boolean z14, boolean z15, boolean z16, String platformFeeLabel, String platformFeeMsg, boolean z17, String convenienceFeeLabel, String convenienceFeeMsg, boolean z18, String discountLabel, String discountMsg, boolean z19, String itemWiseDiscountText, List<EmiItemWiseDetailsModel> itemWiseDetails, String itemWiseEffectivePrice, List<AppliedOfferDisplayItem> appliedOffers, boolean z20) {
        Intrinsics.checkNotNullParameter(loaderMsg, "loaderMsg");
        Intrinsics.checkNotNullParameter(cashbackMsg, "cashbackMsg");
        Intrinsics.checkNotNullParameter(multiItemStripText, "multiItemStripText");
        Intrinsics.checkNotNullParameter(platformFeeLabel, "platformFeeLabel");
        Intrinsics.checkNotNullParameter(platformFeeMsg, "platformFeeMsg");
        Intrinsics.checkNotNullParameter(convenienceFeeLabel, "convenienceFeeLabel");
        Intrinsics.checkNotNullParameter(convenienceFeeMsg, "convenienceFeeMsg");
        Intrinsics.checkNotNullParameter(discountLabel, "discountLabel");
        Intrinsics.checkNotNullParameter(discountMsg, "discountMsg");
        Intrinsics.checkNotNullParameter(itemWiseDiscountText, "itemWiseDiscountText");
        Intrinsics.checkNotNullParameter(itemWiseDetails, "itemWiseDetails");
        Intrinsics.checkNotNullParameter(itemWiseEffectivePrice, "itemWiseEffectivePrice");
        Intrinsics.checkNotNullParameter(appliedOffers, "appliedOffers");
        this.isLoaderVisible = z10;
        this.loaderMsg = loaderMsg;
        this.isCashbackVisible = z11;
        this.cashbackMsg = cashbackMsg;
        this.offerIconRes = i10;
        this.isOfferError = z12;
        this.isMultiItemStripVisible = z13;
        this.multiItemStripText = multiItemStripText;
        this.isViewDetailsVisible = z14;
        this.isDetailCardVisible = z15;
        this.isPlatformFeeVisible = z16;
        this.platformFeeLabel = platformFeeLabel;
        this.platformFeeMsg = platformFeeMsg;
        this.isConvenienceFeeVisible = z17;
        this.convenienceFeeLabel = convenienceFeeLabel;
        this.convenienceFeeMsg = convenienceFeeMsg;
        this.isDiscountVisible = z18;
        this.discountLabel = discountLabel;
        this.discountMsg = discountMsg;
        this.showItemWiseDiscountStrip = z19;
        this.itemWiseDiscountText = itemWiseDiscountText;
        this.itemWiseDetails = itemWiseDetails;
        this.itemWiseEffectivePrice = itemWiseEffectivePrice;
        this.appliedOffers = appliedOffers;
        this.isVoucherPayment = z20;
    }

    public /* synthetic */ ChargesAndOfferUiState(boolean z10, String str, boolean z11, String str2, int i10, boolean z12, boolean z13, String str3, boolean z14, boolean z15, boolean z16, String str4, String str5, boolean z17, String str6, String str7, boolean z18, String str8, String str9, boolean z19, String str10, List list, String str11, List list2, boolean z20, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? false : z12, (i11 & 64) != 0 ? false : z13, (i11 & 128) != 0 ? "" : str3, (i11 & 256) != 0 ? false : z14, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z15, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z16, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? "" : str4, (i11 & 4096) != 0 ? "" : str5, (i11 & 8192) != 0 ? false : z17, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? "" : str6, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? "" : str7, (i11 & 65536) != 0 ? false : z18, (i11 & 131072) != 0 ? "" : str8, (i11 & 262144) != 0 ? "" : str9, (i11 & 524288) != 0 ? false : z19, (i11 & 1048576) != 0 ? "" : str10, (i11 & 2097152) != 0 ? CollectionsKt.emptyList() : list, (i11 & 4194304) == 0 ? str11 : "", (i11 & 8388608) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 16777216) != 0 ? false : z20);
    }
}
