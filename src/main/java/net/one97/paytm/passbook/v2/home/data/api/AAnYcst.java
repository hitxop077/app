package net.one97.paytm.passbook.v2.home.data.api;

import Ac.HicDZW;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.utility.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements net.one97.paytm.passbook.v2.home.data.api.MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ SFMiYa zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.data.api.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1795MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $appendFileFinderString;
            final /* synthetic */ SFMiYa $continuation;
            final /* synthetic */ IJRPaytmDataModel $response;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1795MY3jR(AAnYcst aAnYcst, String str, String str2, IJRPaytmDataModel iJRPaytmDataModel, SFMiYa sFMiYa, Continuation<? super C1795MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
                this.$url = str;
                this.$appendFileFinderString = str2;
                this.$response = iJRPaytmDataModel;
                this.$continuation = sFMiYa;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1795MY3jR(this.this$0, this.$url, this.$appendFileFinderString, this.$response, this.$continuation, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                    File file = new File(o0DWnU.ivfTYNl(this.this$0.eszJ2B0a, this.$url, this.$appendFileFinderString));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    NetworkResponse networkResponse = ((p537ri.MY3jR) this.$response).getNetworkResponse();
                    Map<String, String> map = networkResponse != null ? networkResponse.headers : null;
                    if (map != null && map.containsKey("Content-Encoding") && map.containsValue("gzip")) {
                        NetworkResponse networkResponse2 = ((p537ri.MY3jR) this.$response).getNetworkResponse();
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(networkResponse2 != null ? networkResponse2.data : null);
                        o0DWnU.eszJ2B0a(new GZIPInputStream(byteArrayInputStream), byteArrayOutputStream);
                        byteArrayInputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        FilesKt.writeBytes(file, byteArray);
                        SFMiYa sFMiYa = this.$continuation;
                        Result.Companion companion = Result.INSTANCE;
                        sFMiYa.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(new p537ri.MY3jR(file.getPath(), null))));
                    } else {
                        byte[] data = ((p537ri.MY3jR) this.$response).getNetworkResponse().data;
                        Intrinsics.checkNotNullExpressionValue(data, "data");
                        FilesKt.writeBytes(file, data);
                        SFMiYa sFMiYa2 = this.$continuation;
                        Result.Companion companion2 = Result.INSTANCE;
                        sFMiYa2.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(new p537ri.MY3jR(file.getPath(), null))));
                    }
                } catch (Exception e10) {
                    HicDZW.zDWsfFRp(e10);
                    SFMiYa sFMiYa3 = this.$continuation;
                    Result.Companion companion3 = Result.INSTANCE;
                    sFMiYa3.resumeWith(Result.m429constructorimpl(p597th.AAnYcst.zDWsfFRp.aXYSYCVY(new p537ri.MY3jR(null, e10.getMessage()))));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1795MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(String str, String str2, SFMiYa sFMiYa) {
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (iJRPaytmDataModel instanceof p537ri.MY3jR) {
                SFMiYa sFMiYa = this.zYD7SXW6;
                Result.Companion companion = Result.INSTANCE;
                th.AAnYcst.MY3jR mY3jR = p597th.AAnYcst.zDWsfFRp;
                if (networkCustomError == null) {
                    networkCustomError = new NetworkCustomError();
                }
                sFMiYa.resumeWith(Result.m429constructorimpl(mY3jR.eszJ2B0a(i10, iJRPaytmDataModel, networkCustomError)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof p537ri.MY3jR) {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a()), null, null, new C1795MY3jR(AAnYcst.this, this.vo5p9AUA, this.gmzPK, iJRPaytmDataModel, this.zYD7SXW6, null), 3, null);
            }
        }
    }

    public AAnYcst(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // net.one97.paytm.passbook.v2.home.data.api.MY3jR
    public Object eszJ2B0a(String str, String str2, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "text/plain");
        MY3jR mY3jR = new MY3jR(str, str2, vI3TfJlk);
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = Reflection.getOrCreateKotlinClass(AAnYcst.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        new p597th.RFQ3AA8(applicationContext, str, methodType, userFacing, simpleName, new p537ri.MY3jR(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), mY3jR).rtsRj(map).oZ7qYn();
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
