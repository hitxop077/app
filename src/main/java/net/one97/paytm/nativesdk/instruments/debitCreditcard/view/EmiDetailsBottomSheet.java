package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.WebViewActivity;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemBreakUp;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator;
import net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener;
import net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener;
import net.one97.paytm.nativesdk.common.listeners.SetOnEmiPlanRetryListener;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.EmiDetailsLayoutBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiCardListData;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiPlanDetailsAdapter;
import net.one97.paytm.nativesdk.emi.adapter.EmiPlanItemClickListener;
import net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiPlan;
import net.one97.paytm.nativesdk.emiSubvention.models.FetchPlanModel;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiChannelInfo;
import net.one97.paytm.nativesdk.instruments.emi.listeners.FetchConvenienceFeeForNoCvvCardCallback;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiProceedButton;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetailsBottomSheet extends FrameLayout implements EmiPlanItemClickListener {
    private static final String TAG = "EmiDetailsBottomSheet";
    private Set<String> applicableTenures;
    private String bankCode;
    private BottomSheetViewConnection bottomSheetListener;
    private String cardId;
    private View.OnClickListener cfPfInfoClickListener;
    private String channelCode;
    private SpannableStringBuilder convenienceFeeNote;
    private double emiConvenienceFee;
    private EmiPlanDetailsAdapter emiPlansAdapter;
    private List<PlanDetail> emiSubventionPlanDetail;
    private FetchPlanModel emiTenure;
    private String emiType;
    private FetchConvenienceFeeForNoCvvCardCallback fetchConvenienceFeeForNoCvvCardCallback;
    private String fromView;
    private boolean isCvvRequired;
    private boolean isExpiryRequired;
    private boolean isFromOrFlow;
    private boolean isKfsShown;
    private EmiPlan list;
    private SetOnEmiClickListener listener;
    private EmiBottomSheetToEmiViewCommunicator mItemInfoClickListener;
    private final ClickableSpan mOnClickTnCSpannable;
    private OnPlanSelectionListener mOnPlanSelectionListener;
    private WeakReference<ProgressDialog> mProgressDialog;
    private EmiDetailsModel mSelectedPlan;
    private EmiSavedCardListAdapter.GetOfferBySelectedTenureListener offerByTenureListener;
    private Double planInterval;
    private SavedCardPlanSelectionLister planSelectionLister;
    private double platformFee;
    private String previousPlanId;
    private Object savedCard;
    private int selectedPosition;
    private boolean showKfs;
    private boolean showLendingConsent;
    private boolean showOfferDisclaimer;
    private String tenureResponse;
    private final List<String> termsAndConditions;
    private SpannableString tncSpannableString;
    private EmiDetailsLayoutBinding viewBinding;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass3 implements OnKfsClickListener {
        final /* synthetic */ EmiDetailsModel val$emiDetailsModel;
        final /* synthetic */ String val$loanAmountIncludingPcf;
        final /* synthetic */ boolean val$showLendingConsent;

        public AnonymousClass3(EmiDetailsModel emiDetailsModel, String str, boolean z10) {
            this.val$emiDetailsModel = emiDetailsModel;
            this.val$loanAmountIncludingPcf = str;
            this.val$showLendingConsent = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKfsClicked$0() {
            if (EmiDetailsBottomSheet.this.getContext() != null) {
                EmiDetailsBottomSheet.this.isKfsShown = true;
                EmiDetailsBottomSheet.this.enableProceedButton();
            }
        }

        @Override // net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener
        public void onKfsClicked() {
            if (EmiDetailsBottomSheet.this.getContext() != null) {
                try {
                    String strCreateKfsRequestBody = APIReqtGenerator.createKfsRequestBody(MerchantBL.getMerchantInstance().getMid(), EmiDetailsBottomSheet.this.bankCode != null ? EmiDetailsBottomSheet.this.bankCode : "", String.valueOf(this.val$emiDetailsModel.getInterval()), this.val$loanAmountIncludingPcf, SDKUtils.getCurrentTokenType(), SDKUtils.getCurrentToken(), AmountFormatUtils.priceWithDecimal(this.val$emiDetailsModel.getTotalInterest()), this.val$showLendingConsent);
                    Intent intent = new Intent(EmiDetailsBottomSheet.this.getContext(), (Class<?>) WebViewActivity.class);
                    intent.putExtra(Constants.WEB_URL, NativeSdkGtmLoader.getKfsUrl());
                    intent.putExtra(WebViewActivity.POST_DATA, strCreateKfsRequestBody);
                    intent.putExtra("show_cross_button", true);
                    EmiDetailsBottomSheet.this.getContext().startActivity(intent);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.Jg4Z0Io9
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.lambda$onKfsClicked$0();
                        }
                    }, 1000L);
                } catch (UnsupportedEncodingException e10) {
                    LogUtility.printStackTrace(EmiDetailsBottomSheet.TAG, e10);
                    EmiDetailsBottomSheet.this.isKfsShown = true;
                    EmiDetailsBottomSheet.this.enableProceedButton();
                }
            }
        }
    }

    public EmiDetailsBottomSheet(Context context) {
        super(context);
        this.selectedPosition = -1;
        this.emiConvenienceFee = 0.0d;
        this.platformFee = 0.0d;
        this.planInterval = Double.valueOf(0.0d);
        this.bottomSheetListener = null;
        this.mProgressDialog = null;
        this.emiPlansAdapter = null;
        this.savedCard = null;
        this.planSelectionLister = null;
        this.fetchConvenienceFeeForNoCvvCardCallback = null;
        this.cardId = "";
        this.termsAndConditions = new ArrayList();
        this.tncSpannableString = null;
        this.previousPlanId = null;
        this.offerByTenureListener = null;
        this.applicableTenures = null;
        this.mSelectedPlan = null;
        this.isCvvRequired = true;
        this.isExpiryRequired = true;
        this.showOfferDisclaimer = false;
        this.convenienceFeeNote = null;
        this.showKfs = false;
        this.isKfsShown = false;
        this.showLendingConsent = false;
        this.cfPfInfoClickListener = new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VerticalFeeUtility.INSTANCE.showChargesInfoDetailBottomSheet(EmiDetailsBottomSheet.this.getContext(), EmiDetailsBottomSheet.this.emiConvenienceFee > 0.0d);
            }
        };
        this.mOnClickTnCSpannable = new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (EmiDetailsBottomSheet.this.getContext() != null) {
                    Intent intent = new Intent(EmiDetailsBottomSheet.this.getContext(), (Class<?>) WebViewActivity.class);
                    intent.putExtra(Constants.WEB_URL, Constants.TNC_URL);
                    EmiDetailsBottomSheet.this.getContext().startActivity(intent);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(SafeColors.color(EmiDetailsBottomSheet.this.getContext(), Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            }
        };
        this.mOnPlanSelectionListener = null;
        this.mItemInfoClickListener = null;
        inflateLayout();
    }

    public static /* synthetic */ void aXYSYCVY(SetOnEmiPlanRetryListener setOnEmiPlanRetryListener, View view) {
        if (setOnEmiPlanRetryListener != null) {
            setOnEmiPlanRetryListener.onRetryRequested();
        }
    }

    private String calculateTotalInterestPayable(String str, String str2, double d10, EmiChannelInfo emiChannelInfo) {
        try {
            return AmountFormatUtils.priceWithDecimal(emiChannelInfo.getTotalAmountWithInterest() - ((PaymentCalcUtils.getEffectAfterOfferAmount(str) + AmountFormatUtils.parseDouble(str2)) + d10));
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }

    private boolean checkValidGratification() {
        int i10;
        List<PlanDetail> list = this.emiSubventionPlanDetail;
        return (list == null || list.isEmpty() || (i10 = this.selectedPosition) < 0 || i10 >= this.emiSubventionPlanDetail.size() || this.emiSubventionPlanDetail.get(this.selectedPosition) == null || this.emiSubventionPlanDetail.get(this.selectedPosition).getGratifications() == null || this.emiSubventionPlanDetail.get(this.selectedPosition).getGratifications().isEmpty()) ? false : true;
    }

    private ArrayList<ItemOfferDetail> getEmiItemOfferDetailsList() {
        List<PlanDetail> list = this.emiSubventionPlanDetail;
        PlanDetail planDetail = list != null ? list.get(this.selectedPosition) : null;
        ArrayList<ItemOfferDetail> arrayList = new ArrayList<>();
        if (planDetail != null && planDetail.getItemBreakUp() != null) {
            for (ItemBreakUp itemBreakUp : planDetail.getItemBreakUp()) {
                if (!TextUtils.isEmpty(itemBreakUp.getOfferId())) {
                    arrayList.add(new ItemOfferDetail(itemBreakUp.getId(), itemBreakUp.getOfferId()));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private SpannableString getTnCSpannableString() {
        SpannableString spannableString = this.tncSpannableString;
        if (spannableString != null) {
            return spannableString;
        }
        SpannableString spannableString2 = new SpannableString(" T&C.");
        this.tncSpannableString = spannableString2;
        spannableString2.setSpan(this.mOnClickTnCSpannable, 0, 5, 33);
        return this.tncSpannableString;
    }

    private void inflateLayout() {
        this.viewBinding = EmiDetailsLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public static /* synthetic */ void ivfTYNl(SetOnEmiPlanRetryListener setOnEmiPlanRetryListener, View view) {
        if (setOnEmiPlanRetryListener != null) {
            setOnEmiPlanRetryListener.onRetryRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCardSelectionChanged$5(View view) {
        Toast.makeText(getContext(), R.string.pg_please_select_emi_plan, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$0(View view) {
        Toast.makeText(getContext(), "Please Select an EMI plan", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPlanSelected$1(EmiDetailsModel emiDetailsModel, int i10, View view) {
        SavedCardPlanSelectionLister savedCardPlanSelectionLister = this.planSelectionLister;
        if (savedCardPlanSelectionLister != null) {
            savedCardPlanSelectionLister.onPlanSelected(this.savedCard, emiDetailsModel);
            return;
        }
        SetOnEmiClickListener setOnEmiClickListener = this.listener;
        if (setOnEmiClickListener != null) {
            setOnEmiClickListener.onClick(this.savedCard, emiDetailsModel, i10);
            BottomSheetViewConnection bottomSheetViewConnection = this.bottomSheetListener;
            if (bottomSheetViewConnection != null) {
                bottomSheetViewConnection.dismissBottomSheetAllowingStateLoss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPlanSelected$2(EmiDetailsModel emiDetailsModel) {
        this.fetchConvenienceFeeForNoCvvCardCallback.fetchConvenienceFee(emiDetailsModel.getPayableAmount(), this.savedCard, emiDetailsModel.getUnifiedOffersBody(), emiDetailsModel.getPlanId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setShowKfs$4() {
        try {
            EmiDetailsLayoutBinding emiDetailsLayoutBinding = this.viewBinding;
            emiDetailsLayoutBinding.nstdScroolView.m7KrVcu(0, emiDetailsLayoutBinding.tvKfsText2.getBottom());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSubventionPlanUi$3(EmiDetailsModel emiDetailsModel, View view) {
        if (this.mItemInfoClickListener == null || emiDetailsModel == null || !emiDetailsModel.isItemBasedOffer()) {
            return;
        }
        this.mItemInfoClickListener.onItemBreakupInfoClicked(emiDetailsModel);
    }

    public static /* synthetic */ void rjljd6i(SetOnEmiPlanRetryListener setOnEmiPlanRetryListener, View view) {
        if (setOnEmiPlanRetryListener != null) {
            setOnEmiPlanRetryListener.onRetryRequested();
        }
    }

    private void setGratification() {
        List<PlanDetail> list = this.emiSubventionPlanDetail;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.list.getDetails().size(); i10++) {
            this.list.getDetails().get(i10).setGratificationCashBack(getContext());
        }
    }

    private void setShowKfs(EmiDetailsModel emiDetailsModel) {
        boolean showKfsLink = emiDetailsModel.getShowKfsLink();
        this.showKfs = showKfsLink;
        if (!showKfsLink) {
            this.viewBinding.tvKfsText2.setVisibility(8);
            return;
        }
        boolean showLendingConsent = emiDetailsModel.getShowLendingConsent();
        if (getContext() != null) {
            if (!this.isKfsShown) {
                disableProceedButton();
            }
            this.viewBinding.tvKfsText2.setVisibility(0);
            this.viewBinding.tvKfsText2.setText(ViewKeyboardUtils.getKfsSpannableString(showLendingConsent, getContext(), new AnonymousClass3(emiDetailsModel, String.valueOf(emiDetailsModel.getLoanAmount()), showLendingConsent)));
            this.viewBinding.tvKfsText2.setMovementMethod(LinkMovementMethod.getInstance());
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$setShowKfs$4();
                }
            }, 1000L);
        }
    }

    private void setSubventionPlanUi(final EmiDetailsModel emiDetailsModel) {
        this.viewBinding.emiBottomSheetLoanBreakupView.setVisibility(0);
        this.viewBinding.emiBottomSheetLoanBreakupView.setData(emiDetailsModel, !this.isCvvRequired, this.emiConvenienceFee, this.platformFee);
        this.viewBinding.emiBottomSheetLoanBreakupView.showOfferDisclaimer(this.showOfferDisclaimer);
        this.viewBinding.emiBottomSheetLoanBreakupView.setLoanBreakupViewInfoOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setSubventionPlanUi$3(emiDetailsModel, view);
            }
        });
        if ((!this.isCvvRequired && !(this.savedCard instanceof EmiListNewCardModel)) || (!this.isExpiryRequired && (this.savedCard instanceof EmiListNewCardModel))) {
            setShowKfs(emiDetailsModel);
            this.viewBinding.emiProceedButton.setPayableAmount(emiDetailsModel.getPayableAmount() + emiDetailsModel.getConvFee() + VerticalFeeUtility.INSTANCE.getPlatformFee());
        } else {
            this.viewBinding.tvKfsText2.setVisibility(8);
            this.viewBinding.emiProceedButton.enableButton();
            this.viewBinding.emiProceedButton.setText(getContext().getString(R.string.pg_proceed_to_convert_to_emi));
        }
    }

    private void showEmptyOrRecyclerView(boolean z10, String str, boolean z11) {
        if (!z10) {
            this.viewBinding.minHeightLayout.setVisibility(8);
            this.viewBinding.tvErrorMessage.setVisibility(8);
            this.viewBinding.tvRetry.setVisibility(8);
            this.viewBinding.listEmptyLayoutContainer.getRoot().setVisibility(8);
            this.viewBinding.rvEmi.setVisibility(0);
            this.viewBinding.tvChooseMonthly.setVisibility(0);
            return;
        }
        if (z11) {
            this.viewBinding.tvErrorMessage.setVisibility(0);
            this.viewBinding.tvRetry.setVisibility(0);
            this.viewBinding.minHeightLayout.setVisibility(0);
            this.viewBinding.rvEmi.setVisibility(8);
            this.viewBinding.tvErrorMessage.setText(getContext().getString(R.string.pg_native_no_result_found));
            this.viewBinding.listEmptyLayoutContainer.getRoot().setVisibility(8);
        } else {
            this.viewBinding.tvErrorMessage.setVisibility(8);
            this.viewBinding.tvRetry.setVisibility(8);
            this.viewBinding.minHeightLayout.setVisibility(0);
            this.viewBinding.rvEmi.setVisibility(8);
            this.viewBinding.listEmptyLayoutContainer.getRoot().setVisibility(0);
        }
        this.viewBinding.tvTitleEmiPlan.setVisibility(8);
        this.viewBinding.tvChooseMonthly.setVisibility(8);
    }

    public void disableProceedButton() {
        this.viewBinding.emiProceedButton.disableButton();
    }

    public void enableProceedButton() {
        if (!this.showKfs || this.isKfsShown) {
            this.viewBinding.emiProceedButton.enableButton();
        }
    }

    public final void hideLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing() || getContext() == null) {
            return;
        }
        try {
            this.mProgressDialog.get().dismiss();
            this.mProgressDialog = null;
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public void onCardSelectionChanged(boolean z10) {
        EmiPlanDetailsAdapter emiPlanDetailsAdapter = this.emiPlansAdapter;
        if (emiPlanDetailsAdapter != null) {
            int selectedPosition = emiPlanDetailsAdapter.getSelectedPosition();
            this.emiPlansAdapter.setSelectedPosition(-1);
            if (selectedPosition != -1) {
                this.emiPlansAdapter.notifyItemChanged(selectedPosition);
            }
            this.viewBinding.emiProceedButton.setEmiProceedOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lambda$onCardSelectionChanged$5(view);
                }
            });
            this.selectedPosition = -1;
            this.viewBinding.emiBottomSheetLoanBreakupView.setVisibility(8);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.viewBinding.rvEmi.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.viewBinding.emiProceedButton.setEmiProceedOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onFinishInflate$0(view);
            }
        });
        TextView textView = this.viewBinding.tvRetry;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
    }

    @Override // net.one97.paytm.nativesdk.emi.adapter.EmiPlanItemClickListener
    public void onPlanSelected(final EmiDetailsModel emiDetailsModel, final int i10) {
        this.viewBinding.rvEmi.smoothScrollToPosition(i10);
        EmiPlanDetailsAdapter emiPlanDetailsAdapter = this.emiPlansAdapter;
        if (emiPlanDetailsAdapter != null) {
            emiPlanDetailsAdapter.setSelectedPosition(i10);
            int i11 = this.selectedPosition;
            if (i11 != -1) {
                this.emiPlansAdapter.notifyItemChanged(i11);
            }
            this.selectedPosition = i10;
            this.emiPlansAdapter.notifyItemChanged(i10);
            this.emiConvenienceFee = emiDetailsModel.getConvFee();
            this.platformFee = emiDetailsModel.getPfFee();
            this.mSelectedPlan = emiDetailsModel;
            OnPlanSelectionListener onPlanSelectionListener = this.mOnPlanSelectionListener;
            if (onPlanSelectionListener != null) {
                onPlanSelectionListener.onPlanSelected(emiDetailsModel, i10);
            }
            this.viewBinding.emiProceedButton.setEmiProceedOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lambda$onPlanSelected$1(emiDetailsModel, i10, view);
                }
            });
            if (this.savedCard != null && !this.isCvvRequired && ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() && this.fetchConvenienceFeeForNoCvvCardCallback != null && !emiDetailsModel.isConvFeeFetching() && !emiDetailsModel.isConvFeeFetched() && !emiDetailsModel.isConvFeeError()) {
                new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.lambda$onPlanSelected$2(emiDetailsModel);
                    }
                });
            }
            if (emiDetailsModel.isConvFeeError()) {
                emiDetailsModel.setConvFeeError(false);
            }
            setSubventionPlanUi(emiDetailsModel);
        }
    }

    public void removeKfsText() {
        this.viewBinding.tvKfsText2.setVisibility(8);
    }

    public void setBankLogo(String str, String str2) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(getContext()).pIeOLUO0(str).pIeOLUO0(NetworkUrlUtils.generateUrlForSavedInstruments(str2));
        int i10 = R.drawable.ic_bank_default_icon;
        c1237MY3jRPIeOLUO0.zPJpxWz(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.viewBinding.ivBankLogo);
        this.viewBinding.ivBankLogo.setVisibility(0);
    }

    public void setBottomSheetListener(BottomSheetViewConnection bottomSheetViewConnection) {
        this.bottomSheetListener = bottomSheetViewConnection;
    }

    public void setButtonText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.viewBinding.emiProceedButton.setText(str);
    }

    public void setCard(Object obj) {
        this.savedCard = obj;
        if (obj instanceof SavedInstruments) {
            SavedInstruments savedInstruments = (SavedInstruments) obj;
            if (savedInstruments.getCardDetails() != null) {
                this.isCvvRequired = savedInstruments.getCardDetails().isCvvRequired();
                this.bankCode = savedInstruments.getIssuingBankCode();
            }
            if (TextUtils.isEmpty(savedInstruments.getCardDetails().getCardId())) {
                this.cardId = String.valueOf(savedInstruments.hashCode());
                return;
            } else {
                this.cardId = savedInstruments.getCardDetails().getCardId();
                return;
            }
        }
        if (!(obj instanceof EmiListNewCardModel)) {
            this.cardId = "";
            return;
        }
        EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) obj;
        if (emiListNewCardModel.getBinResponse().getBody() != null && emiListNewCardModel.getBinResponse().getBody().getBinDetail() != null) {
            this.isCvvRequired = Boolean.parseBoolean(emiListNewCardModel.getBinResponse().getBody().getBinDetail().getCvvRequired());
            this.isExpiryRequired = Boolean.parseBoolean(emiListNewCardModel.getBinResponse().getBody().getBinDetail().getExpiryRequired());
            this.bankCode = emiListNewCardModel.getBinResponse().getBody().getBinDetail().getIssuingBankCode();
        }
        this.cardId = emiListNewCardModel.getCardId();
    }

    public void setEmiPlansList(EmiCardListData emiCardListData, boolean z10, final SetOnEmiPlanRetryListener setOnEmiPlanRetryListener, OnPlanSelectionListener onPlanSelectionListener, EmiBottomSheetToEmiViewCommunicator emiBottomSheetToEmiViewCommunicator) {
        if (emiCardListData.getEmiDetailsList() == null || emiCardListData.getEmiDetailsList().isEmpty()) {
            if (!emiCardListData.getHasError()) {
                showEmptyOrRecyclerView(true, getContext().getString(R.string.pg_something_went_wrong), true);
                this.viewBinding.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.VI3TfJlk
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EmiDetailsBottomSheet.ivfTYNl(setOnEmiPlanRetryListener, view);
                    }
                });
                return;
            } else {
                showEmptyOrRecyclerView(true, emiCardListData.getErrorMessage(), emiCardListData.getRetryAvailable());
                this.viewBinding.rvEmi.setVisibility(8);
                this.viewBinding.minHeightLayout.setVisibility(0);
                this.viewBinding.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.U080F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EmiDetailsBottomSheet.aXYSYCVY(setOnEmiPlanRetryListener, view);
                    }
                });
                return;
            }
        }
        this.selectedPosition = -1;
        this.bankCode = this.bankCode;
        setCard(emiCardListData.getCard());
        this.viewBinding.tvErrorMessage.setVisibility(8);
        this.viewBinding.tvRetry.setVisibility(8);
        this.viewBinding.rvEmi.setVisibility(0);
        this.viewBinding.minHeightLayout.setVisibility(8);
        showEmptyOrRecyclerView(false, null, true);
        EmiPlanDetailsAdapter emiPlanDetailsAdapter = new EmiPlanDetailsAdapter(this.selectedPosition, emiCardListData.getEmiDetailsList(), this);
        this.emiPlansAdapter = emiPlanDetailsAdapter;
        this.viewBinding.rvEmi.setAdapter(emiPlanDetailsAdapter);
        this.viewBinding.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmiDetailsBottomSheet.rjljd6i(setOnEmiPlanRetryListener, view);
            }
        });
        this.mOnPlanSelectionListener = onPlanSelectionListener;
        this.mItemInfoClickListener = emiBottomSheetToEmiViewCommunicator;
        if (!z10 || this.emiPlansAdapter == null) {
            return;
        }
        if (emiCardListData.getSelectedPlanPosition() == -1) {
            if (emiCardListData.getEmiDetailsList().size() > 0) {
                this.emiPlansAdapter.selectPlan(0);
            }
        } else if (emiCardListData.getSelectedPlanPosition() < emiCardListData.getEmiDetailsList().size()) {
            this.emiPlansAdapter.selectPlan(emiCardListData.getSelectedPlanPosition());
            this.viewBinding.rvEmi.scrollToPosition(emiCardListData.getSelectedPlanPosition());
        }
    }

    public void setFetchConvenienceFeeForNoCvvCardCallback(FetchConvenienceFeeForNoCvvCardCallback fetchConvenienceFeeForNoCvvCardCallback) {
        this.fetchConvenienceFeeForNoCvvCardCallback = fetchConvenienceFeeForNoCvvCardCallback;
    }

    public void setGetOfferByTenureListener(EmiSavedCardListAdapter.GetOfferBySelectedTenureListener getOfferBySelectedTenureListener) {
        this.offerByTenureListener = getOfferBySelectedTenureListener;
    }

    public void setHeaderText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.viewBinding.tvTitleEmiPlan.setVisibility(0);
        this.viewBinding.tvTitleEmiPlan.setText(str);
    }

    public void setOnProceedToConvertToEmiClickListener(View.OnClickListener onClickListener) {
        this.viewBinding.emiProceedButton.setOnClickListener(onClickListener);
    }

    public void setProceedButtonVisibility(int i10) {
        this.viewBinding.emiProceedButton.setVisibility(i10);
        EmiProceedButton emiProceedButton = this.viewBinding.emiProceedButton;
        emiProceedButton.setContentDescription(SDKUtility.wordInAString(emiProceedButton.getText(), "EMI"));
    }

    public void setSavedCardPlanSelectionListener(SavedCardPlanSelectionLister savedCardPlanSelectionLister) {
        this.planSelectionLister = savedCardPlanSelectionLister;
    }

    public void setShowOfferDisclaimer() {
        this.showOfferDisclaimer = true;
    }

    public void setTnCLayoutVisibility(boolean z10) {
        if (z10) {
            this.viewBinding.emiProceedButton.showTnc();
        } else {
            this.viewBinding.emiProceedButton.hideTnc();
        }
    }

    public final void showLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing()) {
            WeakReference<ProgressDialog> weakReference2 = new WeakReference<>(DialogUtility.createProgressDialog(getContext()));
            this.mProgressDialog = weakReference2;
            try {
                weakReference2.get().setIndeterminateDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.promo_custom_progress_bar));
                this.mProgressDialog.get().setMessage(getContext().getString(R.string.pg_please_wait_progress_msg));
                this.mProgressDialog.get().setCancelable(false);
                this.mProgressDialog.get().setCanceledOnTouchOutside(false);
                this.mProgressDialog.get().show();
                DialogUtility.applyProgressDialogTheme(this.mProgressDialog.get());
            } catch (IllegalArgumentException e10) {
                LogUtility.printStackTrace(TAG, e10);
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
            }
        }
    }

    public void startLoading() {
        this.viewBinding.emiProceedButton.startLoading();
    }

    public void stopLoading() {
        this.viewBinding.emiProceedButton.stopLoading();
        if (!this.showKfs || this.isKfsShown) {
            return;
        }
        disableProceedButton();
    }

    public EmiDetailsBottomSheet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectedPosition = -1;
        this.emiConvenienceFee = 0.0d;
        this.platformFee = 0.0d;
        this.planInterval = Double.valueOf(0.0d);
        this.bottomSheetListener = null;
        this.mProgressDialog = null;
        this.emiPlansAdapter = null;
        this.savedCard = null;
        this.planSelectionLister = null;
        this.fetchConvenienceFeeForNoCvvCardCallback = null;
        this.cardId = "";
        this.termsAndConditions = new ArrayList();
        this.tncSpannableString = null;
        this.previousPlanId = null;
        this.offerByTenureListener = null;
        this.applicableTenures = null;
        this.mSelectedPlan = null;
        this.isCvvRequired = true;
        this.isExpiryRequired = true;
        this.showOfferDisclaimer = false;
        this.convenienceFeeNote = null;
        this.showKfs = false;
        this.isKfsShown = false;
        this.showLendingConsent = false;
        this.cfPfInfoClickListener = new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VerticalFeeUtility.INSTANCE.showChargesInfoDetailBottomSheet(EmiDetailsBottomSheet.this.getContext(), EmiDetailsBottomSheet.this.emiConvenienceFee > 0.0d);
            }
        };
        this.mOnClickTnCSpannable = new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (EmiDetailsBottomSheet.this.getContext() != null) {
                    Intent intent = new Intent(EmiDetailsBottomSheet.this.getContext(), (Class<?>) WebViewActivity.class);
                    intent.putExtra(Constants.WEB_URL, Constants.TNC_URL);
                    EmiDetailsBottomSheet.this.getContext().startActivity(intent);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(SafeColors.color(EmiDetailsBottomSheet.this.getContext(), Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            }
        };
        this.mOnPlanSelectionListener = null;
        this.mItemInfoClickListener = null;
        inflateLayout();
    }

    public EmiDetailsBottomSheet(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.selectedPosition = -1;
        this.emiConvenienceFee = 0.0d;
        this.platformFee = 0.0d;
        this.planInterval = Double.valueOf(0.0d);
        this.bottomSheetListener = null;
        this.mProgressDialog = null;
        this.emiPlansAdapter = null;
        this.savedCard = null;
        this.planSelectionLister = null;
        this.fetchConvenienceFeeForNoCvvCardCallback = null;
        this.cardId = "";
        this.termsAndConditions = new ArrayList();
        this.tncSpannableString = null;
        this.previousPlanId = null;
        this.offerByTenureListener = null;
        this.applicableTenures = null;
        this.mSelectedPlan = null;
        this.isCvvRequired = true;
        this.isExpiryRequired = true;
        this.showOfferDisclaimer = false;
        this.convenienceFeeNote = null;
        this.showKfs = false;
        this.isKfsShown = false;
        this.showLendingConsent = false;
        this.cfPfInfoClickListener = new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VerticalFeeUtility.INSTANCE.showChargesInfoDetailBottomSheet(EmiDetailsBottomSheet.this.getContext(), EmiDetailsBottomSheet.this.emiConvenienceFee > 0.0d);
            }
        };
        this.mOnClickTnCSpannable = new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (EmiDetailsBottomSheet.this.getContext() != null) {
                    Intent intent = new Intent(EmiDetailsBottomSheet.this.getContext(), (Class<?>) WebViewActivity.class);
                    intent.putExtra(Constants.WEB_URL, Constants.TNC_URL);
                    EmiDetailsBottomSheet.this.getContext().startActivity(intent);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(SafeColors.color(EmiDetailsBottomSheet.this.getContext(), Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            }
        };
        this.mOnPlanSelectionListener = null;
        this.mItemInfoClickListener = null;
        inflateLayout();
    }
}
