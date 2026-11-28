package net.one97.paytm.pluginupi.lite;

import Jj.UpiPluginLiteSyncApiResponse;
import Mj.UpiCredsAllowed;
import Mj.UpiLrnDetails;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UPILiteSDKInteractor {
    public static final String aXYSYCVY;
    public static final String dUI84;
    public static final String eLbhX59K;
    public static final UPILiteSDKInteractor eszJ2B0a;
    public static final String ivfTYNl;
    public static final Lazy jAM6dcNA;
    public static final Lazy mTWLV;
    public static boolean oZ7qYn;
    public static final String osx7Pl0E;
    public static final int oyaOvpOs;
    public static final Map q1ORKN;
    public static long qLLw0g;
    public static final Lazy rJCQt16;
    public static boolean rjljd6i;
    public static final Lazy rtsRj;
    public static final Map uTIfLNK0;
    public static final Lazy uYRSwDm;
    public static final Lazy yxejkub;
    public static final kotlinx.coroutines.QChIE25g zDWsfFRp;
    public static boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public AAnYcst(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                this.eszJ2B0a.invoke(null, UPILiteSDKInteractor.eszJ2B0a.asrpyB("List keys not found", XVd5q.eszJ2B0a.pv6OM()));
                return;
            }
            String strO2Yc6s8 = UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8();
            UpiPluginListKeysResponse upiPluginListKeysResponse = (UpiPluginListKeysResponse) sFMiYa;
            ListKeyServiceData respDetails = upiPluginListKeysResponse.getRespDetails();
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(strO2Yc6s8, "ListKeys found -> " + (respDetails != null ? respDetails.getServiceResponse() : null));
            Function2 function2 = this.eszJ2B0a;
            ListKeyServiceData respDetails2 = upiPluginListKeysResponse.getRespDetails();
            function2.invoke(respDetails2 != null ? respDetails2.getServiceResponse() : null, null);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8(), "ListKeys onError");
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements rk.W7Cnq5.LNd998w {
        public final /* synthetic */ Continuation eszJ2B0a;

        public Bv3FS(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // rk.W7Cnq5.LNd998w
        public final void eszJ2B0a(boolean z10) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(Boolean.valueOf(z10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements O5.AAnYcst {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ Ref.LongRef dUI84;
        public final /* synthetic */ PaytmActivity eLbhX59K;
        public final /* synthetic */ Ref.LongRef eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ Ref.LongRef osx7Pl0E;
        public final /* synthetic */ XbU7b q1ORKN;
        public final /* synthetic */ UpiLrnDetails qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ N1vNRFSd uTIfLNK0;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public GU39Hcg(Ref.LongRef longRef, long j10, PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, XbU7b xbU7b, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = longRef;
            this.aXYSYCVY = j10;
            this.eLbhX59K = paytmActivity;
            this.zDWsfFRp = verticalId;
            this.ivfTYNl = str;
            this.osx7Pl0E = longRef2;
            this.dUI84 = longRef3;
            this.oZ7qYn = str2;
            this.rjljd6i = str3;
            this.zPJpxWz = str4;
            this.qLLw0g = upiLrnDetails;
            this.q1ORKN = xbU7b;
            this.uTIfLNK0 = n1vNRFSd;
        }

        @Override // O5.AAnYcst
        public void onResult(Map result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.eszJ2B0a.element = System.currentTimeMillis() - this.aXYSYCVY;
            for (Map.Entry entry : result.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                    PaytmActivity paytmActivity = this.eLbhX59K;
                    CJRCommonNetworkCall.VerticalId verticalId = this.zDWsfFRp;
                    String str = this.ivfTYNl;
                    Ref.LongRef longRef = this.osx7Pl0E;
                    Ref.LongRef longRef2 = this.dUI84;
                    Ref.LongRef longRef3 = this.eszJ2B0a;
                    String str2 = this.oZ7qYn;
                    String str3 = this.rjljd6i;
                    String str4 = this.zPJpxWz;
                    UpiLrnDetails upiLrnDetails = this.qLLw0g;
                    XbU7b xbU7b = this.q1ORKN;
                    N1vNRFSd n1vNRFSd = this.uTIfLNK0;
                    UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                    String string = paytmActivity.getString(p363lp.GU39Hcg.upi_plugin_di_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    UPILiteSDKInteractor.pXVfQS(paytmActivity, verticalId, str, longRef, longRef2, longRef3, str2, str3, str4, upiLrnDetails, xbU7b, n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, ((M5.MY3jR) entry.getKey()).name()));
                    return;
                }
            }
            UPILiteSDKInteractor.cn2fu(this.eLbhX59K, this.oZ7qYn, this.osx7Pl0E, this.dUI84, this.eszJ2B0a, this.rjljd6i, this.zPJpxWz, this.zDWsfFRp, this.qLLw0g, this.q1ORKN);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements p675w5.LNd998w {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ Ref.LongRef dUI84;
        public final /* synthetic */ PaytmActivity eLbhX59K;
        public final /* synthetic */ Ref.LongRef eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ Ref.LongRef osx7Pl0E;
        public final /* synthetic */ XbU7b q1ORKN;
        public final /* synthetic */ UpiLrnDetails qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ N1vNRFSd uTIfLNK0;
        public final /* synthetic */ W7Cnq5 uYRSwDm;
        public final /* synthetic */ GU39Hcg yxejkub;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public HicDZW(Ref.LongRef longRef, long j10, PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, XbU7b xbU7b, N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = longRef;
            this.aXYSYCVY = j10;
            this.eLbhX59K = paytmActivity;
            this.zDWsfFRp = verticalId;
            this.ivfTYNl = str;
            this.osx7Pl0E = longRef2;
            this.dUI84 = longRef3;
            this.oZ7qYn = str2;
            this.rjljd6i = str3;
            this.zPJpxWz = str4;
            this.qLLw0g = upiLrnDetails;
            this.q1ORKN = xbU7b;
            this.uTIfLNK0 = n1vNRFSd;
            this.uYRSwDm = w7Cnq5;
            this.yxejkub = gU39Hcg;
        }

        @Override // p675w5.LNd998w
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            this.eszJ2B0a.element = System.currentTimeMillis() - this.aXYSYCVY;
            if (!z10) {
                UPILiteSDKInteractor.htsFy(this.eLbhX59K, this.uYRSwDm, this.zDWsfFRp, this.yxejkub, this.oZ7qYn, this.eszJ2B0a, this.osx7Pl0E, this.dUI84, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
                return;
            }
            PaytmActivity paytmActivity = this.eLbhX59K;
            CJRCommonNetworkCall.VerticalId verticalId = this.zDWsfFRp;
            String str = this.ivfTYNl;
            Ref.LongRef longRef = this.eszJ2B0a;
            Ref.LongRef longRef2 = this.osx7Pl0E;
            Ref.LongRef longRef3 = this.dUI84;
            String str2 = this.oZ7qYn;
            String str3 = this.rjljd6i;
            String str4 = this.zPJpxWz;
            UpiLrnDetails upiLrnDetails = this.qLLw0g;
            XbU7b xbU7b = this.q1ORKN;
            N1vNRFSd n1vNRFSd = this.uTIfLNK0;
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            String string = paytmActivity.getString(p363lp.GU39Hcg.upi_plugin_root_detected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UPILiteSDKInteractor.pXVfQS(paytmActivity, verticalId, str, longRef, longRef2, longRef3, str2, str3, str4, upiLrnDetails, xbU7b, n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, "ROOTED"));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ N1vNRFSd eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ PaytmActivity ivfTYNl;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ String uYRSwDm;
        public final /* synthetic */ UpiLrnDetails zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public JQAVH(int i10, String str, N1vNRFSd n1vNRFSd, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = n1vNRFSd;
            this.zDWsfFRp = upiLrnDetails;
            this.ivfTYNl = paytmActivity;
            this.osx7Pl0E = str2;
            this.dUI84 = str3;
            this.oZ7qYn = verticalId;
            this.rjljd6i = str4;
            this.zPJpxWz = str5;
            this.qLLw0g = str6;
            this.q1ORKN = str7;
            this.uTIfLNK0 = str8;
            this.uYRSwDm = str9;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UPILiteSDKInteractor.e13FQ6(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.eszJ2B0a - 1);
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            N1vNRFSd n1vNRFSd = this.eLbhX59K;
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            if (str == null) {
                str = "Device binding error";
            }
            p083ck.MY3jR.aXYSYCVY(n1vNRFSd, uPILiteSDKInteractor.asrpyB(str, "1006"), false, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ UpiLrnDetails osx7Pl0E;
        public final /* synthetic */ p083ck.MY3jR qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String zDWsfFRp;
        public final /* synthetic */ int zPJpxWz;

        public LNd998w(Activity activity, String str, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, String str5, String str6, String str7, int i10, p083ck.MY3jR mY3jR) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
            this.ivfTYNl = str4;
            this.osx7Pl0E = upiLrnDetails;
            this.dUI84 = str5;
            this.oZ7qYn = str6;
            this.rjljd6i = str7;
            this.zPJpxWz = i10;
            this.qLLw0g = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor.ixFdeR("getARQC() - inside getToken api call -> success()");
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn)) {
                uPILiteSDKInteractor.ixFdeR("getARQC() -inside getToken api call -> success() -> token is null or empty");
                p083ck.MY3jR.aXYSYCVY(this.qLLw0g, uPILiteSDKInteractor.asrpyB("token is null", XVd5q.eszJ2B0a.asrpyB()), false, 2, null);
                return;
            }
            uPILiteSDKInteractor.ixFdeR("getARQC() -inside getToken api call -> success() -> token generated");
            net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
            Activity activity = this.eszJ2B0a;
            String upiToken = ((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken();
            Intrinsics.checkNotNullExpressionValue(upiToken, "getUpiToken(...)");
            String str = this.aXYSYCVY;
            String str2 = this.eLbhX59K;
            String str3 = this.zDWsfFRp;
            String str4 = this.ivfTYNl;
            UpiLrnDetails upiLrnDetails = this.osx7Pl0E;
            String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
            Intrinsics.checkNotNull(accRefId);
            String lrn = this.osx7Pl0E.getLrn();
            Intrinsics.checkNotNull(lrn);
            String str5 = this.dUI84;
            Intrinsics.checkNotNull(str5);
            CLRemoteResultReceiver cLRemoteResultReceiverZgyCN88q = uPILiteSDKInteractor.zgyCN88q(str5, this.eszJ2B0a, this.oZ7qYn, this.aXYSYCVY, this.osx7Pl0E, this.eLbhX59K, this.ivfTYNl, this.zDWsfFRp, this.rjljd6i, this.zPJpxWz, this.qLLw0g);
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(this.oZ7qYn);
            ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(this.rjljd6i);
            String str6 = this.dUI84;
            Intrinsics.checkNotNull(str6);
            w7Cnq5.eszJ2B0a(activity, upiToken, str, str2, str3, str4, accRefId, lrn, cLRemoteResultReceiverZgyCN88q, arrayListArrayListOf, arrayListArrayListOf2, str6, this.osx7Pl0E.getUpiCredsAllowed());
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UPILiteSDKInteractor.eszJ2B0a.ixFdeR("getARQC() -inside getToken api call -> onError() api call failed");
            p083ck.MY3jR.aXYSYCVY(this.qLLw0g, n1vNRFSd, false, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UPILiteSDKInteractor.this.k85yoboL(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor$MY3jR, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/pluginupi/lite/UPILiteSDKInteractor$MY3jR;", "", "", "success", "", "data", "errorMessage", "errorCode", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Z", "getSuccess", "()Z", "aXYSYCVY", "Ljava/lang/String;", "getData", "eLbhX59K", "getErrorMessage", "zDWsfFRp", "getErrorCode", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Response {

        /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
        @SerializedName("data")
        private final String data;

        /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
        @SerializedName("errorMessage")
        private final String errorMessage;

        /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
        @SerializedName("success")
        private final boolean success;

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
        @SerializedName("errorCode")
        private final String errorCode;

        public Response() {
            this(false, null, null, null, 15, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return this.success == response.success && Intrinsics.areEqual(this.data, response.data) && Intrinsics.areEqual(this.errorMessage, response.errorMessage) && Intrinsics.areEqual(this.errorCode, response.errorCode);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.data;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.errorMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorCode;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Response(success=" + this.success + ", data=" + this.data + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ")";
        }

        public Response(boolean z10, String str, String str2, String str3) {
            this.success = z10;
            this.data = str;
            this.errorMessage = str2;
            this.errorCode = str3;
        }

        public /* synthetic */ Response(boolean z10, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements p083ck.MY3jR {
        public final /* synthetic */ Function2 aXYSYCVY;
        public final /* synthetic */ PaytmActivity eszJ2B0a;

        public N1vNRFSd(PaytmActivity paytmActivity, Function2 function2) {
            this.eszJ2B0a = paytmActivity;
            this.aXYSYCVY = function2;
        }

        @Override // p083ck.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10) {
            UPILiteSDKInteractor.zPJpxWz = false;
            UPILiteSDKInteractor.eszJ2B0a.nCkWf(this.eszJ2B0a, "ARQC Failed error message -> " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), "error_lite_txn");
            this.aXYSYCVY.invoke(null, n1vNRFSd);
        }

        @Override // p083ck.MY3jR
        public void onSuccess(String str) {
            String str2;
            List listSplit$default;
            UPILiteSDKInteractor.zPJpxWz = false;
            if (str != null) {
                try {
                    str2 = str;
                    try {
                        listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                    } catch (Exception unused) {
                        UPILiteSDKInteractor.eszJ2B0a.nCkWf(this.eszJ2B0a, "ARQC logging - exception in getting timestamp from ARQC success block", "error_lite_txn");
                    }
                } catch (Exception unused2) {
                    str2 = str;
                }
            } else {
                str2 = str;
                listSplit$default = null;
            }
            if (listSplit$default != null) {
                PaytmActivity paytmActivity = this.eszJ2B0a;
                String str3 = listSplit$default.size() > 1 ? (String) listSplit$default.get(listSplit$default.size() - 1) : null;
                if (str3 != null) {
                    UPILiteSDKInteractor.eszJ2B0a.nCkWf(paytmActivity, "ARQC generated with timestamp -> " + str3, "error_lite_txn");
                } else {
                    UPILiteSDKInteractor.eszJ2B0a.nCkWf(paytmActivity, "ARQC logging - timestamp is null in ARQC success block", "error_lite_txn");
                }
            }
            this.aXYSYCVY.invoke(str2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public RFQ3AA8(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn)) {
                this.eszJ2B0a.invoke(null, UPILiteSDKInteractor.eszJ2B0a.asrpyB("Token is null", XVd5q.eszJ2B0a.asrpyB()));
            } else {
                net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8(), "getToken success-> identity");
                this.eszJ2B0a.invoke(((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken(), null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8(), "getToken onError");
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public SFMiYa(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.aXYSYCVY(UPILiteSDKInteractor.eszJ2B0a.o2Yc6s8(), "Coroutine exception: " + th2.getMessage());
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(th2);
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            Context contextEszJ2B0a = mY3jR.eszJ2B0a();
            if (contextEszJ2B0a != null) {
                mY3jR.eLbhX59K().rtsRj(contextEszJ2B0a, "", "UPILiteSDKInteractor", "coroutineExceptionCrash", "Coroutine exception: " + th2.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ String $accRef;
        final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $lrn;
        final /* synthetic */ String $vpa;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p083ck.AAnYcst {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ Context eLbhX59K;
            public final /* synthetic */ Function2 eszJ2B0a;

            /* JADX INFO: renamed from: net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor$U080F$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1880MY3jR implements p083ck.AAnYcst {
                public final /* synthetic */ Context aXYSYCVY;
                public final /* synthetic */ Function2 eLbhX59K;
                public final /* synthetic */ String eszJ2B0a;

                public C1880MY3jR(String str, Context context, Function2 function2) {
                    this.eszJ2B0a = str;
                    this.aXYSYCVY = context;
                    this.eLbhX59K = function2;
                }

                @Override // p083ck.AAnYcst
                public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                    UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                    uPILiteSDKInteractor.ixFdeR("inside syncLiteCheckStatus api call  -> success()");
                    if (sFMiYa instanceof UpiPluginLiteSyncApiResponse) {
                        uPILiteSDKInteractor.yeAakhkZ(this.eszJ2B0a);
                        UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = (UpiPluginLiteSyncApiResponse) sFMiYa;
                        if (upiPluginLiteSyncApiResponse.getDeregisteredArpc()) {
                            uPILiteSDKInteractor.ixFdeR("deregister case -> sync lite remotely");
                            uPILiteSDKInteractor.pe41HzYS(this.aXYSYCVY, this.eszJ2B0a);
                            this.eLbhX59K.invoke(Boolean.FALSE, uPILiteSDKInteractor.asrpyB("user is deregistered", XVd5q.eszJ2B0a.yRhi0ouT()));
                        } else {
                            uPILiteSDKInteractor.ixFdeR("sync lite remotely - successful -> now doing sync lite using npci");
                            boolean zIQJlO = uPILiteSDKInteractor.iQJlO(this.aXYSYCVY, this.eszJ2B0a, upiPluginLiteSyncApiResponse.getArpc());
                            this.eLbhX59K.invoke(Boolean.valueOf(zIQJlO), zIQJlO ? null : uPILiteSDKInteractor.asrpyB("Lite Sync failed from NPCI", XVd5q.eszJ2B0a.nZaGFW()));
                        }
                    }
                }

                @Override // p083ck.AAnYcst
                public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                    this.eLbhX59K.invoke(Boolean.FALSE, n1vNRFSd);
                }
            }

            public MY3jR(Function2 function2, String str, Context context) {
                this.eszJ2B0a = function2;
                this.aXYSYCVY = str;
                this.eLbhX59K = context;
            }

            @Override // p083ck.AAnYcst
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                uPILiteSDKInteractor.ixFdeR("syncUpiLite api call - inside success()");
                UpiPluginLiteSyncApiResponse upiPluginLiteSyncApiResponse = sFMiYa != null ? (UpiPluginLiteSyncApiResponse) sFMiYa : null;
                if (upiPluginLiteSyncApiResponse == null || upiPluginLiteSyncApiResponse.getRequestId().length() == 0) {
                    this.eszJ2B0a.invoke(Boolean.FALSE, uPILiteSDKInteractor.asrpyB("request id is empty", XVd5q.eszJ2B0a.sgCXktTD()));
                } else {
                    uPILiteSDKInteractor.ixFdeR("starting syncLiteCheckStatus api call");
                    uPILiteSDKInteractor.bJd1xA().ivfTYNl(new C1880MY3jR(this.aXYSYCVY, this.eLbhX59K, this.eszJ2B0a), upiPluginLiteSyncApiResponse.getRequestId());
                }
            }

            @Override // p083ck.AAnYcst
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                String alertMessage;
                Function2 function2 = this.eszJ2B0a;
                Boolean bool = Boolean.FALSE;
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getAlertMessage()) == null) {
                    alertMessage = "";
                }
                function2.invoke(bool, uPILiteSDKInteractor.asrpyB(alertMessage, XVd5q.eszJ2B0a.gbFHS2()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public U080F(String str, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, String str2, String str3, Context context, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$accRef = str;
            this.$callback = function2;
            this.$lrn = str2;
            this.$vpa = str3;
            this.$context = context;
        }

        private static final void invokeSuspend$bindingSuccess(String str, String str2, String str3, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, Context context) {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor.yeAakhkZ(str);
            uPILiteSDKInteractor.ixFdeR("starting syncUpiLite api call");
            uPILiteSDKInteractor.bJd1xA().osx7Pl0E(new MY3jR(function2, str, context), str2, str3, uPILiteSDKInteractor.o2Yc6s8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Function2 function2, String str, String str2, String str3, Context context, boolean z10) {
            if (z10) {
                invokeSuspend$bindingSuccess(str, str2, str3, function2, context);
            } else {
                function2.invoke(Boolean.FALSE, UPILiteSDKInteractor.eszJ2B0a.asrpyB("lite not binded", XVd5q.eszJ2B0a.pIeOLUO0()));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new U080F(this.$accRef, this.$callback, this.$lrn, this.$vpa, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor.ixFdeR("started syncLiteRemotely()");
            final String str = this.$accRef;
            final Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
            final String str2 = this.$lrn;
            final String str3 = this.$vpa;
            final Context context = this.$context;
            uPILiteSDKInteractor.rxiMtKDl(str, new Function1() { // from class: net.one97.paytm.pluginupi.lite.RNKsLmd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UPILiteSDKInteractor.U080F.invokeSuspend$lambda$0(function2, str, str2, str3, context, ((Boolean) obj2).booleanValue());
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function2 eszJ2B0a;

        public VVpVRy(Function2 function2) {
            this.eszJ2B0a = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa instanceof Jj.GU39Hcg) {
                this.eszJ2B0a.invoke(((Jj.GU39Hcg) sFMiYa).getRespXML(), null);
                return;
            }
            Function2 function2 = this.eszJ2B0a;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage("Xml payload for register not received");
            Unit unit = Unit.INSTANCE;
            function2.invoke(null, n1vNRFSd);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a.invoke(null, n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements p675w5.MY3jR {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ Ref.LongRef dUI84;
        public final /* synthetic */ PaytmActivity eLbhX59K;
        public final /* synthetic */ Ref.LongRef eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ Ref.LongRef osx7Pl0E;
        public final /* synthetic */ XbU7b q1ORKN;
        public final /* synthetic */ UpiLrnDetails qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ N1vNRFSd uTIfLNK0;
        public final /* synthetic */ GU39Hcg uYRSwDm;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public W7Cnq5(Ref.LongRef longRef, long j10, PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, XbU7b xbU7b, N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = longRef;
            this.aXYSYCVY = j10;
            this.eLbhX59K = paytmActivity;
            this.zDWsfFRp = verticalId;
            this.ivfTYNl = str;
            this.osx7Pl0E = longRef2;
            this.dUI84 = longRef3;
            this.oZ7qYn = str2;
            this.rjljd6i = str3;
            this.zPJpxWz = str4;
            this.qLLw0g = upiLrnDetails;
            this.q1ORKN = xbU7b;
            this.uTIfLNK0 = n1vNRFSd;
            this.uYRSwDm = gU39Hcg;
        }

        @Override // p675w5.MY3jR
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            this.eszJ2B0a.element = System.currentTimeMillis() - this.aXYSYCVY;
            if (!z10) {
                UPILiteSDKInteractor.akPTh9t(this.zDWsfFRp, this.eLbhX59K, this.uYRSwDm, this.oZ7qYn, this.osx7Pl0E, this.eszJ2B0a, this.dUI84, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
                return;
            }
            PaytmActivity paytmActivity = this.eLbhX59K;
            CJRCommonNetworkCall.VerticalId verticalId = this.zDWsfFRp;
            String str = this.ivfTYNl;
            Ref.LongRef longRef = this.osx7Pl0E;
            Ref.LongRef longRef2 = this.eszJ2B0a;
            Ref.LongRef longRef3 = this.dUI84;
            String str2 = this.oZ7qYn;
            String str3 = this.rjljd6i;
            String str4 = this.zPJpxWz;
            UpiLrnDetails upiLrnDetails = this.qLLw0g;
            XbU7b xbU7b = this.q1ORKN;
            N1vNRFSd n1vNRFSd = this.uTIfLNK0;
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            String string = paytmActivity.getString(p363lp.GU39Hcg.upi_plugin_di_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UPILiteSDKInteractor.pXVfQS(paytmActivity, verticalId, str, longRef, longRef2, longRef3, str2, str3, str4, upiLrnDetails, xbU7b, n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, "EMULATOR"));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ PaytmActivity aXYSYCVY;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ UpiLrnDetails eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ String q1ORKN;
        public final /* synthetic */ String qLLw0g;
        public final /* synthetic */ String rjljd6i;
        public final /* synthetic */ String uTIfLNK0;
        public final /* synthetic */ N1vNRFSd zDWsfFRp;
        public final /* synthetic */ String zPJpxWz;

        public XbU7b(UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, N1vNRFSd n1vNRFSd, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.eszJ2B0a = upiLrnDetails;
            this.aXYSYCVY = paytmActivity;
            this.eLbhX59K = str;
            this.zDWsfFRp = n1vNRFSd;
            this.ivfTYNl = str2;
            this.osx7Pl0E = str3;
            this.dUI84 = verticalId;
            this.oZ7qYn = str4;
            this.rjljd6i = str5;
            this.zPJpxWz = str6;
            this.qLLw0g = str7;
            this.q1ORKN = str8;
            this.uTIfLNK0 = str9;
        }

        public static final Unit ivfTYNl(PaytmActivity paytmActivity, N1vNRFSd n1vNRFSd, String str, UpiLrnDetails upiLrnDetails, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
            UPILiteSDKInteractor.zPJpxWz = true;
            if (z10) {
                UPILiteSDKInteractor.eszJ2B0a.ixFdeR("lite binding successful - start token flow now");
                UPILiteSDKInteractor.e13FQ6(str, n1vNRFSd, upiLrnDetails, paytmActivity, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, 1);
            } else {
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                uPILiteSDKInteractor.nCkWf(paytmActivity, "ARQC - Failed to bind lite", "error_lite_txn");
                String string = paytmActivity.getString(p363lp.GU39Hcg.upi_lite_arqc_failed_to_bind_lite);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                p083ck.MY3jR.aXYSYCVY(n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, XVd5q.eszJ2B0a.pIeOLUO0()), false, 2, null);
            }
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(final PaytmActivity paytmActivity, final String str, final N1vNRFSd n1vNRFSd, final UpiLrnDetails upiLrnDetails, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, boolean z10) {
            if (z10) {
                UPILiteSDKInteractor.e13FQ6(str, n1vNRFSd, upiLrnDetails, paytmActivity, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, 1);
            } else {
                UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                uPILiteSDKInteractor.nCkWf(paytmActivity, "ARQC - lite is not binded performing create lrn", "error_lite_txn");
                UPILiteSDKInteractor.zPJpxWz = false;
                uPILiteSDKInteractor.rD35B(paytmActivity, new Function2() { // from class: net.one97.paytm.pluginupi.lite.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UPILiteSDKInteractor.XbU7b.ivfTYNl(paytmActivity, n1vNRFSd, str, upiLrnDetails, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            UPILiteSDKInteractor.zPJpxWz = true;
            UPILiteSDKInteractor.qLLw0g = System.currentTimeMillis();
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            UpiLrnDetails upiLrnDetails = this.eszJ2B0a;
            String accRefId = upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null;
            Intrinsics.checkNotNull(accRefId);
            final PaytmActivity paytmActivity = this.aXYSYCVY;
            final String str = this.eLbhX59K;
            final N1vNRFSd n1vNRFSd = this.zDWsfFRp;
            final UpiLrnDetails upiLrnDetails2 = this.eszJ2B0a;
            final String str2 = this.ivfTYNl;
            final String str3 = this.osx7Pl0E;
            final CJRCommonNetworkCall.VerticalId verticalId = this.dUI84;
            final String str4 = this.oZ7qYn;
            final String str5 = this.rjljd6i;
            final String str6 = this.zPJpxWz;
            final String str7 = this.qLLw0g;
            final String str8 = this.q1ORKN;
            final String str9 = this.uTIfLNK0;
            uPILiteSDKInteractor.rxiMtKDl(accRefId, new Function1() { // from class: net.one97.paytm.pluginupi.lite.EY5bX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UPILiteSDKInteractor.XbU7b.zDWsfFRp(paytmActivity, str, n1vNRFSd, upiLrnDetails2, str2, str3, verticalId, str4, str5, str6, str7, str8, str9, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
            uPILiteSDKInteractor.nCkWf(this.aXYSYCVY, "ARQC - device binding failed", "error_lite_txn");
            N1vNRFSd n1vNRFSd = this.zDWsfFRp;
            String string = this.aXYSYCVY.getString(p363lp.GU39Hcg.upi_lite_arqc_device_binding_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p083ck.MY3jR.aXYSYCVY(n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, XVd5q.eszJ2B0a.ajI4U()), false, 2, null);
        }
    }

    static {
        UPILiteSDKInteractor uPILiteSDKInteractor = new UPILiteSDKInteractor();
        eszJ2B0a = uPILiteSDKInteractor;
        aXYSYCVY = "CL_LIB";
        eLbhX59K = "LITE";
        zDWsfFRp = new SFMiYa(kotlinx.coroutines.QChIE25g.mK94T);
        ivfTYNl = Reflection.getOrCreateKotlinClass(UPILiteSDKInteractor.class).getSimpleName();
        osx7Pl0E = "credBlocks";
        dUI84 = AddMoneyConstants.THIRD_PARTY_ERROR;
        oZ7qYn = true;
        qLLw0g = -1L;
        q1ORKN = new LinkedHashMap();
        uTIfLNK0 = new LinkedHashMap();
        uYRSwDm = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.leZeY();
            }
        });
        yxejkub = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.g6RGH0();
            }
        });
        uPILiteSDKInteractor.r5PETn().z3luKc(new rk.W7Cnq5.LNd998w() { // from class: net.one97.paytm.pluginupi.lite.LksRT6
            @Override // rk.W7Cnq5.LNd998w
            public final void eszJ2B0a(boolean z10) {
                UPILiteSDKInteractor.eTQUrp(z10);
            }
        });
        mTWLV = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.m7KrVcu();
            }
        });
        rJCQt16 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.fJF5ikJ();
            }
        });
        jAM6dcNA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.qTUhfZ();
            }
        });
        rtsRj = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UPILiteSDKInteractor.tF6en9aP();
            }
        });
        oyaOvpOs = 8;
    }

    public static final Unit ajI4U(int i10, UpiLrnDetails upiLrnDetails, PaytmActivity paytmActivity, String str, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, JQAVH jqavh, N1vNRFSd n1vNRFSd, String str4, String str5, String str6, String str7, String str8, String str9, String str10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
        if (n1vNRFSd2 != null || str10 == null) {
            UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
            uPILiteSDKInteractor.ixFdeR("token api call error -> " + n1vNRFSd2 + " | retryCount -> " + i10);
            if (!Intrinsics.areEqual(n1vNRFSd2 != null ? n1vNRFSd2.getmErrorCode() : null, "1006") || i10 <= 0) {
                p083ck.MY3jR.aXYSYCVY(n1vNRFSd, n1vNRFSd2, false, 2, null);
            } else {
                uPILiteSDKInteractor.ixFdeR("starting device binding flow in token api call flow");
                UpiPluginAuthHelper.eszJ2B0a.z3luKc(paytmActivity, str, str2, (400 & 8) != 0 ? null : str3, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : true, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null, jqavh);
            }
        } else {
            eszJ2B0a.ixFdeR("token api call -> success() -> startCLFlow()");
            supclA(upiLrnDetails, n1vNRFSd, paytmActivity, str4, str5, str6, str7, str8, str9, str10);
        }
        return Unit.INSTANCE;
    }

    public static final void akPTh9t(CJRCommonNetworkCall.VerticalId verticalId, final PaytmActivity paytmActivity, final GU39Hcg gU39Hcg, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, UpiLrnDetails upiLrnDetails, XbU7b xbU7b) {
        String[] strArrGGesuy64 = UpiGTMLoader.pv6OM().gGesuy64();
        Intrinsics.checkNotNullExpressionValue(strArrGGesuy64, "getIntegrityEnabledVerticals(...)");
        if (!ArraysKt.contains(strArrGGesuy64, verticalId.value)) {
            cn2fu(paytmActivity, str, longRef, longRef2, longRef3, str2, str3, verticalId, upiLrnDetails, xbU7b);
        } else {
            final List listSMxPLer = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(paytmActivity);
            paytmActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    UPILiteSDKInteractor.oqgjooY(paytmActivity, listSMxPLer, gU39Hcg);
                }
            });
        }
    }

    public static final void baBvqf(final PaytmActivity paytmActivity, final CJRCommonNetworkCall.VerticalId verticalId, final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final String str, final N1vNRFSd n1vNRFSd2, final String str2, final Ref.LongRef longRef, final Ref.LongRef longRef2, final Ref.LongRef longRef3, final String str3, final String str4, final UpiLrnDetails upiLrnDetails, final XbU7b xbU7b, final String str5, final String str6, final String str7, final String str8) {
        paytmActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.U080F
            @Override // java.lang.Runnable
            public final void run() {
                UPILiteSDKInteractor.oFBLnx7(paytmActivity, verticalId, n1vNRFSd, str, str5, str6, str7, str8, n1vNRFSd2, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b);
            }
        });
    }

    public static final Unit cNOKsX(final Function2 function2, final UpiLrnDetails upiLrnDetails, final String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd != null) {
            function2.invoke(null, n1vNRFSd);
            return Unit.INSTANCE;
        }
        if (str == null || str.length() == 0) {
            function2.invoke(null, eszJ2B0a.asrpyB("List keys is null or empty", XVd5q.eszJ2B0a.ajI4U()));
            return Unit.INSTANCE;
        }
        jNLC3lHE(eszJ2B0a, null, new Function2() { // from class: net.one97.paytm.pluginupi.lite.GMtmhHQ
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UPILiteSDKInteractor.u4hrVG5i(function2, str, upiLrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final void cn2fu(final PaytmActivity paytmActivity, final String str, final Ref.LongRef longRef, final Ref.LongRef longRef2, final Ref.LongRef longRef3, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final UpiLrnDetails upiLrnDetails, final XbU7b xbU7b) {
        paytmActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                UPILiteSDKInteractor.qCP0O(paytmActivity, str, longRef, longRef2, longRef3, str2, str3, verticalId, upiLrnDetails, xbU7b);
            }
        });
    }

    public static /* synthetic */ Pair dSqtT(UPILiteSDKInteractor uPILiteSDKInteractor, UpiLrnDetails upiLrnDetails, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        if ((i10 & 8) != 0) {
            z12 = true;
        }
        if ((i10 & 16) != 0) {
            z13 = true;
        }
        return uPILiteSDKInteractor.tLvuDX9(upiLrnDetails, z10, z11, z12, z13);
    }

    public static final void dhljW(PaytmActivity paytmActivity, HicDZW hicDZW, W7Cnq5 w7Cnq5, CJRCommonNetworkCall.VerticalId verticalId, GU39Hcg gU39Hcg, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, UpiLrnDetails upiLrnDetails, XbU7b xbU7b) {
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "root_check")) {
            p585t5.AAnYcst.eszJ2B0a.rJCQt16(net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.jdF33N(), hicDZW);
        } else {
            htsFy(paytmActivity, w7Cnq5, verticalId, gU39Hcg, str, longRef, longRef2, longRef3, str2, str3, upiLrnDetails, xbU7b);
        }
    }

    public static final void e13FQ6(final String str, final N1vNRFSd n1vNRFSd, final UpiLrnDetails upiLrnDetails, final PaytmActivity paytmActivity, final String str2, final String str3, final CJRCommonNetworkCall.VerticalId verticalId, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final int i10) {
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        uPILiteSDKInteractor.ixFdeR("starting token api call");
        final JQAVH jqavh = new JQAVH(i10, str, n1vNRFSd, upiLrnDetails, paytmActivity, str2, str3, verticalId, str4, str5, str6, str7, str8, str9);
        uPILiteSDKInteractor.bzHsCEa(str, new Function2() { // from class: net.one97.paytm.pluginupi.lite.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UPILiteSDKInteractor.ajI4U(i10, upiLrnDetails, paytmActivity, str2, str3, str, verticalId, jqavh, n1vNRFSd, str4, str5, str6, str7, str8, str9, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        });
    }

    public static final void eTQUrp(boolean z10) {
        oZ7qYn = z10;
        eszJ2B0a.ixFdeR("isUpiLiteSupported init from npci service done -> " + z10);
    }

    public static final p630uk.AAnYcst fJF5ikJ() {
        return Vj.MY3jR.rjljd6i(null, eszJ2B0a.r5PETn());
    }

    public static final p539rk.W7Cnq5 g6RGH0() {
        return Vj.MY3jR.aXYSYCVY(null, null);
    }

    public static final Unit gGesuy64(Boolean bool, final Function1 function1, boolean z10, final Activity activity, final JsonObject jsonObject, boolean z11) {
        if (!z11 && !bool.booleanValue()) {
            function1.invoke(eszJ2B0a.pjLCAo(new Response(false, null, "lite is not binded and enforce binding flag is also off", "INT-114", 2, null)));
        } else if (z11 || !bool.booleanValue()) {
            UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
            String strCSo0B = uPILiteSDKInteractor.cSo0B(uPILiteSDKInteractor.owktvLvb(jsonObject, "accRef"));
            function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(strCSo0B != null, strCSo0B, strCSo0B == null ? "CL library issue" : null, strCSo0B == null ? "INT-113" : null)));
        } else {
            if (!z10) {
                function1.invoke(eszJ2B0a.pjLCAo(new Response(false, null, "lite binding failed, already tried binding once", "INT-114", 2, null)));
                return Unit.INSTANCE;
            }
            eszJ2B0a.rD35B(activity, new Function2() { // from class: net.one97.paytm.pluginupi.lite.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.jwHWK(jsonObject, activity, function1, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void gOqrBax(UPILiteSDKInteractor uPILiteSDKInteractor, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        uPILiteSDKInteractor.yiLiUsMh(str, function2);
    }

    public static final Unit gbFHS2(N1vNRFSd n1vNRFSd, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2, String str2) {
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        String str3 = n1vNRFSd2.getmErrorCode();
        Intrinsics.checkNotNullExpressionValue(str3, "getmErrorCode(...)");
        n1vNRFSd.eszJ2B0a(uPILiteSDKInteractor.asrpyB(str, str3), true);
        return Unit.INSTANCE;
    }

    public static final Unit h50zL1N(Function2 function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        function2.invoke(Boolean.valueOf(z10), n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final void htsFy(PaytmActivity paytmActivity, W7Cnq5 w7Cnq5, CJRCommonNetworkCall.VerticalId verticalId, GU39Hcg gU39Hcg, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, UpiLrnDetails upiLrnDetails, XbU7b xbU7b) {
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "emulator_check")) {
            p585t5.AAnYcst.eszJ2B0a.uYRSwDm(net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.oyaOvpOs(), w7Cnq5);
        } else {
            akPTh9t(verticalId, paytmActivity, gU39Hcg, str, longRef, longRef2, longRef3, str2, str3, upiLrnDetails, xbU7b);
        }
    }

    public static final Unit iQPti(final Function1 function1, JsonObject jsonObject, final PaytmActivity paytmActivity, Pair it2) {
        String str;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!((Boolean) it2.getFirst()).booleanValue()) {
            function1.invoke(it2.getSecond());
            return Unit.INSTANCE;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        String strOwktvLvb = uPILiteSDKInteractor.owktvLvb(jsonObject, "amount");
        Double doubleOrNull = strOwktvLvb != null ? StringsKt.toDoubleOrNull(strOwktvLvb) : null;
        if (doubleOrNull == null) {
            function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(false, null, "Invalid amount passed, unable to parse it -> " + uPILiteSDKInteractor.owktvLvb(jsonObject, "amount"), "INT-111", 2, null)));
            return Unit.INSTANCE;
        }
        String strCSo0B = uPILiteSDKInteractor.cSo0B(uPILiteSDKInteractor.owktvLvb(jsonObject, "accRef"));
        Double doubleOrNull2 = strCSo0B != null ? StringsKt.toDoubleOrNull(strCSo0B) : null;
        if (doubleOrNull2 == null || doubleOrNull.doubleValue() > doubleOrNull2.doubleValue()) {
            if (doubleOrNull2 == null) {
                str = "unable to fetch balance";
            } else {
                str = "avaiable balance -> " + doubleOrNull2 + " | is lower then request amount -> " + doubleOrNull;
            }
            function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(false, null, str, doubleOrNull2 == null ? "INT-113" : "INT-112", 2, null)));
            return Unit.INSTANCE;
        }
        String strOwktvLvb2 = uPILiteSDKInteractor.owktvLvb(jsonObject, "txnId");
        final String strFIz14cTt = (strOwktvLvb2 == null || strOwktvLvb2.length() == 0) ? net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt() : uPILiteSDKInteractor.owktvLvb(jsonObject, "txnId");
        Intrinsics.checkNotNull(strFIz14cTt);
        String strOwktvLvb3 = uPILiteSDKInteractor.owktvLvb(jsonObject, "amount");
        Intrinsics.checkNotNull(strOwktvLvb3);
        String string = jsonObject.getAsJsonObject(SDKConstants.LRN_BLOCK).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        UpiLrnDetails upiLrnDetailsK3b39g5 = uPILiteSDKInteractor.k3b39g5(string);
        String strOwktvLvb4 = uPILiteSDKInteractor.owktvLvb(jsonObject, SDKConstants.PAYEE_VPA);
        Intrinsics.checkNotNull(strOwktvLvb4);
        String strOwktvLvb5 = uPILiteSDKInteractor.owktvLvb(jsonObject, "payeeName");
        Intrinsics.checkNotNull(strOwktvLvb5);
        String strOwktvLvb6 = uPILiteSDKInteractor.owktvLvb(jsonObject, SDKConstants.PAYER_VPA);
        Intrinsics.checkNotNull(strOwktvLvb6);
        String strOwktvLvb7 = uPILiteSDKInteractor.owktvLvb(jsonObject, "txnType");
        Intrinsics.checkNotNull(strOwktvLvb7);
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        String str2 = eLbhX59K;
        String str3 = ivfTYNl;
        if (str3 == null) {
            str3 = "";
        }
        uPILiteSDKInteractor.wZvYQ(paytmActivity, strFIz14cTt, strOwktvLvb3, upiLrnDetailsK3b39g5, strOwktvLvb4, strOwktvLvb5, strOwktvLvb6, strOwktvLvb7, "", verticalId, str2, str3, new Function2() { // from class: net.one97.paytm.pluginupi.lite.Lx1jI
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UPILiteSDKInteractor.rCZ0V(function1, strFIz14cTt, paytmActivity, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void jNLC3lHE(UPILiteSDKInteractor uPILiteSDKInteractor, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        uPILiteSDKInteractor.bzHsCEa(str, function2);
    }

    public static final void jQ1un5PA(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(z10));
    }

    public static final Unit jwHWK(JsonObject jsonObject, Activity activity, Function1 function1, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (z10) {
            eszJ2B0a.nZaGFW(jsonObject, activity, false, function1);
        } else {
            function1.invoke(eszJ2B0a.pjLCAo(new Response(false, null, "lite binding failed", "INT-114", 2, null)));
        }
        return Unit.INSTANCE;
    }

    public static final Zj.GU39Hcg leZeY() {
        return Zj.GU39Hcg.ivfTYNl.eszJ2B0a();
    }

    public static final net.one97.paytm.pluginupi.common.repository.N1vNRFSd m7KrVcu() {
        return Vj.MY3jR.zDWsfFRp(null, eszJ2B0a.r5PETn());
    }

    public static final void oFBLnx7(PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str, String str2, final String str3, String str4, String str5, final N1vNRFSd n1vNRFSd2, String str6, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str7, String str8, UpiLrnDetails upiLrnDetails, XbU7b xbU7b) {
        if (paytmActivity.isFinishing() || paytmActivity.isDestroyed()) {
            cn2fu(paytmActivity, str6, longRef, longRef2, longRef3, str7, str8, verticalId, upiLrnDetails, xbU7b);
            return;
        }
        uTIfLNK0.put(verticalId.value, n1vNRFSd.getmErrorCode() + "," + System.currentTimeMillis());
        if (str != null) {
            Map map = q1ORKN;
            String str9 = n1vNRFSd.getmErrorCode();
            Intrinsics.checkNotNullExpressionValue(str9, "getmErrorCode(...)");
        }
        Tj.RFQ3AA8 rfq3aa8 = new Tj.RFQ3AA8();
        rfq3aa8.zECWbFJ(str2);
        rfq3aa8.tGEOvI2(str3);
        rfq3aa8.oBgel(str4);
        rfq3aa8.kizXFy(str5);
        rfq3aa8.show(paytmActivity.getSupportFragmentManager(), "DuringCallPaymentWarningDialogFragment");
        rfq3aa8.zQo6G(new Function1() { // from class: net.one97.paytm.pluginupi.lite.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPILiteSDKInteractor.gbFHS2(n1vNRFSd2, str3, n1vNRFSd, (String) obj);
            }
        });
    }

    public static final Unit oG3PNj(final Function1 function1, final JsonObject jsonObject, final boolean z10, final Activity activity, Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!((Boolean) it2.getFirst()).booleanValue()) {
            function1.invoke(it2.getSecond());
            return Unit.INSTANCE;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        final Boolean boolSVizei = uPILiteSDKInteractor.sVizei(jsonObject, "enforceBinding");
        if (boolSVizei != null) {
            uPILiteSDKInteractor.rxiMtKDl(uPILiteSDKInteractor.owktvLvb(jsonObject, "accRef"), new Function1() { // from class: net.one97.paytm.pluginupi.lite.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UPILiteSDKInteractor.gGesuy64(boolSVizei, function1, z10, activity, jsonObject, ((Boolean) obj).booleanValue());
                }
            });
            return Unit.INSTANCE;
        }
        function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(false, null, "unable to parse value of enforce binding", "INT-111", 2, null)));
        return Unit.INSTANCE;
    }

    public static final void oqgjooY(PaytmActivity paytmActivity, List list, GU39Hcg gU39Hcg) {
        DeviceIntegrityObserver.INSTANCE.init(paytmActivity, list).getDeviceIntegrityStatus((List<? extends M5.MY3jR>) list, gU39Hcg);
    }

    public static final Unit pIeOLUO0(final Function2 function2, final UpiLrnDetails upiLrnDetails, boolean z10, String str) {
        if (z10) {
            gOqrBax(eszJ2B0a, null, new Function2() { // from class: net.one97.paytm.pluginupi.lite.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.cNOKsX(function2, upiLrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            }, 1, null);
            return Unit.INSTANCE;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        if (str == null) {
            str = "1006";
        }
        function2.invoke(null, uPILiteSDKInteractor.asrpyB(str, "1006"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:81:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:82:0x03be  */
    /* JADX WARN: Code duplicated, block: B:86:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:89:0x03f0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void pXVfQS(PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, String str4, UpiLrnDetails upiLrnDetails, XbU7b xbU7b, N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2) {
        String str5;
        CJRCommonNetworkCall.VerticalId verticalId2;
        Ref.LongRef longRef4;
        Ref.LongRef longRef5;
        Ref.LongRef longRef6;
        long j10;
        String strFk0tr;
        long j11;
        String strFk0tr2;
        List listSplit$default;
        String str6;
        List listSplit$default2;
        int iNZaGFW = UpiGTMLoader.pv6OM().nZaGFW();
        if (CollectionsKt.listOf((Object[]) new String[]{"ACTIVE_SCREEN_RECORDING", "ACTIVE_CALL", "USB_DEBUGGING", "DEVELOPER_OPTIONS", "NETWORK_PROXY", "NETWORK_SECURE_WIFI", "NETWORK_VPN", "MALICIOUS_CERTIFICATE"}).contains(n1vNRFSd2.getmErrorCode())) {
            Map map = uTIfLNK0;
            String str7 = (String) map.get(verticalId.value);
            String str8 = (str7 == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str7, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.getOrNull(listSplit$default2, 0);
            String str9 = (String) map.get(verticalId.value);
            long j12 = (str9 == null || (listSplit$default = StringsKt.split$default((CharSequence) str9, new String[]{","}, false, 0, 6, (Object) null)) == null || (str6 = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) ? -1L : Long.parseLong(str6);
            str5 = str;
            if (q1ORKN.containsKey(str5) || (StringsKt.equals(str8, n1vNRFSd2.getmErrorCode(), true) && System.currentTimeMillis() - j12 < iNZaGFW)) {
                cn2fu(paytmActivity, str2, longRef, longRef2, longRef3, str3, str4, verticalId, upiLrnDetails, xbU7b);
                return;
            }
        } else {
            str5 = str;
        }
        String str10 = n1vNRFSd2.getmErrorCode();
        if (str10 != null) {
            switch (str10.hashCode()) {
                case -1871982335:
                    if (str10.equals("ROOTED")) {
                        String string = paytmActivity.getString(p363lp.GU39Hcg.mt_root_check_header);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = paytmActivity.getString(p363lp.GU39Hcg.mt_root_check_message);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = paytmActivity.getString(p363lp.GU39Hcg.mt_root_check_action);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string, string2, string3, null, 65536, null);
                        longRef4 = longRef3;
                        longRef5 = longRef2;
                        longRef6 = longRef;
                        String str11 = verticalId2.value;
                        String str12 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j13 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str11, "security_info", CollectionsKt.arrayListOf(str12, strFk0tr, strFk0tr2, j13 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j13) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case -1028299031:
                    if (str10.equals("DEVELOPER_OPTIONS")) {
                        String string4 = paytmActivity.getString(p363lp.GU39Hcg.mt_developer_option_header);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        String string5 = paytmActivity.getString(p363lp.GU39Hcg.mt_developer_option_message);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        String string6 = paytmActivity.getString(p363lp.GU39Hcg.mt_developer_option_action);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string4, string5, string6, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str13 = verticalId2.value;
                        String str14 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j14 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str13, "security_info", CollectionsKt.arrayListOf(str14, strFk0tr, strFk0tr2, j14 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j14) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case -869672739:
                    if (str10.equals("NETWORK_PROXY")) {
                        String string7 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_proxy_header);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        String string8 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_proxy_message);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String string9 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_proxy_action);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string7, string8, string9, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str15 = verticalId2.value;
                        String str16 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j15 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str15, "security_info", CollectionsKt.arrayListOf(str16, strFk0tr, strFk0tr2, j15 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j15) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 46739534:
                    if (str10.equals("MALICIOUS_CERTIFICATE")) {
                        String string10 = paytmActivity.getString(p363lp.GU39Hcg.mt_malicious_cert_header);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        String string11 = paytmActivity.getString(p363lp.GU39Hcg.mt_malicious_cert_message);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        String string12 = paytmActivity.getString(p363lp.GU39Hcg.mt_malicious_cert_action);
                        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string10, string11, string12, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str17 = verticalId2.value;
                        String str18 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j16 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str17, "security_info", CollectionsKt.arrayListOf(str18, strFk0tr, strFk0tr2, j16 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j16) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 213625635:
                    if (str10.equals("NETWORK_VPN")) {
                        String string13 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_vpn_header);
                        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                        String string14 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_vpn_message);
                        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                        String string15 = paytmActivity.getString(p363lp.GU39Hcg.mt_network_vpn_action);
                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string13, string14, string15, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str19 = verticalId2.value;
                        String str110 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j17 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str19, "security_info", CollectionsKt.arrayListOf(str110, strFk0tr, strFk0tr2, j17 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j17) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 1130671095:
                    if (str10.equals("ACTIVE_CALL")) {
                        String string16 = paytmActivity.getString(p363lp.GU39Hcg.mt_active_call_header);
                        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                        String string17 = paytmActivity.getString(p363lp.GU39Hcg.mt_active_call_message);
                        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                        String string18 = paytmActivity.getString(p363lp.GU39Hcg.mt_active_call_action);
                        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string16, string17, string18, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str111 = verticalId2.value;
                        String str112 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j18 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str111, "security_info", CollectionsKt.arrayListOf(str112, strFk0tr, strFk0tr2, j18 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j18) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 1419806131:
                    if (str10.equals("USB_DEBUGGING")) {
                        String string19 = paytmActivity.getString(p363lp.GU39Hcg.mt_usb_debugging_header);
                        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                        String string20 = paytmActivity.getString(p363lp.GU39Hcg.mt_usb_debugging_message);
                        Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                        String string21 = paytmActivity.getString(p363lp.GU39Hcg.mt_usb_debugging_action);
                        Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string19, string20, string21, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str113 = verticalId2.value;
                        String str114 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j19 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str113, "security_info", CollectionsKt.arrayListOf(str114, strFk0tr, strFk0tr2, j19 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j19) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 1796850220:
                    if (str10.equals("NETWORK_SECURE_WIFI")) {
                        String string22 = paytmActivity.getString(p363lp.GU39Hcg.mt_secure_wifi_header);
                        Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                        String string23 = paytmActivity.getString(p363lp.GU39Hcg.mt_secure_wifi_message);
                        Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                        String string24 = paytmActivity.getString(p363lp.GU39Hcg.mt_secure_wifi_action);
                        Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string22, string23, string24, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str115 = verticalId2.value;
                        String str116 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j110 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str115, "security_info", CollectionsKt.arrayListOf(str116, strFk0tr, strFk0tr2, j110 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j110) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 2118820629:
                    if (str10.equals("EMULATOR")) {
                        String string25 = paytmActivity.getString(p363lp.GU39Hcg.mt_emulator_check_header);
                        Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                        String string26 = paytmActivity.getString(p363lp.GU39Hcg.mt_emulator_check_message);
                        Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                        String string27 = paytmActivity.getString(p363lp.GU39Hcg.mt_emulator_check_action);
                        Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string25, string26, string27, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str117 = verticalId2.value;
                        String str118 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j111 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str117, "security_info", CollectionsKt.arrayListOf(str118, strFk0tr, strFk0tr2, j111 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j111) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
                case 2126201303:
                    if (str10.equals("ACTIVE_SCREEN_RECORDING")) {
                        String string28 = paytmActivity.getString(p363lp.GU39Hcg.mt_screen_recording_header);
                        Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                        String string29 = paytmActivity.getString(p363lp.GU39Hcg.mt_screen_recording_message);
                        Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                        String string30 = paytmActivity.getString(p363lp.GU39Hcg.mt_screen_recording_action);
                        Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                        verticalId2 = verticalId;
                        zlPyDfl(paytmActivity, verticalId2, n1vNRFSd2, str5, n1vNRFSd, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, string28, string29, string30, null, 65536, null);
                        longRef6 = longRef;
                        longRef5 = longRef2;
                        longRef4 = longRef3;
                        String str119 = verticalId2.value;
                        String str1110 = n1vNRFSd2.getmErrorCode();
                        j10 = longRef6.element;
                        if (j10 == 0) {
                            strFk0tr = "-1";
                        } else {
                            strFk0tr = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10);
                        }
                        j11 = longRef5.element;
                        if (j11 == 0) {
                            strFk0tr2 = "-1";
                        } else {
                            strFk0tr2 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11);
                        }
                        long j112 = longRef4.element;
                        p746yj.Qq2TyU2J.ivfTYNl(paytmActivity, str119, "security_info", CollectionsKt.arrayListOf(str1110, strFk0tr, strFk0tr2, j112 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j112) : "-1"), null, "arqc_interface", verticalId2.value);
                        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
                            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str2, p688wj.N1vNRFSd.FAIL, null, null, Long.valueOf(longRef6.element), Long.valueOf(longRef5.element), Long.valueOf(longRef4.element), "security_info");
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public static /* synthetic */ String pv6OM(UPILiteSDKInteractor uPILiteSDKInteractor, boolean z10, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return uPILiteSDKInteractor.sgCXktTD(z10, str, str2, str3);
    }

    public static final Unit pwNLHN6(final Function2 function2, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            function2.invoke(Boolean.FALSE, ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K());
            return Unit.INSTANCE;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            eszJ2B0a.oZuW0((UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K(), new Function2() { // from class: net.one97.paytm.pluginupi.lite.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.h50zL1N(function2, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void qCP0O(PaytmActivity paytmActivity, String str, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str2, String str3, CJRCommonNetworkCall.VerticalId verticalId, UpiLrnDetails upiLrnDetails, XbU7b xbU7b) {
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(paytmActivity, "log_check_timestamps")) {
            p688wj.O5Z56VT6.eszJ2B0a.osx7Pl0E(paytmActivity, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, str, p688wj.N1vNRFSd.SUCCESS, null, null, Long.valueOf(longRef.element), Long.valueOf(longRef2.element), Long.valueOf(longRef3.element), "security_info");
        }
        UpiPluginAuthHelper.eszJ2B0a.z3luKc(paytmActivity, str2, str3, (400 & 8) != 0 ? null : str, (400 & 16) != 0 ? false : false, (400 & 32) != 0, (400 & 64) != 0 ? false : false, (400 & 128) != 0 ? null : null, (400 & 256) != 0 ? null : null, (400 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : verticalId, (400 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : upiLrnDetails != null ? upiLrnDetails.getAccRefId() : null, xbU7b);
    }

    public static final net.one97.paytm.pluginupi.common.repository.HicDZW qTUhfZ() {
        return Vj.MY3jR.oZ7qYn(null);
    }

    public static final Unit rCZ0V(Function1 function1, String str, PaytmActivity paytmActivity, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (str2 == null || str2.length() == 0) {
            function1.invoke(eszJ2B0a.pjLCAo(new Response(false, null, "code -> " + (n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) + " | message -> " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null), null, 11, null)));
        } else {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("arqc", str2);
            jsonObject.addProperty(CJRPGTransactionRequestUtils.UPI_SEQUENCE_NUM, str);
            jsonObject.addProperty("deviceId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(paytmActivity));
            UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
            function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(true, uPILiteSDKInteractor.pjLCAo(jsonObject), null, null, 12, null)));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rE2D9ww(UPILiteSDKInteractor uPILiteSDKInteractor, JsonObject jsonObject, Activity activity, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        uPILiteSDKInteractor.nZaGFW(jsonObject, activity, z10, function1);
    }

    public static final void supclA(UpiLrnDetails upiLrnDetails, N1vNRFSd n1vNRFSd, PaytmActivity paytmActivity, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        Intrinsics.checkNotNull(upiLrnDetails);
        Pair pairDSqtT = dSqtT(uPILiteSDKInteractor, upiLrnDetails, false, false, false, false, 26, null);
        boolean zBooleanValue = ((Boolean) pairDSqtT.component1()).booleanValue();
        String str8 = (String) pairDSqtT.component2();
        if (!zBooleanValue) {
            uPILiteSDKInteractor.ixFdeR("error in data field " + str8);
            String string = paytmActivity.getString(p363lp.GU39Hcg.upi_lite_arqc_token_is_null);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p083ck.MY3jR.aXYSYCVY(n1vNRFSd, uPILiteSDKInteractor.asrpyB(string, XVd5q.eszJ2B0a.ajI4U()), false, 2, null);
            return;
        }
        String strBsO5Vo = net.one97.paytm.pluginupi.common.utils.ZTkvew3.bsO5Vo(null);
        uPILiteSDKInteractor.nCkWf(paytmActivity, "getARQC() -Timestamp generated -> " + strBsO5Vo, "error_lite_txn");
        Zj.N1vNRFSd.eszJ2B0a.eszJ2B0a("Token Api Success -> timestamp (" + strBsO5Vo + ") to  UpiPluginGetMpin.getArqcCredentialIntent()");
        String strOsx7Pl0E = net.one97.paytm.pluginupi.common.utils.ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(str));
        net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
        Intrinsics.checkNotNull(strOsx7Pl0E);
        String accRefId = upiLrnDetails.getAccRefId();
        Intrinsics.checkNotNull(accRefId);
        String lrn = upiLrnDetails.getLrn();
        Intrinsics.checkNotNull(lrn);
        Intrinsics.checkNotNull(strBsO5Vo);
        paytmActivity.startActivity(w7Cnq5.aXYSYCVY(paytmActivity, str7, strOsx7Pl0E, str2, str3, str4, accRefId, lrn, uPILiteSDKInteractor.zgyCN88q(strBsO5Vo, paytmActivity, str5, strOsx7Pl0E, upiLrnDetails, str2, str4, str3, str6, 1, n1vNRFSd), CollectionsKt.arrayListOf(str5), CollectionsKt.arrayListOf(str6), upiLrnDetails.getUpiCredsAllowed(), strBsO5Vo));
    }

    public static final p083ck.RFQ3AA8 tF6en9aP() {
        return Vj.MY3jR.ivfTYNl();
    }

    public static final Unit tV9jQB5(String str, Function2 function2, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (str2 != null) {
            UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
            uPILiteSDKInteractor.ixFdeR("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> xmlPayload is okay");
            boolean zE0iijGfH = uPILiteSDKInteractor.e0iijGfH(str, str2);
            uPILiteSDKInteractor.ixFdeR("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> npci=registerUpiLite()  status -> " + zE0iijGfH + " ");
            function2.invoke(Boolean.valueOf(zE0iijGfH), null);
        } else {
            UPILiteSDKInteractor uPILiteSDKInteractor2 = eszJ2B0a;
            uPILiteSDKInteractor2.ixFdeR("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite() -> xmlPayload is null");
            function2.invoke(Boolean.FALSE, uPILiteSDKInteractor2.asrpyB("registerForUpiLite - xmlPayload is null", XVd5q.eszJ2B0a.ajI4U()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit u4hrVG5i(Function2 function2, String str, UpiLrnDetails upiLrnDetails, String str2, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd != null || str2 == null) {
            function2.invoke(null, n1vNRFSd);
        } else {
            eszJ2B0a.aB0u11(str, str2, upiLrnDetails, function2);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void wzitIAJ8(UPILiteSDKInteractor uPILiteSDKInteractor, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "clsync";
        }
        uPILiteSDKInteractor.nCkWf(context, str, str2);
    }

    public static final Unit xAepMXB(final Function2 function2, UpiLrnDetails upiLrnDetails, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (str == null) {
            eszJ2B0a.ixFdeR("inside invokeCreateLrn() identity is null");
            function2.invoke(Boolean.FALSE, n1vNRFSd);
            return Unit.INSTANCE;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        uPILiteSDKInteractor.ixFdeR("inside invokeCreateLrn() identity is found");
        final String accRefId = upiLrnDetails.getAccRefId();
        if (accRefId != null) {
            uPILiteSDKInteractor.ixFdeR("inside invokeCreateLrn() ->getIdentity() -> registerForUpiLite()");
            uPILiteSDKInteractor.fDw2PHn(str, accRefId, new Function2() { // from class: net.one97.paytm.pluginupi.lite.XR9Xco
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.tV9jQB5(accRefId, function2, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit yRR2N(Function1 function1, Context context, JsonObject jsonObject, Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!((Boolean) it2.getFirst()).booleanValue()) {
            function1.invoke(it2.getSecond());
            return Unit.INSTANCE;
        }
        UPILiteSDKInteractor uPILiteSDKInteractor = eszJ2B0a;
        String strOwktvLvb = uPILiteSDKInteractor.owktvLvb(jsonObject, "accRef");
        Intrinsics.checkNotNull(strOwktvLvb);
        String strOwktvLvb2 = uPILiteSDKInteractor.owktvLvb(jsonObject, "arpc");
        Intrinsics.checkNotNull(strOwktvLvb2);
        function1.invoke(uPILiteSDKInteractor.pjLCAo(new Response(uPILiteSDKInteractor.iQJlO(context, strOwktvLvb, strOwktvLvb2), null, null, null, 14, null)));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zlPyDfl(PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str, N1vNRFSd n1vNRFSd2, String str2, Ref.LongRef longRef, Ref.LongRef longRef2, Ref.LongRef longRef3, String str3, String str4, UpiLrnDetails upiLrnDetails, XbU7b xbU7b, String str5, String str6, String str7, String str8, int i10, Object obj) {
        baBvqf(paytmActivity, verticalId, n1vNRFSd, str, n1vNRFSd2, str2, longRef, longRef2, longRef3, str3, str4, upiLrnDetails, xbU7b, str5, str6, str7, (i10 & 65536) != 0 ? null : str8);
    }

    public final void aB0u11(String str, String str2, UpiLrnDetails upiLrnDetails, final Function2 function2) {
        if (r5PETn() != null) {
            p539rk.W7Cnq5 w7Cnq5R5PETn = r5PETn();
            Boolean boolValueOf = w7Cnq5R5PETn != null ? Boolean.valueOf(w7Cnq5R5PETn.eTQUrp()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                p539rk.W7Cnq5 w7Cnq5R5PETn2 = r5PETn();
                if (w7Cnq5R5PETn2 != null) {
                    String strFIz14cTt = net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt();
                    UpiLrnDetails upiLrnDetails2 = new UpiLrnDetails(upiLrnDetails.getLrn(), null, upiLrnDetails.getAccRefId(), upiLrnDetails.getVpa(), null, null, null, upiLrnDetails.getSubTitle(), null, null, null, 1906, null);
                    String strBsO5Vo = net.one97.paytm.pluginupi.common.utils.ZTkvew3.bsO5Vo(null);
                    final Handler handler = new Handler(Looper.getMainLooper());
                    w7Cnq5R5PETn2.jAM6dcNA(strFIz14cTt, str, str2, 4, upiLrnDetails2, strBsO5Vo, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor$getIdentityCredentials$1
                        @Override // android.os.ResultReceiver
                        public void onReceiveResult(int resultCode, Bundle resultData) throws JSONException {
                            Intrinsics.checkNotNullParameter(resultData, "resultData");
                            super.onReceiveResult(resultCode, resultData);
                            UPILiteSDKInteractor uPILiteSDKInteractor = UPILiteSDKInteractor.eszJ2B0a;
                            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(uPILiteSDKInteractor.o2Yc6s8(), "identity->parse data");
                            uPILiteSDKInteractor.bYzRfh(resultData, function2);
                        }
                    }));
                    return;
                }
                return;
            }
        }
        function2.invoke(null, asrpyB("Npci Service not connected", XVd5q.AAnYcst.eszJ2B0a.qLLw0g()));
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd asrpyB(String str, String str2) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        n1vNRFSd.setmErrorCode(str2);
        return n1vNRFSd;
    }

    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd ax4dV() {
        return (net.one97.paytm.pluginupi.common.repository.N1vNRFSd) mTWLV.getValue();
    }

    public final p083ck.RFQ3AA8 bJd1xA() {
        Object value = rtsRj.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (p083ck.RFQ3AA8) value;
    }

    public final void bYzRfh(Bundle bundle, Function2 function2) throws JSONException {
        String string = bundle.getString(dUI84);
        if (string != null && string.length() != 0) {
            ixFdeR("identity->parse error :: CL lib error -> " + string);
            function2.invoke(null, asrpyB("CL lib error", pGHyP(string)));
            return;
        }
        Serializable serializable = bundle.getSerializable(osx7Pl0E);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) serializable;
        ArrayList arrayList = new ArrayList();
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            JSONObject jSONObject = new JSONObject((String) value);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("Binding", jSONObject.keys().next());
            map.put((String) key, jSONObject2.toString());
        }
        Gson gson = new Gson();
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            String str = (String) obj2;
            try {
                net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, (String) map.get(str));
                net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) gson.fromJson((String) map.get(str), net.one97.paytm.pluginupi.common.model.Gyx10a.class);
                gyx10a.setSubtype(str);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }
        hOK23P5(arrayList, function2);
    }

    public final void bzHsCEa(String str, Function2 function2) {
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(ax4dV(), new RFQ3AA8(function2), aXYSYCVY, str, null, 8, null);
    }

    public final String cSo0B(String str) {
        if (str != null) {
            if ((!StringsKt.isBlank(str) ? str : null) != null) {
                return eszJ2B0a.r5PETn().oyaOvpOs(str);
            }
        }
        return null;
    }

    public final boolean e0iijGfH(String accRef, String xmlPayload) {
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(xmlPayload, "xmlPayload");
        boolean zRrOpSI = r5PETn().rrOpSI(accRef, xmlPayload);
        if (zRrOpSI) {
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
            gU39Hcg.oZ7qYn();
            gU39Hcg.osx7Pl0E("register");
            rjljd6i = true;
        }
        return zRrOpSI;
    }

    public final boolean eS7gMnr(Activity activityContext, String flowName) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        if (!Intrinsics.areEqual(flowName, "LitePlugin") && !Intrinsics.areEqual(flowName, "AioSDK")) {
            return false;
        }
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.dUI84(new p289jd.RFQ3AA8(pv6OM(this, false, null, "user back pressed from flow " + flowName, "INT-120", 2, null), null, 2, null));
        return true;
    }

    public final boolean elpzZmY(UpiLrnDetails upiLrnDetails) {
        String credsAllowedSubtype;
        String credsAllowedDLength;
        Iterator<UpiCredsAllowed> it2 = upiLrnDetails.getUpiCredsAllowed().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            UpiCredsAllowed next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            UpiCredsAllowed upiCredsAllowed = next;
            String credsAllowedType = upiCredsAllowed.getCredsAllowedType();
            if (credsAllowedType == null || credsAllowedType.length() == 0 || (credsAllowedSubtype = upiCredsAllowed.getCredsAllowedSubtype()) == null || credsAllowedSubtype.length() == 0 || upiCredsAllowed.getCredsAllowedDType().length() == 0 || (credsAllowedDLength = upiCredsAllowed.getCredsAllowedDLength()) == null || credsAllowedDLength.length() == 0) {
                return false;
            }
        }
        return true;
    }

    public final void fDw2PHn(String identity, String accRef, Function2 callback) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(callback, "callback");
        pfHToxF().oZ7qYn("IDENTITY", accRef, identity, new VVpVRy(callback), aXYSYCVY);
    }

    public final boolean hFmLjv() {
        return (qLLw0g + ((long) UpiGTMLoader.pv6OM().bsO5Vo())) - System.currentTimeMillis() > 0;
    }

    public final void hOK23P5(List list, Function2 function2) {
        String str;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                str = null;
                break;
            }
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (StringsKt.equals("IDENTITY", gyx10a.getSubtype(), true)) {
                str = gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String();
                break;
            }
        }
        if (str == null) {
            function2.invoke(null, asrpyB("Not able to fetch credentials", XVd5q.eszJ2B0a.ajI4U()));
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "identity->failure");
            return;
        }
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "identity->found :: " + str);
        function2.invoke(str, null);
    }

    public final boolean iQJlO(Context context, String accRef, String arpc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(arpc, "arpc");
        ixFdeR("inside syncUpiLite via NPCI");
        boolean zYiLiUsMh = r5PETn().yiLiUsMh(accRef, arpc);
        net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(context, Boolean.valueOf(!zYiLiUsMh));
        if (zYiLiUsMh) {
            net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.osx7Pl0E("sync");
        }
        return zYiLiUsMh;
    }

    public final void iqeJCB(final JsonObject dataJson, final Context context, final Function1 callback) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrOpSI(dataJson, new String[]{"accRef", "arpc"}, new Function1() { // from class: net.one97.paytm.pluginupi.lite.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPILiteSDKInteractor.yRR2N(callback, context, dataJson, (Pair) obj);
            }
        });
    }

    public final void ixFdeR(String str) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, Thread.currentThread().getName() + " -> " + str);
    }

    public final void k1RnCK1W(final UpiLrnDetails upiLrnDetails, final Function2 function2) {
        String accRefId = upiLrnDetails.getAccRefId();
        if (accRefId == null || accRefId.length() == 0) {
            function2.invoke(null, asrpyB("lrnDetails - accRef is null or empty", XVd5q.eszJ2B0a.ajI4U()));
        } else {
            UpiPluginAuthHelper.eszJ2B0a.oyaOvpOs(accRefId, new Function2() { // from class: net.one97.paytm.pluginupi.lite.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.pIeOLUO0(function2, upiLrnDetails, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
    }

    public final UpiLrnDetails k3b39g5(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return (UpiLrnDetails) new Gson().fromJson(data, UpiLrnDetails.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k85yoboL(Continuation continuation) {
        Lx1jI lx1jI;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Object orThrow = lx1jI.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(orThrow);
            lx1jI.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(lx1jI));
            eszJ2B0a.r5PETn().z3luKc(new Bv3FS(safeContinuation));
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(lx1jI);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        }
        return Boxing.boxBoolean(((Boolean) orThrow).booleanValue());
    }

    public final void kOOHmYh(Activity activity, String str, String str2, UpiLrnDetails upiLrnDetails, String str3, String str4, String str5, String str6, int i10, p083ck.MY3jR mY3jR) {
        String strN84TFkA9 = net.one97.paytm.pluginupi.common.utils.ZTkvew3.n84TFkA9();
        ixFdeR(" getARQC() -starting getToken api call for arqc generation");
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(ax4dV(), new LNd998w(activity, str2, str3, str5, str4, upiLrnDetails, strN84TFkA9, str, str6, i10, mY3jR), aXYSYCVY, ivfTYNl, null, 8, null);
    }

    public final JsonObject kuaYnerb(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return new JsonParser().parse(data).getAsJsonObject();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void nCkWf(Context context, String str, String str2) {
        ixFdeR("HAWKEYE_MESSAGE -> " + str);
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().rtsRj(context, "", "", str2, str);
    }

    public final void nZaGFW(final JsonObject dataJson, final Activity activity, final boolean z10, final Function1 callback) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrOpSI(dataJson, new String[]{"accRef", "enforceBinding"}, new Function1() { // from class: net.one97.paytm.pluginupi.lite.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPILiteSDKInteractor.oG3PNj(callback, dataJson, z10, activity, (Pair) obj);
            }
        });
    }

    public final String o2Yc6s8() {
        return aXYSYCVY;
    }

    public final void oZuW0(final UpiLrnDetails lrnDetails, final Function2 callback) {
        Intrinsics.checkNotNullParameter(lrnDetails, "lrnDetails");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ixFdeR("inside invokeCreateLrn() ");
        Pair pairDSqtT = dSqtT(this, lrnDetails, false, false, false, false, 30, null);
        boolean zBooleanValue = ((Boolean) pairDSqtT.component1()).booleanValue();
        String str = (String) pairDSqtT.component2();
        if (!zBooleanValue) {
            ixFdeR("inside invokeCreateLrn() invalid lrn data ");
            callback.invoke(Boolean.FALSE, asrpyB("invalid data of field " + str, XVd5q.eszJ2B0a.ajI4U()));
            return;
        }
        if (Intrinsics.areEqual(lrnDetails.getStatus(), "ACTIVE")) {
            ixFdeR("profile data is valid  - getIdentity ");
            k1RnCK1W(lrnDetails, new Function2() { // from class: net.one97.paytm.pluginupi.lite.JmXmcSi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPILiteSDKInteractor.xAepMXB(callback, lrnDetails, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
            return;
        }
        ixFdeR("inside invokeCreateLrn() invalid lrn status ");
        callback.invoke(Boolean.FALSE, asrpyB("incorrect lrn status " + lrnDetails.getStatus(), XVd5q.eszJ2B0a.ajI4U()));
    }

    public final String owktvLvb(JsonObject json, String key) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return json.get(key).getAsString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Pair pCNha(JsonObject jsonObject, String... keys) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (String str : keys) {
            if (!jsonObject.has(str) || jsonObject.get(str) == null) {
                return new Pair(Boolean.FALSE, str + " is not present in data");
            }
            if (Intrinsics.areEqual(str, SDKConstants.LRN_BLOCK)) {
                JsonObject asJsonObject = jsonObject.getAsJsonObject(SDKConstants.LRN_BLOCK);
                if (asJsonObject != null && ((Boolean) pCNha(asJsonObject, PayUtility.LRN, p524r4.HicDZW.KEY_ACC_REF_ID, CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED).getFirst()).booleanValue()) {
                    JsonArray asJsonArray = asJsonObject.get(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED).getAsJsonArray();
                    Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                    if (CollectionsKt.toList(asJsonArray).isEmpty()) {
                    }
                }
                return new Pair(Boolean.FALSE, "lrnBlock is invalid -> " + asJsonObject);
            }
        }
        return new Pair(Boolean.TRUE, null);
    }

    public final String pGHyP(String str) {
        if (str != null) {
            XVd5q.AAnYcst aAnYcst = XVd5q.AAnYcst.eszJ2B0a;
            if (StringsKt.contains((CharSequence) str, (CharSequence) aAnYcst.uTIfLNK0(), true)) {
                return aAnYcst.q1ORKN();
            }
        }
        if (str != null) {
            XVd5q.AAnYcst aAnYcst2 = XVd5q.AAnYcst.eszJ2B0a;
            if (StringsKt.contains((CharSequence) str, (CharSequence) aAnYcst2.yxejkub(), true)) {
                return aAnYcst2.yxejkub();
            }
        }
        return XVd5q.AAnYcst.eszJ2B0a.qLLw0g();
    }

    public final boolean pe41HzYS(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        boolean zGOqrBax = r5PETn().gOqrBax(str);
        if (zGOqrBax) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(context, Boolean.TRUE);
            net.one97.paytm.pluginupi.common.utils.VVpVRy.m7KrVcu(context, null);
            Vj.MY3jR.zDWsfFRp(null, null).dUI84();
            rjljd6i = false;
        }
        return zGOqrBax;
    }

    public final p630uk.AAnYcst pfHToxF() {
        return (p630uk.AAnYcst) rJCQt16.getValue();
    }

    public final String pjLCAo(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void r1Qlf(Context context, String accRef, String lrn, String str, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accRef, "accRef");
        Intrinsics.checkNotNullParameter(lrn, "lrn");
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY().plus(zDWsfFRp), null, new U080F(accRef, callback, lrn, str, context, null), 2, null);
    }

    public final p539rk.W7Cnq5 r5PETn() {
        return (p539rk.W7Cnq5) yxejkub.getValue();
    }

    public final void rD35B(Activity activity, final Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        r5PETn().hOK23P5(activity);
        net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oyaOvpOs(activity, new net.one97.paytm.pluginupi.AAnYcst(ivfTYNl, eLbhX59K, null, null, null, null, 60, null), new Function1() { // from class: net.one97.paytm.pluginupi.lite.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPILiteSDKInteractor.pwNLHN6(callback, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
            }
        });
    }

    public final void rrOpSI(JsonObject jsonObject, String[] strArr, Function1 function1) {
        Pair pairPCNha = pCNha(jsonObject, (String[]) Arrays.copyOf(strArr, strArr.length));
        if (((Boolean) pairPCNha.getFirst()).booleanValue()) {
            function1.invoke(new Pair(Boolean.TRUE, ""));
            return;
        }
        function1.invoke(new Pair(Boolean.FALSE, pjLCAo(new Response(false, null, (String) pairPCNha.getSecond(), XVd5q.eszJ2B0a.ajI4U(), 3, null))));
    }

    public final void rxiMtKDl(String str, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                eszJ2B0a.r5PETn().gA0EO(str, new rk.W7Cnq5.LNd998w() { // from class: net.one97.paytm.pluginupi.lite.ZKBAd
                    @Override // rk.W7Cnq5.LNd998w
                    public final void eszJ2B0a(boolean z10) {
                        UPILiteSDKInteractor.jQ1un5PA(callback, z10);
                    }
                });
                return;
            }
        }
        callback.invoke(Boolean.FALSE);
    }

    public final Boolean sVizei(JsonObject json, String key) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Boolean.valueOf(json.get(key).getAsBoolean());
        } catch (Exception unused) {
            return null;
        }
    }

    public final String sgCXktTD(boolean z10, String str, String str2, String str3) {
        return pjLCAo(new Response(z10, str, str2, str3));
    }

    public final Pair sxIF4R1(Activity activity, UpiLrnDetails upiLrnDetails) {
        if (upiLrnDetails == null) {
            wzitIAJ8(this, activity, "ARQC - lrn block is null", null, 4, null);
            return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_lite_arqc_data_validation_error));
        }
        if (upiLrnDetails.getAccRefId() != null && upiLrnDetails.getLrn() != null) {
            if (elpzZmY(upiLrnDetails)) {
                return TuplesKt.to(Boolean.TRUE, "");
            }
            wzitIAJ8(this, activity, "ARQC - Cred block validation failed", null, 4, null);
            return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_lite_arqc_data_validation_error));
        }
        wzitIAJ8(this, activity, "ARQC - Cannot be null : accref : " + upiLrnDetails.getAccRefId() + " | lrn :" + upiLrnDetails.getLrn(), null, 4, null);
        return TuplesKt.to(Boolean.FALSE, activity.getString(p363lp.GU39Hcg.upi_lite_arqc_data_validation_error));
    }

    public final Pair tLvuDX9(UpiLrnDetails upiLrnDetails, boolean z10, boolean z11, boolean z12, boolean z13) {
        String lrn;
        String vpa;
        String accRefId;
        if (z10 && ((accRefId = upiLrnDetails.getAccRefId()) == null || accRefId.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, p524r4.HicDZW.KEY_ACC_REF_ID);
        }
        if (z11 && ((vpa = upiLrnDetails.getVpa()) == null || vpa.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, "vpa");
        }
        if (z12 && ((lrn = upiLrnDetails.getLrn()) == null || lrn.length() == 0)) {
            return TuplesKt.to(Boolean.FALSE, PayUtility.LRN);
        }
        return (!z13 || elpzZmY(upiLrnDetails)) ? TuplesKt.to(Boolean.TRUE, null) : TuplesKt.to(Boolean.FALSE, "credBlock");
    }

    public final void wZvYQ(PaytmActivity activityContext, String txnId, String amount, UpiLrnDetails upiLrnDetails, String payeeVpa, String payeeName, String payerVpa, String txnType, String pspName, CJRCommonNetworkCall.VerticalId verticalId, String flow, String screenName, Function2 callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Ref.LongRef longRef3 = new Ref.LongRef();
        r5PETn().hOK23P5(activityContext);
        if (zPJpxWz && !hFmLjv()) {
            nCkWf(activityContext, "ARQC - Duplicate callback - request found sending error", "error_lite_txn");
            String string = activityContext.getString(p363lp.GU39Hcg.upi_lite_duplicate_arqc_request_error_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            callback.invoke(null, asrpyB(string, XVd5q.eszJ2B0a.zlPyDfl()));
            return;
        }
        nCkWf(activityContext, "ARQC - txnId: " + txnId + " \n amount: " + amount + " \n lrn: " + upiLrnDetails + " \n payeeVpa: " + payeeVpa + " \n payeeName: " + payeeName + " \n payerVpa: " + payerVpa + " \n txnType : " + txnType, "error_lite_txn");
        Pair pairSxIF4R1 = sxIF4R1(activityContext, upiLrnDetails);
        boolean zBooleanValue = ((Boolean) pairSxIF4R1.component1()).booleanValue();
        String str = (String) pairSxIF4R1.component2();
        if (zBooleanValue) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(activityContext, callback);
            XbU7b xbU7b = new XbU7b(upiLrnDetails, activityContext, screenName, n1vNRFSd, pspName, flow, verticalId, amount, payeeVpa, payerVpa, payeeName, txnId, txnType);
            GU39Hcg gU39Hcg = new GU39Hcg(longRef3, jCurrentTimeMillis, activityContext, verticalId, txnId, longRef, longRef2, screenName, pspName, flow, upiLrnDetails, xbU7b, n1vNRFSd);
            W7Cnq5 w7Cnq5 = new W7Cnq5(longRef2, jCurrentTimeMillis, activityContext, verticalId, txnId, longRef, longRef3, screenName, pspName, flow, upiLrnDetails, xbU7b, n1vNRFSd, gU39Hcg);
            dhljW(activityContext, new HicDZW(longRef, jCurrentTimeMillis, activityContext, verticalId, txnId, longRef2, longRef3, screenName, pspName, flow, upiLrnDetails, xbU7b, n1vNRFSd, w7Cnq5, gU39Hcg), w7Cnq5, verticalId, gU39Hcg, screenName, longRef, longRef2, longRef3, pspName, flow, upiLrnDetails, xbU7b);
            return;
        }
        ixFdeR("ARQC Data validation failed - error in data field " + str);
        callback.invoke(null, asrpyB(str, XVd5q.eszJ2B0a.ajI4U()));
    }

    public final void xtDvlagA(Context context) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.rjljd6i(context);
    }

    public final void yRhi0ouT(final JsonObject dataJson, final PaytmActivity activityContext, final Function1 callback) {
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        rrOpSI(dataJson, new String[]{"accRef", "amount", SDKConstants.LRN_BLOCK, SDKConstants.PAYEE_VPA, "payeeName", SDKConstants.PAYER_VPA, "txnType"}, new Function1() { // from class: net.one97.paytm.pluginupi.lite.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UPILiteSDKInteractor.iQPti(callback, dataJson, activityContext, (Pair) obj);
            }
        });
    }

    public final void yeAakhkZ(String str) {
        if (str == null) {
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "accref is null for balance check");
        }
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, "balance -> " + cSo0B(str));
    }

    public final void yiLiUsMh(String str, Function2 function2) {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdAx4dV = ax4dV();
        if (n1vNRFSdAx4dV != null) {
            net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(n1vNRFSdAx4dV, new AAnYcst(function2), aXYSYCVY, str, null, 8, null);
        }
    }

    public final CLRemoteResultReceiver zgyCN88q(String timestamp, Activity activityContext, String txnId, String formattedAmount, UpiLrnDetails lrnBlock, String payeeVpa, String payeeName, String payerVpa, String txnType, int i10, p083ck.MY3jR callback) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(formattedAmount, "formattedAmount");
        Intrinsics.checkNotNullParameter(lrnBlock, "lrnBlock");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new CLRemoteResultReceiver(new UPILiteSDKInteractor$getCLRemoteResultReceiverForARQCWithRetry$1(i10, activityContext, lrnBlock, callback, timestamp, txnId, formattedAmount, payeeVpa, payeeName, payerVpa, txnType, new Handler()));
    }
}
