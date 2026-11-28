package net.one97.paytm.moneytransfer.base.repository.source.remote;

import Ef.CommonPayResponseModel;
import Ef.LitePayResponseModel;
import Ef.MerchantStatusResponse;
import Ef.PTCBody;
import Ef.PTCResponse;
import Ef.ResultInfo;
import Ff.BFFApiResponse;
import Ff.BFFTxnModel;
import Nj.UpiRefreshAccountResponse;
import Qj.ZQB7k;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.content.Context;
import android.os.Handler;
import android.os.PowerManager;
import android.text.TextUtils;
import com.android.volley.Header;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.google.gson.JsonSyntaxException;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.common.entity.wallet.CJRCashWallet;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.ContextualPaymentReqDetails;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import net.one97.paytm.upi.ppsmapper.WalletDataModel;
import org.json.JSONException;
import org.json.JSONObject;
import p230hf.PostpaidTransactionEligibilityResponse;
import p483po.MandateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Qq2TyU2J implements He.RFQ3AA8 {
    public static Qq2TyU2J eImdmIyv;
    public int aXYSYCVY;
    public IDClkQ0 bsO5Vo;
    public net.one97.paytm.pluginupi.common.model.AAnYcst dUI84;
    public int eLbhX59K;
    public final Context eszJ2B0a;
    public Handler ivfTYNl;
    public CheckStatusRequestModel jAM6dcNA;
    public PowerManager.WakeLock mTWLV;
    public String n84TFkA9;
    public final String oZ7qYn;
    public String[] osx7Pl0E;
    public boolean oyaOvpOs;
    public kotlinx.coroutines.IMpOqqn q1ORKN;
    public boolean qLLw0g;
    public He.MY3jR rJCQt16;
    public Runnable rjljd6i;
    public boolean rtsRj;
    public QLaNltKD uTIfLNK0;
    public IDClkQ0 uYRSwDm;
    public IDClkQ0 yxejkub;
    public Handler zDWsfFRp;
    public boolean zPJpxWz;
    public static final MY3jR sMxPLer = new MY3jR(null);
    public static final int c1pvtY = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function2 {
        final /* synthetic */ Df.AAnYcst $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ LitePayModel $model;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(LitePayModel litePayModel, Context context, CJRCommonNetworkCall.VerticalId verticalId, Df.AAnYcst aAnYcst) {
            super(2, Intrinsics.Kotlin.class, "performApiCall", "callLitePay$performApiCall(Lnet/one97/paytm/moneytransfer/base/repository/source/remote/MTRemoteDataSource;Lnet/one97/paytm/upi/ppsmapper/LitePayModel;Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/moneytransfer/merchantsdk/CommonCallback;Ljava/lang/String;Ljava/lang/String;)V", 0);
            this.$model = litePayModel;
            this.$context = context;
            this.$verticalId = verticalId;
            this.$callback = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Qq2TyU2J.zgyCN88q(Qq2TyU2J.this, this.$model, this.$context, this.$verticalId, this.$callback, str, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ int $firstPollDelay;
        final /* synthetic */ net.one97.paytm.pluginupi.common.model.U080F $requestModel;
        int label;
        final /* synthetic */ Qq2TyU2J this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ net.one97.paytm.pluginupi.common.model.U080F $requestModel;
            int label;
            final /* synthetic */ Qq2TyU2J this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Qq2TyU2J qq2TyU2J, net.one97.paytm.pluginupi.common.model.U080F u080f, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = qq2TyU2J;
                this.$requestModel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$requestModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.this$0.eszJ2B0a, this.$requestModel, CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
                this.this$0.aXYSYCVY++;
                p497q7.Lx1jI.cSLNcU("pollTransactionStatus()", "Incrementing mTransactionStatusPollCount (after firstPollDelay): " + this.this$0.aXYSYCVY);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(int i10, Qq2TyU2J qq2TyU2J, net.one97.paytm.pluginupi.common.model.U080F u080f, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$firstPollDelay = i10;
            this.this$0 = qq2TyU2J;
            this.$requestModel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$firstPollDelay, this.this$0, this.$requestModel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2d
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                int r7 = r6.$firstPollDelay
                long r4 = (long) r7
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L2d
                goto L43
            L2d:
                kotlinx.coroutines.MNBnd r7 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$GU39Hcg$MY3jR r1 = new net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$GU39Hcg$MY3jR
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J r3 = r6.this$0
                net.one97.paytm.pluginupi.common.model.U080F r4 = r6.$requestModel
                r5 = 0
                r1.<init>(r3, r4, r5)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                if (r7 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ He.MY3jR $callback;
        final /* synthetic */ CheckStatusRequestModel $checkStatusRequestModel;
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ Qq2TyU2J this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ He.MY3jR $callback;
            final /* synthetic */ CheckStatusRequestModel $checkStatusRequestModel;
            int label;
            final /* synthetic */ Qq2TyU2J this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = qq2TyU2J;
                this.$callback = mY3jR;
                this.$checkStatusRequestModel = checkStatusRequestModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$callback, this.$checkStatusRequestModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.zPJpxWz(this.$callback, CheckStatusRequestModel.aXYSYCVY(this.$checkStatusRequestModel, null, null, false, null, null, null, false, false, false, false, false, false, false, null, 0, false, null, 114687, null));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(long j10, Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$delayMs = j10;
            this.this$0 = qq2TyU2J;
            this.$callback = mY3jR;
            this.$checkStatusRequestModel = checkStatusRequestModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$delayMs, this.this$0, this.$callback, this.$checkStatusRequestModel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r8, r1, r7) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L45
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r8)
                long r4 = r7.$delayMs
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r7)
                if (r8 != r0) goto L2c
                goto L44
            L2c:
                kotlinx.coroutines.MNBnd r8 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$HicDZW$MY3jR r1 = new net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$HicDZW$MY3jR
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J r3 = r7.this$0
                He.MY3jR r4 = r7.$callback
                net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel r5 = r7.$checkStatusRequestModel
                r6 = 0
                r1.<init>(r3, r4, r5, r6)
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.HicDZW.dUI84(r8, r1, r7)
                if (r8 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Response.Listener {
        public final /* synthetic */ Continuation vo5p9AUA;

        public LNd998w(Continuation continuation) {
            this.vo5p9AUA = continuation;
        }

        @Override // com.android.volley.Response.Listener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.wallet.CJRCashWallet");
            CJRCashWallet cJRCashWallet = (CJRCashWallet) iJRPaytmDataModel;
            if (cJRCashWallet.getResponse() != null) {
                this.vo5p9AUA.resumeWith(Result.m429constructorimpl(cJRCashWallet));
                return;
            }
            Qq2TyU2J qq2TyU2J = Qq2TyU2J.this;
            Continuation continuation = this.vo5p9AUA;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(cJRCashWallet.getStatusCode(), qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.upi_some_went_wrong));
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Qq2TyU2J eszJ2B0a(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (Qq2TyU2J.eImdmIyv == null) {
                    Qq2TyU2J.eImdmIyv = new Qq2TyU2J(context, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return Qq2TyU2J.eImdmIyv;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Response.ErrorListener {
        public final /* synthetic */ Continuation njNibPNp;

        public N1vNRFSd(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.android.volley.Response.ErrorListener
        public final void onErrorResponse(VolleyError volleyError) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError);
            if (volleyError != null) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function2 {
        final /* synthetic */ Df.AAnYcst $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ LitePayModel $model;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(LitePayModel litePayModel, Context context, CJRCommonNetworkCall.VerticalId verticalId, Df.AAnYcst aAnYcst) {
            super(2, Intrinsics.Kotlin.class, "performApiCall", "callLitePay$performApiCall(Lnet/one97/paytm/moneytransfer/base/repository/source/remote/MTRemoteDataSource;Lnet/one97/paytm/upi/ppsmapper/LitePayModel;Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/moneytransfer/merchantsdk/CommonCallback;Ljava/lang/String;Ljava/lang/String;)V", 0);
            this.$model = litePayModel;
            this.$context = context;
            this.$verticalId = verticalId;
            this.$callback = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Qq2TyU2J.zgyCN88q(Qq2TyU2J.this, this.$model, this.$context, this.$verticalId, this.$callback, str, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ He.MY3jR $callback;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ He.MY3jR $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(He.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$callback = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setmErrorCode("UPI_POLLING_ERROR");
                this.$callback.onError(n1vNRFSd);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(He.MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$callback = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Qq2TyU2J.this.new W7Cnq5(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r9, r1, r8) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r9)
                goto L52
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1a:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3d
            L1e:
                kotlin.ResultKt.throwOnFailure(r9)
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J r9 = net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.this
                java.lang.String r9 = net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.dhljW(r9)
                java.lang.String r1 = "access$getTxnStartTime$p(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)
                int r9 = java.lang.Integer.parseInt(r9)
                long r4 = (long) r9
                r6 = 1000(0x3e8, double:4.94E-321)
                long r4 = r4 * r6
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r8)
                if (r9 != r0) goto L3d
                goto L51
            L3d:
                kotlinx.coroutines.MNBnd r9 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$W7Cnq5$MY3jR r1 = new net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J$W7Cnq5$MY3jR
                He.MY3jR r3 = r8.$callback
                r4 = 0
                r1.<init>(r3, r4)
                r8.label = r2
                java.lang.Object r9 = kotlinx.coroutines.HicDZW.dUI84(r9, r1, r8)
                if (r9 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.W7Cnq5.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.IntRef $expectedPollCount;
        final /* synthetic */ Function0<Unit> $nextPollAction;
        int label;
        final /* synthetic */ Qq2TyU2J this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0<Unit> $nextPollAction;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$nextPollAction = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$nextPollAction, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$nextPollAction.invoke();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Ref.IntRef intRef, Qq2TyU2J qq2TyU2J, Function0<Unit> function0, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$expectedPollCount = intRef;
            this.this$0 = qq2TyU2J;
            this.$nextPollAction = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$expectedPollCount, this.this$0, this.$nextPollAction, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00d3, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r11, r1, r10) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws wndzh.MY3jR {
            /*
                Method dump skipped, instruction units count: 217
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ Qq2TyU2J(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void ajI4U(Df.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.postpayment.model.CommonPayResponseModel");
        aAnYcst.onSuccess((CommonPayResponseModel) iJRPaytmDataModel);
    }

    public static final void asrpyB(Df.AAnYcst aAnYcst, VolleyError volleyError) {
        if (aAnYcst != null) {
            aAnYcst.onError(volleyError != null ? volleyError.networkResponse : null);
        }
    }

    public static final void ax4dV(LitePayModel litePayModel, Qq2TyU2J qq2TyU2J, String str, Df.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        HashMap extendedInfo = litePayModel.getExtendedInfo();
        if (Intrinsics.areEqual(extendedInfo != null ? (String) extendedInfo.get("autoPayRequired") : null, "true")) {
            p717xj.LNd998w.eszJ2B0a.osx7Pl0E(qq2TyU2J.eszJ2B0a, true, str, p746yj.VI3TfJlk.eszJ2B0a.rjljd6i(), p746yj.O5Z56VT6.eszJ2B0a.ivfTYNl());
        }
        if (aAnYcst != null) {
            aAnYcst.onSuccess((LitePayResponseModel) iJRPaytmDataModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: JsonSyntaxException -> 0x0027, TryCatch #1 {JsonSyntaxException -> 0x0027, blocks: (B:3:0x001f, B:5:0x0024, B:10:0x002e, B:13:0x0037, B:15:0x003d, B:22:0x0051, B:24:0x0059, B:34:0x0084, B:25:0x0060, B:28:0x0069, B:29:0x0070, B:32:0x0079, B:33:0x0080, B:35:0x0087, B:37:0x0094, B:39:0x009a, B:45:0x00a8, B:47:0x00ad, B:49:0x00b3, B:55:0x00c1, B:57:0x00c6, B:59:0x00cc, B:61:0x00d1, B:63:0x00d7, B:65:0x00dc, B:67:0x00e2, B:69:0x00e7, B:71:0x00ed, B:73:0x00f2, B:75:0x00f8, B:77:0x0100, B:79:0x0105, B:81:0x0109, B:83:0x010f, B:85:0x011f, B:87:0x0127, B:89:0x012c, B:90:0x0137, B:96:0x0149, B:98:0x0162, B:54:0x00bd, B:44:0x00a4), top: B:104:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4 A[Catch: JsonSyntaxException -> 0x0027, TryCatch #1 {JsonSyntaxException -> 0x0027, blocks: (B:3:0x001f, B:5:0x0024, B:10:0x002e, B:13:0x0037, B:15:0x003d, B:22:0x0051, B:24:0x0059, B:34:0x0084, B:25:0x0060, B:28:0x0069, B:29:0x0070, B:32:0x0079, B:33:0x0080, B:35:0x0087, B:37:0x0094, B:39:0x009a, B:45:0x00a8, B:47:0x00ad, B:49:0x00b3, B:55:0x00c1, B:57:0x00c6, B:59:0x00cc, B:61:0x00d1, B:63:0x00d7, B:65:0x00dc, B:67:0x00e2, B:69:0x00e7, B:71:0x00ed, B:73:0x00f2, B:75:0x00f8, B:77:0x0100, B:79:0x0105, B:81:0x0109, B:83:0x010f, B:85:0x011f, B:87:0x0127, B:89:0x012c, B:90:0x0137, B:96:0x0149, B:98:0x0162, B:54:0x00bd, B:44:0x00a4), top: B:104:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd A[Catch: JsonSyntaxException -> 0x0027, TryCatch #1 {JsonSyntaxException -> 0x0027, blocks: (B:3:0x001f, B:5:0x0024, B:10:0x002e, B:13:0x0037, B:15:0x003d, B:22:0x0051, B:24:0x0059, B:34:0x0084, B:25:0x0060, B:28:0x0069, B:29:0x0070, B:32:0x0079, B:33:0x0080, B:35:0x0087, B:37:0x0094, B:39:0x009a, B:45:0x00a8, B:47:0x00ad, B:49:0x00b3, B:55:0x00c1, B:57:0x00c6, B:59:0x00cc, B:61:0x00d1, B:63:0x00d7, B:65:0x00dc, B:67:0x00e2, B:69:0x00e7, B:71:0x00ed, B:73:0x00f2, B:75:0x00f8, B:77:0x0100, B:79:0x0105, B:81:0x0109, B:83:0x010f, B:85:0x011f, B:87:0x0127, B:89:0x012c, B:90:0x0137, B:96:0x0149, B:98:0x0162, B:54:0x00bd, B:44:0x00a4), top: B:104:0x001f }] */
    public static final void cNOKsX(Qq2TyU2J qq2TyU2J, p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, WalletDataModel walletDataModel, String str, String str2, boolean z10, IJRPaytmDataModel response) {
        String mid;
        String orderId;
        String merchantStatus;
        Intrinsics.checkNotNullParameter(response, "response");
        p497q7.Lx1jI.cSLNcU(MTPostTxnV2.INSTANCE.eszJ2B0a(), "Response " + response);
        try {
            MerchantStatusResponse merchantStatusResponse = response instanceof MerchantStatusResponse ? (MerchantStatusResponse) response : null;
            net.one97.paytm.pluginupi.common.model.AAnYcst merchantStatusBody = merchantStatusResponse != null ? merchantStatusResponse.getMerchantStatusBody() : null;
            if (merchantStatusBody != null) {
                String merchantStatus2 = merchantStatusBody.getMerchantStatus();
                if (merchantStatus2 == null) {
                    merchantStatus = merchantStatusBody.getMerchantStatus();
                } else {
                    int iHashCode = merchantStatus2.hashCode();
                    if (iHashCode != -1882253182) {
                        if (iHashCode != 1228132078) {
                            if (iHashCode == 2008727669 && merchantStatus2.equals("TXN_FAILURE")) {
                                merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue();
                            } else {
                                merchantStatus = merchantStatusBody.getMerchantStatus();
                            }
                        } else if (merchantStatus2.equals("TXN_SUCCESS")) {
                            merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue();
                        } else {
                            merchantStatus = merchantStatusBody.getMerchantStatus();
                        }
                    } else if (merchantStatus2.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING)) {
                        merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue();
                    } else {
                        merchantStatus = merchantStatusBody.getMerchantStatus();
                    }
                }
                merchantStatusBody.setMerchantStatus(merchantStatus);
            }
            CWlPQz9u cWlPQz9u = new CWlPQz9u();
            CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
            if (merchantStatusBody == null || (mid = merchantStatusBody.getMid()) == null) {
                mid = walletDataModel.getMid();
            } else {
                if (StringsKt.isBlank(mid)) {
                    mid = null;
                }
                if (mid == null) {
                    mid = walletDataModel.getMid();
                }
            }
            mY3jR.setMid(mid);
            if (merchantStatusBody == null || (orderId = merchantStatusBody.getOrderId()) == null) {
                orderId = walletDataModel.getOrderId();
            } else {
                if (StringsKt.isBlank(orderId)) {
                    orderId = null;
                }
                if (orderId == null) {
                    orderId = walletDataModel.getOrderId();
                }
            }
            mY3jR.setOrderId(orderId);
            mY3jR.setmMessage(merchantStatusBody != null ? merchantStatusBody.getMessage() : null);
            mY3jR.setSeqNo(merchantStatusBody != null ? merchantStatusBody.getSeqNo() : null);
            mY3jR.setmRc(merchantStatusBody != null ? merchantStatusBody.getResponse() : null);
            mY3jR.setApiStatus(merchantStatusBody != null ? merchantStatusBody.getMerchantStatus() : null);
            mY3jR.setmStatus(merchantStatusBody != null ? merchantStatusBody.getMerchantStatus() : null);
            cWlPQz9u.setmDetails(mY3jR);
            if (merchantStatusBody != null) {
                merchantStatusBody.setMobileAppData(cWlPQz9u);
            }
            if (merchantStatusBody == null) {
                qq2TyU2J.wzitIAJ8(interfaceC1457MY3jR, null);
                return;
            }
            if (merchantStatusBody.getMerchantStatus() == null) {
                qq2TyU2J.wzitIAJ8(interfaceC1457MY3jR, null);
                return;
            }
            if (!StringsKt.equals(merchantStatusBody.getMerchantStatus(), net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue(), true)) {
                qq2TyU2J.dSqtT();
                merchantStatusBody.setSuccess(!StringsKt.equals(merchantStatusBody.getMerchantStatus(), net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue(), true));
                interfaceC1457MY3jR.eszJ2B0a(merchantStatusBody);
                return;
            }
            Object mobileAppData = merchantStatusBody.getMobileAppData();
            CWlPQz9u.MY3jR mY3jR2 = mobileAppData instanceof CWlPQz9u.MY3jR ? (CWlPQz9u.MY3jR) mobileAppData : null;
            if (mY3jR2 != null) {
                mY3jR2.setHeader(qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_post_txn_primary_status_pending));
            }
            qq2TyU2J.dUI84 = merchantStatusBody;
            try {
                qq2TyU2J.ksKCnVS(interfaceC1457MY3jR, walletDataModel, str, str2, merchantStatusBody, null, z10);
            } catch (JsonSyntaxException e10) {
                e = e10;
                qq2TyU2J = qq2TyU2J;
                interfaceC1457MY3jR = interfaceC1457MY3jR;
                JsonSyntaxException jsonSyntaxException = e;
                qq2TyU2J.dSqtT();
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(jsonSyntaxException);
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.oZ7qYn(true, false, false, false, 12, null));
                interfaceC1457MY3jR.onError(n1vNRFSd);
            }
        } catch (JsonSyntaxException e11) {
            e = e11;
        }
    }

    public static final Unit cSo0B(Function2 function2, String str, Double d10, String str2) {
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(str2));
        Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        function2.invoke(str, doubleOrNull != null ? String.valueOf(doubleOrNull.doubleValue() + d10.doubleValue()) : null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0056 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ff A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0115 A[Catch: JsonSyntaxException -> 0x0030, TryCatch #0 {JsonSyntaxException -> 0x0030, blocks: (B:3:0x0021, B:5:0x0028, B:7:0x002c, B:12:0x0038, B:16:0x004a, B:18:0x0050, B:20:0x0056, B:22:0x005a, B:25:0x0060, B:28:0x0068, B:30:0x007f, B:32:0x0083, B:35:0x0089, B:38:0x0092, B:40:0x009f, B:42:0x00b0, B:43:0x00b7, B:45:0x00cc, B:47:0x00d8, B:49:0x00e4, B:54:0x00ee, B:56:0x00ff, B:58:0x0115, B:59:0x0118, B:15:0x0041), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x013d A[Catch: JsonSyntaxException -> 0x0137, TryCatch #1 {JsonSyntaxException -> 0x0137, blocks: (B:63:0x0130, B:69:0x013d, B:71:0x0143, B:72:0x0146, B:74:0x0175, B:76:0x017b, B:77:0x0182, B:79:0x018c), top: B:84:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0143 A[Catch: JsonSyntaxException -> 0x0137, TryCatch #1 {JsonSyntaxException -> 0x0137, blocks: (B:63:0x0130, B:69:0x013d, B:71:0x0143, B:72:0x0146, B:74:0x0175, B:76:0x017b, B:77:0x0182, B:79:0x018c), top: B:84:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0175 A[Catch: JsonSyntaxException -> 0x0137, TryCatch #1 {JsonSyntaxException -> 0x0137, blocks: (B:63:0x0130, B:69:0x013d, B:71:0x0143, B:72:0x0146, B:74:0x0175, B:76:0x017b, B:77:0x0182, B:79:0x018c), top: B:84:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017b A[Catch: JsonSyntaxException -> 0x0137, TryCatch #1 {JsonSyntaxException -> 0x0137, blocks: (B:63:0x0130, B:69:0x013d, B:71:0x0143, B:72:0x0146, B:74:0x0175, B:76:0x017b, B:77:0x0182, B:79:0x018c), top: B:84:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x018c A[Catch: JsonSyntaxException -> 0x0137, TRY_LEAVE, TryCatch #1 {JsonSyntaxException -> 0x0137, blocks: (B:63:0x0130, B:69:0x013d, B:71:0x0143, B:72:0x0146, B:74:0x0175, B:76:0x017b, B:77:0x0182, B:79:0x018c), top: B:84:0x0090 }] */
    public static final void e0iijGfH(final Qq2TyU2J qq2TyU2J, final CheckStatusRequestModel checkStatusRequestModel, He.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        He.MY3jR mY3jR2;
        Qq2TyU2J qq2TyU2J2;
        CWlPQz9u.MY3jR transactionStatus;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcstIqeJCB;
        String status;
        String str;
        String rc2;
        boolean z10;
        String str2;
        IDClkQ0 iDClkQ0;
        String str3;
        BFFTxnModel bFFTxnModel;
        BFFApiResponse apiResponse;
        final He.MY3jR mY3jR3 = mY3jR;
        qq2TyU2J.zPJpxWz = false;
        p497q7.Lx1jI.cSLNcU("pollTransactionStatus()", "Response " + iJRPaytmDataModel);
        try {
            if (checkStatusRequestModel.getFetchFromBFF()) {
                BFFTxnModel bFFTxnModel2 = iJRPaytmDataModel instanceof BFFTxnModel ? (BFFTxnModel) iJRPaytmDataModel : null;
                if (bFFTxnModel2 != null) {
                    transactionStatus = bFFTxnModel2.getTransactionStatus();
                } else {
                    transactionStatus = null;
                }
                aAnYcstIqeJCB = qq2TyU2J.iqeJCB(transactionStatus);
                if (aAnYcstIqeJCB == null) {
                    if (checkStatusRequestModel.getFetchFromBFF()) {
                        qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                        return;
                    }
                    if (iJRPaytmDataModel instanceof BFFTxnModel) {
                        bFFTxnModel = (BFFTxnModel) iJRPaytmDataModel;
                    } else {
                        bFFTxnModel = null;
                    }
                    if (bFFTxnModel != null) {
                        apiResponse = bFFTxnModel.getApiResponse();
                    } else {
                        apiResponse = null;
                    }
                    if (apiResponse != null) {
                        qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                        return;
                    }
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    n1vNRFSd.setmErrorCode(apiResponse.getResponseCode());
                    n1vNRFSd.setAlertMessage(apiResponse.getResponseMessage());
                    mY3jR3.onError(n1vNRFSd);
                    return;
                }
                if (transactionStatus != null) {
                    status = transactionStatus.getStatus();
                } else {
                    status = null;
                }
                try {
                    if (status != null) {
                        qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                        return;
                    }
                    if (StringsKt.equals(status, Ef.Lx1jI.PENDING.getValue(), true)) {
                        transactionStatus.setHeader(qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_post_txn_primary_status_pending));
                        qq2TyU2J.dUI84 = aAnYcstIqeJCB;
                        str3 = qq2TyU2J.n84TFkA9;
                        if (str3 != null) {
                            qq2TyU2J.g6RGH0(str3, status, transactionStatus.getRc());
                        }
                        qq2TyU2J.jwHWK(aAnYcstIqeJCB, null, new Function0() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.SFMiYa
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Qq2TyU2J.fJF5ikJ(this.njNibPNp, mY3jR3, checkStatusRequestModel);
                            }
                        }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.U080F
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Qq2TyU2J.xtDvlagA(mY3jR3, (net.one97.paytm.pluginupi.common.model.AAnYcst) obj);
                            }
                        }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Qq2TyU2J.kuaYnerb(this.njNibPNp, mY3jR3, checkStatusRequestModel, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
                            }
                        });
                        return;
                    }
                    if (StringsKt.equals(status, Ef.Lx1jI.FAILURE.getValue(), true)) {
                        str = qq2TyU2J.n84TFkA9;
                        if (str != null) {
                            qq2TyU2J.g6RGH0(str, status, transactionStatus.getRc());
                        }
                        qq2TyU2J.tLvuDX9();
                        qq2TyU2J.gGesuy64();
                        mY3jR3.eszJ2B0a(aAnYcstIqeJCB);
                        return;
                    }
                    rc2 = transactionStatus.getRc();
                    Context context = qq2TyU2J.eszJ2B0a;
                    if (!checkStatusRequestModel.getIsLiteFlow() || checkStatusRequestModel.getIsLiteAutoPayFlow()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    net.one97.paytm.pluginupi.lite.XbU7b.oZ7qYn(context, z10, status, transactionStatus.getRc(), null, 16, null);
                    if (!qq2TyU2J.iH2Sq1o7(rc2)) {
                        str2 = qq2TyU2J.n84TFkA9;
                        if (str2 != null) {
                            qq2TyU2J.g6RGH0(str2, status, rc2);
                        }
                        Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "transaction_status_terminal", TuplesKt.to("txnId", checkStatusRequestModel.getTxnId()), TuplesKt.to("status", "FAILURE"), TuplesKt.to("rc", rc2));
                        qq2TyU2J.tLvuDX9();
                        qq2TyU2J.gGesuy64();
                        mY3jR3.eszJ2B0a(aAnYcstIqeJCB);
                    }
                    long jUahdTd = ((long) UhFXwfhx.pOWyalWZ.q1ORKN().uahdTd()) * 1000;
                    qq2TyU2J.oyaOvpOs = true;
                    qq2TyU2J.n84TFkA9 = rc2;
                    iDClkQ0 = qq2TyU2J.bsO5Vo;
                    if (iDClkQ0 != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    try {
                        qq2TyU2J.bsO5Vo = kotlinx.coroutines.Lx1jI.zDWsfFRp(qq2TyU2J.hFmLjv(), null, null, new HicDZW(jUahdTd, qq2TyU2J, mY3jR3, checkStatusRequestModel, null), 3, null);
                        return;
                    } catch (JsonSyntaxException e10) {
                        e = e10;
                        qq2TyU2J2 = qq2TyU2J;
                        mY3jR2 = mY3jR3;
                        qq2TyU2J2.tLvuDX9();
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e);
                        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                        n1vNRFSd2.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.oZ7qYn(false, false, false, false, 12, null));
                        mY3jR2.onError(n1vNRFSd2);
                        return;
                    }
                } catch (JsonSyntaxException e11) {
                    e = e11;
                    qq2TyU2J2 = mY3jR3;
                }
            } else {
                Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.transaction.UpiPluginTransactionStatusModel.TransactionStatus");
                transactionStatus = (CWlPQz9u.MY3jR) iJRPaytmDataModel;
            }
            aAnYcstIqeJCB = qq2TyU2J.iqeJCB(transactionStatus);
            if (aAnYcstIqeJCB == null) {
                if (checkStatusRequestModel.getFetchFromBFF()) {
                    qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                    return;
                }
                if (iJRPaytmDataModel instanceof BFFTxnModel) {
                    bFFTxnModel = (BFFTxnModel) iJRPaytmDataModel;
                } else {
                    bFFTxnModel = null;
                }
                if (bFFTxnModel != null) {
                    apiResponse = bFFTxnModel.getApiResponse();
                } else {
                    apiResponse = null;
                }
                if (apiResponse != null) {
                    qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                    return;
                }
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd3.setmErrorCode(apiResponse.getResponseCode());
                n1vNRFSd3.setAlertMessage(apiResponse.getResponseMessage());
                mY3jR3.onError(n1vNRFSd3);
                return;
            }
            if (transactionStatus != null) {
                status = transactionStatus.getStatus();
            } else {
                status = null;
            }
            if (status != null) {
                qq2TyU2J.nCkWf(mY3jR3, null, checkStatusRequestModel);
                return;
            }
            if (StringsKt.equals(status, Ef.Lx1jI.PENDING.getValue(), true)) {
                transactionStatus.setHeader(qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_post_txn_primary_status_pending));
                qq2TyU2J.dUI84 = aAnYcstIqeJCB;
                str3 = qq2TyU2J.n84TFkA9;
                if (str3 != null) {
                    qq2TyU2J.g6RGH0(str3, status, transactionStatus.getRc());
                }
                qq2TyU2J.jwHWK(aAnYcstIqeJCB, null, new Function0() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.SFMiYa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Qq2TyU2J.fJF5ikJ(this.njNibPNp, mY3jR3, checkStatusRequestModel);
                    }
                }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.xtDvlagA(mY3jR3, (net.one97.paytm.pluginupi.common.model.AAnYcst) obj);
                    }
                }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qq2TyU2J.kuaYnerb(this.njNibPNp, mY3jR3, checkStatusRequestModel, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
                    }
                });
                return;
            }
            if (StringsKt.equals(status, Ef.Lx1jI.FAILURE.getValue(), true)) {
                str = qq2TyU2J.n84TFkA9;
                if (str != null) {
                    qq2TyU2J.g6RGH0(str, status, transactionStatus.getRc());
                }
                qq2TyU2J.tLvuDX9();
                qq2TyU2J.gGesuy64();
                mY3jR3.eszJ2B0a(aAnYcstIqeJCB);
                return;
            }
            rc2 = transactionStatus.getRc();
            Context context2 = qq2TyU2J.eszJ2B0a;
            if (checkStatusRequestModel.getIsLiteFlow()) {
                z10 = true;
            } else {
                z10 = true;
            }
            net.one97.paytm.pluginupi.lite.XbU7b.oZ7qYn(context2, z10, status, transactionStatus.getRc(), null, 16, null);
            if (!qq2TyU2J.iH2Sq1o7(rc2)) {
                long jUahdTd2 = ((long) UhFXwfhx.pOWyalWZ.q1ORKN().uahdTd()) * 1000;
                qq2TyU2J.oyaOvpOs = true;
                qq2TyU2J.n84TFkA9 = rc2;
                iDClkQ0 = qq2TyU2J.bsO5Vo;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                qq2TyU2J.bsO5Vo = kotlinx.coroutines.Lx1jI.zDWsfFRp(qq2TyU2J.hFmLjv(), null, null, new HicDZW(jUahdTd2, qq2TyU2J, mY3jR3, checkStatusRequestModel, null), 3, null);
                return;
            }
            str2 = qq2TyU2J.n84TFkA9;
            if (str2 != null) {
                qq2TyU2J.g6RGH0(str2, status, rc2);
            }
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "transaction_status_terminal", TuplesKt.to("txnId", checkStatusRequestModel.getTxnId()), TuplesKt.to("status", "FAILURE"), TuplesKt.to("rc", rc2));
            qq2TyU2J.tLvuDX9();
            qq2TyU2J.gGesuy64();
            mY3jR3.eszJ2B0a(aAnYcstIqeJCB);
        } catch (JsonSyntaxException e12) {
            e = e12;
            mY3jR2 = mY3jR3;
            qq2TyU2J2 = qq2TyU2J;
        }
    }

    public static final void e13FQ6(Df.AAnYcst aAnYcst, VolleyError volleyError) {
        aAnYcst.onError(volleyError != null ? volleyError.networkResponse : null);
    }

    public static final void elpzZmY(Df.RFQ3AA8 rfq3aa8, IJRPaytmDataModel iJRPaytmDataModel) {
        NetworkResponse networkResponse;
        byte[] bArr;
        PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponse = iJRPaytmDataModel instanceof PostpaidTransactionEligibilityResponse ? (PostpaidTransactionEligibilityResponse) iJRPaytmDataModel : null;
        String str = (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null || (bArr = networkResponse.data) == null) ? null : new String(bArr, Charsets.UTF_8);
        if (str == null) {
            str = "";
        }
        if (postpaidTransactionEligibilityResponse != null) {
            rfq3aa8.onSuccess(str, postpaidTransactionEligibilityResponse);
        } else {
            rfq3aa8.onError(null, false);
        }
    }

    public static final void fDw2PHn(HashMap map, He.RFQ3AA8.MY3jR mY3jR, Qq2TyU2J qq2TyU2J, boolean z10, String str) throws wndzh.MY3jR {
        if (str != null) {
            map.put(PYiNAdIe.eszJ2B0a.f39Y7N(), str);
        }
        map.put(PYiNAdIe.eszJ2B0a.cjTabE5(), z10 ? "true" : SDKConstants.FALSE);
        mY3jR.eszJ2B0a(map);
        CLlibHawkeyeEventBuilder cLlibHawkeyeEventBuilder = new CLlibHawkeyeEventBuilder();
        if (str == null) {
            str = "NA";
        }
        cLlibHawkeyeEventBuilder.setCustomMessage("polling_resumed: " + z10 + ", reason: " + str).setScreenName(GlDZha1l.eszJ2B0a.akPTh9t()).setFlow(ZbNvtLI.eszJ2B0a.wH5JEJI()).setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(qq2TyU2J.eszJ2B0a);
    }

    public static final Unit fJF5ikJ(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
        qq2TyU2J.zPJpxWz(mY3jR, CheckStatusRequestModel.aXYSYCVY(checkStatusRequestModel, null, null, false, null, null, null, false, false, false, false, false, false, false, null, 0, false, null, 114687, null));
        return Unit.INSTANCE;
    }

    public static final Unit iQJlO(He.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        mY3jR.eszJ2B0a(it2);
        return Unit.INSTANCE;
    }

    public static final void iQPti(Df.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        if (aAnYcst != null) {
            aAnYcst.onSuccess((MandateResponse) iJRPaytmDataModel);
        }
    }

    public static final Unit ixFdeR(He.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        mY3jR.eszJ2B0a(it2);
        return Unit.INSTANCE;
    }

    public static final void k3b39g5(final Qq2TyU2J qq2TyU2J, final He.MY3jR mY3jR, final CheckStatusRequestModel checkStatusRequestModel, VolleyError volleyError) {
        qq2TyU2J.zPJpxWz = false;
        Intrinsics.checkNotNull(volleyError, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.network.UpiPluginCustomVolleyError");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        com.android.volley.NetworkResponse networkResponse = n1vNRFSd.networkResponse;
        int i10 = networkResponse != null ? networkResponse.statusCode : -1;
        if (i10 == -1) {
            qq2TyU2J.jwHWK(qq2TyU2J.dUI84, n1vNRFSd, new Function0() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Qq2TyU2J.r1Qlf(this.njNibPNp, mY3jR, checkStatusRequestModel);
                }
            }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.iQJlO(mY3jR, (net.one97.paytm.pluginupi.common.model.AAnYcst) obj);
                }
            }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.pe41HzYS(this.njNibPNp, mY3jR, checkStatusRequestModel, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
                }
            });
        } else if (i10 != 429) {
            qq2TyU2J.nCkWf(mY3jR, n1vNRFSd, checkStatusRequestModel);
        } else {
            qq2TyU2J.k85yoboL(n1vNRFSd, mY3jR, checkStatusRequestModel);
        }
    }

    public static final Unit kuaYnerb(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        qq2TyU2J.nCkWf(mY3jR, n1vNRFSd, checkStatusRequestModel);
        return Unit.INSTANCE;
    }

    public static final void leZeY(Df.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        UpiRefreshAccountResponse upiRefreshAccountResponse = iJRPaytmDataModel instanceof UpiRefreshAccountResponse ? (UpiRefreshAccountResponse) iJRPaytmDataModel : null;
        if (upiRefreshAccountResponse != null) {
            mY3jR.eszJ2B0a(upiRefreshAccountResponse);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage("Invalid refresh account response");
        n1vNRFSd.setmErrorCode("BA_E_002");
        mY3jR.onError(n1vNRFSd);
    }

    public static final void nZaGFW(He.AAnYcst aAnYcst, Qq2TyU2J qq2TyU2J, IJRPaytmDataModel iJRPaytmDataModel) {
        p497q7.Lx1jI.cSLNcU("checkTransactionStatusOnce()", "Response " + iJRPaytmDataModel);
        try {
            Ef.MY3jR mY3jR = iJRPaytmDataModel instanceof Ef.MY3jR ? (Ef.MY3jR) iJRPaytmDataModel : null;
            CWlPQz9u.MY3jR transactionStatus = mY3jR != null ? mY3jR.getTransactionStatus() : null;
            if (transactionStatus != null) {
                aAnYcst.eszJ2B0a(transactionStatus, mY3jR.getRawResponse());
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode("UPI_POLLING_ERROR");
            aAnYcst.onError(n1vNRFSd);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(qq2TyU2J.eszJ2B0a, e10, "H5", "check status parsing failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setmErrorCode("UPI_POLLING_ERROR");
            aAnYcst.onError(n1vNRFSd2);
        }
    }

    public static final Unit pGHyP(Qq2TyU2J qq2TyU2J, LitePayModel litePayModel, CJRCommonNetworkCall.VerticalId verticalId, Context context, Df.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Df.AAnYcst aAnYcst2;
        CJRCommonNetworkCall.VerticalId verticalId2;
        LitePayModel litePayModel2;
        Qq2TyU2J qq2TyU2J2;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            String amount = litePayModel.getAmount();
            String strName = verticalId.name();
            aAnYcst2 = aAnYcst;
            AAnYcst aAnYcst3 = qq2TyU2J.new AAnYcst(litePayModel, context, verticalId, aAnYcst2);
            qq2TyU2J2 = qq2TyU2J;
            litePayModel2 = litePayModel;
            verticalId2 = verticalId;
            qq2TyU2J2.o2Yc6s8(null, amount, strName, aAnYcst3);
        } else {
            aAnYcst2 = aAnYcst;
            verticalId2 = verticalId;
            litePayModel2 = litePayModel;
            qq2TyU2J2 = qq2TyU2J;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            qq2TyU2J2.o2Yc6s8((String) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K(), litePayModel2.getAmount(), verticalId2.name(), qq2TyU2J2.new RFQ3AA8(litePayModel2, context, verticalId2, aAnYcst2));
        }
        return Unit.INSTANCE;
    }

    public static final void pIeOLUO0(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode(p332kp.Gyx10a.uTIfLNK0);
        interfaceC1457MY3jR.onError(n1vNRFSd);
    }

    public static final Unit pe41HzYS(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        qq2TyU2J.nCkWf(mY3jR, n1vNRFSd, checkStatusRequestModel);
        return Unit.INSTANCE;
    }

    public static final Unit pjLCAo(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
        qq2TyU2J.zPJpxWz(mY3jR, CheckStatusRequestModel.aXYSYCVY(checkStatusRequestModel, null, null, false, null, null, null, false, false, false, false, false, false, false, null, 0, false, null, 114687, null));
        return Unit.INSTANCE;
    }

    public static final void pv6OM(Qq2TyU2J qq2TyU2J, String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        com.android.volley.NetworkResponse networkResponse;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError);
        if (volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
            n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
            n1vNRFSd.setmErrorCode(String.valueOf(n1vNRFSd.networkResponse.statusCode));
            n1vNRFSd.setAlertMessage(qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.upi_post_txn_error));
            n1vNRFSd.setUrl(str);
        } else {
            n1vNRFSd.setmErrorCode(String.valueOf((volleyError == null || (networkResponse = volleyError.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode)));
            n1vNRFSd.setAlertMessage(qq2TyU2J.eszJ2B0a.getString(net.one97.paytm.moneytransfer.XR9Xco.upi_post_txn_error));
            n1vNRFSd.setUrl(str);
        }
        mY3jR.onError(n1vNRFSd);
    }

    public static final void qCP0O(Df.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.postpayment.model.CommonPayResponseModel");
        aAnYcst.onSuccess((CommonPayResponseModel) iJRPaytmDataModel);
    }

    public static final void qTUhfZ(Df.MY3jR mY3jR, VolleyError volleyError) {
        mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError));
    }

    public static final Unit r1Qlf(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
        qq2TyU2J.zPJpxWz(mY3jR, CheckStatusRequestModel.aXYSYCVY(checkStatusRequestModel, null, null, false, null, null, null, false, false, false, false, false, false, false, null, 0, false, null, 114687, null));
        return Unit.INSTANCE;
    }

    public static final void rCZ0V(Df.AAnYcst aAnYcst, VolleyError volleyError) {
        if (aAnYcst != null) {
            aAnYcst.onError(volleyError != null ? volleyError.networkResponse : null);
        }
    }

    public static final void rE2D9ww(He.AAnYcst aAnYcst, VolleyError volleyError) {
        String string;
        com.android.volley.NetworkResponse networkResponse;
        p497q7.Lx1jI.cSLNcU("checkTransactionStatusOnce()", "Error " + volleyError);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null;
        if (n1vNRFSd == null) {
            n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            if (volleyError == null || (networkResponse = volleyError.networkResponse) == null || (string = Integer.valueOf(networkResponse.statusCode).toString()) == null) {
                string = "UPI_POLLING_ERROR";
            }
            n1vNRFSd.setmErrorCode(string);
        }
        aAnYcst.onError(n1vNRFSd);
    }

    public static final void rxiMtKDl(Df.RFQ3AA8 rfq3aa8, VolleyError volleyError) {
        rfq3aa8.onError(volleyError != null ? volleyError.networkResponse : null, volleyError instanceof TimeoutError);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    public static final void sgCXktTD(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        String merchantStatus;
        Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.postpayment.model.PTCResponse");
        PTCResponse pTCResponse = (PTCResponse) iJRPaytmDataModel;
        net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponsePlugin = pTCResponse.getPtcBody().getBaseUpiResponsePlugin();
        String merchantStatus2 = pTCResponse.getPtcBody().getBaseUpiResponsePlugin().getMerchantStatus();
        if (merchantStatus2 == null) {
            merchantStatus = pTCResponse.getPtcBody().getBaseUpiResponsePlugin().getMerchantStatus();
        } else {
            int iHashCode = merchantStatus2.hashCode();
            if (iHashCode != -1882253182) {
                if (iHashCode != 1228132078) {
                    if (iHashCode == 2008727669 && merchantStatus2.equals("TXN_FAILURE")) {
                        merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE.getValue();
                    } else {
                        merchantStatus = pTCResponse.getPtcBody().getBaseUpiResponsePlugin().getMerchantStatus();
                    }
                } else if (merchantStatus2.equals("TXN_SUCCESS")) {
                    pTCResponse.getPtcBody().getBaseUpiResponsePlugin().setSuccess(true);
                    merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS.getValue();
                } else {
                    merchantStatus = pTCResponse.getPtcBody().getBaseUpiResponsePlugin().getMerchantStatus();
                }
            } else if (merchantStatus2.equals(TxNotifyData.PAYMENT_STATUS_TXN_PENDING)) {
                merchantStatus = net.one97.paytm.upi.transaction.common.models.VVpVRy.PENDING.getValue();
            } else {
                merchantStatus = pTCResponse.getPtcBody().getBaseUpiResponsePlugin().getMerchantStatus();
            }
        }
        baseUpiResponsePlugin.setMerchantStatus(merchantStatus);
        mY3jR.eszJ2B0a(pTCResponse.getPtcBody().getBaseUpiResponsePlugin());
    }

    public static final void u4hrVG5i(Qq2TyU2J qq2TyU2J, p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, WalletDataModel walletDataModel, String str, String str2, boolean z10, VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) error;
        com.android.volley.NetworkResponse networkResponse = n1vNRFSd.networkResponse;
        if (networkResponse == null || networkResponse.statusCode != -1) {
            qq2TyU2J.wzitIAJ8(interfaceC1457MY3jR, n1vNRFSd);
        } else {
            qq2TyU2J.ksKCnVS(interfaceC1457MY3jR, walletDataModel, str, str2, qq2TyU2J.dUI84, n1vNRFSd, z10);
        }
    }

    public static final void vBYu1(Qq2TyU2J qq2TyU2J, p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, WalletDataModel walletDataModel, String str, String str2, boolean z10) {
        qq2TyU2J.k1RnCK1W(interfaceC1457MY3jR, walletDataModel, str, str2, z10);
    }

    public static final Unit xtDvlagA(He.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        mY3jR.eszJ2B0a(it2);
        return Unit.INSTANCE;
    }

    public static final void yRhi0ouT(Df.AAnYcst aAnYcst, VolleyError volleyError) {
        aAnYcst.onError(volleyError != null ? volleyError.networkResponse : null);
    }

    public static final Unit yeAakhkZ(Qq2TyU2J qq2TyU2J, He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        qq2TyU2J.nCkWf(mY3jR, n1vNRFSd, checkStatusRequestModel);
        return Unit.INSTANCE;
    }

    public static final void zgyCN88q(final Qq2TyU2J qq2TyU2J, final LitePayModel litePayModel, Context context, CJRCommonNetworkCall.VerticalId verticalId, final Df.AAnYcst aAnYcst, String str, String str2) {
        qq2TyU2J.oFBLnx7(str, str2, litePayModel);
        qq2TyU2J.gbFHS2(litePayModel.getAmount(), str2, litePayModel, true);
        final String str3 = UpiGTMLoader.pv6OM().rjEcYLh() + "?deviceId=" + net.one97.paytm.pluginupi.common.utils.VVpVRy.rJCQt16(qq2TyU2J.eszJ2B0a) + "&requestId=" + litePayModel.getTxnId();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        LitePayResponseModel litePayResponseModel = new LitePayResponseModel("", "", "", "", "", "", "");
        String channelCode = litePayModel.getChannelCode();
        if (channelCode == null) {
            channelCode = Pk.MY3jR.eszJ2B0a;
        }
        Intrinsics.checkNotNull(channelCode);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, qq2TyU2J.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, str3, litePayResponseModel, null, qq2TyU2J.h50zL1N(context, channelCode), qq2TyU2J.xAepMXB(context, litePayModel).toString(), new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.EY5bX
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.ax4dV(litePayModel, qq2TyU2J, str3, aAnYcst, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.asrpyB(aAnYcst, volleyError);
            }
        }, SDKConstants.GA_LABEL_LITE_PAY_FLOW), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
    }

    public final void aB0u11(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR callback, WalletDataModel model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put(p497q7.Lx1jI.zDWsfFRp, p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        String strHdY4U1I = p497q7.Lx1jI.hdY4U1I();
        Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
        String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        map.put("tokenType", upperCase);
        final String strT6vEnjR = UhFXwfhx.pOWyalWZ.q1ORKN().t6vEnjR();
        HashMap map2 = new HashMap();
        map2.put("mid", model.getMid());
        if (model.getOrderId() != null) {
        }
        if (model.getRefId() != null) {
        }
        map2.put("createNonQRDeepLink", String.valueOf(model.getCreateNonQRDeepLink()));
        String property = System.getProperty("http.agent");
        if (property != null) {
        }
        map2.put("CHANNEL_ID", model.getChannelId());
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strT6vEnjR, new PTCResponse(new PTCBody(new ResultInfo("", "", "", false), new net.one97.paytm.pluginupi.common.model.AAnYcst())), map2, map, jQ1un5PA(model).toString(), new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.XbU7b
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.sgCXktTD(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.W7Cnq5
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.pv6OM(this.njNibPNp, strT6vEnjR, callback, volleyError);
            }
        }, SDKConstants.MULTI_PTC_STATUS), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
    }

    public final Map bJd1xA(Context context, CheckStatusRequestModel checkStatusRequestModel) {
        HashMap map = new HashMap();
        map.put("flowType", checkStatusRequestModel.getFlow());
        String txnId = checkStatusRequestModel.getTxnId();
        if (txnId != null) {
            map.put("txnId", txnId);
        }
        String txnAmount = checkStatusRequestModel.getTxnAmount();
        if (txnAmount != null) {
            if (StringsKt.isBlank(txnAmount)) {
                txnAmount = null;
            }
            if (txnAmount != null) {
                map.put("txnAmount", txnAmount);
            }
        }
        map.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(context));
        map.put("channelCode", net.one97.paytm.pluginupi.common.utils.Gyx10a.yxejkub());
        map.toString();
        return map;
    }

    public final JSONObject bYzRfh(Map params, HashMap map) {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject(params);
        if (map != null) {
            try {
                if (map.size() > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Object obj : map.entrySet()) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        Map.Entry entry = (Map.Entry) obj;
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        String str = (String) key;
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        try {
                            jSONObject2.put(str, (String) value);
                        } catch (JSONException e10) {
                            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                        }
                    }
                    jSONObject.put("extendedInfo", jSONObject2);
                }
            } catch (JSONException e11) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e11);
            }
        }
        return jSONObject;
    }

    @Override // He.RFQ3AA8
    public boolean bsO5Vo() {
        return false;
    }

    public final String cn2fu(String str, String str2) {
        String strRtsRj = net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(this.eszJ2B0a);
        String string = new JSONObject().put("operationType", "SYNC_BIO_AUTH_DETAILS").put("prefferedAccRefId", str).put("preferredAccRefId", str).put("preferredAccountRefId", str).put("deviceId", strRtsRj).put("mobile", net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(this.eszJ2B0a)).put("requestId", str2).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void dSqtT() {
        Handler handler = this.zDWsfFRp;
        if (handler != null) {
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacksAndMessages(null);
            this.zDWsfFRp = null;
        }
        Handler handler2 = this.ivfTYNl;
        if (handler2 != null) {
            Intrinsics.checkNotNull(handler2);
            handler2.removeCallbacksAndMessages(null);
            this.ivfTYNl = null;
            this.rjljd6i = null;
        }
    }

    @Override // He.RFQ3AA8
    public void dUI84(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR callback, UpiPluginCommonPayRequestModelPlugin model) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        ZQB7k.cn2fu(this.eszJ2B0a).bzHsCEa(callback, this.eszJ2B0a, model);
    }

    public final void eS7gMnr() {
        try {
            PowerManager.WakeLock wakeLock = this.mTWLV;
            if (wakeLock != null) {
                if (!wakeLock.isHeld()) {
                    wakeLock = null;
                }
                if (wakeLock != null) {
                    wakeLock.release();
                }
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.eszJ2B0a, e10, "MTRemoteDataSource.releaseWakeLock", "release_wakelock_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        this.mTWLV = null;
    }

    public final void g6RGH0(String str, String str2, String str3) {
        try {
            new CLlibHawkeyeEventBuilder().setCustomMessage("cooldown_outcome: " + str + " -> " + str2 + " (" + str3 + ")").setScreenName(GlDZha1l.eszJ2B0a.akPTh9t()).setFlow(ZbNvtLI.eszJ2B0a.buZWv2l()).setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(this.eszJ2B0a);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        } finally {
            this.oyaOvpOs = false;
            this.n84TFkA9 = null;
        }
    }

    public final void gGesuy64() {
        this.rJCQt16 = null;
        this.jAM6dcNA = null;
        this.rtsRj = false;
    }

    public final void gbFHS2(String str, String str2, LitePayModel litePayModel, boolean z10) {
        Pair pairRrOpSI;
        HashMap extendedInfo;
        HashMap extendedInfo2;
        if (str2 == null || (pairRrOpSI = UpiUtilsKT.eszJ2B0a.rrOpSI(str2, str, z10)) == null) {
            return;
        }
        if (litePayModel.getExtendedInfo() == null) {
            litePayModel.mK94T(new HashMap());
        }
        String str3 = (String) pairRrOpSI.getFirst();
        if (str3 != null && (extendedInfo2 = litePayModel.getExtendedInfo()) != null) {
        }
        String str4 = (String) pairRrOpSI.getSecond();
        if (str4 == null || (extendedInfo = litePayModel.getExtendedInfo()) == null) {
            return;
        }
    }

    public final HashMap h50zL1N(Context context, String channel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("channel-token", p497q7.LNd998w.d3penA(context));
        map.put("channel", channel);
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.osx7Pl0E(map);
        map.toString();
        return map;
    }

    public final QLaNltKD hFmLjv() {
        kotlinx.coroutines.IMpOqqn iMpOqqn = this.q1ORKN;
        if (iMpOqqn == null || !iMpOqqn.isActive()) {
            this.q1ORKN = S104V.aXYSYCVY(null, 1, null);
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            kotlinx.coroutines.IMpOqqn iMpOqqn2 = this.q1ORKN;
            Intrinsics.checkNotNull(iMpOqqn2);
            this.uTIfLNK0 = YcaGN.eszJ2B0a(ujGBKKwAXYSYCVY.plus(iMpOqqn2));
        }
        QLaNltKD qLaNltKD = this.uTIfLNK0;
        Intrinsics.checkNotNull(qLaNltKD);
        return qLaNltKD;
    }

    public final void hykDcAq(He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
        int i10;
        int i11;
        if (checkStatusRequestModel == null || (i10 = this.aXYSYCVY) >= (i11 = this.eLbhX59K)) {
            return;
        }
        this.rJCQt16 = mY3jR;
        this.jAM6dcNA = checkStatusRequestModel;
        this.rtsRj = true;
        O0DWnU.eszJ2B0a("Polling", "Stored pending state for resume. PollCount: " + i10 + " / " + i11);
    }

    public final boolean iH2Sq1o7(String str) {
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        if (mY3jR.q1ORKN().baCZg(str) && !this.oyaOvpOs) {
            return mY3jR.q1ORKN().f6F84m(this.eszJ2B0a);
        }
        return false;
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst iqeJCB(CWlPQz9u.MY3jR mY3jR) {
        return Kf.LNd998w.eszJ2B0a(this.eszJ2B0a, mY3jR);
    }

    @Override // He.RFQ3AA8
    public String ivfTYNl() {
        return "";
    }

    @Override // He.RFQ3AA8
    public int jAM6dcNA() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    public void jAMNa31d(String str) {
        String[] strArr;
        List<String> listSplit;
        List listEmptyList;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str == null || (listSplit = new Regex(",").split(str, 0)) == null) {
            strArr = new String[0];
        } else {
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    } else if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listEmptyList == null || (strArr = (String[]) listEmptyList.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
        }
        owktvLvb(strArr);
        this.eLbhX59K = tV9jQB5().length;
    }

    public final JSONObject jQ1un5PA(WalletDataModel walletDataModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
        jSONObject2.put(p497q7.Lx1jI.ivfTYNl, walletDataModel.getVersion());
        jSONObject2.put("channelId", walletDataModel.getChannelId());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("mid", walletDataModel.getMid());
        jSONObject3.put("paymentMode", walletDataModel.getPaymentMode());
        if (walletDataModel.getOrderId() != null) {
            jSONObject3.put("orderId", walletDataModel.getOrderId());
        }
        if (walletDataModel.getRefId() != null) {
            jSONObject3.put("refId", walletDataModel.getRefId());
        }
        jSONObject3.put("deviceId", walletDataModel.getDeviceId());
        jSONObject3.put("requestType", walletDataModel.getRequestType());
        jSONObject3.put(PayUtility.WEBSITE, walletDataModel.getWebsite());
        HashMap extendedInfo = walletDataModel.getExtendedInfo();
        if (extendedInfo != null) {
            jSONObject3.put("extendInfo", extendedInfo);
        }
        String riskExtendInfo = walletDataModel.getRiskExtendInfo();
        if (riskExtendInfo != null) {
            jSONObject3.put(PayUtility.RISK_INFO_NATIVE_PLUS, riskExtendInfo);
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put(PayUtility.CURRENCY, walletDataModel.getCurrency());
        jSONObject4.put("value", walletDataModel.getAmount());
        jSONObject3.put("txnAmount", jSONObject4);
        String passCodeToken = walletDataModel.getPassCodeToken();
        if (passCodeToken != null) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(SDKConstants.TWOFA_REQUIRED, walletDataModel.getTwoFARequired());
            jSONObject5.put(SDKConstants.PASSCODE_TOKEN, passCodeToken);
            jSONObject5.put("addMoneyTxnId", walletDataModel.getAddMoneyTxnId());
            jSONObject3.put(SDKConstants.TWOFA_CONFIG, jSONObject5);
        }
        if (walletDataModel.getExtendedInfo() != null) {
            HashMap extendedInfo2 = walletDataModel.getExtendedInfo();
            Integer numValueOf = extendedInfo2 != null ? Integer.valueOf(extendedInfo2.size()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > 0) {
                JSONObject jSONObject6 = new JSONObject();
                HashMap extendedInfo3 = walletDataModel.getExtendedInfo();
                Set setEntrySet = extendedInfo3 != null ? extendedInfo3.entrySet() : null;
                Intrinsics.checkNotNull(setEntrySet);
                Iterator it2 = setEntrySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    String str = (String) entry.getKey();
                    try {
                        jSONObject6.put(str != null ? str : "", (String) entry.getValue());
                    } catch (JSONException e10) {
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                    }
                }
                jSONObject6.put("mercUnqRef", walletDataModel.getMid());
                jSONObject6.put("udf1", "");
                jSONObject6.put("additionalInfo", "");
                jSONObject3.put("extendInfo", jSONObject6);
            }
        }
        jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject2);
        jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
        return jSONObject;
    }

    public final void jwHWK(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Function0 function0, Function1 function1, Function1 function2) {
        if (this.qLLw0g) {
            O0DWnU.eszJ2B0a("Polling", "continuePollingWithCoroutines: suppressed (terminal/stop)");
            tLvuDX9();
            return;
        }
        O0DWnU.eszJ2B0a("Polling", this.aXYSYCVY + " " + this.eLbhX59K);
        Ref.IntRef intRef = new Ref.IntRef();
        int i10 = this.aXYSYCVY;
        intRef.element = i10;
        if (i10 <= this.eLbhX59K) {
            if (i10 == 0) {
                int i11 = i10 + 1;
                this.aXYSYCVY = i11;
                intRef.element = i11;
            }
            zlPyDfl();
            this.yxejkub = kotlinx.coroutines.Lx1jI.zDWsfFRp(hFmLjv(), null, null, new XbU7b(intRef, this, function0, null), 3, null);
            return;
        }
        if (aAnYcst != null) {
            function1.invoke(aAnYcst);
            tLvuDX9();
        } else {
            function2.invoke(n1vNRFSd);
            tLvuDX9();
        }
    }

    public final void k1RnCK1W(final p270ip.MY3jR.InterfaceC1457MY3jR callback, final WalletDataModel walletDataModel, final String requestTag, final String screenName, final boolean z10) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(walletDataModel, "walletDataModel");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            p497q7.Lx1jI.cSLNcU(MTPostTxnV2.INSTANCE.eszJ2B0a(), "Network not available");
            wzitIAJ8(callback, null);
            return;
        }
        if (z10) {
            p497q7.Lx1jI.cSLNcU(MTPostTxnV2.INSTANCE.eszJ2B0a(), "skipApiTimer : true ");
        }
        if (this.zDWsfFRp == null && !z10) {
            Handler handler = new Handler();
            this.zDWsfFRp = handler;
            Runnable runnable = new Runnable() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    Qq2TyU2J.pIeOLUO0(callback);
                }
            };
            String txnStartTime = this.oZ7qYn;
            Intrinsics.checkNotNullExpressionValue(txnStartTime, "txnStartTime");
            handler.postDelayed(runnable, ((long) Integer.parseInt(txnStartTime)) * 1000);
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put(p497q7.Lx1jI.zDWsfFRp, p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        String strHdY4U1I = p497q7.Lx1jI.hdY4U1I();
        Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
        String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        map.put("tokenType", upperCase);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, UhFXwfhx.pOWyalWZ.q1ORKN().fhDfH(), new MerchantStatusResponse(new net.one97.paytm.pluginupi.common.model.AAnYcst()), null, map, r5PETn(this.eszJ2B0a, walletDataModel.getOrderId(), walletDataModel.getRefId(), walletDataModel.getMid(), walletDataModel.getQrCodeId(), walletDataModel.getMvpa()).toString(), new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.LNd998w
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.cNOKsX(this.njNibPNp, callback, walletDataModel, requestTag, screenName, z10, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.N1vNRFSd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.u4hrVG5i(this.njNibPNp, callback, walletDataModel, requestTag, screenName, z10, volleyError);
            }
        }, "MerchantCheckStatus"), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
        this.aXYSYCVY++;
        p497q7.Lx1jI.cSLNcU(MTPostTxnV2.INSTANCE.eszJ2B0a(), "Incrementing mTransactionStatusPollCount : " + this.aXYSYCVY);
    }

    public final void k85yoboL(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final He.MY3jR mY3jR, final CheckStatusRequestModel checkStatusRequestModel) {
        String strPfHToxF = pfHToxF(n1vNRFSd);
        if (strPfHToxF == null || strPfHToxF.length() == 0) {
            nCkWf(mY3jR, n1vNRFSd, checkStatusRequestModel);
            new AnalyticsEventBuilder("429").action(ZbNvtLI.eszJ2B0a.tcmO9O8A()).category(checkStatusRequestModel.getApiTag()).label(1, "NO_POLLING_FOUND").label(2, String.valueOf(this.aXYSYCVY)).logMoneyTransferEvent(this.eszJ2B0a);
        } else {
            jAMNa31d(strPfHToxF);
            jwHWK(this.dUI84, n1vNRFSd, new Function0() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.H8UuVVi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Qq2TyU2J.pjLCAo(this.njNibPNp, mY3jR, checkStatusRequestModel);
                }
            }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.LksRT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.ixFdeR(mY3jR, (net.one97.paytm.pluginupi.common.model.AAnYcst) obj);
                }
            }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.RkdvoZ
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.yeAakhkZ(this.njNibPNp, mY3jR, checkStatusRequestModel, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj);
                }
            });
            new AnalyticsEventBuilder("429").action(ZbNvtLI.eszJ2B0a.tcmO9O8A()).category(checkStatusRequestModel.getApiTag()).label(1, strPfHToxF).label(2, String.valueOf(this.aXYSYCVY)).logMoneyTransferEvent(this.eszJ2B0a);
        }
    }

    public final void ksKCnVS(final p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, final WalletDataModel walletDataModel, final String str, final String str2, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final boolean z10) {
        O0DWnU.eszJ2B0a("IntentPolling", this.aXYSYCVY + " " + this.eLbhX59K);
        if (this.aXYSYCVY > this.eLbhX59K) {
            if (aAnYcst == null) {
                wzitIAJ8(interfaceC1457MY3jR, n1vNRFSd);
                return;
            } else {
                interfaceC1457MY3jR.eszJ2B0a(aAnYcst);
                dSqtT();
                return;
            }
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new Handler();
        }
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            this.aXYSYCVY = i10 + 1;
        }
        Handler handler = this.ivfTYNl;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.Gyx10a
                @Override // java.lang.Runnable
                public final void run() {
                    Qq2TyU2J.vBYu1(this.njNibPNp, interfaceC1457MY3jR, walletDataModel, str, str2, z10);
                }
            }, ((long) Integer.parseInt(tV9jQB5()[this.aXYSYCVY - 1])) * 1000);
        }
    }

    @Override // He.RFQ3AA8
    public void mTWLV(Context context, p230hf.AAnYcst request, final Df.RFQ3AA8 callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "postpaid_eligibility_invoked", TuplesKt.to("source", request.aXYSYCVY()), TuplesKt.to("lendingFlow", request.eszJ2B0a()));
        String strFUgw8K = UhFXwfhx.pOWyalWZ.q1ORKN().fUgw8K();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        map.put("lending-flow", request.eszJ2B0a());
        map.put("source", request.aXYSYCVY());
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, strFUgw8K, new PostpaidTransactionEligibilityResponse(null, null, null, null, null, 31, null), null, map, null, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.XR9Xco
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.elpzZmY(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.IMpOqqn
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.rxiMtKDl(callback, volleyError);
            }
        }, "PostpaidTransactionEligibility"), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    @Override // He.RFQ3AA8
    public void n84TFkA9() {
        String[] strArr;
        List<String> listSplit;
        List listEmptyList;
        this.qLLw0g = false;
        this.aXYSYCVY = 0;
        tLvuDX9();
        gGesuy64();
        this.dUI84 = null;
        String strF65E22u = UpiGTMLoader.pv6OM().f65E22u();
        if (TextUtils.isEmpty(strF65E22u)) {
            return;
        }
        if (strF65E22u == null || (listSplit = new Regex(",").split(strF65E22u, 0)) == null) {
            strArr = new String[0];
        } else {
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    } else if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listEmptyList == null || (strArr = (String[]) listEmptyList.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
        }
        owktvLvb(strArr);
        this.eLbhX59K = tV9jQB5().length;
    }

    public final void nCkWf(He.MY3jR mY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, CheckStatusRequestModel checkStatusRequestModel) {
        String string;
        com.android.volley.NetworkResponse networkResponse;
        tLvuDX9();
        if (this.n84TFkA9 != null) {
            if (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null || (string = Integer.valueOf(networkResponse.statusCode).toString()) == null) {
                string = SDKConstants.UNKNOWN;
            }
            g6RGH0(this.n84TFkA9, "ERROR", string);
        }
        if (this.dUI84 != null) {
            hykDcAq(mY3jR, checkStatusRequestModel);
            mY3jR.eszJ2B0a(this.dUI84);
        } else {
            if (n1vNRFSd != null) {
                mY3jR.onError(n1vNRFSd);
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.networkResponse = new com.android.volley.NetworkResponse(-1, (byte[]) null, true, System.currentTimeMillis(), (List<Header>) null);
            mY3jR.onError(n1vNRFSd2);
        }
    }

    public final void o2Yc6s8(final String str, String txnAmount, String verticalId, final Function2 performApiCall) {
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(performApiCall, "performApiCall");
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(txnAmount));
        final Double doubleOrNull = strOsx7Pl0E != null ? StringsKt.toDoubleOrNull(strOsx7Pl0E) : null;
        if (doubleOrNull == null) {
            performApiCall.invoke(str, null);
        } else {
            UpiPluginUPILiteInteractor.eszJ2B0a.fDw2PHn(net.one97.paytm.pluginupi.common.utils.VVpVRy.oyaOvpOs(this.eszJ2B0a), verticalId, YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.cSo0B(performApiCall, str, doubleOrNull, (String) obj);
                }
            });
        }
    }

    public final void oFBLnx7(String str, String str2, LitePayModel litePayModel) {
        if (str != null) {
            try {
                if (str.length() == 0 || str2 == null || str2.length() == 0 || litePayModel.getAmount().length() <= 0) {
                    return;
                }
                Pair pairSupclA = UpiPluginUPILiteInteractor.eszJ2B0a.supclA(true, Double.parseDouble(str), Double.parseDouble(str2), Double.parseDouble(litePayModel.getAmount()), (16 & 16) != 0);
                if (litePayModel.getExtendedInfo() == null) {
                    litePayModel.mK94T(new HashMap());
                }
                HashMap extendedInfo = litePayModel.getExtendedInfo();
                if (extendedInfo != null) {
                }
                HashMap extendedInfo2 = litePayModel.getExtendedInfo();
                if (extendedInfo2 != null) {
                }
            } catch (Exception unused) {
            }
        }
    }

    public final Object oG3PNj(String str, String str2, boolean z10, Continuation continuation) throws JSONException {
        String strCn2fu = UpiGTMLoader.pv6OM().cn2fu();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
        String strHdY4U1I = p497q7.Lx1jI.hdY4U1I();
        Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
        String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        map.put("tokenType", upperCase);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject2.put("mid", str);
        }
        jSONObject2.put("is2faDetailsRequired", "YES");
        jSONObject2.put("txnType", SDKConstants.P2M);
        jSONObject.put("request", jSONObject2);
        new HashMap().put("Accept-Encoding", "gzip");
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            Intrinsics.checkNotNull(strCn2fu);
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strCn2fu, new CJRCashWallet(), null, map, jSONObject.toString(), new LNd998w(safeContinuation), new N1vNRFSd(safeContinuation), "WalletCheckBalance"), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(n1vNRFSd)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // He.RFQ3AA8
    public void oZ7qYn(CheckStatusRequestModel checkStatusRequestModel, final He.AAnYcst callback) {
        Intrinsics.checkNotNullParameter(checkStatusRequestModel, "checkStatusRequestModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("MTRemoteDataSource", "check_transaction_status_once", TuplesKt.to("txnId", checkStatusRequestModel.getTxnId()));
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode("-1");
            callback.onError(n1vNRFSd);
            return;
        }
        String strOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.oZ7qYn(checkStatusRequestModel.getAddMultiLingualSupport(), checkStatusRequestModel.getAddSuccessRevampSupport(), checkStatusRequestModel.getAddShareReceiptSupport(), false, 8, null);
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        Ef.MY3jR mY3jR = new Ef.MY3jR();
        Map mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eszJ2B0a(this.eszJ2B0a, checkStatusRequestModel.getTxnId());
        Intrinsics.checkNotNull(mapEszJ2B0a, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        HashMap map = (HashMap) mapEszJ2B0a;
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strOZ7qYn, mY3jR, map, (HashMap) mapOZ7qYn, null, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.NUIvmoc
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.nZaGFW(callback, this, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.O5Z56VT6
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.rE2D9ww(callback, volleyError);
            }
        }, checkStatusRequestModel.getApiTag()), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
    }

    public final String oZuW0(boolean z10, boolean z11) {
        String strZ3luKc = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc();
        long jIvfTYNl = p497q7.ZQB7k.eszJ2B0a.ivfTYNl();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(UhFXwfhx.pOWyalWZ.q1ORKN().qIyFhFZs());
        sb2.append("?requestId=" + strZ3luKc);
        sb2.append("&requestTimestamp=" + jIvfTYNl);
        sb2.append("&multiLanguage=true");
        if (z10) {
            sb2.append("&isShareReceipt=true");
        }
        if (z11) {
            sb2.append("&paymentSummaryCard=true");
        }
        return sb2.toString();
    }

    @Override // He.RFQ3AA8
    public void onDestroy() {
        tLvuDX9();
        gGesuy64();
        this.dUI84 = null;
        kotlinx.coroutines.IMpOqqn iMpOqqn = this.q1ORKN;
        if (iMpOqqn != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iMpOqqn, null, 1, null);
        }
        this.q1ORKN = null;
        this.uTIfLNK0 = null;
    }

    @Override // He.RFQ3AA8
    public void osx7Pl0E(He.RFQ3AA8.MY3jR simpleCallback) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(simpleCallback, "simpleCallback");
        HashMap map = new HashMap();
        if (!this.rtsRj) {
            O0DWnU.eszJ2B0a("Polling", "onPollingResume: No pending state to resume");
            return;
        }
        if (this.zPJpxWz) {
            O0DWnU.eszJ2B0a("Polling", "onPollingResume: API already in progress, skipping resume");
            return;
        }
        He.MY3jR mY3jR = this.rJCQt16;
        CheckStatusRequestModel checkStatusRequestModel = this.jAM6dcNA;
        if (mY3jR == null || checkStatusRequestModel == null) {
            O0DWnU.eszJ2B0a("Polling", "onPollingResume: Stored callback or model is null, clearing state");
            gGesuy64();
            return;
        }
        int i10 = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        if (i10 >= i11) {
            O0DWnU.eszJ2B0a("Polling", "onPollingResume: Polling limit already reached (" + i10 + " >= " + i11 + ")");
            gGesuy64();
            return;
        }
        O0DWnU.eszJ2B0a("Polling", "onPollingResume: Resuming polling. PollCount: " + i10 + " / " + i11);
        this.rtsRj = false;
        this.rJCQt16 = null;
        this.jAM6dcNA = null;
        fDw2PHn(map, simpleCallback, this, true, null);
        zPJpxWz(mY3jR, CheckStatusRequestModel.aXYSYCVY(checkStatusRequestModel, null, null, false, null, null, null, false, false, false, false, false, false, false, null, 0, false, null, 114687, null));
    }

    public final void owktvLvb(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.osx7Pl0E = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    public final void pCNha() {
        String[] strArr;
        List<String> listSplit;
        List listEmptyList;
        this.aXYSYCVY = 0;
        dSqtT();
        String strLMYBjm1Z = UhFXwfhx.pOWyalWZ.q1ORKN().lMYBjm1Z();
        if (TextUtils.isEmpty(strLMYBjm1Z)) {
            return;
        }
        if (strLMYBjm1Z == null || (listSplit = new Regex(",").split(strLMYBjm1Z, 0)) == null) {
            strArr = new String[0];
        } else {
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    } else if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            if (listEmptyList == null || (strArr = (String[]) listEmptyList.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
        }
        owktvLvb(strArr);
        this.eLbhX59K = tV9jQB5().length;
    }

    public final String pfHToxF(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        try {
            com.android.volley.NetworkResponse networkResponse = n1vNRFSd.networkResponse;
            List<Header> list = networkResponse != null ? networkResponse.allHeaders : null;
            if (list != null) {
                for (Header header : list) {
                    if (StringsKt.equals(header.getName(), "pollduration", true)) {
                        return header.getValue();
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e6  */
    public final JSONObject pwNLHN6(Context context, CommonPayDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        map.put("device-id", ZTkvew3.c1pvtY(context));
        map.put("mobile", ZTkvew3.fk0tr(context, Boolean.FALSE));
        map.put("seq-no", model.getTxnId());
        map.put("channel-code", model.getChannelCode());
        String mPin = model.getMPin();
        if (mPin != null && mPin.length() != 0) {
            map.put("mpin", model.getMPin());
        }
        String bioAuthCred = model.getBioAuthCred();
        if (bioAuthCred != null && bioAuthCred.length() != 0) {
            map.put("bioAuthCred", model.getBioAuthCred());
        }
        String payeeVa = model.getPayeeVa();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = payeeVa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put("payee-va", lowerCase);
        String payerVa = model.getPayerVa();
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase2 = payerVa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        map.put("payer-va", lowerCase2);
        map.put("amount", model.getAmount());
        String note = model.getNote();
        if (note != null && note.length() != 0) {
            map.put("note", model.getNote());
        }
        map.put("pre-approved", "M");
        map.put("payee-name", model.getPayeeName());
        String txnSubType = model.getTxnSubType();
        if (txnSubType != null && txnSubType.length() != 0) {
            map.put("txnSubType", model.getTxnSubType());
        }
        map.put("payerAccRefId", model.getPayerAccRefId());
        String globalAddressType = model.getGlobalAddressType();
        if (globalAddressType == null) {
            globalAddressType = "ACCOUNTIFSC";
        } else {
            if (StringsKt.isBlank(globalAddressType)) {
                globalAddressType = null;
            }
            if (globalAddressType == null) {
                globalAddressType = "ACCOUNTIFSC";
            }
        }
        map.put("global-address-type", globalAddressType);
        String payeeMcc = model.getPayeeMcc();
        if (payeeMcc == null || payeeMcc.length() == 0) {
            map.put("payee-mcc", "0000");
        } else {
            map.put("payee-mcc", model.getPayeeMcc());
        }
        map.put("payee-type", model.getNet.one97.paytm.common.entity.wallet.CJRQRScanResultModel.KEY_PAYEE_TYPE java.lang.String());
        map.put("txn-type", model.getTxnType());
        map.put(PayUtility.CURRENCY, "INR");
        String refId = model.getRefId();
        if (refId != null && refId.length() != 0) {
            map.put("ref-id", model.getRefId());
        }
        String payeeMobileNo = model.getPayeeMobileNo();
        if (payeeMobileNo != null && payeeMobileNo.length() != 0) {
            map.put("payeeMobileNo", model.getPayeeMobileNo());
        }
        map.put("initiation-mode", model.getInitiationMode());
        String purpose = model.getPurpose();
        if (purpose != null && purpose.length() != 0) {
            map.put("purpose", model.getPurpose());
        }
        String str = model.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_MERCHANT_ID java.lang.String();
        if (str != null && str.length() != 0) {
            map.put(SDKConstants.KEY_MERCHANT_ID, model.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_MERCHANT_ID java.lang.String());
        }
        String data = model.getData();
        if (data != null && data.length() != 0) {
            map.put("data", model.getData());
        }
        String onusMerchant = model.getOnusMerchant();
        if (onusMerchant != null && onusMerchant.length() != 0) {
            map.put("onusMerchant", model.getOnusMerchant());
        }
        map.put(CJRConstants.APP, "net.one97.paytm");
        map.put("uuid", UUID.randomUUID().toString());
        map.toString();
        JSONObject jSONObjectBYzRfh = bYzRfh(map, model.getExtendedInfo());
        yRR2N(jSONObjectBYzRfh, model.getContextualPaymentReqDetails());
        return jSONObjectBYzRfh;
    }

    @Override // He.RFQ3AA8
    public void q1ORKN(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR callback, UpiPluginCommonPayRequestModelPlugin model) {
        String str;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        String payeeVa = model.getPayeeVa();
        if (payeeVa == null || (strTakeLast = StringsKt.takeLast(payeeVa, 4)) == null) {
            str = null;
        } else {
            str = "***" + strTakeLast;
        }
        aAnYcst.osx7Pl0E("MTRemoteDataSource", "common_api_for_vpa_invoked", TuplesKt.to("payeeVa", str), TuplesKt.to("amount", model.getMAmount()));
        ZQB7k.cn2fu(this.eszJ2B0a).kOOHmYh(callback, this.eszJ2B0a, model);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:4:0x0011, B:7:0x0018, B:11:0x002a, B:13:0x0061, B:16:0x0068, B:18:0x0073, B:17:0x006e, B:10:0x0020), top: B:23:0x0011 }] */
    public final String r5PETn(Context context, String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (str3 != null) {
            try {
                if (str3.length() == 0) {
                    jSONObject2.put("qrCodeId", str4);
                    jSONObject2.put("merchantVpa", str5);
                } else {
                    jSONObject.put("mid", str3);
                }
                jSONObject.put("version", "v1");
                jSONObject.put("requestTimestamp", System.currentTimeMillis());
                jSONObject.put("requestId", p497q7.Lx1jI.d3penA(context) + System.currentTimeMillis());
                jSONObject.put("clientId", p497q7.Lx1jI.bzHsCEa());
                if (str != null || str.length() == 0) {
                    jSONObject2.put("refId", str2);
                } else {
                    jSONObject2.put("ORDERID", str);
                }
                jSONObject3.put(ScanNPayPaymentsConstants.HEAD, jSONObject);
                jSONObject3.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "MTRemoteDataSource.createCheckStatusData", "build_check_status_request_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        } else {
            jSONObject2.put("qrCodeId", str4);
            jSONObject2.put("merchantVpa", str5);
            jSONObject.put("version", "v1");
            jSONObject.put("requestTimestamp", System.currentTimeMillis());
            jSONObject.put("requestId", p497q7.Lx1jI.d3penA(context) + System.currentTimeMillis());
            jSONObject.put("clientId", p497q7.Lx1jI.bzHsCEa());
            if (str != null) {
                jSONObject2.put("refId", str2);
            } else {
                jSONObject2.put("refId", str2);
            }
            jSONObject3.put(ScanNPayPaymentsConstants.HEAD, jSONObject);
            jSONObject3.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        }
        String string = jSONObject3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b0 A[PHI: r7
  0x00b0: PHI (r7v34 java.lang.String) = (r7v8 java.lang.String), (r7v35 java.lang.String) binds: [B:26:0x00bc, B:20:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b2  */
    public final JSONObject rD35B(Context context, CommonPayDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        map.put(CJRConstants.APP, "net.one97.paytm");
        map.put(SDKConstants.SEQUENCE_NUMBER, model.getTxnId());
        map.put("timestamp", String.valueOf(p497q7.ZQB7k.eszJ2B0a.ivfTYNl()));
        map.put("amount", model.getAmount());
        String payerVa = model.getPayerVa();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = payerVa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(SDKConstants.PAYER_VPA, lowerCase);
        map.put("mobileNo", ZTkvew3.fk0tr(context, Boolean.FALSE));
        String payerName = model.getPayerName();
        if (payerName != null && payerName.length() != 0) {
            map.put("payerName", model.getPayerName());
        }
        map.put("payeeName", model.getPayeeName());
        String payeeVa = model.getPayeeVa();
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase2 = payeeVa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        map.put(SDKConstants.PAYEE_VPA, lowerCase2);
        String note = model.getNote();
        if (note != null && note.length() != 0) {
            map.put("note", model.getNote());
        }
        String refId = model.getRefId();
        String str = null;
        if (refId == null) {
            refId = model.getTxnId();
            if (refId != null && refId.length() > 0) {
                str = refId;
            }
        } else {
            if (refId.length() <= 0) {
                refId = null;
            }
            if (refId == null) {
                refId = model.getTxnId();
                if (refId != null) {
                    str = refId;
                }
            } else {
                str = refId;
            }
        }
        if (str != null) {
            map.put("refId", str);
        }
        String purpose = model.getPurpose();
        if (purpose != null && purpose.length() != 0) {
            map.put("purpose", model.getPurpose());
        }
        String delegationType = model.getDelegationType();
        if (delegationType != null && delegationType.length() != 0) {
            map.put("circleType", model.getDelegationType());
        }
        String initiationMode = model.getInitiationMode();
        if (initiationMode != null && initiationMode.length() != 0) {
            map.put("initiationMode", model.getInitiationMode());
        }
        String data = model.getData();
        if (data != null && data.length() != 0) {
            map.put("data", model.getData());
        }
        String umn = model.getUmn();
        if (umn != null && umn.length() != 0) {
            map.put("umn", model.getUmn());
        }
        String payeeMcc = model.getPayeeMcc();
        if (payeeMcc == null || payeeMcc.length() == 0 || StringsKt.equals("0000", model.getPayeeMcc(), true)) {
            map.put("payeeMcc", "0000");
            map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, p219h4.RFQ3AA8.TYPE_PERSON);
        } else {
            map.put("payeeMcc", model.getPayeeMcc());
            map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, model.getNet.one97.paytm.common.entity.wallet.CJRQRScanResultModel.KEY_PAYEE_TYPE java.lang.String());
        }
        map.toString();
        return bYzRfh(map, model.getExtendedInfo());
    }

    @Override // He.RFQ3AA8
    public void rJCQt16(Context context, String preferredAccountRefId, String screenName, final Df.MY3jR callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferredAccountRefId, "preferredAccountRefId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (StringsKt.isBlank(preferredAccountRefId)) {
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setAlertMessage("preferredAccountRefId is required");
                n1vNRFSd.setmErrorCode("BA_MIS_001");
                callback.onError(n1vNRFSd);
                return;
            }
            String strZ3luKc = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc();
            String strGA0EO = UpiGTMLoader.pv6OM().gA0EO();
            Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(context);
            Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            HashMap mapSupclA = supclA(strZ3luKc);
            String strCn2fu = cn2fu(preferredAccountRefId, strZ3luKc);
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "bio_auth_refresh_invoked", TuplesKt.to("screen", screenName));
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            Intrinsics.checkNotNull(strGA0EO);
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strGA0EO, new UpiRefreshAccountResponse("", "", "", "", null), mapSupclA, (HashMap) mapOZ7qYn, strCn2fu, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.GU39Hcg
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    Qq2TyU2J.leZeY(callback, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.HicDZW
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    Qq2TyU2J.qTUhfZ(callback, volleyError);
                }
            }, "bio_auth_refresh_account"), null, null, 0, 0, false, false, null, null, 1020, null);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setAlertMessage("Refresh account request failed");
            n1vNRFSd2.setmErrorCode("BA_E_003");
            callback.onError(n1vNRFSd2);
        }
    }

    @Override // He.RFQ3AA8
    public void rjljd6i(Context context, CreateMandateModel model, final Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
        String str;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Fe.AAnYcst aAnYcst2 = Fe.AAnYcst.eszJ2B0a;
        Pair pair = TuplesKt.to("refId", model.getRefId());
        String payeeVa = model.getPayeeVa();
        if (payeeVa == null || (strTakeLast = StringsKt.takeLast(payeeVa, 4)) == null) {
            str = null;
        } else {
            str = "***" + strTakeLast;
        }
        aAnYcst2.osx7Pl0E("MTRemoteDataSource", "create_mandate_invoked", pair, TuplesKt.to("payeeVa", str), TuplesKt.to("vertical", verticalId.name()));
        String strLAA5v0F = UpiGTMLoader.pv6OM().lAA5v0F();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        Intrinsics.checkNotNull(strLAA5v0F);
        MandateResponse mandateResponse = new MandateResponse("", "", "", "");
        String channelCode = model.getChannelCode();
        if (channelCode == null) {
            channelCode = Pk.MY3jR.eszJ2B0a;
        }
        Intrinsics.checkNotNull(channelCode);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strLAA5v0F, mandateResponse, null, h50zL1N(context, channelCode), sxIF4R1(context, model).toString(), new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.GMtmhHQ
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.iQPti(aAnYcst, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.ZKBAd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.rCZ0V(aAnYcst, volleyError);
            }
        }, SDKConstants.GA_LABEL_CREATE_MANDATE), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 960, null);
    }

    @Override // He.RFQ3AA8
    public void rtsRj(final Context context, final LitePayModel model, final Df.AAnYcst aAnYcst, final CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "lite_pay_invoked", TuplesKt.to("amount", model.getAmount()), TuplesKt.to("txnId", model.getTxnId()), TuplesKt.to("vertical", verticalId.name()));
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.rtsRj(this.eszJ2B0a, null, new Function1() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Qq2TyU2J.pGHyP(this.njNibPNp, model, verticalId, context, aAnYcst, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    public final HashMap supclA(String str) {
        Map mapELbhX59K = net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapELbhX59K, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String?, kotlin.String?>");
        HashMap map = new HashMap(mapELbhX59K);
        map.put("requestId", str);
        return map;
    }

    public final JSONObject sxIF4R1(Context context, CreateMandateModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        map.put(SDKConstants.SEQUENCE_NUMBER, model.getSeqNo());
        map.put(CJRConstants.APP, model.getApp());
        map.put("mpin", model.getMpin());
        map.put("deviceId", model.getDeviceId());
        String mobileNo = model.getMobileNo();
        if (mobileNo != null && mobileNo.length() != 0) {
            map.put("mobileNo", model.getMobileNo());
        }
        String mandateName = model.getMandateName();
        if (mandateName != null && mandateName.length() != 0) {
            map.put("mandateName", model.getMandateName());
        }
        String validityStartDate = model.getValidityStartDate();
        if (validityStartDate != null && validityStartDate.length() != 0) {
            map.put("validityStartDate", model.getValidityStartDate());
        }
        map.put("validityEndDate", model.getValidityEndDate());
        map.put("amount", model.getAmount());
        String minimumAmount = model.getMinimumAmount();
        if (minimumAmount != null && minimumAmount.length() != 0) {
            map.put("minimumAmount", model.getMinimumAmount());
        }
        String amountRule = model.getAmountRule();
        if (amountRule != null && amountRule.length() != 0) {
            map.put("amountRule", model.getAmountRule());
        }
        String refCategory = model.getRefCategory();
        if (refCategory != null && refCategory.length() != 0) {
            map.put("refCategory", model.getRefCategory());
        }
        String refUrl = model.getRefUrl();
        if (refUrl != null && refUrl.length() != 0) {
            map.put("refUrl", model.getRefUrl());
        }
        String note = model.getNote();
        if (note != null && note.length() != 0) {
            map.put("note", model.getNote());
        }
        map.put("initiationMode", model.getInitiationMode());
        map.put("payeeVa", model.getPayeeVa());
        map.put("payeeName", model.getPayeeName());
        String payeeMcc = model.getPayeeMcc();
        if (payeeMcc != null && payeeMcc.length() != 0) {
            map.put("payeeMcc", model.getPayeeMcc());
        }
        map.put("refId", model.getRefId());
        map.put("payerVa", model.getPayerVa());
        map.put(p524r4.HicDZW.KEY_ACC_REF_ID, model.getAccRefId());
        map.put("frequencyPattern", model.getFrequencyPattern());
        map.put("frequencyRule", model.getFrequencyRule());
        map.put("frequencyType", model.getFrequencyType());
        map.put("purpose", model.getPurpose());
        String qrExpire = model.getQrExpire();
        if (qrExpire != null && qrExpire.length() != 0) {
            map.put("qrExpire", model.getQrExpire());
        }
        String qrTs = model.getQrTs();
        if (qrTs != null && qrTs.length() != 0) {
            map.put("qrTs", model.getQrTs());
        }
        String query = model.getQuery();
        if (query != null && query.length() != 0) {
            map.put(p497q7.SFMiYa.INTENT_QUERY, model.getQuery());
        }
        String data = model.getData();
        if (data != null && data.length() != 0) {
            map.put("data", model.getData());
        }
        return bYzRfh(map, null);
    }

    public final void tF6en9aP(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    public final void tLvuDX9() {
        IDClkQ0 iDClkQ0 = this.uYRSwDm;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.uYRSwDm = null;
        IDClkQ0 iDClkQ1 = this.yxejkub;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        this.yxejkub = null;
        IDClkQ0 iDClkQ2 = this.bsO5Vo;
        if (iDClkQ2 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ2, null, 1, null);
        }
        this.bsO5Vo = null;
        this.oyaOvpOs = false;
        this.n84TFkA9 = null;
        eS7gMnr();
    }

    public final String[] tV9jQB5() {
        String[] strArr = this.osx7Pl0E;
        if (strArr != null) {
            return strArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPollDuration");
        return null;
    }

    @Override // He.RFQ3AA8
    public void uTIfLNK0() {
        this.qLLw0g = true;
        tLvuDX9();
        gGesuy64();
        this.dUI84 = null;
    }

    @Override // He.RFQ3AA8
    public void uYRSwDm(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR callback, UpiPluginCommonPayRequestModelPlugin model) {
        String str;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        String payeeVa = model.getPayeeVa();
        if (payeeVa == null || (strTakeLast = StringsKt.takeLast(payeeVa, 4)) == null) {
            str = null;
        } else {
            str = "***" + strTakeLast;
        }
        aAnYcst.osx7Pl0E("MTRemoteDataSource", "collect_request_api_for_vpa_invoked", TuplesKt.to("payeeVa", str), TuplesKt.to("amount", model.getMAmount()));
        ZQB7k.cn2fu(this.eszJ2B0a).jNLC3lHE(callback, model);
    }

    public final void wzitIAJ8(p270ip.MY3jR.InterfaceC1457MY3jR interfaceC1457MY3jR, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        dSqtT();
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = this.dUI84;
        if (aAnYcst != null) {
            interfaceC1457MY3jR.eszJ2B0a(aAnYcst);
        } else {
            if (n1vNRFSd != null) {
                interfaceC1457MY3jR.onError(n1vNRFSd);
                return;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.networkResponse = new com.android.volley.NetworkResponse(-1, (byte[]) null, true, System.currentTimeMillis(), (List<Header>) null);
            interfaceC1457MY3jR.onError(n1vNRFSd2);
        }
    }

    public final JSONObject xAepMXB(Context context, LitePayModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HashMap map = new HashMap();
        map.put("txnId", model.getTxnId());
        map.put("amount", model.getAmount());
        String liteBalance = model.getLiteBalance();
        if (liteBalance != null && liteBalance.length() != 0) {
            map.put(PayUtility.AVAILABLE_BALANCE, model.getLiteBalance());
        }
        map.put("txnType", model.getTxnType());
        String payMode = model.getPayMode();
        if (payMode != null && payMode.length() != 0) {
            map.put("payMode", model.getPayMode());
        }
        String payerVpa = model.getPayerVpa();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = payerVpa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(SDKConstants.PAYER_VPA, lowerCase);
        map.put("payerMobileNo", model.getPayerMobileNo());
        map.put(PayUtility.LRN, model.getLrn());
        map.put("payeeName", model.getPayeeName());
        String payeeVpa = model.getPayeeVpa();
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase2 = payeeVpa.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        map.put(SDKConstants.PAYEE_VPA, lowerCase2);
        String payeeMobileNo = model.getPayeeMobileNo();
        if (payeeMobileNo != null && payeeMobileNo.length() != 0) {
            map.put("payeeMobileNo", model.getPayeeMobileNo());
        }
        map.put(CJRQRScanResultModel.KEY_PAYEE_TYPE, model.getPayeeType());
        String payeeMcc = model.getPayeeMcc();
        if (payeeMcc != null && payeeMcc.length() != 0) {
            map.put("payeeMcc", model.getPayeeMcc());
        }
        map.put("arqc", model.getArqc());
        String note = model.getNote();
        if (note != null && note.length() != 0) {
            map.put("note", model.getNote());
        }
        String initiationMode = model.getInitiationMode();
        if (initiationMode != null && initiationMode.length() != 0) {
            map.put("initiationMode", model.getInitiationMode());
        }
        String data = model.getData();
        if (data != null && data.length() != 0) {
            map.put("data", model.getData());
        }
        map.put("globalAddressType", "ACCOUNTIFSC");
        String purpose = model.getPurpose();
        if (purpose != null && purpose.length() != 0) {
            map.put("purpose", model.getPurpose());
        }
        String refId = model.getRefId();
        if (refId != null && refId.length() != 0) {
            map.put("refId", model.getRefId());
        }
        String merchantId = model.getMerchantId();
        if (merchantId != null && merchantId.length() != 0) {
            map.put(SDKConstants.KEY_MERCHANT_ID, model.getMerchantId());
        }
        String merchantOrderId = model.getMerchantOrderId();
        if (merchantOrderId != null && merchantOrderId.length() != 0) {
            map.put("merchantOrderId", model.getMerchantOrderId());
        }
        String merchantTxnId = model.getMerchantTxnId();
        if (merchantTxnId != null && merchantTxnId.length() != 0) {
            map.put("merchantTxnId", model.getMerchantTxnId());
        }
        String onusMerchant = model.getOnusMerchant();
        if (onusMerchant != null && onusMerchant.length() != 0) {
            map.put("onusMerchant", model.getOnusMerchant());
        }
        map.put(CJRConstants.APP, "net.one97.paytm");
        String strValueOf = String.valueOf(p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("timestamp", strValueOf);
        }
        map.put("uuid", UUID.randomUUID().toString());
        map.toString();
        return bYzRfh(map, model.getExtendedInfo());
    }

    public final void yRR2N(JSONObject body, ContextualPaymentReqDetails contextualPaymentReqDetails) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (contextualPaymentReqDetails == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            tF6en9aP(jSONObject, "ctxtCode", contextualPaymentReqDetails.getCtxtCode());
            tF6en9aP(jSONObject, SDKConstants.OFFER_ID, contextualPaymentReqDetails.getOfferId());
            tF6en9aP(jSONObject, "prodCode", contextualPaymentReqDetails.getProdCode());
            tF6en9aP(jSONObject, "pmsReqIdForGetContext", contextualPaymentReqDetails.getPmsReqIdForGetContext());
            tF6en9aP(jSONObject, "attribute", contextualPaymentReqDetails.getAttribute());
            tF6en9aP(jSONObject, "userPreference", contextualPaymentReqDetails.getUserPreference());
            if (jSONObject.length() > 0) {
                body.put("contextualPaymentReqDetails", jSONObject);
            }
        } catch (JSONException e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.eszJ2B0a, e10, "H5", "JSON Parsing failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.HIGH);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // He.RFQ3AA8
    public void yxejkub(Context context, CommonPayDataModel model, final Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        String strMyMyVU = UpiGTMLoader.pv6OM().myMyVU();
        String string = rD35B(context, model).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        Intrinsics.checkNotNull(strMyMyVU);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strMyMyVU, new CommonPayResponseModel("", "", "", "", "", "", false), null, h50zL1N(context, model.getChannelCode()), string, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.qCP0O(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.Bv3FS
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.e13FQ6(callback, volleyError);
            }
        }, "CircleExecution"), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
    }

    @Override // He.RFQ3AA8
    public void zPJpxWz(final He.MY3jR callback, final CheckStatusRequestModel checkStatusRequestModel) {
        String strOZuW0;
        CJRCommonNetworkCall.MethodType methodType;
        String str;
        JSONObject jSONObject;
        HashMap map;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(checkStatusRequestModel, "checkStatusRequestModel");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        aAnYcst.aXYSYCVY("MTRemoteDataSource", "poll_transaction_status", TuplesKt.to("txnId", checkStatusRequestModel.getTxnId()), TuplesKt.to("fetchFromBFF", Boolean.valueOf(checkStatusRequestModel.getFetchFromBFF())));
        if (this.qLLw0g) {
            aAnYcst.aXYSYCVY("MTRemoteDataSource", "poll_transaction_status_suppressed", TuplesKt.to("txnId", checkStatusRequestModel.getTxnId()));
            return;
        }
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            p497q7.Lx1jI.cSLNcU("pollTransactionStatus()", "Network not available");
            hykDcAq(callback, checkStatusRequestModel);
            nCkWf(callback, null, checkStatusRequestModel);
            return;
        }
        jAMNa31d(checkStatusRequestModel.getPollingConfig());
        if (this.uYRSwDm == null && !checkStatusRequestModel.getSkipApiTimer()) {
            zlPyDfl();
            this.uYRSwDm = kotlinx.coroutines.Lx1jI.zDWsfFRp(hFmLjv(), null, null, new W7Cnq5(callback, null), 3, null);
        }
        CJRCommonNetworkCall.MethodType methodType2 = CJRCommonNetworkCall.MethodType.GET;
        if (checkStatusRequestModel.getIsLiteAutoPayFlow()) {
            String strAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.aXYSYCVY(this.eszJ2B0a);
            CJRCommonNetworkCall.MethodType methodType3 = CJRCommonNetworkCall.MethodType.POST;
            HashMap map2 = new HashMap();
            map2.put("mobile", ZTkvew3.fk0tr(this.eszJ2B0a, Boolean.FALSE));
            map2.put("txnId", checkStatusRequestModel.getTxnId());
            map2.put("deviceId", ZTkvew3.c1pvtY(this.eszJ2B0a));
            map2.put("channelCode", net.one97.paytm.pluginupi.common.utils.Gyx10a.yxejkub());
            jSONObject = new JSONObject(map2);
            str = strAXYSYCVY;
            methodType = methodType3;
        } else {
            if (checkStatusRequestModel.getIsMandateAFAFlow()) {
                strOZuW0 = net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eLbhX59K(this.eszJ2B0a);
            } else {
                strOZuW0 = checkStatusRequestModel.getFetchFromBFF() ? oZuW0(checkStatusRequestModel.getAddShareReceiptSupport(), checkStatusRequestModel.getAddPaymentSummaryCardSupport()) : net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.dUI84(checkStatusRequestModel.getAddMultiLingualSupport(), checkStatusRequestModel.getAddSuccessRevampSupport(), checkStatusRequestModel.getAddShareReceiptSupport(), checkStatusRequestModel.getAddPaymentSummaryCardSupport());
            }
            methodType = methodType2;
            str = strOZuW0;
            jSONObject = null;
        }
        this.zPJpxWz = true;
        IJRPaytmDataModel bFFTxnModel = checkStatusRequestModel.getFetchFromBFF() ? new BFFTxnModel(null, null) : new CWlPQz9u.MY3jR();
        if (checkStatusRequestModel.getFetchFromBFF()) {
            map = (HashMap) bJd1xA(this.eszJ2B0a, checkStatusRequestModel);
        } else {
            Map mapEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.eszJ2B0a(this.eszJ2B0a, checkStatusRequestModel.getTxnId());
            Intrinsics.checkNotNull(mapEszJ2B0a, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            map = (HashMap) mapEszJ2B0a;
        }
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Intrinsics.checkNotNull(mapOZ7qYn, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
        net.one97.paytm.pluginupi.common.model.U080F u080f = new net.one97.paytm.pluginupi.common.model.U080F(methodType, str, bFFTxnModel, map, (HashMap) mapOZ7qYn, jSONObject != null ? jSONObject.toString() : null, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.JQAVH
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.e0iijGfH(this.njNibPNp, checkStatusRequestModel, callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.Lx1jI
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.k3b39g5(this.njNibPNp, callback, checkStatusRequestModel, volleyError);
            }
        }, checkStatusRequestModel.getApiTag());
        int firstPollDelay = checkStatusRequestModel.getFirstPollDelay();
        if (firstPollDelay > 0 && this.aXYSYCVY == 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(hFmLjv(), null, null, new GU39Hcg(firstPollDelay, this, u080f, null), 3, null);
            return;
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, u080f, CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
        int i10 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i10;
        p497q7.Lx1jI.cSLNcU("pollTransactionStatus()", "Incrementing mTransactionStatusPollCount : " + i10);
    }

    public final void zlPyDfl() {
        if (this.mTWLV == null) {
            Object systemService = this.eszJ2B0a.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            this.mTWLV = ((PowerManager) systemService).newWakeLock(1, "Paytm:TransactionPollingWakeLock");
        }
        PowerManager.WakeLock wakeLock = this.mTWLV;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                wakeLock = null;
            }
            if (wakeLock != null) {
                wakeLock.acquire(120000L);
            }
        }
    }

    public Qq2TyU2J(Context context) {
        this.eszJ2B0a = context;
        this.eLbhX59K = 5;
        this.oZ7qYn = UpiGTMLoader.pv6OM().eeGvX4e();
    }

    @Override // He.RFQ3AA8
    public void oyaOvpOs(Context context, CommonPayDataModel model, final Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Fe.AAnYcst.eszJ2B0a.osx7Pl0E("MTRemoteDataSource", "common_pay_invoked", TuplesKt.to("amount", model.getAmount()), TuplesKt.to(lLImZ.HOImanJBmWeFN, model.getTxnId()), TuplesKt.to("vertical", verticalId.name()));
        String strYwA25jds = UpiGTMLoader.pv6OM().ywA25jds();
        String strRD35B = UpiUtilsKT.rD35B(pwNLHN6(context, model));
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
        Intrinsics.checkNotNull(strYwA25jds);
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(methodType, strYwA25jds, new CommonPayResponseModel("", "", "", "", "", "", false), null, h50zL1N(context, model.getChannelCode()), strRD35B, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.PGzD6265
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                Qq2TyU2J.ajI4U(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.base.repository.source.remote.AliKj1I
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                Qq2TyU2J.yRhi0ouT(callback, volleyError);
            }
        }, SDKConstants.GA_LABEL_COMMON_PAY_FLOW), verticalId, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
    }

    @Override // He.RFQ3AA8
    public void qLLw0g() {
    }
}
