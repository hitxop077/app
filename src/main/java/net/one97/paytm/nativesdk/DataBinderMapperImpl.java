package net.one97.paytm.nativesdk;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.databinding.ActivityBankOfferTransactionBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityChangeBaseUrlBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityLinkPostTxnBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityNativePaymentBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityNativeWebViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityPayLayoutNewBindingImpl;
import net.one97.paytm.nativesdk.databinding.ActivityPromosearchBindingImpl;
import net.one97.paytm.nativesdk.databinding.AoaWalletLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankCardViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankEMandateAuthItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankEMandateAuthUsingViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankEMandateBankItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankEMandateNewAcBindingImpl;
import net.one97.paytm.nativesdk.databinding.BankMandateInstrumentSheetViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.BioAuthBottomSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.BsH5UserDetailBindingImpl;
import net.one97.paytm.nativesdk.databinding.BsSubscriptionDetailsBindingImpl;
import net.one97.paytm.nativesdk.databinding.ButtonPayContainerBindingImpl;
import net.one97.paytm.nativesdk.databinding.CancelPaymentRetentionBindingImpl;
import net.one97.paytm.nativesdk.databinding.ChargesAndOfferBottomViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.ChargesInfoDetailViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.CoftConsentPopUpSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.CoftConsentViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.CvvHelpLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.CvvLessKnowMoreLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.CvvLessPaymentInfoLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.DebitCreditCardLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.DeleteDisableOptionBsDialogBindingImpl;
import net.one97.paytm.nativesdk.databinding.DesignCustomBottomSheetDialogBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogAddSavedCardBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogBackPressBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogDebitcardTransactionBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogDeleteSavedCardBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogLytErrorInstrumentBindingImpl;
import net.one97.paytm.nativesdk.databinding.DialogPaymentWebProgressNativeBindingImpl;
import net.one97.paytm.nativesdk.databinding.DisclaimerMessageViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiDetailContainerBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiDetailViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiDetailsLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiInstrumentSheetViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.EmiOrderDetailRowBindingImpl;
import net.one97.paytm.nativesdk.databinding.EnterAmountViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.ErrorBankScreenPopupBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentAddMoneyFeesBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentBankFlowEmiSavedCardListBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentBankMandateSubDetailsBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentBankOffersWithApplyCtaBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentDcEmiKnowMoreBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentEmiBankListBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentEmiItemWiseSubventionDetailsBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentEmiTenureListAsSelectionBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentEmiViewNbfcBankListBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentInstrumentsBottomsheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentLinkBasedPaymentWarningBottomSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentMobileNumberInputBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentNewCardPaymentBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentPGOverlayBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentPayLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentPromoPayoptionsBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentTransactionErrorBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentTransactionLoaderBindingImpl;
import net.one97.paytm.nativesdk.databinding.FragmentTransactionProcessingBottomSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.GridBottomsheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.GridPaymentOptionViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.GridPaymentOptionsItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.InfoBottomSheetDialogBindingImpl;
import net.one97.paytm.nativesdk.databinding.InstrumentGiftVoucherBindingImpl;
import net.one97.paytm.nativesdk.databinding.InstrumentShimmerItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemBankOffer2BindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemBankOfferBindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemEmiItemWiseListBindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemEmiTenureDetailsBindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemSavedCardInEmiBindingImpl;
import net.one97.paytm.nativesdk.databinding.ItemUpiAppBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutAddNewCardBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferCardItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferCorousalBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferUpiWalletBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutBankOfferWalletBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutEmiDetailsBottomsheetParentBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutEmiPlanInfoBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutEmiProceedButtonBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutEmiSavedCardList2BindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutEmiTenureListViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutErrorMsgBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutHybridPaymentTextViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutLoanBreakupViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutOrFeeAndOfferBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutOrSavedVpaBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutPostpaidTermsBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutResultNotFoundBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutRvSavedCardBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutSubscriptionPaymentStatusBindingImpl;
import net.one97.paytm.nativesdk.databinding.LayoutUpiBalanceBindingImpl;
import net.one97.paytm.nativesdk.databinding.LineXmlBindingImpl;
import net.one97.paytm.nativesdk.databinding.LineXmlSavedInstrumentBindingImpl;
import net.one97.paytm.nativesdk.databinding.LytPaymentStatusSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.MerchantLimitExhaustDialogBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentCashierSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentLoadingSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentsToolbarBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeNetBankingLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeRetryLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeSdkNetbankingBankListBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativeThirdPartyWalletLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativesdkPaymentsBankInfoBindingImpl;
import net.one97.paytm.nativesdk.databinding.NativesdkVpaChipItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.NewCardBankOffersBindingImpl;
import net.one97.paytm.nativesdk.databinding.OfferDetailSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.OneClickBottomSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.OrderSummaryBindingImpl;
import net.one97.paytm.nativesdk.databinding.PaytmBankInfoBankofferBindingImpl;
import net.one97.paytm.nativesdk.databinding.PaytmIntentLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.PgCategoryInstrumentViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.PgCustomPopUpMenuBindingImpl;
import net.one97.paytm.nativesdk.databinding.PgProceedButtonViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.PostpaidVisibilityLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.PromoDialogNetworkErrorBindingImpl;
import net.one97.paytm.nativesdk.databinding.PromoNbOnlyBottomsheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.PromoNbRetryViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.PromoOfferDetailSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.RenewMessageViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.SaveCardLayout2BindingImpl;
import net.one97.paytm.nativesdk.databinding.SavedCardBankOfferBindingImpl;
import net.one97.paytm.nativesdk.databinding.SavedMandateLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.SavedcardDeleteAfterFeedbackLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.SavedcardDeleteFeedbackLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.SavedcardDeleteRvItemListBindingImpl;
import net.one97.paytm.nativesdk.databinding.SingleEmiDetailsBindingImpl;
import net.one97.paytm.nativesdk.databinding.SingleTvItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.SingleVpaLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.TopBankLayoutItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiAddNPayConsentLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiCollectLayoutNewBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiDetailBottomsheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiEncouragementStripBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiIntentBankListBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiLimitExhaustLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiOnboardingLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiWalletLayoutBindingImpl;
import net.one97.paytm.nativesdk.databinding.UpiWarningPopUpSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhGratificationItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhNbTopBankBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoNbItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoNbTitleBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoNewUpiBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoNewcardBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoSavedCardItemBindingImpl;
import net.one97.paytm.nativesdk.databinding.VhPromoTopbanksBindingImpl;
import net.one97.paytm.nativesdk.databinding.WalletErrorSheetDialogBindingImpl;
import net.one97.paytm.nativesdk.databinding.WalletLytInstrumentInfoBindingImpl;
import net.one97.paytm.nativesdk.databinding.WltOtpBottomSheetBindingImpl;
import net.one97.paytm.nativesdk.databinding.WltOtpViewBindingImpl;
import net.one97.paytm.nativesdk.databinding.WrongMpinBottomSheetBindingImpl;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYBANKOFFERTRANSACTION = 1;
    private static final int LAYOUT_ACTIVITYCHANGEBASEURL = 2;
    private static final int LAYOUT_ACTIVITYLINKPOSTTXN = 3;
    private static final int LAYOUT_ACTIVITYNATIVEPAYMENT = 4;
    private static final int LAYOUT_ACTIVITYNATIVEWEBVIEW = 5;
    private static final int LAYOUT_ACTIVITYPAYLAYOUTNEW = 6;
    private static final int LAYOUT_ACTIVITYPROMOSEARCH = 7;
    private static final int LAYOUT_AOAWALLETLAYOUT = 8;
    private static final int LAYOUT_BANKCARDVIEW = 9;
    private static final int LAYOUT_BANKEMANDATEAUTHITEM = 10;
    private static final int LAYOUT_BANKEMANDATEAUTHUSINGVIEW = 11;
    private static final int LAYOUT_BANKEMANDATEBANKITEM = 12;
    private static final int LAYOUT_BANKEMANDATENEWAC = 13;
    private static final int LAYOUT_BANKMANDATEINSTRUMENTSHEETVIEW = 14;
    private static final int LAYOUT_BIOAUTHBOTTOMSHEET = 15;
    private static final int LAYOUT_BSH5USERDETAIL = 16;
    private static final int LAYOUT_BSSUBSCRIPTIONDETAILS = 17;
    private static final int LAYOUT_BUTTONPAYCONTAINER = 18;
    private static final int LAYOUT_CANCELPAYMENTRETENTION = 19;
    private static final int LAYOUT_CHARGESANDOFFERBOTTOMVIEW = 20;
    private static final int LAYOUT_CHARGESINFODETAILVIEW = 21;
    private static final int LAYOUT_COFTCONSENTPOPUPSHEET = 22;
    private static final int LAYOUT_COFTCONSENTVIEW = 23;
    private static final int LAYOUT_CVVHELPLAYOUT = 24;
    private static final int LAYOUT_CVVLESSKNOWMORELAYOUT = 25;
    private static final int LAYOUT_CVVLESSPAYMENTINFOLAYOUT = 26;
    private static final int LAYOUT_DEBITCREDITCARDLAYOUT = 27;
    private static final int LAYOUT_DELETEDISABLEOPTIONBSDIALOG = 28;
    private static final int LAYOUT_DESIGNCUSTOMBOTTOMSHEETDIALOG = 29;
    private static final int LAYOUT_DIALOGADDSAVEDCARD = 30;
    private static final int LAYOUT_DIALOGBACKPRESS = 31;
    private static final int LAYOUT_DIALOGDEBITCARDTRANSACTION = 32;
    private static final int LAYOUT_DIALOGDELETESAVEDCARD = 33;
    private static final int LAYOUT_DIALOGLYTERRORINSTRUMENT = 34;
    private static final int LAYOUT_DIALOGPAYMENTWEBPROGRESSNATIVE = 35;
    private static final int LAYOUT_DISCLAIMERMESSAGEVIEW = 36;
    private static final int LAYOUT_EMIDETAILCONTAINER = 37;
    private static final int LAYOUT_EMIDETAILSLAYOUT = 39;
    private static final int LAYOUT_EMIDETAILVIEW = 38;
    private static final int LAYOUT_EMIINSTRUMENTSHEETVIEW = 40;
    private static final int LAYOUT_EMILAYOUT = 41;
    private static final int LAYOUT_EMIORDERDETAILROW = 42;
    private static final int LAYOUT_ENTERAMOUNTVIEW = 43;
    private static final int LAYOUT_ERRORBANKSCREENPOPUP = 44;
    private static final int LAYOUT_FRAGMENTADDMONEYFEES = 45;
    private static final int LAYOUT_FRAGMENTBANKFLOWEMISAVEDCARDLIST = 46;
    private static final int LAYOUT_FRAGMENTBANKMANDATESUBDETAILS = 47;
    private static final int LAYOUT_FRAGMENTBANKOFFERSWITHAPPLYCTA = 48;
    private static final int LAYOUT_FRAGMENTDCEMIKNOWMORE = 49;
    private static final int LAYOUT_FRAGMENTEMIBANKLIST = 50;
    private static final int LAYOUT_FRAGMENTEMIITEMWISESUBVENTIONDETAILS = 51;
    private static final int LAYOUT_FRAGMENTEMITENURELISTASSELECTION = 52;
    private static final int LAYOUT_FRAGMENTEMIVIEWNBFCBANKLIST = 53;
    private static final int LAYOUT_FRAGMENTINSTRUMENTSBOTTOMSHEET = 54;
    private static final int LAYOUT_FRAGMENTLINKBASEDPAYMENTWARNINGBOTTOMSHEET = 55;
    private static final int LAYOUT_FRAGMENTMOBILENUMBERINPUT = 56;
    private static final int LAYOUT_FRAGMENTNEWCARDPAYMENT = 57;
    private static final int LAYOUT_FRAGMENTPAYLAYOUT = 59;
    private static final int LAYOUT_FRAGMENTPGOVERLAY = 58;
    private static final int LAYOUT_FRAGMENTPROMOPAYOPTIONS = 60;
    private static final int LAYOUT_FRAGMENTTRANSACTIONERROR = 61;
    private static final int LAYOUT_FRAGMENTTRANSACTIONLOADER = 62;
    private static final int LAYOUT_FRAGMENTTRANSACTIONPROCESSINGBOTTOMSHEET = 63;
    private static final int LAYOUT_GRIDBOTTOMSHEET = 64;
    private static final int LAYOUT_GRIDPAYMENTOPTIONSITEM = 66;
    private static final int LAYOUT_GRIDPAYMENTOPTIONVIEW = 65;
    private static final int LAYOUT_INFOBOTTOMSHEETDIALOG = 67;
    private static final int LAYOUT_INSTRUMENTGIFTVOUCHER = 68;
    private static final int LAYOUT_INSTRUMENTSHIMMERITEM = 69;
    private static final int LAYOUT_ITEMBANKOFFER = 70;
    private static final int LAYOUT_ITEMBANKOFFER2 = 71;
    private static final int LAYOUT_ITEMEMIITEMWISELIST = 72;
    private static final int LAYOUT_ITEMEMITENUREDETAILS = 73;
    private static final int LAYOUT_ITEMSAVEDCARDINEMI = 74;
    private static final int LAYOUT_ITEMUPIAPP = 75;
    private static final int LAYOUT_LAYOUTADDNEWCARD = 76;
    private static final int LAYOUT_LAYOUTBANKOFFERCARDITEM = 77;
    private static final int LAYOUT_LAYOUTBANKOFFERCOROUSAL = 78;
    private static final int LAYOUT_LAYOUTBANKOFFERUPIWALLET = 79;
    private static final int LAYOUT_LAYOUTBANKOFFERWALLET = 80;
    private static final int LAYOUT_LAYOUTEMIDETAILSBOTTOMSHEETPARENT = 81;
    private static final int LAYOUT_LAYOUTEMIPLANINFO = 82;
    private static final int LAYOUT_LAYOUTEMIPROCEEDBUTTON = 83;
    private static final int LAYOUT_LAYOUTEMISAVEDCARDLIST2 = 84;
    private static final int LAYOUT_LAYOUTEMITENURELISTVIEW = 85;
    private static final int LAYOUT_LAYOUTERRORMSG = 86;
    private static final int LAYOUT_LAYOUTHYBRIDPAYMENTTEXTVIEW = 87;
    private static final int LAYOUT_LAYOUTLOANBREAKUPVIEW = 88;
    private static final int LAYOUT_LAYOUTORFEEANDOFFER = 89;
    private static final int LAYOUT_LAYOUTORSAVEDVPA = 90;
    private static final int LAYOUT_LAYOUTPOSTPAIDTERMS = 91;
    private static final int LAYOUT_LAYOUTRESULTNOTFOUND = 92;
    private static final int LAYOUT_LAYOUTRVSAVEDCARD = 93;
    private static final int LAYOUT_LAYOUTSUBSCRIPTIONPAYMENTSTATUS = 94;
    private static final int LAYOUT_LAYOUTUPIBALANCE = 95;
    private static final int LAYOUT_LINEXML = 96;
    private static final int LAYOUT_LINEXMLSAVEDINSTRUMENT = 97;
    private static final int LAYOUT_LYTPAYMENTSTATUSSHEET = 98;
    private static final int LAYOUT_MERCHANTLIMITEXHAUSTDIALOG = 99;
    private static final int LAYOUT_NATIVEINSTRUMENT = 100;
    private static final int LAYOUT_NATIVEINSTRUMENTCASHIERSHEET = 101;
    private static final int LAYOUT_NATIVEINSTRUMENTLOADINGSHEET = 102;
    private static final int LAYOUT_NATIVEINSTRUMENTSTOOLBAR = 103;
    private static final int LAYOUT_NATIVENETBANKINGLAYOUT = 104;
    private static final int LAYOUT_NATIVERETRYLAYOUT = 105;
    private static final int LAYOUT_NATIVESDKNETBANKINGBANKLIST = 106;
    private static final int LAYOUT_NATIVESDKPAYMENTSBANKINFO = 108;
    private static final int LAYOUT_NATIVESDKVPACHIPITEM = 109;
    private static final int LAYOUT_NATIVETHIRDPARTYWALLETLAYOUT = 107;
    private static final int LAYOUT_NEWCARDBANKOFFERS = 110;
    private static final int LAYOUT_OFFERDETAILSHEET = 111;
    private static final int LAYOUT_ONECLICKBOTTOMSHEET = 112;
    private static final int LAYOUT_ORDERSUMMARY = 113;
    private static final int LAYOUT_PAYTMBANKINFOBANKOFFER = 114;
    private static final int LAYOUT_PAYTMINTENTLAYOUT = 115;
    private static final int LAYOUT_PGCATEGORYINSTRUMENTVIEW = 116;
    private static final int LAYOUT_PGCUSTOMPOPUPMENU = 117;
    private static final int LAYOUT_PGPROCEEDBUTTONVIEW = 118;
    private static final int LAYOUT_POSTPAIDVISIBILITYLAYOUT = 119;
    private static final int LAYOUT_PROMODIALOGNETWORKERROR = 120;
    private static final int LAYOUT_PROMONBONLYBOTTOMSHEET = 121;
    private static final int LAYOUT_PROMONBRETRYVIEW = 122;
    private static final int LAYOUT_PROMOOFFERDETAILSHEET = 123;
    private static final int LAYOUT_RENEWMESSAGEVIEW = 124;
    private static final int LAYOUT_SAVECARDLAYOUT2 = 125;
    private static final int LAYOUT_SAVEDCARDBANKOFFER = 126;
    private static final int LAYOUT_SAVEDCARDDELETEAFTERFEEDBACKLAYOUT = 128;
    private static final int LAYOUT_SAVEDCARDDELETEFEEDBACKLAYOUT = 129;
    private static final int LAYOUT_SAVEDCARDDELETERVITEMLIST = 130;
    private static final int LAYOUT_SAVEDMANDATELAYOUT = 127;
    private static final int LAYOUT_SINGLEEMIDETAILS = 131;
    private static final int LAYOUT_SINGLETVITEM = 132;
    private static final int LAYOUT_SINGLEVPALAYOUT = 133;
    private static final int LAYOUT_TOPBANKLAYOUTITEM = 134;
    private static final int LAYOUT_UPIADDNPAYCONSENTLAYOUT = 135;
    private static final int LAYOUT_UPICOLLECTLAYOUTNEW = 136;
    private static final int LAYOUT_UPIDETAILBOTTOMSHEET = 137;
    private static final int LAYOUT_UPIENCOURAGEMENTSTRIP = 138;
    private static final int LAYOUT_UPIINTENTBANKLIST = 139;
    private static final int LAYOUT_UPILIMITEXHAUSTLAYOUT = 140;
    private static final int LAYOUT_UPIONBOARDINGLAYOUT = 141;
    private static final int LAYOUT_UPIWALLETLAYOUT = 142;
    private static final int LAYOUT_UPIWARNINGPOPUPSHEET = 143;
    private static final int LAYOUT_VHGRATIFICATIONITEM = 144;
    private static final int LAYOUT_VHNBTOPBANK = 145;
    private static final int LAYOUT_VHPROMOITEM = 146;
    private static final int LAYOUT_VHPROMONBITEM = 147;
    private static final int LAYOUT_VHPROMONBTITLE = 148;
    private static final int LAYOUT_VHPROMONEWCARD = 150;
    private static final int LAYOUT_VHPROMONEWUPI = 149;
    private static final int LAYOUT_VHPROMOSAVEDCARDITEM = 151;
    private static final int LAYOUT_VHPROMOTOPBANKS = 152;
    private static final int LAYOUT_WALLETERRORSHEETDIALOG = 153;
    private static final int LAYOUT_WALLETLYTINSTRUMENTINFO = 154;
    private static final int LAYOUT_WLTOTPBOTTOMSHEET = 155;
    private static final int LAYOUT_WLTOTPVIEW = 156;
    private static final int LAYOUT_WRONGMPINBOTTOMSHEET = 157;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(22);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "allNetBankingViewModel");
            sparseArray.put(2, "aoaWalletViewModel");
            sparseArray.put(3, "bankMandateSubDetailsViewModel");
            sparseArray.put(4, "bankMandateViewModel");
            sparseArray.put(5, "bankViewModel");
            sparseArray.put(6, "cvvHelpModel");
            sparseArray.put(7, "debitCardModel");
            sparseArray.put(8, "emiViewModel");
            sparseArray.put(9, "instrumentSheetViewModel");
            sparseArray.put(10, "model");
            sparseArray.put(11, "netBankingViewModel");
            sparseArray.put(12, "saveCardModel");
            sparseArray.put(13, "selectedInstrumentSheetViewModel");
            sparseArray.put(14, "transcationViewModel");
            sparseArray.put(15, "upiCollectModel");
            sparseArray.put(16, "upiLimitExhaustMessage");
            sparseArray.put(17, SFConstants.VIEW);
            sparseArray.put(18, "viewController");
            sparseArray.put(19, "viewModel");
            sparseArray.put(20, "visibilityController");
            sparseArray.put(21, "walletViewModel");
        }

        private InnerBrLookup() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(157);
            sKeys = map;
            map.put("layout/activity_bank_offer_transaction_0", Integer.valueOf(R.layout.activity_bank_offer_transaction));
            map.put("layout/activity_change_base_url_0", Integer.valueOf(R.layout.activity_change_base_url));
            map.put("layout/activity_link_post_txn_0", Integer.valueOf(R.layout.activity_link_post_txn));
            map.put("layout/activity_native_payment_0", Integer.valueOf(R.layout.activity_native_payment));
            map.put("layout/activity_native_web_view_0", Integer.valueOf(R.layout.activity_native_web_view));
            map.put("layout/activity_pay_layout_new_0", Integer.valueOf(R.layout.activity_pay_layout_new));
            map.put("layout/activity_promosearch_0", Integer.valueOf(R.layout.activity_promosearch));
            map.put("layout/aoa_wallet_layout_0", Integer.valueOf(R.layout.aoa_wallet_layout));
            map.put("layout/bank_card_view_0", Integer.valueOf(R.layout.bank_card_view));
            map.put("layout/bank_e_mandate_auth_item_0", Integer.valueOf(R.layout.bank_e_mandate_auth_item));
            map.put("layout/bank_e_mandate_auth_using_view_0", Integer.valueOf(R.layout.bank_e_mandate_auth_using_view));
            map.put("layout/bank_e_mandate_bank_item_0", Integer.valueOf(R.layout.bank_e_mandate_bank_item));
            map.put("layout/bank_e_mandate_new_ac_0", Integer.valueOf(R.layout.bank_e_mandate_new_ac));
            map.put("layout/bank_mandate_instrument_sheet_view_0", Integer.valueOf(R.layout.bank_mandate_instrument_sheet_view));
            map.put("layout/bio_auth_bottom_sheet_0", Integer.valueOf(R.layout.bio_auth_bottom_sheet));
            map.put("layout/bs_h5_user_detail_0", Integer.valueOf(R.layout.bs_h5_user_detail));
            map.put("layout/bs_subscription_details_0", Integer.valueOf(R.layout.bs_subscription_details));
            map.put("layout/button_pay_container_0", Integer.valueOf(R.layout.button_pay_container));
            map.put("layout/cancel_payment_retention_0", Integer.valueOf(R.layout.cancel_payment_retention));
            map.put("layout/charges_and_offer_bottom_view_0", Integer.valueOf(R.layout.charges_and_offer_bottom_view));
            map.put("layout/charges_info_detail_view_0", Integer.valueOf(R.layout.charges_info_detail_view));
            map.put("layout/coft_consent_pop_up_sheet_0", Integer.valueOf(R.layout.coft_consent_pop_up_sheet));
            map.put("layout/coft_consent_view_0", Integer.valueOf(R.layout.coft_consent_view));
            map.put("layout/cvv_help_layout_0", Integer.valueOf(R.layout.cvv_help_layout));
            map.put("layout/cvv_less_know_more_layout_0", Integer.valueOf(R.layout.cvv_less_know_more_layout));
            map.put("layout/cvv_less_payment_info_layout_0", Integer.valueOf(R.layout.cvv_less_payment_info_layout));
            map.put("layout/debit_credit_card_layout_0", Integer.valueOf(R.layout.debit_credit_card_layout));
            map.put("layout/delete_disable_option_bs_dialog_0", Integer.valueOf(R.layout.delete_disable_option_bs_dialog));
            map.put("layout/design_custom_bottom_sheet_dialog_0", Integer.valueOf(R.layout.design_custom_bottom_sheet_dialog));
            map.put("layout/dialog_add_saved_card_0", Integer.valueOf(R.layout.dialog_add_saved_card));
            map.put("layout/dialog_back_press_0", Integer.valueOf(R.layout.dialog_back_press));
            map.put("layout/dialog_debitcard_transaction_0", Integer.valueOf(R.layout.dialog_debitcard_transaction));
            map.put("layout/dialog_delete_saved_card_0", Integer.valueOf(R.layout.dialog_delete_saved_card));
            map.put("layout/dialog_lyt_error_instrument_0", Integer.valueOf(R.layout.dialog_lyt_error_instrument));
            map.put("layout/dialog_payment_web_progress_native_0", Integer.valueOf(R.layout.dialog_payment_web_progress_native));
            map.put("layout/disclaimer_message_view_0", Integer.valueOf(R.layout.disclaimer_message_view));
            map.put("layout/emi_detail_container_0", Integer.valueOf(R.layout.emi_detail_container));
            map.put("layout/emi_detail_view_0", Integer.valueOf(R.layout.emi_detail_view));
            map.put("layout/emi_details_layout_0", Integer.valueOf(R.layout.emi_details_layout));
            map.put("layout/emi_instrument_sheet_view_0", Integer.valueOf(R.layout.emi_instrument_sheet_view));
            map.put("layout/emi_layout_0", Integer.valueOf(R.layout.emi_layout));
            map.put("layout/emi_order_detail_row_0", Integer.valueOf(R.layout.emi_order_detail_row));
            map.put("layout/enter_amount_view_0", Integer.valueOf(R.layout.enter_amount_view));
            map.put("layout/error_bank_screen_popup_0", Integer.valueOf(R.layout.error_bank_screen_popup));
            map.put("layout/fragment_add_money_fees_0", Integer.valueOf(R.layout.fragment_add_money_fees));
            map.put("layout/fragment_bank_flow_emi_saved_card_list_0", Integer.valueOf(R.layout.fragment_bank_flow_emi_saved_card_list));
            map.put("layout/fragment_bank_mandate_sub_details_0", Integer.valueOf(R.layout.fragment_bank_mandate_sub_details));
            map.put("layout/fragment_bank_offers_with_apply_cta_0", Integer.valueOf(R.layout.fragment_bank_offers_with_apply_cta));
            map.put("layout/fragment_dc_emi_know_more_0", Integer.valueOf(R.layout.fragment_dc_emi_know_more));
            map.put("layout/fragment_emi_bank_list_0", Integer.valueOf(R.layout.fragment_emi_bank_list));
            map.put("layout/fragment_emi_item_wise_subvention_details_0", Integer.valueOf(R.layout.fragment_emi_item_wise_subvention_details));
            map.put("layout/fragment_emi_tenure_list_as_selection_0", Integer.valueOf(R.layout.fragment_emi_tenure_list_as_selection));
            map.put("layout/fragment_emi_view_nbfc_bank_list_0", Integer.valueOf(R.layout.fragment_emi_view_nbfc_bank_list));
            map.put("layout/fragment_instruments_bottomsheet_0", Integer.valueOf(R.layout.fragment_instruments_bottomsheet));
            map.put("layout/fragment_link_based_payment_warning_bottom_sheet_0", Integer.valueOf(R.layout.fragment_link_based_payment_warning_bottom_sheet));
            map.put("layout/fragment_mobile_number_input_0", Integer.valueOf(R.layout.fragment_mobile_number_input));
            map.put("layout/fragment_new_card_payment_0", Integer.valueOf(R.layout.fragment_new_card_payment));
            map.put("layout/fragment_p_g_overlay_0", Integer.valueOf(R.layout.fragment_p_g_overlay));
            map.put("layout/fragment_pay_layout_0", Integer.valueOf(R.layout.fragment_pay_layout));
            map.put("layout/fragment_promo_payoptions_0", Integer.valueOf(R.layout.fragment_promo_payoptions));
            map.put("layout/fragment_transaction_error_0", Integer.valueOf(R.layout.fragment_transaction_error));
            map.put("layout/fragment_transaction_loader_0", Integer.valueOf(R.layout.fragment_transaction_loader));
            map.put("layout/fragment_transaction_processing_bottom_sheet_0", Integer.valueOf(R.layout.fragment_transaction_processing_bottom_sheet));
            map.put("layout/grid_bottomsheet_0", Integer.valueOf(R.layout.grid_bottomsheet));
            map.put("layout/grid_payment_option_view_0", Integer.valueOf(R.layout.grid_payment_option_view));
            map.put("layout/grid_payment_options_item_0", Integer.valueOf(R.layout.grid_payment_options_item));
            map.put("layout/info_bottom_sheet_dialog_0", Integer.valueOf(R.layout.info_bottom_sheet_dialog));
            map.put("layout/instrument_gift_voucher_0", Integer.valueOf(R.layout.instrument_gift_voucher));
            map.put("layout/instrument_shimmer_item_0", Integer.valueOf(R.layout.instrument_shimmer_item));
            map.put("layout/item_bank_offer_0", Integer.valueOf(R.layout.item_bank_offer));
            map.put("layout/item_bank_offer2_0", Integer.valueOf(R.layout.item_bank_offer2));
            map.put("layout/item_emi_item_wise_list_0", Integer.valueOf(R.layout.item_emi_item_wise_list));
            map.put("layout/item_emi_tenure_details_0", Integer.valueOf(R.layout.item_emi_tenure_details));
            map.put("layout/item_saved_card_in_emi_0", Integer.valueOf(R.layout.item_saved_card_in_emi));
            map.put("layout/item_upi_app_0", Integer.valueOf(R.layout.item_upi_app));
            map.put("layout/layout_add_new_card_0", Integer.valueOf(R.layout.layout_add_new_card));
            map.put("layout/layout_bank_offer_card_item_0", Integer.valueOf(R.layout.layout_bank_offer_card_item));
            map.put("layout/layout_bank_offer_corousal_0", Integer.valueOf(R.layout.layout_bank_offer_corousal));
            map.put("layout/layout_bank_offer_upi_wallet_0", Integer.valueOf(R.layout.layout_bank_offer_upi_wallet));
            map.put("layout/layout_bank_offer_wallet_0", Integer.valueOf(R.layout.layout_bank_offer_wallet));
            map.put("layout/layout_emi_details_bottomsheet_parent_0", Integer.valueOf(R.layout.layout_emi_details_bottomsheet_parent));
            map.put("layout/layout_emi_plan_info_0", Integer.valueOf(R.layout.layout_emi_plan_info));
            map.put("layout/layout_emi_proceed_button_0", Integer.valueOf(R.layout.layout_emi_proceed_button));
            map.put("layout/layout_emi_saved_card_list_2_0", Integer.valueOf(R.layout.layout_emi_saved_card_list_2));
            map.put("layout/layout_emi_tenure_list_view_0", Integer.valueOf(R.layout.layout_emi_tenure_list_view));
            map.put("layout/layout_error_msg_0", Integer.valueOf(R.layout.layout_error_msg));
            map.put("layout/layout_hybrid_payment_text_view_0", Integer.valueOf(R.layout.layout_hybrid_payment_text_view));
            map.put("layout/layout_loan_breakup_view_0", Integer.valueOf(R.layout.layout_loan_breakup_view));
            map.put("layout/layout_or_fee_and_offer_0", Integer.valueOf(R.layout.layout_or_fee_and_offer));
            map.put("layout/layout_or_saved_vpa_0", Integer.valueOf(R.layout.layout_or_saved_vpa));
            map.put("layout/layout_postpaid_terms_0", Integer.valueOf(R.layout.layout_postpaid_terms));
            map.put("layout/layout_result_not_found_0", Integer.valueOf(R.layout.layout_result_not_found));
            map.put("layout/layout_rv_saved_card_0", Integer.valueOf(R.layout.layout_rv_saved_card));
            map.put("layout/layout_subscription_payment_status_0", Integer.valueOf(R.layout.layout_subscription_payment_status));
            map.put("layout/layout_upi_balance_0", Integer.valueOf(R.layout.layout_upi_balance));
            map.put("layout/line_xml_0", Integer.valueOf(R.layout.line_xml));
            map.put("layout/line_xml_saved_instrument_0", Integer.valueOf(R.layout.line_xml_saved_instrument));
            map.put("layout/lyt_payment_status_sheet_0", Integer.valueOf(R.layout.lyt_payment_status_sheet));
            map.put("layout/merchant_limit_exhaust_dialog_0", Integer.valueOf(R.layout.merchant_limit_exhaust_dialog));
            map.put("layout/native_instrument_0", Integer.valueOf(R.layout.native_instrument));
            map.put("layout/native_instrument_cashier_sheet_0", Integer.valueOf(R.layout.native_instrument_cashier_sheet));
            map.put("layout/native_instrument_loading_sheet_0", Integer.valueOf(R.layout.native_instrument_loading_sheet));
            map.put("layout/native_instruments_toolbar_0", Integer.valueOf(R.layout.native_instruments_toolbar));
            map.put("layout/native_net_banking_layout_0", Integer.valueOf(R.layout.native_net_banking_layout));
            map.put("layout/native_retry_layout_0", Integer.valueOf(R.layout.native_retry_layout));
            map.put("layout/native_sdk_netbanking_bank_list_0", Integer.valueOf(R.layout.native_sdk_netbanking_bank_list));
            map.put("layout/native_third_party_wallet_layout_0", Integer.valueOf(R.layout.native_third_party_wallet_layout));
            map.put("layout/nativesdk_payments_bank_info_0", Integer.valueOf(R.layout.nativesdk_payments_bank_info));
            map.put("layout/nativesdk_vpa_chip_item_0", Integer.valueOf(R.layout.nativesdk_vpa_chip_item));
            map.put("layout/new_card_bank_offers_0", Integer.valueOf(R.layout.new_card_bank_offers));
            map.put("layout/offer_detail_sheet_0", Integer.valueOf(R.layout.offer_detail_sheet));
            map.put("layout/one_click_bottom_sheet_0", Integer.valueOf(R.layout.one_click_bottom_sheet));
            map.put("layout/order_summary_0", Integer.valueOf(R.layout.order_summary));
            map.put("layout/paytm_bank_info_bankoffer_0", Integer.valueOf(R.layout.paytm_bank_info_bankoffer));
            map.put("layout/paytm_intent_layout_0", Integer.valueOf(R.layout.paytm_intent_layout));
            map.put("layout/pg_category_instrument_view_0", Integer.valueOf(R.layout.pg_category_instrument_view));
            map.put("layout/pg_custom_pop_up_menu_0", Integer.valueOf(R.layout.pg_custom_pop_up_menu));
            map.put("layout/pg_proceed_button_view_0", Integer.valueOf(R.layout.pg_proceed_button_view));
            map.put("layout/postpaid_visibility_layout_0", Integer.valueOf(R.layout.postpaid_visibility_layout));
            map.put("layout/promo_dialog_network_error_0", Integer.valueOf(R.layout.promo_dialog_network_error));
            map.put("layout/promo_nb_only_bottomsheet_0", Integer.valueOf(R.layout.promo_nb_only_bottomsheet));
            map.put("layout/promo_nb_retry_view_0", Integer.valueOf(R.layout.promo_nb_retry_view));
            map.put("layout/promo_offer_detail_sheet_0", Integer.valueOf(R.layout.promo_offer_detail_sheet));
            map.put("layout/renew_message_view_0", Integer.valueOf(R.layout.renew_message_view));
            map.put("layout/save_card_layout_2_0", Integer.valueOf(R.layout.save_card_layout_2));
            map.put("layout/saved_card_bank_offer_0", Integer.valueOf(R.layout.saved_card_bank_offer));
            map.put("layout/saved_mandate_layout_0", Integer.valueOf(R.layout.saved_mandate_layout));
            map.put("layout/savedcard_delete_after_feedback_layout_0", Integer.valueOf(R.layout.savedcard_delete_after_feedback_layout));
            map.put("layout/savedcard_delete_feedback_layout_0", Integer.valueOf(R.layout.savedcard_delete_feedback_layout));
            map.put("layout/savedcard_delete_rv_item_list_0", Integer.valueOf(R.layout.savedcard_delete_rv_item_list));
            map.put("layout/single_emi_details_0", Integer.valueOf(R.layout.single_emi_details));
            map.put("layout/single_tv_item_0", Integer.valueOf(R.layout.single_tv_item));
            map.put("layout/single_vpa_layout_0", Integer.valueOf(R.layout.single_vpa_layout));
            map.put("layout/top_bank_layout_item_0", Integer.valueOf(R.layout.top_bank_layout_item));
            map.put("layout/upi_add_n_pay_consent_layout_0", Integer.valueOf(R.layout.upi_add_n_pay_consent_layout));
            map.put("layout/upi_collect_layout_new_0", Integer.valueOf(R.layout.upi_collect_layout_new));
            map.put("layout/upi_detail_bottomsheet_0", Integer.valueOf(R.layout.upi_detail_bottomsheet));
            map.put("layout/upi_encouragement_strip_0", Integer.valueOf(R.layout.upi_encouragement_strip));
            map.put("layout/upi_intent_bank_list_0", Integer.valueOf(R.layout.upi_intent_bank_list));
            map.put("layout/upi_limit_exhaust_layout_0", Integer.valueOf(R.layout.upi_limit_exhaust_layout));
            map.put("layout/upi_onboarding_layout_0", Integer.valueOf(R.layout.upi_onboarding_layout));
            map.put("layout/upi_wallet_layout_0", Integer.valueOf(R.layout.upi_wallet_layout));
            map.put("layout/upi_warning_pop_up_sheet_0", Integer.valueOf(R.layout.upi_warning_pop_up_sheet));
            map.put("layout/vh_gratification_item_0", Integer.valueOf(R.layout.vh_gratification_item));
            map.put("layout/vh_nb_top_bank_0", Integer.valueOf(R.layout.vh_nb_top_bank));
            map.put("layout/vh_promo_item_0", Integer.valueOf(R.layout.vh_promo_item));
            map.put("layout/vh_promo_nb_item_0", Integer.valueOf(R.layout.vh_promo_nb_item));
            map.put("layout/vh_promo_nb_title_0", Integer.valueOf(R.layout.vh_promo_nb_title));
            map.put("layout/vh_promo_new_upi_0", Integer.valueOf(R.layout.vh_promo_new_upi));
            map.put("layout/vh_promo_newcard_0", Integer.valueOf(R.layout.vh_promo_newcard));
            map.put("layout/vh_promo_saved_card_item_0", Integer.valueOf(R.layout.vh_promo_saved_card_item));
            map.put("layout/vh_promo_topbanks_0", Integer.valueOf(R.layout.vh_promo_topbanks));
            map.put("layout/wallet_error_sheet_dialog_0", Integer.valueOf(R.layout.wallet_error_sheet_dialog));
            map.put("layout/wallet_lyt_instrument_info_0", Integer.valueOf(R.layout.wallet_lyt_instrument_info));
            map.put(zkhTrzmEWKTQ.MdNfXjzFY, Integer.valueOf(R.layout.wlt_otp_bottom_sheet));
            map.put("layout/wlt_otp_view_0", Integer.valueOf(R.layout.wlt_otp_view));
            map.put("layout/wrong_mpin_bottom_sheet_0", Integer.valueOf(R.layout.wrong_mpin_bottom_sheet));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(157);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_bank_offer_transaction, 1);
        sparseIntArray.put(R.layout.activity_change_base_url, 2);
        sparseIntArray.put(R.layout.activity_link_post_txn, 3);
        sparseIntArray.put(R.layout.activity_native_payment, 4);
        sparseIntArray.put(R.layout.activity_native_web_view, 5);
        sparseIntArray.put(R.layout.activity_pay_layout_new, 6);
        sparseIntArray.put(R.layout.activity_promosearch, 7);
        sparseIntArray.put(R.layout.aoa_wallet_layout, 8);
        sparseIntArray.put(R.layout.bank_card_view, 9);
        sparseIntArray.put(R.layout.bank_e_mandate_auth_item, 10);
        sparseIntArray.put(R.layout.bank_e_mandate_auth_using_view, 11);
        sparseIntArray.put(R.layout.bank_e_mandate_bank_item, 12);
        sparseIntArray.put(R.layout.bank_e_mandate_new_ac, 13);
        sparseIntArray.put(R.layout.bank_mandate_instrument_sheet_view, 14);
        sparseIntArray.put(R.layout.bio_auth_bottom_sheet, 15);
        sparseIntArray.put(R.layout.bs_h5_user_detail, 16);
        sparseIntArray.put(R.layout.bs_subscription_details, 17);
        sparseIntArray.put(R.layout.button_pay_container, 18);
        sparseIntArray.put(R.layout.cancel_payment_retention, 19);
        sparseIntArray.put(R.layout.charges_and_offer_bottom_view, 20);
        sparseIntArray.put(R.layout.charges_info_detail_view, 21);
        sparseIntArray.put(R.layout.coft_consent_pop_up_sheet, 22);
        sparseIntArray.put(R.layout.coft_consent_view, 23);
        sparseIntArray.put(R.layout.cvv_help_layout, 24);
        sparseIntArray.put(R.layout.cvv_less_know_more_layout, 25);
        sparseIntArray.put(R.layout.cvv_less_payment_info_layout, 26);
        sparseIntArray.put(R.layout.debit_credit_card_layout, 27);
        sparseIntArray.put(R.layout.delete_disable_option_bs_dialog, 28);
        sparseIntArray.put(R.layout.design_custom_bottom_sheet_dialog, 29);
        sparseIntArray.put(R.layout.dialog_add_saved_card, 30);
        sparseIntArray.put(R.layout.dialog_back_press, 31);
        sparseIntArray.put(R.layout.dialog_debitcard_transaction, 32);
        sparseIntArray.put(R.layout.dialog_delete_saved_card, 33);
        sparseIntArray.put(R.layout.dialog_lyt_error_instrument, 34);
        sparseIntArray.put(R.layout.dialog_payment_web_progress_native, 35);
        sparseIntArray.put(R.layout.disclaimer_message_view, 36);
        sparseIntArray.put(R.layout.emi_detail_container, 37);
        sparseIntArray.put(R.layout.emi_detail_view, 38);
        sparseIntArray.put(R.layout.emi_details_layout, 39);
        sparseIntArray.put(R.layout.emi_instrument_sheet_view, 40);
        sparseIntArray.put(R.layout.emi_layout, 41);
        sparseIntArray.put(R.layout.emi_order_detail_row, 42);
        sparseIntArray.put(R.layout.enter_amount_view, 43);
        sparseIntArray.put(R.layout.error_bank_screen_popup, 44);
        sparseIntArray.put(R.layout.fragment_add_money_fees, 45);
        sparseIntArray.put(R.layout.fragment_bank_flow_emi_saved_card_list, 46);
        sparseIntArray.put(R.layout.fragment_bank_mandate_sub_details, 47);
        sparseIntArray.put(R.layout.fragment_bank_offers_with_apply_cta, 48);
        sparseIntArray.put(R.layout.fragment_dc_emi_know_more, 49);
        sparseIntArray.put(R.layout.fragment_emi_bank_list, 50);
        sparseIntArray.put(R.layout.fragment_emi_item_wise_subvention_details, 51);
        sparseIntArray.put(R.layout.fragment_emi_tenure_list_as_selection, 52);
        sparseIntArray.put(R.layout.fragment_emi_view_nbfc_bank_list, 53);
        sparseIntArray.put(R.layout.fragment_instruments_bottomsheet, 54);
        sparseIntArray.put(R.layout.fragment_link_based_payment_warning_bottom_sheet, 55);
        sparseIntArray.put(R.layout.fragment_mobile_number_input, 56);
        sparseIntArray.put(R.layout.fragment_new_card_payment, 57);
        sparseIntArray.put(R.layout.fragment_p_g_overlay, 58);
        sparseIntArray.put(R.layout.fragment_pay_layout, 59);
        sparseIntArray.put(R.layout.fragment_promo_payoptions, 60);
        sparseIntArray.put(R.layout.fragment_transaction_error, 61);
        sparseIntArray.put(R.layout.fragment_transaction_loader, 62);
        sparseIntArray.put(R.layout.fragment_transaction_processing_bottom_sheet, 63);
        sparseIntArray.put(R.layout.grid_bottomsheet, 64);
        sparseIntArray.put(R.layout.grid_payment_option_view, 65);
        sparseIntArray.put(R.layout.grid_payment_options_item, 66);
        sparseIntArray.put(R.layout.info_bottom_sheet_dialog, 67);
        sparseIntArray.put(R.layout.instrument_gift_voucher, 68);
        sparseIntArray.put(R.layout.instrument_shimmer_item, 69);
        sparseIntArray.put(R.layout.item_bank_offer, 70);
        sparseIntArray.put(R.layout.item_bank_offer2, 71);
        sparseIntArray.put(R.layout.item_emi_item_wise_list, 72);
        sparseIntArray.put(R.layout.item_emi_tenure_details, 73);
        sparseIntArray.put(R.layout.item_saved_card_in_emi, 74);
        sparseIntArray.put(R.layout.item_upi_app, 75);
        sparseIntArray.put(R.layout.layout_add_new_card, 76);
        sparseIntArray.put(R.layout.layout_bank_offer_card_item, 77);
        sparseIntArray.put(R.layout.layout_bank_offer_corousal, 78);
        sparseIntArray.put(R.layout.layout_bank_offer_upi_wallet, 79);
        sparseIntArray.put(R.layout.layout_bank_offer_wallet, 80);
        sparseIntArray.put(R.layout.layout_emi_details_bottomsheet_parent, 81);
        sparseIntArray.put(R.layout.layout_emi_plan_info, 82);
        sparseIntArray.put(R.layout.layout_emi_proceed_button, 83);
        sparseIntArray.put(R.layout.layout_emi_saved_card_list_2, 84);
        sparseIntArray.put(R.layout.layout_emi_tenure_list_view, 85);
        sparseIntArray.put(R.layout.layout_error_msg, 86);
        sparseIntArray.put(R.layout.layout_hybrid_payment_text_view, 87);
        sparseIntArray.put(R.layout.layout_loan_breakup_view, 88);
        sparseIntArray.put(R.layout.layout_or_fee_and_offer, 89);
        sparseIntArray.put(R.layout.layout_or_saved_vpa, 90);
        sparseIntArray.put(R.layout.layout_postpaid_terms, 91);
        sparseIntArray.put(R.layout.layout_result_not_found, 92);
        sparseIntArray.put(R.layout.layout_rv_saved_card, 93);
        sparseIntArray.put(R.layout.layout_subscription_payment_status, 94);
        sparseIntArray.put(R.layout.layout_upi_balance, 95);
        sparseIntArray.put(R.layout.line_xml, 96);
        sparseIntArray.put(R.layout.line_xml_saved_instrument, 97);
        sparseIntArray.put(R.layout.lyt_payment_status_sheet, 98);
        sparseIntArray.put(R.layout.merchant_limit_exhaust_dialog, 99);
        sparseIntArray.put(R.layout.native_instrument, 100);
        sparseIntArray.put(R.layout.native_instrument_cashier_sheet, 101);
        sparseIntArray.put(R.layout.native_instrument_loading_sheet, 102);
        sparseIntArray.put(R.layout.native_instruments_toolbar, 103);
        sparseIntArray.put(R.layout.native_net_banking_layout, 104);
        sparseIntArray.put(R.layout.native_retry_layout, 105);
        sparseIntArray.put(R.layout.native_sdk_netbanking_bank_list, 106);
        sparseIntArray.put(R.layout.native_third_party_wallet_layout, 107);
        sparseIntArray.put(R.layout.nativesdk_payments_bank_info, 108);
        sparseIntArray.put(R.layout.nativesdk_vpa_chip_item, 109);
        sparseIntArray.put(R.layout.new_card_bank_offers, 110);
        sparseIntArray.put(R.layout.offer_detail_sheet, 111);
        sparseIntArray.put(R.layout.one_click_bottom_sheet, 112);
        sparseIntArray.put(R.layout.order_summary, 113);
        sparseIntArray.put(R.layout.paytm_bank_info_bankoffer, 114);
        sparseIntArray.put(R.layout.paytm_intent_layout, 115);
        sparseIntArray.put(R.layout.pg_category_instrument_view, 116);
        sparseIntArray.put(R.layout.pg_custom_pop_up_menu, 117);
        sparseIntArray.put(R.layout.pg_proceed_button_view, 118);
        sparseIntArray.put(R.layout.postpaid_visibility_layout, 119);
        sparseIntArray.put(R.layout.promo_dialog_network_error, 120);
        sparseIntArray.put(R.layout.promo_nb_only_bottomsheet, 121);
        sparseIntArray.put(R.layout.promo_nb_retry_view, 122);
        sparseIntArray.put(R.layout.promo_offer_detail_sheet, 123);
        sparseIntArray.put(R.layout.renew_message_view, 124);
        sparseIntArray.put(R.layout.save_card_layout_2, 125);
        sparseIntArray.put(R.layout.saved_card_bank_offer, 126);
        sparseIntArray.put(R.layout.saved_mandate_layout, 127);
        sparseIntArray.put(R.layout.savedcard_delete_after_feedback_layout, 128);
        sparseIntArray.put(R.layout.savedcard_delete_feedback_layout, 129);
        sparseIntArray.put(R.layout.savedcard_delete_rv_item_list, 130);
        sparseIntArray.put(R.layout.single_emi_details, 131);
        sparseIntArray.put(R.layout.single_tv_item, 132);
        sparseIntArray.put(R.layout.single_vpa_layout, 133);
        sparseIntArray.put(R.layout.top_bank_layout_item, 134);
        sparseIntArray.put(R.layout.upi_add_n_pay_consent_layout, 135);
        sparseIntArray.put(R.layout.upi_collect_layout_new, 136);
        sparseIntArray.put(R.layout.upi_detail_bottomsheet, 137);
        sparseIntArray.put(R.layout.upi_encouragement_strip, 138);
        sparseIntArray.put(R.layout.upi_intent_bank_list, 139);
        sparseIntArray.put(R.layout.upi_limit_exhaust_layout, 140);
        sparseIntArray.put(R.layout.upi_onboarding_layout, 141);
        sparseIntArray.put(R.layout.upi_wallet_layout, 142);
        sparseIntArray.put(R.layout.upi_warning_pop_up_sheet, 143);
        sparseIntArray.put(R.layout.vh_gratification_item, 144);
        sparseIntArray.put(R.layout.vh_nb_top_bank, LAYOUT_VHNBTOPBANK);
        sparseIntArray.put(R.layout.vh_promo_item, LAYOUT_VHPROMOITEM);
        sparseIntArray.put(R.layout.vh_promo_nb_item, LAYOUT_VHPROMONBITEM);
        sparseIntArray.put(R.layout.vh_promo_nb_title, LAYOUT_VHPROMONBTITLE);
        sparseIntArray.put(R.layout.vh_promo_new_upi, 149);
        sparseIntArray.put(R.layout.vh_promo_newcard, 150);
        sparseIntArray.put(R.layout.vh_promo_saved_card_item, 151);
        sparseIntArray.put(R.layout.vh_promo_topbanks, 152);
        sparseIntArray.put(R.layout.wallet_error_sheet_dialog, 153);
        sparseIntArray.put(R.layout.wallet_lyt_instrument_info, 154);
        sparseIntArray.put(R.layout.wlt_otp_bottom_sheet, 155);
        sparseIntArray.put(R.layout.wlt_otp_view, 156);
        sparseIntArray.put(R.layout.wrong_mpin_bottom_sheet, 157);
    }

    private final androidx.databinding.VI3TfJlk internalGetViewDataBinding0(androidx.databinding.XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 1:
                if ("layout/activity_bank_offer_transaction_0".equals(obj)) {
                    return new ActivityBankOfferTransactionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_bank_offer_transaction is invalid. Received: " + obj);
            case 2:
                if ("layout/activity_change_base_url_0".equals(obj)) {
                    return new ActivityChangeBaseUrlBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_change_base_url is invalid. Received: " + obj);
            case 3:
                if ("layout/activity_link_post_txn_0".equals(obj)) {
                    return new ActivityLinkPostTxnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_link_post_txn is invalid. Received: " + obj);
            case 4:
                if ("layout/activity_native_payment_0".equals(obj)) {
                    return new ActivityNativePaymentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_native_payment is invalid. Received: " + obj);
            case 5:
                if ("layout/activity_native_web_view_0".equals(obj)) {
                    return new ActivityNativeWebViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_native_web_view is invalid. Received: " + obj);
            case 6:
                if ("layout/activity_pay_layout_new_0".equals(obj)) {
                    return new ActivityPayLayoutNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_pay_layout_new is invalid. Received: " + obj);
            case 7:
                if ("layout/activity_promosearch_0".equals(obj)) {
                    return new ActivityPromosearchBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_promosearch is invalid. Received: " + obj);
            case 8:
                if ("layout/aoa_wallet_layout_0".equals(obj)) {
                    return new AoaWalletLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for aoa_wallet_layout is invalid. Received: " + obj);
            case 9:
                if ("layout/bank_card_view_0".equals(obj)) {
                    return new BankCardViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_card_view is invalid. Received: " + obj);
            case 10:
                if ("layout/bank_e_mandate_auth_item_0".equals(obj)) {
                    return new BankEMandateAuthItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_e_mandate_auth_item is invalid. Received: " + obj);
            case 11:
                if ("layout/bank_e_mandate_auth_using_view_0".equals(obj)) {
                    return new BankEMandateAuthUsingViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_e_mandate_auth_using_view is invalid. Received: " + obj);
            case 12:
                if ("layout/bank_e_mandate_bank_item_0".equals(obj)) {
                    return new BankEMandateBankItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_e_mandate_bank_item is invalid. Received: " + obj);
            case 13:
                if ("layout/bank_e_mandate_new_ac_0".equals(obj)) {
                    return new BankEMandateNewAcBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_e_mandate_new_ac is invalid. Received: " + obj);
            case 14:
                if ("layout/bank_mandate_instrument_sheet_view_0".equals(obj)) {
                    return new BankMandateInstrumentSheetViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mandate_instrument_sheet_view is invalid. Received: " + obj);
            case 15:
                if ("layout/bio_auth_bottom_sheet_0".equals(obj)) {
                    return new BioAuthBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bio_auth_bottom_sheet is invalid. Received: " + obj);
            case 16:
                if ("layout/bs_h5_user_detail_0".equals(obj)) {
                    return new BsH5UserDetailBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bs_h5_user_detail is invalid. Received: " + obj);
            case 17:
                if ("layout/bs_subscription_details_0".equals(obj)) {
                    return new BsSubscriptionDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bs_subscription_details is invalid. Received: " + obj);
            case 18:
                if ("layout/button_pay_container_0".equals(obj)) {
                    return new ButtonPayContainerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for button_pay_container is invalid. Received: " + obj);
            case 19:
                if ("layout/cancel_payment_retention_0".equals(obj)) {
                    return new CancelPaymentRetentionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cancel_payment_retention is invalid. Received: " + obj);
            case 20:
                if ("layout/charges_and_offer_bottom_view_0".equals(obj)) {
                    return new ChargesAndOfferBottomViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for charges_and_offer_bottom_view is invalid. Received: " + obj);
            case 21:
                if ("layout/charges_info_detail_view_0".equals(obj)) {
                    return new ChargesInfoDetailViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for charges_info_detail_view is invalid. Received: " + obj);
            case 22:
                if ("layout/coft_consent_pop_up_sheet_0".equals(obj)) {
                    return new CoftConsentPopUpSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for coft_consent_pop_up_sheet is invalid. Received: " + obj);
            case 23:
                if ("layout/coft_consent_view_0".equals(obj)) {
                    return new CoftConsentViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for coft_consent_view is invalid. Received: " + obj);
            case 24:
                if ("layout/cvv_help_layout_0".equals(obj)) {
                    return new CvvHelpLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cvv_help_layout is invalid. Received: " + obj);
            case 25:
                if ("layout/cvv_less_know_more_layout_0".equals(obj)) {
                    return new CvvLessKnowMoreLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cvv_less_know_more_layout is invalid. Received: " + obj);
            case 26:
                if ("layout/cvv_less_payment_info_layout_0".equals(obj)) {
                    return new CvvLessPaymentInfoLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cvv_less_payment_info_layout is invalid. Received: " + obj);
            case 27:
                if ("layout/debit_credit_card_layout_0".equals(obj)) {
                    return new DebitCreditCardLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for debit_credit_card_layout is invalid. Received: " + obj);
            case 28:
                if ("layout/delete_disable_option_bs_dialog_0".equals(obj)) {
                    return new DeleteDisableOptionBsDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for delete_disable_option_bs_dialog is invalid. Received: " + obj);
            case 29:
                if ("layout/design_custom_bottom_sheet_dialog_0".equals(obj)) {
                    return new DesignCustomBottomSheetDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for design_custom_bottom_sheet_dialog is invalid. Received: " + obj);
            case 30:
                if ("layout/dialog_add_saved_card_0".equals(obj)) {
                    return new DialogAddSavedCardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_add_saved_card is invalid. Received: " + obj);
            case 31:
                if ("layout/dialog_back_press_0".equals(obj)) {
                    return new DialogBackPressBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_back_press is invalid. Received: " + obj);
            case 32:
                if ("layout/dialog_debitcard_transaction_0".equals(obj)) {
                    return new DialogDebitcardTransactionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_debitcard_transaction is invalid. Received: " + obj);
            case 33:
                if ("layout/dialog_delete_saved_card_0".equals(obj)) {
                    return new DialogDeleteSavedCardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_delete_saved_card is invalid. Received: " + obj);
            case 34:
                if ("layout/dialog_lyt_error_instrument_0".equals(obj)) {
                    return new DialogLytErrorInstrumentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_lyt_error_instrument is invalid. Received: " + obj);
            case 35:
                if ("layout/dialog_payment_web_progress_native_0".equals(obj)) {
                    return new DialogPaymentWebProgressNativeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_payment_web_progress_native is invalid. Received: " + obj);
            case 36:
                if ("layout/disclaimer_message_view_0".equals(obj)) {
                    return new DisclaimerMessageViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for disclaimer_message_view is invalid. Received: " + obj);
            case 37:
                if ("layout/emi_detail_container_0".equals(obj)) {
                    return new EmiDetailContainerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_detail_container is invalid. Received: " + obj);
            case 38:
                if ("layout/emi_detail_view_0".equals(obj)) {
                    return new EmiDetailViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_detail_view is invalid. Received: " + obj);
            case 39:
                if ("layout/emi_details_layout_0".equals(obj)) {
                    return new EmiDetailsLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_details_layout is invalid. Received: " + obj);
            case 40:
                if ("layout/emi_instrument_sheet_view_0".equals(obj)) {
                    return new EmiInstrumentSheetViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_instrument_sheet_view is invalid. Received: " + obj);
            case 41:
                if ("layout/emi_layout_0".equals(obj)) {
                    return new EmiLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_layout is invalid. Received: " + obj);
            case 42:
                if ("layout/emi_order_detail_row_0".equals(obj)) {
                    return new EmiOrderDetailRowBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for emi_order_detail_row is invalid. Received: " + obj);
            case 43:
                if ("layout/enter_amount_view_0".equals(obj)) {
                    return new EnterAmountViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for enter_amount_view is invalid. Received: " + obj);
            case 44:
                if ("layout/error_bank_screen_popup_0".equals(obj)) {
                    return new ErrorBankScreenPopupBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for error_bank_screen_popup is invalid. Received: " + obj);
            case 45:
                if ("layout/fragment_add_money_fees_0".equals(obj)) {
                    return new FragmentAddMoneyFeesBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_money_fees is invalid. Received: " + obj);
            case 46:
                if ("layout/fragment_bank_flow_emi_saved_card_list_0".equals(obj)) {
                    return new FragmentBankFlowEmiSavedCardListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bank_flow_emi_saved_card_list is invalid. Received: " + obj);
            case 47:
                if ("layout/fragment_bank_mandate_sub_details_0".equals(obj)) {
                    return new FragmentBankMandateSubDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bank_mandate_sub_details is invalid. Received: " + obj);
            case 48:
                if ("layout/fragment_bank_offers_with_apply_cta_0".equals(obj)) {
                    return new FragmentBankOffersWithApplyCtaBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bank_offers_with_apply_cta is invalid. Received: " + obj);
            case 49:
                if ("layout/fragment_dc_emi_know_more_0".equals(obj)) {
                    return new FragmentDcEmiKnowMoreBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_dc_emi_know_more is invalid. Received: " + obj);
            case 50:
                if ("layout/fragment_emi_bank_list_0".equals(obj)) {
                    return new FragmentEmiBankListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_emi_bank_list is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final androidx.databinding.VI3TfJlk internalGetViewDataBinding1(androidx.databinding.XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 51:
                if ("layout/fragment_emi_item_wise_subvention_details_0".equals(obj)) {
                    return new FragmentEmiItemWiseSubventionDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_emi_item_wise_subvention_details is invalid. Received: " + obj);
            case 52:
                if ("layout/fragment_emi_tenure_list_as_selection_0".equals(obj)) {
                    return new FragmentEmiTenureListAsSelectionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_emi_tenure_list_as_selection is invalid. Received: " + obj);
            case 53:
                if ("layout/fragment_emi_view_nbfc_bank_list_0".equals(obj)) {
                    return new FragmentEmiViewNbfcBankListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_emi_view_nbfc_bank_list is invalid. Received: " + obj);
            case 54:
                if ("layout/fragment_instruments_bottomsheet_0".equals(obj)) {
                    return new FragmentInstrumentsBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_instruments_bottomsheet is invalid. Received: " + obj);
            case 55:
                if ("layout/fragment_link_based_payment_warning_bottom_sheet_0".equals(obj)) {
                    return new FragmentLinkBasedPaymentWarningBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_link_based_payment_warning_bottom_sheet is invalid. Received: " + obj);
            case 56:
                if ("layout/fragment_mobile_number_input_0".equals(obj)) {
                    return new FragmentMobileNumberInputBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_mobile_number_input is invalid. Received: " + obj);
            case 57:
                if ("layout/fragment_new_card_payment_0".equals(obj)) {
                    return new FragmentNewCardPaymentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_new_card_payment is invalid. Received: " + obj);
            case 58:
                if ("layout/fragment_p_g_overlay_0".equals(obj)) {
                    return new FragmentPGOverlayBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_p_g_overlay is invalid. Received: " + obj);
            case 59:
                if ("layout/fragment_pay_layout_0".equals(obj)) {
                    return new FragmentPayLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_pay_layout is invalid. Received: " + obj);
            case 60:
                if ("layout/fragment_promo_payoptions_0".equals(obj)) {
                    return new FragmentPromoPayoptionsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_promo_payoptions is invalid. Received: " + obj);
            case 61:
                if ("layout/fragment_transaction_error_0".equals(obj)) {
                    return new FragmentTransactionErrorBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_transaction_error is invalid. Received: " + obj);
            case 62:
                if ("layout/fragment_transaction_loader_0".equals(obj)) {
                    return new FragmentTransactionLoaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_transaction_loader is invalid. Received: " + obj);
            case 63:
                if ("layout/fragment_transaction_processing_bottom_sheet_0".equals(obj)) {
                    return new FragmentTransactionProcessingBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_transaction_processing_bottom_sheet is invalid. Received: " + obj);
            case 64:
                if ("layout/grid_bottomsheet_0".equals(obj)) {
                    return new GridBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for grid_bottomsheet is invalid. Received: " + obj);
            case 65:
                if ("layout/grid_payment_option_view_0".equals(obj)) {
                    return new GridPaymentOptionViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for grid_payment_option_view is invalid. Received: " + obj);
            case 66:
                if ("layout/grid_payment_options_item_0".equals(obj)) {
                    return new GridPaymentOptionsItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for grid_payment_options_item is invalid. Received: " + obj);
            case 67:
                if ("layout/info_bottom_sheet_dialog_0".equals(obj)) {
                    return new InfoBottomSheetDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for info_bottom_sheet_dialog is invalid. Received: " + obj);
            case 68:
                if ("layout/instrument_gift_voucher_0".equals(obj)) {
                    return new InstrumentGiftVoucherBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for instrument_gift_voucher is invalid. Received: " + obj);
            case 69:
                if ("layout/instrument_shimmer_item_0".equals(obj)) {
                    return new InstrumentShimmerItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for instrument_shimmer_item is invalid. Received: " + obj);
            case 70:
                if ("layout/item_bank_offer_0".equals(obj)) {
                    return new ItemBankOfferBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_bank_offer is invalid. Received: " + obj);
            case 71:
                if ("layout/item_bank_offer2_0".equals(obj)) {
                    return new ItemBankOffer2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_bank_offer2 is invalid. Received: " + obj);
            case 72:
                if ("layout/item_emi_item_wise_list_0".equals(obj)) {
                    return new ItemEmiItemWiseListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_emi_item_wise_list is invalid. Received: " + obj);
            case 73:
                if ("layout/item_emi_tenure_details_0".equals(obj)) {
                    return new ItemEmiTenureDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_emi_tenure_details is invalid. Received: " + obj);
            case 74:
                if ("layout/item_saved_card_in_emi_0".equals(obj)) {
                    return new ItemSavedCardInEmiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_saved_card_in_emi is invalid. Received: " + obj);
            case 75:
                if ("layout/item_upi_app_0".equals(obj)) {
                    return new ItemUpiAppBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_upi_app is invalid. Received: " + obj);
            case 76:
                if ("layout/layout_add_new_card_0".equals(obj)) {
                    return new LayoutAddNewCardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_add_new_card is invalid. Received: " + obj);
            case 77:
                if ("layout/layout_bank_offer_card_item_0".equals(obj)) {
                    return new LayoutBankOfferCardItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_bank_offer_card_item is invalid. Received: " + obj);
            case 78:
                if ("layout/layout_bank_offer_corousal_0".equals(obj)) {
                    return new LayoutBankOfferCorousalBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_bank_offer_corousal is invalid. Received: " + obj);
            case 79:
                if ("layout/layout_bank_offer_upi_wallet_0".equals(obj)) {
                    return new LayoutBankOfferUpiWalletBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_bank_offer_upi_wallet is invalid. Received: " + obj);
            case 80:
                if ("layout/layout_bank_offer_wallet_0".equals(obj)) {
                    return new LayoutBankOfferWalletBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_bank_offer_wallet is invalid. Received: " + obj);
            case 81:
                if ("layout/layout_emi_details_bottomsheet_parent_0".equals(obj)) {
                    return new LayoutEmiDetailsBottomsheetParentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_emi_details_bottomsheet_parent is invalid. Received: " + obj);
            case 82:
                if ("layout/layout_emi_plan_info_0".equals(obj)) {
                    return new LayoutEmiPlanInfoBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_emi_plan_info is invalid. Received: " + obj);
            case 83:
                if ("layout/layout_emi_proceed_button_0".equals(obj)) {
                    return new LayoutEmiProceedButtonBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_emi_proceed_button is invalid. Received: " + obj);
            case 84:
                if ("layout/layout_emi_saved_card_list_2_0".equals(obj)) {
                    return new LayoutEmiSavedCardList2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_emi_saved_card_list_2 is invalid. Received: " + obj);
            case 85:
                if ("layout/layout_emi_tenure_list_view_0".equals(obj)) {
                    return new LayoutEmiTenureListViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_emi_tenure_list_view is invalid. Received: " + obj);
            case 86:
                if ("layout/layout_error_msg_0".equals(obj)) {
                    return new LayoutErrorMsgBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_error_msg is invalid. Received: " + obj);
            case 87:
                if ("layout/layout_hybrid_payment_text_view_0".equals(obj)) {
                    return new LayoutHybridPaymentTextViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_hybrid_payment_text_view is invalid. Received: " + obj);
            case 88:
                if ("layout/layout_loan_breakup_view_0".equals(obj)) {
                    return new LayoutLoanBreakupViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_loan_breakup_view is invalid. Received: " + obj);
            case 89:
                if ("layout/layout_or_fee_and_offer_0".equals(obj)) {
                    return new LayoutOrFeeAndOfferBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_or_fee_and_offer is invalid. Received: " + obj);
            case 90:
                if ("layout/layout_or_saved_vpa_0".equals(obj)) {
                    return new LayoutOrSavedVpaBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_or_saved_vpa is invalid. Received: " + obj);
            case 91:
                if ("layout/layout_postpaid_terms_0".equals(obj)) {
                    return new LayoutPostpaidTermsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_postpaid_terms is invalid. Received: " + obj);
            case 92:
                if ("layout/layout_result_not_found_0".equals(obj)) {
                    return new LayoutResultNotFoundBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_result_not_found is invalid. Received: " + obj);
            case 93:
                if ("layout/layout_rv_saved_card_0".equals(obj)) {
                    return new LayoutRvSavedCardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_rv_saved_card is invalid. Received: " + obj);
            case 94:
                if ("layout/layout_subscription_payment_status_0".equals(obj)) {
                    return new LayoutSubscriptionPaymentStatusBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_subscription_payment_status is invalid. Received: " + obj);
            case 95:
                if ("layout/layout_upi_balance_0".equals(obj)) {
                    return new LayoutUpiBalanceBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_upi_balance is invalid. Received: " + obj);
            case 96:
                if ("layout/line_xml_0".equals(obj)) {
                    return new LineXmlBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for line_xml is invalid. Received: " + obj);
            case 97:
                if ("layout/line_xml_saved_instrument_0".equals(obj)) {
                    return new LineXmlSavedInstrumentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for line_xml_saved_instrument is invalid. Received: " + obj);
            case 98:
                if ("layout/lyt_payment_status_sheet_0".equals(obj)) {
                    return new LytPaymentStatusSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_payment_status_sheet is invalid. Received: " + obj);
            case 99:
                if ("layout/merchant_limit_exhaust_dialog_0".equals(obj)) {
                    return new MerchantLimitExhaustDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for merchant_limit_exhaust_dialog is invalid. Received: " + obj);
            case 100:
                if ("layout/native_instrument_0".equals(obj)) {
                    return new NativeInstrumentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_instrument is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final androidx.databinding.VI3TfJlk internalGetViewDataBinding2(androidx.databinding.XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 101:
                if ("layout/native_instrument_cashier_sheet_0".equals(obj)) {
                    return new NativeInstrumentCashierSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_instrument_cashier_sheet is invalid. Received: " + obj);
            case 102:
                if ("layout/native_instrument_loading_sheet_0".equals(obj)) {
                    return new NativeInstrumentLoadingSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_instrument_loading_sheet is invalid. Received: " + obj);
            case 103:
                if ("layout/native_instruments_toolbar_0".equals(obj)) {
                    return new NativeInstrumentsToolbarBindingImpl(xbU7b, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for native_instruments_toolbar is invalid. Received: " + obj);
            case 104:
                if ("layout/native_net_banking_layout_0".equals(obj)) {
                    return new NativeNetBankingLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_net_banking_layout is invalid. Received: " + obj);
            case 105:
                if ("layout/native_retry_layout_0".equals(obj)) {
                    return new NativeRetryLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_retry_layout is invalid. Received: " + obj);
            case 106:
                if ("layout/native_sdk_netbanking_bank_list_0".equals(obj)) {
                    return new NativeSdkNetbankingBankListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_sdk_netbanking_bank_list is invalid. Received: " + obj);
            case 107:
                if ("layout/native_third_party_wallet_layout_0".equals(obj)) {
                    return new NativeThirdPartyWalletLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for native_third_party_wallet_layout is invalid. Received: " + obj);
            case 108:
                if ("layout/nativesdk_payments_bank_info_0".equals(obj)) {
                    return new NativesdkPaymentsBankInfoBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for nativesdk_payments_bank_info is invalid. Received: " + obj);
            case 109:
                if ("layout/nativesdk_vpa_chip_item_0".equals(obj)) {
                    return new NativesdkVpaChipItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for nativesdk_vpa_chip_item is invalid. Received: " + obj);
            case 110:
                if ("layout/new_card_bank_offers_0".equals(obj)) {
                    return new NewCardBankOffersBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for new_card_bank_offers is invalid. Received: " + obj);
            case 111:
                if ("layout/offer_detail_sheet_0".equals(obj)) {
                    return new OfferDetailSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for offer_detail_sheet is invalid. Received: " + obj);
            case 112:
                if ("layout/one_click_bottom_sheet_0".equals(obj)) {
                    return new OneClickBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for one_click_bottom_sheet is invalid. Received: " + obj);
            case 113:
                if ("layout/order_summary_0".equals(obj)) {
                    return new OrderSummaryBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for order_summary is invalid. Received: " + obj);
            case 114:
                if ("layout/paytm_bank_info_bankoffer_0".equals(obj)) {
                    return new PaytmBankInfoBankofferBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for paytm_bank_info_bankoffer is invalid. Received: " + obj);
            case 115:
                if ("layout/paytm_intent_layout_0".equals(obj)) {
                    return new PaytmIntentLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for paytm_intent_layout is invalid. Received: " + obj);
            case 116:
                if ("layout/pg_category_instrument_view_0".equals(obj)) {
                    return new PgCategoryInstrumentViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for pg_category_instrument_view is invalid. Received: " + obj);
            case 117:
                if ("layout/pg_custom_pop_up_menu_0".equals(obj)) {
                    return new PgCustomPopUpMenuBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for pg_custom_pop_up_menu is invalid. Received: " + obj);
            case 118:
                if ("layout/pg_proceed_button_view_0".equals(obj)) {
                    return new PgProceedButtonViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for pg_proceed_button_view is invalid. Received: " + obj);
            case 119:
                if ("layout/postpaid_visibility_layout_0".equals(obj)) {
                    return new PostpaidVisibilityLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for postpaid_visibility_layout is invalid. Received: " + obj);
            case 120:
                if ("layout/promo_dialog_network_error_0".equals(obj)) {
                    return new PromoDialogNetworkErrorBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for promo_dialog_network_error is invalid. Received: " + obj);
            case 121:
                if ("layout/promo_nb_only_bottomsheet_0".equals(obj)) {
                    return new PromoNbOnlyBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for promo_nb_only_bottomsheet is invalid. Received: " + obj);
            case 122:
                if ("layout/promo_nb_retry_view_0".equals(obj)) {
                    return new PromoNbRetryViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for promo_nb_retry_view is invalid. Received: " + obj);
            case 123:
                if ("layout/promo_offer_detail_sheet_0".equals(obj)) {
                    return new PromoOfferDetailSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for promo_offer_detail_sheet is invalid. Received: " + obj);
            case 124:
                if ("layout/renew_message_view_0".equals(obj)) {
                    return new RenewMessageViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for renew_message_view is invalid. Received: " + obj);
            case 125:
                if ("layout/save_card_layout_2_0".equals(obj)) {
                    return new SaveCardLayout2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for save_card_layout_2 is invalid. Received: " + obj);
            case 126:
                if ("layout/saved_card_bank_offer_0".equals(obj)) {
                    return new SavedCardBankOfferBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for saved_card_bank_offer is invalid. Received: " + obj);
            case 127:
                if ("layout/saved_mandate_layout_0".equals(obj)) {
                    return new SavedMandateLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for saved_mandate_layout is invalid. Received: " + obj);
            case 128:
                if ("layout/savedcard_delete_after_feedback_layout_0".equals(obj)) {
                    return new SavedcardDeleteAfterFeedbackLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for savedcard_delete_after_feedback_layout is invalid. Received: " + obj);
            case 129:
                if ("layout/savedcard_delete_feedback_layout_0".equals(obj)) {
                    return new SavedcardDeleteFeedbackLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for savedcard_delete_feedback_layout is invalid. Received: " + obj);
            case 130:
                if ("layout/savedcard_delete_rv_item_list_0".equals(obj)) {
                    return new SavedcardDeleteRvItemListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for savedcard_delete_rv_item_list is invalid. Received: " + obj);
            case 131:
                if ("layout/single_emi_details_0".equals(obj)) {
                    return new SingleEmiDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for single_emi_details is invalid. Received: " + obj);
            case 132:
                if ("layout/single_tv_item_0".equals(obj)) {
                    return new SingleTvItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for single_tv_item is invalid. Received: " + obj);
            case 133:
                if ("layout/single_vpa_layout_0".equals(obj)) {
                    return new SingleVpaLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for single_vpa_layout is invalid. Received: " + obj);
            case 134:
                if ("layout/top_bank_layout_item_0".equals(obj)) {
                    return new TopBankLayoutItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for top_bank_layout_item is invalid. Received: " + obj);
            case 135:
                if ("layout/upi_add_n_pay_consent_layout_0".equals(obj)) {
                    return new UpiAddNPayConsentLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_add_n_pay_consent_layout is invalid. Received: " + obj);
            case 136:
                if ("layout/upi_collect_layout_new_0".equals(obj)) {
                    return new UpiCollectLayoutNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_collect_layout_new is invalid. Received: " + obj);
            case 137:
                if ("layout/upi_detail_bottomsheet_0".equals(obj)) {
                    return new UpiDetailBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_detail_bottomsheet is invalid. Received: " + obj);
            case 138:
                if ("layout/upi_encouragement_strip_0".equals(obj)) {
                    return new UpiEncouragementStripBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_encouragement_strip is invalid. Received: " + obj);
            case 139:
                if ("layout/upi_intent_bank_list_0".equals(obj)) {
                    return new UpiIntentBankListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_intent_bank_list is invalid. Received: " + obj);
            case 140:
                if ("layout/upi_limit_exhaust_layout_0".equals(obj)) {
                    return new UpiLimitExhaustLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_limit_exhaust_layout is invalid. Received: " + obj);
            case 141:
                if ("layout/upi_onboarding_layout_0".equals(obj)) {
                    return new UpiOnboardingLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_onboarding_layout is invalid. Received: " + obj);
            case 142:
                if ("layout/upi_wallet_layout_0".equals(obj)) {
                    return new UpiWalletLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_wallet_layout is invalid. Received: " + obj);
            case 143:
                if ("layout/upi_warning_pop_up_sheet_0".equals(obj)) {
                    return new UpiWarningPopUpSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_warning_pop_up_sheet is invalid. Received: " + obj);
            case 144:
                if ("layout/vh_gratification_item_0".equals(obj)) {
                    return new VhGratificationItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_gratification_item is invalid. Received: " + obj);
            case LAYOUT_VHNBTOPBANK /* 145 */:
                if ("layout/vh_nb_top_bank_0".equals(obj)) {
                    return new VhNbTopBankBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_nb_top_bank is invalid. Received: " + obj);
            case LAYOUT_VHPROMOITEM /* 146 */:
                if ("layout/vh_promo_item_0".equals(obj)) {
                    return new VhPromoItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_item is invalid. Received: " + obj);
            case LAYOUT_VHPROMONBITEM /* 147 */:
                if ("layout/vh_promo_nb_item_0".equals(obj)) {
                    return new VhPromoNbItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_nb_item is invalid. Received: " + obj);
            case LAYOUT_VHPROMONBTITLE /* 148 */:
                if ("layout/vh_promo_nb_title_0".equals(obj)) {
                    return new VhPromoNbTitleBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_nb_title is invalid. Received: " + obj);
            case 149:
                if ("layout/vh_promo_new_upi_0".equals(obj)) {
                    return new VhPromoNewUpiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_new_upi is invalid. Received: " + obj);
            case 150:
                if ("layout/vh_promo_newcard_0".equals(obj)) {
                    return new VhPromoNewcardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_newcard is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final androidx.databinding.VI3TfJlk internalGetViewDataBinding3(androidx.databinding.XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 151:
                if ("layout/vh_promo_saved_card_item_0".equals(obj)) {
                    return new VhPromoSavedCardItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_saved_card_item is invalid. Received: " + obj);
            case 152:
                if ("layout/vh_promo_topbanks_0".equals(obj)) {
                    return new VhPromoTopbanksBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for vh_promo_topbanks is invalid. Received: " + obj);
            case 153:
                if ("layout/wallet_error_sheet_dialog_0".equals(obj)) {
                    return new WalletErrorSheetDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wallet_error_sheet_dialog is invalid. Received: " + obj);
            case 154:
                if ("layout/wallet_lyt_instrument_info_0".equals(obj)) {
                    return new WalletLytInstrumentInfoBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wallet_lyt_instrument_info is invalid. Received: " + obj);
            case 155:
                if ("layout/wlt_otp_bottom_sheet_0".equals(obj)) {
                    return new WltOtpBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wlt_otp_bottom_sheet is invalid. Received: " + obj);
            case 156:
                if ("layout/wlt_otp_view_0".equals(obj)) {
                    return new WltOtpViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wlt_otp_view is invalid. Received: " + obj);
            case 157:
                if ("layout/wrong_mpin_bottom_sheet_0".equals(obj)) {
                    return new WrongMpinBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wrong_mpin_bottom_sheet is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return InnerBrLookup.sKeys.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View view, int i10) {
        int i11 = INTERNAL_LAYOUT_ID_LOOKUP.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i12 = (i11 - 1) / 50;
        if (i12 == 0) {
            return internalGetViewDataBinding0(xbU7b, view, i11, tag);
        }
        if (i12 == 1) {
            return internalGetViewDataBinding1(xbU7b, view, i11, tag);
        }
        if (i12 == 2) {
            return internalGetViewDataBinding2(xbU7b, view, i11, tag);
        }
        if (i12 != 3) {
            return null;
        }
        return internalGetViewDataBinding3(xbU7b, view, i11, tag);
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View[] viewArr, int i10) {
        int i11;
        if (viewArr != null && viewArr.length != 0 && (i11 = INTERNAL_LAYOUT_ID_LOOKUP.get(i10)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i11 == 103) {
                if ("layout/native_instruments_toolbar_0".equals(tag)) {
                    return new NativeInstrumentsToolbarBindingImpl(xbU7b, viewArr);
                }
                throw new IllegalArgumentException("The tag for native_instruments_toolbar is invalid. Received: " + tag);
            }
        }
        return null;
    }
}
