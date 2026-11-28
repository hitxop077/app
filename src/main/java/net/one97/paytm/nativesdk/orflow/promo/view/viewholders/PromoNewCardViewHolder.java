package net.one97.paytm.nativesdk.orflow.promo.view.viewholders;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.VolleyError;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.ResultInfo;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.VhPromoNewcardBinding;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.widget.CardNumberEditText;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0012\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u001e\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002J\b\u0010!\u001a\u00020\u0014H\u0002J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010#\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\fH\u0002J\b\u0010(\u001a\u00020\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewCardViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", "binding", "Lnet/one97/paytm/nativesdk/databinding/VhPromoNewcardBinding;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/VhPromoNewcardBinding;)V", "newCardType", "", "binApiCallInProgress", "", TooltipItemAddressModel.TYPE_ITEM, "fetchBinHitOnce", "binResponse", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "binLength", "", "initView", "", "checkValidation", "cardDigit", "removeSpaces", SDKConstants.CARD_NUMBER, "bindView", "fetchBinDetails", "bin", "showInputErrorText", "response", "setEmiText", "setCardIcon", "channelCode", "scrollRecyclerViewWithDelay", "updateUi", "isPromoCardNumberInvalid", "setCardError", "showErrorUi", "setCardNumberUnderline", "isError", "applyOfferNoticeTheme", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PromoNewCardViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
    private boolean binApiCallInProgress;
    private int binLength;
    private BinResponse binResponse;
    private final VhPromoNewcardBinding binding;
    private boolean fetchBinHitOnce;
    private PromoPayOptionAdapterParam item;
    private String newCardType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewCardViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoNewCardViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoNewCardViewHolder create(Context context, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            VhPromoNewcardBinding vhPromoNewcardBindingBind = VhPromoNewcardBinding.bind(SdkThemeUtils.inflateSafely(context, R.layout.vh_promo_newcard, parent, false));
            Intrinsics.checkNotNull(vhPromoNewcardBindingBind);
            return new PromoNewCardViewHolder(context, vhPromoNewcardBindingBind);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoNewCardViewHolder(Context context, VhPromoNewcardBinding binding) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binding, "binding");
        View root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        super(context, root);
        this.binding = binding;
        this.binLength = 9;
    }

    private final void applyOfferNoticeTheme() {
        Context contextWrapWithTheme = SdkThemeUtils.wrapWithTheme(getMContext());
        this.binding.tvErrorMessage.setBackgroundColor(SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
        this.binding.tvErrorMessage.setTextColor(SafeColors.color(contextWrapWithTheme, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindView$lambda$2(PromoNewCardViewHolder promoNewCardViewHolder, View view, int i10, KeyEvent keyEvent) {
        if (i10 != 66) {
            return false;
        }
        ViewKeyboardUtils.hideKeyboard(promoNewCardViewHolder.binding.etCardNumber, promoNewCardViewHolder.getMContext());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkValidation(String cardDigit) {
        int cardSizeShouldBe;
        BinResponse binResponse = this.binResponse;
        if (binResponse != null) {
            Intrinsics.checkNotNull(binResponse);
            if (binResponse.getBody() != null) {
                BinResponse binResponse2 = this.binResponse;
                Intrinsics.checkNotNull(binResponse2);
                if (binResponse2.getBody().getBinDetail() != null) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.item;
                    Intrinsics.checkNotNull(promoPayOptionAdapterParam);
                    if (promoPayOptionAdapterParam.getCardSizeMinimum() > 0) {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.item;
                        Intrinsics.checkNotNull(promoPayOptionAdapterParam2);
                        cardSizeShouldBe = promoPayOptionAdapterParam2.getCardSizeMinimum();
                    } else {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.item;
                        Intrinsics.checkNotNull(promoPayOptionAdapterParam3);
                        cardSizeShouldBe = promoPayOptionAdapterParam3.getCardSizeShouldBe();
                    }
                    int length = cardDigit.length();
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = this.item;
                    Intrinsics.checkNotNull(promoPayOptionAdapterParam4);
                    if (length > promoPayOptionAdapterParam4.getCardSizeShouldBe()) {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = this.item;
                        Intrinsics.checkNotNull(promoPayOptionAdapterParam5);
                        setCardError(promoPayOptionAdapterParam5);
                        return;
                    }
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = this.item;
                    Intrinsics.checkNotNull(promoPayOptionAdapterParam6);
                    int cardSizeShouldBe2 = promoPayOptionAdapterParam6.getCardSizeShouldBe();
                    int length2 = cardDigit.length();
                    if (cardSizeShouldBe > length2 || length2 > cardSizeShouldBe2) {
                        return;
                    }
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = this.item;
                    Intrinsics.checkNotNull(promoPayOptionAdapterParam7);
                    isPromoCardNumberInvalid(promoPayOptionAdapterParam7);
                    return;
                }
            }
        }
        if (cardDigit.length() >= 16) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = this.item;
            Intrinsics.checkNotNull(promoPayOptionAdapterParam8);
            setCardError(promoPayOptionAdapterParam8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchBinDetails(String bin) {
        final String strSubstring;
        BinDetail binDetail;
        BinDetail binDetail2;
        BinDetail binDetail3;
        Body body;
        int length = bin.length();
        int i10 = this.binLength;
        int cardSizeShouldBe = 0;
        if (length >= i10) {
            strSubstring = bin.substring(0, i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = bin;
        }
        BinResponse binResposne = ApiSession.getInstance().getBinResposne(strSubstring);
        String cardNumberMinLength = null;
        if (((binResposne == null || (body = binResposne.getBody()) == null) ? null : body.getBinDetail()) == null) {
            MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            merchantInstance.setMid(companion.getInstance().getMid());
            MerchantBL.getMerchantInstance().setSsoToken(companion.getInstance().getSsoToken());
            this.fetchBinHitOnce = true;
            NativeSDKRepository.INSTANCE.getInstance().fetchBinDetails(bin, new NativeSDKRepository.Callback<BinResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCardViewHolder.fetchBinDetails.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError error, BinResponse errorInfo) {
                    PromoNewCardViewHolder.this.binApiCallInProgress = false;
                    PromoNewCardViewHolder.this.binResponse = errorInfo;
                    PromoNewCardViewHolder.this.binding.ivCardLogo.setVisibility(8);
                    PromoNewCardViewHolder.this.showInputErrorText(errorInfo);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(BinResponse response) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam;
                    Body body2;
                    BinDetail binDetail4;
                    BinDetail binDetail5;
                    Body body3;
                    int cardSizeShouldBe2 = 0;
                    PromoNewCardViewHolder.this.binApiCallInProgress = false;
                    String paymentMode = null;
                    if (((response == null || (body3 = response.getBody()) == null) ? null : body3.getBinDetail()) != null) {
                        ApiSession.getInstance().setBinResponse(strSubstring, response);
                        PromoNewCardViewHolder promoNewCardViewHolder = PromoNewCardViewHolder.this;
                        Body body4 = response.getBody();
                        promoNewCardViewHolder.newCardType = (body4 == null || (binDetail5 = body4.getBinDetail()) == null) ? null : binDetail5.getChannelCode();
                        PromoNewCardViewHolder.this.binResponse = response;
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = PromoNewCardViewHolder.this.item;
                        if (promoPayOptionAdapterParam2 != null) {
                            String cardNumberMaxLength = response.getBody().getBinDetail().getCardNumberMaxLength();
                            Intrinsics.checkNotNullExpressionValue(cardNumberMaxLength, "getCardNumberMaxLength(...)");
                            promoPayOptionAdapterParam2.setCardSizeShouldBe(Integer.parseInt(cardNumberMaxLength));
                        }
                        String cardNumberMinLength2 = response.getBody().getBinDetail().getCardNumberMinLength();
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = PromoNewCardViewHolder.this.item;
                        if (promoPayOptionAdapterParam3 != null) {
                            if (cardNumberMinLength2 == null || cardNumberMinLength2.length() == 0) {
                                PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = PromoNewCardViewHolder.this.item;
                                if (promoPayOptionAdapterParam4 != null) {
                                    cardSizeShouldBe2 = promoPayOptionAdapterParam4.getCardSizeShouldBe();
                                }
                            } else {
                                cardSizeShouldBe2 = Integer.parseInt(cardNumberMinLength2);
                            }
                            promoPayOptionAdapterParam3.setCardSizeMinimum(cardSizeShouldBe2);
                        }
                        PromoNewCardViewHolder promoNewCardViewHolder2 = PromoNewCardViewHolder.this;
                        promoNewCardViewHolder2.setCardIcon(promoNewCardViewHolder2.newCardType);
                    }
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam5 != null && promoPayOptionAdapterParam5.isSupportsBothCreditAndDebitCard() && (promoPayOptionAdapterParam = PromoNewCardViewHolder.this.item) != null) {
                        if (response != null && (body2 = response.getBody()) != null && (binDetail4 = body2.getBinDetail()) != null) {
                            paymentMode = binDetail4.getPaymentMode();
                        }
                        promoPayOptionAdapterParam.setMode(paymentMode);
                    }
                    PromoNewCardViewHolder.this.setEmiText(response);
                    PromoNewCardViewHolder.this.showInputErrorText(response);
                }
            });
            return;
        }
        this.binApiCallInProgress = false;
        Body body2 = binResposne.getBody();
        this.newCardType = (body2 == null || (binDetail3 = body2.getBinDetail()) == null) ? null : binDetail3.getChannelCode();
        this.binResponse = binResposne;
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = this.item;
        if (promoPayOptionAdapterParam != null) {
            Body body3 = binResposne.getBody();
            String cardNumberMaxLength = (body3 == null || (binDetail2 = body3.getBinDetail()) == null) ? null : binDetail2.getCardNumberMaxLength();
            Intrinsics.checkNotNull(cardNumberMaxLength);
            promoPayOptionAdapterParam.setCardSizeShouldBe(Integer.parseInt(cardNumberMaxLength));
        }
        Body body4 = binResposne.getBody();
        if (body4 != null && (binDetail = body4.getBinDetail()) != null) {
            cardNumberMinLength = binDetail.getCardNumberMinLength();
        }
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = this.item;
        if (promoPayOptionAdapterParam2 != null) {
            if (cardNumberMinLength == null || cardNumberMinLength.length() == 0) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = this.item;
                if (promoPayOptionAdapterParam3 != null) {
                    cardSizeShouldBe = promoPayOptionAdapterParam3.getCardSizeShouldBe();
                }
            } else {
                cardSizeShouldBe = Integer.parseInt(cardNumberMinLength);
            }
            promoPayOptionAdapterParam2.setCardSizeMinimum(cardSizeShouldBe);
        }
        setCardIcon(this.newCardType);
        setEmiText(binResposne);
        showInputErrorText(binResposne);
    }

    private final void initView() {
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH);
        this.binLength = num != null ? num.intValue() : 9;
        this.binding.etCardNumber.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCardViewHolder.initView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                Editable text = PromoNewCardViewHolder.this.binding.etCardNumber.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                StringBuilder sb2 = new StringBuilder();
                int length = string.length();
                for (int i10 = 0; i10 < length; i10++) {
                    sb2.append(string.charAt(i10));
                    sb2.append(' ');
                }
                info.setText(sb2.toString());
                CardNumberEditText etCardNumber = PromoNewCardViewHolder.this.binding.etCardNumber;
                Intrinsics.checkNotNullExpressionValue(etCardNumber, "etCardNumber");
                ViewKeyboardUtils.setEditTextMaxLength(etCardNumber, 30);
            }
        });
        this.binding.etCardNumber.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCardViewHolder.initView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable characters) {
                if (characters == null) {
                    return;
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam = PromoNewCardViewHolder.this.item;
                if (promoPayOptionAdapterParam != null && promoPayOptionAdapterParam.isSelected()) {
                    if (TextUtils.isEmpty(characters.toString())) {
                        PromoNewCardViewHolder.this.binding.ivCross.setVisibility(8);
                        PromoNewCardViewHolder.this.binding.cardInputTitle.setVisibility(4);
                    } else {
                        PromoNewCardViewHolder.this.binding.ivCross.setVisibility(0);
                        PromoNewCardViewHolder.this.binding.cardInputTitle.setVisibility(0);
                    }
                }
                String string = characters.toString();
                String strRemoveSpaces = PromoNewCardViewHolder.this.removeSpaces(string);
                PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = PromoNewCardViewHolder.this.item;
                if (promoPayOptionAdapterParam2 != null) {
                    promoPayOptionAdapterParam2.setCardNumber(strRemoveSpaces);
                }
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = PromoNewCardViewHolder.this.item;
                if (promoPayOptionAdapterParam3 != null) {
                    promoPayOptionAdapterParam3.setInputError(null);
                }
                PromoNewCardViewHolder.this.setCardNumberUnderline(false);
                if ((strRemoveSpaces.length() == PromoNewCardViewHolder.this.binLength || strRemoveSpaces.length() > PromoNewCardViewHolder.this.binLength) && !PromoNewCardViewHolder.this.binApiCallInProgress && !PromoNewCardViewHolder.this.fetchBinHitOnce) {
                    PromoNewCardViewHolder.this.binApiCallInProgress = true;
                    PromoNewCardViewHolder.this.fetchBinDetails(StringsKt.replace$default(string, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null));
                }
                PromoNewCardViewHolder.this.checkValidation(strRemoveSpaces);
                if (strRemoveSpaces.length() < PromoNewCardViewHolder.this.binLength) {
                    PromoNewCardViewHolder.this.newCardType = null;
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam4 != null) {
                        promoPayOptionAdapterParam4.setCardSizeShouldBe(0);
                    }
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam5 != null) {
                        promoPayOptionAdapterParam5.setCardSizeMinimum(0);
                    }
                    PromoNewCardViewHolder.this.binding.ivCardLogo.setVisibility(8);
                    PromoNewCardViewHolder.this.setEmiText(null);
                    PromoNewCardViewHolder.this.fetchBinHitOnce = false;
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam6 != null) {
                        promoPayOptionAdapterParam6.setInputError(null);
                    }
                    PromoNewCardViewHolder.this.binResponse = null;
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam7 != null) {
                        promoPayOptionAdapterParam7.setPromoErrorMessage(null);
                    }
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = PromoNewCardViewHolder.this.item;
                    if (promoPayOptionAdapterParam8 != null) {
                        promoPayOptionAdapterParam8.setNonPromoErrorMessage(null);
                    }
                    PromoNewCardViewHolder.this.binding.tvInputError.setVisibility(8);
                    PromoNewCardViewHolder.this.binding.tvErrorMessage.setVisibility(8);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s10, int start, int before, int count) {
            }
        });
        this.binding.ivCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoNewCardViewHolder.initView$lambda$0(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(PromoNewCardViewHolder promoNewCardViewHolder, View view) {
        Editable text = promoNewCardViewHolder.binding.etCardNumber.getText();
        if (text != null) {
            text.clear();
        }
        promoNewCardViewHolder.setCardNumberUnderline(false);
        promoNewCardViewHolder.binding.ivCross.setVisibility(8);
        promoNewCardViewHolder.binding.ivCardLogo.setVisibility(8);
    }

    private final boolean isPromoCardNumberInvalid(PromoPayOptionAdapterParam item) {
        if (item.getCardNumber() != null) {
            String cardNumber = item.getCardNumber();
            Intrinsics.checkNotNullExpressionValue(cardNumber, "getCardNumber(...)");
            if (cardNumber.length() != 0) {
                BinResponse binResponse = this.binResponse;
                if (binResponse != null) {
                    Intrinsics.checkNotNull(binResponse);
                    if (binResponse.getBody() != null) {
                        BinResponse binResponse2 = this.binResponse;
                        Intrinsics.checkNotNull(binResponse2);
                        if (binResponse2.getBody().getBinDetail() != null) {
                            String cardNumber2 = item.getCardNumber();
                            Intrinsics.checkNotNullExpressionValue(cardNumber2, "getCardNumber(...)");
                            if (!CardEmiUtils.isCardNumberLengthValid(cardNumber2, item.getCardSizeShouldBe(), item.getCardSizeMinimum())) {
                                setCardError(item);
                                return true;
                            }
                            item.setInputError(null);
                            updateUi(item);
                            ViewKeyboardUtils.hideKeyboard(this.binding.etCardNumber, getMContext());
                            return false;
                        }
                    }
                }
                setCardError(item);
                return true;
            }
        }
        setCardError(item);
        return true;
    }

    private final void scrollRecyclerViewWithDelay() {
        final int iRoundToInt = MathKt.roundToInt(TypedValue.applyDimension(1, 60.0f, getMContext().getResources().getDisplayMetrics()));
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                PromoNewCardViewHolder.scrollRecyclerViewWithDelay$lambda$3(this.njNibPNp, iRoundToInt);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollRecyclerViewWithDelay$lambda$3(PromoNewCardViewHolder promoNewCardViewHolder, int i10) {
        ViewParent parent = promoNewCardViewHolder.binding.getRoot().getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(0, i10);
        }
    }

    private final void setCardError(PromoPayOptionAdapterParam item) {
        item.setInputError(getMContext().getString(R.string.pg_enter_valid_card_number));
        updateUi(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCardIcon(String channelCode) {
        if (this.binding.etCardNumber.length() < this.binLength) {
            this.binding.ivCardLogo.setVisibility(8);
        } else {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(getMContext()), Integer.valueOf(CardEmiUtils.getCardImage(channelCode)), null, 2, null).ivfTYNl(B7.AAnYcst.ALL), this.binding.ivCardLogo, null, 2, null);
            this.binding.ivCardLogo.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCardNumberUnderline(boolean isError) {
        this.binding.etCardNumber.setBackground(SdkThemeUtils.getDrawable(getMContext(), isError ? R.drawable.edit_text_error_line : R.drawable.edit_text_blue_line));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEmiText(BinResponse response) {
        Body body;
        if (PromoHelper.INSTANCE.getInstance().getIsMultiItemEmiFlow()) {
            if ((response == null || (body = response.getBody()) == null) ? false : Intrinsics.areEqual(body.getEmiAvailable(), Boolean.TRUE)) {
                this.binding.tvEmiText.setVisibility(0);
                return;
            }
        }
        this.binding.tvEmiText.setVisibility(8);
    }

    private final void showErrorUi(PromoPayOptionAdapterParam item) {
        if (TextUtils.isEmpty(item.getInputError())) {
            setCardNumberUnderline(false);
            this.binding.tvInputError.setVisibility(8);
        } else {
            setCardNumberUnderline(true);
            this.binding.tvInputError.setVisibility(0);
            this.binding.tvInputError.setText(item.getInputError());
        }
        if (!TextUtils.isEmpty(item.getNonPromoErrorMessage())) {
            item.setPromoErrorMessage(item.getNonPromoErrorMessage());
        }
        if (TextUtils.isEmpty(item.getPromoErrorMessage())) {
            this.binding.tvErrorMessage.setVisibility(8);
            return;
        }
        applyOfferNoticeTheme();
        this.binding.tvErrorMessage.setText(item.getPromoErrorMessage());
        this.binding.tvErrorMessage.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void showInputErrorText(BinResponse response) {
        ResultInfo resultInfo;
        Body body;
        ResultInfo resultInfo2;
        if (this.binding.tvInputError.getVisibility() != 0) {
            String resultMsgRegional = null;
            String resultCode = (response == null || (body = response.getBody()) == null || (resultInfo2 = body.getResultInfo()) == null) ? null : resultInfo2.getResultCode();
            if (resultCode != null) {
                switch (resultCode.hashCode()) {
                    case 1507426:
                        if (resultCode.equals("1003")) {
                            this.binding.tvInputError.setText(getMContext().getString(R.string.pg_enter_valid_card_number));
                            this.binding.tvInputError.setVisibility(0);
                            scrollRecyclerViewWithDelay();
                            return;
                        }
                        return;
                    case 1537246:
                        if (!resultCode.equals("2011")) {
                            return;
                        }
                        break;
                    case 1537248:
                        if (!resultCode.equals("2013")) {
                            return;
                        }
                        break;
                    case 1537249:
                        if (!resultCode.equals("2014")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                TextView textView = this.binding.tvInputError;
                Body body2 = response.getBody();
                if (body2 != null && (resultInfo = body2.getResultInfo()) != null) {
                    resultMsgRegional = resultInfo.getResultMsgRegional();
                }
                textView.setText(resultMsgRegional);
                this.binding.tvInputError.setVisibility(0);
                scrollRecyclerViewWithDelay();
            }
        }
    }

    private final void updateUi(PromoPayOptionAdapterParam item) {
        if (item.isSelected()) {
            setCardNumberUnderline(false);
            this.binding.tvNewCardTitle.setTypeface(Typeface.DEFAULT_BOLD);
            this.binding.etCardNumber.setVisibility(0);
            this.binding.etCardNumber.requestFocus();
            ViewKeyboardUtils.sendKeyboardListenerBroadcast(SDKConstants.KEY_REGISTER_KEYBOARD_LISTENER, getMContext());
            if (TextUtils.isEmpty(item.getCardNumber())) {
                this.binding.cardInputTitle.setVisibility(4);
            } else {
                this.binding.cardInputTitle.setVisibility(0);
            }
            showErrorUi(item);
            return;
        }
        this.binding.tvNewCardTitle.setTypeface(Typeface.DEFAULT);
        this.binding.etCardNumber.clearFocus();
        ViewKeyboardUtils.sendKeyboardListenerBroadcast(SDKConstants.KEY_UNREGISTER_KEYBOARD_LISTENER, getMContext());
        this.binding.etCardNumber.setVisibility(8);
        this.binding.cardInputTitle.setVisibility(8);
        item.setInputError(null);
        item.setPromoErrorMessage(null);
        item.setNonPromoErrorMessage(null);
        item.setCardNumber("");
        this.binding.etCardNumber.setText("");
        this.binding.ivCross.setVisibility(8);
        this.binding.tvErrorMessage.setVisibility(8);
    }

    public final String removeSpaces(String cardNumber) {
        return String.valueOf(cardNumber != null ? StringsKt.replace$default(cardNumber, SDKConstants.cardNumberSpace.toString(), "", false, 4, (Object) null) : null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
    public void bindView(PromoPayOptionAdapterParam item) {
        if (item == null) {
            return;
        }
        this.item = item;
        initView();
        updateUi(item);
        if (Intrinsics.areEqual(SDKConstants.NBFC, item.getMode())) {
            this.binding.tvNewCardTitle.setText(getMContext().getString(R.string.pg_native_new_nbfc_title));
        } else if (item.isSupportsBothCreditAndDebitCard()) {
            this.binding.tvNewCardTitle.setText(getMContext().getString(R.string.pg_native_new_card_title));
        } else if (Intrinsics.areEqual("CREDIT_CARD", item.getMode())) {
            this.binding.tvNewCardTitle.setText(getMContext().getString(R.string.pg_native_new_credit_card_title));
        } else if (Intrinsics.areEqual("DEBIT_CARD", item.getMode())) {
            this.binding.tvNewCardTitle.setText(getMContext().getString(R.string.pg_native_new_debit_card_title));
        } else {
            this.binding.tvNewCardTitle.setText(getMContext().getString(R.string.pg_native_new_card_title));
        }
        this.binding.radioButtonNewCard.setEnabled(true);
        this.binding.radioButtonNewCard.setClickable(false);
        this.binding.radioButtonNewCard.setChecked(item.isSelected());
        RadioButton radioButtonNewCard = this.binding.radioButtonNewCard;
        Intrinsics.checkNotNullExpressionValue(radioButtonNewCard, "radioButtonNewCard");
        SdkThemeUtils.applyThemedCompoundButtonDrawable$default(radioButtonNewCard, 0, 2, null);
        this.binding.tvNewCardTitle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCardViewHolder.bindView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Context mContext;
                int i10;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (PromoNewCardViewHolder.this.binding.radioButtonNewCard.isChecked()) {
                    mContext = PromoNewCardViewHolder.this.getMContext();
                    i10 = R.string.pg_selected;
                } else {
                    mContext = PromoNewCardViewHolder.this.getMContext();
                    i10 = R.string.pg_not_selected;
                }
                String string = mContext.getString(i10);
                Intrinsics.checkNotNull(string);
                info.setText(((Object) PromoNewCardViewHolder.this.binding.tvNewCardTitle.getText()) + " " + string);
            }
        });
        this.binding.newCardContainer.setTag(Integer.valueOf(getAdapterPosition()));
        this.binding.newCardContainer.setOnClickListener(getMOnClickListener());
        this.binding.radioButtonNewCard.setTag(Integer.valueOf(getAdapterPosition()));
        this.binding.etCardNumber.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoNewCardViewHolder.bindView$lambda$1(view);
            }
        });
        this.binding.etCardNumber.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.RFQ3AA8
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return PromoNewCardViewHolder.bindView$lambda$2(this.njNibPNp, view, i10, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(View view) {
    }
}
