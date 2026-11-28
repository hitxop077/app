package net.one97.paytm.nativesdk.common.helpers;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.android.volley.VolleyError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.common.model.SuperCashOffer;
import net.one97.paytm.nativesdk.common.model.SuperCashOfferResponse;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/SuperCashHelper;", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "superCashListener", "Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;)V", "superCashOffer", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer;", "payModeOffer", "", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$PayModeOffer;", "isShowOfferAvailable", "", "isOfferFetched", "lastTimeClicked", "", "getLastTimeClicked", "()J", "setLastTimeClicked", "(J)V", "defaultInterval", "", "getDefaultInterval", "()I", "fetchSuperCashOffer", "", "callFetchSuperCashOfferApi", "getSuperCashOffer", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;", "getOffer", "getTermsSpannableString", "Landroid/text/SpannableString;", SFMiYa.URL_TYPE_MAIN, "", "link", "openTermsAndConditionBottomSheet", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuperCashHelper {
    private final int defaultInterval;
    private boolean isOfferFetched;
    private boolean isShowOfferAvailable;
    private long lastTimeClicked;
    private ChargesAndOfferDetailView.ChargesAndOfferDataListener listener;
    private List<SuperCashOffer.PayModeOffer> payModeOffer;
    private OfferHelper.OnOfferCallback superCashListener;
    private SuperCashOffer superCashOffer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/SuperCashHelper$Companion;", "", "<init>", "()V", "isOfferApplicable", "", SDKConstants.PAY_METHOD, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isOfferApplicable(String payMethod) {
            Intrinsics.checkNotNullParameter(payMethod, "payMethod");
            if ((PaymentModeUtils.isWalletPaymode(payMethod) && DirectPaymentBL.getInstance().isReactivationFlow()) || DirectPaymentBL.getInstance().getSuperCashOffer() == null || Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowBankOffer(), "HYBRID")) {
                return false;
            }
            if (DirectPaymentBL.getInstance().isPGOverlayFlow() && DirectPaymentBL.getInstance().storeCashRedeemPointsAvailable()) {
                return false;
            }
            return !Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowBankOffer(), "ADDANDPAY") || PaymentModeUtils.isWalletPaymode(payMethod);
        }

        private Companion() {
        }
    }

    public SuperCashHelper(ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, OfferHelper.OnOfferCallback superCashListener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(superCashListener, "superCashListener");
        this.listener = listener;
        this.superCashListener = superCashListener;
        this.defaultInterval = 1000;
        this.superCashOffer = DirectPaymentBL.getInstance().getSuperCashOffer();
    }

    private final void callFetchSuperCashOfferApi() {
        NativeSDKRepository.INSTANCE.getInstance().applySuperCashOffer(this.listener.getPayMethod(), new NativeSDKRepository.Callback<SuperCashOfferResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.SuperCashHelper.callFetchSuperCashOfferApi.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, SuperCashOfferResponse errorInfo) {
                SuperCashHelper.this.superCashListener.onError();
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(SuperCashOfferResponse response) {
                SuperCashOfferResponse.Body body;
                SuperCashHelper.this.isOfferFetched = true;
                if (((response == null || (body = response.getBody()) == null) ? null : body.getPayModeOffer()) == null) {
                    SuperCashHelper.this.superCashListener.onError();
                    return;
                }
                SuperCashHelper superCashHelper = SuperCashHelper.this;
                SuperCashOfferResponse.Body body2 = response.getBody();
                Intrinsics.checkNotNull(body2);
                superCashHelper.payModeOffer = body2.getPayModeOffer();
                SuperCashHelper.this.superCashListener.onSuccessSuperCashOffer(SuperCashHelper.this.getSuperCashOffer());
            }
        });
    }

    private final SuperCashOffer.Offer getOffer(List<SuperCashOffer.PayModeOffer> payModeOffer) {
        List<SuperCashOffer.Offer> offers;
        if (payModeOffer == null) {
            return null;
        }
        for (SuperCashOffer.PayModeOffer payModeOffer2 : payModeOffer) {
            if (Intrinsics.areEqual(payModeOffer2.getPayMode(), this.listener.getPayMethod()) && (offers = payModeOffer2.getOffers()) != null && (!offers.isEmpty())) {
                return payModeOffer2.getOffers().get(0);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SuperCashOffer.Offer getSuperCashOffer() {
        SuperCashOffer.Offer offer = getOffer(this.payModeOffer);
        if (offer != null) {
            return offer;
        }
        SuperCashOffer superCashOffer = this.superCashOffer;
        return getOffer(superCashOffer != null ? superCashOffer.getSuperCashPayModes() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openTermsAndConditionBottomSheet(String link) {
        H5BottomSheet h5BottomSheet = new H5BottomSheet(new H5BottomSheet.OnCloseListener() { // from class: net.one97.paytm.nativesdk.common.helpers.SuperCashHelper$openTermsAndConditionBottomSheet$h5Bsheet$1
            @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet.OnCloseListener
            public void onClosed() {
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString(SDKConstants.WEB_VIEW_URL, link);
        h5BottomSheet.setArguments(bundle);
        Context context = this.listener.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        h5BottomSheet.show(supportFragmentManager, "tAndCSheet");
    }

    public final void fetchSuperCashOffer() {
        this.isShowOfferAvailable = false;
        if (this.superCashOffer == null) {
            this.superCashListener.onSuccessSuperCashOffer(null);
            return;
        }
        SuperCashOffer.Offer superCashOffer = getSuperCashOffer();
        if (superCashOffer != null) {
            this.isShowOfferAvailable = true;
        }
        if (this.isOfferFetched || superCashOffer != null) {
            this.superCashListener.onSuccessSuperCashOffer(superCashOffer);
            return;
        }
        SuperCashOffer superCashOffer2 = this.superCashOffer;
        if (superCashOffer2 == null || superCashOffer2.getFetchSuperCashOffers()) {
            callFetchSuperCashOfferApi();
        } else {
            this.superCashListener.onSuccessSuperCashOffer(null);
        }
    }

    public final int getDefaultInterval() {
        return this.defaultInterval;
    }

    public final long getLastTimeClicked() {
        return this.lastTimeClicked;
    }

    public final SpannableString getTermsSpannableString(String main, final String link) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(link, "link");
        String str = main + " " + SDKConstants.GA_KEY_T_N_C;
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, SDKConstants.GA_KEY_T_N_C, 0, false, 6, (Object) null);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: net.one97.paytm.nativesdk.common.helpers.SuperCashHelper.getTermsSpannableString.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (System.currentTimeMillis() - SuperCashHelper.this.getLastTimeClicked() < SuperCashHelper.this.getDefaultInterval()) {
                    return;
                }
                SuperCashHelper.this.setLastTimeClicked(System.currentTimeMillis());
                SuperCashHelper.this.openTermsAndConditionBottomSheet(link);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                ds2.setColor(ds2.linkColor);
                ds2.setUnderlineText(false);
            }
        };
        int i10 = iIndexOf$default + 3;
        spannableString.setSpan(clickableSpan, iIndexOf$default, i10, 33);
        spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.listener.getContext(), Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium)), iIndexOf$default, i10, 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: isShowOfferAvailable, reason: from getter */
    public final boolean getIsShowOfferAvailable() {
        return this.isShowOfferAvailable;
    }

    public final void setLastTimeClicked(long j10) {
        this.lastTimeClicked = j10;
    }
}
