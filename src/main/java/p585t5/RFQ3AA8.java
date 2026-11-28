package p585t5;

import Ac.HicDZW;
import C5.Bv3FS;
import C5.NUIvmoc;
import C5.VI3TfJlk;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.integrity.IntegrityHawkeye;
import com.paytm.integrity.model.IntegrityInfo;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.integrity.model.NonceResponseData;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.YcaGN;
import org.json.JSONObject;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 {
    public static IntegrityResultPayload dUI84;
    public static W7Cnq5 ivfTYNl;
    public static IDClkQ0 oZ7qYn;
    public static IntegrityHawkeye osx7Pl0E;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String aXYSYCVY = RFQ3AA8.class.getName();
    public static QLaNltKD eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
    public static final p349lb.MY3jR zDWsfFRp = W7Cnq5.aXYSYCVY(false, 1, null);
    public static int rjljd6i = -1;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ W7Cnq5 gmzPK;
        public final /* synthetic */ SFMiYa njNibPNp;
        public final /* synthetic */ Ref.IntRef vo5p9AUA;
        public final /* synthetic */ Ref.ObjectRef zYD7SXW6;

        public AAnYcst(SFMiYa sFMiYa, Ref.IntRef intRef, W7Cnq5 w7Cnq5, Ref.ObjectRef objectRef) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = intRef;
            this.gmzPK = w7Cnq5;
            this.zYD7SXW6 = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkCustomError.ErrorType errorType;
            NUIvmoc.osx7Pl0E(String.valueOf(i10));
            String unused = RFQ3AA8.aXYSYCVY;
            if (this.vo5p9AUA.element < this.gmzPK.osx7Pl0E()) {
                if (this.njNibPNp.isActive()) {
                    NUIvmoc.ivfTYNl();
                    this.vo5p9AUA.element++;
                    CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) this.zYD7SXW6.element;
                    if (cJRCommonNetworkCall != null) {
                        cJRCommonNetworkCall.performNetworkRequest();
                        return;
                    }
                    return;
                }
                return;
            }
            SFMiYa sFMiYa = this.njNibPNp;
            B5.MY3jR mY3jR = new B5.MY3jR("Unable to Decrypt token due to Api Issue: " + ((networkCustomError == null || (errorType = networkCustomError.getErrorType()) == null) ? null : errorType.name()) + (networkCustomError != null ? networkCustomError.getMessage() : null));
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(mY3jR)));
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00af  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String unused = RFQ3AA8.aXYSYCVY;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.integrity.model.IntegrityResultPayload");
            IntegrityResultPayload integrityResultPayload = (IntegrityResultPayload) iJRPaytmDataModel;
            NUIvmoc.aXYSYCVY("SUCCESS");
            IntegrityInfo integrityInfo = integrityResultPayload.getIntegrityInfo();
            if (!Intrinsics.areEqual(integrityInfo != null ? integrityInfo.getIntegrityCode() : null, "000")) {
                IntegrityInfo integrityInfo2 = integrityResultPayload.getIntegrityInfo();
                if (!Intrinsics.areEqual(integrityInfo2 != null ? integrityInfo2.getIntegrityCode() : null, "001")) {
                    IntegrityInfo integrityInfo3 = integrityResultPayload.getIntegrityInfo();
                    NUIvmoc.osx7Pl0E(String.valueOf(integrityInfo3 != null ? integrityInfo3.getIntegrityCode() : null));
                    if (this.vo5p9AUA.element >= this.gmzPK.osx7Pl0E()) {
                        SFMiYa sFMiYa = this.njNibPNp;
                        IntegrityInfo integrityInfo4 = integrityResultPayload.getIntegrityInfo();
                        B5.MY3jR mY3jR = new B5.MY3jR("Received Error Code: " + (integrityInfo4 != null ? integrityInfo4.getIntegrityCode() : null));
                        Result.Companion companion = Result.INSTANCE;
                        sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(mY3jR)));
                    } else if (this.njNibPNp.isActive()) {
                        NUIvmoc.ivfTYNl();
                        this.vo5p9AUA.element++;
                        CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) this.zYD7SXW6.element;
                        if (cJRCommonNetworkCall != null) {
                            cJRCommonNetworkCall.performNetworkRequest();
                        }
                    }
                } else if (this.njNibPNp.isActive()) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(integrityResultPayload));
                }
            } else if (this.njNibPNp.isActive()) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(integrityResultPayload));
            }
            String unused2 = RFQ3AA8.aXYSYCVY;
            integrityResultPayload.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ W7Cnq5 gmzPK;
        public final /* synthetic */ SFMiYa njNibPNp;
        public final /* synthetic */ Ref.IntRef vo5p9AUA;
        public final /* synthetic */ Ref.ObjectRef zYD7SXW6;

        public LNd998w(SFMiYa sFMiYa, Ref.IntRef intRef, W7Cnq5 w7Cnq5, Ref.ObjectRef objectRef) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = intRef;
            this.gmzPK = w7Cnq5;
            this.zYD7SXW6 = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = RFQ3AA8.aXYSYCVY;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            NUIvmoc.aXYSYCVY(String.valueOf(i10));
            if (this.vo5p9AUA.element >= this.gmzPK.osx7Pl0E()) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new B5.MY3jR("Server unable to generate nonce,Retried:" + this.gmzPK.osx7Pl0E() + "',errorCode:" + i10))));
                return;
            }
            if (this.njNibPNp.isActive()) {
                NUIvmoc.eLbhX59K();
                String unused2 = RFQ3AA8.aXYSYCVY;
                this.vo5p9AUA.element++;
                CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) this.zYD7SXW6.element;
                if (cJRCommonNetworkCall != null) {
                    cJRCommonNetworkCall.performNetworkRequest();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String unused = RFQ3AA8.aXYSYCVY;
            Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.integrity.model.NonceResponseData");
            NonceResponseData nonceResponseData = (NonceResponseData) iJRPaytmDataModel;
            if (nonceResponseData.isNonceGenerated()) {
                if (this.njNibPNp.isActive()) {
                    SFMiYa sFMiYa = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(String.valueOf(nonceResponseData.getNonce())));
                    String unused2 = RFQ3AA8.aXYSYCVY;
                    nonceResponseData.toString();
                    NUIvmoc.aXYSYCVY("SUCCESS");
                    return;
                }
                return;
            }
            NUIvmoc.aXYSYCVY("SUCCESS_BUT_NO_NONCE");
            if (this.vo5p9AUA.element >= this.gmzPK.osx7Pl0E()) {
                SFMiYa sFMiYa2 = this.njNibPNp;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new B5.MY3jR("Server unable to generate nonce, Retried:" + this.gmzPK.osx7Pl0E() + ",isNonceGenerated:" + nonceResponseData.isNonceGenerated()))));
                return;
            }
            if (this.njNibPNp.isActive()) {
                NUIvmoc.eLbhX59K();
                this.vo5p9AUA.element++;
                String unused3 = RFQ3AA8.aXYSYCVY;
                CJRCommonNetworkCall cJRCommonNetworkCall = (CJRCommonNetworkCall) this.zYD7SXW6.element;
                if (cJRCommonNetworkCall != null) {
                    cJRCommonNetworkCall.performNetworkRequest();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public interface MY3jR {
        void eszJ2B0a(IntegrityResultPayload integrityResultPayload);
    }

    /* JADX INFO: renamed from: t5.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C2256RFQ3AA8 implements Bv3FS {
        public final /* synthetic */ VI3TfJlk aXYSYCVY;
        public final /* synthetic */ Ref.IntRef eLbhX59K;
        public final /* synthetic */ SFMiYa eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ Context zDWsfFRp;

        public C2256RFQ3AA8(SFMiYa sFMiYa, VI3TfJlk vI3TfJlk, Ref.IntRef intRef, Context context, String str) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = vI3TfJlk;
            this.eLbhX59K = intRef;
            this.zDWsfFRp = context;
            this.ivfTYNl = str;
        }

        @Override // C5.Bv3FS
        public void kOOHmYh(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            if (this.eszJ2B0a.isActive()) {
                this.aXYSYCVY.eszJ2B0a = null;
                this.eszJ2B0a.resumeWith(Result.m429constructorimpl(token));
            }
        }

        @Override // C5.Bv3FS
        public void wZvYQ(int i10, Exception it2) {
            Ref.IntRef intRef;
            int i11;
            Intrinsics.checkNotNullParameter(it2, "it");
            if (this.eszJ2B0a.isActive()) {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                if (rfq3aa8.jAM6dcNA(i10) && (i11 = (intRef = this.eLbhX59K).element) <= 2) {
                    intRef.element = i11 + 1;
                    new Handler().postDelayed(new JmXmcSi(this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl), 500L);
                    return;
                }
                this.aXYSYCVY.aXYSYCVY();
                if (rfq3aa8.jAM6dcNA(i10)) {
                    this.eszJ2B0a.resumeWith(Result.m429constructorimpl("CLONE_APP_FOUND"));
                    return;
                }
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new B5.MY3jR("Error:" + it2))));
            }
        }
    }

    public static final void n84TFkA9(Context context, CJRCommonNetworkCall.VerticalId verticalId, MY3jR integrityResponseListener, boolean z10, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(integrityResponseListener, "integrityResponseListener");
        sMxPLer(context, verticalId, integrityResponseListener, z10, j10, 0, 32, null);
    }

    public static /* synthetic */ void sMxPLer(Context context, CJRCommonNetworkCall.VerticalId verticalId, MY3jR mY3jR, boolean z10, long j10, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i11 & 32) != 0) {
            i10 = -1;
        }
        bsO5Vo(context, verticalId, mY3jR, z11, j11, i10);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009b A[Catch: MY3jR -> 0x0039, TryCatch #0 {MY3jR -> 0x0039, blocks: (B:15:0x0034, B:46:0x00b6, B:22:0x004f, B:39:0x0095, B:41:0x009b, B:42:0x009f, B:25:0x005c, B:35:0x007e, B:28:0x0063, B:30:0x006a, B:31:0x006e), top: B:50:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c1pvtY(Context context, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) throws Exception {
        ItX6BnZf itX6BnZf;
        RFQ3AA8 rfq3aa8;
        String str;
        RFQ3AA8 rfq3aa9;
        Context context2;
        String str2;
        W7Cnq5 w7Cnq5;
        String str3;
        if (continuation instanceof ItX6BnZf) {
            itX6BnZf = (ItX6BnZf) continuation;
            int i10 = itX6BnZf.zzzipaag;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                itX6BnZf.zzzipaag = i10 - Integer.MIN_VALUE;
            } else {
                itX6BnZf = new ItX6BnZf(this, continuation);
            }
        } else {
            itX6BnZf = new ItX6BnZf(this, continuation);
        }
        ItX6BnZf itX6BnZf2 = itX6BnZf;
        Object objMTWLV = itX6BnZf2.zzzipaae;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = itX6BnZf2.zzzipaag;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objMTWLV);
                System.currentTimeMillis();
                W7Cnq5 w7Cnq6 = ivfTYNl;
                if (w7Cnq6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    w7Cnq6 = null;
                }
                itX6BnZf2.zzzipaaa = this;
                itX6BnZf2.zzzipaab = context;
                itX6BnZf2.zzzipaac = verticalId;
                itX6BnZf2.zzzipaag = 1;
                objMTWLV = mTWLV(context, verticalId, w7Cnq6, itX6BnZf2);
                if (objMTWLV != coroutine_suspended) {
                    rfq3aa8 = this;
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                verticalId = itX6BnZf2.zzzipaac;
                context = itX6BnZf2.zzzipaab;
                rfq3aa8 = (RFQ3AA8) itX6BnZf2.zzzipaaa;
                ResultKt.throwOnFailure(objMTWLV);
            } else {
                if (i11 == 2) {
                    String str4 = itX6BnZf2.zzzipaad;
                    verticalId = itX6BnZf2.zzzipaac;
                    context2 = itX6BnZf2.zzzipaab;
                    rfq3aa9 = (RFQ3AA8) itX6BnZf2.zzzipaaa;
                    ResultKt.throwOnFailure(objMTWLV);
                    str = str4;
                    str2 = (String) objMTWLV;
                    w7Cnq5 = ivfTYNl;
                    if (w7Cnq5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        w7Cnq5 = null;
                    }
                    itX6BnZf2.zzzipaaa = str2;
                    itX6BnZf2.zzzipaab = null;
                    itX6BnZf2.zzzipaac = null;
                    itX6BnZf2.zzzipaad = null;
                    itX6BnZf2.zzzipaag = 3;
                    Context context3 = context2;
                    objMTWLV = rfq3aa9.uTIfLNK0(context3, verticalId, str2, str, w7Cnq5, itX6BnZf2);
                    if (objMTWLV != coroutine_suspended) {
                        str3 = str2;
                    }
                    return coroutine_suspended;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) itX6BnZf2.zzzipaaa;
                ResultKt.throwOnFailure(objMTWLV);
            }
            IntegrityResultPayload integrityResultPayload = (IntegrityResultPayload) objMTWLV;
            integrityResultPayload.setIntegrityToken(str3);
            return integrityResultPayload;
            String str5 = (String) objMTWLV;
            itX6BnZf2.zzzipaaa = rfq3aa8;
            itX6BnZf2.zzzipaab = context;
            itX6BnZf2.zzzipaac = verticalId;
            itX6BnZf2.zzzipaad = str5;
            itX6BnZf2.zzzipaag = 2;
            Object objYxejkub = rfq3aa8.yxejkub(context, str5, itX6BnZf2);
            if (objYxejkub != coroutine_suspended) {
                str = str5;
                objMTWLV = objYxejkub;
                rfq3aa9 = rfq3aa8;
                context2 = context;
                str2 = (String) objMTWLV;
                w7Cnq5 = ivfTYNl;
                if (w7Cnq5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                    w7Cnq5 = null;
                }
                itX6BnZf2.zzzipaaa = str2;
                itX6BnZf2.zzzipaab = null;
                itX6BnZf2.zzzipaac = null;
                itX6BnZf2.zzzipaad = null;
                itX6BnZf2.zzzipaag = 3;
                Context context4 = context2;
                objMTWLV = rfq3aa9.uTIfLNK0(context4, verticalId, str2, str, w7Cnq5, itX6BnZf2);
                if (objMTWLV != coroutine_suspended) {
                    str3 = str2;
                    IntegrityResultPayload integrityResultPayload2 = (IntegrityResultPayload) objMTWLV;
                    integrityResultPayload2.setIntegrityToken(str3);
                    return integrityResultPayload2;
                }
            }
            return coroutine_suspended;
        } catch (B5.MY3jR e10) {
            e10.getMessage();
            throw new Exception(e10);
        }
    }

    public final void eImdmIyv() {
        String strELbhX59K;
        W7Cnq5 w7Cnq5 = ivfTYNl;
        if (w7Cnq5 != null && (strELbhX59K = w7Cnq5.eLbhX59K()) != null && !StringsKt.isBlank(strELbhX59K)) {
            W7Cnq5 w7Cnq6 = ivfTYNl;
            if (w7Cnq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                w7Cnq6 = null;
            }
            String strAXYSYCVY = w7Cnq6.aXYSYCVY();
            if (strAXYSYCVY != null && !StringsKt.isBlank(strAXYSYCVY)) {
                return;
            }
        }
        throw new ExceptionInInitializerError("Please call DeviceVerification.init() before calling DeviceVerification.start() Visit: https://wiki.mypaytm.com/display/CA/Integrity+SDK+2.0");
    }

    public final boolean jAM6dcNA(int i10) {
        return C5.MY3jR.mTWLV().contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.paytm.network.CJRCommonNetworkCall] */
    public final Object mTWLV(Context context, CJRCommonNetworkCall.VerticalId verticalId, W7Cnq5 config, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        NUIvmoc.eszJ2B0a = 0;
        NUIvmoc.aXYSYCVY = 0;
        Ref.IntRef intRef = new Ref.IntRef();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, verticalId.name());
        jSONObject.put("deviceId", p497q7.LNd998w.rrOpSI(context));
        jSONObject.put("userId", p497q7.LNd998w.gOqrBax(context));
        jSONObject.put("appVersion", eszJ2B0a.uYRSwDm(context));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LNd998w listener = new LNd998w(vI3TfJlk, intRef, config, objectRef);
        String body = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(listener, "responseHandler");
        Intrinsics.checkNotNullParameter(body, "body");
        String strELbhX59K = config.eLbhX59K();
        HashMap headers = new HashMap();
        headers.put("Content-Type", "application/json");
        String url = String.valueOf(strELbhX59K);
        NonceResponseData model = new NonceResponseData(null, false, 3, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUrl(url);
        cJRCommonNetworkCallBuilder.setRequestHeaders(headers);
        cJRCommonNetworkCallBuilder.setModel(model);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(listener);
        cJRCommonNetworkCallBuilder.setScreenName("IntegritySdk");
        CJRCommonNetworkCallBuilder verticalId2 = cJRCommonNetworkCallBuilder.setVerticalId(verticalId);
        Intrinsics.checkNotNullExpressionValue(verticalId2, "with(...)");
        verticalId2.setType(CJRCommonNetworkCall.MethodType.POST);
        verticalId2.setRequestQueryParamsMap(new HashMap());
        verticalId2.setRequestBody(body);
        verticalId2.setDefaultParamsNeeded(false);
        verticalId2.setForceReceiveUiThread(false);
        verticalId2.setTimeOut(config.eszJ2B0a());
        verticalId2.setRetryCount(config.osx7Pl0E());
        ?? Build = verticalId2.build();
        objectRef.element = Build;
        if (Build != 0) {
            Build.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void oyaOvpOs(IntegrityHawkeye pIntegrityHawkEyeCallback) {
        Intrinsics.checkNotNullParameter(pIntegrityHawkEyeCallback, "pIntegrityHawkEyeCallback");
        osx7Pl0E = pIntegrityHawkEyeCallback;
    }

    public final void rJCQt16(W7Cnq5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ivfTYNl = config;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rtsRj(Context context, CJRCommonNetworkCall.VerticalId verticalId, W7Cnq5 w7Cnq5, Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9;
        if (continuation instanceof Jg4Z0Io9) {
            jg4Z0Io9 = (Jg4Z0Io9) continuation;
            int i10 = jg4Z0Io9.zzzipaac;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jg4Z0Io9.zzzipaac = i10 - Integer.MIN_VALUE;
            } else {
                jg4Z0Io9 = new Jg4Z0Io9(this, continuation);
            }
        } else {
            jg4Z0Io9 = new Jg4Z0Io9(this, continuation);
        }
        Object objIvfTYNl = jg4Z0Io9.zzzipaaa;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jg4Z0Io9.zzzipaac;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            C5.MY3jR mY3jR = C5.MY3jR.eszJ2B0a;
            jg4Z0Io9.zzzipaac = 1;
            objIvfTYNl = C5.MY3jR.ivfTYNl(context, w7Cnq5, jg4Z0Io9);
            if (objIvfTYNl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIvfTYNl);
        }
        return (IntegrityResultPayload) objIvfTYNl;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.paytm.network.CJRCommonNetworkCall] */
    public final Object uTIfLNK0(Context context, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, W7Cnq5 config, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Ref.IntRef intRef = new Ref.IntRef();
        if (Intrinsics.areEqual(str, "CLONE_APP_FOUND")) {
            IntegrityPayload integrityPayload = new IntegrityPayload(null, null, null, 7, null);
            integrityPayload.setDeviceRecognitionVerdict(CollectionsKt.emptyList());
            integrityPayload.setAppRecognitionVerdict("UNEVALUATED");
            byte b10 = 0 == true ? 1 : 0;
            byte b11 = 0 == true ? 1 : 0;
            byte b12 = 0 == true ? 1 : 0;
            IntegrityResultPayload integrityResultPayload = new IntegrityResultPayload(b11, b12, null, b10, null, 0L, false, false, 255, null);
            integrityResultPayload.setIntegrityInfo(new IntegrityInfo(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
            IntegrityInfo integrityInfo = integrityResultPayload.getIntegrityInfo();
            if (integrityInfo != null) {
                integrityInfo.setIntegrityCode("009");
            }
            integrityResultPayload.setIntegrityPayloadOnline(integrityPayload);
            vI3TfJlk.resumeWith(Result.m429constructorimpl(integrityResultPayload));
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("integrityToken", str);
            jSONObject.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, verticalId.name());
            jSONObject.put("deviceId", p497q7.LNd998w.rrOpSI(context));
            jSONObject.put("userId", p497q7.LNd998w.gOqrBax(context));
            jSONObject.put("appVersion", eszJ2B0a.uYRSwDm(context));
            jSONObject.put("expectedNonce", str2);
            jSONObject.put("expectedPackageName", context.getPackageName());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            AAnYcst listener = new AAnYcst(vI3TfJlk, intRef, config, objectRef);
            String body = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(listener, "responseHandler");
            Intrinsics.checkNotNullParameter(body, "body");
            String strAXYSYCVY = config.aXYSYCVY();
            HashMap headers = new HashMap();
            headers.put("Content-Type", "application/json");
            String url = String.valueOf(strAXYSYCVY);
            IntegrityResultPayload model = new IntegrityResultPayload(null, null, null, null, null, 0L, false, false, 255, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(headers, "headers");
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
            cJRCommonNetworkCallBuilder.setContext(context);
            cJRCommonNetworkCallBuilder.setUrl(url);
            cJRCommonNetworkCallBuilder.setRequestHeaders(headers);
            cJRCommonNetworkCallBuilder.setModel(model);
            cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
            cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(listener);
            cJRCommonNetworkCallBuilder.setScreenName("IntegritySdk");
            CJRCommonNetworkCallBuilder verticalId2 = cJRCommonNetworkCallBuilder.setVerticalId(verticalId);
            Intrinsics.checkNotNullExpressionValue(verticalId2, "with(...)");
            verticalId2.setType(CJRCommonNetworkCall.MethodType.POST);
            verticalId2.setRequestQueryParamsMap(new HashMap());
            verticalId2.setRequestBody(body);
            verticalId2.setDefaultParamsNeeded(false);
            verticalId2.setTimeOut(config.eszJ2B0a());
            verticalId2.setRetryCount(config.osx7Pl0E());
            verticalId2.setForceReceiveUiThread(false);
            ?? Build = verticalId2.build();
            objectRef.element = Build;
            if (Build != 0) {
                Build.performNetworkRequest();
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final String uYRSwDm(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            throw new IllegalStateException("Use this integrity ina package");
        } catch (Exception unused2) {
            return null;
        }
    }

    public final Object yxejkub(Context context, String str, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String unused = aXYSYCVY;
        Thread.currentThread().getName();
        Ref.IntRef intRef = new Ref.IntRef();
        VI3TfJlk vI3TfJlk2 = new VI3TfJlk();
        vI3TfJlk2.osx7Pl0E(new C2256RFQ3AA8(vI3TfJlk, vI3TfJlk2, intRef, context, str));
        W7Cnq5 w7Cnq5 = ivfTYNl;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            w7Cnq5 = null;
        }
        vI3TfJlk2.zDWsfFRp(context, w7Cnq5, str);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlinx.coroutines.IDClkQ0] */
    public static final void bsO5Vo(Context context, CJRCommonNetworkCall.VerticalId verticalId, MY3jR integrityResponseListener, boolean z10, long j10, int i10) {
        long jZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(integrityResponseListener, "integrityResponseListener");
        eszJ2B0a.eImdmIyv();
        String strName = verticalId.name();
        W7Cnq5 w7Cnq5 = ivfTYNl;
        W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            w7Cnq5 = null;
        }
        HicDZW.eLbhX59K("Vertical: " + strName + fsCaRAQgJwKsm.AciDEOE + w7Cnq5);
        NUIvmoc.dUI84();
        Ref.LongRef longRef = new Ref.LongRef();
        if (j10 == 0) {
            W7Cnq5 w7Cnq7 = ivfTYNl;
            if (w7Cnq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                w7Cnq6 = w7Cnq7;
            }
            jZDWsfFRp = w7Cnq6.zDWsfFRp();
        } else {
            jZDWsfFRp = j10;
        }
        longRef.element = jZDWsfFRp;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Lx1jI.zDWsfFRp(eLbhX59K, Q5YIo.aXYSYCVY(), null, new AliKj1I(z10, context, verticalId, i10, longRef, integrityResponseListener, objectRef, null), 2, null);
    }
}
