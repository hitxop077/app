package p586t6;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.VVpVRy;
import p617u6.AXWzg4r;
import p617u6.Bv3FS;
import p617u6.Gyx10a;
import p617u6.H8UuVVi;
import p617u6.Jg4Z0Io9;
import p617u6.JmXmcSi;
import p617u6.LNd998w;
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
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ CJRCommonNetworkCallBuilder dNE3s;
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Jg4Z0Io9 pz7TsV;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ JmXmcSi vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ Continuation zYD7SXW6;

        public AAnYcst(String str, Map map, String str2, Continuation continuation, long j10, Context context, JmXmcSi jmXmcSi, Jg4Z0Io9 jg4Z0Io9, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, String str3) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = str2;
            this.zYD7SXW6 = continuation;
            this.xINpNt2d = j10;
            this.fdmP9GD = context;
            this.vskcqLTQ = jmXmcSi;
            this.pz7TsV = jg4Z0Io9;
            this.dNE3s = cJRCommonNetworkCallBuilder;
            this.i2VlO = str3;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkParameterIsNotNull(networkCustomError, "networkCustomError");
            Continuation continuation = this.zYD7SXW6;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(networkCustomError)));
            com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD).aXYSYCVY(true, this.njNibPNp, this.xINpNt2d, String.valueOf(System.currentTimeMillis() - this.xINpNt2d), networkCustomError.getStatusCode());
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            RkdvoZ resultInfo;
            String code;
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.zYD7SXW6.resumeWith(Result.m429constructorimpl(ijrPaytmDataModel));
            com.paytm.paymentsettings.common.utils.MY3jR mY3jREszJ2B0a = com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD);
            String str = this.njNibPNp;
            long j10 = this.xINpNt2d;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.xINpNt2d);
            H8UuVVi body = ((XR9Xco) ijrPaytmDataModel).getBody();
            mY3jREszJ2B0a.aXYSYCVY(false, str, j10, strValueOf, (body == null || (resultInfo = body.getResultInfo()) == null || (code = resultInfo.getCode()) == null) ? 0 : Integer.parseInt(code));
        }
    }

    /* JADX INFO: renamed from: t6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2257MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ CJRCommonNetworkCallBuilder dNE3s;
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ U080F pz7TsV;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ SFMiYa vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ Continuation zYD7SXW6;

        public C2257MY3jR(String str, Map map, String str2, Continuation continuation, long j10, Context context, SFMiYa sFMiYa, U080F u080f, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, String str3) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = str2;
            this.zYD7SXW6 = continuation;
            this.xINpNt2d = j10;
            this.fdmP9GD = context;
            this.vskcqLTQ = sFMiYa;
            this.pz7TsV = u080f;
            this.dNE3s = cJRCommonNetworkCallBuilder;
            this.i2VlO = str3;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkParameterIsNotNull(networkCustomError, "networkCustomError");
            Continuation continuation = this.zYD7SXW6;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(networkCustomError)));
            com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD).aXYSYCVY(true, this.njNibPNp, this.xINpNt2d, String.valueOf(System.currentTimeMillis() - this.xINpNt2d), networkCustomError.getStatusCode());
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            O5Z56VT6 resultInfo;
            String code;
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.zYD7SXW6.resumeWith(Result.m429constructorimpl(ijrPaytmDataModel));
            com.paytm.paymentsettings.common.utils.MY3jR mY3jREszJ2B0a = com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD);
            String str = this.njNibPNp;
            long j10 = this.xINpNt2d;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.xINpNt2d);
            Gyx10a body = ((VI3TfJlk) ijrPaytmDataModel).getBody();
            mY3jREszJ2B0a.aXYSYCVY(true, str, j10, strValueOf, (body == null || (resultInfo = body.getResultInfo()) == null || (code = resultInfo.getCode()) == null) ? 0 : Integer.parseInt(code));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ CJRCommonNetworkCallBuilder dNE3s;
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String i2VlO;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ LNd998w pz7TsV;
        public final /* synthetic */ Map vo5p9AUA;
        public final /* synthetic */ p617u6.RFQ3AA8 vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ Continuation zYD7SXW6;

        public RFQ3AA8(String str, Map map, String str2, Continuation continuation, long j10, Context context, p617u6.RFQ3AA8 rfq3aa8, LNd998w lNd998w, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, String str3) {
            this.njNibPNp = str;
            this.vo5p9AUA = map;
            this.gmzPK = str2;
            this.zYD7SXW6 = continuation;
            this.xINpNt2d = j10;
            this.fdmP9GD = context;
            this.vskcqLTQ = rfq3aa8;
            this.pz7TsV = lNd998w;
            this.dNE3s = cJRCommonNetworkCallBuilder;
            this.i2VlO = str3;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkParameterIsNotNull(networkCustomError, "networkCustomError");
            Continuation continuation = this.zYD7SXW6;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(networkCustomError)));
            com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD).aXYSYCVY(true, this.njNibPNp, this.xINpNt2d, String.valueOf(System.currentTimeMillis() - this.xINpNt2d), networkCustomError.getStatusCode());
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Bv3FS resultInfo;
            String code;
            Intrinsics.checkParameterIsNotNull(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.zYD7SXW6.resumeWith(Result.m429constructorimpl(ijrPaytmDataModel));
            com.paytm.paymentsettings.common.utils.MY3jR mY3jREszJ2B0a = com.paytm.paymentsettings.common.utils.MY3jR.eszJ2B0a(this.fdmP9GD);
            String str = this.njNibPNp;
            long j10 = this.xINpNt2d;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.xINpNt2d);
            XbU7b body = ((N1vNRFSd) ijrPaytmDataModel).getBody();
            mY3jREszJ2B0a.aXYSYCVY(false, str, j10, strValueOf, (body == null || (resultInfo = body.getResultInfo()) == null || (code = resultInfo.getCode()) == null) ? 0 : Integer.parseInt(code));
        }
    }

    public static final Object aXYSYCVY(Context context, String str, JmXmcSi jmXmcSi, Jg4Z0Io9 jg4Z0Io9, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        TextUtils.isEmpty(VVpVRy.zDWsfFRp(context));
        String strQLLw0g = new com.google.gsonhtcfix.LNd998w().qLLw0g(new AXWzg4r(jg4Z0Io9, jmXmcSi));
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cJRCommonNetworkCallBuilder != null) {
            cJRCommonNetworkCallBuilder.setScreenName(str).setType(CJRCommonNetworkCall.MethodType.POST).setUrl("https://securegw.paytm.in/subscription/v3/edit").setRequestHeaders(map).setRequestBody(strQLLw0g.toString()).setModel(new XR9Xco(null, null, 3, null)).setPaytmCommonApiListener(new AAnYcst("https://securegw.paytm.in/subscription/v3/edit", map, strQLLw0g, safeContinuation, jCurrentTimeMillis, context, jmXmcSi, jg4Z0Io9, cJRCommonNetworkCallBuilder, str)).build().performNetworkRequest();
            Unit unit = Unit.INSTANCE;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static final Object eLbhX59K(Context context, String str, p617u6.RFQ3AA8 rfq3aa8, LNd998w lNd998w, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        TextUtils.isEmpty(VVpVRy.zDWsfFRp(context));
        String strQLLw0g = new com.google.gsonhtcfix.LNd998w().qLLw0g(new p617u6.AAnYcst(lNd998w, rfq3aa8));
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cJRCommonNetworkCallBuilder != null) {
            cJRCommonNetworkCallBuilder.setScreenName(str).setType(CJRCommonNetworkCall.MethodType.POST).setUrl("https://securegw.paytm.in/subscription/subscription/list/all ").setRequestHeaders(map).setRequestBody(strQLLw0g.toString()).setModel(new N1vNRFSd(null, null, 3, null)).setPaytmCommonApiListener(new RFQ3AA8("https://securegw.paytm.in/subscription/subscription/list/all ", map, strQLLw0g, safeContinuation, jCurrentTimeMillis, context, rfq3aa8, lNd998w, cJRCommonNetworkCallBuilder, str)).build().performNetworkRequest();
            Unit unit = Unit.INSTANCE;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static final Object eszJ2B0a(Context context, String str, SFMiYa sFMiYa, U080F u080f, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        TextUtils.isEmpty(VVpVRy.zDWsfFRp(context));
        String strQLLw0g = new com.google.gsonhtcfix.LNd998w().qLLw0g(new p617u6.VVpVRy(u080f, sFMiYa));
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cJRCommonNetworkCallBuilder != null) {
            cJRCommonNetworkCallBuilder.setScreenName(str).setType(CJRCommonNetworkCall.MethodType.POST).setUrl("https://securegw.paytm.in/subscription/v3/edit/authorize").setRequestHeaders(map).setRequestBody(strQLLw0g.toString()).setModel(new VI3TfJlk(null, null, 3, null)).setPaytmCommonApiListener(new C2257MY3jR("https://securegw.paytm.in/subscription/v3/edit/authorize", map, strQLLw0g, safeContinuation, jCurrentTimeMillis, context, sFMiYa, u080f, cJRCommonNetworkCallBuilder, str)).build().performNetworkRequest();
            Unit unit = Unit.INSTANCE;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
