package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import easypay.manager.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.listeners.OnKfsClickListener;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.FeesAndDiscountBottomView;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\t\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\rH\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0017H\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J5\u00103\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u00020\rH\u0007¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0007¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u000105H\u0007¢\u0006\u0004\b8\u00109J;\u0010A\u001a\u00020@2\b\u0010:\u001a\u0004\u0018\u00010\u00062\u0006\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020\r2\u0006\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020\rH\u0007¢\u0006\u0004\bA\u0010BJ'\u0010G\u001a\u00020F2\u0006\u0010C\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bG\u0010HJ1\u0010M\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00172\b\u0010L\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020/2\b\u0010O\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010RH\u0007¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u00020\b2\u0006\u0010U\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\bZ\u0010[J#\u0010_\u001a\u00020\b*\b\u0012\u0004\u0012\u00020]0\\2\b\u0010^\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b_\u0010`J#\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010a\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0004\bc\u0010dR\u0014\u0010e\u001a\u00020/8\u0002X\u0082T¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006i"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/ViewKeyboardUtils;", "", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/content/Context;", "context", "", "hideKeyboard", "(Landroid/view/View;Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "", "(Landroid/app/Activity;)Z", "Landroid/widget/EditText;", "showKeyboard", "(Landroid/widget/EditText;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "startAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "stopAnimation", "", "value", "convertDpToPixel", "(Landroid/content/Context;I)I", "dps", "dpToPixel", "(ILandroid/content/Context;)I", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setMargins", "(Landroid/view/View;IIII)V", "isVisible", "setViewVisible", "(Z)I", "editText", "length", "setEditTextMaxLength", "(Landroid/widget/EditText;I)V", "Landroid/widget/ImageView;", "imageView", "setPaytmHeaderLogo", "(Landroid/widget/ImageView;)V", "", "title", "errorMsg", "isWarning", "showErrorInSnackBar", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "Lnet/one97/paytm/nativesdk/common/view/FeesAndDiscountBottomView;", "getChargesAndOfferBottomView", "()Lnet/one97/paytm/nativesdk/common/view/FeesAndDiscountBottomView;", "setChargesAndOfferBottomView", "(Lnet/one97/paytm/nativesdk/common/view/FeesAndDiscountBottomView;)V", "mContext", Constants.EVENTS_BANK_NAME, "isOfferAvailable", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "upiEncouragementStripListener", "isAddMoneyVertical", "Landroid/text/SpannableString;", "getUPIEncouragementStripSpannable", "(Landroid/content/Context;Ljava/lang/String;ZLnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;Z)Landroid/text/SpannableString;", SDKConstants.KEY_SHOW_LENDING_CONSENT, "Lnet/one97/paytm/nativesdk/common/listeners/OnKfsClickListener;", "onKfsClickListener", "Landroid/text/SpannableStringBuilder;", "getKfsSpannableString", "(ZLandroid/content/Context;Lnet/one97/paytm/nativesdk/common/listeners/OnKfsClickListener;)Landroid/text/SpannableStringBuilder;", "Landroid/widget/TextView;", "tvDownTime", "backgroundColor", "message", "showDownTimeView", "(Landroid/content/Context;Landroid/widget/TextView;ILjava/lang/String;)V", "string", "getAccessibilityStringWithNumbers", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/appcompat/app/AppCompatActivity;", "dismissLoadingSheet", "(Landroidx/appcompat/app/AppCompatActivity;)V", "action", "sendKeyboardListenerBroadcast", "(Ljava/lang/String;Landroid/content/Context;)V", "scanForActivity", "(Landroid/content/Context;)Landroid/app/Activity;", "getActivity", "(Landroid/content/Context;)Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "position", "notifyItemChangeSafely", "(Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;Ljava/lang/Integer;)V", "channelCode", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingHelper;", "getOneClickHelper", "(Landroid/content/Context;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingHelper;", RkpDetection.RKP_TAG, "Ljava/lang/String;", "feesAndDiscountBottomView", "Lnet/one97/paytm/nativesdk/common/view/FeesAndDiscountBottomView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewKeyboardUtils {
    private static final String TAG = "ViewKeyboardUtils";
    private static FeesAndDiscountBottomView feesAndDiscountBottomView;
    public static final ViewKeyboardUtils INSTANCE = new ViewKeyboardUtils();
    public static final int $stable = 8;

    private ViewKeyboardUtils() {
    }

    @JvmStatic
    public static final int convertDpToPixel(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return (int) TypedValue.applyDimension(1, value, resources.getDisplayMetrics());
    }

    @JvmStatic
    public static final void dismissLoadingSheet(AppCompatActivity activity) {
        Object obj;
        Object next;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        List listOG3PNj = activity.getSupportFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        if (CollectionsKt.firstOrNull(listOG3PNj) != null) {
            List list = listOG3PNj;
            Iterator it2 = list.iterator();
            do {
                obj = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((Fragment) next) instanceof OneClickLoadingSheet));
            Fragment fragment = (Fragment) next;
            if (fragment != null) {
                ((OneClickLoadingSheet) fragment).dismissSheet();
            }
            for (Object obj2 : list) {
                if (((Fragment) obj2) instanceof TransactionProcessingBottomSheet) {
                    obj = obj2;
                    break;
                }
            }
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                ((TransactionProcessingBottomSheet) fragment2).dismiss();
            }
        }
    }

    @JvmStatic
    public static final int dpToPixel(int dps, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return (int) TypedValue.applyDimension(1, dps, resources.getDisplayMetrics());
    }

    @JvmStatic
    public static final String getAccessibilityStringWithNumbers(String string) {
        if (string == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < string.length(); i10++) {
            char cCharAt = string.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt + " ");
            } else {
                sb2.append(cCharAt);
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @JvmStatic
    public static final Context getActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof AppCompatActivity) {
            return context;
        }
        if (context instanceof ContextWrapper) {
            return ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @JvmStatic
    public static final FeesAndDiscountBottomView getChargesAndOfferBottomView() {
        return feesAndDiscountBottomView;
    }

    @JvmStatic
    public static final SpannableStringBuilder getKfsSpannableString(boolean showLendingConsent, final Context context, final OnKfsClickListener onKfsClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onKfsClickListener, "onKfsClickListener");
        String string = context.getString(R.string.pg_kfs_consent);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = showLendingConsent ? context.getString(R.string.pg_digital_lending_consent) : context.getString(R.string.pg_kfs_link_text);
        Intrinsics.checkNotNull(string2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils$getKfsSpannableString$clickLinkSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                onKfsClickListener.onKfsClicked();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                super.updateDrawState(ds2);
                ds2.setUnderlineText(true);
                ds2.setColor(SafeColors.color(context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            }
        }, 0, string2.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @JvmStatic
    public static final OneClickLoadingHelper getOneClickHelper(Context context, String channelCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.equals("VISA", channelCode, true)) {
            channelCode = SDKConstants.VISA_NEW;
        }
        OneClickLoadingHelper oneClickLoadingHelper = new OneClickLoadingHelper(context, CardEmiUtils.getCardImage(channelCode));
        oneClickLoadingHelper.start();
        return oneClickLoadingHelper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @JvmStatic
    public static final SpannableString getUPIEncouragementStripSpannable(Context mContext, String bankName, boolean isOfferAvailable, final UpiEncouragementStripListener upiEncouragementStripListener, boolean isAddMoneyVertical) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(upiEncouragementStripListener, "upiEncouragementStripListener");
        if (isAddMoneyVertical) {
            if (mContext == null || (string = mContext.getString(R.string.pg_cf_upi_strip_for_net_banking)) == null) {
                string = "";
            }
        } else if (isOfferAvailable) {
            if (mContext == null || (string = mContext.getString(R.string.pg_to_avail_offers_pay_using_upi)) == null) {
                string = "";
            }
        } else if (mContext != null) {
            int i10 = R.string.pg_your_account_is_already_linked;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(SDKConstants.Amount_KEY, Arrays.copyOf(new Object[]{bankName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            string = mContext.getString(i10, str);
            if (string == null) {
                string = "";
            }
        } else {
            string = "";
        }
        String str2 = (mContext == null || (string2 = mContext.getString(R.string.pg_click_here)) == null) ? "" : string2;
        String str3 = string + " " + str2;
        SpannableString spannableString = new SpannableString(str3);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, str2, 0, false, 6, (Object) null);
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils.getUPIEncouragementStripSpannable.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                long jCurrentTimeMillis = System.currentTimeMillis();
                SDKUtils sDKUtils = SDKUtils.INSTANCE;
                if (jCurrentTimeMillis - sDKUtils.getLastTimeClicked() < 1000) {
                    return;
                }
                sDKUtils.setLastTimeClicked(System.currentTimeMillis());
                upiEncouragementStripListener.onUpiPayOptionClicked();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                ds2.setColor(ds2.linkColor);
                ds2.setUnderlineText(false);
            }
        }, iIndexOf$default, str2.length() + iIndexOf$default, 33);
        Intrinsics.checkNotNull(mContext);
        spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(mContext, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium)), iIndexOf$default, str2.length() + iIndexOf$default, 33);
        return spannableString;
    }

    public static /* synthetic */ SpannableString getUPIEncouragementStripSpannable$default(Context context, String str, boolean z10, UpiEncouragementStripListener upiEncouragementStripListener, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        return getUPIEncouragementStripSpannable(context, str, z10, upiEncouragementStripListener, z11);
    }

    @JvmStatic
    public static final void hideKeyboard(View view, Context context) {
        if (view == null || context == null) {
            return;
        }
        try {
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null || !inputMethodManager.isAcceptingText()) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @JvmStatic
    public static final void notifyItemChangeSafely(RecyclerView.GU39Hcg gU39Hcg, Integer num) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<this>");
        if (num == null) {
            return;
        }
        try {
            gU39Hcg.notifyItemChanged(num.intValue());
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @JvmStatic
    public static final Activity scanForActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return scanForActivity(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    @JvmStatic
    public static final void sendKeyboardListenerBroadcast(String action, Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setAction(SDKConstants.KEY_KEYBOARD_LISTENER);
        intent.putExtra("action", action);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
    }

    @JvmStatic
    public static final void setChargesAndOfferBottomView(FeesAndDiscountBottomView view) {
        feesAndDiscountBottomView = view;
    }

    @JvmStatic
    public static final void setEditTextMaxLength(EditText editText, int length) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(length)});
    }

    @JvmStatic
    public static final void setMargins(View view, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(left, top, right, bottom);
            view.requestLayout();
        }
    }

    @JvmStatic
    public static final void setPaytmHeaderLogo(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if (!MerchantBL.getMerchantInstance().isOffus()) {
            imageView.setImageResource(R.drawable.native_paytm_header_logo);
        } else if (MerchantBL.getMerchantInstance().isPPblLogoEnabledForMerchant()) {
            imageView.setImageResource(R.drawable.ic_paytm_payments_bank_logo);
        } else {
            imageView.setImageResource(R.drawable.native_paytm_header_logo);
        }
    }

    @JvmStatic
    public static final int setViewVisible(boolean isVisible) {
        return isVisible ? 0 : 8;
    }

    @JvmStatic
    public static final void showDownTimeView(Context context, TextView tvDownTime, int backgroundColor, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tvDownTime, "tvDownTime");
        tvDownTime.setBackgroundColor(backgroundColor);
        tvDownTime.setPadding(convertDpToPixel(context, 9), convertDpToPixel(context, 4), convertDpToPixel(context, 8), convertDpToPixel(context, 4));
        tvDownTime.setTextSize(2, 12.0f);
        tvDownTime.setText(message);
        tvDownTime.setVisibility(0);
    }

    @JvmStatic
    public static final void showErrorInSnackBar(Context context, String title, String errorMsg, boolean isWarning) {
        if (context instanceof InstrumentActivity) {
            ((InstrumentActivity) context).showErrorMsg(title, errorMsg, "", isWarning);
        } else {
            Toast.makeText(context, errorMsg, 1).show();
        }
    }

    @JvmStatic
    public static final void showKeyboard(final EditText view) {
        if (view == null) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.IMpOqqn
            @Override // java.lang.Runnable
            public final void run() {
                ViewKeyboardUtils.showKeyboard$lambda$0(view);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showKeyboard$lambda$0(EditText editText) {
        editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, 0.0f, 0.0f, 0));
        editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 0.0f, 0.0f, 0));
        editText.setSelection(editText.getText().length());
    }

    @JvmStatic
    public static final void startAnimation(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    @JvmStatic
    public static final void stopAnimation(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.cancelAnimation();
        lottieAnimationView.setVisibility(8);
    }

    @JvmStatic
    public static final boolean hideKeyboard(Activity activity) {
        View currentFocus;
        if (activity == null) {
            return false;
        }
        Object systemService = activity.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return false;
        }
        return inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
