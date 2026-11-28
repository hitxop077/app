package net.one97.paytm.integrity;

import Jk.lHPv.dmEsJK;
import android.app.Activity;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.paytm.integrity.standard.StandardIntegrity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.contactsdk.ContactSDKInterfaceImpl;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import p497q7.SFMiYa;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW {
    public static final Function3 aXYSYCVY;
    public static Function3 eLbhX59K;
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deviceId;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ String $timestamp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, String str3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sessionId = str;
            this.$deviceId = str2;
            this.$timestamp = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$sessionId, this.$deviceId, this.$timestamp, continuation);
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
            fe722t.MY3jR mY3jRAXYSYCVY = fe722t.MY3jR.C1369MY3jR.aXYSYCVY(fe722t.MY3jR.eszJ2B0a, null, null, true, 3, null);
            String str = this.$sessionId;
            String str2 = this.$deviceId;
            String str3 = this.$timestamp;
            this.label = 1;
            Object objEszJ2B0a = fe722t.MY3jR.AAnYcst.eszJ2B0a(mY3jRAXYSYCVY, str, str2, str3, null, this, 8, null);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Function3 function3 = new Function3() { // from class: net.one97.paytm.integrity.AAnYcst
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HicDZW.rjljd6i((String) obj, (String) obj2, (String) obj3);
            }
        };
        aXYSYCVY = function3;
        eLbhX59K = function3;
        zDWsfFRp = 8;
    }

    public static final Unit bsO5Vo(Function1 function1, HashMap map, Context context, Pair res) {
        Intrinsics.checkNotNullParameter(res, "res");
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityRemediation", "RemediationResult:{" + Intrinsics.areEqual(res.getFirst(), "-1") + "}", "", "", 0, 0L);
        jAM6dcNA(function1, map, context, res);
        return Unit.INSTANCE;
    }

    public static final void c1pvtY(Pair pair, Function1 function1, HashMap map, Context context, Exception it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityRemediation", "RemediationOnFailure", "", "", 0, 0L);
        jAM6dcNA(function1, map, context, pair);
    }

    public static final void jAM6dcNA(Function1 function1, HashMap map, Context context, Pair pair) {
        rJCQt16(map, context, (String) pair.getFirst(), (Exception) pair.getSecond());
        function1.invoke(map);
    }

    public static final Unit n84TFkA9(StandardIntegrity standardIntegrity, String str, long j10, final Function1 function1, final HashMap map, final Context context) {
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityRemediation", "RemediationWarmupComplete", "", "", 0, 0L);
        standardIntegrity.zDWsfFRp(str, new Function1() { // from class: net.one97.paytm.integrity.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.bsO5Vo(function1, map, context, (Pair) obj);
            }
        }, j10);
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(final StandardIntegrity standardIntegrity, final String str, final long j10, final Function1 function1, final HashMap map, final Context context, Integer num) {
        net.one97.paytm.integrity.MY3jR mY3jR = net.one97.paytm.integrity.MY3jR.eszJ2B0a;
        mY3jR.aXYSYCVY("IntegrityRemediation", "RemediationOnSuccess", "", "", 0, 0L);
        standardIntegrity.aXYSYCVY(P5.MY3jR.REMEDIATION);
        mY3jR.aXYSYCVY("IntegrityRemediation", "RemediationWarmup", "", "", 0, 0L);
        standardIntegrity.eszJ2B0a(new Function0() { // from class: net.one97.paytm.integrity.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.n84TFkA9(standardIntegrity, str, j10, function1, map, context);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(HashMap map, Context context, String str, Exception exc) {
        String message;
        map.put("x-int-token", str);
        net.one97.paytm.integrity.MY3jR mY3jR = net.one97.paytm.integrity.MY3jR.eszJ2B0a;
        String strTake = StringsKt.take(str, 5);
        String string = context.getString(R.string.afversion);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.btmp);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        mY3jR.aXYSYCVY("IntegrityTokenRaw", strTake, string, string2, 0, 0L);
        if (exc != null && (message = exc.getMessage()) != null) {
            map.put("x-int-error", eszJ2B0a.uYRSwDm(message));
        }
        map.put("x-int-native", String.valueOf(!Bv3FS.eszJ2B0a.uYRSwDm(context)));
    }

    public static final String rjljd6i(String sessionId, String deviceId, String timestamp) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return (String) kotlinx.coroutines.JQAVH.aXYSYCVY(null, new MY3jR(sessionId, deviceId, timestamp, null), 1, null);
    }

    public static final Unit rtsRj(final Context context, final StandardIntegrity standardIntegrity, final Function1 function1, final HashMap map, final String str, final long j10, final Pair clb) {
        Intrinsics.checkNotNullParameter(clb, "clb");
        String str2 = (String) clb.component1();
        Exception exc = (Exception) clb.component2();
        if (Intrinsics.areEqual(str2, "-1") && (exc instanceof com.google.android.play.core.integrity.AAnYcst)) {
            Activity activityUTIfLNK0 = eszJ2B0a.uTIfLNK0(context);
            com.google.android.play.core.integrity.AAnYcst aAnYcst = (com.google.android.play.core.integrity.AAnYcst) exc;
            aAnYcst.getMessage();
            standardIntegrity.dUI84(exc);
            if (activityUTIfLNK0 != null) {
                net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityRemediation", "RemediationTrigger", "", "", 0, 0L);
                Task taskRjljd6i = standardIntegrity.rjljd6i(activityUTIfLNK0, 4, aAnYcst);
                final Function1 function2 = new Function1() { // from class: net.one97.paytm.integrity.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.oyaOvpOs(standardIntegrity, str, j10, function1, map, context, (Integer) obj);
                    }
                };
                taskRjljd6i.oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.integrity.N1vNRFSd
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        HicDZW.sMxPLer(function2, obj);
                    }
                }).ivfTYNl(new OnFailureListener() { // from class: net.one97.paytm.integrity.XbU7b
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc2) {
                        HicDZW.c1pvtY(clb, function1, map, context, exc2);
                    }
                });
            } else {
                jAM6dcNA(function1, map, context, clb);
            }
        } else {
            rJCQt16(map, context, str2, exc);
            function1.invoke(map);
        }
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final void eImdmIyv(String str, Function1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        HashMap map = new HashMap();
        map.put("x-ptm-zrt", q1ORKN(str));
        map.toString();
        result.invoke(map);
    }

    public final void mTWLV(final Context context, final String reqBodyHash, final Function1 result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reqBodyHash, "reqBodyHash");
        Intrinsics.checkNotNullParameter(result, "result");
        boolean zMK94T = GTMLoader.pGHyP().mK94T("enbAppAccessVer", false);
        final HashMap map = new HashMap();
        final StandardIntegrity companion = StandardIntegrity.eszJ2B0a.getInstance(context);
        final long jYxejkub = yxejkub(context);
        Function1 function1 = new Function1() { // from class: net.one97.paytm.integrity.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.rtsRj(context, companion, result, map, reqBodyHash, jYxejkub, (Pair) obj);
            }
        };
        if (zMK94T) {
            companion.zDWsfFRp(reqBodyHash, function1, jYxejkub);
            return;
        }
        Set setSingleton = Collections.singleton(1);
        Intrinsics.checkNotNullExpressionValue(setSingleton, "singleton(...)");
        companion.eLbhX59K(reqBodyHash, setSingleton, function1, jYxejkub);
    }

    public final void oZ7qYn(String str, long j10, Function1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        String strQLLw0g = str != null ? qLLw0g(str, j10) : "";
        strQLLw0g.length();
        result.invoke(strQLLw0g);
    }

    public final String q1ORKN(String str) {
        return SFMiYa.SERVER_ERROR_500;
    }

    public final Activity uTIfLNK0(Context context) {
        try {
            return CJRJarvisApplication.INSTANCE.aXYSYCVY().activityLifecycleCallbacks.zDWsfFRp();
        } catch (Exception unused) {
            return null;
        }
    }

    public final String uYRSwDm(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() > 90) {
            str = str.substring(0, 90);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        return p585t5.JQAVH.eszJ2B0a.eLbhX59K(str);
    }

    public final long yxejkub(Context context) {
        return CPitRVD.eszJ2B0a.eszJ2B0a(context).rtsRj("integrity_warmup_timeout", 0L, false);
    }

    public final String zPJpxWz(String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        return qLLw0g(nonce, ZQB7k.eszJ2B0a.ivfTYNl());
    }

    public final String qLLw0g(String nonce, long j10) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        try {
            net.one97.paytm.integrity.MY3jR mY3jR = net.one97.paytm.integrity.MY3jR.eszJ2B0a;
            mY3jR.aXYSYCVY("aptTokenTelStart", "", "", "", 0, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContactSDKInterfaceImpl contactSDKInterfaceImpl = ContactSDKInterfaceImpl.INSTANCE;
            String strMTWLV = p497q7.LNd998w.mTWLV(contactSDKInterfaceImpl.getApplicationContext(), (TelephonyManager) contactSDKInterfaceImpl.getApplicationContext().getSystemService(p524r4.HicDZW.KEY_PHONE));
            Function3 function3 = eLbhX59K;
            Intrinsics.checkNotNull(strMTWLV);
            objInvoke = function3.invoke(nonce, strMTWLV, String.valueOf(j10));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (TextUtils.isEmpty((CharSequence) objInvoke)) {
                objInvoke = "-1";
            }
            Objects.toString(objInvoke);
            mY3jR.aXYSYCVY("aptTokenTelEnd", StringsKt.takeLast((String) objInvoke, 5), String.valueOf(System.currentTimeMillis()), "", (int) net.one97.paytm.pps.Bv3FS.eszJ2B0a.qLLw0g(), jCurrentTimeMillis2);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            objInvoke = dmEsJK.qkclMSTxItrP;
        }
        return (String) objInvoke;
    }
}
