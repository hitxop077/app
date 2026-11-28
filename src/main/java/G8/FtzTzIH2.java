package G8;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class FtzTzIH2 {
    public static kotlinx.coroutines.QChIE25g eszJ2B0a = new RFQ3AA8(kotlinx.coroutines.QChIE25g.mK94T);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f113g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
            super(2, continuation);
            this.f108b = context;
            this.f109c = str;
            this.f110d = str2;
            this.f111e = str3;
            this.f112f = str4;
            this.f113g = str5;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AAnYcst(this.f108b, this.f109c, this.f110d, this.f111e, this.f112f, this.f113g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f107a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                if (this.f108b != null) {
                    HashMap<String, Object> map = new HashMap<>();
                    Context context = this.f108b;
                    Object systemService = context != null ? context.getSystemService(p524r4.HicDZW.KEY_PHONE) : null;
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    map.put("device_id", p497q7.Lx1jI.baBvqf(this.f108b, (TelephonyManager) systemService));
                    map.put("client_id", "ANDROID");
                    map.put("event_label", this.f109c);
                    map.put("event_label2", this.f110d);
                    map.put("event_label3", this.f111e);
                    PaymentsBankHelper.getImplListener().sendCustomGTMEvents(this.f108b, "passcode_ppbl", this.f112f, map, this.f113g, "ppbl", "signal", Boxing.boxBoolean(true));
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ HashMap f116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f119f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f120g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, HashMap map, String str, String str2, String str3, String str4, Continuation continuation) {
            super(2, continuation);
            this.f115b = context;
            this.f116c = map;
            this.f117d = str;
            this.f118e = str2;
            this.f119f = str3;
            this.f120g = str4;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new MY3jR(this.f115b, this.f116c, this.f117d, this.f118e, this.f119f, this.f120g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f114a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                if (this.f115b != null) {
                    HashMap<String, Object> map = new HashMap<>();
                    Context context = this.f115b;
                    Object systemService = context != null ? context.getSystemService(p524r4.HicDZW.KEY_PHONE) : null;
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    map.put("device_id", p497q7.Lx1jI.baBvqf(this.f115b, (TelephonyManager) systemService));
                    map.put("client_id", "ANDROID");
                    HashMap map2 = this.f116c;
                    if (map2 != null && map2.size() > 0) {
                        for (Map.Entry entry : this.f116c.entrySet()) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str) && StringsKt.equals(str, "event_label", true)) {
                                map.put("event_label", str2);
                            } else if (!TextUtils.isEmpty(str) && StringsKt.equals(str, "event_label2", true)) {
                                map.put("event_label2", str2);
                            } else if (!TextUtils.isEmpty(str) && StringsKt.equals(str, "event_label3", true)) {
                                map.put("event_label3", str2);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.f117d)) {
                        String str3 = this.f117d;
                        Intrinsics.checkNotNull(str3);
                        map.put("event_label4", str3);
                    } else if (TextUtils.isEmpty(this.f118e)) {
                        map.put("event_label4", BankPasscodeActivity.INSTANCE.c1pvtY());
                    } else {
                        String str4 = this.f118e;
                        Intrinsics.checkNotNull(str4);
                        map.put("event_label4", str4);
                    }
                    PaymentsBankHelper.getImplListener().sendCustomGTMEvents(this.f115b, "passcode_ppbl", this.f119f, map, this.f120g, "ppbl", "signal", Boxing.boxBoolean(true));
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public RFQ3AA8(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
        }
    }

    public static final void aXYSYCVY(Context context, String action, String screenName, HashMap map, String str, String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eszJ2B0a()), eszJ2B0a, null, new MY3jR(context, map, str, str2, action, screenName, null), 2, null);
    }

    public static final void eszJ2B0a(Context context, String action, String screenName, String label, String label2, String label3) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eszJ2B0a()), null, null, new AAnYcst(context, label, label2, label3, action, screenName, null), 3, null);
    }
}
