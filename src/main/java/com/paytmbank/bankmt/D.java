package com.paytmbank.bankmt;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.common.model.WalletLimitsResponseModelAddMoneyV2;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class D extends AndroidViewModel {
    public static final AAnYcst rNBr2J6 = new AAnYcst(null);
    public androidx.lifecycle.AfGFIA aunfN;
    public String bBHqyf;
    public final androidx.lifecycle.ZKBAd c7YX1WU9;
    public String cOkM2;
    public boolean ca3iT;
    public boolean dNE3s;
    public IGWlX egwiL;
    public androidx.lifecycle.ZKBAd fdmP9GD;
    public final double gmzPK;
    public boolean gzG2nSGx;
    public OTtpwH hPPIn;
    public boolean i2VlO;
    public androidx.lifecycle.AfGFIA jac3rpKK;
    public final NavigableMap kEFka3;
    public long lw3QOa;
    public androidx.lifecycle.AfGFIA lxTJQA;
    public Q nhkrxQ;
    public final androidx.lifecycle.FsJiNjAN njNibPNp;
    public boolean pz7TsV;
    public final androidx.lifecycle.AfGFIA qLTwSRg;
    public String sRtu3PUY;
    public final androidx.lifecycle.AfGFIA tEbMphw;
    public final androidx.lifecycle.AfGFIA tsE7SX;
    public int unpHX;
    public O1 vo5p9AUA;
    public boolean vskcqLTQ;
    public final androidx.lifecycle.AfGFIA vzUOf;
    public androidx.lifecycle.AfGFIA xINpNt2d;
    public String xnFvJEz;
    public Integer ytgMq;
    public IGmZk zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f978a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f980c;

        public GU39Hcg(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f978a = obj;
            this.f980c |= Integer.MIN_VALUE;
            Object objVY04b = D.this.vY04b(null, this);
            return objVY04b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objVY04b : Result.m428boximpl(objVY04b);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements WalletMTCallBack {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public LNd998w(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            Throwable th2 = pBNetworkCustomError;
            if (pBNetworkCustomError == null) {
                th2 = new Throwable();
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2");
            sFMiYa.resumeWith(Result.m429constructorimpl((AMCashWalletV2) pBNetworkDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        WALLET,
        UPI,
        IMPS,
        NEFT,
        UPI_LITE;


        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f987g = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f988a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f990c;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f991a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f992b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ D f993c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f994d;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f995a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ D f996b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f997c;

                /* JADX INFO: renamed from: com.paytmbank.bankmt.D$N1vNRFSd$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1248MY3jR extends SuspendLambda implements Function1 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f998a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ D f999b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ String f1000c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1248MY3jR(D d10, String str, Continuation continuation) {
                        super(1, continuation);
                        this.f999b = d10;
                        this.f1000c = str;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(Continuation continuation) {
                        return ((C1248MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C1248MY3jR(this.f999b, this.f1000c, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.f998a;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        ResultKt.throwOnFailure(obj);
                        D d10 = this.f999b;
                        String str = this.f1000c;
                        this.f998a = 1;
                        Object objN40GqHTQ = d10.n40GqHTQ(str, this);
                        return objN40GqHTQ == coroutine_suspended ? coroutine_suspended : objN40GqHTQ;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(D d10, String str, Continuation continuation) {
                    super(2, continuation);
                    this.f996b = d10;
                    this.f997c = str;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AAnYcst(this.f996b, this.f997c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM429constructorimpl;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.f995a;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            D d10 = this.f996b;
                            C1248MY3jR c1248MY3jR = new C1248MY3jR(d10, this.f997c, null);
                            this.f995a = 1;
                            objM429constructorimpl = d10.vY04b(c1248MY3jR, this);
                            if (objM429constructorimpl == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            objM429constructorimpl = ((Result) obj).getValue();
                        }
                    } catch (Exception e10) {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(e10));
                    }
                    return Result.m428boximpl(objM429constructorimpl);
                }
            }

            /* JADX INFO: renamed from: com.paytmbank.bankmt.D$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1249MY3jR extends SuspendLambda implements Function2 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f1001a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ D f1002b;

                /* JADX INFO: renamed from: com.paytmbank.bankmt.D$N1vNRFSd$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1250MY3jR extends SuspendLambda implements Function1 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public int f1003a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ D f1004b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1250MY3jR(D d10, Continuation continuation) {
                        super(1, continuation);
                        this.f1004b = d10;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(Continuation continuation) {
                        return ((C1250MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Continuation continuation) {
                        return new C1250MY3jR(this.f1004b, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.f1003a;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        ResultKt.throwOnFailure(obj);
                        D d10 = this.f1004b;
                        this.f1003a = 1;
                        Object objUeK9oLv = d10.ueK9oLv(this);
                        return objUeK9oLv == coroutine_suspended ? coroutine_suspended : objUeK9oLv;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1249MY3jR(D d10, Continuation continuation) {
                    super(2, continuation);
                    this.f1002b = d10;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
                    return ((C1249MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C1249MY3jR(this.f1002b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM429constructorimpl;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.f1001a;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            D d10 = this.f1002b;
                            C1250MY3jR c1250MY3jR = new C1250MY3jR(d10, null);
                            this.f1001a = 1;
                            objM429constructorimpl = d10.vY04b(c1250MY3jR, this);
                            if (objM429constructorimpl == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            objM429constructorimpl = ((Result) obj).getValue();
                        }
                    } catch (Exception e10) {
                        Result.Companion companion = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(e10));
                    }
                    return Result.m428boximpl(objM429constructorimpl);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(D d10, String str, Continuation continuation) {
                super(2, continuation);
                this.f993c = d10;
                this.f994d = str;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                MY3jR mY3jR = new MY3jR(this.f993c, this.f994d, continuation);
                mY3jR.f992b = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0174  */
            /* JADX WARN: Code duplicated, block: B:102:0x017a  */
            /* JADX WARN: Code duplicated, block: B:103:0x017c  */
            /* JADX WARN: Code duplicated, block: B:106:0x0181  */
            /* JADX WARN: Code duplicated, block: B:109:0x018e  */
            /* JADX WARN: Code duplicated, block: B:111:0x0191  */
            /* JADX WARN: Code duplicated, block: B:114:0x0198  */
            /* JADX WARN: Code duplicated, block: B:117:0x019d  */
            /* JADX WARN: Code duplicated, block: B:123:0x01ad  */
            /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
            /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
            /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:63:0x011d  */
            /* JADX WARN: Code duplicated, block: B:64:0x011f  */
            /* JADX WARN: Code duplicated, block: B:67:0x0124  */
            /* JADX WARN: Code duplicated, block: B:68:0x0129  */
            /* JADX WARN: Code duplicated, block: B:70:0x012c  */
            /* JADX WARN: Code duplicated, block: B:72:0x0132  */
            /* JADX WARN: Code duplicated, block: B:73:0x0134  */
            /* JADX WARN: Code duplicated, block: B:79:0x0146  */
            /* JADX WARN: Code duplicated, block: B:81:0x0149  */
            /* JADX WARN: Code duplicated, block: B:83:0x014f  */
            /* JADX WARN: Code duplicated, block: B:91:0x015f  */
            /* JADX WARN: Code duplicated, block: B:93:0x0165  */
            /* JADX WARN: Code duplicated, block: B:94:0x0167  */
            /* JADX WARN: Code duplicated, block: B:97:0x016c  */
            /* JADX WARN: Code duplicated, block: B:98:0x0171  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY;
                Object obj2;
                Object value;
                Throwable thM432exceptionOrNullimpl;
                PBNetworkCustomError pBNetworkCustomError;
                Throwable thM432exceptionOrNullimpl2;
                PBNetworkCustomError pBNetworkCustomError2;
                PBNetworkResponse pBNetworkResponse;
                PBNetworkResponse pBNetworkResponse2;
                Object obj3;
                PBNetworkDataModel pBNetworkDataModel;
                PBNetworkResponse networkResponse;
                String str;
                String str2;
                Object obj4;
                PBNetworkDataModel pBNetworkDataModel2;
                Integer numBoxInt;
                PBNetworkDataModel pBNetworkDataModel3;
                Object obj5;
                PBNetworkDataModel pBNetworkDataModel4;
                PBNetworkResponse networkResponse2;
                Object obj6;
                PBNetworkDataModel pBNetworkDataModel5;
                Integer numBoxInt2;
                PBNetworkDataModel pBNetworkDataModel6;
                PBNetworkResponse networkResponse3;
                PBNetworkResponse networkResponse4;
                PBNetworkResponse networkResponse5;
                PBNetworkResponse networkResponse6;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f991a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.f992b;
                    kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY2 = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AAnYcst(this.f993c, this.f994d, null), 3, null);
                    zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new C1249MY3jR(this.f993c, null), 3, null);
                    this.f992b = zTkvew3AXYSYCVY;
                    this.f991a = 1;
                    obj = zTkvew3AXYSYCVY2.rjljd6i(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    zTkvew3AXYSYCVY = (kotlinx.coroutines.ZTkvew3) this.f992b;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f992b;
                    ResultKt.throwOnFailure(obj);
                }
                value = ((Result) obj).getValue();
                if (Result.m435isFailureimpl(value) && !Result.m435isFailureimpl(obj2)) {
                    if (Result.m435isFailureimpl(obj2)) {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof BankMtGetUserDetailResponse)) {
                        obj2 = null;
                    }
                    BankMtGetUserDetailResponse bankMtGetUserDetailResponse = (BankMtGetUserDetailResponse) obj2;
                    if (Result.m435isFailureimpl(value)) {
                        value = null;
                    }
                    if (!(value instanceof AMCashWalletV2)) {
                        value = null;
                    }
                    this.f993c.tsE7SX.postValue(Wg91SLQ.MY3jR.eszJ2B0a(Wg91SLQ.dUI84, new XaeRKn(bankMtGetUserDetailResponse, (AMCashWalletV2) value), false, 2, null));
                    return Unit.INSTANCE;
                }
                thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj2);
                if (thM432exceptionOrNullimpl instanceof PBNetworkCustomError) {
                    pBNetworkCustomError = (PBNetworkCustomError) thM432exceptionOrNullimpl;
                } else {
                    pBNetworkCustomError = null;
                }
                thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(value);
                if (thM432exceptionOrNullimpl2 instanceof PBNetworkCustomError) {
                    pBNetworkCustomError2 = (PBNetworkCustomError) thM432exceptionOrNullimpl2;
                } else {
                    pBNetworkCustomError2 = null;
                }
                if (pBNetworkCustomError2 != null) {
                    pBNetworkResponse = pBNetworkCustomError2.networkResponse;
                } else {
                    pBNetworkResponse = null;
                }
                if (pBNetworkResponse == null && pBNetworkCustomError2.getStatusCode() != -1) {
                    this.f993c.tsE7SX.postValue(Wg91SLQ.dUI84.ivfTYNl(pBNetworkCustomError2.getAlertMessage(), pBNetworkCustomError2.getAlertTitle()));
                    return Unit.INSTANCE;
                }
                if (pBNetworkCustomError != null) {
                    pBNetworkResponse2 = pBNetworkCustomError.networkResponse;
                } else {
                    pBNetworkResponse2 = null;
                }
                if (pBNetworkResponse2 == null && pBNetworkCustomError.getStatusCode() != -1) {
                    this.f993c.tsE7SX.postValue(Wg91SLQ.dUI84.ivfTYNl(pBNetworkCustomError.getAlertMessage(), pBNetworkCustomError.getAlertTitle()));
                    return Unit.INSTANCE;
                }
                if (Result.m435isFailureimpl(obj2)) {
                    obj3 = null;
                } else {
                    obj3 = obj2;
                }
                pBNetworkDataModel = (PBNetworkDataModel) obj3;
                if (pBNetworkDataModel != null) {
                    networkResponse = pBNetworkDataModel.getNetworkResponse();
                } else {
                    networkResponse = null;
                }
                if (networkResponse == null) {
                    str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                    str2 = "Network/Connection error";
                } else {
                    if (Result.m435isFailureimpl(obj2)) {
                        obj4 = null;
                    } else {
                        obj4 = obj2;
                    }
                    pBNetworkDataModel2 = (PBNetworkDataModel) obj4;
                    if (pBNetworkDataModel2 != null || (networkResponse6 = pBNetworkDataModel2.getNetworkResponse()) == null) {
                        numBoxInt = null;
                    } else {
                        numBoxInt = Boxing.boxInt(networkResponse6.statusCode);
                    }
                    if (numBoxInt == null) {
                        str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                        str2 = "Network/Connection error";
                    } else {
                        if (Result.m435isFailureimpl(obj2)) {
                            obj2 = null;
                        }
                        pBNetworkDataModel3 = (PBNetworkDataModel) obj2;
                        if (pBNetworkDataModel3 == null && (networkResponse5 = pBNetworkDataModel3.getNetworkResponse()) != null && networkResponse5.statusCode == -1) {
                            str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                            str2 = "Network/Connection error";
                        } else {
                            if (Result.m435isFailureimpl(value)) {
                                obj5 = null;
                            } else {
                                obj5 = value;
                            }
                            pBNetworkDataModel4 = (PBNetworkDataModel) obj5;
                            if (pBNetworkDataModel4 != null) {
                                networkResponse2 = pBNetworkDataModel4.getNetworkResponse();
                            } else {
                                networkResponse2 = null;
                            }
                            if (networkResponse2 == null) {
                                str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                str2 = "Network/Connection error";
                            } else {
                                if (Result.m435isFailureimpl(value)) {
                                    obj6 = null;
                                } else {
                                    obj6 = value;
                                }
                                pBNetworkDataModel5 = (PBNetworkDataModel) obj6;
                                if (pBNetworkDataModel5 != null || (networkResponse4 = pBNetworkDataModel5.getNetworkResponse()) == null) {
                                    numBoxInt2 = null;
                                } else {
                                    numBoxInt2 = Boxing.boxInt(networkResponse4.statusCode);
                                }
                                if (numBoxInt2 == null) {
                                    str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                    str2 = "Network/Connection error";
                                } else {
                                    pBNetworkDataModel6 = (PBNetworkDataModel) (Result.m435isFailureimpl(value) ? null : value);
                                    if (pBNetworkDataModel6 == null && (networkResponse3 = pBNetworkDataModel6.getNetworkResponse()) != null && networkResponse3.statusCode == -1) {
                                        str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                        str2 = "Network/Connection error";
                                    } else {
                                        str = "";
                                        str2 = "Payment is not allowed";
                                    }
                                }
                            }
                        }
                    }
                }
                this.f993c.tsE7SX.postValue(Wg91SLQ.dUI84.ivfTYNl(str, str2));
                return Unit.INSTANCE;
                Object value2 = ((Result) obj).getValue();
                this.f992b = value2;
                this.f991a = 2;
                Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    obj2 = value2;
                    obj = objRjljd6i;
                    value = ((Result) obj).getValue();
                    if (Result.m435isFailureimpl(value)) {
                    }
                    thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj2);
                    if (thM432exceptionOrNullimpl instanceof PBNetworkCustomError) {
                        pBNetworkCustomError = (PBNetworkCustomError) thM432exceptionOrNullimpl;
                    } else {
                        pBNetworkCustomError = null;
                    }
                    thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(value);
                    if (thM432exceptionOrNullimpl2 instanceof PBNetworkCustomError) {
                        pBNetworkCustomError2 = (PBNetworkCustomError) thM432exceptionOrNullimpl2;
                    } else {
                        pBNetworkCustomError2 = null;
                    }
                    if (pBNetworkCustomError2 != null) {
                        pBNetworkResponse = pBNetworkCustomError2.networkResponse;
                    } else {
                        pBNetworkResponse = null;
                    }
                    if (pBNetworkResponse == null) {
                    }
                    if (pBNetworkCustomError != null) {
                        pBNetworkResponse2 = pBNetworkCustomError.networkResponse;
                    } else {
                        pBNetworkResponse2 = null;
                    }
                    if (pBNetworkResponse2 == null) {
                    }
                    if (Result.m435isFailureimpl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    pBNetworkDataModel = (PBNetworkDataModel) obj3;
                    if (pBNetworkDataModel != null) {
                        networkResponse = pBNetworkDataModel.getNetworkResponse();
                    } else {
                        networkResponse = null;
                    }
                    if (networkResponse == null) {
                        str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                        str2 = "Network/Connection error";
                    } else {
                        if (Result.m435isFailureimpl(obj2)) {
                            obj4 = null;
                        } else {
                            obj4 = obj2;
                        }
                        pBNetworkDataModel2 = (PBNetworkDataModel) obj4;
                        if (pBNetworkDataModel2 != null) {
                            numBoxInt = null;
                        } else {
                            numBoxInt = null;
                        }
                        if (numBoxInt == null) {
                            str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                            str2 = "Network/Connection error";
                        } else {
                            if (Result.m435isFailureimpl(obj2)) {
                                obj2 = null;
                            }
                            pBNetworkDataModel3 = (PBNetworkDataModel) obj2;
                            if (pBNetworkDataModel3 == null) {
                                if (Result.m435isFailureimpl(value)) {
                                    obj5 = null;
                                } else {
                                    obj5 = value;
                                }
                                pBNetworkDataModel4 = (PBNetworkDataModel) obj5;
                                if (pBNetworkDataModel4 != null) {
                                    networkResponse2 = pBNetworkDataModel4.getNetworkResponse();
                                } else {
                                    networkResponse2 = null;
                                }
                                if (networkResponse2 == null) {
                                    str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                    str2 = "Network/Connection error";
                                } else {
                                    if (Result.m435isFailureimpl(value)) {
                                        obj6 = null;
                                    } else {
                                        obj6 = value;
                                    }
                                    pBNetworkDataModel5 = (PBNetworkDataModel) obj6;
                                    if (pBNetworkDataModel5 != null) {
                                        numBoxInt2 = null;
                                    } else {
                                        numBoxInt2 = null;
                                    }
                                    if (numBoxInt2 == null) {
                                        str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                        str2 = "Network/Connection error";
                                    } else {
                                        pBNetworkDataModel6 = (PBNetworkDataModel) (Result.m435isFailureimpl(value) ? null : value);
                                        if (pBNetworkDataModel6 == null) {
                                        }
                                        str = "";
                                        str2 = "Payment is not allowed";
                                    }
                                }
                            } else {
                                if (Result.m435isFailureimpl(value)) {
                                    obj5 = null;
                                } else {
                                    obj5 = value;
                                }
                                pBNetworkDataModel4 = (PBNetworkDataModel) obj5;
                                if (pBNetworkDataModel4 != null) {
                                    networkResponse2 = pBNetworkDataModel4.getNetworkResponse();
                                } else {
                                    networkResponse2 = null;
                                }
                                if (networkResponse2 == null) {
                                    str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                    str2 = "Network/Connection error";
                                } else {
                                    if (Result.m435isFailureimpl(value)) {
                                        obj6 = null;
                                    } else {
                                        obj6 = value;
                                    }
                                    pBNetworkDataModel5 = (PBNetworkDataModel) obj6;
                                    if (pBNetworkDataModel5 != null) {
                                        numBoxInt2 = null;
                                    } else {
                                        numBoxInt2 = null;
                                    }
                                    if (numBoxInt2 == null) {
                                        str = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                                        str2 = "Network/Connection error";
                                    } else {
                                        pBNetworkDataModel6 = (PBNetworkDataModel) (Result.m435isFailureimpl(value) ? null : value);
                                        if (pBNetworkDataModel6 == null) {
                                        }
                                        str = "";
                                        str2 = "Payment is not allowed";
                                    }
                                }
                            }
                        }
                    }
                    this.f993c.tsE7SX.postValue(Wg91SLQ.dUI84.ivfTYNl(str, str2));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation continuation) {
            super(2, continuation);
            this.f990c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return D.this.new N1vNRFSd(this.f990c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f988a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(D.this, this.f990c, null);
                this.f988a = 1;
                if (kotlinx.coroutines.S104V.eLbhX59K(mY3jR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Uax1Qkb {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public RFQ3AA8(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // com.paytmbank.bankmt.Uax1Qkb
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            Throwable th2 = pBNetworkCustomError;
            if (pBNetworkCustomError == null) {
                th2 = new Throwable();
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
        }

        @Override // com.paytmbank.bankmt.Uax1Qkb
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(pBNetworkDataModel instanceof BankMtGetUserDetailResponse ? (BankMtGetUserDetailResponse) pBNetworkDataModel : null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements WalletMTCallBack {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public W7Cnq5(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            Throwable th2 = pBNetworkCustomError;
            if (pBNetworkCustomError == null) {
                th2 = new Throwable();
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(pBNetworkDataModel instanceof WalletLimitsResponseModelAddMoneyV2 ? (WalletLimitsResponseModelAddMoneyV2) pBNetworkDataModel : null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f1006b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f1008d;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1009a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ D f1010b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f1011c;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.D$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1251MY3jR extends SuspendLambda implements Function1 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f1012a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ D f1013b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f1014c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1251MY3jR(D d10, String str, Continuation continuation) {
                    super(1, continuation);
                    this.f1013b = d10;
                    this.f1014c = str;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Continuation continuation) {
                    return ((C1251MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C1251MY3jR(this.f1013b, this.f1014c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.f1012a;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    D d10 = this.f1013b;
                    String str = this.f1014c;
                    this.f1012a = 1;
                    Object objZY0gbzI = d10.zY0gbzI(str, this);
                    return objZY0gbzI == coroutine_suspended ? coroutine_suspended : objZY0gbzI;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(D d10, String str, Continuation continuation) {
                super(2, continuation);
                this.f1010b = d10;
                this.f1011c = str;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1010b, this.f1011c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1009a;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        D d10 = this.f1010b;
                        C1251MY3jR c1251MY3jR = new C1251MY3jR(d10, this.f1011c, null);
                        this.f1009a = 1;
                        objM429constructorimpl = d10.vY04b(c1251MY3jR, this);
                        if (objM429constructorimpl == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objM429constructorimpl = ((Result) obj).getValue();
                    }
                } catch (Exception e10) {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(e10));
                }
                return Result.m428boximpl(objM429constructorimpl);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation continuation) {
            super(2, continuation);
            this.f1008d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            XbU7b xbU7b = D.this.new XbU7b(this.f1008d, continuation);
            xbU7b.f1006b = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String statusMessage;
            PBNetworkResponse networkResponse;
            PBNetworkResponse networkResponse2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1005a;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.ZTkvew3 zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY((kotlinx.coroutines.QLaNltKD) this.f1006b, null, null, new MY3jR(D.this, this.f1008d, null), 3, null);
                    this.f1005a = 1;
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
                Object value = ((Result) obj).getValue();
                String str = "Something went wrong";
                String str2 = "";
                if (!Result.m435isFailureimpl(value)) {
                    if (Result.m435isFailureimpl(value)) {
                        value = null;
                    }
                    if (!(value instanceof WalletLimitsResponseModelAddMoneyV2)) {
                        value = null;
                    }
                    WalletLimitsResponseModelAddMoneyV2 walletLimitsResponseModelAddMoneyV2 = (WalletLimitsResponseModelAddMoneyV2) value;
                    if ((walletLimitsResponseModelAddMoneyV2 != null ? walletLimitsResponseModelAddMoneyV2.getResponse() : null) != null) {
                        D.this.vzUOf.postValue(Wg91SLQ.MY3jR.eszJ2B0a(Wg91SLQ.dUI84, walletLimitsResponseModelAddMoneyV2, false, 2, null));
                        return Unit.INSTANCE;
                    }
                    androidx.lifecycle.AfGFIA afGFIA = D.this.vzUOf;
                    Wg91SLQ.MY3jR mY3jR = Wg91SLQ.dUI84;
                    CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
                    String statusCode = walletLimitsResponseModelAddMoneyV2 != null ? walletLimitsResponseModelAddMoneyV2.getStatusCode() : null;
                    CuakH3s9.MY3jR mY3jR2 = CuakH3s9.MY3jR.WALLET_LIMIT;
                    if (walletLimitsResponseModelAddMoneyV2 != null && (statusMessage = walletLimitsResponseModelAddMoneyV2.getStatusMessage()) != null) {
                        str2 = statusMessage;
                    }
                    afGFIA.postValue(mY3jR.ivfTYNl(cuakH3s9.zDWsfFRp(statusCode, mY3jR2, str2), "Something went wrong"));
                    return Unit.INSTANCE;
                }
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(value);
                PBNetworkCustomError pBNetworkCustomError = thM432exceptionOrNullimpl instanceof PBNetworkCustomError ? (PBNetworkCustomError) thM432exceptionOrNullimpl : null;
                if ((pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null) != null && pBNetworkCustomError.getStatusCode() != -1) {
                    D.this.vzUOf.postValue(Wg91SLQ.dUI84.ivfTYNl(pBNetworkCustomError.getAlertMessage(), pBNetworkCustomError.getAlertTitle()));
                    return Unit.INSTANCE;
                }
                PBNetworkDataModel pBNetworkDataModel = (PBNetworkDataModel) (Result.m435isFailureimpl(value) ? null : value);
                if ((pBNetworkDataModel != null ? pBNetworkDataModel.getNetworkResponse() : null) == null) {
                    str2 = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                    str = "Network/Connection error";
                } else {
                    PBNetworkDataModel pBNetworkDataModel2 = (PBNetworkDataModel) (Result.m435isFailureimpl(value) ? null : value);
                    if (((pBNetworkDataModel2 == null || (networkResponse2 = pBNetworkDataModel2.getNetworkResponse()) == null) ? null : Boxing.boxInt(networkResponse2.statusCode)) == null) {
                        str2 = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                        str = "Network/Connection error";
                    } else {
                        if (Result.m435isFailureimpl(value)) {
                            value = null;
                        }
                        PBNetworkDataModel pBNetworkDataModel3 = (PBNetworkDataModel) value;
                        if (pBNetworkDataModel3 != null && (networkResponse = pBNetworkDataModel3.getNetworkResponse()) != null && networkResponse.statusCode == -1) {
                            str2 = "The server is taking too long to respond OR something is wrong with your\n        internet connection. Please try again later.";
                            str = "Network/Connection error";
                        }
                    }
                }
                D.this.vzUOf.postValue(Wg91SLQ.dUI84.ivfTYNl(str2, str));
                return Unit.INSTANCE;
            } catch (Exception e10) {
                D.this.vzUOf.postValue(Wg91SLQ.MY3jR.aXYSYCVY(Wg91SLQ.dUI84, e10.getMessage(), null, 2, null));
            }
        }
    }

    public final void aaT6EaG(String str) {
        this.sRtu3PUY = str;
    }

    public final boolean ahxwvx7() {
        return this.pz7TsV;
    }

    public final boolean bbHLTg0() {
        if (SystemClock.elapsedRealtime() - this.lw3QOa < 1000) {
            return true;
        }
        this.lw3QOa = SystemClock.elapsedRealtime();
        return false;
    }

    public final String cS1hSU(String str) {
        String strROicYIrx;
        String strROicYIrx2 = rOicYIrx();
        if (((strROicYIrx2 == null || strROicYIrx2.length() == 0) && str != null && str.length() != 0) || ((strROicYIrx = rOicYIrx()) != null && !StringsKt.equals(strROicYIrx, str, true))) {
            dQccS3(F2eIDhA8.eszJ2B0a.qLLw0g(str));
        }
        String strROicYIrx3 = rOicYIrx();
        return strROicYIrx3 == null ? "" : strROicYIrx3;
    }

    public final void dQccS3(String str) {
        S sZPJpxWz;
        this.zigsCJW = F2eIDhA8.eszJ2B0a.qLLw0g(str);
        Q qGUh8W = gUh8W();
        if (qGUh8W == null || (sZPJpxWz = qGUh8W.zPJpxWz()) == null) {
            return;
        }
        sZPJpxWz.osx7Pl0E(this.zigsCJW);
    }

    public final String eGN7m5() {
        a0 a0VarQ1ORKN;
        String strOsx7Pl0E;
        Q q10 = this.nhkrxQ;
        if (q10 != null && (a0VarQ1ORKN = q10.q1ORKN()) != null && (strOsx7Pl0E = a0VarQ1ORKN.osx7Pl0E()) != null) {
            return strOsx7Pl0E;
        }
        AXWzg4r aXWzg4r = AXWzg4r.eszJ2B0a;
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.app.Application");
        return String.valueOf(aXWzg4r.aXYSYCVY(p497q7.Lx1jI.ueK9oLv(application.getApplicationContext())));
    }

    public final Integer eeGvX4e() {
        return this.ytgMq;
    }

    public final String fxjjp3L() {
        String strEszJ2B0a;
        IGmZk iGmZk = this.zYD7SXW6;
        return (iGmZk == null || (strEszJ2B0a = iGmZk.eszJ2B0a()) == null) ? "" : strEszJ2B0a;
    }

    public final Q gUh8W() {
        return this.nhkrxQ;
    }

    public final boolean hOufK() {
        return this.ca3iT;
    }

    public final void hk3cm(O1 walletModel) {
        Intrinsics.checkNotNullParameter(walletModel, "walletModel");
        this.vo5p9AUA = walletModel;
    }

    public final String i8UtiT(long j10) {
        try {
            if (j10 < 1000) {
                return String.valueOf(j10);
            }
            Map.Entry entryFloorEntry = this.kEFka3.floorEntry(Long.valueOf(j10));
            Intrinsics.checkNotNullExpressionValue(entryFloorEntry, "floorEntry(...)");
            long jLongValue = ((Number) entryFloorEntry.getKey()).longValue();
            String str = (String) entryFloorEntry.getValue();
            long j11 = 10;
            long j12 = j10 / (jLongValue / j11);
            if (j12 < 100) {
                double d10 = j12 / 10.0d;
                if (d10 != j12 / j11) {
                    return d10 + str;
                }
            }
            return (j12 / j11) + str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return String.valueOf(j10);
        }
    }

    public final androidx.lifecycle.ZKBAd jcL6PiUV() {
        return this.c7YX1WU9;
    }

    public final String kYt7w() {
        X xQLLw0g;
        String strYxejkub;
        Q q10 = this.nhkrxQ;
        return (q10 == null || (xQLLw0g = q10.qLLw0g()) == null || (strYxejkub = xQLLw0g.yxejkub()) == null) ? "" : strYxejkub;
    }

    public final String kwniG() {
        return AXWzg4r.eszJ2B0a.aXYSYCVY(this.xnFvJEz);
    }

    public final androidx.lifecycle.ZKBAd lAA5v0F() {
        return this.tsE7SX;
    }

    public final boolean lJEvO() {
        return this.vskcqLTQ;
    }

    public final void lLajV96G(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new XbU7b(amount, null), 2, null);
    }

    public final androidx.lifecycle.ZKBAd lRish() {
        return this.vzUOf;
    }

    public final boolean m8rcW6() {
        return this.dNE3s;
    }

    public final void mbqfW() {
        this.gzG2nSGx = true;
    }

    public final boolean mnnFu() {
        return this.i2VlO;
    }

    public final Object n40GqHTQ(String str, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        BcXKTU.eszJ2B0a.aXYSYCVY(getApplication(), str, new RFQ3AA8(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final androidx.lifecycle.ZKBAd nTsRtF9() {
        return this.fdmP9GD;
    }

    public final String o8XBpFs() {
        a0 a0VarQ1ORKN;
        Q qGUh8W = gUh8W();
        return String.valueOf((qGUh8W == null || (a0VarQ1ORKN = qGUh8W.q1ORKN()) == null) ? null : a0VarQ1ORKN.rjljd6i());
    }

    public final void p5ixf7A(Q newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.nhkrxQ = newData;
    }

    public final void pYrsb(Integer num) {
        this.ytgMq = num;
    }

    public final Double q621agW(MY3jR txnTYpe) {
        String stringFromGTM;
        Intrinsics.checkNotNullParameter(txnTYpe, "txnTYpe");
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator == null || (stringFromGTM = mTCommunicator.getStringFromGTM("bankMTWalletMaxLimitP2P", "10000")) == null) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(stringFromGTM));
    }

    public final String rGuJugJ() {
        return this.sRtu3PUY;
    }

    public final Double rJZoEBN() {
        String stringFromGTM;
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator == null || (stringFromGTM = mTCommunicator.getStringFromGTM("bankMTWalletMinLimitP2P", "1")) == null) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(stringFromGTM));
    }

    public final String rOicYIrx() {
        return this.zigsCJW;
    }

    public final void t6NhO2(boolean z10) {
        this.ca3iT = z10;
    }

    public final String uGNMI() {
        return this.cOkM2;
    }

    public final Object ueK9oLv(Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        BcXKTU.eszJ2B0a.eLbhX59K(new LNd998w(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object vY04b(Function1 function1, Continuation continuation) {
        GU39Hcg gU39Hcg;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.f980c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.f980c = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object objInvoke = gU39Hcg.f978a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.f980c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                gU39Hcg.f980c = 1;
                objInvoke = function1.invoke(gU39Hcg);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return Result.m429constructorimpl(objInvoke);
        } catch (Exception e10) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(e10));
        }
    }

    public final void vZ7b2(int i10) {
        this.unpHX = i10;
    }

    public final void vtWRdB6(String str) {
        S sZPJpxWz;
        S sZPJpxWz2;
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new IGmZk(null);
        }
        IGmZk iGmZk = this.zYD7SXW6;
        if (iGmZk != null) {
            iGmZk.aXYSYCVY(str == null ? "" : str);
        }
        Q q10 = this.nhkrxQ;
        if (q10 != null && (sZPJpxWz2 = q10.zPJpxWz()) != null) {
            sZPJpxWz2.eLbhX59K(str != null ? StringsKt.toDoubleOrNull(str) : null);
        }
        Q q11 = this.nhkrxQ;
        if (q11 == null || (sZPJpxWz = q11.zPJpxWz()) == null) {
            return;
        }
        sZPJpxWz.zDWsfFRp(str);
    }

    public final void xaBTL6e(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.tsE7SX.postValue(Wg91SLQ.MY3jR.eLbhX59K(Wg91SLQ.dUI84, false, 1, null));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new N1vNRFSd(phoneNumber, null), 2, null);
    }

    public final Object zY0gbzI(String str, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        BcXKTU.eszJ2B0a.zDWsfFRp(new W7Cnq5(vI3TfJlk), str, "Bank Money Transfer");
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final boolean znIff(String kycState) {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        Intrinsics.checkNotNullParameter(kycState, "kycState");
        if (kycState.length() == 0) {
            Context contextZPJpxWz = NUIvmoc.zPJpxWz();
            if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a()) != null) {
                String name = D.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "EAS ViewModel check rbi type", name, "rbi type mismatch allowed rbi types :: " + AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("bank_mt_p2pWalletRbiState", AddMoneyConstants.AM_AAM_BOTTOM_SHEET_ALLOWED_RBI_KYC_STATES) + "  user rbi type :: " + kycState, PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
            }
        } else {
            String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("bank_mt_p2pWalletRbiState", "PAYTM_PRIME_WALLET,PAYTM_PRIME_RESTRICTED");
            if (!TextUtils.isEmpty(stringfromGTM) && new Regex("\\s*,\\s*").split(stringfromGTM, 0).contains(kycState)) {
                return true;
            }
        }
        return false;
    }

    public final O1 zqwV0() {
        return this.vo5p9AUA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Application application, androidx.lifecycle.FsJiNjAN state) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(state, "state");
        this.njNibPNp = state;
        this.gmzPK = 1.0d;
        androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        this.xINpNt2d = afGFIA;
        this.fdmP9GD = afGFIA;
        this.bBHqyf = LwAUqfUpxBRxY.GTkocOdJNBVBRQ;
        this.qLTwSRg = new androidx.lifecycle.AfGFIA();
        TreeMap treeMap = new TreeMap();
        this.kEFka3 = treeMap;
        this.aunfN = new androidx.lifecycle.AfGFIA();
        androidx.lifecycle.AfGFIA afGFIA2 = new androidx.lifecycle.AfGFIA();
        this.lxTJQA = afGFIA2;
        this.c7YX1WU9 = afGFIA2;
        this.jac3rpKK = new androidx.lifecycle.AfGFIA();
        this.egwiL = IGWlX.WALLET;
        this.hPPIn = OTtpwH.WALLET;
        this.tEbMphw = new androidx.lifecycle.AfGFIA();
        this.vzUOf = new androidx.lifecycle.AfGFIA();
        this.tsE7SX = new androidx.lifecycle.AfGFIA();
        Context applicationContext = application.getApplicationContext();
        if (applicationContext != null) {
            treeMap.put(1000L, applicationContext.getString(Kuh1mAB7.bank_mt_thousand_text));
            treeMap.put(100000L, applicationContext.getString(Kuh1mAB7.bank_mt_lakh_text));
            treeMap.put(100001L, applicationContext.getString(Kuh1mAB7.bank_mt_lakhs_text));
        }
    }
}
