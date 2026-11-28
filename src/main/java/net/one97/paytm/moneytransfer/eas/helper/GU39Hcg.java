package net.one97.paytm.moneytransfer.eas.helper;

import Vn.Eu8HaRy;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.ROakya;
import androidx.lifecycle.RkdvoZ;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.MTChatData;
import net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverBankDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPayRequestor;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.combination.PCRepository;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas.model.VI3TfJlk;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.pluginupi.common.model.transaction.DestinationPayment;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.MerchantInfo;
import net.one97.paytm.pluginupi.common.model.transaction.MetaDetails;
import net.one97.paytm.pluginupi.common.model.transaction.PCError;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.YcaGN;
import net.one97.paytm.upi.transaction.common.models.PaymentCombinationResult;
import net.one97.paytm.upi.transaction.common.models.UpiPluginReceiversDetail;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import p634uo.PaymentCombinationRequest;
import p664vo.MTRequesterWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public static kotlinx.coroutines.flow.HicDZW eLbhX59K;
    public static p664vo.AAnYcst qLLw0g;
    public static p573so.LNd998w rjljd6i;
    public static IDClkQ0 zDWsfFRp;
    public static String zPJpxWz;
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final QChIE25g aXYSYCVY = new Lx1jI(QChIE25g.mK94T);
    public static String ivfTYNl = "PYPC_1444";
    public static ConcurrentHashMap osx7Pl0E = new ConcurrentHashMap();
    public static ItX6BnZf dUI84 = FsJiNjAN.eszJ2B0a(MTChatStates.Loading.INSTANCE);
    public static final ItX6BnZf oZ7qYn = FsJiNjAN.eszJ2B0a(new Pair(0, null));
    public static final int q1ORKN = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ p664vo.AAnYcst $callbackListener;
        final /* synthetic */ Activity $context;
        final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
        final /* synthetic */ String $refId;
        final /* synthetic */ QLaNltKD $scope;
        final /* synthetic */ MPCChatSourceTracker $source;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ QLaNltKD fdmP9GD;
            public final /* synthetic */ MTSDKReceiverDetail gmzPK;
            public final /* synthetic */ p664vo.AAnYcst njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ MPCChatSourceTracker xINpNt2d;
            public final /* synthetic */ Activity zYD7SXW6;

            public MY3jR(p664vo.AAnYcst aAnYcst, String str, MTSDKReceiverDetail mTSDKReceiverDetail, Activity activity, MPCChatSourceTracker mPCChatSourceTracker, QLaNltKD qLaNltKD) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = str;
                this.gmzPK = mTSDKReceiverDetail;
                this.zYD7SXW6 = activity;
                this.xINpNt2d = mPCChatSourceTracker;
                this.fdmP9GD = qLaNltKD;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MTChatStates mTChatStates, Continuation continuation) {
                String mobileNumber;
                p664vo.RFQ3AA8 rfq3aa8;
                PaymentCombinationAPIResponse result;
                ReceiverInfo receiverInfo;
                if (mTChatStates instanceof MTChatStates.Loading) {
                    this.njNibPNp.showLoader();
                } else if (mTChatStates instanceof MTChatStates.Success) {
                    GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                    gU39Hcg.uYRSwDm();
                    MTChatStates.Success success = (MTChatStates.Success) mTChatStates;
                    if (success.get_data().getReceiverUserState() == ReceiverUserState.INVITE || success.get_data().getReceiverUserState() == ReceiverUserState.DORMANT) {
                        if (Intrinsics.areEqual(success.get_data().isPaytmUser(), Boxing.boxBoolean(true))) {
                            YcaGN ycaGNWtGiK9b = gU39Hcg.wtGiK9b(this.vo5p9AUA);
                            mobileNumber = null;
                            IJRDataModel iJRDataModel = ycaGNWtGiK9b != null ? (IJRDataModel) ycaGNWtGiK9b.eszJ2B0a() : null;
                            PaymentCombinationResult paymentCombinationResult = iJRDataModel instanceof PaymentCombinationResult ? (PaymentCombinationResult) iJRDataModel : null;
                            if (paymentCombinationResult != null && (result = paymentCombinationResult.getResult()) != null && (receiverInfo = result.getReceiverInfo()) != null) {
                                mobileNumber = receiverInfo.getCustId();
                            }
                        } else {
                            mobileNumber = this.gmzPK.getTransferDetail().getMobileNumber();
                        }
                        if (!Intrinsics.areEqual(success.get_data().isPaytmUser(), Boxing.boxBoolean(true)) || mobileNumber == null || StringsKt.isBlank(mobileNumber)) {
                            mobileNumber = this.gmzPK.getTransferDetail().getMobileNumber();
                            rfq3aa8 = p664vo.RFQ3AA8.MOBILE_NUMBER;
                        } else {
                            rfq3aa8 = p664vo.RFQ3AA8.CUSTOMER_ID;
                        }
                        if (mobileNumber == null || StringsKt.isBlank(mobileNumber)) {
                            p664vo.AAnYcst aAnYcst = this.njNibPNp;
                            String string = this.zYD7SXW6.getString(XR9Xco.something_went_wrong);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            aAnYcst.aXYSYCVY(string);
                        } else {
                            p664vo.AAnYcst aAnYcst2 = this.njNibPNp;
                            String bankVerifiedName = success.get_data().getBankVerifiedName();
                            ReceiverUserState receiverUserState = success.get_data().getReceiverUserState();
                            Intrinsics.checkNotNull(receiverUserState);
                            aAnYcst2.eszJ2B0a(bankVerifiedName, mobileNumber, rfq3aa8, receiverUserState);
                        }
                    } else {
                        gU39Hcg.rrOpSI(this.zYD7SXW6, this.vo5p9AUA, this.gmzPK, this.xINpNt2d, null, this.fdmP9GD);
                    }
                } else if (mTChatStates instanceof MTChatStates.Error) {
                    GU39Hcg gU39Hcg2 = GU39Hcg.eszJ2B0a;
                    gU39Hcg2.uYRSwDm();
                    gU39Hcg2.rrOpSI(this.zYD7SXW6, this.vo5p9AUA, this.gmzPK, this.xINpNt2d, null, this.fdmP9GD);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p664vo.AAnYcst aAnYcst, String str, MTSDKReceiverDetail mTSDKReceiverDetail, Activity activity, MPCChatSourceTracker mPCChatSourceTracker, QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$callbackListener = aAnYcst;
            this.$refId = str;
            this.$receiverDetail = mTSDKReceiverDetail;
            this.$context = activity;
            this.$source = mPCChatSourceTracker;
            this.$scope = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$callbackListener, this.$refId, this.$receiverDetail, this.$context, this.$source, this.$scope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.HicDZW hicDZWOsx7Pl0E;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = GU39Hcg.eLbhX59K;
                if (hicDZW != null && (hicDZWOsx7Pl0E = kotlinx.coroutines.flow.Lx1jI.osx7Pl0E(hicDZW)) != null) {
                    MY3jR mY3jR = new MY3jR(this.$callbackListener, this.$refId, this.$receiverDetail, this.$context, this.$source, this.$scope);
                    this.label = 1;
                    if (hicDZWOsx7Pl0E.collect(mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.helper.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1650GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ ItX6BnZf $listener;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        final /* synthetic */ boolean $networkFailCallOrPreLoad;
        final /* synthetic */ String $refId;
        final /* synthetic */ QLaNltKD $scope;
        final /* synthetic */ int $transferMode;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.helper.GU39Hcg$GU39Hcg$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ int fdmP9GD;
            public final /* synthetic */ MTSDKPayRequestor gmzPK;
            public final /* synthetic */ Context njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ boolean vskcqLTQ;
            public final /* synthetic */ QLaNltKD xINpNt2d;
            public final /* synthetic */ ItX6BnZf zYD7SXW6;

            public MY3jR(Context context, String str, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, QLaNltKD qLaNltKD, int i10, boolean z10) {
                this.njNibPNp = context;
                this.vo5p9AUA = str;
                this.gmzPK = mTSDKPayRequestor;
                this.zYD7SXW6 = itX6BnZf;
                this.xINpNt2d = qLaNltKD;
                this.fdmP9GD = i10;
                this.vskcqLTQ = z10;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Object emit(MTChatStates mTChatStates, Continuation continuation) {
                String name;
                PaymentCombinationAPIResponse result;
                ReceiverInfo receiverInfo;
                if (mTChatStates instanceof MTChatStates.Loading) {
                    GU39Hcg.eszJ2B0a.m7KrVcu(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
                } else if (mTChatStates instanceof MTChatStates.Success) {
                    GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                    gU39Hcg.uYRSwDm();
                    YcaGN ycaGNWtGiK9b = gU39Hcg.wtGiK9b(this.vo5p9AUA);
                    if (ycaGNWtGiK9b != null) {
                        ItX6BnZf itX6BnZf = this.zYD7SXW6;
                        MTSDKPayRequestor mTSDKPayRequestor = this.gmzPK;
                        String str = this.vo5p9AUA;
                        Context context = this.njNibPNp;
                        boolean z10 = this.vskcqLTQ;
                        Object objEszJ2B0a = ycaGNWtGiK9b.eszJ2B0a();
                        PaymentCombinationResult paymentCombinationResult = objEszJ2B0a instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a : null;
                        PaymentCombinationAPIResponse result2 = paymentCombinationResult != null ? paymentCombinationResult.getResult() : null;
                        Object objEszJ2B0a2 = ycaGNWtGiK9b.eszJ2B0a();
                        PaymentCombinationResult paymentCombinationResult2 = objEszJ2B0a2 instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a2 : null;
                        if (paymentCombinationResult2 == null || (result = paymentCombinationResult2.getResult()) == null || (receiverInfo = result.getReceiverInfo()) == null || (name = receiverInfo.getName()) == null) {
                            name = "";
                        }
                        itX6BnZf.setValue(gU39Hcg.z3luKc(result2, name));
                        gU39Hcg.wZvYQ(ycaGNWtGiK9b, mTSDKPayRequestor, str, context);
                        gU39Hcg.akPTh9t(ycaGNWtGiK9b, context, mTSDKPayRequestor, z10);
                    }
                } else if (mTChatStates instanceof MTChatStates.Error) {
                    GU39Hcg gU39Hcg2 = GU39Hcg.eszJ2B0a;
                    gU39Hcg2.uYRSwDm();
                    Context context2 = this.njNibPNp;
                    String str2 = this.vo5p9AUA;
                    int i10 = this.fdmP9GD;
                    MTSDKPayRequestor mTSDKPayRequestor2 = this.gmzPK;
                    GU39Hcg.yiLiUsMh(gU39Hcg2, context2, str2, i10, mTSDKPayRequestor2, this.zYD7SXW6, false, mTSDKPayRequestor2.getMpcChatSourceTracker().getExtraInfo(), this.xINpNt2d, 32, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1650GU39Hcg(Context context, String str, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, QLaNltKD qLaNltKD, int i10, boolean z10, Continuation<? super C1650GU39Hcg> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$refId = str;
            this.$mtPayRequester = mTSDKPayRequestor;
            this.$listener = itX6BnZf;
            this.$scope = qLaNltKD;
            this.$transferMode = i10;
            this.$networkFailCallOrPreLoad = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1650GU39Hcg(this.$context, this.$refId, this.$mtPayRequester, this.$listener, this.$scope, this.$transferMode, this.$networkFailCallOrPreLoad, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.HicDZW hicDZWOsx7Pl0E;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = GU39Hcg.eLbhX59K;
                if (hicDZW != null && (hicDZWOsx7Pl0E = kotlinx.coroutines.flow.Lx1jI.osx7Pl0E(hicDZW)) != null) {
                    MY3jR mY3jR = new MY3jR(this.$context, this.$refId, this.$mtPayRequester, this.$listener, this.$scope, this.$transferMode, this.$networkFailCallOrPreLoad);
                    this.label = 1;
                    if (hicDZWOsx7Pl0E.collect(mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1650GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Context context, MTSDKPayRequestor mTSDKPayRequestor, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mtPayRequester = mTSDKPayRequestor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$context, this.$mtPayRequester, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMK94T;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                Activity activity = (Activity) this.$context;
                String displayName = this.$mtPayRequester.getReceiverDetails().getDisplayName();
                String mobileNumber = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMobileNumber();
                String orDefault = this.$mtPayRequester.getMpcChatSourceTracker().getExtraInfo().getOrDefault("p2mt_mapper_vpa", "");
                String customerId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getCustomerId();
                String logo = this.$mtPayRequester.getReceiverDetails().getLogo();
                int transferMode = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getTransferMode();
                String merchantId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMerchantId();
                boolean zAreEqual = Intrinsics.areEqual(this.$mtPayRequester.getReceiverDetails().isVpaEntered(), Boxing.boxBoolean(true));
                this.label = 1;
                objMK94T = GU39Hcg.mK94T(gU39Hcg, activity, displayName, mobileNumber, orDefault, customerId, merchantId, logo, null, false, transferMode, zAreEqual, this, 256, null);
                if (objMK94T == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMK94T = obj;
            }
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(this.$context, (PaymentCombinationAPIResponse) objMK94T, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE, this.$mtPayRequester.getMpcChatSourceTracker(), Boxing.boxInt(0));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements PCRepository.LNd998w {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public JQAVH(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }

        @Override // net.one97.paytm.moneytransfer.eas.combination.PCRepository.LNd998w
        public void aXYSYCVY(IJRPaytmDataModel iJRPaytmDataModel, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
            gU39Hcg.supclA(this.aXYSYCVY, YcaGN.MY3jR.aXYSYCVY(YcaGN.ivfTYNl, n1vNRFSd, false, 2, null));
            gU39Hcg.sMxPLer(Hj.JQAVH.ERROR, iJRPaytmDataModel, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.moneytransfer.eas.combination.PCRepository.LNd998w
        public void eszJ2B0a(PaymentCombinationAPIResponse paymentCombinationAPIResponse) {
            if (paymentCombinationAPIResponse != null) {
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                gU39Hcg.ax4dV(this.eszJ2B0a, this.aXYSYCVY, paymentCombinationAPIResponse);
                gU39Hcg.sMxPLer(Hj.JQAVH.SUCCESS, paymentCombinationAPIResponse, this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $extraInfo;
        final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd $it;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, MTSDKPayRequestor mTSDKPayRequestor, Map<String, String> map, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mtPayRequester = mTSDKPayRequestor;
            this.$extraInfo = map;
            this.$it = n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.$mtPayRequester, this.$extraInfo, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String vpa;
            int i10;
            Object objEImdmIyv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                Activity activity = (Activity) this.$context;
                String displayName = this.$mtPayRequester.getReceiverDetails().getDisplayName();
                String mobileNumber = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMobileNumber();
                Map<String, String> map = this.$extraInfo;
                if (map == null || (vpa = map.get("p2mt_mapper_vpa")) == null) {
                    vpa = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getVpa();
                }
                String customerId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getCustomerId();
                String logo = this.$mtPayRequester.getReceiverDetails().getLogo();
                PCError pCErrorNyeBEo = gU39Hcg.nyeBEo(this.$context, this.$it, this.$mtPayRequester);
                boolean z10 = this.$it.getmErrorType() == NetworkCustomError.ErrorType.TimeOutError;
                int transferMode = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getTransferMode();
                String merchantId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMerchantId();
                i10 = 0;
                boolean zAreEqual = Intrinsics.areEqual(this.$mtPayRequester.getReceiverDetails().isVpaEntered(), Boxing.boxBoolean(true));
                this.label = 1;
                objEImdmIyv = gU39Hcg.eImdmIyv(activity, displayName, mobileNumber, vpa, customerId, merchantId, logo, pCErrorNyeBEo, z10, transferMode, zAreEqual, this);
                if (objEImdmIyv == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objEImdmIyv = obj;
                i10 = 0;
            }
            PaymentCombinationAPIResponse paymentCombinationAPIResponse = (PaymentCombinationAPIResponse) objEImdmIyv;
            ReceiverInfo receiverInfo = paymentCombinationAPIResponse.getReceiverInfo();
            if (receiverInfo != null) {
                receiverInfo.setPicture(this.$mtPayRequester.getReceiverDetails().getLogo());
            }
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(this.$context, paymentCombinationAPIResponse, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE, this.$mtPayRequester.getMpcChatSourceTracker(), Boxing.boxInt(i10));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends AbstractCoroutineContextElement implements QChIE25g {
        public Lx1jI(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Fe.AAnYcst.eszJ2B0a.eLbhX59K("MTChatCombinationHelper", "Coroutine exception", th2, TuplesKt.to("message", th2.getMessage()), TuplesKt.to("flow", "combination"));
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Context contextEszJ2B0a = mY3jR.eszJ2B0a();
            if (contextEszJ2B0a != null) {
                mY3jR.eLbhX59K().rtsRj(contextEszJ2B0a, "", "MTChatCombinationHelper", "coroutineExceptionCrash", "Coroutine exception: " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.values().length];
            try {
                iArr[VI3TfJlk.GALLERY_SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VI3TfJlk.CAMERA_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VI3TfJlk.MID_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VI3TfJlk.DEEPLINK_INTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VI3TfJlk.NON_SCAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[net.one97.paytm.pluginupi.common.model.VI3TfJlk.values().length];
            try {
                iArr2[net.one97.paytm.pluginupi.common.model.VI3TfJlk.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[net.one97.paytm.pluginupi.common.model.VI3TfJlk.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[net.one97.paytm.pluginupi.common.model.VI3TfJlk.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Hj.JQAVH.values().length];
            try {
                iArr3[Hj.JQAVH.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Hj.JQAVH.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Hj.JQAVH.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $extraInfo;
        final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd $it;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        final /* synthetic */ PCError $pcError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Context context, MTSDKPayRequestor mTSDKPayRequestor, Map<String, String> map, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, PCError pCError, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mtPayRequester = mTSDKPayRequestor;
            this.$extraInfo = map;
            this.$it = n1vNRFSd;
            this.$pcError = pCError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$context, this.$mtPayRequester, this.$extraInfo, this.$it, this.$pcError, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objEImdmIyv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                Activity activity = (Activity) this.$context;
                String displayName = this.$mtPayRequester.getReceiverDetails().getDisplayName();
                String mobileNumber = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMobileNumber();
                Map<String, String> map = this.$extraInfo;
                String orDefault = map != null ? map.getOrDefault("p2mt_mapper_vpa", "") : null;
                String customerId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getCustomerId();
                String logo = this.$mtPayRequester.getReceiverDetails().getLogo();
                boolean z10 = this.$it.getmErrorType() == NetworkCustomError.ErrorType.TimeOutError;
                int transferMode = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getTransferMode();
                String merchantId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMerchantId();
                boolean zAreEqual = Intrinsics.areEqual(this.$mtPayRequester.getReceiverDetails().isVpaEntered(), Boxing.boxBoolean(true));
                PCError pCError = this.$pcError;
                this.label = 1;
                objEImdmIyv = gU39Hcg.eImdmIyv(activity, displayName, mobileNumber, orDefault, customerId, merchantId, logo, pCError, z10, transferMode, zAreEqual, this);
                if (objEImdmIyv == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objEImdmIyv = obj;
            }
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(this.$context, (PaymentCombinationAPIResponse) objEImdmIyv, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE, this.$mtPayRequester.getMpcChatSourceTracker(), Boxing.boxInt(0));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.eImdmIyv(null, null, null, null, null, null, null, null, false, 0, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ ItX6BnZf $listener;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        final /* synthetic */ String $refId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, Context context, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$refId = str;
            this.$mtPayRequester = mTSDKPayRequestor;
            this.$listener = itX6BnZf;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$refId, this.$mtPayRequester, this.$listener, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InstrumentData instrumentData;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Fe.AAnYcst.eszJ2B0a.osx7Pl0E("EAS_CONFIG", "Moved to EAS with loading", TuplesKt.to("refId", this.$refId));
            MTRequesterWrapper mTRequesterWrapper = new MTRequesterWrapper(this.$mtPayRequester.getReceiverDetails());
            ItX6BnZf itX6BnZf = this.$listener;
            GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
            itX6BnZf.setValue(GU39Hcg.d3penA(gU39Hcg, "", null, null, null, null, null, null, null, null, 510, null));
            PCRepository.eszJ2B0a.f4bPf(true);
            net.one97.paytm.moneytransfer.eas.helper.LNd998w lNd998w = net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a;
            Context context = this.$context;
            BeneficiaryContactPaymentModel beneficiaryContactPaymentModelPXVfQS = gU39Hcg.pXVfQS(this.$refId, mTRequesterWrapper);
            MTSDKPayRequestor mTSDKPayRequestor = this.$mtPayRequester;
            InstrumentData instrumentData2 = beneficiaryContactPaymentModelPXVfQS.getInstrumentData();
            String receiverVPA = instrumentData2 != null ? instrumentData2.getReceiverVPA() : null;
            if ((receiverVPA == null || StringsKt.isBlank(receiverVPA)) && (instrumentData = beneficiaryContactPaymentModelPXVfQS.getInstrumentData()) != null) {
                instrumentData.gA0EO(mTSDKPayRequestor.getMpcChatSourceTracker().getExtraInfo().getOrDefault("p2mt_mapper_vpa", ""));
            }
            Unit unit = Unit.INSTANCE;
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(lNd998w, context, beneficiaryContactPaymentModelPXVfQS, net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE, this.$mtPayRequester.getMpcChatSourceTracker(), null, false, 48, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Map<String, String> $extraInfo;
        final /* synthetic */ MTSDKPayRequestor $mtPayRequester;
        final /* synthetic */ PCError $pcError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Context context, MTSDKPayRequestor mTSDKPayRequestor, Map<String, String> map, PCError pCError, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mtPayRequester = mTSDKPayRequestor;
            this.$extraInfo = map;
            this.$pcError = pCError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$context, this.$mtPayRequester, this.$extraInfo, this.$pcError, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMK94T;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
                Activity activity = (Activity) this.$context;
                String displayName = this.$mtPayRequester.getReceiverDetails().getDisplayName();
                String mobileNumber = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMobileNumber();
                Map<String, String> map = this.$extraInfo;
                String orDefault = map != null ? map.getOrDefault("p2mt_mapper_vpa", "") : null;
                String customerId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getCustomerId();
                String logo = this.$mtPayRequester.getReceiverDetails().getLogo();
                int transferMode = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getTransferMode();
                String merchantId = this.$mtPayRequester.getReceiverDetails().getTransferDetail().getMerchantId();
                boolean zAreEqual = Intrinsics.areEqual(this.$mtPayRequester.getReceiverDetails().isVpaEntered(), Boxing.boxBoolean(true));
                PCError pCError = this.$pcError;
                this.label = 1;
                objMK94T = GU39Hcg.mK94T(gU39Hcg, activity, displayName, mobileNumber, orDefault, customerId, merchantId, logo, pCError, false, transferMode, zAreEqual, this, 256, null);
                if (objMK94T == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMK94T = obj;
            }
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(this.$context, (PaymentCombinationAPIResponse) objMK94T, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE, this.$mtPayRequester.getMpcChatSourceTracker(), Boxing.boxInt(0));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit bzHsCEa(Activity activity, MTSDKReceiverDetail mTSDKReceiverDetail, HashMap map, QLaNltKD qLaNltKD, p664vo.AAnYcst aAnYcst, MPCChatSourceTracker mPCChatSourceTracker, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        p693wo.MY3jR mY3jR = p693wo.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String strEszJ2B0a = mY3jR.eszJ2B0a(activity, new MTPaymentTransactionMode.CustomerIDWithVPA((String) obj, (String) obj2, mTSDKReceiverDetail.getTransferDetail().getUserType()), map, qLaNltKD);
        eLbhX59K = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(strEszJ2B0a);
        eszJ2B0a.mTWLV(activity, strEszJ2B0a, mTSDKReceiverDetail, aAnYcst, mPCChatSourceTracker, qLaNltKD);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ MTChatStates.Success d3penA(GU39Hcg gU39Hcg, String str, Boolean bool, VpaChatPayeeUser vpaChatPayeeUser, String str2, String str3, String str4, ReceiverUserState receiverUserState, String str5, ReceiverBankDetails receiverBankDetails, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = null;
        }
        if ((i10 & 4) != 0) {
            vpaChatPayeeUser = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            receiverUserState = null;
        }
        if ((i10 & 128) != 0) {
            str5 = null;
        }
        if ((i10 & 256) != 0) {
            receiverBankDetails = null;
        }
        return gU39Hcg.ceTXybVl(str, bool, vpaChatPayeeUser, str2, str3, str4, receiverUserState, str5, receiverBankDetails);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, net.one97.paytm.common.entity.chat.moneytransfer.ReceiverBankDetails] */
    public static final Unit egsKh(Ref.ObjectRef objectRef, List list) {
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        objectRef.element = new ReceiverBankDetails((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void kOOHmYh(GU39Hcg gU39Hcg, Context context, String str, int i10, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg2, boolean z10, QLaNltKD qLaNltKD, int i11, Object obj) {
        gU39Hcg.jNLC3lHE(context, str, i10, mTSDKPayRequestor, itX6BnZf, (i11 & 32) != 0 ? null : gU39Hcg2, (i11 & 64) != 0 ? false : z10, qLaNltKD);
    }

    public static /* synthetic */ Object mK94T(GU39Hcg gU39Hcg, Context context, String str, String str2, String str3, String str4, String str5, String str6, PCError pCError, boolean z10, int i10, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z11 = false;
        }
        return gU39Hcg.eImdmIyv(context, str, str2, str3, str4, str5, str6, pCError, z10, i10, z11, continuation);
    }

    public static /* synthetic */ String pGHyP(GU39Hcg gU39Hcg, Context context, PaymentCombinationRequest paymentCombinationRequest, p751yo.LNd998w lNd998w, QLaNltKD qLaNltKD, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return gU39Hcg.rCZ0V(context, paymentCombinationRequest, lNd998w, qLaNltKD, z10);
    }

    public static /* synthetic */ void yiLiUsMh(GU39Hcg gU39Hcg, Context context, String str, int i10, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, boolean z10, Map map, QLaNltKD qLaNltKD, int i11, Object obj) {
        gU39Hcg.hOK23P5(context, str, i10, mTSDKPayRequestor, itX6BnZf, (i11 & 32) != 0 ? true : z10, map, qLaNltKD);
    }

    public final void aNB31q(YcaGN ycaGN, Context context, MTSDKPayRequestor mTSDKPayRequestor, boolean z10, String str, int i10, ItX6BnZf itX6BnZf, Map map, QLaNltKD qLaNltKD) {
        Context context2;
        View viewDUI84;
        RkdvoZ rkdvoZEszJ2B0a;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        View viewDUI85;
        RkdvoZ rkdvoZEszJ2B0a2;
        O5Z56VT6 o5z56vt6EszJ2B0a2;
        Object objZDWsfFRp;
        String mobileNumber;
        View viewDUI86;
        RkdvoZ rkdvoZEszJ2B0a3;
        O5Z56VT6 o5z56vt6EszJ2B0a3;
        p664vo.AAnYcst aAnYcst = qLLw0g;
        if (aAnYcst != null) {
            aAnYcst.hideLoader();
        }
        itX6BnZf.setValue(MTChatStates.Error.INSTANCE);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY != null) {
            if (Je.GU39Hcg.n84TFkA9(n1vNRFSdAXYSYCVY.getStatusCode())) {
                Je.MY3jR.eszJ2B0a(context, "p2p_eas_new", "combination_failure", "/mt_p2p_enter_amt_screen", "", "Api Error : Code " + n1vNRFSdAXYSYCVY.getStatusCode());
                context2 = context;
                net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(context2, "Auth  Error " + n1vNRFSdAXYSYCVY.getStatusCode(), "MTChat", "EAS");
                n1vNRFSdAXYSYCVY.getStatusCode();
                if (context2 instanceof Activity) {
                    SvaBAkIt.aXYSYCVY.eLbhX59K().showSessionTimeoutAlert((Activity) context2, null, null, new NetworkCustomError(), false, true);
                }
                objZDWsfFRp = Unit.INSTANCE;
            } else {
                String str2 = n1vNRFSdAXYSYCVY.getmErrorCode();
                if (str2 == null || StringsKt.isBlank(str2) || !StringsKt.equals(n1vNRFSdAXYSYCVY.getmErrorCode(), "BT_INV_435", true)) {
                    String str3 = n1vNRFSdAXYSYCVY.getmErrorCode();
                    if (str3 == null || StringsKt.isBlank(str3) || !StringsKt.equals(n1vNRFSdAXYSYCVY.getmErrorCode(), "VAL-005", true)) {
                        GU39Hcg gU39Hcg = eszJ2B0a;
                        if (!gU39Hcg.yxejkub(n1vNRFSdAXYSYCVY) || z10) {
                            context2 = context;
                            String customerId = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getCustomerId();
                            if (customerId == null || StringsKt.isBlank(customerId) || (mobileNumber = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber()) == null || StringsKt.isBlank(mobileNumber)) {
                                PCError pCErrorNyeBEo = gU39Hcg.nyeBEo(context2, n1vNRFSdAXYSYCVY, mTSDKPayRequestor);
                                pCErrorNyeBEo.getCode();
                                pCErrorNyeBEo.getMessage();
                                Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                                objZDWsfFRp = (activity == null || (viewDUI85 = ExtensionsKt.dUI84(activity)) == null || (rkdvoZEszJ2B0a2 = ROakya.eszJ2B0a(viewDUI85)) == null || (o5z56vt6EszJ2B0a2 = IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a2)) == null) ? null : kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a2, null, null, new N1vNRFSd(context2, mTSDKPayRequestor, map, n1vNRFSdAXYSYCVY, pCErrorNyeBEo, null), 3, null);
                            } else {
                                Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                                if (activity2 != null && (viewDUI86 = ExtensionsKt.dUI84(activity2)) != null && (rkdvoZEszJ2B0a3 = ROakya.eszJ2B0a(viewDUI86)) != null && (o5z56vt6EszJ2B0a3 = IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a3)) != null) {
                                    objZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a3, null, null, new LNd998w(context2, mTSDKPayRequestor, map, n1vNRFSdAXYSYCVY, null), 3, null);
                                }
                            }
                        } else {
                            if (p497q7.LNd998w.dhljW(context)) {
                                p664vo.AAnYcst aAnYcst2 = qLLw0g;
                                if (aAnYcst2 != null) {
                                    aAnYcst2.showLoader();
                                }
                                String mobileNumber2 = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber();
                                PaymentCombinationRequest paymentCombinationRequest = new PaymentCombinationRequest(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getVpa(), null, mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getIfsc(), null, mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getCustomerId(), mobileNumber2, mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getAccRefId(), null, null, null, false, mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getUserType(), null, null, map != null ? (String) map.getOrDefault("p2mt_source", null) : null, null, 46978, null);
                                paymentCombinationRequest.setMid(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMerchantId());
                                String mid = paymentCombinationRequest.getMid();
                                paymentCombinationRequest.setPulseCategory(gU39Hcg.gA0EO(mTSDKPayRequestor, !(mid == null || StringsKt.isBlank(mid))));
                                context2 = context;
                                gU39Hcg.yRhi0ouT(context2, str, paymentCombinationRequest, null, null, true, qLaNltKD);
                                kOOHmYh(gU39Hcg, context2, str, i10, mTSDKPayRequestor, itX6BnZf, null, false, qLaNltKD, 96, null);
                            } else {
                                context2 = context;
                                String string = context2.getString(XR9Xco.mt_no_internet_message);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                itX6BnZf.setValue(gU39Hcg.f4bPf(string));
                            }
                            objZDWsfFRp = Unit.INSTANCE;
                        }
                    } else {
                        n1vNRFSdAXYSYCVY.getmErrorCode();
                        objZDWsfFRp = Unit.INSTANCE;
                    }
                } else {
                    n1vNRFSdAXYSYCVY.getmErrorCode();
                    ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
                    contactDetail.setDisplayName(mTSDKPayRequestor.getReceiverDetails().getBankingName());
                    contactDetail.setPrimaryPhoneNumber(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber());
                    contactDetail.setDisplayImageUrl(mTSDKPayRequestor.getReceiverDetails().getLogo());
                    SvaBAkIt.aXYSYCVY.eLbhX59K().oZ7qYn(context, contactDetail.getDisplayName(), "", p664vo.RFQ3AA8.CUSTOMER_ID, ReceiverUserState.INVITE, contactDetail, new MPCChatSourceTracker("mt_eas", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, null, null, 12, null));
                    objZDWsfFRp = Unit.INSTANCE;
                }
                context2 = context;
            }
            if (objZDWsfFRp != null) {
                return;
            }
        } else {
            context2 = context;
        }
        PCError pCError = new PCError("INT-MAP-CUST-ERR", context2.getString(XR9Xco.some_went_wrong));
        pCError.getCode();
        pCError.getMessage();
        Activity activity3 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity3 == null || (viewDUI84 = ExtensionsKt.dUI84(activity3)) == null || (rkdvoZEszJ2B0a = ROakya.eszJ2B0a(viewDUI84)) == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new XbU7b(context2, mTSDKPayRequestor, map, pCError, null), 3, null);
    }

    public final void ajI4U(Activity activity, String str, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, p664vo.AAnYcst aAnYcst, QLaNltKD qLaNltKD) {
        uYRSwDm();
        rrOpSI(activity, str, mTSDKReceiverDetail, mPCChatSourceTracker, null, qLaNltKD);
    }

    public final void akPTh9t(YcaGN ycaGN, Context context, MTSDKPayRequestor mTSDKPayRequestor, boolean z10) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY;
        String str;
        if (!z10 || (n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY()) == null || (str = n1vNRFSdAXYSYCVY.getmErrorCode()) == null || StringsKt.isBlank(str) || !StringsKt.equals(n1vNRFSdAXYSYCVY.getmErrorCode(), "BT_INV_435", true)) {
            return;
        }
        n1vNRFSdAXYSYCVY.getmErrorCode();
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        contactDetail.setDisplayName(mTSDKPayRequestor.getReceiverDetails().getBankingName());
        contactDetail.setPrimaryPhoneNumber(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber());
        contactDetail.setDisplayImageUrl(mTSDKPayRequestor.getReceiverDetails().getLogo());
        if (context != null) {
            SvaBAkIt.aXYSYCVY.eLbhX59K().oZ7qYn(context, mTSDKPayRequestor.getReceiverDetails().getBankingName(), "", p664vo.RFQ3AA8.CUSTOMER_ID, ReceiverUserState.INVITE, contactDetail, new MPCChatSourceTracker("mt_eas", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, null, null, 12, null));
        }
    }

    public final void ax4dV(boolean z10, String str, PaymentCombinationAPIResponse paymentCombinationAPIResponse) {
        if (z10) {
            oyaOvpOs(str);
        } else {
            supclA(str, YcaGN.MY3jR.osx7Pl0E(YcaGN.ivfTYNl, new PaymentCombinationResult(Calendar.getInstance().getTimeInMillis(), paymentCombinationAPIResponse), false, 2, null));
        }
    }

    public final void baBvqf(int i10, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, int i11) {
        if (i10 <= 0) {
            osx7Pl0E.clear();
            return;
        }
        Iterator it2 = osx7Pl0E.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            YcaGN ycaGN = (YcaGN) entry.getValue();
            int i12 = MY3jR.aXYSYCVY[ycaGN.eLbhX59K().ordinal()];
            if (i12 == 2) {
                Object objEszJ2B0a = ycaGN.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.PaymentCombinationResult");
                long requestTime = ((PaymentCombinationResult) objEszJ2B0a).getRequestTime();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(requestTime);
                if (i11 < 0 || gU39Hcg == null || !(Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8.INSTANCE) || Intrinsics.areEqual(gU39Hcg, net.one97.paytm.upi.transaction.common.models.GU39Hcg.N1vNRFSd.INSTANCE))) {
                    calendar.add(13, i10);
                } else {
                    calendar.add(13, i11);
                }
                if (Calendar.getInstance().getTimeInMillis() >= calendar.getTimeInMillis()) {
                    it2.remove();
                }
            } else if (i12 == 3) {
                it2.remove();
            }
        }
    }

    public final MTChatStates bsO5Vo(String str) {
        String name;
        String retryPollingTime;
        ReceiverInfo receiverInfo;
        if (!StringsKt.isBlank(str) && StringsKt.equals(str, MTPaymentTransactionMode.class.getSimpleName(), true)) {
            return d3penA(this, "", Boolean.TRUE, null, null, null, null, null, null, null, 496, null);
        }
        if (StringsKt.isBlank(str)) {
            return MTChatStates.WrongInput.INSTANCE;
        }
        YcaGN ycaGNWtGiK9b = wtGiK9b(str);
        net.one97.paytm.pluginupi.common.model.VI3TfJlk vI3TfJlkELbhX59K = ycaGNWtGiK9b != null ? ycaGNWtGiK9b.eLbhX59K() : null;
        int i10 = vI3TfJlkELbhX59K == null ? -1 : MY3jR.aXYSYCVY[vI3TfJlkELbhX59K.ordinal()];
        if (i10 != 2) {
            if (i10 != 3) {
                return MTChatStates.Loading.INSTANCE;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGNWtGiK9b.aXYSYCVY();
            String str2 = n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return MTChatStates.Error.INSTANCE;
            }
            return (StringsKt.equals(str2, "BT_INV_435", true) || StringsKt.equals(str2, "BT_INV_403", true)) ? d3penA(this, null, Boolean.TRUE, null, null, null, null, ReceiverUserState.INVITE, null, null, 432, null) : MTChatStates.Error.INSTANCE;
        }
        Object objEszJ2B0a = ycaGNWtGiK9b.eszJ2B0a();
        PaymentCombinationResult paymentCombinationResult = objEszJ2B0a instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a : null;
        PaymentCombinationAPIResponse result = paymentCombinationResult != null ? paymentCombinationResult.getResult() : null;
        if (result == null || (receiverInfo = result.getReceiverInfo()) == null || (name = receiverInfo.getName()) == null) {
            name = "";
        }
        return (result == null || (retryPollingTime = result.getRetryPollingTime()) == null || Qf.MY3jR.ivfTYNl(retryPollingTime, -1) == -1) ? z3luKc(result, name) : MTChatStates.Loading.INSTANCE;
    }

    public final String c1pvtY(PaymentCombinationRequest paymentCombinationRequest, boolean z10) {
        String str;
        String receiverIfsc;
        if (paymentCombinationRequest == null) {
            throw new IllegalArgumentException("PaymentCombinationRequest is required");
        }
        String qrCodeString = paymentCombinationRequest.getQrCodeString();
        if (qrCodeString == null || StringsKt.isBlank(qrCodeString)) {
            String receiverPhoneNo = paymentCombinationRequest.getReceiverPhoneNo();
            if (receiverPhoneNo == null || StringsKt.isBlank(receiverPhoneNo)) {
                String receiverUpiAccRefId = paymentCombinationRequest.getReceiverUpiAccRefId();
                if (receiverUpiAccRefId == null || StringsKt.isBlank(receiverUpiAccRefId)) {
                    String receiverVpa = paymentCombinationRequest.getReceiverVpa();
                    if (receiverVpa == null || StringsKt.isBlank(receiverVpa)) {
                        String receiverCustId = paymentCombinationRequest.getReceiverCustId();
                        if (receiverCustId == null || StringsKt.isBlank(receiverCustId)) {
                            String receiverAccountNo = paymentCombinationRequest.getReceiverAccountNo();
                            if (receiverAccountNo == null || StringsKt.isBlank(receiverAccountNo) || (receiverIfsc = paymentCombinationRequest.getReceiverIfsc()) == null || StringsKt.isBlank(receiverIfsc)) {
                                String mid = paymentCombinationRequest.getMid();
                                if (mid == null || StringsKt.isBlank(mid)) {
                                    String qrCodeId = paymentCombinationRequest.getQrCodeId();
                                    if (qrCodeId == null || StringsKt.isBlank(qrCodeId)) {
                                        String mVpa = paymentCombinationRequest.getMVpa();
                                        if (mVpa == null || StringsKt.isBlank(mVpa)) {
                                            String receiverPhoneNo2 = paymentCombinationRequest.getReceiverPhoneNo();
                                            str = "PYPC_" + (receiverPhoneNo2 != null ? receiverPhoneNo2.hashCode() : 0);
                                        } else {
                                            String mVpa2 = paymentCombinationRequest.getMVpa();
                                            str = "PYPC_" + (mVpa2 != null ? mVpa2.hashCode() : 0);
                                        }
                                    } else {
                                        String qrCodeId2 = paymentCombinationRequest.getQrCodeId();
                                        str = "PYPC_" + (qrCodeId2 != null ? qrCodeId2.hashCode() : 0);
                                    }
                                } else {
                                    String mid2 = paymentCombinationRequest.getMid();
                                    str = "PYPC_" + (mid2 != null ? mid2.hashCode() : 0);
                                }
                            } else {
                                str = "PYPC_" + (paymentCombinationRequest.getReceiverAccountNo() + paymentCombinationRequest.getReceiverIfsc()).hashCode();
                            }
                        } else {
                            String receiverCustId2 = paymentCombinationRequest.getReceiverCustId();
                            str = "PYPC_" + (receiverCustId2 != null ? receiverCustId2.hashCode() : 0);
                        }
                    } else {
                        String receiverVpa2 = paymentCombinationRequest.getReceiverVpa();
                        str = "PYPC_" + (receiverVpa2 != null ? receiverVpa2.hashCode() : 0);
                    }
                } else {
                    String receiverUpiAccRefId2 = paymentCombinationRequest.getReceiverUpiAccRefId();
                    str = "PYPC_" + (receiverUpiAccRefId2 != null ? receiverUpiAccRefId2.hashCode() : 0);
                }
            } else {
                String receiverPhoneNo3 = paymentCombinationRequest.getReceiverPhoneNo();
                str = "PYPC_" + (receiverPhoneNo3 != null ? receiverPhoneNo3.hashCode() : 0);
            }
        } else {
            String qrCodeString2 = paymentCombinationRequest.getQrCodeString();
            str = "PYPC_" + (qrCodeString2 != null ? qrCodeString2.hashCode() : 0);
        }
        return uTIfLNK0(str, paymentCombinationRequest.getPaymentBaseClass(), z10);
    }

    public final MTChatStates.Success ceTXybVl(String str, Boolean bool, VpaChatPayeeUser vpaChatPayeeUser, String str2, String str3, String str4, ReceiverUserState receiverUserState, String str5, ReceiverBankDetails receiverBankDetails) {
        return new MTChatStates.Success(new MTChatData(str, bool, vpaChatPayeeUser, str2, str3, str4, receiverUserState, str5, receiverBankDetails));
    }

    public final void cn2fu(PaymentCombinationRequest paymentCombinationRequest) {
        String str;
        String receiverCustId = paymentCombinationRequest.getReceiverCustId();
        if (receiverCustId == null || StringsKt.isBlank(receiverCustId)) {
            String receiverPhoneNo = paymentCombinationRequest.getReceiverPhoneNo();
            if (receiverPhoneNo == null || StringsKt.isBlank(receiverPhoneNo)) {
                String receiverVpa = paymentCombinationRequest.getReceiverVpa();
                if (receiverVpa == null || StringsKt.isBlank(receiverVpa)) {
                    String receiverIfsc = paymentCombinationRequest.getReceiverIfsc();
                    if (receiverIfsc == null || StringsKt.isBlank(receiverIfsc)) {
                        String receiverUpiAccRefId = paymentCombinationRequest.getReceiverUpiAccRefId();
                        str = (receiverUpiAccRefId == null || StringsKt.isBlank(receiverUpiAccRefId)) ? null : "ACC_REF_ID";
                    } else {
                        str = "IFSC";
                    }
                } else {
                    str = "UPIID";
                }
            } else {
                str = "PHONE_NO";
            }
        } else {
            str = "CUSTID";
        }
        zPJpxWz = str;
    }

    public final void dhljW(IJRDataModel iJRDataModel) {
        try {
            new Gson().toJson(iJRDataModel);
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final void e13FQ6(MTSDKPayRequestor mTSDKPayRequestor, Activity activity, String str, String str2, ItX6BnZf itX6BnZf) {
        itX6BnZf.setValue(MTChatStates.Loading.INSTANCE);
        MTRequesterWrapper mTRequesterWrapper = new MTRequesterWrapper(mTSDKPayRequestor.getReceiverDetails());
        mTRequesterWrapper.setDisplayImageUrl(mTSDKPayRequestor.getReceiverDetails().getLogo());
        if (str == null) {
            String string = activity.getString(XR9Xco.invalid_acc_refid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            itX6BnZf.setValue(f4bPf(string));
        } else {
            if (StringsKt.isBlank(str)) {
                GU39Hcg gU39Hcg = eszJ2B0a;
                String string2 = activity.getString(XR9Xco.empty_acc_refid);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                itX6BnZf.setValue(gU39Hcg.f4bPf(string2));
                return;
            }
            p664vo.AAnYcst aAnYcst = qLLw0g;
            if (aAnYcst != null) {
                aAnYcst.hideLoader();
            }
            GU39Hcg gU39Hcg2 = eszJ2B0a;
            itX6BnZf.setValue(d3penA(gU39Hcg2, "", null, null, null, null, null, null, null, null, 510, null));
            PCRepository.eszJ2B0a.f4bPf(true);
            net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a, activity, gU39Hcg2.pXVfQS(str2, mTRequesterWrapper), net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE, mTSDKPayRequestor.getMpcChatSourceTracker(), null, false, 48, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f5 A[LOOP:0: B:66:0x01ef->B:68:0x01f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x023f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0248  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00ed, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final Object eImdmIyv(Context context, String str, String str2, String str3, String str4, String str5, String str6, PCError pCError, boolean z10, int i10, boolean z11, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Ref.ObjectRef objectRef;
        String str7;
        String str8;
        String str9;
        String str10;
        int i11;
        boolean z12;
        Context context2;
        PCError pCError2;
        boolean z13;
        String strOsx7Pl0E;
        String str11;
        ReceiverInfo receiverInfo;
        ExtraDataPlugin extraData;
        List<DestinationPayment> destinationPaymentOptionsList;
        Iterator<T> it2;
        String str12 = str5;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i12 = rfq3aa8.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i12 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objIvfTYNl = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = rfq3aa8.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            objectRef = new Ref.ObjectRef();
            if ((str3 != null && !StringsKt.isBlank(str3)) || str12 == null || StringsKt.isBlank(str12)) {
                str7 = str;
                str8 = str2;
                str9 = str4;
                str10 = str6;
                i11 = i10;
                z12 = z11;
                context2 = context;
                pCError2 = pCError;
                z13 = z10;
                strOsx7Pl0E = str3;
            } else {
                net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst aAnYcst = net.one97.paytm.moneytransfer.eas.cache.utility.AAnYcst.eszJ2B0a;
                rfq3aa8.L$0 = context;
                str7 = str;
                rfq3aa8.L$1 = str7;
                str8 = str2;
                rfq3aa8.L$2 = str8;
                str9 = str4;
                rfq3aa8.L$3 = str9;
                rfq3aa8.L$4 = str12;
                str10 = str6;
                rfq3aa8.L$5 = str10;
                rfq3aa8.L$6 = pCError;
                rfq3aa8.L$7 = objectRef;
                rfq3aa8.Z$0 = z10;
                i11 = i10;
                rfq3aa8.I$0 = i11;
                z12 = z11;
                rfq3aa8.Z$1 = z12;
                rfq3aa8.label = 1;
                objIvfTYNl = aAnYcst.ivfTYNl(context, str12, rfq3aa8);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                pCError2 = pCError;
                z13 = z10;
            }
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            if (z13) {
                str11 = "Client Timeout";
            } else if (pCError2 != null) {
                str11 = "Api Error : Code " + pCError2.getCode();
            } else {
                str11 = "Unknown Error";
            }
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, context2, "EAS Combination Failure, Serving through pms ," + str11, "EAS", "Combination", null, 16, null);
            if (strOsx7Pl0E != null || StringsKt.isBlank(strOsx7Pl0E)) {
                PaymentCombinationAPIResponse paymentCombinationAPIResponseZPJpxWz = UpiUtilsKT.eszJ2B0a.zPJpxWz(p497q7.Lx1jI.ueK9oLv(context2), p497q7.Lx1jI.jQ1un5PA(context2), str7, str8, str9, str12, pCError2);
                if (((String) objectRef.element) != null && (destinationPaymentOptionsList = paymentCombinationAPIResponseZPJpxWz.getDestinationPaymentOptionsList()) != null) {
                    it2 = destinationPaymentOptionsList.iterator();
                    while (it2.hasNext()) {
                        ((DestinationPayment) it2.next()).setDestinationMetaDetails(new MetaDetails(null, null, (String) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097147, null));
                    }
                }
                receiverInfo = paymentCombinationAPIResponseZPJpxWz.getReceiverInfo();
                if (receiverInfo != null) {
                    receiverInfo.setPicture(str10);
                }
                extraData = paymentCombinationAPIResponseZPJpxWz.getExtraData();
                if (extraData == null) {
                    extraData = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                }
                extraData.setP2pEnterAmountScreenSource(Boxing.boxInt(i11));
                extraData.setVpaEntered(Boxing.boxBoolean(z12));
                paymentCombinationAPIResponseZPJpxWz.setExtraData(extraData);
                return paymentCombinationAPIResponseZPJpxWz;
            }
            PaymentCombinationAPIResponse paymentCombinationAPIResponseQLLw0g = UpiUtilsKT.eszJ2B0a.qLLw0g(p497q7.Lx1jI.ueK9oLv(context2), p497q7.Lx1jI.jQ1un5PA(context2), str7, str8, strOsx7Pl0E);
            ReceiverInfo receiverInfo2 = paymentCombinationAPIResponseQLLw0g.getReceiverInfo();
            if (receiverInfo2 != null) {
                receiverInfo2.setMerchantId(str12);
            }
            ReceiverInfo receiverInfo3 = paymentCombinationAPIResponseQLLw0g.getReceiverInfo();
            if (receiverInfo3 != null) {
                receiverInfo3.setPicture(str10);
            }
            ReceiverInfo receiverInfo4 = paymentCombinationAPIResponseQLLw0g.getReceiverInfo();
            if (receiverInfo4 != null) {
                receiverInfo4.setCustId(str9);
            }
            ExtraDataPlugin extraData2 = paymentCombinationAPIResponseQLLw0g.getExtraData();
            if (extraData2 == null) {
                extraData2 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
            }
            extraData2.setP2pEnterAmountScreenSource(Boxing.boxInt(i11));
            extraData2.setVpaEntered(Boxing.boxBoolean(z12));
            paymentCombinationAPIResponseQLLw0g.setExtraData(extraData2);
            return paymentCombinationAPIResponseQLLw0g;
        }
        if (i13 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z14 = rfq3aa8.Z$1;
        int i14 = rfq3aa8.I$0;
        z13 = rfq3aa8.Z$0;
        objectRef = (Ref.ObjectRef) rfq3aa8.L$7;
        pCError2 = (PCError) rfq3aa8.L$6;
        String str13 = (String) rfq3aa8.L$5;
        String str14 = (String) rfq3aa8.L$4;
        str9 = (String) rfq3aa8.L$3;
        String str15 = (String) rfq3aa8.L$2;
        String str16 = (String) rfq3aa8.L$1;
        context2 = (Context) rfq3aa8.L$0;
        ResultKt.throwOnFailure(objIvfTYNl);
        z12 = z14;
        i11 = i14;
        str12 = str14;
        str8 = str15;
        str10 = str13;
        str7 = str16;
        Te.MY3jR mY3jR = (Te.MY3jR) objIvfTYNl;
        strOsx7Pl0E = mY3jR != null ? mY3jR.osx7Pl0E() : null;
        objectRef.element = mY3jR != null ? mY3jR.aXYSYCVY() : 0;
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K2 = SvaBAkIt.aXYSYCVY.eLbhX59K();
        if (z13) {
            str11 = "Client Timeout";
        } else if (pCError2 != null) {
            str11 = "Api Error : Code " + pCError2.getCode();
        } else {
            str11 = "Unknown Error";
        }
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K2, context2, "EAS Combination Failure, Serving through pms ," + str11, "EAS", "Combination", null, 16, null);
        if (strOsx7Pl0E != null) {
        }
        PaymentCombinationAPIResponse paymentCombinationAPIResponseZPJpxWz2 = UpiUtilsKT.eszJ2B0a.zPJpxWz(p497q7.Lx1jI.ueK9oLv(context2), p497q7.Lx1jI.jQ1un5PA(context2), str7, str8, str9, str12, pCError2);
        if (((String) objectRef.element) != null) {
            it2 = destinationPaymentOptionsList.iterator();
            while (it2.hasNext()) {
                ((DestinationPayment) it2.next()).setDestinationMetaDetails(new MetaDetails(null, null, (String) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097147, null));
            }
        }
        receiverInfo = paymentCombinationAPIResponseZPJpxWz2.getReceiverInfo();
        if (receiverInfo != null) {
            receiverInfo.setPicture(str10);
        }
        extraData = paymentCombinationAPIResponseZPJpxWz2.getExtraData();
        if (extraData == null) {
            extraData = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        }
        extraData.setP2pEnterAmountScreenSource(Boxing.boxInt(i11));
        extraData.setVpaEntered(Boxing.boxBoolean(z12));
        paymentCombinationAPIResponseZPJpxWz2.setExtraData(extraData);
        return paymentCombinationAPIResponseZPJpxWz2;
    }

    public final String eTQUrp() {
        return zPJpxWz;
    }

    public final MTChatStates.ValidationError f4bPf(String str) {
        return new MTChatStates.ValidationError(str);
    }

    public final boolean fIz14cTt(Context context, String str) {
        return sVizei(str) && p497q7.LNd998w.dhljW(context);
    }

    public final ReceiverUserState fk0tr(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 49) {
            if (str.equals("1")) {
                return ReceiverUserState.INVITE;
            }
            return null;
        }
        if (iHashCode == 50) {
            if (str.equals("2")) {
                return ReceiverUserState.DORMANT;
            }
            return null;
        }
        if (iHashCode == 52 && str.equals("4")) {
            return ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER;
        }
        return null;
    }

    public final String gA0EO(MTSDKPayRequestor mTSDKPayRequestor, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SFMiYa.eszJ2B0a.oZ7qYn(mTSDKPayRequestor.getMpcChatSourceTracker()).getCategory());
        if (z10) {
            Eu8HaRy eu8HaRy = Eu8HaRy.eszJ2B0a;
            if (!StringsKt.contains$default((CharSequence) sb2, (CharSequence) eu8HaRy.d3penA(), false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) sb2, (CharSequence) eu8HaRy.ceTXybVl(), false, 2, (Object) null)) {
                String vpa = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getVpa();
                if (vpa == null || StringsKt.isBlank(vpa)) {
                    sb2.append("_");
                    sb2.append(eu8HaRy.ceTXybVl());
                } else {
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
                    String vpa2 = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getVpa();
                    if (vpa2 == null) {
                        vpa2 = "";
                    }
                    if (rfq3aa8ELbhX59K.rJCQt16(vpa2)) {
                        sb2.append("_");
                        sb2.append(eu8HaRy.d3penA());
                    } else {
                        sb2.append("_");
                        sb2.append(eu8HaRy.ceTXybVl());
                    }
                }
            }
        }
        return sb2.toString();
    }

    public final void gOqrBax(final Activity activity, int i10, int i11, ContactDetail payee, boolean z10, final p664vo.AAnYcst callbackListener, final MPCChatSourceTracker source, final HashMap map, final QLaNltKD scope) {
        String contactName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payee, "payee");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scope, "scope");
        qLLw0g = callbackListener;
        String customerId = payee.getCustomerId();
        p078cf.MY3jR mY3jR = p078cf.MY3jR.eszJ2B0a;
        MTSDKTransferDetail mTSDKTransferDetail = new MTSDKTransferDetail(i10, customerId, mY3jR.eszJ2B0a(activity, payee.getPrimaryPhoneNumber()), payee.getIfsc(), payee.getVpa(), payee.getMerchantId(), payee.getBankName(), payee.getAccountRefId(), null, null, 768, null);
        if (!TextUtils.isEmpty(payee.getDisplayName())) {
            contactName = payee.getDisplayName();
            Intrinsics.checkNotNull(contactName);
        } else if (TextUtils.isEmpty(payee.getContactName())) {
            contactName = "";
        } else {
            contactName = payee.getContactName();
            Intrinsics.checkNotNull(contactName);
        }
        String str = contactName;
        final MTSDKReceiverDetail mTSDKReceiverDetail = new MTSDKReceiverDetail(mTSDKTransferDetail, payee.getBankingName(), str, payee.getImageUrl(), null, Boolean.TRUE, null, null, mY3jR.aXYSYCVY(z10 ? i11 : i10, payee), payee.getContactName(), null, null, 3200, null);
        if (i11 == p664vo.RFQ3AA8.CUSTOMER_ID.getMode()) {
            String customerId2 = mTSDKReceiverDetail.getTransferDetail().getCustomerId();
            if (customerId2 != null) {
                String strEszJ2B0a = p693wo.MY3jR.eszJ2B0a.eszJ2B0a(activity, new MTPaymentTransactionMode.CustomerID(customerId2, mTSDKReceiverDetail.getTransferDetail().getUserType()), map, scope);
                eLbhX59K = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(strEszJ2B0a);
                eszJ2B0a.mTWLV(activity, strEszJ2B0a, mTSDKReceiverDetail, callbackListener, source, scope);
                return;
            }
            return;
        }
        if (i11 == p664vo.RFQ3AA8.CUSTOMER_ID_AND_VPA.getMode()) {
            UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{mTSDKReceiverDetail.getTransferDetail().getCustomerId(), mTSDKReceiverDetail.getTransferDetail().getVpa()}, new Function1() { // from class: net.one97.paytm.moneytransfer.eas.helper.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.bzHsCEa(activity, mTSDKReceiverDetail, map, scope, callbackListener, source, (List) obj);
                }
            });
            return;
        }
        if (i11 == p664vo.RFQ3AA8.MOBILE_NUMBER.getMode()) {
            String mobileNumber = mTSDKReceiverDetail.getTransferDetail().getMobileNumber();
            if (mobileNumber != null) {
                String strEszJ2B0a2 = p693wo.MY3jR.eszJ2B0a.eszJ2B0a(activity, new MTPaymentTransactionMode.MobileNumber(mobileNumber, mTSDKReceiverDetail.getTransferDetail().getUserType()), map, scope);
                eLbhX59K = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(strEszJ2B0a2);
                eszJ2B0a.mTWLV(activity, strEszJ2B0a2, mTSDKReceiverDetail, callbackListener, source, scope);
                return;
            }
            return;
        }
        if (i11 == p664vo.RFQ3AA8.VPA.getMode()) {
            callbackListener.showLoader();
            String vpa = mTSDKTransferDetail.getVpa();
            if (vpa != null && !StringsKt.isBlank(vpa)) {
                p693wo.MY3jR mY3jR2 = p693wo.MY3jR.eszJ2B0a;
                String vpa2 = mTSDKTransferDetail.getVpa();
                Intrinsics.checkNotNull(vpa2);
                String strEszJ2B0a3 = mY3jR2.eszJ2B0a(activity, new MTPaymentTransactionMode.VPA(vpa2, false, mTSDKReceiverDetail.getTransferDetail().getUserType()), map, scope);
                eLbhX59K = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(strEszJ2B0a3);
                mTWLV(activity, strEszJ2B0a3, mTSDKReceiverDetail, callbackListener, source, scope);
            }
            callbackListener.hideLoader();
            return;
        }
        if (i11 != p664vo.RFQ3AA8.BANK_ACCOUNT.getMode()) {
            if (i11 == p664vo.RFQ3AA8.MID.getMode()) {
                callbackListener.showLoader();
                net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(activity, "MID Flow from direct", "Chat", "EAS");
                ajI4U(activity, "", mTSDKReceiverDetail, source, callbackListener, scope);
                callbackListener.hideLoader();
                return;
            }
            return;
        }
        callbackListener.showLoader();
        String accRefId = mTSDKTransferDetail.getAccRefId();
        if (accRefId != null && !StringsKt.isBlank(accRefId)) {
            p693wo.MY3jR mY3jR3 = p693wo.MY3jR.eszJ2B0a;
            String accRefId2 = mTSDKTransferDetail.getAccRefId();
            Intrinsics.checkNotNull(accRefId2);
            String strEszJ2B0a4 = mY3jR3.eszJ2B0a(activity, new MTPaymentTransactionMode.BankAccountWithAccRefId(accRefId2, mTSDKReceiverDetail.getTransferDetail().getUserType()), map, scope);
            eLbhX59K = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(strEszJ2B0a4);
            mTWLV(activity, strEszJ2B0a4, mTSDKReceiverDetail, callbackListener, source, scope);
        }
        callbackListener.hideLoader();
    }

    public final void gbFHS2(String str) {
        if (osx7Pl0E.containsKey(str)) {
            osx7Pl0E.remove(str);
        }
    }

    public final void hOK23P5(Context context, String str, int i10, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, boolean z10, Map map, QLaNltKD qLaNltKD) {
        String name;
        ReceiverInfo receiverInfo;
        YcaGN ycaGNWtGiK9b = wtGiK9b(str);
        if (StringsKt.isBlank(str)) {
            String string = context.getString(XR9Xco.error_chat_refid_null);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            itX6BnZf.setValue(f4bPf(string));
            return;
        }
        if (StringsKt.equals(str, ivfTYNl, true)) {
            String string2 = context.getString(XR9Xco.something_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            itX6BnZf.setValue(f4bPf(string2));
            return;
        }
        if (ycaGNWtGiK9b == null) {
            if (p497q7.LNd998w.dhljW(context)) {
                m7KrVcu(context, str, mTSDKPayRequestor, itX6BnZf, qLaNltKD);
                return;
            }
            String string3 = context.getString(XR9Xco.mt_no_internet_message);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            itX6BnZf.setValue(f4bPf(string3));
            return;
        }
        int i11 = MY3jR.aXYSYCVY[ycaGNWtGiK9b.eLbhX59K().ordinal()];
        if (i11 == 1) {
            eszJ2B0a.m7KrVcu(context, str, mTSDKPayRequestor, itX6BnZf, qLaNltKD);
            return;
        }
        if (i11 != 2) {
            eszJ2B0a.aNB31q(ycaGNWtGiK9b, context, mTSDKPayRequestor, z10, str, i10, itX6BnZf, map, qLaNltKD);
            return;
        }
        Object objEszJ2B0a = ycaGNWtGiK9b.eszJ2B0a();
        PaymentCombinationResult paymentCombinationResult = objEszJ2B0a instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a : null;
        PaymentCombinationAPIResponse result = paymentCombinationResult != null ? paymentCombinationResult.getResult() : null;
        GU39Hcg gU39Hcg = eszJ2B0a;
        if (!gU39Hcg.fIz14cTt(context, str)) {
            if ((result != null ? result.getMerchantInfo() : null) == null) {
                if (result != null) {
                    result.setFromCache(true);
                }
                if (result == null || (receiverInfo = result.getReceiverInfo()) == null || (name = receiverInfo.getName()) == null) {
                    name = "";
                }
                itX6BnZf.setValue(gU39Hcg.z3luKc(result, name));
                gU39Hcg.wZvYQ(ycaGNWtGiK9b, mTSDKPayRequestor, str, context);
                return;
            }
        }
        gU39Hcg.gbFHS2(str);
        kOOHmYh(gU39Hcg, context, str, i10, mTSDKPayRequestor, itX6BnZf, null, false, qLaNltKD, 96, null);
    }

    public final void htsFy(Activity activity, String str, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, HashMap map, QLaNltKD qLaNltKD) {
        if (mTSDKPayRequestor.getReceiverDetails().getPaymentOption() == null) {
            rJCQt16(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getTransferMode(), activity, str, mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getAccRefId(), mTSDKPayRequestor, itX6BnZf, map, qLaNltKD);
            return;
        }
        IJRDataModel paymentOption = mTSDKPayRequestor.getReceiverDetails().getPaymentOption();
        if (paymentOption instanceof p078cf.MY3jR.MTSDKPaymentInformation) {
            p078cf.MY3jR.MTSDKPaymentInformation mTSDKPaymentInformation = (p078cf.MY3jR.MTSDKPaymentInformation) paymentOption;
            rJCQt16(mTSDKPaymentInformation.getTransferDetail().getTransferMode(), activity, str, mTSDKPaymentInformation.getTransferDetail().getAccRefId(), mTSDKPayRequestor, itX6BnZf, map, qLaNltKD);
        }
    }

    public final String iQPti(Context context, PaymentCombinationRequest paymentCombinationRequest, p751yo.LNd998w lNd998w, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentCombinationRequest, "paymentCombinationRequest");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return pGHyP(this, context, paymentCombinationRequest, lNd998w, scope, false, 16, null);
    }

    public final void jAM6dcNA() {
        rjljd6i = null;
        osx7Pl0E.clear();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x008a  */
    public final void jNLC3lHE(Context context, String refId, int i10, MTSDKPayRequestor mtPayRequester, ItX6BnZf listener, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, boolean z10, QLaNltKD scope) {
        MTSDKPayRequestor mTSDKPayRequestor;
        String localizedMessage;
        p664vo.AAnYcst aAnYcst;
        Activity activity;
        View viewDUI84;
        RkdvoZ rkdvoZEszJ2B0a;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Activity activity2;
        IDClkQ0 iDClkQ0ZDWsfFRp;
        View viewDUI85;
        RkdvoZ rkdvoZEszJ2B0a2;
        O5Z56VT6 o5z56vt6EszJ2B0a2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(mtPayRequester, "mtPayRequester");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(scope, "scope");
        try {
            eLbhX59K = oyaOvpOs(refId);
            if (context instanceof Activity) {
                try {
                    activity2 = (Activity) context;
                } catch (Exception e10) {
                    e = e10;
                    mTSDKPayRequestor = mtPayRequester;
                    localizedMessage = e.getLocalizedMessage();
                    if (localizedMessage != null && !StringsKt.isBlank(localizedMessage)) {
                        e.getLocalizedMessage();
                    }
                    aAnYcst = qLLw0g;
                    if (aAnYcst != null) {
                        aAnYcst.hideLoader();
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    if (activity != null || (viewDUI84 = ExtensionsKt.dUI84(activity)) == null || (rkdvoZEszJ2B0a = ROakya.eszJ2B0a(viewDUI84)) == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a)) == null) {
                        return;
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new HicDZW(context, mTSDKPayRequestor, null), 3, null);
                    return;
                }
            } else {
                activity2 = null;
            }
            if (activity2 == null || (viewDUI85 = ExtensionsKt.dUI84(activity2)) == null || (rkdvoZEszJ2B0a2 = ROakya.eszJ2B0a(viewDUI85)) == null || (o5z56vt6EszJ2B0a2 = IMpOqqn.eszJ2B0a(rkdvoZEszJ2B0a2)) == null) {
                mTSDKPayRequestor = mtPayRequester;
                iDClkQ0ZDWsfFRp = null;
            } else {
                UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                C1650GU39Hcg c1650GU39Hcg = new C1650GU39Hcg(context, refId, mtPayRequester, listener, scope, i10, z10, null);
                mTSDKPayRequestor = mtPayRequester;
                try {
                    iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a2, ujGBKKwAXYSYCVY, null, c1650GU39Hcg, 2, null);
                } catch (Exception e11) {
                    e = e11;
                    localizedMessage = e.getLocalizedMessage();
                    if (localizedMessage != null) {
                        e.getLocalizedMessage();
                    }
                    aAnYcst = qLLw0g;
                    if (aAnYcst != null) {
                        aAnYcst.hideLoader();
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    if (activity != null) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            zDWsfFRp = iDClkQ0ZDWsfFRp;
        } catch (Exception e12) {
            e = e12;
        }
    }

    public final YcaGN jdF33N(String str) {
        return wtGiK9b(str);
    }

    public final void m7KrVcu(Context context, String refId, MTSDKPayRequestor mtPayRequester, ItX6BnZf listener, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(mtPayRequester, "mtPayRequester");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(scope, "scope");
        p664vo.AAnYcst aAnYcst = qLLw0g;
        if (aAnYcst != null) {
            aAnYcst.hideLoader();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, aXYSYCVY, null, new W7Cnq5(refId, mtPayRequester, listener, context, null), 2, null);
    }

    public final void mTWLV(Activity context, String refId, MTSDKReceiverDetail receiverDetail, p664vo.AAnYcst callbackListener, MPCChatSourceTracker source, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scope, "scope");
        try {
            zDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, aXYSYCVY, null, new AAnYcst(callbackListener, refId, receiverDetail, context, source, scope, null), 2, null);
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final MTSDKTransferDetail myMyVU(MTSDKPayRequestor mTSDKPayRequestor) {
        MTSDKReceiverDetail receiverDetails;
        MTSDKReceiverDetail receiverDetails2;
        IJRDataModel paymentOption = (mTSDKPayRequestor == null || (receiverDetails2 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails2.getPaymentOption();
        p078cf.MY3jR.MTSDKPaymentInformation mTSDKPaymentInformation = paymentOption instanceof p078cf.MY3jR.MTSDKPaymentInformation ? (p078cf.MY3jR.MTSDKPaymentInformation) paymentOption : null;
        MTSDKTransferDetail transferDetail = mTSDKPaymentInformation != null ? mTSDKPaymentInformation.getTransferDetail() : null;
        if (transferDetail != null) {
            return transferDetail;
        }
        if (mTSDKPayRequestor == null || (receiverDetails = mTSDKPayRequestor.getReceiverDetails()) == null) {
            return null;
        }
        return receiverDetails.getTransferDetail();
    }

    public final void n84TFkA9(Context context, String str, PaymentCombinationRequest paymentCombinationRequest, p751yo.LNd998w lNd998w, boolean z10, QLaNltKD qLaNltKD) {
        supclA(str, YcaGN.MY3jR.zDWsfFRp(YcaGN.ivfTYNl, false, 1, null));
        sMxPLer(Hj.JQAVH.LOADING, null, str);
        PCRepository.eszJ2B0a.nyeBEo(context, paymentCombinationRequest, oqgjooY(str, false), lNd998w, z10, qLaNltKD);
        cn2fu(paymentCombinationRequest);
    }

    public final PCError nyeBEo(Context context, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, MTSDKPayRequestor mTSDKPayRequestor) {
        MTSDKReceiverDetail receiverDetails;
        MTSDKTransferDetail transferDetail;
        if (n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.NoConnectionError) {
            String str = n1vNRFSd.getmErrorCode();
            if (str == null) {
                str = "502";
            }
            return new PCError(str, context.getString(XR9Xco.mt_no_internet_message));
        }
        String mobileNumber = (mTSDKPayRequestor == null || (receiverDetails = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail = receiverDetails.getTransferDetail()) == null) ? null : transferDetail.getMobileNumber();
        if (mobileNumber == null || StringsKt.isBlank(mobileNumber)) {
            return new PCError("INT-NON-502", context.getString(XR9Xco.mt_not_detect_user));
        }
        String str2 = n1vNRFSd.getmErrorCode();
        if (str2 != null && !StringsKt.isBlank(str2) && !StringsKt.equals(n1vNRFSd.getmErrorCode(), "-1", true)) {
            String str3 = n1vNRFSd.getmErrorCode();
            String alertMessage = n1vNRFSd.getAlertMessage();
            if (alertMessage == null) {
                alertMessage = context.getString(XR9Xco.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
            }
            return new PCError(str3, alertMessage);
        }
        if (n1vNRFSd.getStatusCode() == -1) {
            return new PCError("INT-NON-502", context.getString(XR9Xco.mt_not_detect_user));
        }
        String strValueOf = String.valueOf(n1vNRFSd.getStatusCode());
        String alertMessage2 = n1vNRFSd.getAlertMessage();
        if (alertMessage2 == null) {
            alertMessage2 = context.getString(XR9Xco.some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(alertMessage2, "getString(...)");
        }
        return new PCError(strValueOf, alertMessage2);
    }

    public final void oFBLnx7() {
        Iterator it2 = osx7Pl0E.entrySet().iterator();
        while (it2.hasNext()) {
            if (MY3jR.aXYSYCVY[((YcaGN) ((Map.Entry) it2.next()).getValue()).eLbhX59K().ordinal()] == 1) {
                it2.remove();
            }
        }
    }

    public final JQAVH oqgjooY(String str, boolean z10) {
        return new JQAVH(z10, str);
    }

    public final CWlPQz9u oyaOvpOs(String refId) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        dUI84.setValue(bsO5Vo(refId));
        return dUI84;
    }

    public final BeneficiaryContactPaymentModel pXVfQS(String str, MTRequesterWrapper mtPayRequester) {
        ExtraDataPlugin extraDataPlugin;
        ExtraDataPlugin extraDataPlugin2;
        YcaGN ycaGNJdF33N;
        ExtraDataPlugin extraDataPlugin3;
        ExtraDataPlugin extraDataPlugin4;
        Intrinsics.checkNotNullParameter(mtPayRequester, "mtPayRequester");
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        baBvqf(mY3jR.q1ORKN().bJqVw(), net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE, mY3jR.q1ORKN().gSaZIdj());
        if (str != null && !StringsKt.isBlank(str) && (ycaGNJdF33N = jdF33N(str)) != null) {
            try {
                PaymentBaseClass paymentBaseClass = new PaymentBaseClass(null, null, null, null, 15, null);
                Object objEszJ2B0a = ycaGNJdF33N.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.PaymentCombinationResult");
                PaymentCombinationAPIResponse result = ((PaymentCombinationResult) objEszJ2B0a).getResult();
                result.setFromCache(true);
                paymentBaseClass.zDWsfFRp(result, false);
                BeneficiaryContactPaymentModel beneficiaryContactPaymentModelOsx7Pl0E = SFMiYa.eszJ2B0a.osx7Pl0E(mtPayRequester, paymentBaseClass);
                if (beneficiaryContactPaymentModelOsx7Pl0E != null && (extraDataPlugin4 = beneficiaryContactPaymentModelOsx7Pl0E.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
                    extraDataPlugin4.setRefId(str);
                }
                if (beneficiaryContactPaymentModelOsx7Pl0E != null && (extraDataPlugin3 = beneficiaryContactPaymentModelOsx7Pl0E.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
                    extraDataPlugin3.getRefId();
                }
                Intrinsics.checkNotNull(beneficiaryContactPaymentModelOsx7Pl0E);
                return beneficiaryContactPaymentModelOsx7Pl0E;
            } catch (Exception e10) {
                Fe.AAnYcst.eszJ2B0a.eLbhX59K("MTChatCombinationHelper", "putCombinationDetailsAndGetPaymentBaseClass failed", e10, TuplesKt.to("flow", "combination"));
            }
        }
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModelOsx7Pl0E2 = SFMiYa.eszJ2B0a.osx7Pl0E(mtPayRequester, null);
        if (beneficiaryContactPaymentModelOsx7Pl0E2 != null && (extraDataPlugin2 = beneficiaryContactPaymentModelOsx7Pl0E2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
            extraDataPlugin2.setRefId(str);
        }
        if (beneficiaryContactPaymentModelOsx7Pl0E2 != null && (extraDataPlugin = beneficiaryContactPaymentModelOsx7Pl0E2.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) != null) {
            extraDataPlugin.getRefId();
        }
        Intrinsics.checkNotNull(beneficiaryContactPaymentModelOsx7Pl0E2);
        return beneficiaryContactPaymentModelOsx7Pl0E2;
    }

    public final void qCP0O(p573so.LNd998w instrumentType) {
        Intrinsics.checkNotNullParameter(instrumentType, "instrumentType");
        rjljd6i = instrumentType;
    }

    public final String rCZ0V(Context context, PaymentCombinationRequest paymentCombinationRequest, p751yo.LNd998w lNd998w, QLaNltKD scope, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentCombinationRequest, "paymentCombinationRequest");
        Intrinsics.checkNotNullParameter(scope, "scope");
        String strC1pvtY = c1pvtY(paymentCombinationRequest, UhFXwfhx.pOWyalWZ.q1ORKN().lF33E());
        if (StringsKt.equals(strC1pvtY, ivfTYNl, true)) {
            return strC1pvtY;
        }
        yRhi0ouT(context, strC1pvtY, paymentCombinationRequest, null, lNd998w, z10, scope);
        return strC1pvtY;
    }

    public final void rJCQt16(int i10, Activity activity, String str, String str2, MTSDKPayRequestor mTSDKPayRequestor, ItX6BnZf itX6BnZf, HashMap map, QLaNltKD qLaNltKD) {
        if (str != null && !StringsKt.isBlank(str) && (i10 == p664vo.RFQ3AA8.CUSTOMER_ID.getMode() || i10 == p664vo.RFQ3AA8.MOBILE_NUMBER.getMode() || i10 == p664vo.RFQ3AA8.CUSTOMER_ID_AND_VPA.getMode())) {
            if (str != null) {
                eszJ2B0a.hOK23P5(activity, str, i10, mTSDKPayRequestor, itX6BnZf, false, map, qLaNltKD);
            }
        } else {
            if (i10 == p664vo.RFQ3AA8.VPA.getMode()) {
                zgyCN88q(mTSDKPayRequestor, activity, str, itX6BnZf);
                return;
            }
            if (i10 == p664vo.RFQ3AA8.BANK_ACCOUNT.getMode()) {
                e13FQ6(mTSDKPayRequestor, activity, str2, str, itX6BnZf);
            } else {
                if (i10 != p664vo.RFQ3AA8.MID.getMode() || str == null) {
                    return;
                }
                eszJ2B0a.hOK23P5(activity, str, i10, mTSDKPayRequestor, itX6BnZf, false, map, qLaNltKD);
            }
        }
    }

    public final kotlinx.coroutines.flow.HicDZW rrOpSI(Activity activity, String refId, MTSDKReceiverDetail receiverDetail, MPCChatSourceTracker source, HashMap map, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scope, "scope");
        String amount = receiverDetail.getAmount();
        if (amount != null && !StringsKt.isBlank(amount)) {
            Je.GU39Hcg.oyaOvpOs(activity);
        }
        new GsonBuilder().setPrettyPrinting().create().toJson(receiverDetail);
        ItX6BnZf itX6BnZf = dUI84;
        eszJ2B0a.htsFy(activity, refId, new MTSDKPayRequestor(3, receiverDetail, source), dUI84, map, scope);
        return itX6BnZf;
    }

    public final ExtraDataPlugin rtsRj(MTSDKPayRequestor mTSDKPayRequestor, String str) {
        MTSDKReceiverDetail receiverDetails;
        MTSDKTransferDetail transferDetail;
        MTSDKReceiverDetail receiverDetails2;
        MTSDKTransferDetail transferDetail2;
        MTSDKReceiverDetail receiverDetails3;
        MTSDKTransferDetail transferDetail3;
        MTSDKReceiverDetail receiverDetails4;
        MTSDKReceiverDetail receiverDetails5;
        MTSDKReceiverDetail receiverDetails6;
        MTSDKReceiverDetail receiverDetails7;
        MTSDKTransferDetail transferDetail4;
        MTSDKReceiverDetail receiverDetails8;
        MTSDKTransferDetail transferDetail5;
        MTSDKReceiverDetail receiverDetails9;
        MTSDKTransferDetail transferDetail6;
        MTSDKReceiverDetail receiverDetails10;
        MTSDKReceiverDetail receiverDetails11;
        MTSDKReceiverDetail receiverDetails12;
        MTSDKReceiverDetail receiverDetails13;
        MTSDKReceiverDetail receiverDetails14;
        MTSDKReceiverDetail receiverDetails15;
        Integer numValueOf = null;
        String amount = (mTSDKPayRequestor == null || (receiverDetails15 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails15.getAmount();
        String comment = (mTSDKPayRequestor == null || (receiverDetails14 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails14.getComment();
        Boolean boolIsAmountEditable = (mTSDKPayRequestor == null || (receiverDetails13 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails13.isAmountEditable();
        Boolean boolIsCommentEditable = (mTSDKPayRequestor == null || (receiverDetails12 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails12.isCommentEditable();
        String displayName = (mTSDKPayRequestor == null || (receiverDetails11 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails11.getDisplayName();
        String bankingName = (mTSDKPayRequestor == null || (receiverDetails10 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails10.getBankingName();
        String userType = (mTSDKPayRequestor == null || (receiverDetails9 = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail6 = receiverDetails9.getTransferDetail()) == null) ? null : transferDetail6.getUserType();
        ExtraDataPlugin extraDataPlugin = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        extraDataPlugin.setRefId(str);
        boolean zAreEqual = false;
        if (amount != null && amount.length() != 0) {
            extraDataPlugin.setAmount(amount);
            extraDataPlugin.setAmountEditable(boolIsAmountEditable != null ? boolIsAmountEditable.booleanValue() : false);
        }
        if (comment != null && comment.length() != 0) {
            extraDataPlugin.setComment(comment);
            extraDataPlugin.setCommentEditable(boolIsCommentEditable != null ? boolIsCommentEditable.booleanValue() : false);
        }
        extraDataPlugin.setDisplayName(displayName);
        extraDataPlugin.setMobileNo((mTSDKPayRequestor == null || (receiverDetails8 = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail5 = receiverDetails8.getTransferDetail()) == null) ? null : transferDetail5.getMobileNumber());
        extraDataPlugin.setVpa((mTSDKPayRequestor == null || (receiverDetails7 = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail4 = receiverDetails7.getTransferDetail()) == null) ? null : transferDetail4.getVpa());
        extraDataPlugin.setBankingName(bankingName);
        extraDataPlugin.setContactBookName((mTSDKPayRequestor == null || (receiverDetails6 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails6.getContactBookName());
        extraDataPlugin.setMobileNumberMasked((mTSDKPayRequestor == null || (receiverDetails5 = mTSDKPayRequestor.getReceiverDetails()) == null) ? null : receiverDetails5.isMobileNumberMasked());
        if (mTSDKPayRequestor != null && (receiverDetails4 = mTSDKPayRequestor.getReceiverDetails()) != null) {
            zAreEqual = Intrinsics.areEqual(receiverDetails4.isVpaEntered(), Boolean.TRUE);
        }
        extraDataPlugin.setVpaEntered(Boolean.valueOf(zAreEqual));
        extraDataPlugin.setReceiverType(userType);
        extraDataPlugin.setBankName((mTSDKPayRequestor == null || (receiverDetails3 = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail3 = receiverDetails3.getTransferDetail()) == null) ? null : transferDetail3.getBankName());
        extraDataPlugin.setMaskedAccountNumber((mTSDKPayRequestor == null || (receiverDetails2 = mTSDKPayRequestor.getReceiverDetails()) == null || (transferDetail2 = receiverDetails2.getTransferDetail()) == null) ? null : transferDetail2.getMaskedAccNo());
        extraDataPlugin.setMpcChatSourceTracker(mTSDKPayRequestor != null ? mTSDKPayRequestor.getMpcChatSourceTracker() : null);
        if (mTSDKPayRequestor != null && (receiverDetails = mTSDKPayRequestor.getReceiverDetails()) != null && (transferDetail = receiverDetails.getTransferDetail()) != null) {
            numValueOf = Integer.valueOf(transferDetail.getTransferMode());
        }
        extraDataPlugin.setP2pEnterAmountScreenSource(numValueOf);
        return extraDataPlugin;
    }

    public final void sMxPLer(Hj.JQAVH jqavh, IJRPaytmDataModel iJRPaytmDataModel, String str) {
        Pair pair;
        PaymentCombinationAPIResponse paymentCombinationAPIResponse;
        String respCode;
        ItX6BnZf itX6BnZf = oZ7qYn;
        int i10 = MY3jR.eLbhX59K[jqavh.ordinal()];
        UpiPluginReceiversDetail upiPluginReceiversDetailSgXstV = null;
        if (i10 == 1) {
            pair = new Pair(0, null);
        } else if (i10 == 2) {
            if (iJRPaytmDataModel != null && (upiPluginReceiversDetailSgXstV = eszJ2B0a.sgXstV((PaymentCombinationAPIResponse) iJRPaytmDataModel)) != null) {
                upiPluginReceiversDetailSgXstV.setRefId(str);
            }
            new GsonBuilder().setPrettyPrinting().create().toJson(upiPluginReceiversDetailSgXstV);
            pair = new Pair(1, upiPluginReceiversDetailSgXstV);
        } else if (i10 != 3) {
            pair = new Pair(null, null);
        } else if (!(iJRPaytmDataModel instanceof PaymentCombinationAPIResponse) || (respCode = (paymentCombinationAPIResponse = (PaymentCombinationAPIResponse) iJRPaytmDataModel).getRespCode()) == null || StringsKt.isBlank(respCode)) {
            pair = new Pair(2, null);
        } else if (StringsKt.equals(paymentCombinationAPIResponse.getRespCode(), "BT_INV_435", true) || StringsKt.equals(paymentCombinationAPIResponse.getRespCode(), "BT_INV_403", true)) {
            UpiPluginReceiversDetail upiPluginReceiversDetail = new UpiPluginReceiversDetail(null, null, null, null, null, null, null, null, str, null, Boolean.TRUE, 767, null);
            new GsonBuilder().setPrettyPrinting().create().toJson(upiPluginReceiversDetail);
            pair = new Pair(1, upiPluginReceiversDetail);
        } else {
            pair = new Pair(2, null);
        }
        itX6BnZf.setValue(pair);
    }

    public final boolean sVizei(String str) {
        YcaGN ycaGNWtGiK9b;
        int iBJqVw = UhFXwfhx.pOWyalWZ.q1ORKN().bJqVw();
        if (iBJqVw > 0 && (ycaGNWtGiK9b = wtGiK9b(str)) != null) {
            Object objEszJ2B0a = ycaGNWtGiK9b.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.PaymentCombinationResult");
            long requestTime = ((PaymentCombinationResult) objEszJ2B0a).getRequestTime();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(requestTime);
            calendar.add(13, iBJqVw);
            if (Calendar.getInstance().getTimeInMillis() >= calendar.getTimeInMillis()) {
                return true;
            }
        }
        return false;
    }

    public final UpiPluginReceiversDetail sgXstV(PaymentCombinationAPIResponse paymentCombinationAPIResponse) {
        UpiPluginReceiversDetail upiPluginReceiversDetail = new UpiPluginReceiversDetail(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        if (StringsKt.equals(paymentCombinationAPIResponse.getCategory(), SDKConstants.P2M, true) || paymentCombinationAPIResponse.getMerchantInfo() != null) {
            upiPluginReceiversDetail.setMerchantInfo(paymentCombinationAPIResponse.getMerchantInfo());
            return upiPluginReceiversDetail;
        }
        ReceiverInfo receiverInfo = paymentCombinationAPIResponse.getReceiverInfo();
        DestinationPayment destinationPayment = null;
        Object obj = null;
        upiPluginReceiversDetail.setCustId(receiverInfo != null ? receiverInfo.getCustId() : null);
        ReceiverInfo receiverInfo2 = paymentCombinationAPIResponse.getReceiverInfo();
        upiPluginReceiversDetail.setName(receiverInfo2 != null ? receiverInfo2.getName() : null);
        ReceiverInfo receiverInfo3 = paymentCombinationAPIResponse.getReceiverInfo();
        upiPluginReceiversDetail.setPhoneNumber(receiverInfo3 != null ? receiverInfo3.getPhoneNumber() : null);
        ReceiverInfo receiverInfo4 = paymentCombinationAPIResponse.getReceiverInfo();
        upiPluginReceiversDetail.setImageUrl(receiverInfo4 != null ? receiverInfo4.getPicture() : null);
        List<DestinationPayment> destinationPaymentOptionsList = paymentCombinationAPIResponse.getDestinationPaymentOptionsList();
        if (destinationPaymentOptionsList != null && !destinationPaymentOptionsList.isEmpty()) {
            HashSet hashSet = new HashSet();
            List<DestinationPayment> destinationPaymentOptionsList2 = paymentCombinationAPIResponse.getDestinationPaymentOptionsList();
            if (destinationPaymentOptionsList2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : destinationPaymentOptionsList2) {
                    if (hashSet.contains(((DestinationPayment) obj2).getDestinationPaymentIdentifier())) {
                        arrayList.add(obj2);
                    }
                }
                for (Object obj3 : arrayList) {
                    String vpaId = ((DestinationPayment) obj3).getVpaId();
                    if (!(vpaId == null || StringsKt.isBlank(vpaId))) {
                        obj = obj3;
                        break;
                    }
                }
                destinationPayment = (DestinationPayment) obj;
            }
            if (destinationPayment != null) {
                upiPluginReceiversDetail.setVpa(destinationPayment.getVpaId());
                upiPluginReceiversDetail.setAccountNo(destinationPayment.getBankAccountNumber());
                upiPluginReceiversDetail.setBankName(destinationPayment.getBankName());
                upiPluginReceiversDetail.setIfsc(destinationPayment.getIfscCode());
            }
        }
        return upiPluginReceiversDetail;
    }

    public final void supclA(String str, YcaGN ycaGN) {
        osx7Pl0E.put(str, ycaGN);
        oyaOvpOs(str);
    }

    public final String uTIfLNK0(String str, PaymentBaseClass paymentBaseClass, boolean z10) {
        if (z10 && !StringsKt.equals(str, ivfTYNl, true)) {
            int i10 = MY3jR.eszJ2B0a[VI3TfJlk.Companion.eszJ2B0a(paymentBaseClass).ordinal()];
            if (i10 == 1) {
                return str + ".gallery";
            }
            if (i10 == 2) {
                return str + ".scan";
            }
            if (i10 == 3) {
                return str + ".mid";
            }
            if (i10 == 4) {
                return str + ".deeplink";
            }
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return str;
    }

    public final void uYRSwDm() {
        eLbhX59K = null;
        IDClkQ0 iDClkQ0 = zDWsfFRp;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final void wZvYQ(YcaGN ycaGN, MTSDKPayRequestor mTSDKPayRequestor, String str, Context context) {
        IJRDataModel iJRDataModel;
        if (ycaGN == null || (iJRDataModel = (IJRDataModel) ycaGN.eszJ2B0a()) == null) {
            return;
        }
        PaymentCombinationAPIResponse result = ((PaymentCombinationResult) iJRDataModel).getResult();
        String customerId = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getCustomerId();
        if (customerId != null && !StringsKt.isBlank(customerId)) {
            ReceiverInfo receiverInfo = result.getReceiverInfo();
            String custId = receiverInfo != null ? receiverInfo.getCustId() : null;
            if (custId == null || StringsKt.isBlank(custId)) {
                ReceiverInfo receiverInfo2 = result.getReceiverInfo();
                if (receiverInfo2 == null) {
                    receiverInfo2 = new ReceiverInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
                }
                receiverInfo2.setCustId(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getCustomerId());
                result.setReceiverInfo(receiverInfo2);
            }
        }
        String mobileNumber = mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber();
        if (mobileNumber != null && !StringsKt.isBlank(mobileNumber)) {
            ReceiverInfo receiverInfo3 = result.getReceiverInfo();
            String phoneNumber = receiverInfo3 != null ? receiverInfo3.getPhoneNumber() : null;
            if (phoneNumber == null || StringsKt.isBlank(phoneNumber)) {
                ReceiverInfo receiverInfo4 = result.getReceiverInfo();
                if (receiverInfo4 == null) {
                    receiverInfo4 = new ReceiverInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
                }
                receiverInfo4.setPhoneNumber(mTSDKPayRequestor.getReceiverDetails().getTransferDetail().getMobileNumber());
                result.setReceiverInfo(receiverInfo4);
            }
        }
        GU39Hcg gU39Hcg = eszJ2B0a;
        result.setExtraData(gU39Hcg.rtsRj(mTSDKPayRequestor, str));
        ReceiverInfo receiverInfo5 = result.getReceiverInfo();
        if (receiverInfo5 != null) {
            String name = receiverInfo5.getName();
            if (name == null || name.length() == 0) {
                receiverInfo5.setDisplayNameOnChat(mTSDKPayRequestor.getReceiverDetails().getDisplayName());
            }
            String picture = receiverInfo5.getPicture();
            if (picture == null || picture.length() == 0) {
                receiverInfo5.setPicture(mTSDKPayRequestor.getReceiverDetails().getLogo());
            }
        }
        p664vo.AAnYcst aAnYcst = qLLw0g;
        if (aAnYcst != null) {
            aAnYcst.hideLoader();
        }
        gU39Hcg.dhljW(result);
        PCRepository.eszJ2B0a.f4bPf(true);
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.osx7Pl0E(context, result, net.one97.paytm.upi.transaction.common.models.GU39Hcg.Lx1jI.INSTANCE, mTSDKPayRequestor.getMpcChatSourceTracker(), 0);
    }

    public final YcaGN wtGiK9b(String str) {
        if (str == null || StringsKt.isBlank(str) || !osx7Pl0E.containsKey(str)) {
            return null;
        }
        if (rjljd6i != p573so.LNd998w.UPI_LITE) {
            return (YcaGN) osx7Pl0E.get(str);
        }
        jAM6dcNA();
        return null;
    }

    public final void yRhi0ouT(Context context, String refId, PaymentCombinationRequest paymentCombinationRequest, net.one97.paytm.upi.transaction.common.models.GU39Hcg gU39Hcg, p751yo.LNd998w lNd998w, boolean z10, QLaNltKD scope) {
        PaymentCombinationAPIResponse result;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(paymentCombinationRequest, "paymentCombinationRequest");
        Intrinsics.checkNotNullParameter(scope, "scope");
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        baBvqf(mY3jR.q1ORKN().bJqVw(), gU39Hcg, mY3jR.q1ORKN().gSaZIdj());
        YcaGN ycaGNWtGiK9b = wtGiK9b(refId);
        if (ycaGNWtGiK9b == null) {
            n84TFkA9(context, refId, paymentCombinationRequest, lNd998w, z10, scope);
            return;
        }
        if (ycaGNWtGiK9b.eLbhX59K() != net.one97.paytm.pluginupi.common.model.VI3TfJlk.SUCCESS) {
            if (ycaGNWtGiK9b.eLbhX59K() != net.one97.paytm.pluginupi.common.model.VI3TfJlk.LOADING) {
                n84TFkA9(context, refId, paymentCombinationRequest, lNd998w, z10, scope);
                return;
            }
            return;
        }
        if (lNd998w != null) {
            Object objEszJ2B0a = ycaGNWtGiK9b.eszJ2B0a();
            PaymentCombinationResult paymentCombinationResult = objEszJ2B0a instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a : null;
            if (paymentCombinationResult != null && (result = paymentCombinationResult.getResult()) != null) {
                result.setFromCache(true);
            }
        }
        JQAVH jqavhOqgjooY = oqgjooY(refId, true);
        Object objEszJ2B0a2 = ycaGNWtGiK9b.eszJ2B0a();
        PaymentCombinationResult paymentCombinationResult2 = objEszJ2B0a2 instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a2 : null;
        jqavhOqgjooY.eszJ2B0a(paymentCombinationResult2 != null ? paymentCombinationResult2.getResult() : null);
    }

    public final String ydGaB1bU(MTSDKPayRequestor mTSDKPayRequestor) {
        MTSDKTransferDetail mTSDKTransferDetailMyMyVU = myMyVU(mTSDKPayRequestor);
        if (mTSDKTransferDetailMyMyVU != null) {
            return mTSDKTransferDetailMyMyVU.getVpa();
        }
        return null;
    }

    public final boolean yxejkub(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.NoConnectionError || n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.TimeOutError || n1vNRFSd.getmErrorType() == NetworkCustomError.ErrorType.NetworkError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MTChatStates.Success z3luKc(PaymentCombinationAPIResponse paymentCombinationAPIResponse, String str) {
        DestinationPayment destinationPayment;
        MerchantInfo merchantInfo;
        HashMap<String, String> extendedInfo;
        ReceiverInfo receiverInfo;
        ReceiverInfo receiverInfo2;
        ReceiverInfo receiverInfo3;
        ReceiverInfo receiverInfo4;
        ReceiverInfo receiverInfo5;
        List<DestinationPayment> destinationPaymentOptionsList;
        Object next;
        String vpaId;
        String merchantId = null;
        if (paymentCombinationAPIResponse == null || (destinationPaymentOptionsList = paymentCombinationAPIResponse.getDestinationPaymentOptionsList()) == null) {
            destinationPayment = null;
        } else {
            Iterator<T> it2 = destinationPaymentOptionsList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                DestinationPayment destinationPayment2 = (DestinationPayment) next;
                String cmId = destinationPayment2.getCmId();
                if (cmId != null && !StringsKt.isBlank(cmId) && (vpaId = destinationPayment2.getVpaId()) != null && !StringsKt.isBlank(vpaId)) {
                    break;
                }
            }
            destinationPayment = (DestinationPayment) next;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{(paymentCombinationAPIResponse == null || (receiverInfo5 = paymentCombinationAPIResponse.getReceiverInfo()) == null) ? null : receiverInfo5.getAccountNumber(), (paymentCombinationAPIResponse == null || (receiverInfo4 = paymentCombinationAPIResponse.getReceiverInfo()) == null) ? null : receiverInfo4.getAccountIfsc()}, new Function1() { // from class: net.one97.paytm.moneytransfer.eas.helper.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.egsKh(objectRef, (List) obj);
            }
        });
        String custId = (paymentCombinationAPIResponse == null || (receiverInfo3 = paymentCombinationAPIResponse.getReceiverInfo()) == null) ? null : receiverInfo3.getCustId();
        boolean z10 = !(custId == null || StringsKt.isBlank(custId));
        if (destinationPayment == null) {
            if (paymentCombinationAPIResponse != null && (receiverInfo2 = paymentCombinationAPIResponse.getReceiverInfo()) != null) {
                receiverInfo2.getPrimaryBankDetail();
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            String primaryBankDetail = (paymentCombinationAPIResponse == null || (receiverInfo = paymentCombinationAPIResponse.getReceiverInfo()) == null) ? null : receiverInfo.getPrimaryBankDetail();
            ReceiverUserState receiverUserStateFk0tr = fk0tr((paymentCombinationAPIResponse == null || (extendedInfo = paymentCombinationAPIResponse.getExtendedInfo()) == null) ? null : extendedInfo.get("receiverUserState"));
            if (paymentCombinationAPIResponse != null && (merchantInfo = paymentCombinationAPIResponse.getMerchantInfo()) != null) {
                merchantId = merchantInfo.getMerchantId();
            }
            return d3penA(this, str, boolValueOf, null, primaryBankDetail, null, null, receiverUserStateFk0tr, merchantId, (ReceiverBankDetails) objectRef.element, 48, null);
        }
        String vpaId2 = destinationPayment.getVpaId();
        Intrinsics.checkNotNull(vpaId2);
        String vpaId3 = destinationPayment.getVpaId();
        Intrinsics.checkNotNull(vpaId3);
        String verifiedName = destinationPayment.getVerifiedName();
        String verifiedName2 = destinationPayment.getVerifiedName();
        ReceiverInfo receiverInfo6 = paymentCombinationAPIResponse.getReceiverInfo();
        String name = receiverInfo6 != null ? receiverInfo6.getName() : null;
        ReceiverInfo receiverInfo7 = paymentCombinationAPIResponse.getReceiverInfo();
        VpaChatPayeeUser vpaChatPayeeUser = new VpaChatPayeeUser(vpaId2, vpaId3, "VPA2VPA", verifiedName, "", verifiedName2, null, name, receiverInfo7 != null ? receiverInfo7.getPicture() : null);
        new GsonBuilder().setPrettyPrinting().create().toJson(vpaChatPayeeUser);
        ReceiverInfo receiverInfo8 = paymentCombinationAPIResponse.getReceiverInfo();
        if (receiverInfo8 != null) {
            receiverInfo8.getPrimaryBankDetail();
        }
        Boolean boolValueOf2 = Boolean.valueOf(z10);
        ReceiverInfo receiverInfo9 = paymentCombinationAPIResponse.getReceiverInfo();
        String primaryBankDetail2 = receiverInfo9 != null ? receiverInfo9.getPrimaryBankDetail() : null;
        HashMap<String, String> extendedInfo2 = paymentCombinationAPIResponse.getExtendedInfo();
        ReceiverUserState receiverUserStateFk0tr2 = fk0tr(extendedInfo2 != null ? extendedInfo2.get("receiverUserState") : null);
        MerchantInfo merchantInfo2 = paymentCombinationAPIResponse.getMerchantInfo();
        return d3penA(this, str, boolValueOf2, vpaChatPayeeUser, primaryBankDetail2, null, null, receiverUserStateFk0tr2, merchantInfo2 != null ? merchantInfo2.getMerchantId() : null, (ReceiverBankDetails) objectRef.element, 48, null);
    }

    public final void zgyCN88q(MTSDKPayRequestor mTSDKPayRequestor, Activity activity, String str, ItX6BnZf itX6BnZf) {
        itX6BnZf.setValue(MTChatStates.Loading.INSTANCE);
        MTRequesterWrapper mTRequesterWrapper = new MTRequesterWrapper(mTSDKPayRequestor.getReceiverDetails());
        mTRequesterWrapper.setDisplayImageUrl(mTSDKPayRequestor.getReceiverDetails().getLogo());
        String strYdGaB1bU = ydGaB1bU(mTSDKPayRequestor);
        if (strYdGaB1bU == null || StringsKt.isBlank(strYdGaB1bU)) {
            mTRequesterWrapper.setPCError(new PCError("404", "Invalid VPA"));
        }
        itX6BnZf.setValue(d3penA(this, "", null, null, null, null, null, null, null, null, 510, null));
        p664vo.AAnYcst aAnYcst = qLLw0g;
        if (aAnYcst != null) {
            aAnYcst.hideLoader();
        }
        PCRepository.eszJ2B0a.f4bPf(true);
        net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a, activity, pXVfQS(str, mTRequesterWrapper), net.one97.paytm.upi.transaction.common.models.GU39Hcg.MY3jR.INSTANCE, mTSDKPayRequestor.getMpcChatSourceTracker(), null, false, 48, null);
    }

    public final void zlPyDfl() {
        BottomSheetData preSelectionBottomSheet;
        PaymentCombinationAPIResponse result;
        BottomSheetData preSelectionBottomSheet2;
        PaymentCombinationAPIResponse result2;
        Iterator it2 = osx7Pl0E.entrySet().iterator();
        while (it2.hasNext()) {
            YcaGN ycaGN = (YcaGN) ((Map.Entry) it2.next()).getValue();
            if (MY3jR.aXYSYCVY[ycaGN.eLbhX59K().ordinal()] == 2) {
                Object objEszJ2B0a = ycaGN.eszJ2B0a();
                String type = null;
                PaymentCombinationResult paymentCombinationResult = objEszJ2B0a instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a : null;
                if (paymentCombinationResult == null || (result2 = paymentCombinationResult.getResult()) == null || result2.isValidResponse()) {
                    Object objEszJ2B0a2 = ycaGN.eszJ2B0a();
                    PaymentCombinationResult paymentCombinationResult2 = objEszJ2B0a2 instanceof PaymentCombinationResult ? (PaymentCombinationResult) objEszJ2B0a2 : null;
                    String type2 = (paymentCombinationResult2 == null || (result = paymentCombinationResult2.getResult()) == null || (preSelectionBottomSheet2 = result.getPreSelectionBottomSheet()) == null) ? null : preSelectionBottomSheet2.getType();
                    if (type2 != null && !StringsKt.isBlank(type2)) {
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"RECEIVER_BANK_HEALTH_RED", "ERROR", "RECEIVER_RISK_BLOCKED", "SENDER_BANK_HEALTH_RED", "RECEIVER_BANK_DETAILS_NOT_FOUND", "RETRY_DOWNSTREAM_ERROR"});
                        Object objEszJ2B0a3 = ycaGN.eszJ2B0a();
                        PaymentCombinationAPIResponse paymentCombinationAPIResponse = objEszJ2B0a3 instanceof PaymentCombinationAPIResponse ? (PaymentCombinationAPIResponse) objEszJ2B0a3 : null;
                        if (paymentCombinationAPIResponse != null && (preSelectionBottomSheet = paymentCombinationAPIResponse.getPreSelectionBottomSheet()) != null) {
                            type = preSelectionBottomSheet.getType();
                        }
                        if (CollectionsKt.contains(listListOf, type)) {
                        }
                    }
                }
                it2.remove();
            }
        }
    }
}
