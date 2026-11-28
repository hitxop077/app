package net.one97.paytm.pluginupi.setmpin.usecases;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.Gyx10a;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UpiPluginChangePinUseCase {
    public final p539rk.W7Cnq5 aXYSYCVY;
    public final HicDZW eLbhX59K;
    public final Context eszJ2B0a;
    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd ivfTYNl;
    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements GU39Hcg.MY3jR {
        public final /* synthetic */ Continuation eszJ2B0a;

        public AAnYcst(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                O0DWnU.eszJ2B0a("ChangePinTag", "changeMPIN onSuccess error 2");
                Continuation continuation = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(new Pair(null, new net.one97.paytm.pluginupi.common.network.N1vNRFSd("INVALID changePin response"))));
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
            if (aAnYcst.isSuccess() && Intrinsics.areEqual("0", aAnYcst.getResponse())) {
                Continuation continuation2 = this.eszJ2B0a;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m429constructorimpl(new Pair(Boolean.TRUE, null)));
            } else {
                O0DWnU.eszJ2B0a("ChangePinTag", "changeMPIN onSuccess error 1");
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setAlertMessage(aAnYcst.getMessage());
                Continuation continuation3 = this.eszJ2B0a;
                Result.Companion companion3 = Result.INSTANCE;
                continuation3.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd)));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            O0DWnU.eszJ2B0a("ChangePinTag", "changeMPIN onError");
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(new Pair(null, error)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ Continuation eszJ2B0a;

        public LNd998w(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (sFMiYa instanceof IMpOqqn) {
                Continuation continuation = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(new Pair(((IMpOqqn) sFMiYa).getUpiToken(), null)));
            } else {
                O0DWnU.eszJ2B0a("ChangePinTag", "getToken onSuccess error");
                Continuation continuation2 = this.eszJ2B0a;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m429constructorimpl(new Pair(null, new net.one97.paytm.pluginupi.common.network.N1vNRFSd("INVALID getToken response"))));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("ChangePinTag", "getToken onError");
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginChangePinUseCase.this.osx7Pl0E(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginChangePinUseCase.this.rjljd6i(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginChangePinUseCase.this.dUI84(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpiPluginChangePinUseCase.this.zPJpxWz(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements JQAVH {
        public final /* synthetic */ Continuation eszJ2B0a;

        public XbU7b(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                O0DWnU.eszJ2B0a("ChangePinTag", "getListKeys onSuccess error");
                Continuation continuation = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(new Pair(null, new net.one97.paytm.pluginupi.common.network.N1vNRFSd("INVALID getListKeys response"))));
                return;
            }
            Continuation continuation2 = this.eszJ2B0a;
            ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
            String serviceResponse = respDetails != null ? respDetails.getServiceResponse() : null;
            Intrinsics.checkNotNull(serviceResponse, "null cannot be cast to non-null type kotlin.String");
            continuation2.resumeWith(Result.m429constructorimpl(new Pair(serviceResponse, null)));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a("ChangePinTag", "getListKeys onError");
            Continuation continuation = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd)));
        }
    }

    public UpiPluginChangePinUseCase(Context mContext, p539rk.W7Cnq5 npciService, HicDZW upiProfileRepository, String screenName, net.one97.paytm.pluginupi.common.repository.N1vNRFSd commonRepository) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(npciService, "npciService");
        Intrinsics.checkNotNullParameter(upiProfileRepository, "upiProfileRepository");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(commonRepository, "commonRepository");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = npciService;
        this.eLbhX59K = upiProfileRepository;
        this.zDWsfFRp = screenName;
        this.ivfTYNl = commonRepository;
        this.osx7Pl0E = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Something went wrong, please try again after some time");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object dUI84(String str, ItX6BnZf itX6BnZf, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Object obj;
        ItX6BnZf itX6BnZf2;
        UpiPluginChangePinUseCase upiPluginChangePinUseCase;
        UpiBankPspDetail pspLinkedAccount;
        Pair pair;
        Pair pair2;
        Object mY3jR;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objOZ7qYn = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 != 0) {
            if (i11 == 1) {
                ItX6BnZf itX6BnZf3 = (ItX6BnZf) rfq3aa8.L$2;
                str = (String) rfq3aa8.L$1;
                UpiPluginChangePinUseCase upiPluginChangePinUseCase2 = (UpiPluginChangePinUseCase) rfq3aa8.L$0;
                ResultKt.throwOnFailure(objOZ7qYn);
                itX6BnZf2 = itX6BnZf3;
                upiPluginChangePinUseCase = upiPluginChangePinUseCase2;
                obj = objOZ7qYn;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair2 = (Pair) rfq3aa8.L$1;
                upiPluginChangePinUseCase = (UpiPluginChangePinUseCase) rfq3aa8.L$0;
                ResultKt.throwOnFailure(objOZ7qYn);
            }
            mY3jR = (net.one97.paytm.pluginupi.common.network.JQAVH) objOZ7qYn;
            if (mY3jR == null) {
                pair = pair2;
                n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
                if (n1vNRFSd == null) {
                    n1vNRFSd = upiPluginChangePinUseCase.osx7Pl0E;
                }
                mY3jR = new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null, 2, null);
            }
            return mY3jR;
        }
        ResultKt.throwOnFailure(objOZ7qYn);
        rfq3aa8.L$0 = this;
        rfq3aa8.L$1 = str;
        rfq3aa8.L$2 = itX6BnZf;
        rfq3aa8.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(rfq3aa8));
        try {
            O0DWnU.eszJ2B0a("ChangePinTag", "getToken");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd2 = this.ivfTYNl;
            LNd998w lNd998w = new LNd998w(safeContinuation);
            String str2 = this.zDWsfFRp;
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            n1vNRFSd2.yxejkub(lNd998w, "", str2, (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getPspName());
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("ChangePinTag", "getToken Exception");
            String message = e10.getMessage();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message != null ? message : "");
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd3)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(rfq3aa8);
        }
        if (orThrow != coroutine_suspended) {
            obj = orThrow;
            itX6BnZf2 = itX6BnZf;
            upiPluginChangePinUseCase = this;
        }
        return coroutine_suspended;
        pair = (Pair) obj;
        String str3 = (String) pair.getFirst();
        if (str3 != null) {
            rfq3aa8.L$0 = upiPluginChangePinUseCase;
            rfq3aa8.L$1 = pair;
            rfq3aa8.L$2 = null;
            rfq3aa8.label = 2;
            objOZ7qYn = upiPluginChangePinUseCase.oZ7qYn(str, str3, itX6BnZf2, rfq3aa8);
            if (objOZ7qYn != coroutine_suspended) {
                pair2 = pair;
                mY3jR = (net.one97.paytm.pluginupi.common.network.JQAVH) objOZ7qYn;
                if (mY3jR == null) {
                    pair = pair2;
                    n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
                    if (n1vNRFSd == null) {
                        n1vNRFSd = upiPluginChangePinUseCase.osx7Pl0E;
                    }
                    mY3jR = new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null, 2, null);
                }
            }
            return coroutine_suspended;
        }
        n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
        if (n1vNRFSd == null) {
            n1vNRFSd = upiPluginChangePinUseCase.osx7Pl0E;
        }
        mY3jR = new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null, 2, null);
        return mY3jR;
    }

    public final Object oZ7qYn(String str, String str2, ItX6BnZf itX6BnZf, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eLbhX59K(), new UpiPluginChangePinUseCase$getChangeMpinCredential$2(this, itX6BnZf, str2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object osx7Pl0E(List list, String str, ItX6BnZf itX6BnZf, Continuation continuation) {
        MY3jR mY3jR;
        UpiPluginChangePinUseCase upiPluginChangePinUseCase;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object orThrow = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(orThrow);
            mY3jR.L$0 = this;
            mY3jR.L$1 = list;
            mY3jR.L$2 = str;
            mY3jR.L$3 = itX6BnZf;
            mY3jR.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(mY3jR));
            try {
                Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Gyx10a gyx10a = (Gyx10a) it2.next();
                    if (StringsKt.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, gyx10a.getSubtype(), true)) {
                        n1vNRFSd.setOldMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                    } else if (StringsKt.equals("NMPIN", gyx10a.getSubtype(), true)) {
                        n1vNRFSd.setNewMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                    }
                }
                O0DWnU.eszJ2B0a("ChangePinTag", "changeMPIN");
                this.eLbhX59K.oZ7qYn(str, n1vNRFSd, itX6BnZf, new AAnYcst(safeContinuation), "", this.zDWsfFRp);
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("ChangePinTag", "changeMPIN Exception");
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message);
                Result.Companion companion = Result.INSTANCE;
                safeContinuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd2)));
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(mY3jR);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
            upiPluginChangePinUseCase = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            upiPluginChangePinUseCase = (UpiPluginChangePinUseCase) mY3jR.L$0;
            ResultKt.throwOnFailure(orThrow);
        }
        Pair pair = (Pair) orThrow;
        Boolean bool = (Boolean) pair.getFirst();
        if (bool != null) {
            return new net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8(Boxing.boxBoolean(bool.booleanValue()));
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
        if (n1vNRFSd3 == null) {
            n1vNRFSd3 = upiPluginChangePinUseCase.osx7Pl0E;
        }
        return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd3, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object rjljd6i(ItX6BnZf itX6BnZf, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        UpiPluginChangePinUseCase upiPluginChangePinUseCase;
        UpiBankPspDetail pspLinkedAccount;
        Pair pair;
        Pair pair2;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2;
        net.one97.paytm.pluginupi.common.network.JQAVH jqavh;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object orThrow = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 != 0) {
            if (i11 == 1) {
                itX6BnZf = (ItX6BnZf) n1vNRFSd.L$1;
                upiPluginChangePinUseCase = (UpiPluginChangePinUseCase) n1vNRFSd.L$0;
                ResultKt.throwOnFailure(orThrow);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair2 = (Pair) n1vNRFSd.L$1;
                upiPluginChangePinUseCase = (UpiPluginChangePinUseCase) n1vNRFSd.L$0;
                ResultKt.throwOnFailure(orThrow);
            }
            jqavh = (net.one97.paytm.pluginupi.common.network.JQAVH) orThrow;
            if (jqavh == null) {
                return jqavh;
            }
            pair = pair2;
            n1vNRFSd2 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
            if (n1vNRFSd2 == null) {
                n1vNRFSd2 = upiPluginChangePinUseCase.osx7Pl0E;
            }
            return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd2, null, 2, null);
        }
        ResultKt.throwOnFailure(orThrow);
        n1vNRFSd.L$0 = this;
        n1vNRFSd.L$1 = itX6BnZf;
        n1vNRFSd.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(n1vNRFSd));
        try {
            O0DWnU.eszJ2B0a("ChangePinTag", "getListKeys");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd3 = this.ivfTYNl;
            XbU7b xbU7b = new XbU7b(safeContinuation);
            String str = this.zDWsfFRp;
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            n1vNRFSd3.rjljd6i(xbU7b, "", str, (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getPspName());
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("ChangePinTag", "getListKeys Exception");
            String message = e10.getMessage();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd4 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message != null ? message : "");
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd4)));
        }
        orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(n1vNRFSd);
        }
        if (orThrow != coroutine_suspended) {
            upiPluginChangePinUseCase = this;
        }
        return coroutine_suspended;
        pair = (Pair) orThrow;
        String str2 = (String) pair.getFirst();
        if (str2 != null) {
            n1vNRFSd.L$0 = upiPluginChangePinUseCase;
            n1vNRFSd.L$1 = pair;
            n1vNRFSd.label = 2;
            Object objDUI84 = upiPluginChangePinUseCase.dUI84(str2, itX6BnZf, n1vNRFSd);
            if (objDUI84 != coroutine_suspended) {
                orThrow = objDUI84;
                pair2 = pair;
                jqavh = (net.one97.paytm.pluginupi.common.network.JQAVH) orThrow;
                if (jqavh == null) {
                    return jqavh;
                }
                pair = pair2;
            }
            return coroutine_suspended;
        }
        n1vNRFSd2 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) pair.getSecond();
        if (n1vNRFSd2 == null) {
            n1vNRFSd2 = upiPluginChangePinUseCase.osx7Pl0E;
        }
        return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd2, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0193  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object zPJpxWz(Bundle bundle, String str, ItX6BnZf itX6BnZf, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
            if (string != null && string.length() != 0) {
                if (Intrinsics.areEqual(string, SDKConstants.MPIN_BACK_PRESS_MESSAGE)) {
                    return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("USER_ABORTED from CL"), null, 2, null);
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String string2 = jSONObject.getString("errorCode");
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(jSONObject.getString("errorText"));
                    n1vNRFSd.setmErrorCode(string2);
                    return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(n1vNRFSd, null, 2, null);
                } catch (JSONException e10) {
                    ZKBAd.zDWsfFRp(e10);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message), null, 2, null);
                }
            }
            Serializable serializable = bundle.getSerializable("credBlocks");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) serializable;
            List arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                try {
                    JSONObject jSONObject2 = new JSONObject((String) entry.getValue());
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.getString(jSONObject2.keys().next()));
                    jSONObject3.put("credType", jSONObject2.keys().next());
                    map.put(str2, jSONObject3.toString());
                } catch (JSONException e11) {
                    O0DWnU.eszJ2B0a("ChangePinTag", "parseResult JSONException");
                    ZKBAd.zDWsfFRp(e11);
                    String message2 = e11.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message2), null, 2, null);
                }
            }
            for (Object obj2 : map.keySet()) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                String str3 = (String) obj2;
                try {
                    Gyx10a gyx10a = (Gyx10a) new Gson().fromJson((String) map.get(str3), Gyx10a.class);
                    gyx10a.setSubtype(str3);
                    Intrinsics.checkNotNull(gyx10a);
                    arrayList.add(gyx10a);
                } catch (JsonSyntaxException e12) {
                    O0DWnU.eszJ2B0a("ChangePinTag", "parseResult JsonSyntaxException");
                    ZKBAd.zDWsfFRp(e12);
                    String message3 = e12.getMessage();
                    if (message3 == null) {
                        message3 = "";
                    }
                    return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message3), null, 2, null);
                }
            }
            O0DWnU.eszJ2B0a("getCredentials", map.toString());
            O0DWnU.eszJ2B0a("getCredentialsList", arrayList.toString());
            w7Cnq5.label = 1;
            Object objOsx7Pl0E = osx7Pl0E(arrayList, str, itX6BnZf, w7Cnq5);
            return objOsx7Pl0E == coroutine_suspended ? coroutine_suspended : objOsx7Pl0E;
            O0DWnU.eszJ2B0a("ChangePinTag", "parseResult Exception");
            String message4 = e.getMessage();
            return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message4 != null ? message4 : ""), null, 2, null);
        } catch (Exception e13) {
            O0DWnU.eszJ2B0a("ChangePinTag", "parseResult Exception");
            String message5 = e13.getMessage();
            return new net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(message5 != null ? message5 : ""), null, 2, null);
        }
    }
}
