package net.one97.paytm.nativesdk.paymethods.widgets;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Locale;
import java.util.Set;
import java.util.regex.PatternSyntaxException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CustomTypefaceSpan;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.common.theme.PgItineraryWebViewTheme;
import net.one97.paytm.nativesdk.databinding.NativeInstrumentsToolbarBinding;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.widget.OnDelayClickListener;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0016H\u0007¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010\u001fJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nJ\u0017\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\nJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\nJ\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\nJ\u0019\u0010-\u001a\u00020\b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b-\u0010(J\u0015\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0014¢\u0006\u0004\b/\u0010(J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0014¢\u0006\u0004\b1\u0010(R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0014028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u00105\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u001fR!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010K\u001a\u00020F2\u0006\u0010.\u001a\u00020F8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010,\u001a\u00020F2\u0006\u0010.\u001a\u00020F8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010H\"\u0004\b-\u0010J¨\u0006M"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentsToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setSubscriptionHeaderText", "()V", "setHeaderVisibility", "setToolbarInfo", "setAmountDeductInfoHeader", "updatePaymentTitleVisibility", "bindLinkDescription", "Landroid/webkit/WebSettings;", "settings", "applyToolbarWebViewFileAccessLocks", "(Landroid/webkit/WebSettings;)V", "", "urlString", "", "isAllowedToolbarWebViewUrl", "(Ljava/lang/String;)Z", "Lkotlin/Function0;", "function", "setBackOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "setBackButtonVisibility", "(Z)V", "isMandate", "setToolbarValues", "isMandateView", "getSubScriptionAmountText", "hidePaymentAmountTitle", "refreshLinkDescription", "amountText", "setAppInvokeStatusAmount", "(Ljava/lang/String;)V", "setAddAndPayTitle", "setViewsForEnterAmountScreen", "viewAccessibilityFocus", "merchantName", "setMerchantName", "value", "setTitleToolbarText", "url", "displayBanner", "", "disallowedWebViewSchemes", "Ljava/util/Set;", "showAmountInfo", "Z", "getShowAmountInfo", "()Z", "setShowAmountInfo", "Landroidx/lifecycle/AfGFIA;", "isAmountDrawableClicked$delegate", "Lkotlin/Lazy;", "isAmountDrawableClicked", "()Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentsToolbarBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentsToolbarBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentsToolbarBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/NativeInstrumentsToolbarBinding;)V", "", "getTotalAmount", "()Ljava/lang/CharSequence;", "setTotalAmount", "(Ljava/lang/CharSequence;)V", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "getMerchantName", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomInstrumentsToolbar extends ConstraintLayout {
    public static final int $stable = 8;
    private NativeInstrumentsToolbarBinding binding;
    private final Set<String> disallowedWebViewSchemes;

    /* JADX INFO: renamed from: isAmountDrawableClicked$delegate, reason: from kotlin metadata */
    private final Lazy isAmountDrawableClicked;
    private boolean showAmountInfo;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar$displayBanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"net/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentsToolbar$displayBanner$1", "Landroid/webkit/WebViewClient;", "shouldOverrideUrlLoading", "", SFConstants.VIEW, "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends WebViewClient {
        public AnonymousClass1() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView view, String url) {
            if (view == null) {
                return;
            }
            final int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.dimen_140dp);
            view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    PgItineraryWebViewTheme.applyContentHeight(view, dimensionPixelSize);
                }
            });
            view.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    PgItineraryWebViewTheme.applyContentHeight(view, dimensionPixelSize);
                }
            }, 100L);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            return !CustomInstrumentsToolbar.this.isAllowedToolbarWebViewUrl((request == null || (url = request.getUrl()) == null) ? null : url.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomInstrumentsToolbar(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.disallowedWebViewSchemes = SetsKt.setOf((Object[]) new String[]{"file", "content", "javascript", "jar", "vbscript"});
        this.showAmountInfo = true;
        this.isAmountDrawableClicked = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CustomInstrumentsToolbar.isAmountDrawableClicked_delegate$lambda$0();
            }
        });
        this.binding = NativeInstrumentsToolbarBinding.inflate(LayoutInflater.from(context), this, true);
    }

    private final void applyToolbarWebViewFileAccessLocks(WebSettings settings) {
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    private final void bindLinkDescription() {
        if (SDKUtility.isLinkPaymentUiFlow()) {
            String linkDescription = MerchantBL.getMerchantInstance().getLinkDescription();
            if (TextUtils.isEmpty(linkDescription)) {
                TextView linkDescription2 = this.binding.linkDescription;
                Intrinsics.checkNotNullExpressionValue(linkDescription2, "linkDescription");
                ExtensionsKt.gone(linkDescription2);
                TextView linkDescriptionOffus = this.binding.linkDescriptionOffus;
                Intrinsics.checkNotNullExpressionValue(linkDescriptionOffus, "linkDescriptionOffus");
                ExtensionsKt.gone(linkDescriptionOffus);
                return;
            }
            this.binding.linkDescription.setText(linkDescription);
            TextView linkDescription3 = this.binding.linkDescription;
            Intrinsics.checkNotNullExpressionValue(linkDescription3, "linkDescription");
            ExtensionsKt.visible(linkDescription3);
            this.binding.linkDescriptionOffus.setText(linkDescription);
            TextView linkDescriptionOffus2 = this.binding.linkDescriptionOffus;
            Intrinsics.checkNotNullExpressionValue(linkDescriptionOffus2, "linkDescriptionOffus");
            ExtensionsKt.visible(linkDescriptionOffus2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAllowedToolbarWebViewUrl(String urlString) {
        Uri uri;
        String scheme;
        String host;
        if (urlString != null && !StringsKt.isBlank(urlString) && (scheme = (uri = Uri.parse(StringsKt.trim((CharSequence) urlString).toString())).getScheme()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = scheme.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || this.disallowedWebViewSchemes.contains(lowerCase)) {
                return false;
            }
            if (Intrinsics.areEqual(lowerCase, "about") && StringsKt.equals("blank", uri.getSchemeSpecificPart(), true)) {
                return true;
            }
            if ((Intrinsics.areEqual(lowerCase, "https") || Intrinsics.areEqual(lowerCase, "http")) && (host = uri.getHost()) != null) {
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase2 = host.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && lowerCase2.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.AfGFIA isAmountDrawableClicked_delegate$lambda$0() {
        return new androidx.lifecycle.AfGFIA();
    }

    private final void setAmountDeductInfoHeader() {
        ConstraintLayout clHeaderSubsInfo = this.binding.clHeaderSubsInfo;
        Intrinsics.checkNotNullExpressionValue(clHeaderSubsInfo, "clHeaderSubsInfo");
        ExtensionsKt.visible(clHeaderSubsInfo);
        setSubscriptionHeaderText();
        String frequencyKey = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyKey();
        if (frequencyKey != null && frequencyKey.length() != 0) {
            this.binding.tvRecurringFrequencyValue.setText(SDKUtils.capitalize(frequencyKey));
        }
        String frequencyValue = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue();
        TextView textView = this.binding.titleToolbar;
        Context context = getContext();
        int i10 = R.drawable.ic_info_subs;
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10), (Drawable) null);
        this.binding.titleToolbarOffus.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10), (Drawable) null);
        OnDelayClickListener onDelayClickListener = new OnDelayClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar$setAmountDeductInfoHeader$listener$1
            {
                super(0L, 1, null);
            }

            @Override // net.one97.paytm.nativesdk.widget.OnDelayClickListener
            public void onDelayClick(View v10) {
                this.this$0.isAmountDrawableClicked().postValue(Boolean.TRUE);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Select Subs Details_cashier", SDKConstants.GA_SUBS_SELECT_SUBS_DETAILS, "subs_details"));
            }
        };
        this.binding.titleToolbar.setOnClickListener(onDelayClickListener);
        this.binding.titleToolbarOffus.setOnClickListener(onDelayClickListener);
        if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsType(), SDKConstants.PG_SUBS_TYPE_VARIABLE)) {
            this.binding.tvRecurringAmountValue.setText(getContext().getString(R.string.pg_native_upto_amount, frequencyValue));
        } else {
            this.binding.tvRecurringAmountValue.setText(getContext().getString(R.string.pg_native_mandate_max_amount, frequencyValue));
        }
        this.binding.tvToBePaidAmount.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar.setAmountDeductInfoHeader.1
            @Override // android.view.View.OnClickListener
            public void onClick(View p10) {
                if (CustomInstrumentsToolbar.this.getBinding().tvRecurringAmount.getVisibility() == 0) {
                    CustomInstrumentsToolbar.this.getBinding().tvRecurringAmount.setVisibility(8);
                    CustomInstrumentsToolbar.this.getBinding().tvRecurringAmountValue.setVisibility(8);
                    CustomInstrumentsToolbar.this.getBinding().tvRecurringFrequency.setVisibility(8);
                    CustomInstrumentsToolbar.this.getBinding().tvRecurringFrequencyValue.setVisibility(8);
                    CustomInstrumentsToolbar.this.getBinding().tvToBePaidAmount.setImageResource(R.drawable.pg_ic_down_chevron);
                    return;
                }
                CustomInstrumentsToolbar.this.getBinding().tvRecurringAmount.setVisibility(0);
                CustomInstrumentsToolbar.this.getBinding().tvRecurringAmountValue.setVisibility(0);
                CustomInstrumentsToolbar.this.getBinding().tvRecurringFrequency.setVisibility(0);
                CustomInstrumentsToolbar.this.getBinding().tvRecurringFrequencyValue.setVisibility(0);
                CustomInstrumentsToolbar.this.getBinding().tvToBePaidAmount.setImageResource(R.drawable.ic_up_chevron_dark);
            }
        });
        updatePaymentTitleVisibility();
    }

    private final void setHeaderVisibility() {
        if (!SDKUtility.isAppInvokeFlow()) {
            this.binding.clHeaderNativeInsToolbarOnus.setVisibility(0);
            return;
        }
        this.binding.clHeaderNativeInsToolbarOffus.setVisibility(0);
        if (SDKUtility.shouldHideLinkPaymentAmountTitle()) {
            return;
        }
        this.binding.titleToolbarOffus.setVisibility(0);
    }

    public static /* synthetic */ void setMerchantName$default(CustomInstrumentsToolbar customInstrumentsToolbar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        customInstrumentsToolbar.setMerchantName(str);
    }

    private final void setSubscriptionHeaderText() {
        this.binding.tvSelectPayOptionSubs.setVisibility(0);
        this.binding.tvSelectPayOptionSubs.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_SELECT_OPTION_TO_SETUP_SUBS, getContext().getString(R.string.pg_select_pay_option_subs)));
        this.binding.tvToBePaid.setText(getContext().getString(R.string.pg_subscription_details));
        this.binding.tvRecurringAmount.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_AMOUNT, getContext().getString(R.string.pg_subs_recurring_bill_amount_text_fixed)));
        this.binding.tvRecurringFrequency.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_RECURRING_BILL_FREQUENCY, getContext().getString(R.string.pg_subs_recurring_frequency)));
    }

    private final void setToolbarInfo() {
        String string;
        this.binding.totalAmount.setText(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()));
        TextView textView = this.binding.totalAmount;
        Context context = getContext();
        textView.setContentDescription((context == null || (string = context.getString(R.string.pg_rupees_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()))) == null) ? null : wavr5b6k.AAnYcst.eszJ2B0a(string, 0));
        ShimmerFrameLayout shimmerView = this.binding.shimmerView;
        Intrinsics.checkNotNullExpressionValue(shimmerView, "shimmerView");
        ExtensionsKt.startAnimation(shimmerView);
        ShimmerFrameLayout shimmerLogoView = this.binding.shimmerLogoView;
        Intrinsics.checkNotNullExpressionValue(shimmerLogoView, "shimmerLogoView");
        ExtensionsKt.startAnimation(shimmerLogoView);
        if (this.showAmountInfo) {
            Flow amountInfo = this.binding.amountInfo;
            Intrinsics.checkNotNullExpressionValue(amountInfo, "amountInfo");
            ExtensionsKt.visible(amountInfo);
        } else {
            Flow amountInfo2 = this.binding.amountInfo;
            Intrinsics.checkNotNullExpressionValue(amountInfo2, "amountInfo");
            ExtensionsKt.gone(amountInfo2);
        }
    }

    private final void updatePaymentTitleVisibility() {
        if (SDKUtility.shouldHideLinkPaymentAmountTitle()) {
            hidePaymentAmountTitle();
        }
    }

    public final void displayBanner(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        PgItineraryWebViewTheme.apply$default(this.binding.webLayout, null, 2, null);
        this.binding.webLayout.setVisibility(0);
        this.binding.webLayout.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = this.binding.webLayout.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        applyToolbarWebViewFileAccessLocks(settings);
        this.binding.webLayout.setWebViewClient(new AnonymousClass1());
        this.binding.webLayout.getSettings().setDomStorageEnabled(true);
        PgItineraryWebViewTheme.applyContentHeight(this.binding.webLayout, this.binding.webLayout.getResources().getDimensionPixelSize(R.dimen.dimen_140dp));
        if (isAllowedToolbarWebViewUrl(url)) {
            this.binding.webLayout.loadUrl(url);
        }
    }

    public final NativeInstrumentsToolbarBinding getBinding() {
        return this.binding;
    }

    public final CharSequence getMerchantName() {
        CharSequence text = this.binding.merchantName.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final boolean getShowAmountInfo() {
        return this.showAmountInfo;
    }

    public final void getSubScriptionAmountText(boolean isMandateView) {
        String string = AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()).toString();
        try {
            if (MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && !isMandateView) {
                string = AmountFormatUtils.priceWithDecimal("1");
            }
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails() != null) {
                String frequencyKey = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyKey();
                String subsType = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsType();
                String subsMaxAmount = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsMaxAmount();
                if (!TextUtils.isEmpty(frequencyKey) && !MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && Intrinsics.areEqual(subsType, "FIX")) {
                    Intrinsics.checkNotNull(frequencyKey);
                    if (StringsKt.contains((CharSequence) frequencyKey, (CharSequence) "Every", true) && Intrinsics.areEqual(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()), subsMaxAmount)) {
                        String str = "/";
                        try {
                            str = "/" + StringsKt.split$default((CharSequence) frequencyKey, new String[]{"Every"}, true, 0, 4, (Object) null).get(1);
                        } catch (PatternSyntaxException e10) {
                            e10.printStackTrace();
                        }
                        String str2 = str;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + str2);
                        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan(Typeface.SANS_SERIF);
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.8f), StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str2, 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
                        spannableStringBuilder.setSpan(customTypefaceSpan, StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str2, 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
                    }
                }
            }
            String string2 = getContext().getString(R.string.pg_header_payment_info, string);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            setTitleToolbarText(string2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final CharSequence getTotalAmount() {
        CharSequence text = this.binding.totalAmount.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final void hidePaymentAmountTitle() {
        this.binding.titleToolbar.setVisibility(8);
        this.binding.titleToolbarOffus.setVisibility(8);
        this.binding.amountInfo.setVisibility(8);
    }

    public final androidx.lifecycle.AfGFIA isAmountDrawableClicked() {
        return (androidx.lifecycle.AfGFIA) this.isAmountDrawableClicked.getValue();
    }

    public final void refreshLinkDescription() {
        bindLinkDescription();
    }

    public final void setAddAndPayTitle() {
        Context context;
        int i10;
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowAvailable(), "ADDANDPAY")) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            String string = context2.getString(R.string.pg_native_add_money_to_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setTitleToolbarText(string);
            return;
        }
        if (DirectPaymentBL.getInstance().isSingleInstrumentFlow()) {
            SDKUtility.setCartType();
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            String string2 = context3.getString(R.string.pg_paymode_title, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getBankCode(), MerchantBL.getMerchantInstance().getCardType());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            setTitleToolbarText(string2);
            return;
        }
        if (DirectPaymentBL.getInstance().isStaticQrFlow()) {
            context = getContext();
            Intrinsics.checkNotNull(context);
            i10 = R.string.pg_native_select_an_option_to_pay;
        } else {
            context = getContext();
            Intrinsics.checkNotNull(context);
            i10 = R.string.pg_select_emi_plan_for;
        }
        String string3 = context.getString(i10);
        Intrinsics.checkNotNull(string3);
        setTitleToolbarText(string3);
    }

    public final void setAppInvokeStatusAmount(String amountText) {
        this.binding.totalAmount.setText(amountText);
    }

    public final void setBackButtonVisibility(boolean visible) {
        if (visible) {
            ImageView imageView = this.binding.back;
            if (imageView != null) {
                ExtensionsKt.visible(imageView);
            }
            ImageView imageView2 = this.binding.backOffus;
            if (imageView2 != null) {
                ExtensionsKt.visible(imageView2);
                return;
            }
            return;
        }
        ImageView imageView3 = this.binding.back;
        if (imageView3 != null) {
            ExtensionsKt.gone(imageView3);
        }
        ImageView imageView4 = this.binding.backOffus;
        if (imageView4 != null) {
            ExtensionsKt.gone(imageView4);
        }
    }

    public final void setBackOnClickListener(final Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        ImageView imageView = this.binding.back;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.EY5bX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function.invoke();
                }
            });
        }
        ImageView imageView2 = this.binding.backOffus;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.Qq2TyU2J
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    function.invoke();
                }
            });
        }
    }

    public final void setBinding(NativeInstrumentsToolbarBinding nativeInstrumentsToolbarBinding) {
        Intrinsics.checkNotNullParameter(nativeInstrumentsToolbarBinding, "<set-?>");
        this.binding = nativeInstrumentsToolbarBinding;
    }

    public final void setMerchantName(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setMerchantName(value.toString());
    }

    public final void setShowAmountInfo(boolean z10) {
        this.showAmountInfo = z10;
    }

    public final void setTitleToolbarText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String headerLabelText = DirectPaymentBL.getInstance().getHeaderLabelText();
        if (TextUtils.isEmpty(headerLabelText) || !Intrinsics.areEqual(headerLabelText, SDKConstants.ONUS_ADD_MONEY_WALLET)) {
            this.binding.titleToolbar.setText(value);
            this.binding.titleToolbarOffus.setText(value);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        setMerchantName((CharSequence) context.getString(R.string.pg_add_money_wallet));
        TextView textView = this.binding.titleToolbar;
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        textView.setText(context2.getString(R.string.pg_add_money_header_payment_info, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount())));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0103  */
    public final void setToolbarValues(boolean isMandate) {
        setHeaderVisibility();
        setToolbarInfo();
        this.binding.totalAmount.setVisibility(8);
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            setMerchantName(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), MerchantBL.getMerchantInstance().getMerchantName()));
            getSubScriptionAmountText(isMandate);
            if (PaytmSDK.isSubsDetailAvailable()) {
                setAmountDeductInfoHeader();
            }
        } else {
            setMerchantName(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), MerchantBL.getMerchantInstance().getMerchantName()));
            this.binding.totalAmount.setText(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()));
            this.binding.totalAmount.setContentDescription(Html.fromHtml(getContext().getString(R.string.pg_rupees_amount, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()))));
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String string = context.getString(R.string.pg_header_payment_info, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setTitleToolbarText(string);
        }
        bindLinkDescription();
        updatePaymentTitleVisibility();
        FrameLayout merchantLogoBgOffus = this.binding.merchantLogoBgOffus;
        Intrinsics.checkNotNullExpressionValue(merchantLogoBgOffus, "merchantLogoBgOffus");
        ExtensionsKt.gone(merchantLogoBgOffus);
        String stringIfNotBlank = ExtensionsKt.getStringIfNotBlank(MerchantBL.getMerchantInstance().getMerchantLogoUrl());
        if (stringIfNotBlank != null) {
            FrameLayout merchantLogoBgOffus2 = this.binding.merchantLogoBgOffus;
            Intrinsics.checkNotNullExpressionValue(merchantLogoBgOffus2, "merchantLogoBgOffus");
            ExtensionsKt.invisible(merchantLogoBgOffus2);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(applicationContext), stringIfNotBlank, null, 2, null).gbFHS2(this.binding.merchantLogoOffus, new B7.RFQ3AA8() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentsToolbar$setToolbarValues$1$1
                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                    FrameLayout merchantLogoBgOffus3 = this.this$0.getBinding().merchantLogoBgOffus;
                    Intrinsics.checkNotNullExpressionValue(merchantLogoBgOffus3, "merchantLogoBgOffus");
                    ExtensionsKt.gone(merchantLogoBgOffus3);
                    ShimmerFrameLayout shimmerLogoView = this.this$0.getBinding().shimmerLogoView;
                    Intrinsics.checkNotNullExpressionValue(shimmerLogoView, "shimmerLogoView");
                    ExtensionsKt.stopAnimation(shimmerLogoView);
                }

                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
                    FrameLayout merchantLogoBgOffus3 = this.this$0.getBinding().merchantLogoBgOffus;
                    Intrinsics.checkNotNullExpressionValue(merchantLogoBgOffus3, "merchantLogoBgOffus");
                    ExtensionsKt.visible(merchantLogoBgOffus3);
                    ShimmerFrameLayout shimmerLogoView = this.this$0.getBinding().shimmerLogoView;
                    Intrinsics.checkNotNullExpressionValue(shimmerLogoView, "shimmerLogoView");
                    ExtensionsKt.stopAnimation(shimmerLogoView);
                }
            }) == null) {
                ShimmerFrameLayout shimmerLogoView = this.binding.shimmerLogoView;
                Intrinsics.checkNotNullExpressionValue(shimmerLogoView, "shimmerLogoView");
                ExtensionsKt.stopAnimation(shimmerLogoView);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            ShimmerFrameLayout shimmerLogoView2 = this.binding.shimmerLogoView;
            Intrinsics.checkNotNullExpressionValue(shimmerLogoView2, "shimmerLogoView");
            ExtensionsKt.stopAnimation(shimmerLogoView2);
            Unit unit2 = Unit.INSTANCE;
        }
        ShimmerFrameLayout shimmerView = this.binding.shimmerView;
        Intrinsics.checkNotNullExpressionValue(shimmerView, "shimmerView");
        ExtensionsKt.stopAnimation(shimmerView);
    }

    public final void setTotalAmount(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.totalAmount.setText(value);
    }

    public final void setViewsForEnterAmountScreen() {
        this.binding.titleToolbar.setVisibility(8);
        this.binding.titleToolbarOffus.setVisibility(8);
        this.binding.totalAmount.setVisibility(8);
        this.binding.linkDescription.setVisibility(0);
    }

    public final void viewAccessibilityFocus() {
        this.binding.titleToolbar.sendAccessibilityEvent(8);
        this.binding.titleToolbarOffus.sendAccessibilityEvent(8);
    }

    public final void setMerchantName(String merchantName) {
        this.binding.merchantName.setText(merchantName);
        this.binding.merchantNameOffus.setText(merchantName);
    }
}
