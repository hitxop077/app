package net.one97.paytm.passbook.tags.data.repo;

import Mh.TransactionGetTagRequest;
import Mh.TransactionGetTagResponse;
import Mh.TransactionSaveTagRequest;
import Mh.TransactionSaveTagResponse;
import Ph.LNd998w;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p597th.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements Oh.AAnYcst {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ TransactionGetTagRequest $transactionGetTagRequest;
        final /* synthetic */ String $userToken;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.data.repo.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1764MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ SFMiYa njNibPNp;

            public C1764MY3jR(SFMiYa sFMiYa) {
                this.njNibPNp = sFMiYa;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                TransactionGetTagResponse xbU7b = iJRPaytmDataModel instanceof TransactionGetTagResponse ? (TransactionGetTagResponse) iJRPaytmDataModel : null;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, xbU7b, networkCustomError)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (iJRPaytmDataModel instanceof TransactionGetTagResponse) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, TransactionGetTagRequest transactionGetTagRequest, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$userToken = str;
            this.$transactionGetTagRequest = transactionGetTagRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$userToken, this.$transactionGetTagRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
            String str = this.$userToken;
            TransactionGetTagRequest transactionGetTagRequest = this.$transactionGetTagRequest;
            this.L$0 = str;
            this.L$1 = transactionGetTagRequest;
            this.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
            vI3TfJlk.z3luKc();
            String str2 = LNd998w.dUI84().iQJlO() + "?pthVersion=103";
            if (str == null || str.length() == 0) {
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                p597th.AAnYcst aAnYcstEszJ2B0a = p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError());
                if (vI3TfJlk.isActive()) {
                    vI3TfJlk.resumeWith(Result.m429constructorimpl(aAnYcstEszJ2B0a));
                }
            }
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("Authorization", "{userToken=" + str + "}"), TuplesKt.to("client", "androidapp"), TuplesKt.to("key_source", CJRConstants.PASS_ORIGIN_PASSBOOK), TuplesKt.to("Content-Type", "application/json"));
            C1764MY3jR c1764MY3jR = new C1764MY3jR(vI3TfJlk);
            Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
            String simpleName = Reflection.getOrCreateKotlinClass(MY3jR.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(applicationContext, str2, methodType, userFacing, simpleName, new TransactionGetTagResponse(null, null, null, null, null, null, 63, null), c1764MY3jR);
            String json = LNd998w.osx7Pl0E().toJson(transactionGetTagRequest);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            rfq3aa8.jAM6dcNA(json).rtsRj(mapHashMapOf).oZ7qYn();
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objSMxPLer == coroutine_suspended ? coroutine_suspended : objSMxPLer;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.data.repo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1765MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ TransactionSaveTagRequest $transactionSaveTagRequest;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.data.repo.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1766MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ SFMiYa njNibPNp;

            public C1766MY3jR(SFMiYa sFMiYa) {
                this.njNibPNp = sFMiYa;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                TransactionSaveTagResponse gU39Hcg = iJRPaytmDataModel instanceof TransactionSaveTagResponse ? (TransactionSaveTagResponse) iJRPaytmDataModel : null;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, gU39Hcg, networkCustomError)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                if (iJRPaytmDataModel instanceof TransactionSaveTagResponse) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(Intrinsics.areEqual(((TransactionSaveTagResponse) iJRPaytmDataModel).getStatus(), "Success") ? p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel) : p597th.AAnYcst.zDWsfFRp.eszJ2B0a(200, iJRPaytmDataModel, new NetworkCustomError())));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1765MY3jR(TransactionSaveTagRequest transactionSaveTagRequest, Continuation<? super C1765MY3jR> continuation) {
            super(2, continuation);
            this.$transactionSaveTagRequest = transactionSaveTagRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1765MY3jR(this.$transactionSaveTagRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
            MY3jR mY3jR = MY3jR.this;
            TransactionSaveTagRequest transactionSaveTagRequest = this.$transactionSaveTagRequest;
            this.L$0 = mY3jR;
            this.L$1 = transactionSaveTagRequest;
            this.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
            vI3TfJlk.z3luKc();
            String str = LNd998w.dUI84().pe41HzYS() + "?pthVersion=103";
            String strQ1ORKN = NUIvmoc.q1ORKN(mY3jR.eszJ2B0a);
            if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                p597th.AAnYcst aAnYcstEszJ2B0a = p597th.AAnYcst.zDWsfFRp.eszJ2B0a(401, null, new NetworkCustomError());
                if (vI3TfJlk.isActive()) {
                    vI3TfJlk.resumeWith(Result.m429constructorimpl(aAnYcstEszJ2B0a));
                }
            }
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("Authorization", "{userToken=" + strQ1ORKN + "}"), TuplesKt.to("client", "androidapp"), TuplesKt.to("key_source", CJRConstants.PASS_ORIGIN_PASSBOOK), TuplesKt.to("Content-Type", "application/json"));
            Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
            String simpleName = Reflection.getOrCreateKotlinClass(MY3jR.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(applicationContext, str, methodType, userFacing, simpleName, new TransactionSaveTagResponse(null, false, null, null, null, null, 63, null), new C1766MY3jR(vI3TfJlk));
            String json = LNd998w.osx7Pl0E().toJson(transactionSaveTagRequest);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            rfq3aa8.jAM6dcNA(json).rtsRj(mapHashMapOf).oZ7qYn();
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objSMxPLer == coroutine_suspended ? coroutine_suspended : objSMxPLer;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((C1765MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // Oh.AAnYcst
    public Object aXYSYCVY(String str, TransactionGetTagRequest transactionGetTagRequest, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new AAnYcst(str, transactionGetTagRequest, null), continuation);
    }

    @Override // Oh.AAnYcst
    public Object eszJ2B0a(TransactionSaveTagRequest transactionSaveTagRequest, Continuation continuation) {
        return HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new C1765MY3jR(transactionSaveTagRequest, null), continuation);
    }
}
