package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.LocaleList;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProvider;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Ncz6mJ extends net.one97.paytm.phoenix.core.AAnYcst implements Fi.GU39Hcg {
    public static final MY3jR bBHqyf = new MY3jR(null);
    public final int ca3iT;
    public final String dNE3s;
    public final String fdmP9GD;
    public final String gmzPK;
    public final String i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;
    public final int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public AAnYcst(String msg, boolean z10, String networkInfo, String networkType) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.eszJ2B0a = msg;
            this.aXYSYCVY = z10;
            this.eLbhX59K = networkInfo;
            this.zDWsfFRp = networkType;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "Network(msg=" + this.eszJ2B0a + ", networkAvailable=" + this.aXYSYCVY + ", networkInfo=" + this.eLbhX59K + ", networkType=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ PhoenixAppUtilityProvider $deviceUtilityProvider;
        final /* synthetic */ H5Event $event;
        final /* synthetic */ JSONArray $keys;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(H5Event h5Event, JSONArray jSONArray, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$event = h5Event;
            this.$keys = jSONArray;
            this.$deviceUtilityProvider = phoenixAppUtilityProvider;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Ncz6mJ.this.new LNd998w(this.$event, this.$keys, this.$deviceUtilityProvider, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ncz6mJ ncz6mJ = Ncz6mJ.this;
                H5Event h5Event = this.$event;
                JSONArray jSONArray = this.$keys;
                PhoenixAppUtilityProvider phoenixAppUtilityProvider = this.$deviceUtilityProvider;
                Activity activity = this.$activity;
                this.label = 1;
                if (ncz6mJ.bsO5Vo(h5Event, jSONArray, phoenixAppUtilityProvider, activity, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ PhoenixAppUtilityProvider $deviceUtilityProvider;
        final /* synthetic */ H5Event $event;
        final /* synthetic */ JSONArray $keys;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ Ncz6mJ this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ PhoenixAppUtilityProvider $deviceUtilityProvider;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$deviceUtilityProvider = phoenixAppUtilityProvider;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$deviceUtilityProvider, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PhoenixAppUtilityProvider phoenixAppUtilityProvider = this.$deviceUtilityProvider;
                Context applicationContext = this.$activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return phoenixAppUtilityProvider.getVersionName(applicationContext);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            int label;

            public LNd998w(Continuation<? super LNd998w> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(Xi.AAnYcst.eszJ2B0a.aXYSYCVY());
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ PhoenixAppUtilityProvider $deviceUtilityProvider;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$deviceUtilityProvider = phoenixAppUtilityProvider;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$deviceUtilityProvider, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PhoenixAppUtilityProvider phoenixAppUtilityProvider = this.$deviceUtilityProvider;
                Context applicationContext = this.$activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return Boxing.boxInt(phoenixAppUtilityProvider.getVersionCode(applicationContext));
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ JSONObject $defaultJsonParams;
            int label;
            final /* synthetic */ Ncz6mJ this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(JSONObject jSONObject, Ncz6mJ ncz6mJ, Activity activity, Continuation<? super N1vNRFSd> continuation) {
                super(2, continuation);
                this.$defaultJsonParams = jSONObject;
                this.this$0 = ncz6mJ;
                this.$activity = activity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new N1vNRFSd(this.$defaultJsonParams, this.this$0, this.$activity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$defaultJsonParams.put("gps_status", this.this$0.eImdmIyv(this.$activity));
                return null;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
                return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.plugin.Ncz6mJ$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1833RFQ3AA8 extends SuspendLambda implements Function2 {
            int label;

            public C1833RFQ3AA8(Continuation<? super C1833RFQ3AA8> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1833RFQ3AA8(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.eszJ2B0a();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((C1833RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(JSONArray jSONArray, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, Ncz6mJ ncz6mJ, H5Event h5Event, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$keys = jSONArray;
            this.$deviceUtilityProvider = phoenixAppUtilityProvider;
            this.$activity = activity;
            this.this$0 = ncz6mJ;
            this.$event = h5Event;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final Unit invokeSuspend$lambda$0(Map map, kotlinx.coroutines.QLaNltKD qLaNltKD, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, JSONObject jSONObject, Ncz6mJ ncz6mJ, String str) {
            switch (str.hashCode()) {
                case -1160515896:
                    if (str.equals("darkModeEnabled")) {
                        map.put(str, kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new LNd998w(null), 3, null));
                    }
                    break;
                case -662089212:
                    if (str.equals("appVersionCode")) {
                        map.put(str, kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new MY3jR(phoenixAppUtilityProvider, activity, null), 3, null));
                    }
                    break;
                case -661774686:
                    if (str.equals("appVersionName")) {
                        map.put(str, kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new AAnYcst(phoenixAppUtilityProvider, activity, null), 3, null));
                    }
                    break;
                case 899225419:
                    if (str.equals("h5Version")) {
                        map.put(str, kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new C1833RFQ3AA8(null), 3, null));
                    }
                    break;
                case 1038223655:
                    if (str.equals("gps_status")) {
                        map.put(str, kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, null, new N1vNRFSd(jSONObject, ncz6mJ, activity, null), 3, null));
                    }
                    break;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$keys, this.$deviceUtilityProvider, this.$activity, this.this$0, this.$event, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:29:0x00bc, B:31:0x00c7, B:32:0x00ce, B:14:0x0037, B:18:0x006a, B:20:0x0070, B:25:0x0099, B:24:0x0095, B:17:0x0044), top: B:37:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0092  */
        /* JADX WARN: Code duplicated, block: B:23:0x0093 A[DONT_INVERT, PHI: r1 r4 r5 r9 r12
  0x0093: PHI (r1v11 java.lang.String) = (r1v10 java.lang.String), (r1v15 java.lang.String) binds: [B:21:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r4v5 java.util.Iterator) = (r4v3 java.util.Iterator), (r4v8 java.util.Iterator) binds: [B:21:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r5v3 net.one97.paytm.phoenix.plugin.Ncz6mJ) = (r5v2 net.one97.paytm.phoenix.plugin.Ncz6mJ), (r5v6 net.one97.paytm.phoenix.plugin.Ncz6mJ) binds: [B:21:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r9v2 org.json.JSONObject) = (r9v1 org.json.JSONObject), (r9v3 org.json.JSONObject) binds: [B:21:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r12v16 java.lang.Object) = (r12v15 java.lang.Object), (r12v0 java.lang.Object) binds: [B:21:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x0095 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:29:0x00bc, B:31:0x00c7, B:32:0x00ce, B:14:0x0037, B:18:0x006a, B:20:0x0070, B:25:0x0099, B:24:0x0095, B:17:0x0044), top: B:37:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0090 -> B:23:0x0093). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 277
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.Ncz6mJ.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Ncz6mJ() {
        super("paytmOsVersion", "paytmGetAppInfo", "paytmDeviceManufacturer", "paytmNetworkType", "getNetworkType", "paytmDeviceName", "paytmDeviceLocale", "paytmDeviceImei", "paytmAppVersion", "paytmH5Version", "paytmIsPlaystoreInstall", "paytmAuthenticateOnDevice", "paytmGetDeviceAuthenticationStatus");
        this.njNibPNp = "title";
        this.vo5p9AUA = p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION;
        this.gmzPK = "use_biometric_auth";
        this.zYD7SXW6 = "set_negative_text";
        this.xINpNt2d = "biometric_status";
        this.fdmP9GD = "passcode_status";
        this.vskcqLTQ = "parameter title cannot be empty";
        this.pz7TsV = "Secure lock screen hasn't set up.";
        this.dNE3s = "success. Can authenticate";
        this.i2VlO = "Authentication failed.";
        this.zigsCJW = 1;
    }

    public static final void ceTXybVl(Ncz6mJ ncz6mJ, H5Event h5Event, Observable observable, Object obj) throws JSONException {
        Ncz6mJ ncz6mJ2;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ncz6mJ.sendError(h5Event, Fi.AAnYcst.NOT_FOUND, ncz6mJ.i2VlO);
            ncz6mJ2 = ncz6mJ;
        } else {
            ncz6mJ.addDataInResult("success", Boolean.TRUE);
            ncz6mJ2 = ncz6mJ;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ncz6mJ2, h5Event, null, false, 6, null);
        }
        Pi.MY3jR archServiceProviderImpl = ncz6mJ2.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) == null) {
            return;
        }
        observableOZ7qYn.deleteObservers();
    }

    public static final Unit jdF33N(Ncz6mJ ncz6mJ, H5Event h5Event, boolean z10, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z10) {
            ncz6mJ.addDataInResult("success", Boolean.TRUE);
            ncz6mJ.addDataInResult("message", msg);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(ncz6mJ, h5Event, null, false, 6, null);
        } else {
            ncz6mJ.sendError(h5Event, Fi.AAnYcst.NOT_FOUND, ncz6mJ.i2VlO);
        }
        return Unit.INSTANCE;
    }

    public static final void wtGiK9b(PhoenixAuthenticateBiometricOnDeviceProvider phoenixAuthenticateBiometricOnDeviceProvider, FragmentActivity fragmentActivity, String str, String str2, String str3, final Ncz6mJ ncz6mJ, final H5Event h5Event) {
        phoenixAuthenticateBiometricOnDeviceProvider.launchBiometricAuthenticate(fragmentActivity, str, str2, str3, new Function2() { // from class: net.one97.paytm.phoenix.plugin.IWF8xU2q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Ncz6mJ.jdF33N(this.njNibPNp, h5Event, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
    }

    @Override // Fi.HicDZW
    public int aXYSYCVY() {
        return Fi.GU39Hcg.MY3jR.eszJ2B0a(this);
    }

    public final Object bsO5Vo(H5Event h5Event, JSONArray jSONArray, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new RFQ3AA8(jSONArray, phoenixAppUtilityProvider, activity, this, h5Event, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean c1pvtY(H5Event h5Event, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity) throws JSONException {
        kotlinx.coroutines.UjGBKKw ujGBKKwZDWsfFRp;
        if (!Intrinsics.areEqual(h5Event.getAction$phoenix_release(), "paytmGetAppInfo")) {
            return false;
        }
        if (phoenixAppUtilityProvider == null) {
            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Unable to fetch app info");
            return false;
        }
        JSONObject params = h5Event.getParams();
        JSONArray jSONArrayOptJSONArray = params != null ? params.optJSONArray(CJRConstants.KEY_KEYS) : null;
        if (!Si.MY3jR.q1ORKN(jSONArrayOptJSONArray)) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "keys is required");
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (ujGBKKwZDWsfFRp = archServiceProviderImpl.zDWsfFRp()) == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Something went wrong!");
            return false;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(ujGBKKwZDWsfFRp), null, null, new LNd998w(h5Event, jSONArrayOptJSONArray, phoenixAppUtilityProvider, activity, null), 3, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean dUI84(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.aXYSYCVY(this, h5Event, rfq3aa8);
    }

    public final int eImdmIyv(Activity activity) {
        Object systemService = activity.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps") ? 1 : 0;
    }

    public final AAnYcst eTQUrp(Context context) {
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return new AAnYcst("fail", false, "NotReachable", "fail");
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? new AAnYcst("UNKNOWN", activeNetworkInfo.isConnected(), "UNKNOWN", SDKConstants.UNKNOWN) : new AAnYcst("WIFI", activeNetworkInfo.isConnected(), "WIFI", "wifi");
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return new AAnYcst("2G", activeNetworkInfo.isConnected(), "2G", "2G");
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return new AAnYcst("3G", activeNetworkInfo.isConnected(), "3G", "3G");
                case 13:
                    return new AAnYcst("4G", activeNetworkInfo.isConnected(), "4G", "4G");
                default:
                    return new AAnYcst("UNKNOWN", activeNetworkInfo.isConnected(), "UNKNOWN", SDKConstants.UNKNOWN);
            }
        } catch (Exception unused) {
            return new AAnYcst("fail", false, "NotReachable", "fail");
        }
    }

    public final boolean egsKh(H5Event h5Event) throws JSONException {
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString(this.njNibPNp) : null;
        String strOptString2 = params != null ? params.optString(this.vo5p9AUA) : null;
        String strOptString3 = params != null ? params.optString(this.zYD7SXW6) : null;
        if (params != null ? params.optBoolean(this.gmzPK) : false) {
            return nyeBEo(h5Event, strOptString, strOptString2, strOptString3);
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        Object systemService = containerActivity.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager keyguardManager = (KeyguardManager) systemService;
        if (keyguardManager.isKeyguardSecure()) {
            z3luKc(h5Event, keyguardManager, strOptString, strOptString2);
            return true;
        }
        sendError(h5Event, Fi.AAnYcst.FORBIDDEN, this.pz7TsV);
        return false;
    }

    public final boolean fk0tr(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return StringsKt.equals(SFConstants.COM_ANDROID_VENDING, installerPackageName, true);
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixDeviceInfoPlugin", "exception: " + e10.getMessage());
            return false;
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "PhoenixDeviceInfoPlugin handleEvent called from Phoenix Fragment");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            return sMxPLer(event, phoenixAppUtilityProvider, containerActivity);
        }
        return false;
    }

    public final String mK94T(Context context) {
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : "WIFI";
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
            }
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixDeviceInfoPlugin", "exception: " + e10.getMessage());
            return SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
        }
    }

    public final int n84TFkA9(H5Event h5Event) {
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return this.ca3iT;
        }
        Object systemService = containerActivity.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return !((KeyguardManager) systemService).isDeviceSecure() ? this.ca3iT : this.zigsCJW;
    }

    public final boolean nyeBEo(final H5Event h5Event, final String str, final String str2, final String str3) throws JSONException {
        final FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
            return false;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthenticateBiometricOnDeviceProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final PhoenixAuthenticateBiometricOnDeviceProvider phoenixAuthenticateBiometricOnDeviceProvider = (PhoenixAuthenticateBiometricOnDeviceProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthenticateBiometricOnDeviceProvider == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
            return false;
        }
        if (phoenixAuthenticateBiometricOnDeviceProvider.canAuthenticateBiometric(containerActivity) != 1) {
            sendError(h5Event, Fi.AAnYcst.FORBIDDEN, this.pz7TsV);
            return false;
        }
        if (str == null || str.length() == 0) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, this.vskcqLTQ);
            return false;
        }
        containerActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.TEyEX
            @Override // java.lang.Runnable
            public final void run() {
                Ncz6mJ.wtGiK9b(phoenixAuthenticateBiometricOnDeviceProvider, containerActivity, str, str2, str3, this, h5Event);
            }
        });
        return true;
    }

    @Override // Fi.HicDZW
    public boolean oZ7qYn(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.eLbhX59K(this, h5Event, rfq3aa8);
    }

    public final boolean oyaOvpOs(H5Event h5Event) throws JSONException {
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
            return false;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthenticateBiometricOnDeviceProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthenticateBiometricOnDeviceProvider phoenixAuthenticateBiometricOnDeviceProvider = (PhoenixAuthenticateBiometricOnDeviceProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthenticateBiometricOnDeviceProvider == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
            return false;
        }
        int iCanAuthenticateBiometric = phoenixAuthenticateBiometricOnDeviceProvider.canAuthenticateBiometric(containerActivity);
        int iN84TFkA9 = n84TFkA9(h5Event);
        addDataInResult("success", Boolean.TRUE);
        addDataInResult(this.xINpNt2d, Integer.valueOf(iCanAuthenticateBiometric));
        addDataInResult(this.fdmP9GD, Integer.valueOf(iN84TFkA9));
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    @Override // Fi.HicDZW
    public boolean rjljd6i(H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
        return Fi.GU39Hcg.MY3jR.zDWsfFRp(this, h5Event, rfq3aa8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean sMxPLer(H5Event h5Event, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity) throws JSONException, PackageManager.NameNotFoundException {
        String language;
        Configuration configuration;
        LocaleList locales;
        Locale locale;
        String action$phoenix_release = h5Event.getAction$phoenix_release();
        if (action$phoenix_release != null) {
            String uniqueDeviceId = null;
            switch (action$phoenix_release.hashCode()) {
                case -1659987207:
                    if (action$phoenix_release.equals("paytmIsPlaystoreInstall")) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, Boolean.valueOf(fk0tr(activity)), false, 4, null);
                        return true;
                    }
                    break;
                case -947307865:
                    if (action$phoenix_release.equals("paytmNetworkType")) {
                        if (fc6oya3h.RFQ3AA8.eszJ2B0a(activity, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, mK94T(activity), false, 4, null);
                            return true;
                        }
                        sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Permission denied");
                        return false;
                    }
                    break;
                case -831844280:
                    if (action$phoenix_release.equals("paytmDeviceManufacturer")) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, Build.MANUFACTURER, false, 4, null);
                        return true;
                    }
                    break;
                case -447728043:
                    if (action$phoenix_release.equals("paytmGetDeviceAuthenticationStatus")) {
                        return oyaOvpOs(h5Event);
                    }
                    break;
                case -405839855:
                    if (action$phoenix_release.equals("paytmDeviceLocale")) {
                        Resources system = Resources.getSystem();
                        if (system == null || (configuration = system.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null || (language = locale.getLanguage()) == null) {
                            language = "";
                        }
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, language, false, 4, null);
                        return true;
                    }
                    break;
                case -102536757:
                    if (action$phoenix_release.equals("paytmAuthenticateOnDevice")) {
                        return egsKh(h5Event);
                    }
                    break;
                case -74041558:
                    if (action$phoenix_release.equals("paytmH5Version")) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.eszJ2B0a(), false, 4, null);
                        return true;
                    }
                    break;
                case 136081978:
                    if (action$phoenix_release.equals("paytmGetAppInfo")) {
                        if (phoenixAppUtilityProvider == null) {
                            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Unable to fetch app info");
                            return false;
                        }
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Context applicationContext = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            JSONObject defaultParams = phoenixAppUtilityProvider.getDefaultParams(applicationContext);
                            defaultParams.put("gps_status", eImdmIyv(activity));
                            addDataInResult("app_info_pt", defaultParams);
                            Result.m429constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        try {
                            Context applicationContext2 = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                            addDataInResult("appVersionCode", Integer.valueOf(phoenixAppUtilityProvider.getVersionCode(applicationContext2)));
                            Result.m429constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th3) {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th3));
                        }
                        try {
                            Context applicationContext3 = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                            addDataInResult("appVersionName", phoenixAppUtilityProvider.getVersionName(applicationContext3));
                            Result.m429constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th4) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th4));
                        }
                        addDataInResult("h5Version", net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.eszJ2B0a());
                        addDataInResult("darkModeEnabled", Boolean.valueOf(Xi.AAnYcst.eszJ2B0a.aXYSYCVY()));
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                        return true;
                    }
                    break;
                case 674346047:
                    if (action$phoenix_release.equals("paytmDeviceImei")) {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) activity.getSystemService(p524r4.HicDZW.KEY_PHONE);
                            if (phoenixAppUtilityProvider != null) {
                                Context applicationContext4 = activity.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                                uniqueDeviceId = phoenixAppUtilityProvider.getUniqueDeviceId(applicationContext4, telephonyManager);
                            }
                            String str = uniqueDeviceId;
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixDeviceInfoPlugin", "getUniqueDeviceId: " + str);
                            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, str, false, 4, null);
                            return true;
                        } catch (Exception e10) {
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixDeviceInfoPlugin", "exception: " + e10.getMessage());
                            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.NOT_FOUND, null, 4, null);
                            return false;
                        }
                    }
                    break;
                case 674483714:
                    if (action$phoenix_release.equals("paytmDeviceName")) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, Build.MODEL, false, 4, null);
                        return true;
                    }
                    break;
                case 838737459:
                    if (action$phoenix_release.equals("paytmOsVersion")) {
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, Build.VERSION.RELEASE, false, 4, null);
                        return true;
                    }
                    break;
                case 1377607544:
                    if (action$phoenix_release.equals("paytmAppVersion")) {
                        PackageInfo packageInfo = activity.getPackageManager().getPackageInfo(activity.getApplicationContext().getPackageName(), 1);
                        addDataInResult("versionCode", Integer.valueOf((int) jjawpar2.MY3jR.eszJ2B0a(packageInfo)));
                        String str2 = packageInfo.versionName;
                        if (str2 != null) {
                            addDataInResult("versionName", str2);
                        }
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                        return true;
                    }
                    break;
                case 1714085202:
                    if (action$phoenix_release.equals("getNetworkType")) {
                        if (fc6oya3h.RFQ3AA8.eszJ2B0a(activity, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                            sendError(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Permission denied");
                            return false;
                        }
                        AAnYcst aAnYcstETQUrp = eTQUrp(activity);
                        addDataInResult("err_msg", "network_type:" + aAnYcstETQUrp.eszJ2B0a());
                        addDataInResult("networkAvailable", Boolean.valueOf(aAnYcstETQUrp.aXYSYCVY()));
                        addDataInResult("networkInfo", aAnYcstETQUrp.eLbhX59K());
                        addDataInResult("networkType", aAnYcstETQUrp.zDWsfFRp());
                        sendSuccessResult(h5Event, null, true);
                        return true;
                    }
                    break;
            }
        }
        return false;
    }

    public final void z3luKc(final H5Event h5Event, KeyguardManager keyguardManager, String str, String str2) {
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableOZ7qYn;
        Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(str, str2);
        if (intentCreateConfirmDeviceCredentialIntent != null) {
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableOZ7qYn = aAnYcstOZ7qYn.oZ7qYn()) != null) {
                observableOZ7qYn.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.FgkUs1
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) throws JSONException {
                        Ncz6mJ.ceTXybVl(this.eszJ2B0a, h5Event, observable, obj);
                    }
                });
            }
            Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
            if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
                return;
            }
            String actionName = getActionName();
            if (actionName == null) {
                actionName = "paytmAuthenticateOnDevice";
            }
            mY3jREszJ2B0a.yxejkub(intentCreateConfirmDeviceCredentialIntent, 65535, actionName);
        }
    }

    @Override // Fi.HicDZW
    public boolean zDWsfFRp(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("SMARTPHOENIX", "PhoenixDeviceInfoPlugin handleEventV2 called from Phoenix Fragment");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (isValidParam(event) && (containerActivity = getContainerActivity()) != null) {
            return c1pvtY(event, phoenixAppUtilityProvider, containerActivity);
        }
        return false;
    }
}
