package net.one97.paytm.vipcashback.pps.viewModel;

import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.Data;
import net.one97.paytm.common.entity.vipcashback.GratificationDataModel;
import net.one97.paytm.common.entity.vipcashback.GratificationScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.referral.utility.RFQ3AA8;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.pps.injection.repo.LNd998w;
import net.one97.paytm.vipcashback.pps.viewModel.V4PostTxnCashbackViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003J9\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R(\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100RJ\u0010=\u001a*\u0012&\u0012$\u0012\u0004\u0012\u000207\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e08j\b\u0012\u0004\u0012\u00020\u000e`9\u0012\u0004\u0012\u00020\u0004060*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010,\u001a\u0004\b;\u0010.\"\u0004\b<\u00100¨\u0006>"}, d2 = {"Lnet/one97/paytm/vipcashback/pps/viewModel/V4PostTxnCashbackViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "queryParam", "", "pYrsb", "(Ljava/lang/String;)Z", "Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;", "response", "", "hk3cm", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;)V", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "pRC4y", "()Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "bbHLTg0", SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID, "source", "screenName", "Ljava/util/concurrent/ConcurrentHashMap;", "mapOfTxnWithRequestId", "wsnPLH", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;)V", "requestId", "p5ixf7A", "(Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;Ljava/lang/String;)V", "Lnet/one97/paytm/vipcashback/pps/injection/repo/LNd998w;", "njNibPNp", "Lnet/one97/paytm/vipcashback/pps/injection/repo/LNd998w;", "ueK9oLv", "()Lnet/one97/paytm/vipcashback/pps/injection/repo/LNd998w;", "setRepository", "(Lnet/one97/paytm/vipcashback/pps/injection/repo/LNd998w;)V", "repository", "vo5p9AUA", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;", "n40GqHTQ", "znIff", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCardData;)V", "primaryCardData", "Landroidx/lifecycle/AfGFIA;", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "vZ7b2", "()Landroidx/lifecycle/AfGFIA;", "set_openScratchCardV7", "(Landroidx/lifecycle/AfGFIA;)V", "_openScratchCardV7", "zYD7SXW6", "i8UtiT", "set_dummyBetterLuckCard", "_dummyBetterLuckCard", "Lkotlin/Triple;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "xINpNt2d", "vY04b", "setV6SupercashGratificaiton", "v6SupercashGratificaiton", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V4PostTxnCashbackViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LNd998w repository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ScratchCardData primaryCardData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _openScratchCardV7 = new AfGFIA();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA _dummyBetterLuckCard = new AfGFIA();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA v6SupercashGratificaiton = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final Unit mdZSo(V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel, XbU7b xbU7b) {
        String uniqueRequestId;
        String str = "";
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if ((objEszJ2B0a instanceof IJRPaytmDataModel) && (uniqueRequestId = ((IJRPaytmDataModel) objEszJ2B0a).getUniqueRequestId()) != null) {
                str = uniqueRequestId;
            }
            if (objEszJ2B0a instanceof CashBackTxnOrderStatus) {
                v4PostTxnCashbackViewModel.p5ixf7A((CashBackTxnOrderStatus) objEszJ2B0a, str);
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            XbU7b.MY3jR mY3jR = (XbU7b.MY3jR) xbU7b;
            if (mY3jR.aXYSYCVY() instanceof IJRPaytmDataModel) {
                Object objAXYSYCVY = mY3jR.aXYSYCVY();
                Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type com.paytm.network.model.IJRPaytmDataModel");
                String uniqueRequestId2 = ((IJRPaytmDataModel) objAXYSYCVY).getUniqueRequestId();
                if (uniqueRequestId2 != null) {
                    str = uniqueRequestId2;
                }
            }
            v4PostTxnCashbackViewModel.v6SupercashGratificaiton.postValue(new Triple(3, new ArrayList(), str));
        }
        return Unit.INSTANCE;
    }

    public static final Unit t6NhO2(V4PostTxnCashbackViewModel v4PostTxnCashbackViewModel, XbU7b xbU7b) {
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof CashBackTxnOrderStatus) {
                v4PostTxnCashbackViewModel.hk3cm((CashBackTxnOrderStatus) objEszJ2B0a);
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            ScratchCardData scratchCardDataPRC4y = v4PostTxnCashbackViewModel.pRC4y();
            v4PostTxnCashbackViewModel.primaryCardData = scratchCardDataPRC4y;
            v4PostTxnCashbackViewModel._dummyBetterLuckCard.postValue(scratchCardDataPRC4y);
        } else if (xbU7b instanceof XbU7b.N1vNRFSd) {
            ScratchCardData scratchCardDataPRC4y2 = v4PostTxnCashbackViewModel.pRC4y();
            v4PostTxnCashbackViewModel.primaryCardData = scratchCardDataPRC4y2;
            v4PostTxnCashbackViewModel._dummyBetterLuckCard.postValue(scratchCardDataPRC4y2);
        } else {
            ScratchCardData scratchCardDataPRC4y3 = v4PostTxnCashbackViewModel.pRC4y();
            v4PostTxnCashbackViewModel.primaryCardData = scratchCardDataPRC4y3;
            v4PostTxnCashbackViewModel._dummyBetterLuckCard.postValue(scratchCardDataPRC4y3);
        }
        return Unit.INSTANCE;
    }

    public final void bbHLTg0() {
        this._dummyBetterLuckCard = new AfGFIA();
        this._openScratchCardV7 = new AfGFIA();
    }

    /* JADX WARN: Code duplicated, block: B:177:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:179:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:189:0x0301  */
    /* JADX WARN: Code duplicated, block: B:190:0x0306  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    public final void hk3cm(CashBackTxnOrderStatus response) {
        String upperCase;
        String upperCase2;
        String headerStrip;
        String bgColorCode;
        String voucherName;
        String crossPromocodeIcon;
        Intrinsics.checkNotNullParameter(response, "response");
        Data data = response.getData();
        ArrayList<GratificationDataModel> gratificationDataModel = data != null ? data.getGratificationDataModel() : null;
        if (response.getStatus() == 1) {
            ArrayList<p411nc.SFMiYa> errors = response.getErrors();
            if ((errors != null ? errors.size() : 0) == 0) {
                if (gratificationDataModel == null || gratificationDataModel.size() <= 0) {
                    ScratchCardData scratchCardDataPRC4y = pRC4y();
                    this.primaryCardData = scratchCardDataPRC4y;
                    this._dummyBetterLuckCard.postValue(scratchCardDataPRC4y);
                    return;
                }
                ScratchCardImagesList scratchCardImagesListOFBLnx7 = CommonMethods.eszJ2B0a.oFBLnx7();
                ArrayList arrayList = new ArrayList();
                Iterator<GratificationDataModel> it2 = gratificationDataModel.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    GratificationDataModel next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    GratificationDataModel gratificationDataModel2 = next;
                    GratificationScratchCardData scratchCardData = gratificationDataModel2.getScratchCardData();
                    if (scratchCardData != null && StringsKt.equals("UNSCRATCHED", scratchCardData.getStatus(), true)) {
                        ScratchCardData scratchCardData2 = new ScratchCardData();
                        scratchCardData2.isScratchCard = true;
                        scratchCardData2.scratchCardId = scratchCardData.getId();
                        Boolean luckyDraw = scratchCardData.getLuckyDraw();
                        if (luckyDraw == null) {
                            luckyDraw = Boolean.FALSE;
                        }
                        scratchCardData2.luckyDraw = luckyDraw;
                        scratchCardData2.type = gratificationDataModel2.getType();
                        String redemptionType = gratificationDataModel2.getRedemptionType();
                        if (redemptionType != null) {
                            upperCase = redemptionType.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = null;
                        }
                        scratchCardData2.originalRedeemptionType = upperCase;
                        String redemptionType2 = gratificationDataModel2.getRedemptionType();
                        if (redemptionType2 != null) {
                            upperCase2 = redemptionType2.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        } else {
                            upperCase2 = null;
                        }
                        scratchCardData2.redemptionType = upperCase2;
                        scratchCardData2.mCashBackAmount = RFQ3AA8.eszJ2B0a(gratificationDataModel2.getBonusAmount());
                        String frontendRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                        if (frontendRedemptionType == null) {
                            frontendRedemptionType = "";
                        }
                        scratchCardData2.frontEndRedemptionType = frontendRedemptionType;
                        String loyaltyTier = gratificationDataModel2.getLoyaltyTier();
                        if (loyaltyTier == null) {
                            loyaltyTier = "";
                        }
                        scratchCardData2.loyaltyTier = loyaltyTier;
                        String redemptionIconUrl = gratificationDataModel2.getRedemptionIconUrl();
                        if (redemptionIconUrl == null) {
                            redemptionIconUrl = "";
                        }
                        scratchCardData2.mThumbnail = redemptionIconUrl;
                        String bgSkinImgUrl = scratchCardData.getBgSkinImgUrl();
                        if (bgSkinImgUrl == null) {
                            bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData2.scratchCardId, scratchCardImagesListOFBLnx7);
                        } else {
                            if (TextUtils.isEmpty(bgSkinImgUrl)) {
                                bgSkinImgUrl = null;
                            }
                            if (bgSkinImgUrl == null) {
                                bgSkinImgUrl = CommonMethods.eszJ2B0a.akPTh9t(scratchCardData2.scratchCardId, scratchCardImagesListOFBLnx7);
                            }
                        }
                        scratchCardData2.scratch_card_image = bgSkinImgUrl;
                        String str = scratchCardData2.originalRedeemptionType;
                        if (str == null) {
                            str = "";
                        }
                        Locale locale = Locale.ROOT;
                        String upperCase3 = "pgcashback".toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                        if (str.equals(upperCase3) || "PG_CASHBACK".equals(str)) {
                            scratchCardData2.redemptionType = "PG_CASHBACK";
                            scratchCardData2.originalRedeemptionType = "PG_CASHBACK";
                        } else {
                            String upperCase4 = "gvcashback".toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                            if (str.equals(upperCase4) || "GV_CASHBACK".equals(str)) {
                                scratchCardData2.redemptionType = "GV_CASHBACK";
                                scratchCardData2.originalRedeemptionType = "GV_CASHBACK";
                            } else {
                                String upperCase5 = "goldcoins".toUpperCase(locale);
                                Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                                if (str.equals(upperCase5) || "GOLDCOINS".equals(str)) {
                                    scratchCardData2.redemptionType = "GOLDCOINS";
                                    scratchCardData2.originalRedeemptionType = "GOLDCOINS";
                                    GratificationScratchCardData scratchCardData3 = gratificationDataModel2.getScratchCardData();
                                    if (scratchCardData3 == null || (headerStrip = scratchCardData3.getHeaderStrip()) == null) {
                                        headerStrip = "";
                                    }
                                    scratchCardData2.headerStrip = headerStrip;
                                    String earnedForText = gratificationDataModel2.getEarnedForText();
                                    scratchCardData2.earnedForText = earnedForText != null ? earnedForText : "";
                                } else if (StringsKt.equals("COLLECTIBLE", str, true)) {
                                    String logo = gratificationDataModel2.getLogo();
                                    if (logo == null) {
                                        logo = "";
                                    }
                                    scratchCardData2.logo = logo;
                                    String groupId = gratificationDataModel2.getGroupId();
                                    if (groupId == null) {
                                        groupId = "";
                                    }
                                    scratchCardData2.groupId = groupId;
                                    String winningText = gratificationDataModel2.getWinningText();
                                    if (winningText == null) {
                                        winningText = "";
                                    }
                                    scratchCardData2.winningText2 = winningText;
                                    String winningSubText = gratificationDataModel2.getWinningSubText();
                                    if (winningSubText == null) {
                                        winningSubText = "";
                                    }
                                    scratchCardData2.winningSubText = winningSubText;
                                    String deeplink = gratificationDataModel2.getDeeplink();
                                    if (deeplink == null) {
                                        deeplink = "";
                                    }
                                    scratchCardData2.redemptionCTADeeplink = deeplink;
                                    scratchCardData2.redemptionCTA = gratificationDataModel2.getCtaText();
                                    String redemptionIconUrl2 = gratificationDataModel2.getRedemptionIconUrl();
                                    if (redemptionIconUrl2 == null) {
                                        redemptionIconUrl2 = "";
                                    }
                                    scratchCardData2.redemptionIconUrl2 = redemptionIconUrl2;
                                    String descriptiveImageUrl = gratificationDataModel2.getDescriptiveImageUrl();
                                    scratchCardData2.descriptiveImageUrl2 = descriptiveImageUrl != null ? descriptiveImageUrl : "";
                                } else {
                                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                    if (mY3jR.zDWsfFRp().equals(str)) {
                                        bgColorCode = gratificationDataModel2.getBgColorCode();
                                        if (bgColorCode == null) {
                                            bgColorCode = "";
                                        }
                                        scratchCardData2.bg_color_code = bgColorCode;
                                        voucherName = gratificationDataModel2.getVoucherName();
                                        if (voucherName == null) {
                                            voucherName = "";
                                        }
                                        scratchCardData2.dealValue = voucherName;
                                        scratchCardData2.dealBrand = gratificationDataModel2.getCrossPromoText();
                                        String offerId = gratificationDataModel2.getOfferId();
                                        scratchCardData2.campaignId = offerId != null ? offerId : "";
                                        scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBackgroundImage();
                                        if (gratificationDataModel2.getCrossPromocodeIcon() == null) {
                                            crossPromocodeIcon = gratificationDataModel2.getRedemptionIconUrl();
                                        } else {
                                            crossPromocodeIcon = gratificationDataModel2.getCrossPromocodeIcon();
                                        }
                                        scratchCardData2.mThumbnail = crossPromocodeIcon;
                                        scratchCardData2.redemptionType = mY3jR.zDWsfFRp();
                                        scratchCardData2.originalRedeemptionType = mY3jR.zDWsfFRp();
                                    } else {
                                        String upperCase6 = "crosspromo".toUpperCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
                                        if (str.equals(upperCase6)) {
                                            bgColorCode = gratificationDataModel2.getBgColorCode();
                                            if (bgColorCode == null) {
                                                bgColorCode = "";
                                            }
                                            scratchCardData2.bg_color_code = bgColorCode;
                                            voucherName = gratificationDataModel2.getVoucherName();
                                            if (voucherName == null) {
                                                voucherName = "";
                                            }
                                            scratchCardData2.dealValue = voucherName;
                                            scratchCardData2.dealBrand = gratificationDataModel2.getCrossPromoText();
                                            String offerId2 = gratificationDataModel2.getOfferId();
                                            scratchCardData2.campaignId = offerId2 != null ? offerId2 : "";
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBackgroundImage();
                                            if (gratificationDataModel2.getCrossPromocodeIcon() == null) {
                                                crossPromocodeIcon = gratificationDataModel2.getRedemptionIconUrl();
                                            } else {
                                                crossPromocodeIcon = gratificationDataModel2.getCrossPromocodeIcon();
                                            }
                                            scratchCardData2.mThumbnail = crossPromocodeIcon;
                                            scratchCardData2.redemptionType = mY3jR.zDWsfFRp();
                                            scratchCardData2.originalRedeemptionType = mY3jR.zDWsfFRp();
                                        } else if ("MGV".equals(str)) {
                                            String redemptionText = gratificationDataModel2.getRedemptionText();
                                            if (redemptionText == null) {
                                                redemptionText = "";
                                            }
                                            scratchCardData2.dealValue = redemptionText;
                                            String frontendRedemptionType2 = gratificationDataModel2.getFrontendRedemptionType();
                                            if (frontendRedemptionType2 == null) {
                                                frontendRedemptionType2 = "";
                                            }
                                            scratchCardData2.dealBrand = frontendRedemptionType2;
                                            scratchCardData2.dealId = gratificationDataModel2.getProductId();
                                            scratchCardData2.clientId = gratificationDataModel2.getClientId();
                                            scratchCardData2.clientReferenceId = gratificationDataModel2.getClientReferenceId();
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBgImageUrl();
                                            String redemptionIconUrl3 = gratificationDataModel2.getRedemptionIconUrl();
                                            scratchCardData2.mThumbnail = redemptionIconUrl3 != null ? redemptionIconUrl3 : "";
                                        } else if ("SUPERCASH_GAME".equals(str)) {
                                            String sgOfferTitle = gratificationDataModel2.getSgOfferTitle();
                                            if (sgOfferTitle == null) {
                                                sgOfferTitle = "";
                                            }
                                            scratchCardData2.dealValue = sgOfferTitle;
                                            String frontendRedemptionType3 = gratificationDataModel2.getFrontendRedemptionType();
                                            if (frontendRedemptionType3 == null) {
                                                frontendRedemptionType3 = "";
                                            }
                                            scratchCardData2.dealBrand = frontendRedemptionType3;
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getSgBackgroundImageUrl();
                                            String redemptionIconUrl4 = gratificationDataModel2.getRedemptionIconUrl();
                                            scratchCardData2.mThumbnail = redemptionIconUrl4 != null ? redemptionIconUrl4 : "";
                                            scratchCardData2.redemptionCTA = gratificationDataModel2.getSgCTAText();
                                            scratchCardData2.redemptionCTADeeplink = gratificationDataModel2.getSgCTADeeplink();
                                        } else if (mY3jR.ivfTYNl().equals(str)) {
                                            String dealValue = gratificationDataModel2.getDealValue();
                                            if (dealValue == null) {
                                                dealValue = "";
                                            }
                                            scratchCardData2.dealValue = dealValue;
                                            String dealBrand = gratificationDataModel2.getDealBrand();
                                            if (dealBrand == null) {
                                                dealBrand = "";
                                            }
                                            scratchCardData2.dealBrand = dealBrand;
                                            scratchCardData2.dealId = gratificationDataModel2.getDealId();
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBgImageUrl();
                                            String clientId = gratificationDataModel2.getClientId();
                                            if (clientId == null) {
                                                clientId = "";
                                            }
                                            scratchCardData2.clientId = clientId;
                                            String clientReferenceId = gratificationDataModel2.getClientReferenceId();
                                            if (clientReferenceId == null) {
                                                clientReferenceId = "";
                                            }
                                            scratchCardData2.clientReferenceId = clientReferenceId;
                                            String validityText = gratificationDataModel2.getValidityText();
                                            if (validityText == null) {
                                                validityText = "";
                                            }
                                            scratchCardData2.validUpto = validityText;
                                            String referenceId = gratificationDataModel2.getReferenceId();
                                            if (referenceId == null) {
                                                referenceId = "";
                                            }
                                            scratchCardData2.gratification_id = referenceId;
                                            scratchCardData2.addToMyVoucher = false;
                                            String brandDesc = gratificationDataModel2.getBrandDesc();
                                            if (brandDesc == null) {
                                                brandDesc = "";
                                            }
                                            scratchCardData2.voucher_brand_description = brandDesc;
                                            String brandDescImg = gratificationDataModel2.getBrandDescImg();
                                            if (brandDescImg == null) {
                                                brandDescImg = "";
                                            }
                                            scratchCardData2.voucher_brand_description_img_url = brandDescImg;
                                            String wbMinOrderAmount = gratificationDataModel2.getWbMinOrderAmount();
                                            if (wbMinOrderAmount == null) {
                                                wbMinOrderAmount = "";
                                            }
                                            scratchCardData2.why_buy_redemption_min_order_amount = wbMinOrderAmount;
                                            String wbMinOrderAmountImg = gratificationDataModel2.getWbMinOrderAmountImg();
                                            if (wbMinOrderAmountImg == null) {
                                                wbMinOrderAmountImg = "";
                                            }
                                            scratchCardData2.why_buy_redemption_min_order_amount_img_url = wbMinOrderAmountImg;
                                            String wbSaleAcceptance = gratificationDataModel2.getWbSaleAcceptance();
                                            if (wbSaleAcceptance == null) {
                                                wbSaleAcceptance = "";
                                            }
                                            scratchCardData2.why_buy_sale_acceptance = wbSaleAcceptance;
                                            String wbSaleAcceptanceImg = gratificationDataModel2.getWbSaleAcceptanceImg();
                                            if (wbSaleAcceptanceImg == null) {
                                                wbSaleAcceptanceImg = "";
                                            }
                                            scratchCardData2.why_buy_sale_acceptance_img_url = wbSaleAcceptanceImg;
                                            String wbApplicability = gratificationDataModel2.getWbApplicability();
                                            if (wbApplicability == null) {
                                                wbApplicability = "";
                                            }
                                            scratchCardData2.why_buy_applicability = wbApplicability;
                                            String wbApplicabilityImg = gratificationDataModel2.getWbApplicabilityImg();
                                            if (wbApplicabilityImg == null) {
                                                wbApplicabilityImg = "";
                                            }
                                            scratchCardData2.why_buy_applicability_img_url = wbApplicabilityImg;
                                            String wbUsageCondition = gratificationDataModel2.getWbUsageCondition();
                                            if (wbUsageCondition == null) {
                                                wbUsageCondition = "";
                                            }
                                            scratchCardData2.why_buy_usagecondition = wbUsageCondition;
                                            String wbUsageConditionImg = gratificationDataModel2.getWbUsageConditionImg();
                                            scratchCardData2.why_buy_usagecondition_img_url = wbUsageConditionImg != null ? wbUsageConditionImg : "";
                                            scratchCardData2.bg_color_code = gratificationDataModel2.getBgColorCode();
                                        }
                                    }
                                }
                            }
                        }
                        if (!scratchCardData2.luckyDraw.booleanValue() && CommonMethods.eszJ2B0a.zgyCN88q(scratchCardData2)) {
                            arrayList.add(scratchCardData2);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    ScratchCardData scratchCardData4 = (ScratchCardData) arrayList.get(0);
                    this.primaryCardData = scratchCardData4;
                    this._openScratchCardV7.postValue(scratchCardData4);
                    return;
                } else {
                    ScratchCardData scratchCardDataPRC4y2 = pRC4y();
                    this.primaryCardData = scratchCardDataPRC4y2;
                    this._dummyBetterLuckCard.postValue(scratchCardDataPRC4y2);
                    return;
                }
            }
        }
        ScratchCardData scratchCardDataPRC4y3 = pRC4y();
        this.primaryCardData = scratchCardDataPRC4y3;
        this._dummyBetterLuckCard.postValue(scratchCardDataPRC4y3);
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final AfGFIA get_dummyBetterLuckCard() {
        return this._dummyBetterLuckCard;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final ScratchCardData getPrimaryCardData() {
        return this.primaryCardData;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:185:0x0300  */
    /* JADX WARN: Code duplicated, block: B:188:0x030f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0314  */
    public final void p5ixf7A(CashBackTxnOrderStatus response, String requestId) {
        String upperCase;
        String upperCase2;
        Boolean showExpiryTimer;
        String bgColorCode;
        String voucherName;
        String crossPromocodeIcon;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Data data = response.getData();
        ArrayList<GratificationDataModel> gratificationDataModel = data != null ? data.getGratificationDataModel() : null;
        if (response.getStatus() == 1) {
            ArrayList<p411nc.SFMiYa> errors = response.getErrors();
            if ((errors != null ? errors.size() : 0) == 0) {
                if (gratificationDataModel == null || gratificationDataModel.size() <= 0) {
                    this.v6SupercashGratificaiton.postValue(new Triple(2, new ArrayList(), requestId));
                    return;
                }
                ScratchCardImagesList scratchCardImagesListOFBLnx7 = CommonMethods.eszJ2B0a.oFBLnx7();
                ArrayList arrayList = new ArrayList();
                Iterator<GratificationDataModel> it2 = gratificationDataModel.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    GratificationDataModel next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    GratificationDataModel gratificationDataModel2 = next;
                    GratificationScratchCardData scratchCardData = gratificationDataModel2.getScratchCardData();
                    if (scratchCardData != null) {
                        ScratchCardData scratchCardData2 = new ScratchCardData();
                        scratchCardData2.isScratchCard = true;
                        scratchCardData2.scratchCardId = scratchCardData.getId();
                        Boolean luckyDraw = scratchCardData.getLuckyDraw();
                        if (luckyDraw == null) {
                            luckyDraw = Boolean.FALSE;
                        }
                        scratchCardData2.luckyDraw = luckyDraw;
                        scratchCardData2.type = gratificationDataModel2.getType();
                        String redemptionType = gratificationDataModel2.getRedemptionType();
                        if (redemptionType != null) {
                            upperCase = redemptionType.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = null;
                        }
                        scratchCardData2.originalRedeemptionType = upperCase;
                        String redemptionType2 = gratificationDataModel2.getRedemptionType();
                        if (redemptionType2 != null) {
                            upperCase2 = redemptionType2.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        } else {
                            upperCase2 = null;
                        }
                        scratchCardData2.redemptionType = upperCase2;
                        scratchCardData2.mCashBackAmount = RFQ3AA8.eszJ2B0a(gratificationDataModel2.getBonusAmount());
                        String frontendRedemptionType = gratificationDataModel2.getFrontendRedemptionType();
                        if (frontendRedemptionType == null) {
                            frontendRedemptionType = "";
                        }
                        scratchCardData2.frontEndRedemptionType = frontendRedemptionType;
                        String loyaltyTier = gratificationDataModel2.getLoyaltyTier();
                        if (loyaltyTier == null) {
                            loyaltyTier = "";
                        }
                        scratchCardData2.loyaltyTier = loyaltyTier;
                        String redemptionIconUrl = gratificationDataModel2.getRedemptionIconUrl();
                        if (redemptionIconUrl == null) {
                            redemptionIconUrl = "";
                        }
                        scratchCardData2.mThumbnail = redemptionIconUrl;
                        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                        scratchCardData2.scratch_card_image = companion.akPTh9t(scratchCardData2.scratchCardId, scratchCardImagesListOFBLnx7);
                        String groupId = gratificationDataModel2.getGroupId();
                        if (groupId == null) {
                            groupId = null;
                        }
                        scratchCardData2.groupId = groupId;
                        scratchCardData2.showExpiryTimer = (scratchCardData2.luckyDraw.booleanValue() || (showExpiryTimer = scratchCardData.getShowExpiryTimer()) == null) ? false : showExpiryTimer.booleanValue();
                        String str = scratchCardData2.originalRedeemptionType;
                        if (str == null) {
                            str = "";
                        }
                        Locale locale = Locale.ROOT;
                        String upperCase3 = "pgcashback".toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                        if (str.equals(upperCase3) || "PG_CASHBACK".equals(str)) {
                            scratchCardData2.redemptionType = "PG_CASHBACK";
                            scratchCardData2.originalRedeemptionType = "PG_CASHBACK";
                        } else {
                            String upperCase4 = "gvcashback".toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                            if (str.equals(upperCase4) || "GV_CASHBACK".equals(str)) {
                                scratchCardData2.redemptionType = "GV_CASHBACK";
                                scratchCardData2.originalRedeemptionType = "GV_CASHBACK";
                            } else {
                                String upperCase5 = "goldcoins".toUpperCase(locale);
                                Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                                if (str.equals(upperCase5) || "GOLDCOINS".equals(str)) {
                                    scratchCardData2.redemptionType = "GOLDCOINS";
                                    scratchCardData2.originalRedeemptionType = "GOLDCOINS";
                                } else if (StringsKt.equals("COLLECTIBLE", str, true)) {
                                    String logo = gratificationDataModel2.getLogo();
                                    if (logo == null) {
                                        logo = "";
                                    }
                                    scratchCardData2.logo = logo;
                                    String groupId2 = gratificationDataModel2.getGroupId();
                                    if (groupId2 == null) {
                                        groupId2 = "";
                                    }
                                    scratchCardData2.groupId = groupId2;
                                    String winningText = gratificationDataModel2.getWinningText();
                                    if (winningText == null) {
                                        winningText = "";
                                    }
                                    scratchCardData2.winningText2 = winningText;
                                    String winningSubText = gratificationDataModel2.getWinningSubText();
                                    if (winningSubText == null) {
                                        winningSubText = "";
                                    }
                                    scratchCardData2.winningSubText = winningSubText;
                                    String deeplink = gratificationDataModel2.getDeeplink();
                                    if (deeplink == null) {
                                        deeplink = "";
                                    }
                                    scratchCardData2.redemptionCTADeeplink = deeplink;
                                    scratchCardData2.redemptionCTA = gratificationDataModel2.getCtaText();
                                    String redemptionIconUrl2 = gratificationDataModel2.getRedemptionIconUrl();
                                    if (redemptionIconUrl2 == null) {
                                        redemptionIconUrl2 = "";
                                    }
                                    scratchCardData2.redemptionIconUrl2 = redemptionIconUrl2;
                                    String descriptiveImageUrl = gratificationDataModel2.getDescriptiveImageUrl();
                                    scratchCardData2.descriptiveImageUrl2 = descriptiveImageUrl != null ? descriptiveImageUrl : "";
                                } else {
                                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                    if (mY3jR.zDWsfFRp().equals(str)) {
                                        bgColorCode = gratificationDataModel2.getBgColorCode();
                                        if (bgColorCode == null) {
                                            bgColorCode = "";
                                        }
                                        scratchCardData2.bg_color_code = bgColorCode;
                                        voucherName = gratificationDataModel2.getVoucherName();
                                        if (voucherName == null) {
                                            voucherName = "";
                                        }
                                        scratchCardData2.dealValue = voucherName;
                                        scratchCardData2.dealBrand = gratificationDataModel2.getCrossPromoText();
                                        String offerId = gratificationDataModel2.getOfferId();
                                        scratchCardData2.campaignId = offerId != null ? offerId : "";
                                        scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBackgroundImage();
                                        if (gratificationDataModel2.getCrossPromocodeIcon() == null) {
                                            crossPromocodeIcon = gratificationDataModel2.getRedemptionIconUrl();
                                        } else {
                                            crossPromocodeIcon = gratificationDataModel2.getCrossPromocodeIcon();
                                        }
                                        scratchCardData2.mThumbnail = crossPromocodeIcon;
                                        scratchCardData2.redemptionType = mY3jR.zDWsfFRp();
                                        scratchCardData2.originalRedeemptionType = mY3jR.zDWsfFRp();
                                    } else {
                                        String upperCase6 = "crosspromo".toUpperCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
                                        if (str.equals(upperCase6)) {
                                            bgColorCode = gratificationDataModel2.getBgColorCode();
                                            if (bgColorCode == null) {
                                                bgColorCode = "";
                                            }
                                            scratchCardData2.bg_color_code = bgColorCode;
                                            voucherName = gratificationDataModel2.getVoucherName();
                                            if (voucherName == null) {
                                                voucherName = "";
                                            }
                                            scratchCardData2.dealValue = voucherName;
                                            scratchCardData2.dealBrand = gratificationDataModel2.getCrossPromoText();
                                            String offerId2 = gratificationDataModel2.getOfferId();
                                            scratchCardData2.campaignId = offerId2 != null ? offerId2 : "";
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBackgroundImage();
                                            if (gratificationDataModel2.getCrossPromocodeIcon() == null) {
                                                crossPromocodeIcon = gratificationDataModel2.getRedemptionIconUrl();
                                            } else {
                                                crossPromocodeIcon = gratificationDataModel2.getCrossPromocodeIcon();
                                            }
                                            scratchCardData2.mThumbnail = crossPromocodeIcon;
                                            scratchCardData2.redemptionType = mY3jR.zDWsfFRp();
                                            scratchCardData2.originalRedeemptionType = mY3jR.zDWsfFRp();
                                        } else if ("MGV".equals(str)) {
                                            String redemptionText = gratificationDataModel2.getRedemptionText();
                                            if (redemptionText == null) {
                                                redemptionText = "";
                                            }
                                            scratchCardData2.dealValue = redemptionText;
                                            String frontendRedemptionType2 = gratificationDataModel2.getFrontendRedemptionType();
                                            if (frontendRedemptionType2 == null) {
                                                frontendRedemptionType2 = "";
                                            }
                                            scratchCardData2.dealBrand = frontendRedemptionType2;
                                            scratchCardData2.dealId = gratificationDataModel2.getProductId();
                                            scratchCardData2.clientId = gratificationDataModel2.getClientId();
                                            scratchCardData2.clientReferenceId = gratificationDataModel2.getClientReferenceId();
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBgImageUrl();
                                            String redemptionIconUrl3 = gratificationDataModel2.getRedemptionIconUrl();
                                            scratchCardData2.mThumbnail = redemptionIconUrl3 != null ? redemptionIconUrl3 : "";
                                        } else if ("SUPERCASH_GAME".equals(str)) {
                                            String sgOfferTitle = gratificationDataModel2.getSgOfferTitle();
                                            if (sgOfferTitle == null) {
                                                sgOfferTitle = "";
                                            }
                                            scratchCardData2.dealValue = sgOfferTitle;
                                            String frontendRedemptionType3 = gratificationDataModel2.getFrontendRedemptionType();
                                            if (frontendRedemptionType3 == null) {
                                                frontendRedemptionType3 = "";
                                            }
                                            scratchCardData2.dealBrand = frontendRedemptionType3;
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getSgBackgroundImageUrl();
                                            String redemptionIconUrl4 = gratificationDataModel2.getRedemptionIconUrl();
                                            scratchCardData2.mThumbnail = redemptionIconUrl4 != null ? redemptionIconUrl4 : "";
                                            scratchCardData2.redemptionCTA = gratificationDataModel2.getSgCTAText();
                                            scratchCardData2.redemptionCTADeeplink = gratificationDataModel2.getSgCTADeeplink();
                                        } else if (mY3jR.ivfTYNl().equals(str)) {
                                            String dealValue = gratificationDataModel2.getDealValue();
                                            if (dealValue == null) {
                                                dealValue = "";
                                            }
                                            scratchCardData2.dealValue = dealValue;
                                            String dealBrand = gratificationDataModel2.getDealBrand();
                                            if (dealBrand == null) {
                                                dealBrand = "";
                                            }
                                            scratchCardData2.dealBrand = dealBrand;
                                            scratchCardData2.dealId = gratificationDataModel2.getDealId();
                                            scratchCardData2.dealsBgImageUrl = gratificationDataModel2.getBgImageUrl();
                                            String clientId = gratificationDataModel2.getClientId();
                                            if (clientId == null) {
                                                clientId = "";
                                            }
                                            scratchCardData2.clientId = clientId;
                                            String clientReferenceId = gratificationDataModel2.getClientReferenceId();
                                            if (clientReferenceId == null) {
                                                clientReferenceId = "";
                                            }
                                            scratchCardData2.clientReferenceId = clientReferenceId;
                                            String validityText = gratificationDataModel2.getValidityText();
                                            if (validityText == null) {
                                                validityText = "";
                                            }
                                            scratchCardData2.validUpto = validityText;
                                            String referenceId = gratificationDataModel2.getReferenceId();
                                            if (referenceId == null) {
                                                referenceId = "";
                                            }
                                            scratchCardData2.gratification_id = referenceId;
                                            scratchCardData2.addToMyVoucher = false;
                                            String brandDesc = gratificationDataModel2.getBrandDesc();
                                            if (brandDesc == null) {
                                                brandDesc = "";
                                            }
                                            scratchCardData2.voucher_brand_description = brandDesc;
                                            String brandDescImg = gratificationDataModel2.getBrandDescImg();
                                            if (brandDescImg == null) {
                                                brandDescImg = "";
                                            }
                                            scratchCardData2.voucher_brand_description_img_url = brandDescImg;
                                            String wbMinOrderAmount = gratificationDataModel2.getWbMinOrderAmount();
                                            if (wbMinOrderAmount == null) {
                                                wbMinOrderAmount = "";
                                            }
                                            scratchCardData2.why_buy_redemption_min_order_amount = wbMinOrderAmount;
                                            String wbMinOrderAmountImg = gratificationDataModel2.getWbMinOrderAmountImg();
                                            if (wbMinOrderAmountImg == null) {
                                                wbMinOrderAmountImg = "";
                                            }
                                            scratchCardData2.why_buy_redemption_min_order_amount_img_url = wbMinOrderAmountImg;
                                            String wbSaleAcceptance = gratificationDataModel2.getWbSaleAcceptance();
                                            if (wbSaleAcceptance == null) {
                                                wbSaleAcceptance = "";
                                            }
                                            scratchCardData2.why_buy_sale_acceptance = wbSaleAcceptance;
                                            String wbSaleAcceptanceImg = gratificationDataModel2.getWbSaleAcceptanceImg();
                                            if (wbSaleAcceptanceImg == null) {
                                                wbSaleAcceptanceImg = "";
                                            }
                                            scratchCardData2.why_buy_sale_acceptance_img_url = wbSaleAcceptanceImg;
                                            String wbApplicability = gratificationDataModel2.getWbApplicability();
                                            if (wbApplicability == null) {
                                                wbApplicability = "";
                                            }
                                            scratchCardData2.why_buy_applicability = wbApplicability;
                                            String wbApplicabilityImg = gratificationDataModel2.getWbApplicabilityImg();
                                            if (wbApplicabilityImg == null) {
                                                wbApplicabilityImg = "";
                                            }
                                            scratchCardData2.why_buy_applicability_img_url = wbApplicabilityImg;
                                            String wbUsageCondition = gratificationDataModel2.getWbUsageCondition();
                                            if (wbUsageCondition == null) {
                                                wbUsageCondition = "";
                                            }
                                            scratchCardData2.why_buy_usagecondition = wbUsageCondition;
                                            String wbUsageConditionImg = gratificationDataModel2.getWbUsageConditionImg();
                                            scratchCardData2.why_buy_usagecondition_img_url = wbUsageConditionImg != null ? wbUsageConditionImg : "";
                                            scratchCardData2.bg_color_code = gratificationDataModel2.getBgColorCode();
                                        }
                                    }
                                }
                            }
                        }
                        if (!scratchCardData2.luckyDraw.booleanValue() && companion.zgyCN88q(scratchCardData2)) {
                            arrayList.add(scratchCardData2);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    this.v6SupercashGratificaiton.postValue(new Triple(1, arrayList, requestId));
                    return;
                } else {
                    this.v6SupercashGratificaiton.postValue(new Triple(2, new ArrayList(), requestId));
                    return;
                }
            }
        }
        this.v6SupercashGratificaiton.postValue(new Triple(3, new ArrayList(), requestId));
    }

    public final ScratchCardData pRC4y() {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        ScratchCardImagesList scratchCardImagesListOFBLnx7 = companion.oFBLnx7();
        ScratchCardData scratchCardData = new ScratchCardData();
        Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
        scratchCardData.originalRedeemptionType = mY3jR.eszJ2B0a();
        scratchCardData.redemptionType = mY3jR.eszJ2B0a();
        scratchCardData.isBetterLuck = true;
        String strValueOf = String.valueOf(Random.INSTANCE.nextInt(100, 1000));
        scratchCardData.scratchCardId = strValueOf;
        scratchCardData.isCardScratched = false;
        scratchCardData.isScratchCard = true;
        scratchCardData.type = "SUPERCASH";
        scratchCardData.scratch_card_image = companion.akPTh9t(strValueOf, scratchCardImagesListOFBLnx7);
        return scratchCardData;
    }

    public final boolean pYrsb(String queryParam) {
        if (!TextUtils.isEmpty(queryParam)) {
            ueK9oLv().eszJ2B0a(queryParam).observeForever(new MY3jR(new Function1() { // from class: dq.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V4PostTxnCashbackViewModel.t6NhO2(this.njNibPNp, (XbU7b) obj);
                }
            }));
            return true;
        }
        ScratchCardData scratchCardDataPRC4y = pRC4y();
        this.primaryCardData = scratchCardDataPRC4y;
        this._dummyBetterLuckCard.postValue(scratchCardDataPRC4y);
        return false;
    }

    public final LNd998w ueK9oLv() {
        LNd998w lNd998w = this.repository;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final AfGFIA getV6SupercashGratificaiton() {
        return this.v6SupercashGratificaiton;
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final AfGFIA get_openScratchCardV7() {
        return this._openScratchCardV7;
    }

    public final void wsnPLH(String txn_id, String source, String screenName, ConcurrentHashMap mapOfTxnWithRequestId) {
        Intrinsics.checkNotNullParameter(txn_id, "txn_id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(mapOfTxnWithRequestId, "mapOfTxnWithRequestId");
        ueK9oLv().aXYSYCVY(txn_id, source, screenName, mapOfTxnWithRequestId).observeForever(new MY3jR(new Function1() { // from class: dq.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V4PostTxnCashbackViewModel.mdZSo(this.njNibPNp, (XbU7b) obj);
            }
        }));
    }

    public final void znIff(ScratchCardData scratchCardData) {
        this.primaryCardData = scratchCardData;
    }
}
