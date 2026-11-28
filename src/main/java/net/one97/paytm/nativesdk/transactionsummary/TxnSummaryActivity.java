package net.one97.paytm.nativesdk.transactionsummary;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.VI3TfJlk;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DateFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.Details;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.SubscriptionDetailsInfo;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;
import net.one97.paytm.nativesdk.databinding.LayoutSubscriptionPaymentStatusBinding;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transactionsummary.model.Body;
import net.one97.paytm.nativesdk.transactionsummary.model.Head;
import net.one97.paytm.nativesdk.transactionsummary.model.SubsPaymentInstDetails;
import net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.util.ShimmerFrameLayout;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\u0012\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u001e\u0010 \u001a\u00020!*\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\u0012J\u0012\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010%\u001a\u00020\u0012H\u0002J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010'\u001a\u00020\u000bH\u0002J\b\u0010(\u001a\u00020\u000bH\u0002J\b\u0010)\u001a\u00020\u000bH\u0002J\b\u0010*\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/TxnSummaryActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/ThemedPaytmActivity;", "<init>", "()V", "mTxnStatusResponse", "Lnet/one97/paytm/nativesdk/transactionsummary/model/TxnSummaryResponse;", "vModel", "Lnet/one97/paytm/nativesdk/transactionsummary/TxnSummaryVM;", "binding", "Lnet/one97/paytm/nativesdk/databinding/LayoutSubscriptionPaymentStatusBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "closeSdk", "handlePassBookWidget", "paymentMode", "", "handleNextPaymentWidet", "nextPaymentValue", "handleFrequencyWidget", "frequencyValue", "registerObserver", "onBackPressed", "handleApiError", "handlePending", "response", "handleSuccess", "setOrderIdText", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;", "firstIndexofsubString", "", "sequence", "subSequence", "getFormatedDate", "timestamp", "handleFailText", "hideShimmer", "showShimmer", "hideSubsDetailWidget", "share", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TxnSummaryActivity extends ThemedPaytmActivity {
    private static final String TAG = "TxnSummaryActivity";
    private LayoutSubscriptionPaymentStatusBinding binding;
    private TxnSummaryResponse mTxnStatusResponse;
    private TxnSummaryVM vModel;
    public static final int $stable = 8;

    private final void closeSdk() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onTransactionResponse(null);
        }
        PayUtility.killBroadcast(this);
        finish();
    }

    private final String getFormatedDate(String timestamp) {
        Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTimeInMillis(Long.parseLong(timestamp));
        return DateFormat.format("dd-MM-yyyy hh:mm:ss", calendar).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleApiError() {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.ivPaymentStatusAsps.setImageDrawable(getResources().getDrawable(R.drawable.pending_themed));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.tvPaymentStatusAsps.setTextColor(SafeColors.color(this, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvStatusMessageAsps.setPadding(10, 50, 10, 50);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding5 = null;
        }
        layoutSubscriptionPaymentStatusBinding5.tvPaymentStatusAsps.setText(getString(R.string.pg_payment_pending_subscription));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding6;
        }
        layoutSubscriptionPaymentStatusBinding2.tvStatusMessageAsps.setBackgroundColor(SafeColors.color(this, Kc.AAnYcst.backgroundNoticeStrong, R.color.pg_background_notice_strong));
    }

    private final void handleFailText(TxnSummaryResponse response) {
        SubsPaymentInstDetails subsPaymentInstDetails;
        Body body;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.tvPaidSuccessfullyToMerchantAsps.setText(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), (response == null || (body = response.getBody()) == null) ? null : body.getMerchantName()));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.ivPaymentStatusAsps.setImageDrawable(getResources().getDrawable(R.drawable.ic_dismiss));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        ImageView imageView = layoutSubscriptionPaymentStatusBinding4.ivPaymentStatusAsps;
        int i10 = Kc.AAnYcst.textNegativeStrong;
        int i11 = R.color.pg_text_negative_strong;
        imageView.setColorFilter(SafeColors.color(this, i10, i11));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding5 = null;
        }
        layoutSubscriptionPaymentStatusBinding5.tvPaymentStatusAsps.setTextColor(SafeColors.color(this, i10, i11));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding6 = null;
        }
        layoutSubscriptionPaymentStatusBinding6.tvPaymentStatusAsps.setText(getString(R.string.pg_payment_failed_subscription));
        setOrderIdText(response != null ? response.getBody() : null);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding7 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding7 = null;
        }
        TextView textView = layoutSubscriptionPaymentStatusBinding7.tvStatusMessageAsps;
        Body body2 = response.getBody();
        textView.setText(body2 != null ? body2.getRespMsg() : null);
        Head head = response.getHead();
        Intrinsics.checkNotNull(head);
        String dateinMonthName = DateFormatUtils.formatDateinMonthName(head.getTimestamp());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding8 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding8 = null;
        }
        layoutSubscriptionPaymentStatusBinding8.tvDateTimeAsps.setText(dateinMonthName);
        Body body3 = response.getBody();
        handlePassBookWidget((body3 == null || (subsPaymentInstDetails = body3.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails.getPaymentMode());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding9 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding9;
        }
        layoutSubscriptionPaymentStatusBinding2.parentView.setVisibility(0);
    }

    private final void handleFrequencyWidget(String frequencyValue) {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = null;
        if (frequencyValue == null || frequencyValue.length() == 0) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding2 = null;
            }
            layoutSubscriptionPaymentStatusBinding2.tvSubscriptionFrequencyAsps.setVisibility(8);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding3;
            }
            layoutSubscriptionPaymentStatusBinding.tvSubscriptionAmountAsps.setVisibility(8);
            return;
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvSubscriptionFrequencyAsps.setText(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyKey());
        String str = "₹ " + DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue();
        if (!Intrinsics.areEqual(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getSubsType(), SDKConstants.PG_SUBS_TYPE_VARIABLE)) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding5;
            }
            layoutSubscriptionPaymentStatusBinding.tvSubscriptionAmountAsps.setText(str);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("upto " + str);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.7f), 0, 4, 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) str, "₹", 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
        if (Build.VERSION.SDK_INT >= 28) {
            AAnYcst.eszJ2B0a();
            spannableStringBuilder.setSpan(MY3jR.eszJ2B0a(Typeface.SANS_SERIF), StringsKt.indexOf$default((CharSequence) str, "₹", 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.setSpan(new TypefaceSpan("sans-serif-medium"), StringsKt.indexOf$default((CharSequence) str, "₹", 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding6;
        }
        layoutSubscriptionPaymentStatusBinding.tvSubscriptionAmountAsps.setText(spannableStringBuilder);
    }

    private final void handleNextPaymentWidet(String nextPaymentValue) {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = null;
        if (nextPaymentValue == null || nextPaymentValue.length() == 0) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding2 = null;
            }
            layoutSubscriptionPaymentStatusBinding2.tvNextPaymentDueOnAsps.setVisibility(8);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding3;
            }
            layoutSubscriptionPaymentStatusBinding.tvNextPaymentDateAsps.setVisibility(8);
            return;
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvNextPaymentDueOnAsps.setText(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getNextPaymentKey());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding5;
        }
        layoutSubscriptionPaymentStatusBinding.tvNextPaymentDateAsps.setText(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getNextPaymentValue());
    }

    private final void handlePassBookWidget(String paymentMode) {
        if (paymentMode == null || paymentMode.length() == 0) {
            return;
        }
        if (paymentMode.equals("PPI") || paymentMode.equals("PPBL")) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
            if (layoutSubscriptionPaymentStatusBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding = null;
            }
            layoutSubscriptionPaymentStatusBinding.tvViewPassbookTitleAsps.setVisibility(0);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding3 = null;
            }
            layoutSubscriptionPaymentStatusBinding3.ivPassbookForwardAsps.setVisibility(0);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding4 = null;
            }
            layoutSubscriptionPaymentStatusBinding4.ivPassbokAsps.setVisibility(0);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding5;
            }
            layoutSubscriptionPaymentStatusBinding2.vBalanceDividerAsps.setVisibility(0);
        }
    }

    private final void handlePending(TxnSummaryResponse response) {
        Body body;
        Body body2;
        SubsPaymentInstDetails subsPaymentInstDetails;
        Body body3;
        Body body4;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.ivPaymentStatusAsps.setImageDrawable(getResources().getDrawable(R.drawable.pending_themed));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.tvPaymentStatusAsps.setTextColor(SafeColors.color(this, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvAmountPaidAsps.setText("₹ " + ((response == null || (body4 = response.getBody()) == null) ? null : body4.getLastOrderAmount()));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding5 = null;
        }
        layoutSubscriptionPaymentStatusBinding5.tvStatusMessageAsps.setPadding(10, 50, 10, 50);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding6 = null;
        }
        layoutSubscriptionPaymentStatusBinding6.tvPaymentStatusAsps.setText(getString(R.string.pg_payment_pending_subscription));
        setOrderIdText(response != null ? response.getBody() : null);
        Head head = response != null ? response.getHead() : null;
        Intrinsics.checkNotNull(head);
        String timestamp = head.getTimestamp();
        if (((response == null || (body3 = response.getBody()) == null) ? null : body3.getRespMsg()) == null) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding7 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding7 = null;
            }
            layoutSubscriptionPaymentStatusBinding7.tvStatusMessageAsps.setText(getResources().getString(R.string.pg_subs_pending_text));
        } else {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding8 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding8 = null;
            }
            layoutSubscriptionPaymentStatusBinding8.tvStatusMessageAsps.setText((response == null || (body = response.getBody()) == null) ? null : body.getRespMsg());
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding9 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding9 = null;
        }
        layoutSubscriptionPaymentStatusBinding9.tvStatusMessageAsps.setBackgroundColor(SafeColors.color(this, Kc.AAnYcst.backgroundNoticeStrong, R.color.pg_background_notice_strong));
        String dateinMonthName = DateFormatUtils.formatDateinMonthName(timestamp);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding10 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding10 = null;
        }
        layoutSubscriptionPaymentStatusBinding10.tvDateTimeAsps.setText(dateinMonthName);
        handlePassBookWidget((response == null || (body2 = response.getBody()) == null || (subsPaymentInstDetails = body2.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails.getPaymentMode());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding11 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding11;
        }
        layoutSubscriptionPaymentStatusBinding2.parentView.setVisibility(0);
    }

    private final void handleSuccess(TxnSummaryResponse response) {
        String lastOrderCreationDate;
        Body body;
        SubsPaymentInstDetails subsPaymentInstDetails;
        Body body2;
        Body body3;
        Body body4;
        Body body5;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.ivPaymentStatusAsps.setImageDrawable(getResources().getDrawable(R.drawable.success_themed));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.tvPaymentStatusAsps.setText(getString(R.string.pg_subscription_payment_success));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvAmountPaidAsps.setText("₹ " + ((response == null || (body5 = response.getBody()) == null) ? null : body5.getLastOrderAmount()));
        setOrderIdText(response != null ? response.getBody() : null);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding5 = null;
        }
        layoutSubscriptionPaymentStatusBinding5.tvPaidSuccessfullyToMerchantAsps.setText(ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), (response == null || (body4 = response.getBody()) == null) ? null : body4.getMerchantName()));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding6 = null;
        }
        TextView textView = layoutSubscriptionPaymentStatusBinding6.tvStatusMessageAsps;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.pg_paid_succ_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{ExtensionsKt.getSafeString(DirectPaymentBL.getInstance().getUltimateBenificiaryName(), (response == null || (body3 = response.getBody()) == null) ? null : body3.getMerchantName())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        if (response == null || (body2 = response.getBody()) == null || (lastOrderCreationDate = body2.getLastOrderCreationDate()) == null) {
            lastOrderCreationDate = "";
        }
        if (TextUtils.isEmpty(lastOrderCreationDate)) {
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding7 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding7 = null;
            }
            layoutSubscriptionPaymentStatusBinding7.tvDateTimeAsps.setVisibility(8);
        } else {
            String dateinMonthName = DateFormatUtils.formatDateinMonthName(lastOrderCreationDate);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding8 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding8 = null;
            }
            layoutSubscriptionPaymentStatusBinding8.tvDateTimeAsps.setText(dateinMonthName);
        }
        handlePassBookWidget((response == null || (body = response.getBody()) == null || (subsPaymentInstDetails = body.getSubsPaymentInstDetails()) == null) ? null : subsPaymentInstDetails.getPaymentMode());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding9 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding9;
        }
        layoutSubscriptionPaymentStatusBinding2.parentView.setVisibility(0);
    }

    private final void hideShimmer() {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.shimmerView.stopShimmerAnimation();
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding3;
        }
        layoutSubscriptionPaymentStatusBinding2.shimmerView.setVisibility(8);
    }

    private final void hideSubsDetailWidget() {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.tvSubscriptionDetailsAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.vSubscriptionDetailsAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding4 = null;
        }
        layoutSubscriptionPaymentStatusBinding4.tvSubscriptionDetailsAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding5 = null;
        }
        layoutSubscriptionPaymentStatusBinding5.tvSubscriptionFrequencyAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding6 = null;
        }
        layoutSubscriptionPaymentStatusBinding6.tvSubscriptionAmountAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding7 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding7 = null;
        }
        layoutSubscriptionPaymentStatusBinding7.tvNextPaymentDueOnAsps.setVisibility(8);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding8 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding8;
        }
        layoutSubscriptionPaymentStatusBinding2.tvNextPaymentDateAsps.setVisibility(8);
    }

    private final void initUI() {
        SubscriptionDetailsInfo subscriptionDetailsInfo;
        Details details;
        SubscriptionDetailsInfo subscriptionDetailsInfo2;
        Details details2;
        net.one97.paytm.nativesdk.common.model.Body body;
        MerchantDetails merchantDetails;
        net.one97.paytm.nativesdk.common.model.Body body2;
        MerchantDetails merchantDetails2;
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = null;
        String merchantLogo = (cjPayMethodResponse == null || (body2 = cjPayMethodResponse.getBody()) == null || (merchantDetails2 = body2.getMerchantDetails()) == null) ? null : merchantDetails2.getMerchantLogo();
        String ultimateBenificiaryName = DirectPaymentBL.getInstance().getUltimateBenificiaryName();
        CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        String safeString = ExtensionsKt.getSafeString(ultimateBenificiaryName, (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantDetails = body.getMerchantDetails()) == null) ? null : merchantDetails.getMerchantNameRegional());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding2 = null;
        }
        layoutSubscriptionPaymentStatusBinding2.tvPaidSuccessfullyToMerchantAsps.setText(safeString);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding3 = null;
        }
        layoutSubscriptionPaymentStatusBinding3.tvOrderIdAsps.setText(getString(R.string.pg_native_order_id, merchantInstance.getOrderId()));
        LogUtility.d("TXNSummary", "mer logo=" + merchantLogo);
        if (TextUtils.isEmpty(merchantLogo)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context baseContext = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(baseContext), merchantLogo, null, 2, null);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding4 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, layoutSubscriptionPaymentStatusBinding4.ivMerchantLogoAsps, null, 2, null);
        } else {
            VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
            Context baseContext2 = getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext2, "getBaseContext(...)");
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(baseContext2), merchantLogo, null, 2, null);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding5 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding5 = null;
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2, layoutSubscriptionPaymentStatusBinding5.ivMerchantLogoAsps, null, 2, null);
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding6 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding6 = null;
        }
        layoutSubscriptionPaymentStatusBinding6.tvAmountPaidAsps.setText("₹ " + MerchantBL.getMerchantInstance().getAmount());
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding7 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding7 = null;
        }
        layoutSubscriptionPaymentStatusBinding7.tvSubscriptionDetailsAsps.setText(SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_SUBS_DETAILS, getString(R.string.pg_subscription_details)));
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding8 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding8 = null;
        }
        ViewKeyboardUtils.setPaytmHeaderLogo(layoutSubscriptionPaymentStatusBinding8.ivPaytmLogoAsps);
        CJPayMethodResponse cjPayMethodResponse3 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        if ((cjPayMethodResponse3 != null ? cjPayMethodResponse3.getBody() : null) != null) {
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails() == null) {
                hideSubsDetailWidget();
            } else if (TextUtils.isEmpty(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getFrequencyValue()) && TextUtils.isEmpty(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().getDetails().getNextPaymentValue())) {
                hideSubsDetailWidget();
            } else {
                net.one97.paytm.nativesdk.common.model.Body body3 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody();
                handleFrequencyWidget((body3 == null || (subscriptionDetailsInfo2 = body3.getSubscriptionDetailsInfo()) == null || (details2 = subscriptionDetailsInfo2.getDetails()) == null) ? null : details2.getFrequencyValue());
                net.one97.paytm.nativesdk.common.model.Body body4 = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody();
                handleNextPaymentWidet((body4 == null || (subscriptionDetailsInfo = body4.getSubscriptionDetailsInfo()) == null || (details = subscriptionDetailsInfo.getDetails()) == null) ? null : details.getNextPaymentValue());
            }
        }
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding9 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding9 = null;
        }
        layoutSubscriptionPaymentStatusBinding9.ivPassbookForwardAsps.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transactionsummary.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TxnSummaryActivity.initUI$lambda$1(this.njNibPNp, view);
            }
        });
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding10 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding10 = null;
        }
        layoutSubscriptionPaymentStatusBinding10.tvViewPassbookTitleAsps.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transactionsummary.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TxnSummaryActivity.initUI$lambda$2(this.njNibPNp, view);
            }
        });
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding11 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding11 = null;
        }
        layoutSubscriptionPaymentStatusBinding11.tvNeedHelpTitleAsps.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transactionsummary.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TxnSummaryActivity.initUI$lambda$3(this.njNibPNp, view);
            }
        });
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding12 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding12 = null;
        }
        layoutSubscriptionPaymentStatusBinding12.ivBackArrowAsps.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transactionsummary.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TxnSummaryActivity.initUI$lambda$4(this.njNibPNp, view);
            }
        });
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding13 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding13;
        }
        layoutSubscriptionPaymentStatusBinding.ivShareIconAsps.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.transactionsummary.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.share();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$1(TxnSummaryActivity txnSummaryActivity, View view) {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = txnSummaryActivity.binding;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.tvViewPassbookTitleAsps.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$2(TxnSummaryActivity txnSummaryActivity, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uri = Uri.parse("paytmmp://cash_wallet");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.appendQueryParameter("featuretype", "cash_ledger");
        intent.setData(builderBuildUpon.build());
        txnSummaryActivity.startActivityForResult(intent, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$3(TxnSummaryActivity txnSummaryActivity, View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uri = Uri.parse("paytmmp://contactus");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        intent.setData(uri);
        txnSummaryActivity.startActivityForResult(intent, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$4(TxnSummaryActivity txnSummaryActivity, View view) {
        txnSummaryActivity.onBackPressed();
        txnSummaryActivity.closeSdk();
    }

    private final void registerObserver() {
        TxnSummaryVM txnSummaryVM = this.vModel;
        TxnSummaryVM txnSummaryVM2 = null;
        if (txnSummaryVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
            txnSummaryVM = null;
        }
        AfGFIA loaderVisibilty = txnSummaryVM.getLoaderVisibilty();
        if (loaderVisibilty != null) {
            loaderVisibilty.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.transactionsummary.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    TxnSummaryActivity.registerObserver$lambda$6(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        TxnSummaryVM txnSummaryVM3 = this.vModel;
        if (txnSummaryVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
            txnSummaryVM3 = null;
        }
        AfGFIA responseTxnSummary = txnSummaryVM3.getResponseTxnSummary();
        if (responseTxnSummary != null) {
            responseTxnSummary.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.transactionsummary.LNd998w
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    TxnSummaryActivity.registerObserver$lambda$7(this.njNibPNp, (TxnSummaryResponse) obj);
                }
            });
        }
        TxnSummaryVM txnSummaryVM4 = this.vModel;
        if (txnSummaryVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vModel");
        } else {
            txnSummaryVM2 = txnSummaryVM4;
        }
        AfGFIA hasErrorOccured = txnSummaryVM2.getHasErrorOccured();
        if (hasErrorOccured != null) {
            hasErrorOccured.observe(this, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.transactionsummary.N1vNRFSd
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.handleApiError();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$6(TxnSummaryActivity txnSummaryActivity, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            txnSummaryActivity.showShimmer();
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            txnSummaryActivity.hideShimmer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r0.equals("CLOSED") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (r0.equals("CONFIRMED") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if (r0.equals("ACTIVE") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        if (r0.equals("INIT") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        if (r0.equals("AUTHORIZATION_FAILED") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        if (r0.equals("IN_AUTHORIZATION") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        r2.handlePending(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
    
        if (r0.equals("EXPIRED") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0063, code lost:
    
        if (r0.equals("AUTHORIZED") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        r2.handleSuccess(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006f, code lost:
    
        if (r0.equals("REJECT") == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0072, code lost:
    
        r2.handleFailText(r3);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void registerObserver$lambda$7(net.one97.paytm.nativesdk.transactionsummary.TxnSummaryActivity r2, net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse r3) {
        /*
            r2.mTxnStatusResponse = r3
            if (r3 == 0) goto Lf
            net.one97.paytm.nativesdk.transactionsummary.model.Body r0 = r3.getBody()
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getStatus()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L76
            int r1 = r0.hashCode()
            switch(r1) {
                case -1881380961: goto L69;
                case -1015619173: goto L5d;
                case -591252731: goto L54;
                case -337088833: goto L47;
                case -330094877: goto L3e;
                case 2252048: goto L35;
                case 1925346054: goto L2c;
                case 1982485311: goto L23;
                case 1990776172: goto L1a;
                default: goto L19;
            }
        L19:
            goto L76
        L1a:
            java.lang.String r1 = "CLOSED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L76
        L23:
            java.lang.String r1 = "CONFIRMED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L76
        L2c:
            java.lang.String r1 = "ACTIVE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L76
        L35:
            java.lang.String r1 = "INIT"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L50
            goto L76
        L3e:
            java.lang.String r1 = "AUTHORIZATION_FAILED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L76
        L47:
            java.lang.String r1 = "IN_AUTHORIZATION"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L50
            goto L76
        L50:
            r2.handlePending(r3)
            return
        L54:
            java.lang.String r1 = "EXPIRED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L76
        L5d:
            java.lang.String r1 = "AUTHORIZED"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L76
        L65:
            r2.handleSuccess(r3)
            return
        L69:
            java.lang.String r1 = "REJECT"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            goto L76
        L72:
            r2.handleFailText(r3)
            return
        L76:
            r2.handlePending(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.transactionsummary.TxnSummaryActivity.registerObserver$lambda$7(net.one97.paytm.nativesdk.transactionsummary.TxnSummaryActivity, net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse):void");
    }

    private final void setOrderIdText(Body body) {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = null;
        String orderId = body != null ? body.getOrderId() : null;
        String string = getString(R.string.pg_native_order_id, orderId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer numValueOf = orderId != null ? Integer.valueOf(StringsKt.indexOf$default((CharSequence) string, orderId, 0, false, 6, (Object) null)) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        StyleSpan styleSpan = new StyleSpan(1);
        Intrinsics.checkNotNull(orderId);
        spannableStringBuilder.setSpan(styleSpan, StringsKt.indexOf$default((CharSequence) string, orderId, 0, false, 6, (Object) null), spannableStringBuilder.length(), 33);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding = layoutSubscriptionPaymentStatusBinding2;
        }
        layoutSubscriptionPaymentStatusBinding.tvOrderIdAsps.setText(spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void share() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
            if (layoutSubscriptionPaymentStatusBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding = null;
            }
            int width = layoutSubscriptionPaymentStatusBinding.shareView.getWidth();
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding2 = null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, layoutSubscriptionPaymentStatusBinding2.shareView.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding3 = null;
            }
            layoutSubscriptionPaymentStatusBinding3.shareView.draw(canvas);
            String strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), bitmapCreateBitmap, getString(R.string.pg_title), (String) null);
            if (strInsertImage == null) {
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(strInsertImage));
            LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding4 = this.binding;
            if (layoutSubscriptionPaymentStatusBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutSubscriptionPaymentStatusBinding4 = null;
            }
            intent.putExtra("android.intent.extra.TEXT", layoutSubscriptionPaymentStatusBinding4.tvStatusMessageAsps.getText().toString());
            Intent intentCreateChooser = Intent.createChooser(intent, null);
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                Toast.makeText(this, getString(R.string.pg_no_share_app_found), 1).show();
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private final void showShimmer() {
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding = this.binding;
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding2 = null;
        if (layoutSubscriptionPaymentStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            layoutSubscriptionPaymentStatusBinding = null;
        }
        layoutSubscriptionPaymentStatusBinding.shimmerView.setVisibility(0);
        LayoutSubscriptionPaymentStatusBinding layoutSubscriptionPaymentStatusBinding3 = this.binding;
        if (layoutSubscriptionPaymentStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutSubscriptionPaymentStatusBinding2 = layoutSubscriptionPaymentStatusBinding3;
        }
        ShimmerFrameLayout shimmerView = layoutSubscriptionPaymentStatusBinding2.shimmerView;
        Intrinsics.checkNotNullExpressionValue(shimmerView, "shimmerView");
        ExtensionsKt.startAnimation(shimmerView);
    }

    public final int firstIndexofsubString(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNull(str2);
        int length = str2.length();
        Intrinsics.checkNotNull(str3);
        return length - str3.length();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        closeSdk();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        VI3TfJlk vI3TfJlkZPJpxWz = androidx.databinding.W7Cnq5.zPJpxWz(this, R.layout.layout_subscription_payment_status);
        Intrinsics.checkNotNull(vI3TfJlkZPJpxWz, "null cannot be cast to non-null type net.one97.paytm.nativesdk.databinding.LayoutSubscriptionPaymentStatusBinding");
        this.binding = (LayoutSubscriptionPaymentStatusBinding) vI3TfJlkZPJpxWz;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        this.vModel = (TxnSummaryVM) new KpPYc30(this, new ViewModelFactory(application, NativeSDKRepository.INSTANCE.getInstance())).eszJ2B0a(TxnSummaryVM.class);
        registerObserver();
        initUI();
    }
}
