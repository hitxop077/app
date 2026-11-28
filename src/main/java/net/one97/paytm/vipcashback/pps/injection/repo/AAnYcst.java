package net.one97.paytm.vipcashback.pps.injection.repo;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.Lx1jI;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.common.entity.vipcashback.CashBackTxnOrderStatus;
import net.one97.paytm.common.entity.vipcashback.ScratchCardCountModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements LNd998w {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2103AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $callbackListener;
        final /* synthetic */ ConcurrentHashMap<String, IVerticalCallbackListener<List<Item>>> $mapOfTxnWithRequestId;
        final /* synthetic */ String $source;
        final /* synthetic */ String $txn_id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(networkError, "networkError");
                if ((model instanceof CashBackTxnOrderStatus) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new XbU7b.MY3jR(model, networkError, i10)));
                    H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if ((model instanceof CashBackTxnOrderStatus) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new XbU7b.RFQ3AA8(model)));
                    H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2103AAnYcst(String str, String str2, ConcurrentHashMap<String, IVerticalCallbackListener<List<Item>>> concurrentHashMap, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Continuation<? super C2103AAnYcst> continuation) {
            super(2, continuation);
            this.$txn_id = str;
            this.$source = str2;
            this.$mapOfTxnWithRequestId = concurrentHashMap;
            this.$callbackListener = iVerticalCallbackListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2103AAnYcst c2103AAnYcst = new C2103AAnYcst(this.$txn_id, this.$source, this.$mapOfTxnWithRequestId, this.$callbackListener, continuation);
            c2103AAnYcst.L$0 = obj;
            return c2103AAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                this.$mapOfTxnWithRequestId.put(net.one97.paytm.vipcashback.utils.XbU7b.eszJ2B0a.dUI84(this.$txn_id, this.$source, new MY3jR(jmXmcSi)).performNetworkRequestWithId(), this.$callbackListener);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.vipcashback.pps.injection.repo.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((C2103AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ IVerticalCallbackListener<List<Item>> $callbackListener;
        final /* synthetic */ ConcurrentHashMap<String, IVerticalCallbackListener<List<Item>>> $mapOfTxnWithRequestId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.injection.repo.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2104MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public C2104MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkError) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(networkError, "networkError");
                if ((model instanceof ScratchCardCountModel) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new XbU7b.MY3jR(model, networkError, i10)));
                    H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if ((model instanceof ScratchCardCountModel) && YcaGN.rjljd6i(this.njNibPNp)) {
                    Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new XbU7b.RFQ3AA8(model)));
                    H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ConcurrentHashMap<String, IVerticalCallbackListener<List<Item>>> concurrentHashMap, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$mapOfTxnWithRequestId = concurrentHashMap;
            this.$callbackListener = iVerticalCallbackListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$mapOfTxnWithRequestId, this.$callbackListener, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                this.$mapOfTxnWithRequestId.put(net.one97.paytm.vipcashback.utils.XbU7b.eszJ2B0a.osx7Pl0E(new C2104MY3jR(jmXmcSi)).performNetworkRequestWithId(), this.$callbackListener);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.vipcashback.pps.injection.repo.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public ZKBAd aXYSYCVY(String txn_id, String source, String screenName, ConcurrentHashMap mapOfTxnWithRequestId) {
        Intrinsics.checkNotNullParameter(txn_id, "txn_id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(mapOfTxnWithRequestId, "mapOfTxnWithRequestId");
        AfGFIA afGFIA = new AfGFIA();
        String strRE2D9ww = Tp.N1vNRFSd.eszJ2B0a.rE2D9ww();
        String str = strRE2D9ww + ("?txn_id=" + txn_id + "&source=" + source);
        CashBackTxnOrderStatus cashBackTxnOrderStatus = new CashBackTxnOrderStatus();
        cashBackTxnOrderStatus.setUniqueIdentifier(txn_id);
        if (TextUtils.isEmpty(str)) {
            return afGFIA;
        }
        CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str, CommonMethods.eszJ2B0a.bzHsCEa(), cashBackTxnOrderStatus, null, afGFIA, screenName, CJRCommonNetworkCall.UserFacing.USER_FACING, 6, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : mapOfTxnWithRequestId);
        return afGFIA;
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public Object eLbhX59K(ConcurrentHashMap concurrentHashMap, IVerticalCallbackListener iVerticalCallbackListener, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(concurrentHashMap, iVerticalCallbackListener, null));
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public ZKBAd eszJ2B0a(String str) {
        AfGFIA afGFIA = new AfGFIA();
        String str2 = Tp.N1vNRFSd.eszJ2B0a.hFmLjv() + str;
        if (!TextUtils.isEmpty(str2)) {
            CommonUtility.eszJ2B0a.yxejkub(CJRCommonNetworkCall.MethodType.GET, str2, CommonMethods.eszJ2B0a.bzHsCEa(), new CashBackTxnOrderStatus(), null, afGFIA, "v7PostTxnCashback", CJRCommonNetworkCall.UserFacing.USER_FACING, 5, this.eszJ2B0a, (7168 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0 : 0, (7168 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0, (7168 & 4096) != 0 ? null : null);
        }
        return afGFIA;
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public Object zDWsfFRp(String str, String str2, ConcurrentHashMap concurrentHashMap, IVerticalCallbackListener iVerticalCallbackListener, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new C2103AAnYcst(str, str2, concurrentHashMap, iVerticalCallbackListener, null));
    }
}
