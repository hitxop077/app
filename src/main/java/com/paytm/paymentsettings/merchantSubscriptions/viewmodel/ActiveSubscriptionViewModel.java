package com.paytm.paymentsettings.merchantSubscriptions.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p497q7.VVpVRy;
import p617u6.Bv3FS;
import p617u6.Gyx10a;
import p617u6.H8UuVVi;
import p617u6.Jg4Z0Io9;
import p617u6.JmXmcSi;
import p617u6.N1vNRFSd;
import p617u6.O5Z56VT6;
import p617u6.RkdvoZ;
import p617u6.SFMiYa;
import p617u6.U080F;
import p617u6.VI3TfJlk;
import p617u6.XR9Xco;
import p617u6.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0001hB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010!R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010!R\"\u00105\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u000fR\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010!R(\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010!\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010!R\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010!R\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u00107R\u001d\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0T8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020#0T8F¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020&0T8F¢\u0006\u0006\u001a\u0004\bZ\u0010VR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020&0T8F¢\u0006\u0006\u001a\u0004\b\\\u0010VR\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020&0T8F¢\u0006\u0006\u001a\u0004\b^\u0010VR\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020&0T8F¢\u0006\u0006\u001a\u0004\b`\u0010VR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020<0T8F¢\u0006\u0006\u001a\u0004\bb\u0010VR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00060T8F¢\u0006\u0006\u001a\u0004\bd\u0010VR\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020&0T8F¢\u0006\u0006\u001a\u0004\bf\u0010V¨\u0006i"}, d2 = {"Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/paytm/paymentsettings/common/data/MY3jR;", "repository", "Landroid/app/Application;", "application", "", "screenName", "<init>", "(Lcom/paytm/paymentsettings/common/data/MY3jR;Landroid/app/Application;Ljava/lang/String;)V", "", "ueK9oLv", "()V", "actionType", "n40GqHTQ", "(Ljava/lang/String;)V", "state", "otp", "pRC4y", "(Ljava/lang/String;Ljava/lang/String;)V", "onCleared", "Lcom/paytm/network/model/IJRPaytmDataModel;", "successResponse", "fxjjp3L", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Landroid/content/Context;", "njNibPNp", "Landroid/content/Context;", "mContext", "Landroidx/lifecycle/AfGFIA;", "", "Lu6/MY3jR;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_mActiveSubscriptionDetailList", "Lcom/paytm/network/model/NetworkCustomError;", "gmzPK", "_mNetworkCustomError", "", "zYD7SXW6", "_mDataLoaded", "xINpNt2d", "_mNoDataFound", "fdmP9GD", "_mShowAlert", "vskcqLTQ", "_mInvalidOtp", "pz7TsV", "Z", "t6NhO2", "()Z", "xaBTL6e", "(Z)V", "mResendOtpRequested", "dNE3s", "Ljava/lang/String;", "zY0gbzI", "()Ljava/lang/String;", "setOtpSentText", "otpSentText", "Lcom/paytm/paymentsettings/merchantSubscriptions/viewmodel/ActiveSubscriptionViewModel$MY3jR;", "i2VlO", "_mShowStatusToast", "zigsCJW", "i8UtiT", "()Landroidx/lifecycle/AfGFIA;", "setMCurrentSelectedItem", "(Landroidx/lifecycle/AfGFIA;)V", "mCurrentSelectedItem", "ca3iT", "_mShowOtpScreen", "bBHqyf", "_mShowSessionTimeout", "Lkotlinx/coroutines/IMpOqqn;", "xnFvJEz", "Lkotlinx/coroutines/IMpOqqn;", "job", "Lkotlinx/coroutines/QLaNltKD;", "cOkM2", "Lkotlinx/coroutines/QLaNltKD;", "coroutineContext", "sRtu3PUY", "Lcom/paytm/paymentsettings/common/data/MY3jR;", "ytgMq", "Landroidx/lifecycle/ZKBAd;", "vY04b", "()Landroidx/lifecycle/ZKBAd;", "mActiveSubscriptionDetailList", "p5ixf7A", "mNetworkCustomError", "vZ7b2", "mDataLoaded", "pYrsb", "mNoDataFound", "bbHLTg0", "mShowAlert", "hk3cm", "mInvalidOtp", "kHUok5hr", "mShowStatusToast", "znIff", "mShowOtpScreen", "mO2eijT", "mShowSessionTimeout", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class ActiveSubscriptionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AfGFIA _mShowSessionTimeout;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final QLaNltKD coroutineContext;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AfGFIA _mShowOtpScreen;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String otpSentText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public AfGFIA _mShowAlert;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA _mNetworkCustomError;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AfGFIA _mShowStatusToast;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context mContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean mResendOtpRequested;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final com.paytm.paymentsettings.common.data.MY3jR repository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA _mActiveSubscriptionDetailList;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA _mInvalidOtp;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA _mNoDataFound;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final IMpOqqn job;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final String screenName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA _mDataLoaded;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA mCurrentSelectedItem;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $otp;
        final /* synthetic */ String $state;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        private QLaNltKD p$;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ SFMiYa $body;
            final /* synthetic */ U080F $head;
            Object L$0;
            int label;
            private QLaNltKD p$;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SFMiYa sFMiYa, U080F u080f, Continuation continuation) {
                super(2, continuation);
                this.$body = sFMiYa;
                this.$head = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                MY3jR mY3jR = AAnYcst.this.new MY3jR(this.$body, this.$head, completion);
                mY3jR.p$ = (QLaNltKD) obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((MY3jR) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                QLaNltKD qLaNltKD = this.p$;
                com.paytm.paymentsettings.common.data.MY3jR mY3jR = ActiveSubscriptionViewModel.this.repository;
                String str = ActiveSubscriptionViewModel.this.screenName;
                SFMiYa sFMiYa = this.$body;
                U080F u080f = this.$head;
                this.L$0 = qLaNltKD;
                this.label = 1;
                Object objEszJ2B0a = mY3jR.eszJ2B0a(str, sFMiYa, u080f, this);
                return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$state = str;
            this.$otp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            AAnYcst aAnYcst = ActiveSubscriptionViewModel.this.new AAnYcst(this.$state, this.$otp, completion);
            aAnYcst.p$ = (QLaNltKD) obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AAnYcst) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objRjljd6i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = this.p$;
                    p617u6.MY3jR mY3jR = (p617u6.MY3jR) ActiveSubscriptionViewModel.this.getMCurrentSelectedItem().getValue();
                    SFMiYa sFMiYa = new SFMiYa(mY3jR != null ? mY3jR.getMerchantId() : null, this.$state, this.$otp);
                    U080F u080f = new U080F("v1", PaytmDbTables$EventLogColumns.COLUMN_TIME, null, SDKConstants.SSO, VVpVRy.zDWsfFRp(ActiveSubscriptionViewModel.this.mContext), 4, null);
                    ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, Q5YIo.aXYSYCVY(), null, new MY3jR(sFMiYa, u080f, null), 2, null);
                    this.L$0 = qLaNltKD;
                    this.L$1 = sFMiYa;
                    this.L$2 = u080f;
                    this.L$3 = zTkvew3AXYSYCVY;
                    this.label = 1;
                    objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                    if (objRjljd6i == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objRjljd6i = obj;
                }
                ActiveSubscriptionViewModel.this.fxjjp3L((VI3TfJlk) objRjljd6i);
            } catch (Exception e10) {
                com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e10);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        private QLaNltKD p$;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ p617u6.RFQ3AA8 $body;
            final /* synthetic */ p617u6.LNd998w $head;
            Object L$0;
            int label;
            private QLaNltKD p$;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(p617u6.RFQ3AA8 rfq3aa8, p617u6.LNd998w lNd998w, Continuation continuation) {
                super(2, continuation);
                this.$body = rfq3aa8;
                this.$head = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                MY3jR mY3jR = LNd998w.this.new MY3jR(this.$body, this.$head, completion);
                mY3jR.p$ = (QLaNltKD) obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((MY3jR) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                QLaNltKD qLaNltKD = this.p$;
                com.paytm.paymentsettings.common.data.MY3jR mY3jR = ActiveSubscriptionViewModel.this.repository;
                String str = ActiveSubscriptionViewModel.this.screenName;
                p617u6.RFQ3AA8 rfq3aa8 = this.$body;
                p617u6.LNd998w lNd998w = this.$head;
                this.L$0 = qLaNltKD;
                this.label = 1;
                Object objELbhX59K = mY3jR.eLbhX59K(str, rfq3aa8, lNd998w, this);
                return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
            }
        }

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            LNd998w lNd998w = ActiveSubscriptionViewModel.this.new LNd998w(completion);
            lNd998w.p$ = (QLaNltKD) obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LNd998w) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = this.p$;
                    p617u6.RFQ3AA8 rfq3aa8 = new p617u6.RFQ3AA8("", "", false, 4, null);
                    p617u6.LNd998w lNd998w = new p617u6.LNd998w(p497q7.Lx1jI.bzHsCEa(), "", SDKConstants.SSO, null, "", VVpVRy.zDWsfFRp(ActiveSubscriptionViewModel.this.mContext), 8, null);
                    ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, Q5YIo.aXYSYCVY(), null, new MY3jR(rfq3aa8, lNd998w, null), 2, null);
                    this.L$0 = qLaNltKD;
                    this.L$1 = rfq3aa8;
                    this.L$2 = lNd998w;
                    this.L$3 = zTkvew3AXYSYCVY;
                    this.label = 1;
                    obj = zTkvew3AXYSYCVY.rjljd6i(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ActiveSubscriptionViewModel.this.fxjjp3L((N1vNRFSd) obj);
            } catch (Exception e10) {
                com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e10);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        TRUE_POSITIVE,
        NEGATIVE,
        FALSE_POSITIVE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $actionType;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        private QLaNltKD p$;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $body;
            final /* synthetic */ Jg4Z0Io9 $head;
            Object L$0;
            int label;
            private QLaNltKD p$;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(JmXmcSi jmXmcSi, Jg4Z0Io9 jg4Z0Io9, Continuation continuation) {
                super(2, continuation);
                this.$body = jmXmcSi;
                this.$head = jg4Z0Io9;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
                Intrinsics.checkParameterIsNotNull(completion, "completion");
                MY3jR mY3jR = RFQ3AA8.this.new MY3jR(this.$body, this.$head, completion);
                mY3jR.p$ = (QLaNltKD) obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((MY3jR) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                QLaNltKD qLaNltKD = this.p$;
                com.paytm.paymentsettings.common.data.MY3jR mY3jR = ActiveSubscriptionViewModel.this.repository;
                String str = ActiveSubscriptionViewModel.this.screenName;
                JmXmcSi jmXmcSi = this.$body;
                Jg4Z0Io9 jg4Z0Io9 = this.$head;
                this.L$0 = qLaNltKD;
                this.label = 1;
                Object objAXYSYCVY = mY3jR.aXYSYCVY(str, jmXmcSi, jg4Z0Io9, this);
                return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation continuation) {
            super(2, continuation);
            this.$actionType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            RFQ3AA8 rfq3aa8 = ActiveSubscriptionViewModel.this.new RFQ3AA8(this.$actionType, completion);
            rfq3aa8.p$ = (QLaNltKD) obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((RFQ3AA8) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objRjljd6i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = this.p$;
                    Context context = ActiveSubscriptionViewModel.this.mContext;
                    p617u6.MY3jR mY3jR = (p617u6.MY3jR) ActiveSubscriptionViewModel.this.getMCurrentSelectedItem().getValue();
                    String strNyeBEo = p497q7.Lx1jI.nyeBEo(context, mY3jR != null ? mY3jR.getSubscriptionEndDate() : null, ActiveSubscriptionViewModel.this.mContext.getString(p526r6.N1vNRFSd.date_output_format_details), ActiveSubscriptionViewModel.this.mContext.getString(p526r6.N1vNRFSd.expiry_date_format));
                    p617u6.MY3jR mY3jR2 = (p617u6.MY3jR) ActiveSubscriptionViewModel.this.getMCurrentSelectedItem().getValue();
                    String merchantId = mY3jR2 != null ? mY3jR2.getMerchantId() : null;
                    p617u6.MY3jR mY3jR3 = (p617u6.MY3jR) ActiveSubscriptionViewModel.this.getMCurrentSelectedItem().getValue();
                    JmXmcSi jmXmcSi = new JmXmcSi(strNyeBEo, this.$actionType, mY3jR3 != null ? mY3jR3.getSubscriptionId() : null, merchantId);
                    Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(p497q7.Lx1jI.bzHsCEa(), "", SDKConstants.SSO, "v1", PaytmDbTables$EventLogColumns.COLUMN_TIME, VVpVRy.zDWsfFRp(ActiveSubscriptionViewModel.this.mContext));
                    ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, Q5YIo.aXYSYCVY(), null, new MY3jR(jmXmcSi, jg4Z0Io9, null), 2, null);
                    this.L$0 = qLaNltKD;
                    this.L$1 = strNyeBEo;
                    this.L$2 = jmXmcSi;
                    this.L$3 = jg4Z0Io9;
                    this.L$4 = zTkvew3AXYSYCVY;
                    this.label = 1;
                    objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                    if (objRjljd6i == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objRjljd6i = obj;
                }
                ActiveSubscriptionViewModel.this.fxjjp3L((XR9Xco) objRjljd6i);
            } catch (Exception e10) {
                com.paytm.paymentsettings.common.utils.AAnYcst.eszJ2B0a(e10);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveSubscriptionViewModel(com.paytm.paymentsettings.common.data.MY3jR repository, Application application, String str) {
        super(application);
        Intrinsics.checkParameterIsNotNull(repository, "repository");
        Intrinsics.checkParameterIsNotNull(application, "application");
        this.repository = repository;
        this.screenName = str;
        this.mContext = application;
        this._mActiveSubscriptionDetailList = new AfGFIA();
        this._mNetworkCustomError = new AfGFIA();
        this._mDataLoaded = new AfGFIA();
        this._mNoDataFound = new AfGFIA();
        this._mShowAlert = new AfGFIA();
        this._mInvalidOtp = new AfGFIA();
        this.otpSentText = "";
        this._mShowStatusToast = new AfGFIA();
        this.mCurrentSelectedItem = new AfGFIA();
        this._mShowOtpScreen = new AfGFIA();
        this._mShowSessionTimeout = new AfGFIA();
        IMpOqqn iMpOqqnAXYSYCVY = HUx1xD.aXYSYCVY(null, 1, null);
        this.job = iMpOqqnAXYSYCVY;
        this.coroutineContext = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K().plus(iMpOqqnAXYSYCVY));
    }

    public final ZKBAd bbHLTg0() {
        return this._mShowAlert;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
    public final void fxjjp3L(IJRPaytmDataModel successResponse) {
        O5Z56VT6 resultInfo;
        String state;
        RkdvoZ resultInfo2;
        Bv3FS resultInfo3;
        AfGFIA afGFIA = this._mDataLoaded;
        Boolean bool = Boolean.TRUE;
        afGFIA.postValue(bool);
        String code = null;
        code = null;
        String code2 = null;
        code = null;
        if (successResponse instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) successResponse;
            XbU7b body = n1vNRFSd.getBody();
            String code3 = (body == null || (resultInfo3 = body.getResultInfo()) == null) ? null : resultInfo3.getCode();
            if (code3 != null) {
                switch (code3.hashCode()) {
                    case 49586:
                        if (code3.equals("200")) {
                            this._mNoDataFound.postValue(bool);
                            return;
                        }
                        break;
                    case 51508:
                        if (code3.equals("400")) {
                            this._mShowSessionTimeout.postValue(bool);
                            return;
                        }
                        break;
                    case 52469:
                        if (code3.equals(p497q7.SFMiYa.SERVER_ERROR_500)) {
                            this._mShowAlert.postValue(bool);
                            return;
                        }
                        break;
                    case 1567011:
                        if (code3.equals("3006")) {
                            AfGFIA afGFIA2 = this._mActiveSubscriptionDetailList;
                            XbU7b body2 = n1vNRFSd.getBody();
                            afGFIA2.postValue(body2 != null ? body2.getSubscriptionDetails() : null);
                        }
                        break;
                }
            }
            this._mNetworkCustomError.postValue(new NetworkCustomError());
            return;
        }
        if (!(successResponse instanceof XR9Xco)) {
            if (successResponse instanceof VI3TfJlk) {
                VI3TfJlk vI3TfJlk = (VI3TfJlk) successResponse;
                Gyx10a body3 = vI3TfJlk.getBody();
                if (body3 != null && (resultInfo = body3.getResultInfo()) != null) {
                    code = resultInfo.getCode();
                }
                if (code == null) {
                    return;
                }
                switch (code.hashCode()) {
                    case 51508:
                        if (!code.equals("400")) {
                        }
                        this._mShowSessionTimeout.postValue(bool);
                        break;
                    case 51509:
                        if (!code.equals("401")) {
                        }
                        this._mShowSessionTimeout.postValue(bool);
                        break;
                    case 56415:
                        if (!code.equals("939")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567009:
                        if (!code.equals("3004")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567010:
                        if (!code.equals("3005")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567036:
                        if (!code.equals("3010")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567043:
                        if (!code.equals("3017")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567104:
                        if (code.equals("3036")) {
                            this._mShowStatusToast.postValue(MY3jR.TRUE_POSITIVE);
                        }
                        break;
                    case 1567131:
                        if (!code.equals("3042")) {
                        }
                        vI3TfJlk.getBody().getResultInfo().getStatus();
                        vI3TfJlk.getBody().getResultInfo().getMessage();
                        this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                        break;
                    case 1567132:
                        if (code.equals("3043")) {
                            this._mInvalidOtp.postValue(bool);
                        }
                        break;
                }
            }
            return;
        }
        XR9Xco xR9Xco = (XR9Xco) successResponse;
        H8UuVVi body4 = xR9Xco.getBody();
        if (body4 != null && (resultInfo2 = body4.getResultInfo()) != null) {
            code2 = resultInfo2.getCode();
        }
        if (code2 == null) {
            return;
        }
        switch (code2.hashCode()) {
            case 51508:
                if (!code2.equals("400")) {
                }
                this._mShowSessionTimeout.postValue(bool);
                break;
            case 51509:
                if (!code2.equals("401")) {
                }
                this._mShowSessionTimeout.postValue(bool);
                break;
            case 56415:
                if (!code2.equals("939")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567009:
                if (!code2.equals("3004")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567010:
                if (!code2.equals("3005")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567011:
                if (code2.equals("3006")) {
                    this._mShowStatusToast.postValue(MY3jR.TRUE_POSITIVE);
                }
                break;
            case 1567036:
                if (!code2.equals("3010")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567043:
                if (!code2.equals("3017")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567103:
                if (code2.equals("3035") && (state = xR9Xco.getBody().getState()) != null && state.length() != 0) {
                    this.otpSentText = xR9Xco.getBody().getResultInfo().getMessage();
                    this._mShowOtpScreen.postValue(xR9Xco.getBody().getState());
                    break;
                }
                break;
            case 1567107:
                if (!code2.equals("3039")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567129:
                if (!code2.equals("3040")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567130:
                if (!code2.equals("3041")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
            case 1567133:
                if (!code2.equals("3044")) {
                }
                xR9Xco.getBody().getResultInfo().getStatus();
                xR9Xco.getBody().getResultInfo().getMessage();
                this._mShowStatusToast.postValue(MY3jR.FALSE_POSITIVE);
                break;
        }
    }

    public final ZKBAd hk3cm() {
        return this._mInvalidOtp;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final AfGFIA getMCurrentSelectedItem() {
        return this.mCurrentSelectedItem;
    }

    public final ZKBAd kHUok5hr() {
        return this._mShowStatusToast;
    }

    public final ZKBAd mO2eijT() {
        return this._mShowSessionTimeout;
    }

    public final void n40GqHTQ(String actionType) {
        this._mDataLoaded.postValue(Boolean.FALSE);
        Lx1jI.zDWsfFRp(this.coroutineContext, null, null, new RFQ3AA8(actionType, null), 3, null);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        try {
            IDClkQ0.MY3jR.eszJ2B0a(this.job, null, 1, null);
        } catch (Exception e10) {
            e10.getMessage();
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public final ZKBAd p5ixf7A() {
        return this._mNetworkCustomError;
    }

    public final void pRC4y(String state, String otp) {
        this._mDataLoaded.postValue(Boolean.FALSE);
        Lx1jI.zDWsfFRp(this.coroutineContext, null, null, new AAnYcst(state, otp, null), 3, null);
    }

    public final ZKBAd pYrsb() {
        return this._mNoDataFound;
    }

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final boolean getMResendOtpRequested() {
        return this.mResendOtpRequested;
    }

    public final void ueK9oLv() {
        this._mDataLoaded.postValue(Boolean.FALSE);
        Lx1jI.zDWsfFRp(this.coroutineContext, null, null, new LNd998w(null), 3, null);
    }

    public final ZKBAd vY04b() {
        return this._mActiveSubscriptionDetailList;
    }

    public final ZKBAd vZ7b2() {
        return this._mDataLoaded;
    }

    public final void xaBTL6e(boolean z10) {
        this.mResendOtpRequested = z10;
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final String getOtpSentText() {
        return this.otpSentText;
    }

    public final ZKBAd znIff() {
        return this._mShowOtpScreen;
    }
}
