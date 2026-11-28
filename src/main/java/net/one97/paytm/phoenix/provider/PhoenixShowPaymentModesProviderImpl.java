package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NativeSdkPromoHelper;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.view.PromoPayOptionsBottomSheet;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010-\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0002\u00103J\u001c\u00104\u001a\u00020*2\b\u00105\u001a\u0004\u0018\u0001012\b\u00106\u001a\u0004\u0018\u000101H\u0016J.\u00107\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u00010\n2\u0006\u00109\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010\n2\b\u0010:\u001a\u0004\u0018\u00010\u0007H\u0016J6\u0010;\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u00010\n2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=2\b\u0010?\u001a\u0004\u0018\u00010\n2\b\u0010@\u001a\u0004\u0018\u00010\u0007H\u0016J.\u0010A\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001012\b\u0010B\u001a\u0004\u0018\u0001012\u0006\u0010(\u001a\u00020\u000fH\u0016J\u001a\u0010C\u001a\u00020*2\b\u00105\u001a\u0004\u0018\u0001012\u0006\u0010D\u001a\u00020\rH\u0016J\u001c\u0010E\u001a\u00020*2\b\u0010F\u001a\u0004\u0018\u00010\n2\b\u0010G\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010E\u001a\u00020*2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u000101H\u0016J\u0010\u0010J\u001a\u00020*2\u0006\u0010K\u001a\u00020\u000fH\u0016J\u001c\u0010L\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010M\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010N\u001a\u00020*2\u0006\u0010D\u001a\u00020\rH\u0016J\u0012\u0010O\u001a\u00020P2\b\u00105\u001a\u0004\u0018\u000101H\u0002J\u0012\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u000101H\u0002J\u0010\u0010T\u001a\u00020*2\b\u0010U\u001a\u0004\u0018\u00010RR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u0010\u0010'\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixShowPaymentModesProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixShowPaymentModesProvider;", "Lnet/one97/paytm/nativesdk/app/VerifyPromoCallbackListener;", "Lnet/one97/paytm/nativesdk/orflow/interfaces/OnPromoActivityDestroyListener;", "<init>", "()V", "verifyListener", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "clearPromoListener", "Lkotlin/Pair;", "", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "context", "Landroid/content/Context;", "isSecondVerifyError", "", "()Z", "setSecondVerifyError", "(Z)V", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "isManualPromocode", "", "()Ljava/lang/Integer;", "setManualPromocode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "offerText", "getOfferText", "()Ljava/lang/String;", "setOfferText", "(Ljava/lang/String;)V", "paymentFilters", "getPaymentFilters", "setPaymentFilters", "mPromoVerifyListener", "shouldHandleClearPromo", "openPromoPayOptionsBottomSheet", "", "verticalName", "mid", "mContext", "amount", "", "payMethodResponseJson", "Lorg/json/JSONObject;", "verifyResponseDataJson", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/Double;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "promoListVerifyCompleted", "obj", AddMoneyConstants.THIRD_PARTY_ERROR, "onPromoSelected", "promoCode", "manualPromoCode", "listener", "onPaymentIntentSelected", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "enableUpiPsp", "listner", "secondVerifySuccess", "verifyResponseCart", "showPromoList", "activity", "clearPromoCode", "p0", "p1", p497q7.SFMiYa.PUSH_RECHARGE_PROMO, "success", "onPromoSearchActivityDestroy", "result", "secondVerifyError", "erroridentifier", "resetStep", "getVerifyResponseData", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$VerifyResponseData;", "getNetworkErrorObject", "Lcom/paytm/network/model/NetworkCustomError;", "promoCheckResponse", "informErrorToPromoInterface", "networkError", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixShowPaymentModesProviderImpl implements PhoenixShowPaymentModesProvider, VerifyPromoCallbackListener, OnPromoActivityDestroyListener {
    public static final int $stable = 8;
    private Pair<String, ? extends PaytmSDKRequestClient.ApplyAnotherOfferListener> clearPromoListener;
    private Context context;
    private FragmentManager fragmentManager;
    private Integer isManualPromocode;
    private boolean isSecondVerifyError;
    private VerifyPromoResultListener mPromoVerifyListener;
    private String offerText;
    private String paymentFilters;
    private boolean shouldHandleClearPromo = true;
    private VerifyPromoResultListener verifyListener;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$promoListVerifyCompleted$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$promoListVerifyCompleted$1", f = "PhoenixShowPaymentModesProviderImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ JSONObject $error;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$promoListVerifyCompleted$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$promoListVerifyCompleted$1$1", f = "PhoenixShowPaymentModesProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C18371 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ JSONObject $error;
            int label;
            final /* synthetic */ PhoenixShowPaymentModesProviderImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C18371(PhoenixShowPaymentModesProviderImpl phoenixShowPaymentModesProviderImpl, JSONObject jSONObject, Continuation<? super C18371> continuation) {
                super(2, continuation);
                this.this$0 = phoenixShowPaymentModesProviderImpl;
                this.$error = jSONObject;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C18371(this.this$0, this.$error, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VerifyPromoResultListener verifyPromoResultListener = this.this$0.mPromoVerifyListener;
                if (verifyPromoResultListener == null) {
                    return null;
                }
                verifyPromoResultListener.onVerifyPromoError(this.$error.optString("alertMessage"));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C18371) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(JSONObject jSONObject, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$error = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhoenixShowPaymentModesProviderImpl.this.new AnonymousClass1(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            C18371 c18371 = new C18371(PhoenixShowPaymentModesProviderImpl.this, this.$error, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c18371, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifyError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifyError$1", f = "PhoenixShowPaymentModesProviderImpl.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27201 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
        final /* synthetic */ String $error;
        final /* synthetic */ String $erroridentifier;
        int label;
        final /* synthetic */ PhoenixShowPaymentModesProviderImpl this$0;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifyError$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifyError$1$1", f = "PhoenixShowPaymentModesProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C18381 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
            final /* synthetic */ String $error;
            final /* synthetic */ String $erroridentifier;
            int label;
            final /* synthetic */ PhoenixShowPaymentModesProviderImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C18381(String str, PhoenixShowPaymentModesProviderImpl phoenixShowPaymentModesProviderImpl, String str2, Continuation<? super C18381> continuation) {
                super(2, continuation);
                this.$erroridentifier = str;
                this.this$0 = phoenixShowPaymentModesProviderImpl;
                this.$error = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C18381(this.$erroridentifier, this.this$0, this.$error, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
                return invoke2(qLaNltKD, (Continuation<Object>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FragmentManager fragmentManager;
                UvR31Td uvR31TdRtsRj;
                UvR31Td uvR31TdRtsRj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = this.$erroridentifier;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1413888826) {
                        if (iHashCode != -1285545072) {
                            if (iHashCode == -1015705678 && str.equals("VerifyPromoError")) {
                                VerifyPromoResultListener verifyPromoResultListener = this.this$0.verifyListener;
                                if (verifyPromoResultListener == null) {
                                    return null;
                                }
                                verifyPromoResultListener.onVerifyPromoError(this.$error);
                                return Unit.INSTANCE;
                            }
                        } else if (str.equals("VerifyPromoNetworkError")) {
                            FragmentManager fragmentManager2 = this.this$0.getFragmentManager();
                            Fragment fragmentIQPti = fragmentManager2 != null ? fragmentManager2.iQPti(PromoPayOptionsBottomSheet.class.getSimpleName()) : null;
                            if (fragmentIQPti == null || (fragmentManager = this.this$0.getFragmentManager()) == null || (uvR31TdRtsRj = fragmentManager.rtsRj()) == null || (uvR31TdRtsRj2 = uvR31TdRtsRj.rtsRj(fragmentIQPti)) == null) {
                                return null;
                            }
                            return Boxing.boxInt(uvR31TdRtsRj2.zPJpxWz());
                        }
                    } else if (str.equals("NonPromoError")) {
                        VerifyPromoResultListener verifyPromoResultListener2 = this.this$0.verifyListener;
                        if (verifyPromoResultListener2 == null) {
                            return null;
                        }
                        verifyPromoResultListener2.onNonPromoError(this.$error);
                        return Unit.INSTANCE;
                    }
                }
                VerifyPromoResultListener verifyPromoResultListener3 = this.this$0.verifyListener;
                if (verifyPromoResultListener3 == null) {
                    return null;
                }
                verifyPromoResultListener3.onVerifyPromoError("");
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
                return ((C18381) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27201(String str, PhoenixShowPaymentModesProviderImpl phoenixShowPaymentModesProviderImpl, String str2, Continuation<? super C27201> continuation) {
            super(2, continuation);
            this.$erroridentifier = str;
            this.this$0 = phoenixShowPaymentModesProviderImpl;
            this.$error = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27201(this.$erroridentifier, this.this$0, this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
            return invoke2(qLaNltKD, (Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            C18381 c18381 = new C18381(this.$erroridentifier, this.this$0, this.$error, null);
            this.label = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c18381, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((C27201) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearPromoCode$lambda$16(PhoenixShowPaymentModesProviderImpl phoenixShowPaymentModesProviderImpl, String str, boolean z10, JSONObject jSONObject) {
        PaytmSDKRequestClient.ApplyAnotherOfferListener second;
        PaytmSDKRequestClient.ApplyAnotherOfferListener second2;
        PaytmSDKRequestClient.ApplyAnotherOfferListener second3;
        Pair<String, ? extends PaytmSDKRequestClient.ApplyAnotherOfferListener> pair = phoenixShowPaymentModesProviderImpl.clearPromoListener;
        if (Intrinsics.areEqual(pair != null ? pair.getFirst() : null, str)) {
            if (z10) {
                Pair<String, ? extends PaytmSDKRequestClient.ApplyAnotherOfferListener> pair2 = phoenixShowPaymentModesProviderImpl.clearPromoListener;
                if (pair2 == null || (second3 = pair2.getSecond()) == null) {
                    return;
                }
                second3.onSuccess();
                return;
            }
            if (jSONObject == null || jSONObject.length() <= 0) {
                Pair<String, ? extends PaytmSDKRequestClient.ApplyAnotherOfferListener> pair3 = phoenixShowPaymentModesProviderImpl.clearPromoListener;
                if (pair3 == null || (second = pair3.getSecond()) == null) {
                    return;
                }
                second.onError(null);
                return;
            }
            PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
            apiResponseError.setErrorTitle(jSONObject.optString("alertTitle"));
            apiResponseError.setErrorMsg(jSONObject.optString("alertMessage"));
            apiResponseError.setStatusCode(jSONObject.optInt("status", -1));
            Pair<String, ? extends PaytmSDKRequestClient.ApplyAnotherOfferListener> pair4 = phoenixShowPaymentModesProviderImpl.clearPromoListener;
            if (pair4 == null || (second2 = pair4.getSecond()) == null) {
                return;
            }
            second2.onError(apiResponseError);
        }
    }

    private final NetworkCustomError getNetworkErrorObject(JSONObject promoCheckResponse) {
        Resources resources;
        Resources resources2;
        NetworkCustomError networkCustomError = new NetworkCustomError(p497q7.SFMiYa.FAILURE_ERROR);
        String string = null;
        if ((promoCheckResponse != null ? promoCheckResponse.optString("alertTitle") : null) != null) {
            if ((promoCheckResponse != null ? promoCheckResponse.optString("alertMessage") : null) != null) {
                networkCustomError.setmAlertTitle(promoCheckResponse != null ? promoCheckResponse.optString("alertTitle") : null);
                networkCustomError.setAlertMessage(promoCheckResponse != null ? promoCheckResponse.optString("alertMessage") : null);
                return networkCustomError;
            }
        }
        Context context = this.context;
        networkCustomError.setmAlertTitle((context == null || (resources2 = context.getResources()) == null) ? null : resources2.getString(R.string.some_went_wrong));
        Context context2 = this.context;
        if (context2 != null && (resources = context2.getResources()) != null) {
            string = resources.getString(R.string.msg_invalid_flight_promo_code);
        }
        networkCustomError.setAlertMessage(string);
        return networkCustomError;
    }

    private final PaytmSDKRequestClient.VerifyResponseData getVerifyResponseData(JSONObject obj) {
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = new PaytmSDKRequestClient.VerifyResponseData();
        try {
            verifyResponseData.setOfferText(this.offerText);
            Object objOpt = obj != null ? obj.opt("paytm_cashback") : null;
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.Double");
            verifyResponseData.setPaytmCashBack(((Double) objOpt).doubleValue());
            Object objOpt2 = obj.opt("paytm_discount");
            Intrinsics.checkNotNull(objOpt2, "null cannot be cast to non-null type kotlin.Double");
            verifyResponseData.setPaytmDiscount(((Double) objOpt2).doubleValue());
            verifyResponseData.setMid(obj.optString(SDKConstants.KEY_MERCHANT_ID));
            verifyResponseData.setIs8DigitBin(Boolean.valueOf(this.isManualPromocode == 1 ? obj.optBoolean("is8DigitBin") : false));
            verifyResponseData.setPromoCode(this.offerText);
        } catch (Exception unused) {
        }
        return verifyResponseData;
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
    public void clearPromoCode(String p10, PaytmSDKRequestClient.ApplyAnotherOfferListener p11) throws JSONException {
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "clearPromoCode");
        if (p10 == null || p10.length() == 0 || p11 == null) {
            return;
        }
        if (this.shouldHandleClearPromo) {
            p11.onSuccess();
            return;
        }
        this.clearPromoListener = new Pair<>(p10, p11);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "clearPromo");
        jSONObject.put("promocode", p10);
        Context context = this.context;
        if (context != null) {
            PhoenixManager.sendDataOnSubscribeEvent("showPaymentModes", jSONObject, context);
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.clearPromo);
        phoenixCommonUtils.u4hrVG5i("clearPromo");
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getPaymentFilters() {
        return this.paymentFilters;
    }

    public final void informErrorToPromoInterface(NetworkCustomError networkError) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
        if (networkError != null) {
            apiResponseError.setErrorMsg(networkError.getAlertMessage());
            apiResponseError.setErrorTitle(networkError.getAlertTitle());
            apiResponseError.setStatusCode(networkError.getStatusCode());
        }
        apiResponseError.setShouldClosePG(false);
        VerifyPromoResultListener verifyPromoResultListener = this.mPromoVerifyListener;
        if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoNetworkError(apiResponseError);
        }
    }

    /* JADX INFO: renamed from: isManualPromocode, reason: from getter */
    public final Integer getIsManualPromocode() {
        return this.isManualPromocode;
    }

    /* JADX INFO: renamed from: isSecondVerifyError, reason: from getter */
    public final boolean getIsSecondVerifyError() {
        return this.isSecondVerifyError;
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
    public void onPaymentIntentSelected(String promoCode, ArrayList<PaymentIntent> paymentIntent, String enableUpiPsp, VerifyPromoResultListener listner) throws JSONException {
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onPaymentIntentSelected");
        this.verifyListener = listner;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "secondVerify");
        jSONObject.put("payment_intent", new JSONArray(new Gson().toJson(paymentIntent)));
        jSONObject.put("promocode", promoCode);
        Context context = this.context;
        if (context != null) {
            PhoenixManager.sendDataOnSubscribeEvent("showPaymentModes", jSONObject, context);
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.secondVerify);
        phoenixCommonUtils.u4hrVG5i("secondVerify");
    }

    @Override // net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener
    public void onPromoSearchActivityDestroy(boolean result) throws JSONException {
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onPromoSearchActivityDestroy");
        if (result) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("step", "complete");
            Context context = this.context;
            if (context != null) {
                PhoenixManager.sendDataOnSubscribeEvent("showPaymentModes", jSONObject, context);
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 2);
            if (this.isSecondVerifyError) {
                this.isSecondVerifyError = false;
                jSONObject3.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "This is an internal Native Error");
                jSONObject3.put("step", "secondVerify");
            } else {
                jSONObject3.put(p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "user has cancelled the flow");
                jSONObject3.put("step", DirectFormItemType.CANCEL);
            }
            jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject3);
            Context context2 = this.context;
            if (context2 != null) {
                PhoenixManager.sendErrorOnSubscribeEvent$default("showPaymentModes", jSONObject2, context2, false, 8, null);
            }
        }
        Context context3 = this.context;
        if (context3 != null) {
            PhoenixManager.unRegisterAlwaysActiveReceiver("showPaymentModes", context3);
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.verify);
        phoenixCommonUtils.sgCXktTD(PhoenixCommonUtils.AAnYcst.showPromoList);
        phoenixCommonUtils.u4hrVG5i("");
        this.context = null;
    }

    @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
    public void onPromoSelected(String promoCode, int manualPromoCode, String paymentFilters, VerifyPromoResultListener listener) throws JSONException {
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "onPromoSelected");
        this.isManualPromocode = Integer.valueOf(manualPromoCode);
        this.offerText = promoCode;
        this.paymentFilters = paymentFilters;
        this.mPromoVerifyListener = listener;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "promoListVerify");
        jSONObject.put("promocode", promoCode);
        if (paymentFilters != null) {
            jSONObject.put("paymentFilter", new JSONObject(paymentFilters));
        }
        jSONObject.put("isManualOffer", manualPromoCode);
        Context context = this.context;
        if (context != null) {
            PhoenixManager.sendDataOnSubscribeEvent("showPaymentModes", jSONObject, context);
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.sgCXktTD(PhoenixCommonUtils.AAnYcst.promoListVerifyCompleted);
        phoenixCommonUtils.u4hrVG5i("promoListVerifyCompleted");
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void openPromoPayOptionsBottomSheet(String verticalName, String mid, Context mContext, FragmentManager fragmentManager, Double amount, JSONObject payMethodResponseJson, JSONObject verifyResponseDataJson) {
        NativeSdkPromoHelper nativeSdkPromoHelper;
        PhoenixShowPaymentModesProviderImpl phoenixShowPaymentModesProviderImpl;
        FragmentManager fragmentManager2;
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Object objFromJson = new Gson().fromJson(String.valueOf(payMethodResponseJson), new TypeToken<CJPayMethodResponse>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$openPromoPayOptionsBottomSheet$payMethodResponse$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) objFromJson;
        Object objFromJson2 = new Gson().fromJson(String.valueOf(verifyResponseDataJson), new TypeToken<PaytmSDKRequestClient.VerifyResponseData>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$openPromoPayOptionsBottomSheet$verifyResponseData$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = (PaytmSDKRequestClient.VerifyResponseData) objFromJson2;
        if (mid != null) {
            String strOZ7qYn = O0DWnU.oZ7qYn(mContext);
            Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "getSSOToken(...)");
            nativeSdkPromoHelper = new NativeSdkPromoHelper(mid, strOZ7qYn, verticalName, true);
        } else {
            nativeSdkPromoHelper = null;
        }
        NativeSdkPromoHelper nativeSdkPromoHelper2 = nativeSdkPromoHelper;
        if (amount == null || nativeSdkPromoHelper2 == null) {
            phoenixShowPaymentModesProviderImpl = this;
            fragmentManager2 = fragmentManager;
        } else {
            phoenixShowPaymentModesProviderImpl = this;
            fragmentManager2 = fragmentManager;
            nativeSdkPromoHelper2.openPromoPayOptionsBottomSheet(fragmentManager2, amount.doubleValue(), cJPayMethodResponse, verifyResponseData, phoenixShowPaymentModesProviderImpl);
        }
        if (nativeSdkPromoHelper2 != null) {
            nativeSdkPromoHelper2.setOnPromoActivityDestroyListener(this);
        }
        phoenixShowPaymentModesProviderImpl.context = mContext;
        phoenixShowPaymentModesProviderImpl.fragmentManager = fragmentManager2;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void promoListVerifyCompleted(JSONObject obj, JSONObject error) {
        JSONObject jSONObjectOptJSONObject;
        CJPayMethodResponse cJPayMethodResponse = null;
        if (error != null && error.length() > 0) {
            Object objOpt = error.opt("promoErrorUIType");
            if (objOpt == null) {
                objOpt = "popup";
            }
            if (Intrinsics.areEqual(objOpt, "popup")) {
                informErrorToPromoInterface(getNetworkErrorObject(error));
                return;
            } else {
                if (Intrinsics.areEqual(objOpt, "underline")) {
                    kotlinx.coroutines.JQAVH.aXYSYCVY(null, new AnonymousClass1(error, null), 1, null);
                    return;
                }
                return;
            }
        }
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = getVerifyResponseData(obj);
        if (obj != null && (jSONObjectOptJSONObject = obj.optJSONObject("paymentInstruments")) != null) {
            cJPayMethodResponse = (CJPayMethodResponse) new Gson().fromJson(jSONObjectOptJSONObject.toString(), new TypeToken<CJPayMethodResponse>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$promoListVerifyCompleted$payment_instruments$1$1
            }.getType());
        }
        VerifyPromoResultListener verifyPromoResultListener = this.mPromoVerifyListener;
        if (verifyPromoResultListener != null && obj != null) {
            verifyPromoResultListener.onVerifyPromoSuccess(cJPayMethodResponse, obj.optBoolean("isOfferApplied"), verifyResponseData);
        }
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.secondVerify);
        phoenixCommonUtils.u4hrVG5i("secondVerify");
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void resetStep(Context activity) {
        FragmentManager fragmentManager;
        UvR31Td uvR31TdRtsRj;
        UvR31Td uvR31TdRtsRj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        PhoenixManager.unRegisterAlwaysActiveReceiver("showPaymentModes", activity);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.pv6OM(PhoenixCommonUtils.LNd998w.verify);
        phoenixCommonUtils.sgCXktTD(PhoenixCommonUtils.AAnYcst.showPromoList);
        phoenixCommonUtils.u4hrVG5i("");
        FragmentManager fragmentManager2 = this.fragmentManager;
        Fragment fragmentIQPti = fragmentManager2 != null ? fragmentManager2.iQPti(PromoPayOptionsBottomSheet.class.getSimpleName()) : null;
        if (fragmentIQPti == null || (fragmentManager = this.fragmentManager) == null || (uvR31TdRtsRj = fragmentManager.rtsRj()) == null || (uvR31TdRtsRj2 = uvR31TdRtsRj.rtsRj(fragmentIQPti)) == null) {
            return;
        }
        uvR31TdRtsRj2.zPJpxWz();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void secondVerifyError(String error, String erroridentifier) {
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "secondVerifyError");
        this.isSecondVerifyError = true;
        kotlinx.coroutines.JQAVH.aXYSYCVY(null, new C27201(erroridentifier, this, error, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006b  */
    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void secondVerifySuccess(JSONObject payMethodResponseJson, JSONObject verifyResponseDataJson, JSONObject verifyResponseCart, boolean shouldHandleClearPromo) throws JSONException {
        String string;
        this.shouldHandleClearPromo = shouldHandleClearPromo;
        YcaGN.eszJ2B0a.eszJ2B0a("paytmDeferredCheckout:", "secondVerifySuccess");
        Object objFromJson = new Gson().fromJson(String.valueOf(payMethodResponseJson), new TypeToken<CJPayMethodResponse>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifySuccess$payMethodResponse$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) objFromJson;
        Object objFromJson2 = new Gson().fromJson(String.valueOf(verifyResponseDataJson), new TypeToken<PaytmSDKRequestClient.VerifyResponseData>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifySuccess$verifyResponseData$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
        PaytmSDKRequestClient.VerifyResponseData verifyResponseData = (PaytmSDKRequestClient.VerifyResponseData) objFromJson2;
        if (verifyResponseCart != null && verifyResponseCart.has("cart") && verifyResponseCart.getJSONObject("cart").has("pg_conv_fee_label")) {
            string = verifyResponseCart.getJSONObject("cart").getString("pg_conv_fee_label");
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
        } else {
            string = "";
        }
        if (verifyResponseCart != null) {
            Object objFromJson3 = new Gson().fromJson(verifyResponseCart.toString(), new TypeToken<CJRRechargeCart>() { // from class: net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProviderImpl$secondVerifySuccess$1$cjrRechargeCart$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
            CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) objFromJson3;
            PaytmSDKRequestClient.ConvFeeResponse convFeeResponse = new PaytmSDKRequestClient.ConvFeeResponse();
            convFeeResponse.setAggregatePGConvFee(cJRRechargeCart.getCart().getAggregatePGConvFee());
            convFeeResponse.setTotalAmtIncConvFee(cJRRechargeCart.getCart().getFinalPrice());
            if (!TextUtils.isEmpty(string)) {
                convFeeResponse.setConvFeeLabel(string);
            }
            verifyResponseData.setConvFeeResponse(convFeeResponse);
        }
        VerifyPromoResultListener verifyPromoResultListener = this.verifyListener;
        if (verifyPromoResultListener != null) {
            verifyPromoResultListener.onVerifyPromoSuccess(cJPayMethodResponse, true, verifyResponseData);
        }
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public final void setManualPromocode(Integer num) {
        this.isManualPromocode = num;
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setPaymentFilters(String str) {
        this.paymentFilters = str;
    }

    public final void setSecondVerifyError(boolean z10) {
        this.isSecondVerifyError = z10;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void showPromoList(JSONObject obj, Context activity) throws JSONException {
        NativeSdkPromoHelper nativeSdkPromoHelper;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.context = activity;
        try {
            Server server = p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION;
            if (obj != null) {
                String strD3penA = p497q7.LNd998w.d3penA(activity);
                Intrinsics.checkNotNullExpressionValue(strD3penA, "getSSOToken(...)");
                String strOptString = obj.optString(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                nativeSdkPromoHelper = new NativeSdkPromoHelper("", strD3penA, strOptString, ((PromoHelper.Configuration) PromoHelper.Configuration.class.newInstance()).setServer(server), true);
            } else {
                nativeSdkPromoHelper = null;
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener");
            if (obj != null) {
                if (nativeSdkPromoHelper != null) {
                    Double dValueOf = Double.valueOf(obj.optDouble("amount"));
                    String strOptString2 = obj.optString(p497q7.SFMiYa.INTENT_OFFER_LIST);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    nativeSdkPromoHelper.startPromoSearchActivity(activity, dValueOf, strOptString2, this);
                }
                if (nativeSdkPromoHelper != null) {
                    nativeSdkPromoHelper.setOnPromoActivityDestroyListener(this);
                }
            }
        } catch (IllegalAccessException e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("TravelHelper", String.valueOf(e10.getMessage()));
        } catch (InstantiationException e11) {
            YcaGN.eszJ2B0a.eszJ2B0a("TravelHelper", String.valueOf(e11.getMessage()));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("step", "showPromoList");
        jSONObject.put("issuccess", true);
        Context context = this.context;
        if (context != null) {
            PhoenixManager.sendDataOnSubscribeEvent("showPaymentModes", jSONObject, context);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixShowPaymentModesProvider
    public void clearPromoCode(final String promo, final boolean success, final JSONObject error) {
        Intrinsics.checkNotNullParameter(promo, "promo");
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.provider.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixShowPaymentModesProviderImpl.clearPromoCode$lambda$16(this.njNibPNp, promo, success, error);
            }
        });
    }
}
