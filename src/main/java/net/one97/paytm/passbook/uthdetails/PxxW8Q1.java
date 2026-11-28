package net.one97.paytm.passbook.uthdetails;

import Hg.PassbookTransactionHistoryResponse;
import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PxxW8Q1 {
    public final net.one97.paytm.passbook.uthdetails.data.MY3jR aXYSYCVY;
    public final net.one97.paytm.passbook.uthdetails.data.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;

        public AAnYcst(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof PassbookTransactionHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                continuation.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof PassbookTransactionHistoryResponse) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(iJRPaytmDataModel)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PxxW8Q1.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p597th.XbU7b.values().length];
            try {
                iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PxxW8Q1.this.zDWsfFRp(null, null, null, null, null, null, null, 0, this);
        }
    }

    public PxxW8Q1(net.one97.paytm.passbook.uthdetails.data.MY3jR remoteDataSource, net.one97.paytm.passbook.uthdetails.data.MY3jR localDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        this.eszJ2B0a = remoteDataSource;
        this.aXYSYCVY = localDataSource;
    }

    public final String aXYSYCVY(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
        }
        if (str2 != null) {
            sb2.append(str2);
        }
        String string = sb2.toString();
        return string + (StringsKt.contains$default((CharSequence) string, '?', false, 2, (Object) null) ? "&" : "?") + "pthVersion=103";
    }

    public final Object eLbhX59K(String str, String str2, String str3, String str4, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        String strAXYSYCVY = aXYSYCVY(str, str2);
        HashMap map = new HashMap();
        if (str3 != null) {
            map.put("Authorization", "{userToken=" + str3 + "}");
        }
        map.put("Content-Type", "application/json");
        map.put("client", CJRConstants.APP);
        map.put("Accept-Encoding", "gzip,deflate");
        map.put("userId", str4);
        AAnYcst aAnYcst = new AAnYcst(safeContinuation);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(PxxW8Q1.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        new p597th.RFQ3AA8(applicationContext, strAXYSYCVY, methodType, userFacing, simpleName, new PassbookTransactionHistoryResponse(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, 131071, null), aAnYcst).rtsRj(map).oZ7qYn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object ivfTYNl(String str, Continuation continuation) {
        return this.aXYSYCVY.eszJ2B0a(str, null, Boxing.boxLong(0L), "", "", "", "", 0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(String str, p597th.AAnYcst aAnYcst, Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objIvfTYNl = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            if (str == null || str.length() == 0 || !GTMLoader.eszJ2B0a.lfkSI()) {
                return aAnYcst;
            }
            lNd998w.L$0 = aAnYcst;
            lNd998w.label = 1;
            objIvfTYNl = ivfTYNl(str, lNd998w);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (p597th.AAnYcst) lNd998w.L$0;
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        p597th.AAnYcst aAnYcst2 = (p597th.AAnYcst) objIvfTYNl;
        return aAnYcst2 == null ? aAnYcst : aAnYcst2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object zDWsfFRp(String str, String str2, Long l10, String str3, String str4, String str5, String str6, int i10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        String str7;
        PxxW8Q1 pxxW8Q1;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objEszJ2B0a = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa9.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            net.one97.paytm.passbook.uthdetails.data.MY3jR mY3jR = this.eszJ2B0a;
            rfq3aa9.L$0 = this;
            rfq3aa9.L$1 = str;
            rfq3aa9.label = 1;
            objEszJ2B0a = mY3jR.eszJ2B0a(str, str2, l10, str3, str4, str5, str6, i10, rfq3aa9);
            if (objEszJ2B0a != coroutine_suspended) {
                str7 = str;
                pxxW8Q1 = this;
            }
            return coroutine_suspended;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                ResultKt.throwOnFailure(objEszJ2B0a);
                return objEszJ2B0a;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
            return objEszJ2B0a;
        }
        str7 = (String) rfq3aa9.L$1;
        PxxW8Q1 pxxW8Q2 = (PxxW8Q1) rfq3aa9.L$0;
        ResultKt.throwOnFailure(objEszJ2B0a);
        pxxW8Q1 = pxxW8Q2;
        p597th.AAnYcst aAnYcst = (p597th.AAnYcst) objEszJ2B0a;
        p597th.XbU7b xbU7bELbhX59K = aAnYcst != null ? aAnYcst.eLbhX59K() : null;
        if ((xbU7bELbhX59K == null ? -1 : MY3jR.eszJ2B0a[xbU7bELbhX59K.ordinal()]) == 1) {
            PassbookTransactionHistoryResponse passbookTransactionHistoryResponse = (PassbookTransactionHistoryResponse) aAnYcst.eszJ2B0a();
            Object obj = aAnYcst;
            if (!TextUtils.isEmpty(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getStatus() : null)) {
                obj = aAnYcst;
                if (StringsKt.equals(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getStatus() : null, "FAILURE", true)) {
                    obj = aAnYcst;
                    if (!TextUtils.isEmpty(passbookTransactionHistoryResponse != null ? passbookTransactionHistoryResponse.getResponseCode() : null)) {
                        rfq3aa9.L$0 = null;
                        rfq3aa9.L$1 = null;
                        rfq3aa9.label = 2;
                        Object objOsx7Pl0E = pxxW8Q1.osx7Pl0E(str7, aAnYcst, rfq3aa9);
                        obj = objOsx7Pl0E;
                        if (objOsx7Pl0E == coroutine_suspended) {
                        }
                    }
                }
            }
            return obj;
        }
        rfq3aa9.L$0 = null;
        rfq3aa9.L$1 = null;
        rfq3aa9.label = 3;
        Object objOsx7Pl0E2 = pxxW8Q1.osx7Pl0E(str7, aAnYcst, rfq3aa9);
        if (objOsx7Pl0E2 != coroutine_suspended) {
            return objOsx7Pl0E2;
        }
        return coroutine_suspended;
    }
}
