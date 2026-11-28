package net.one97.paytm.nativesdk.orflow.promo.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.CryptoIdUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.app.UpiWalletCallbackListener;
import net.one97.paytm.nativesdk.common.helpers.UpiWalletHelper;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfig;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfigInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.instruments.upicollect.models.VerifyVpaResponse;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.PromoUpiOnboardingHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\b2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00182\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J<\u0010(\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010'2#\u0010/\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\b0*¢\u0006\u0004\b(\u00100J\u0017\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010'¢\u0006\u0004\b2\u0010)J\u0017\u00104\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010'¢\u0006\u0004\b4\u0010)J-\u00108\u001a\u00020\u001e2\b\u00103\u001a\u0004\u0018\u00010'2\b\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u00107\u001a\u0004\u0018\u000105¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010+¢\u0006\u0004\b:\u0010;J\u0015\u0010:\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b:\u0010>J\r\u0010?\u001a\u00020<¢\u0006\u0004\b?\u0010@J]\u0010E\u001a\u00020\b2\u0016\u0010B\u001a\u0012\u0012\u0004\u0012\u00020A0\u0016j\b\u0012\u0004\u0012\u00020A`\u00182\u001a\u0010C\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u00182\u001a\u0010D\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0018¢\u0006\u0004\bE\u0010FJ\u001d\u0010I\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020'2\u0006\u0010H\u001a\u00020'¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR*\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR*\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010N\u001a\u0004\bY\u0010P\"\u0004\bZ\u0010RR*\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010N\u001a\u0004\b]\u0010P\"\u0004\b^\u0010RR$\u0010_\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR(\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001e0L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010N\u001a\u0004\bm\u0010P\"\u0004\bn\u0010R¨\u0006o"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "applicationContext", "<init>", "(Landroid/app/Application;)V", "Landroid/app/Activity;", "context", "", "callMTForUpiProfile", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "upiProfile", "publishOrFlowUpiProfile", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;)V", "Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;", SDKConstants.TWOFA_CONFIG, "sendTwoFaRequiredEvent", "(Lnet/one97/paytm/nativesdk/common/model/TwoFAConfig;)V", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentMode", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "Lkotlin/collections/ArrayList;", "mPayOptionsList", "addUpiWallet", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Ljava/util/ArrayList;)V", "sortPayOptionsList", "(Ljava/util/ArrayList;)V", "", "addUpiOptions", "getPayOptionsList", "(Landroid/content/Context;Z)Ljava/util/ArrayList;", "callFetchMerchantConfig", "(Landroid/content/Context;)V", "callCombinationForUpiORFlow", "getAllBanksList", "()V", "", SDKConstants.CTA_ID_CHECK_BALANCE, "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lnet/one97/paytm/nativesdk/paymethods/model/fetchBalance/CJRFetchBalanceResponse;", "Lkotlin/ParameterName;", "name", "response", "callback", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "vpaAddress", "validateVPA", SDKConstants.CARD_NUMBER, "fetchCardDetails", "", "cardSizeShouldBe", "cardSizeMinimum", "isCardNumberInvalid", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Z", "hasSufficientBalance", "(Lnet/one97/paytm/nativesdk/paymethods/model/fetchBalance/CJRFetchBalanceResponse;)Z", "", SFConstants.UPI_LITE_BALANCE, "(D)Z", "getPayableAmount", "()D", "Lnet/one97/paytm/nativesdk/common/model/PayChannelOptions;", "payChannelOptions", "filteredList", "masterList", "prepareAllNBListData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", SDKConstants.KEY_PAYMODE, "bin6", "isBinPayModeSame", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/app/Application;", "Landroidx/lifecycle/AfGFIA;", "checkBalanceObserver", "Landroidx/lifecycle/AfGFIA;", "getCheckBalanceObserver", "()Landroidx/lifecycle/AfGFIA;", "setCheckBalanceObserver", "(Landroidx/lifecycle/AfGFIA;)V", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/VerifyVpaResponse;", "validateVPAObserver", "getValidateVPAObserver", "setValidateVPAObserver", "Lnet/one97/paytm/nativesdk/orflow/promo/model/GetCardDetailsResponse;", "fetchCardDetailObserver", "getFetchCardDetailObserver", "setFetchCardDetailObserver", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/NBResponse;", "netBankingResponseObserver", "getNetBankingResponseObserver", "setNetBankingResponseObserver", "newCardAdapterParam", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "getNewCardAdapterParam", "()Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "setNewCardAdapterParam", "(Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;)V", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "upiWalletHelper", "Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "getUpiWalletHelper", "()Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;", "setUpiWalletHelper", "(Lnet/one97/paytm/nativesdk/common/helpers/UpiWalletHelper;)V", "upiAccountsFetched", "getUpiAccountsFetched", "setUpiAccountsFetched", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoPayOptionViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final Application applicationContext;
    private AfGFIA checkBalanceObserver;
    private AfGFIA fetchCardDetailObserver;
    private AfGFIA netBankingResponseObserver;
    private PromoPayOptionAdapterParam newCardAdapterParam;
    private AfGFIA upiAccountsFetched;
    private UpiWalletHelper upiWalletHelper;
    private AfGFIA validateVPAObserver;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1", f = "PromoPayOptionViewModel.kt", i = {}, l = {377, 378}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26321 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        int label;
        final /* synthetic */ PromoPayOptionViewModel this$0;

        /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1$1", f = "PromoPayOptionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C16941 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PromoPayOptionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C16941(PromoPayOptionViewModel promoPayOptionViewModel, Continuation<? super C16941> continuation) {
                super(2, continuation);
                this.this$0 = promoPayOptionViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C16941(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getUpiAccountsFetched().postValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C16941) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26321(Context context, PromoPayOptionViewModel promoPayOptionViewModel, Continuation<? super C26321> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.this$0 = promoPayOptionViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26321(this.$appContext, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2e
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper r6 = net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.INSTANCE
                android.content.Context r1 = r5.$appContext
                r5.label = r3
                java.lang.Object r6 = r6.fetchPostpaidEligibilityAsync(r1, r5)
                if (r6 != r0) goto L2e
                goto L42
            L2e:
                kotlinx.coroutines.MNBnd r6 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1$1 r1 = new net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel$publishOrFlowUpiProfile$1$1
                net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel r3 = r5.this$0
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
                if (r6 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.C26321.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C26321) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoPayOptionViewModel(Application applicationContext) {
        super(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
        this.checkBalanceObserver = new AfGFIA();
        this.validateVPAObserver = new AfGFIA();
        this.fetchCardDetailObserver = new AfGFIA();
        this.netBankingResponseObserver = new AfGFIA();
        this.upiAccountsFetched = new AfGFIA();
    }

    private final void addUpiWallet(Context context, PaymentModes paymentMode, ArrayList<PromoPayOptionAdapterParam> mPayOptionsList) {
        VpaBankAccountDetail vpaBankAccountDetail;
        String accRefId = paymentMode.getLrnDetails().getAccRefId();
        UpiWalletCallbackListener orFlowUpiWalletCallbackListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiWalletCallbackListener();
        if (orFlowUpiWalletCallbackListener == null || accRefId == null || !orFlowUpiWalletCallbackListener.isUpiWalletSupported() || !orFlowUpiWalletCallbackListener.isUpiWalletBinded(accRefId)) {
            return;
        }
        Double dValueOf = Double.valueOf(getPayableAmount());
        LRNDetail lrnDetails = paymentMode.getLrnDetails();
        String paymentInstrumentStatus = null;
        if (PaymentCalcUtils.isLitePerTxnLimitBreached(dValueOf, lrnDetails != null ? lrnDetails.getPerTxnLimit() : null)) {
            return;
        }
        LRNDetail lrnDetails2 = paymentMode.getLrnDetails();
        if (lrnDetails2 != null && (vpaBankAccountDetail = lrnDetails2.getVpaBankAccountDetail()) != null) {
            paymentInstrumentStatus = vpaBankAccountDetail.getPaymentInstrumentStatus();
        }
        if (Intrinsics.areEqual(paymentInstrumentStatus, SDKConstants.UPI_DISABLED)) {
            return;
        }
        PromoPayOptionAdapterParam promoPayOptionAdapterParam = new PromoPayOptionAdapterParam(12, paymentMode);
        promoPayOptionAdapterParam.setMode("UPI");
        promoPayOptionAdapterParam.setSortingOrder(1);
        promoPayOptionAdapterParam.setVpaBankAccountDetail(paymentMode.getLrnDetails().getVpaBankAccountDetail());
        mPayOptionsList.add(promoPayOptionAdapterParam);
        this.upiWalletHelper = new UpiWalletHelper(context, paymentMode, orFlowUpiWalletCallbackListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callMTForUpiProfile(final Activity context) {
        UpiPushCallbackListener orFlowUpiCallbackListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiCallbackListener();
        if (orFlowUpiCallbackListener != null) {
            orFlowUpiCallbackListener.fetchNewUpiProfile(context, new UpiPushCallbackListener.UpiProfileListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.callMTForUpiProfile.1
                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
                public void onError() {
                    PromoPayOptionViewModel.this.getUpiAccountsFetched().postValue(Boolean.FALSE);
                }

                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
                public void onSuccess(UpiProfile upiProfile) {
                    Intrinsics.checkNotNullParameter(upiProfile, "upiProfile");
                    PromoPayOptionViewModel.this.publishOrFlowUpiProfile(context, upiProfile);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkBalance$lambda$26(PromoPayOptionViewModel promoPayOptionViewModel, CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        promoPayOptionViewModel.checkBalanceObserver.postValue(cJRFetchBalanceResponse);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean isCardNumberInvalid$default(PromoPayOptionViewModel promoPayOptionViewModel, String str, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num2 = null;
        }
        return promoPayOptionViewModel.isCardNumberInvalid(str, num, num2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishOrFlowUpiProfile(Context context, UpiProfile upiProfile) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        CJPayMethodResponse cjPayMethodResponse = PromoHelper.INSTANCE.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse != null && (body = cjPayMethodResponse.getBody()) != null && (merchantPayOption = body.getMerchantPayOption()) != null) {
            merchantPayOption.setUpiProfile(upiProfile);
        }
        DirectPaymentBL.getInstance().setUpiProfile(upiProfile);
        if (context == null) {
            context = this.applicationContext;
        }
        if (UpiPostpaidEligibilityHelper.hasPostpaidInUpiProfile(upiProfile)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C26321(context, this, null), 3, null);
        } else {
            this.upiAccountsFetched.postValue(Boolean.TRUE);
        }
    }

    private final void sendTwoFaRequiredEvent(TwoFAConfig twoFAConfig) {
        if (ConvenienceFeeOrController.INSTANCE.getInstance().isConvenienceFeeEnabled() || VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable() || DirectPaymentBL.getInstance().isTwoFaEventSent() || !PaymentModeUtils.isTwoFaRequired(twoFAConfig, Double.valueOf(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())))) {
            return;
        }
        PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_REQUIRED_TXN);
        DirectPaymentBL.getInstance().setTwoFaEventSent(true);
    }

    private final void sortPayOptionsList(ArrayList<PromoPayOptionAdapterParam> mPayOptionsList) {
        Collections.sort(mPayOptionsList, new Comparator<PromoPayOptionAdapterParam>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.sortPayOptionsList.1
            @Override // java.util.Comparator
            public int compare(PromoPayOptionAdapterParam o10, PromoPayOptionAdapterParam o11) {
                if (o10 == null || o11 == null || o10.getSortingOrder() == o11.getSortingOrder()) {
                    return 0;
                }
                return o10.getSortingOrder() < o11.getSortingOrder() ? -1 : 1;
            }
        });
    }

    public final void callCombinationForUpiORFlow(final Context context) {
        NativeSDKRepository.INSTANCE.getInstance().fetchUpiViaCombination(new NativeSDKRepository.Callback<UpiCombinationResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.callCombinationForUpiORFlow.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, UpiCombinationResponse errorInfo) {
                PromoPayOptionViewModel promoPayOptionViewModel = PromoPayOptionViewModel.this;
                Context context2 = context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                promoPayOptionViewModel.callMTForUpiProfile((Activity) context2);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(UpiCombinationResponse response) {
                if (response == null || response.getStatus() == null || !StringsKt.equals(response.getStatus(), "SUCCESS", true)) {
                    PromoPayOptionViewModel promoPayOptionViewModel = PromoPayOptionViewModel.this;
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    promoPayOptionViewModel.callMTForUpiProfile((Activity) context2);
                    return;
                }
                CJPayMethodResponse cjPayMethodResponse = PromoHelper.INSTANCE.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse != null) {
                    cjPayMethodResponse.setUpiCombinationResponse(response);
                }
                PromoPayOptionViewModel.this.publishOrFlowUpiProfile(context, PromoUpiOnboardingHelper.INSTANCE.parseOrUpiProfile(response));
            }
        }, CryptoIdUtils.generateRequestId());
    }

    public final void callFetchMerchantConfig(final Context context) {
        NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
        String mid = MerchantBL.getMerchantInstance().getMid();
        Intrinsics.checkNotNullExpressionValue(mid, "getMid(...)");
        companion.getMerchantConfigResponse(mid, new NativeSDKRepository.Callback<MerchantStaticConfigInfo>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.callFetchMerchantConfig.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, MerchantStaticConfigInfo errorInfo) {
                PromoPayOptionViewModel.this.getUpiAccountsFetched().postValue(Boolean.FALSE);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(MerchantStaticConfigInfo response) {
                if ((response != null ? response.getBody() : null) != null) {
                    MerchantStaticConfig merchantStaticConfig = response.getBody().getMerchantStaticConfig();
                    if (merchantStaticConfig == null) {
                        PromoPayOptionViewModel.this.getUpiAccountsFetched().postValue(Boolean.FALSE);
                        return;
                    }
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getPreference());
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getStaticConfig());
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getFf4jFlag());
                    if (!MerchantBL.getMerchantInstance().isFetchUpiProfile()) {
                        PromoPayOptionViewModel.this.getUpiAccountsFetched().postValue(Boolean.FALSE);
                        return;
                    }
                    CJPayMethodResponse cjPayMethodResponse = PromoHelper.INSTANCE.getInstance().getCjPayMethodResponse();
                    MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
                    if ((cjPayMethodResponse != null ? cjPayMethodResponse.getUpiCombinationResponse() : null) != null) {
                        PromoPayOptionViewModel.this.publishOrFlowUpiProfile(context, PromoUpiOnboardingHelper.INSTANCE.parseOrUpiProfile(cjPayMethodResponse.getUpiCombinationResponse()));
                        return;
                    }
                    PromoPayOptionViewModel promoPayOptionViewModel = PromoPayOptionViewModel.this;
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    promoPayOptionViewModel.callMTForUpiProfile((Activity) context2);
                }
            }
        });
    }

    public final void checkBalance(String paymentMode) {
        checkBalance(paymentMode, new Function1() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromoPayOptionViewModel.checkBalance$lambda$26(this.njNibPNp, (CJRFetchBalanceResponse) obj);
            }
        });
    }

    public final void fetchCardDetails(String cardNumber) {
        NativeSDKRepository.INSTANCE.getInstance().fetchCardDetails(cardNumber, new NativeSDKRepository.Callback<GetCardDetailsResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.fetchCardDetails.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, GetCardDetailsResponse errorInfo) {
                PromoPayOptionViewModel.this.getFetchCardDetailObserver().postValue(errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(GetCardDetailsResponse response) {
                PromoPayOptionViewModel.this.getFetchCardDetailObserver().postValue(response);
            }
        });
    }

    public final void getAllBanksList() {
        NativeSDKRepository.INSTANCE.getInstance().fetchNBDetails("MERCHANT", new NativeSDKRepository.Callback<NBResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.getAllBanksList.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, NBResponse errorInfo) {
                PromoPayOptionViewModel.this.getNetBankingResponseObserver().postValue(null);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(NBResponse response) {
                PromoPayOptionViewModel.this.getNetBankingResponseObserver().postValue(response);
            }
        });
    }

    public final AfGFIA getCheckBalanceObserver() {
        return this.checkBalanceObserver;
    }

    public final AfGFIA getFetchCardDetailObserver() {
        return this.fetchCardDetailObserver;
    }

    public final AfGFIA getNetBankingResponseObserver() {
        return this.netBankingResponseObserver;
    }

    public final PromoPayOptionAdapterParam getNewCardAdapterParam() {
        return this.newCardAdapterParam;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList<PromoPayOptionAdapterParam> getPayOptionsList(Context context, boolean addUpiOptions) {
        List<String> disabledSubPaymentOptions;
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        boolean z10;
        BalanceInfo balanceInfo;
        AccountBalance accountBalance;
        GroupedMerchantPayOption merchantPayOption2;
        ArrayList<SavedInstruments> savedInstruments;
        GroupedMerchantPayOption merchantPayOption3;
        UpiProfile upiProfile;
        LRNDetail lrnDetails;
        GroupedMerchantPayOption merchantPayOption4;
        UpiProfile upiProfile2;
        ResponseDetails respDetails;
        ProfileData profileDetail;
        List<VpaBankAccountDetail> bankAccounts;
        Body body;
        GroupedMerchantPayOption merchantPayOption5;
        ArrayList<PaymentModes> paymentModes2;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        CJPayMethodResponse cjPayMethodResponse = companion.getInstance().getCjPayMethodResponse();
        Intrinsics.checkNotNull(cjPayMethodResponse);
        ArrayList<PromoPayOptionAdapterParam> arrayList = new ArrayList<>();
        CJPayMethodResponse cjPayMethodResponse2 = companion.getInstance().getCjPayMethodResponse();
        if (cjPayMethodResponse2 == null || (body = cjPayMethodResponse2.getBody()) == null || (merchantPayOption5 = body.getMerchantPayOption()) == null || (paymentModes2 = merchantPayOption5.getPaymentModes()) == null) {
            disabledSubPaymentOptions = null;
        } else {
            Iterator<T> it2 = paymentModes2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((PaymentModes) next).getPaymentMode().equals("UPI"));
            PaymentModes paymentModes3 = (PaymentModes) next;
            if (paymentModes3 != null) {
                disabledSubPaymentOptions = paymentModes3.getDisabledSubPaymentOptions();
            } else {
                disabledSubPaymentOptions = null;
            }
        }
        int i10 = 2;
        boolean z11 = true;
        if (addUpiOptions) {
            Body body2 = cjPayMethodResponse.getBody();
            if (body2 != null && (merchantPayOption4 = body2.getMerchantPayOption()) != null && (upiProfile2 = merchantPayOption4.getUpiProfile()) != null && (respDetails = upiProfile2.getRespDetails()) != null && (profileDetail = respDetails.getProfileDetail()) != null && (bankAccounts = profileDetail.getBankAccounts()) != null) {
                Iterator<VpaBankAccountDetail> it3 = UpiUtils.filterVpasOrFlow(bankAccounts, disabledSubPaymentOptions).iterator();
                while (it3.hasNext()) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam = new PromoPayOptionAdapterParam(3, it3.next());
                    promoPayOptionAdapterParam.setMode("UPI");
                    promoPayOptionAdapterParam.setSortingOrder(2);
                    arrayList.add(promoPayOptionAdapterParam);
                }
            }
            Body body3 = cjPayMethodResponse.getBody();
            if (body3 != null && (merchantPayOption3 = body3.getMerchantPayOption()) != null && (upiProfile = merchantPayOption3.getUpiProfile()) != null && (lrnDetails = upiProfile.getLrnDetails()) != null && (disabledSubPaymentOptions == null || !disabledSubPaymentOptions.contains("UPI_LITE"))) {
                PaymentModes paymentModes4 = new PaymentModes();
                paymentModes4.setPaymentMode("UPI_LITE");
                paymentModes4.setLrnDetails(lrnDetails);
                paymentModes4.setDisplayName(lrnDetails.getTitle());
                addUpiWallet(context, paymentModes4, arrayList);
            }
            if (UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && ((disabledSubPaymentOptions == null || !disabledSubPaymentOptions.contains("UPI_CC")) && (UpiUtils.isToShowUpiOnboardingView() || UpiUtils.isToShowUpiNewBankOnBoardingView()))) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = new PromoPayOptionAdapterParam(13, null);
                promoPayOptionAdapterParam2.setMode("UPI");
                promoPayOptionAdapterParam2.setSortingOrder(3);
                arrayList.add(promoPayOptionAdapterParam2);
            }
            if (UpiUtils.isToShowUpiOnboardingView() || (UpiUtils.isToShowUpiNewBankOnBoardingView() && (disabledSubPaymentOptions == null || !disabledSubPaymentOptions.contains(SDKConstants.UPI_SAVINGS)))) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam3 = new PromoPayOptionAdapterParam(14, null);
                promoPayOptionAdapterParam3.setMode("UPI");
                promoPayOptionAdapterParam3.setSortingOrder(3);
                arrayList.add(promoPayOptionAdapterParam3);
            }
        }
        Body body4 = cjPayMethodResponse.getBody();
        int i11 = 6;
        String str = "iterator(...)";
        if (body4 != null && (merchantPayOption2 = body4.getMerchantPayOption()) != null && (savedInstruments = merchantPayOption2.getSavedInstruments()) != null) {
            Iterator<SavedInstruments> it4 = savedInstruments.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                SavedInstruments next2 = it4.next();
                if (!StringsKt.equals(SDKConstants.ASSET_TYPE_TOKEN_SHORTCUT, next2.getAssetType(), true)) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam4 = new PromoPayOptionAdapterParam(0, next2);
                    CardDetails cardDetails = next2.getCardDetails();
                    promoPayOptionAdapterParam4.setMode(cardDetails != null ? cardDetails.getCardType() : null);
                    CardDetails cardDetails2 = next2.getCardDetails();
                    promoPayOptionAdapterParam4.setSortingOrder(Intrinsics.areEqual("DEBIT_CARD", cardDetails2 != null ? cardDetails2.getCardType() : null) ? 6 : 7);
                    arrayList.add(promoPayOptionAdapterParam4);
                }
            }
        }
        Body body5 = cjPayMethodResponse.getBody();
        if (body5 != null && (merchantPayOption = body5.getMerchantPayOption()) != null && (paymentModes = merchantPayOption.getPaymentModes()) != null) {
            Iterator<PaymentModes> it5 = paymentModes.iterator();
            Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
            byte b10 = 0;
            byte b11 = 0;
            while (it5.hasNext()) {
                PaymentModes next3 = it5.next();
                if (StringsKt.equals("PAYTM_DIGITAL_CREDIT", next3.getPaymentMode(), z11) && !PaymentModeUtils.isPayModeDisabled(next3)) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam5 = new PromoPayOptionAdapterParam(i11, next3);
                    promoPayOptionAdapterParam5.setMode(next3.getPaymentMode());
                    promoPayOptionAdapterParam5.setSortingOrder(4);
                    arrayList.add(promoPayOptionAdapterParam5);
                } else if (StringsKt.equals("PPBL", next3.getPaymentMode(), z11) && !PaymentModeUtils.isPayModeDisabled(next3)) {
                    PromoPayOptionAdapterParam promoPayOptionAdapterParam6 = new PromoPayOptionAdapterParam(5, next3);
                    promoPayOptionAdapterParam6.setMode(next3.getPaymentMode());
                    promoPayOptionAdapterParam6.setSortingOrder(5);
                    arrayList.add(promoPayOptionAdapterParam6);
                } else if (StringsKt.equals("NET_BANKING", next3.getPaymentMode(), z11)) {
                    Iterator<PayChannelOptions> it6 = next3.getPayChannelOptions().iterator();
                    Intrinsics.checkNotNullExpressionValue(it6, str);
                    while (it6.hasNext()) {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam7 = new PromoPayOptionAdapterParam(z11 ? 1 : 0, it6.next());
                        promoPayOptionAdapterParam7.setMode(next3.getPaymentMode());
                        promoPayOptionAdapterParam7.setSortingOrder(8);
                        arrayList.add(promoPayOptionAdapterParam7);
                    }
                } else {
                    String msg = "";
                    if (b10 == 0 && StringsKt.equals("CREDIT_CARD", next3.getPaymentMode(), z11)) {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam8 = this.newCardAdapterParam;
                        if (promoPayOptionAdapterParam8 == null) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam9 = new PromoPayOptionAdapterParam(i10, new SavedInstruments());
                            promoPayOptionAdapterParam9.setMode(next3.getPaymentMode());
                            promoPayOptionAdapterParam9.setSortingOrder(10);
                            this.newCardAdapterParam = promoPayOptionAdapterParam9;
                        } else if (promoPayOptionAdapterParam8 != null && Intrinsics.areEqual(promoPayOptionAdapterParam8.getMode(), "DEBIT_CARD")) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam10 = this.newCardAdapterParam;
                            Intrinsics.checkNotNull(promoPayOptionAdapterParam10);
                            promoPayOptionAdapterParam10.setMode("");
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam11 = this.newCardAdapterParam;
                            Intrinsics.checkNotNull(promoPayOptionAdapterParam11);
                            promoPayOptionAdapterParam11.setSupportsBothCreditAndDebitCard(z11);
                        }
                        b10 = z11 ? 1 : 0;
                    } else if (b11 == 0 && StringsKt.equals("DEBIT_CARD", next3.getPaymentMode(), z11)) {
                        PromoPayOptionAdapterParam promoPayOptionAdapterParam12 = this.newCardAdapterParam;
                        if (promoPayOptionAdapterParam12 == null) {
                            PromoPayOptionAdapterParam promoPayOptionAdapterParam13 = new PromoPayOptionAdapterParam(i10, new SavedInstruments());
                            promoPayOptionAdapterParam13.setMode(next3.getPaymentMode());
                            promoPayOptionAdapterParam13.setSortingOrder(9);
                            this.newCardAdapterParam = promoPayOptionAdapterParam13;
                        } else if (promoPayOptionAdapterParam12 != null && Intrinsics.areEqual(promoPayOptionAdapterParam12.getMode(), "CREDIT_CARD")) {
                            promoPayOptionAdapterParam12.setMode("");
                            promoPayOptionAdapterParam12.setSupportsBothCreditAndDebitCard(z11);
                        }
                        b11 = z11 ? 1 : 0;
                    } else {
                        boolean zEquals = StringsKt.equals("UPI", next3.getPaymentMode(), z11);
                        Body body6 = cjPayMethodResponse.getBody();
                        if (!(zEquals & PaymentModeUtils.isUpiCollectEnabled(body6 != null ? body6.getMerchantPayOption() : null) & PaymentModeUtils.isUpiCollectEnabledForAmount(AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount())))) {
                            if (StringsKt.equals("EMI", next3.getPaymentMode(), z11)) {
                                ArrayList<PayChannelOptions> payChannelOptions = next3.getPayChannelOptions();
                                if (payChannelOptions != null) {
                                    for (PayChannelOptions payChannelOptions2 : payChannelOptions) {
                                        if (b10 == 0 || b11 == 0) {
                                            if (b10 == 0 && StringsKt.equals("CREDIT_CARD", payChannelOptions2.getEmiType(), z11)) {
                                                PromoPayOptionAdapterParam promoPayOptionAdapterParam14 = this.newCardAdapterParam;
                                                if (promoPayOptionAdapterParam14 != null) {
                                                    Intrinsics.checkNotNull(promoPayOptionAdapterParam14);
                                                    if (Intrinsics.areEqual(promoPayOptionAdapterParam14.getMode(), "DEBIT_CARD")) {
                                                        PromoPayOptionAdapterParam promoPayOptionAdapterParam15 = this.newCardAdapterParam;
                                                        Intrinsics.checkNotNull(promoPayOptionAdapterParam15);
                                                        promoPayOptionAdapterParam15.setMode("");
                                                        PromoPayOptionAdapterParam promoPayOptionAdapterParam16 = this.newCardAdapterParam;
                                                        Intrinsics.checkNotNull(promoPayOptionAdapterParam16);
                                                        promoPayOptionAdapterParam16.setSupportsBothCreditAndDebitCard(z11);
                                                    }
                                                } else {
                                                    PromoPayOptionAdapterParam promoPayOptionAdapterParam17 = new PromoPayOptionAdapterParam(i10, new SavedInstruments());
                                                    promoPayOptionAdapterParam17.setMode(payChannelOptions2.getEmiType());
                                                    promoPayOptionAdapterParam17.setSortingOrder(10);
                                                    this.newCardAdapterParam = promoPayOptionAdapterParam17;
                                                }
                                                b10 = z11 ? 1 : 0;
                                            } else if (b11 == 0 && StringsKt.equals("DEBIT_CARD", payChannelOptions2.getEmiType(), z11)) {
                                                PromoPayOptionAdapterParam promoPayOptionAdapterParam18 = this.newCardAdapterParam;
                                                if (promoPayOptionAdapterParam18 != null) {
                                                    Intrinsics.checkNotNull(promoPayOptionAdapterParam18);
                                                    if (Intrinsics.areEqual(promoPayOptionAdapterParam18.getMode(), "CREDIT_CARD")) {
                                                        PromoPayOptionAdapterParam promoPayOptionAdapterParam19 = this.newCardAdapterParam;
                                                        Intrinsics.checkNotNull(promoPayOptionAdapterParam19);
                                                        promoPayOptionAdapterParam19.setMode("");
                                                        PromoPayOptionAdapterParam promoPayOptionAdapterParam20 = this.newCardAdapterParam;
                                                        Intrinsics.checkNotNull(promoPayOptionAdapterParam20);
                                                        promoPayOptionAdapterParam20.setSupportsBothCreditAndDebitCard(z11);
                                                    }
                                                } else {
                                                    PromoPayOptionAdapterParam promoPayOptionAdapterParam21 = new PromoPayOptionAdapterParam(i10, new SavedInstruments());
                                                    promoPayOptionAdapterParam21.setMode(payChannelOptions2.getEmiType());
                                                    promoPayOptionAdapterParam21.setSortingOrder(9);
                                                    this.newCardAdapterParam = promoPayOptionAdapterParam21;
                                                }
                                                b11 = z11 ? 1 : 0;
                                            }
                                        }
                                    }
                                }
                            } else if (StringsKt.equals(SDKConstants.EMI_CARDLESS, next3.getPaymentMode(), z11)) {
                                if (this.newCardAdapterParam != null) {
                                    this.newCardAdapterParam = null;
                                }
                                PromoPayOptionAdapterParam promoPayOptionAdapterParam22 = new PromoPayOptionAdapterParam(i10, new SavedInstruments());
                                promoPayOptionAdapterParam22.setMode(SDKConstants.NBFC);
                                promoPayOptionAdapterParam22.setSortingOrder(11);
                                this.newCardAdapterParam = promoPayOptionAdapterParam22;
                            } else {
                                if (StringsKt.equals("BALANCE", next3.getPaymentMode(), false)) {
                                    Intrinsics.checkNotNull(next3);
                                    if (PaymentModeUtils.isWalletInActive(next3)) {
                                        msg = next3.getIsActive().getMsg();
                                        z10 = z11 ? 1 : 0;
                                    } else {
                                        z10 = false;
                                    }
                                    PromoPayOptionAdapterParam promoPayOptionAdapterParam23 = new PromoPayOptionAdapterParam(11, next3);
                                    promoPayOptionAdapterParam23.setMode(next3.getPaymentMode());
                                    ArrayList<PayChannelOptions> payChannelOptions3 = next3.getPayChannelOptions();
                                    if (payChannelOptions3 == null || payChannelOptions3.size() <= 0) {
                                        str = str;
                                    } else {
                                        PayChannelOptions payChannelOptions4 = payChannelOptions3.get(0);
                                        if (payChannelOptions4 != null && (balanceInfo = payChannelOptions4.getBalanceInfo()) != null && (accountBalance = balanceInfo.getAccountBalance()) != null) {
                                            promoPayOptionAdapterParam23.setWalletBalance(AmountFormatUtils.parseDouble(accountBalance.getValue()));
                                        }
                                        PayChannelOptions payChannelOptions5 = payChannelOptions3.get(0);
                                        promoPayOptionAdapterParam23.setWalletTwoFAConfig(payChannelOptions5 != null ? payChannelOptions5.getTwoFAConfig() : null);
                                        PayChannelOptions payChannelOptions6 = payChannelOptions3.get(0);
                                        sendTwoFaRequiredEvent(payChannelOptions6 != null ? payChannelOptions6.getTwoFAConfig() : null);
                                    }
                                    if (PaymentModeUtils.isWalletForReactivation(next3)) {
                                        promoPayOptionAdapterParam23.setUserWalletReactivation(Boolean.TRUE);
                                    }
                                    promoPayOptionAdapterParam23.setWalletDisabled(z10);
                                    promoPayOptionAdapterParam23.setWalletDisableErrorMessage(msg);
                                    promoPayOptionAdapterParam23.setSortingOrder(0);
                                    arrayList.add(promoPayOptionAdapterParam23);
                                }
                                str = str;
                                i11 = 6;
                                i10 = 2;
                                z11 = true;
                            }
                        }
                    }
                    i11 = 6;
                }
                str = str;
                str = str;
                i11 = 6;
                i10 = 2;
                z11 = true;
            }
            PromoPayOptionAdapterParam promoPayOptionAdapterParam24 = this.newCardAdapterParam;
            if (promoPayOptionAdapterParam24 != null) {
                arrayList.add(promoPayOptionAdapterParam24);
            }
        }
        sortPayOptionsList(arrayList);
        return arrayList;
    }

    public final double getPayableAmount() {
        double amount;
        ConvenienceFeeOrController.Companion companion = ConvenienceFeeOrController.INSTANCE;
        if (companion.getInstance().isConvenienceFeeEnabled()) {
            PromoHelper.Companion companion2 = PromoHelper.INSTANCE;
            amount = (companion2.getInstance().getAmount() - companion2.getInstance().getInstantDiscount()) + companion.getInstance().getCurrentConvFee();
        } else {
            PromoHelper.Companion companion3 = PromoHelper.INSTANCE;
            amount = companion3.getInstance().getAmount() - companion3.getInstance().getInstantDiscount();
        }
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        return verticalFeeUtility.isPlatformFeeApplicable() ? amount + verticalFeeUtility.getPlatformFee() : amount;
    }

    public final AfGFIA getUpiAccountsFetched() {
        return this.upiAccountsFetched;
    }

    public final UpiWalletHelper getUpiWalletHelper() {
        return this.upiWalletHelper;
    }

    public final AfGFIA getValidateVPAObserver() {
        return this.validateVPAObserver;
    }

    public final boolean hasSufficientBalance(CJRFetchBalanceResponse response) {
        net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body body;
        String value;
        if (response == null || (body = response.getBody()) == null) {
            return false;
        }
        net.one97.paytm.nativesdk.paymethods.model.fetchBalance.BalanceInfo balanceInfo = body.getBalanceInfo();
        Double dValueOf = (balanceInfo == null || (value = balanceInfo.getValue()) == null) ? null : Double.valueOf(Double.parseDouble(value));
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        double amount = companion.getInstance().getAmount() - companion.getInstance().getInstantDiscount();
        ConvenienceFeeOrController.Companion companion2 = ConvenienceFeeOrController.INSTANCE;
        double currentConvFee = companion2.getInstance().isConvenienceFeeEnabled() ? companion2.getInstance().getCurrentConvFee() : 0.0d;
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        double platformFee = amount + currentConvFee + (verticalFeeUtility.isPlatformFeeApplicable() ? verticalFeeUtility.getPlatformFee() : 0.0d);
        if (dValueOf == null) {
            return false;
        }
        if (dValueOf.doubleValue() >= platformFee) {
            return true;
        }
        if (body.getRedemptionAllowed().booleanValue()) {
            return dValueOf.doubleValue() + body.getRedeemableInvestmentBalance() >= platformFee;
        }
        return false;
    }

    public final boolean isBinPayModeSame(String paymode, String bin6) {
        BinDetail binDetail;
        Body body;
        BinDetail binDetail2;
        Intrinsics.checkNotNullParameter(paymode, "paymode");
        Intrinsics.checkNotNullParameter(bin6, "bin6");
        if (ApiSession.getInstance().getBinResposne(bin6) != null) {
            BinResponse binResposne = ApiSession.getInstance().getBinResposne(bin6);
            String paymentMode = null;
            if (((binResposne == null || (body = binResposne.getBody()) == null || (binDetail2 = body.getBinDetail()) == null) ? null : binDetail2.getPaymentMode()) != null) {
                Body body2 = binResposne.getBody();
                if (body2 != null && (binDetail = body2.getBinDetail()) != null) {
                    paymentMode = binDetail.getPaymentMode();
                }
                if (!StringsKt.equals(paymentMode, paymode, true)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isCardNumberInvalid(String cardNumber, Integer cardSizeShouldBe, Integer cardSizeMinimum) {
        if (cardNumber == null || cardNumber.length() == 0) {
            return true;
        }
        return !CardEmiUtils.isCardNumberLengthValid(cardNumber, cardSizeShouldBe != null ? cardSizeShouldBe.intValue() : 0, cardSizeMinimum != null ? cardSizeMinimum.intValue() : 0);
    }

    public final void prepareAllNBListData(ArrayList<PayChannelOptions> payChannelOptions, ArrayList<PromoPayOptionAdapterParam> filteredList, ArrayList<PromoPayOptionAdapterParam> masterList) {
        Intrinsics.checkNotNullParameter(payChannelOptions, "payChannelOptions");
        TreeMap treeMap = new TreeMap();
        Iterator<PayChannelOptions> it2 = payChannelOptions.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            PayChannelOptions next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PayChannelOptions payChannelOptions2 = next;
            if (treeMap.containsKey(payChannelOptions2.getChannelNameRegional().charAt(0) + "")) {
                Object obj = treeMap.get(payChannelOptions2.getChannelNameRegional().charAt(0) + "");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.nativesdk.common.model.PayChannelOptions>");
                ((ArrayList) obj).add(payChannelOptions2);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(payChannelOptions2);
                treeMap.put(payChannelOptions2.getChannelNameRegional().charAt(0) + "", arrayList);
            }
        }
        Iterator it3 = treeMap.entrySet().iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((List) ((Map.Entry) it3.next()).getValue()).iterator();
            while (it4.hasNext()) {
                PromoPayOptionAdapterParam promoPayOptionAdapterParam = new PromoPayOptionAdapterParam(1, (PayChannelOptions) it4.next());
                promoPayOptionAdapterParam.setMode("NET_BANKING");
                if (filteredList != null) {
                    filteredList.add(promoPayOptionAdapterParam);
                }
                if (masterList != null) {
                    masterList.add(promoPayOptionAdapterParam);
                }
            }
        }
    }

    public final void setCheckBalanceObserver(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.checkBalanceObserver = afGFIA;
    }

    public final void setFetchCardDetailObserver(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.fetchCardDetailObserver = afGFIA;
    }

    public final void setNetBankingResponseObserver(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.netBankingResponseObserver = afGFIA;
    }

    public final void setNewCardAdapterParam(PromoPayOptionAdapterParam promoPayOptionAdapterParam) {
        this.newCardAdapterParam = promoPayOptionAdapterParam;
    }

    public final void setUpiAccountsFetched(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.upiAccountsFetched = afGFIA;
    }

    public final void setUpiWalletHelper(UpiWalletHelper upiWalletHelper) {
        this.upiWalletHelper = upiWalletHelper;
    }

    public final void setValidateVPAObserver(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.validateVPAObserver = afGFIA;
    }

    public final void validateVPA(String vpaAddress) {
        NativeSDKRepository.INSTANCE.getInstance().validateVPA(vpaAddress, new NativeSDKRepository.Callback<VerifyVpaResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.validateVPA.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, VerifyVpaResponse errorInfo) {
                PromoPayOptionViewModel.this.getValidateVPAObserver().postValue(null);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(VerifyVpaResponse response) {
                PromoPayOptionViewModel.this.getValidateVPAObserver().postValue(response);
            }
        }, false);
    }

    public final void checkBalance(String paymentMode, final Function1<? super CJRFetchBalanceResponse, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        NativeSDKRepository.INSTANCE.getInstance().fetchBalance(paymentMode, new NativeSDKRepository.Callback<CJRFetchBalanceResponse>() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionViewModel.checkBalance.2
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, CJRFetchBalanceResponse errorInfo) {
                callback.invoke(null);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(CJRFetchBalanceResponse response) {
                callback.invoke(response);
            }
        });
    }

    public final boolean hasSufficientBalance(double balance) {
        return balance >= getPayableAmount();
    }
}
