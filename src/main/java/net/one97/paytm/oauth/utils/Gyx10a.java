package net.one97.paytm.oauth.utils;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.paytm.network.utils.ErrorUtility;
import easypay.manager.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HUx1xD;
import net.one97.paytm.common.entity.PSPInfo;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.ProgressView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Gyx10a {
    public static p445og.RFQ3AA8 aXYSYCVY;
    public static WeakReference eLbhX59K;
    public static final Gyx10a eszJ2B0a = new Gyx10a();
    public static ArrayList ivfTYNl = new ArrayList();
    public static final int osx7Pl0E = 8;
    public static ProgressView zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ p445og.RFQ3AA8 $callback;
        final /* synthetic */ p475pg.JQAVH $checkDebStatus;
        final /* synthetic */ SFMiYa $deviceBindingConfig;
        final /* synthetic */ Ref.ObjectRef<JmXmcSi> $deviceBindingState;
        final /* synthetic */ boolean $fromH5;
        final /* synthetic */ String $mobileNumber;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ AppCompatActivity $activity;
            final /* synthetic */ Bundle $bundle;
            final /* synthetic */ p445og.RFQ3AA8 $callback;
            final /* synthetic */ SFMiYa $deviceBindingConfig;
            final /* synthetic */ Ref.ObjectRef<JmXmcSi> $deviceBindingState;
            final /* synthetic */ String $mobileNumber;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AppCompatActivity appCompatActivity, SFMiYa sFMiYa, String str, Ref.ObjectRef<JmXmcSi> objectRef, Bundle bundle, p445og.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$activity = appCompatActivity;
                this.$deviceBindingConfig = sFMiYa;
                this.$mobileNumber = str;
                this.$deviceBindingState = objectRef;
                this.$bundle = bundle;
                this.$callback = rfq3aa8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final void invokeSuspend$lambda$0(SFMiYa sFMiYa, String str, AppCompatActivity appCompatActivity, Ref.ObjectRef objectRef, Bundle bundle, p445og.RFQ3AA8 rfq3aa8) {
                Gyx10a.eszJ2B0a.mTWLV(sFMiYa, str, appCompatActivity, (JmXmcSi) objectRef.element, bundle, rfq3aa8);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$activity, this.$deviceBindingConfig, this.$mobileNumber, this.$deviceBindingState, this.$bundle, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                final AppCompatActivity appCompatActivity = this.$activity;
                final SFMiYa sFMiYa = this.$deviceBindingConfig;
                final String str = this.$mobileNumber;
                final Ref.ObjectRef<JmXmcSi> objectRef = this.$deviceBindingState;
                final Bundle bundle = this.$bundle;
                final p445og.RFQ3AA8 rfq3aa8 = this.$callback;
                appCompatActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.utils.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        Gyx10a.AAnYcst.MY3jR.invokeSuspend$lambda$0(sFMiYa, str, appCompatActivity, objectRef, bundle, rfq3aa8);
                    }
                });
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(SFMiYa sFMiYa, p445og.RFQ3AA8 rfq3aa8, p475pg.JQAVH jqavh, Bundle bundle, AppCompatActivity appCompatActivity, boolean z10, Ref.ObjectRef<JmXmcSi> objectRef, kotlinx.coroutines.QLaNltKD qLaNltKD, String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$deviceBindingConfig = sFMiYa;
            this.$callback = rfq3aa8;
            this.$checkDebStatus = jqavh;
            this.$bundle = bundle;
            this.$activity = appCompatActivity;
            this.$fromH5 = z10;
            this.$deviceBindingState = objectRef;
            this.$scope = qLaNltKD;
            this.$mobileNumber = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v2, types: [net.one97.paytm.oauth.utils.JmXmcSi] */
        public static final Unit invokeSuspend$lambda$0(SFMiYa sFMiYa, Ref.ObjectRef objectRef, kotlinx.coroutines.QLaNltKD qLaNltKD, AppCompatActivity appCompatActivity, String str, Bundle bundle, p445og.RFQ3AA8 rfq3aa8, JmXmcSi jmXmcSi) {
            if (jmXmcSi == 0 && sFMiYa.getPspIDs().length() == 0) {
                return Unit.INSTANCE;
            }
            if (jmXmcSi == 0) {
                jmXmcSi = JmXmcSi.DEB_ERROR;
            }
            objectRef.element = jmXmcSi;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(appCompatActivity, sFMiYa, str, objectRef, bundle, rfq3aa8, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$deviceBindingConfig, this.$callback, this.$checkDebStatus, this.$bundle, this.$activity, this.$fromH5, this.$deviceBindingState, this.$scope, this.$mobileNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                final SFMiYa sFMiYa = this.$deviceBindingConfig;
                final p445og.RFQ3AA8 rfq3aa8 = this.$callback;
                p475pg.JQAVH jqavh = this.$checkDebStatus;
                final Bundle bundle = this.$bundle;
                final AppCompatActivity appCompatActivity = this.$activity;
                final Ref.ObjectRef<JmXmcSi> objectRef = this.$deviceBindingState;
                final kotlinx.coroutines.QLaNltKD qLaNltKD = this.$scope;
                final String str = this.$mobileNumber;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.oauth.utils.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Gyx10a.AAnYcst.invokeSuspend$lambda$0(sFMiYa, objectRef, qLaNltKD, appCompatActivity, str, bundle, rfq3aa8, (JmXmcSi) obj2);
                    }
                };
                boolean z10 = this.$fromH5;
                this.label = 1;
                if (gyx10a.eTQUrp(sFMiYa, rfq3aa8, jqavh, bundle, true, appCompatActivity, function1, z10, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.this.eTQUrp(null, null, null, null, false, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p475pg.Lx1jI.values().length];
            try {
                iArr[p475pg.Lx1jI.NOT_LOGGED_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p475pg.Lx1jI.PHONE_STATE_PERMISSION_NOT_AVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ p445og.RFQ3AA8 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(p445og.RFQ3AA8 rfq3aa8, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$callback = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p445og.RFQ3AA8 rfq3aa8 = this.$callback;
            Bundle EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            rfq3aa8.onSuccess(EMPTY);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $arg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$arg = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$arg, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$arg;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle = (Bundle) obj2;
            if (bundle.getBoolean("is_continue_with_otp_clicked")) {
                string = "continue_with_otp_clicked";
            } else {
                string = bundle.getString("device_binding_error_type");
                if (string == null) {
                    string = "";
                }
            }
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
            String string2 = bundle.getString("previous_screen");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = bundle.getString("redirectionType");
            if (string3 == null) {
                string3 = "";
            }
            String str = Intrinsics.areEqual(bundle.getString("redirectionType"), "h5_wallet_2fa_success") ? "flow_success" : "flow_failure";
            if (!Intrinsics.areEqual(bundle.getString("redirectionType"), "h5_wallet_2fa_failure")) {
                string = "";
            }
            p261ig.N1vNRFSd.aXYSYCVY(n1vNRFSdUTIfLNK0, applicationContext, "deb_service", "native_flow_invoked", CollectionsKt.arrayListOf(string2, string3, str, string), "login", "", "oauth", null, 128, null);
            String string4 = bundle.getString("redirectionType");
            if (string4 != null) {
                int iHashCode = string4.hashCode();
                if (iHashCode != 655612829) {
                    if (iHashCode == 1436208420 && string4.equals("h5_wallet_2fa_failure")) {
                        boolean z10 = bundle.getBoolean("is_user_cancelled");
                        String string5 = bundle.getString("previous_screen");
                        String string6 = bundle.getString("device_binding_error_type");
                        if (bundle.getBoolean("is_continue_with_otp_clicked")) {
                            p445og.RFQ3AA8 rfq3aa8 = Gyx10a.aXYSYCVY;
                            if (rfq3aa8 != null) {
                                rfq3aa8.onContinueWithOtpClicked();
                            }
                        } else if (string6 != null && string6.length() != 0) {
                            Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                            String string7 = bundle.getString("vertical_name");
                            Gyx10a.egsKh(gyx10a, "device_binding_failure", string7 == null ? "" : string7, string6, null, false, 24, null);
                            p475pg.Lx1jI lx1jIValueOf = p475pg.Lx1jI.valueOf(string6);
                            p445og.RFQ3AA8 rfq3aa9 = Gyx10a.aXYSYCVY;
                            if (rfq3aa9 != null) {
                                rfq3aa9.onFailure(z10, string5 == null ? "" : string5, lx1jIValueOf, bundle);
                            }
                        }
                        Gyx10a.aXYSYCVY = null;
                    }
                } else if (string4.equals("h5_wallet_2fa_success")) {
                    OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                    oAuthPreferenceHelper.gbFHS2(bundle.getString(Ac.RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME));
                    oAuthPreferenceHelper.u4hrVG5i(bundle.getInt(SDKConstants.GA_SUBS_ID));
                    p445og.RFQ3AA8 rfq3aa10 = Gyx10a.aXYSYCVY;
                    if (rfq3aa10 != null) {
                        rfq3aa10.onSuccess(bundle);
                    }
                    Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                    String string8 = bundle.getString("vertical_name");
                    Gyx10a.egsKh(gyx10a2, "device_binding_success", string8 == null ? "" : string8, null, null, false, 28, null);
                    OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_DEVICE_BINDING_SUCCESS, true);
                    Gyx10a.aXYSYCVY = null;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ p445og.RFQ3AA8 $callback;
        final /* synthetic */ p475pg.JQAVH $debCheckStatus;
        final /* synthetic */ SFMiYa $deviceBindingConfig;
        final /* synthetic */ Function1<JmXmcSi, Unit> $deviceBindingStateCallback;
        final /* synthetic */ boolean $fromH5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(SFMiYa sFMiYa, p445og.RFQ3AA8 rfq3aa8, p475pg.JQAVH jqavh, Bundle bundle, AppCompatActivity appCompatActivity, boolean z10, Function1<? super JmXmcSi, Unit> function1, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$deviceBindingConfig = sFMiYa;
            this.$callback = rfq3aa8;
            this.$debCheckStatus = jqavh;
            this.$bundle = bundle;
            this.$activity = appCompatActivity;
            this.$fromH5 = z10;
            this.$deviceBindingStateCallback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Function1 function1, JmXmcSi jmXmcSi) {
            function1.invoke(jmXmcSi);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$deviceBindingConfig, this.$callback, this.$debCheckStatus, this.$bundle, this.$activity, this.$fromH5, this.$deviceBindingStateCallback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                SFMiYa sFMiYa = this.$deviceBindingConfig;
                p445og.RFQ3AA8 rfq3aa8 = this.$callback;
                p475pg.JQAVH jqavh = this.$debCheckStatus;
                Bundle bundle = this.$bundle;
                AppCompatActivity appCompatActivity = this.$activity;
                final Function1<JmXmcSi, Unit> function1 = this.$deviceBindingStateCallback;
                Function1 function2 = new Function1() { // from class: net.one97.paytm.oauth.utils.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Gyx10a.W7Cnq5.invokeSuspend$lambda$0(function1, (JmXmcSi) obj2);
                    }
                };
                boolean z10 = this.$fromH5;
                this.label = 1;
                if (gyx10a.eTQUrp(sFMiYa, rfq3aa8, jqavh, bundle, false, appCompatActivity, function2, z10, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ AppCompatActivity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(AppCompatActivity appCompatActivity, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$activity = appCompatActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$activity.isFinishing() && !this.$activity.isDestroyed()) {
                Gyx10a.zDWsfFRp = Gyx10a.eszJ2B0a.d3penA(this.$activity);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ boolean bsO5Vo(Gyx10a gyx10a, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return gyx10a.n84TFkA9(str, z10);
    }

    public static final void c1pvtY(Observable observable, Object obj) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new RFQ3AA8(obj, null), 2, null);
    }

    public static /* synthetic */ void egsKh(Gyx10a gyx10a, String str, String str2, String str3, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        gyx10a.z3luKc(str, str2, str3, str4, z10);
    }

    public static /* synthetic */ void fk0tr(Gyx10a gyx10a, String str, ArrayList arrayList, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        gyx10a.gA0EO(str, arrayList, str2, str3);
    }

    public static /* synthetic */ void jdF33N(Gyx10a gyx10a, boolean z10, String str, p475pg.Lx1jI lx1jI, String str2, List list, String str3, boolean z11, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            lx1jI = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 128) != 0) {
            str4 = "";
        }
        gyx10a.wtGiK9b(z10, str, lx1jI, str2, list, str3, z11, str4);
    }

    public static final Unit nyeBEo(AppCompatActivity appCompatActivity, Bundle bundle, SFMiYa sFMiYa, p445og.RFQ3AA8 rfq3aa8, boolean z10, Function1 function1, p475pg.JQAVH debCheckStatus) {
        Intrinsics.checkNotNullParameter(debCheckStatus, "debCheckStatus");
        if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
            eszJ2B0a.yxejkub(appCompatActivity);
        }
        if (debCheckStatus.getErrorType() == p475pg.Lx1jI.NOT_LOGGED_IN) {
            bundle.putBoolean("is_rt_expired", true);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY())), null, null, new W7Cnq5(sFMiYa, rfq3aa8, debCheckStatus, bundle, appCompatActivity, z10, function1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ p475pg.JQAVH oyaOvpOs(Gyx10a gyx10a, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "isDeviceBindingExist";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return gyx10a.rtsRj(str, str2, str3, z10);
    }

    public static /* synthetic */ void zPJpxWz(Gyx10a gyx10a, AppCompatActivity appCompatActivity, SFMiYa sFMiYa, p445og.RFQ3AA8 rfq3aa8, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gyx10a.rjljd6i(appCompatActivity, sFMiYa, rfq3aa8, z10);
    }

    public final void ceTXybVl(p445og.RFQ3AA8 rfq3aa8) {
        aXYSYCVY = rfq3aa8;
    }

    public final ProgressView d3penA(AppCompatActivity appCompatActivity) {
        View viewInflate = LayoutInflater.from(appCompatActivity).inflate(p261ig.Gyx10a.progress_view, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type net.one97.paytm.oauth.fragment.ProgressView");
        ProgressView progressView = (ProgressView) viewInflate;
        progressView.setBackground(new ColorDrawable(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatActivity, p261ig.VVpVRy.transparent)));
        Window window = appCompatActivity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        layoutParams.flags = 8;
        layoutParams.format = -3;
        WindowManager windowManager = window.getWindowManager();
        if (windowManager != null) {
            windowManager.addView(progressView, layoutParams);
        }
        return progressView;
    }

    public final p475pg.JQAVH eImdmIyv(String str, String str2, boolean z10) {
        List listEmptyList;
        String subscriptionId;
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        p475pg.Lx1jI lx1jIELbhX59K = jg4Z0Io9.eLbhX59K();
        if (lx1jIELbhX59K != null) {
            int i10 = MY3jR.eszJ2B0a[lx1jIELbhX59K.ordinal()];
            if (i10 == 1) {
                p475pg.Lx1jI lx1jI = p475pg.Lx1jI.NOT_LOGGED_IN;
                jdF33N(this, false, str, lx1jI, null, null, str2, z10, null, Constants.ACTION_UID_VIEWER, null);
                return new p475pg.JQAVH(false, lx1jI, "not_logged_in", null, 8, null);
            }
            if (i10 != 2) {
                p475pg.Lx1jI lx1jI2 = p475pg.Lx1jI.NO_SIM_CARD_FOUND;
                jdF33N(this, false, str, lx1jI2, null, null, str2, z10, null, Constants.ACTION_UID_VIEWER, null);
                return new p475pg.JQAVH(false, lx1jI2, "NO_SIM_CARD_FOUND", null, 8, null);
            }
            p475pg.Lx1jI lx1jI3 = p475pg.Lx1jI.PHONE_STATE_PERMISSION_NOT_AVAILABLE;
            jdF33N(this, false, str, lx1jI3, null, null, str2, z10, null, Constants.ACTION_UID_VIEWER, null);
            return new p475pg.JQAVH(false, lx1jI3, "PHONE_STATE_PERMISSION_NOT_AVAILABLE", null, 8, null);
        }
        PSPInfo pSPInfoQLLw0g = jg4Z0Io9.qLLw0g(Ac.RFQ3AA8.GTM_POSTPAID_OCL);
        String strZPJpxWz = jg4Z0Io9.zPJpxWz();
        boolean zEquals = StringsKt.equals(pSPInfoQLLw0g != null ? pSPInfoQLLw0g.isIntervene() : null, "true", true);
        if (strZPJpxWz.length() <= 0 && !zEquals) {
            if (pSPInfoQLLw0g == null || (subscriptionId = pSPInfoQLLw0g.getSubscriptionId()) == null || (listEmptyList = StringsKt.split$default((CharSequence) subscriptionId, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            String strJAM6dcNA = OAuthUtils.jAM6dcNA(applicationContext);
            Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getIccidsOrSubscriptionIds(...)");
            if (!CollectionsKt.intersect(StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{","}, false, 0, 6, (Object) null), CollectionsKt.toSet(listEmptyList)).isEmpty()) {
                jdF33N(this, true, str, null, null, null, str2, z10, null, Constants.ACTION_DELAY_PASSWORD_FOUND, null);
                return new p475pg.JQAVH(true, null, null, null, 14, null);
            }
            p475pg.Lx1jI lx1jI4 = p475pg.Lx1jI.SIM_MISMATCH;
            jdF33N(this, false, str, lx1jI4, null, null, str2, z10, null, Constants.ACTION_UID_VIEWER, null);
            return new p475pg.JQAVH(false, lx1jI4, "sim_mismatch", null, 8, null);
        }
        String str3 = "deb_info_not_available";
        if (!Intrinsics.areEqual(strZPJpxWz, "deb_info_not_available")) {
            str3 = "psp_deb_does_not_exist";
            if (!Intrinsics.areEqual(strZPJpxWz, "psp_deb_does_not_exist")) {
                str3 = "device_id_mismatch";
                if (!Intrinsics.areEqual(strZPJpxWz, "device_id_mismatch")) {
                    str3 = zEquals ? "is_intervene" : "";
                }
            }
        }
        String str4 = str3;
        p475pg.Lx1jI lx1jI5 = p475pg.Lx1jI.DEB_DOES_NOT_EXIST;
        jdF33N(this, false, str, lx1jI5, "stored device id : " + OAuthPreferenceHelper.eszJ2B0a.rjljd6i() + " current device id : " + UjGBKKw.ivfTYNl(null, 1, null) + " isIntervene : " + zEquals, null, str2, z10, null, 144, null);
        return new p475pg.JQAVH(false, lx1jI5, str4, null, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014b, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r5, r8, r6) == r7) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01f3, code lost:
    
        if (net.one97.paytm.oauth.utils.helper.AAnYcst.aXYSYCVY(r1, r5, r9, r3, false, r4, r6, 8, null) == r7) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eTQUrp(net.one97.paytm.oauth.utils.SFMiYa r18, p445og.RFQ3AA8 r19, p475pg.JQAVH r20, android.os.Bundle r21, boolean r22, androidx.appcompat.app.AppCompatActivity r23, kotlin.jvm.functions.Function1 r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.utils.Gyx10a.eTQUrp(net.one97.paytm.oauth.utils.SFMiYa, og.RFQ3AA8, pg.JQAVH, android.os.Bundle, boolean, androidx.appcompat.app.AppCompatActivity, kotlin.jvm.functions.Function1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void gA0EO(String action, ArrayList labels, String str, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", action, labels, str, screenName, OAuthUtils.nyeBEo(OauthModule.uTIfLNK0().getApplicationContext(), p261ig.LNd998w.bsO5Vo().jdF33N()) ? "OAUTH_H5" : "oauth", null, 128, null);
    }

    public final p475pg.JQAVH jAM6dcNA(String verticalId, String pspIDs) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(pspIDs, "pspIDs");
        return oyaOvpOs(this, verticalId, pspIDs, null, false, 12, null);
    }

    public final p475pg.JQAVH mK94T(String str, String str2, String str3, boolean z10) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            arrayList.add(Jg4Z0Io9.eszJ2B0a.rjljd6i((String) it2.next()));
        }
        jdF33N(this, true, str2, null, null, arrayList, str3, z10, str, 12, null);
        return new p475pg.JQAVH(true, null, null, CollectionsKt.toList(arrayList), 6, null);
    }

    public final void mTWLV(SFMiYa sFMiYa, String str, AppCompatActivity appCompatActivity, JmXmcSi jmXmcSi, Bundle bundle, p445og.RFQ3AA8 rfq3aa8) {
        String string;
        bundle.putString("login_mobile", str);
        bundle.putString("country_isd_code", p497q7.Lx1jI.wsnPLH(appCompatActivity));
        bundle.putString("country_iso_code", OAuthPreferenceHelper.eszJ2B0a.jdF33N());
        bundle.putBoolean("show_continue_with_otp", sFMiYa.getShowContinueWithOtp());
        bundle.putString("psp_ids", sFMiYa.getPspIDs());
        if (!bundle.containsKey("secondary_psp_ids") || (string = bundle.getString("secondary_psp_ids", "")) == null || string.length() == 0) {
            bundle.putString("secondary_psp_ids", sFMiYa.getSecondaryPspIDs());
        }
        bundle.putBoolean("is_custom_handling_for_continue_with_otp", sFMiYa.getIsCustomHandlingForContinueWithOtp());
        bundle.putBoolean("auto_device_binding", sFMiYa.getAutoDeviceBinding());
        bundle.putString("deb_service_vertical_flow_name", sFMiYa.getFlowName());
        bundle.putString("device_binding_flow", "sms");
        bundle.putString("login_signup_flow", "tp_login_register");
        bundle.putString("vertical_name", sFMiYa.getVerticalName());
        bundle.putBoolean("is_force_device_binding", sFMiYa.getIsForceDeviceBinding());
        bundle.putString("screen_name", sFMiYa.getScreenName());
        ceTXybVl(rfq3aa8);
        bundle.putString("device_binding_state_name", jmXmcSi.name());
        eLbhX59K = new WeakReference(appCompatActivity);
        if (str == null) {
            str = "";
        }
        net.one97.paytm.oauth.h5.AliKj1I.bsO5Vo(appCompatActivity, "device_binding_wallet_2FA", str, bundle, new WeakReference(rfq3aa8));
    }

    public final boolean n84TFkA9(String verticalId, boolean z10) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (oyaOvpOs(this, verticalId, null, null, z10, 6, null).getSuccess()) {
            return true;
        }
        if (ivfTYNl.isEmpty()) {
            ivfTYNl = uTIfLNK0();
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(ivfTYNl, ",", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "ptaxis,ptyes,ptsbi,pthdfc,paytm,ocl";
        }
        p475pg.JQAVH jqavhOyaOvpOs = oyaOvpOs(this, verticalId, strJoinToString$default, null, z10, 4, null);
        if (jqavhOyaOvpOs.getPspIDsStatus() == null) {
            return false;
        }
        Iterator<p475pg.XR9Xco> it2 = jqavhOyaOvpOs.getPspIDsStatus().iterator();
        while (it2.hasNext()) {
            if (it2.next().getSuccess()) {
                return true;
            }
        }
        return false;
    }

    public final void oZ7qYn(AppCompatActivity activity, SFMiYa deviceBindingConfig, p445og.RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        zPJpxWz(this, activity, deviceBindingConfig, callback, false, 8, null);
    }

    public final JmXmcSi q1ORKN(boolean z10, AppCompatActivity appCompatActivity, String str) {
        if (z10) {
            return net.one97.paytm.oauth.fragment.H8UuVVi.eszJ2B0a.ivfTYNl(appCompatActivity, str, p497q7.Lx1jI.wsnPLH(appCompatActivity)) ? JmXmcSi.SHOW_PROGRESS : JmXmcSi.INITIATE_DEB_SERVICE;
        }
        return JmXmcSi.INITIATE_DEB_SERVICE;
    }

    public final PSPInfo qLLw0g(String pspID) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        return Jg4Z0Io9.eszJ2B0a.qLLw0g(pspID);
    }

    public final p475pg.JQAVH rJCQt16(String verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return oyaOvpOs(this, verticalId, null, null, false, 14, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, net.one97.paytm.oauth.utils.JmXmcSi] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, net.one97.paytm.oauth.utils.JmXmcSi] */
    public final void rjljd6i(AppCompatActivity activity, SFMiYa deviceBindingConfig, p445og.RFQ3AA8 callback, boolean z10) {
        String lowerCase;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean zEquals = StringsKt.equals(deviceBindingConfig.getVerticalName(), ErrorUtility.AUTH, true);
        String json = new Gson().toJson(deviceBindingConfig);
        String verticalName = deviceBindingConfig.getVerticalName();
        String str2 = zEquals ? "" : json;
        Intrinsics.checkNotNull(str2);
        egsKh(this, "deb_service_requested", verticalName, str2, null, false, 24, null);
        p475pg.JQAVH jqavhRtsRj = rtsRj(deviceBindingConfig.getVerticalName(), deviceBindingConfig.getPspIDs(), "checkAndInitiateDeviceBinding", z10);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = JmXmcSi.INITIATE_DEB_SERVICE;
        String mobileNumber = deviceBindingConfig.getMobileNumber();
        String strIQPti = (mobileNumber == null || mobileNumber.length() == 0) ? p497q7.Lx1jI.iQPti(activity) : deviceBindingConfig.getMobileNumber();
        Bundle bundle = deviceBindingConfig.getMetaInfo() == null ? new Bundle() : new Bundle(deviceBindingConfig.getMetaInfo());
        if (!jqavhRtsRj.getSuccess() && jqavhRtsRj.getErrorType() != null && Jg4Z0Io9.eszJ2B0a.oZ7qYn(jqavhRtsRj.getErrorType()) && !deviceBindingConfig.getIsUPIPluginSdk()) {
            p475pg.Lx1jI errorType = jqavhRtsRj.getErrorType();
            Bundle EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            callback.onFailure(false, "", errorType, EMPTY);
            return;
        }
        String debFailReason = jqavhRtsRj.getDebFailReason();
        if (debFailReason != null) {
            lowerCase = debFailReason.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        if (!(deviceBindingConfig.getIsForceDeviceBinding() && jqavhRtsRj.getSuccess()) && deviceBindingConfig.getPspIDs().length() <= 0) {
            str = "oauth_deb_failed";
        } else {
            String debInitReason = deviceBindingConfig.getDebInitReason();
            if (debInitReason == null) {
                debInitReason = "";
            }
            Locale locale = Locale.ROOT;
            String lowerCase2 = debInitReason.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String debInitSubReason = deviceBindingConfig.getDebInitSubReason();
            String lowerCase3 = (debInitSubReason != null ? debInitSubReason : "").toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            str = lowerCase2;
            lowerCase = lowerCase3;
        }
        bundle.putString("deb_init_sub_reason", lowerCase);
        bundle.putString("deb_init_reason", str);
        bundle.putString("login_mobile", strIQPti);
        bundle.putBoolean("is_from_h5", z10);
        if (!deviceBindingConfig.getIsForceDeviceBinding()) {
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AAnYcst(deviceBindingConfig, callback, jqavhRtsRj, bundle, activity, z10, objectRef, qLaNltKDEszJ2B0a, strIQPti, null), 3, null);
        } else {
            ?? Q1ORKN = q1ORKN(deviceBindingConfig.getAutoDeviceBinding(), activity, strIQPti);
            objectRef.element = Q1ORKN;
            mTWLV(deviceBindingConfig, strIQPti, activity, Q1ORKN, bundle, callback);
        }
    }

    public final p475pg.JQAVH rtsRj(String verticalId, String pspIDs, String fromFunctionName, boolean z10) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(pspIDs, "pspIDs");
        Intrinsics.checkNotNullParameter(fromFunctionName, "fromFunctionName");
        if (verticalId.length() != 0) {
            return pspIDs.length() == 0 ? eImdmIyv(verticalId, fromFunctionName, z10) : mK94T(pspIDs, verticalId, fromFunctionName, z10);
        }
        p475pg.Lx1jI lx1jI = p475pg.Lx1jI.MANDATORY_PARAMS_MISSING;
        jdF33N(this, false, verticalId, lx1jI, null, null, fromFunctionName, z10, null, Constants.ACTION_UID_VIEWER, null);
        return new p475pg.JQAVH(false, lx1jI, "vertical_name_empty", null, 8, null);
    }

    public final void sMxPLer() {
        net.one97.paytm.oauth.h5.Qq2TyU2J.dUI84().addObserver(new Observer() { // from class: net.one97.paytm.oauth.utils.VI3TfJlk
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                Gyx10a.c1pvtY(observable, obj);
            }
        });
    }

    public final ArrayList uTIfLNK0() {
        String strRJCQt16 = OAuthPreferenceHelper.eszJ2B0a.rJCQt16();
        if (strRJCQt16 == null) {
            strRJCQt16 = "";
        }
        ArrayList arrayList = new ArrayList();
        if (strRJCQt16.length() > 0) {
            try {
                JSONArray jSONArrayNames = new JSONObject(strRJCQt16).names();
                if (jSONArrayNames != null) {
                    int length = jSONArrayNames.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        arrayList.add(jSONArrayNames.getString(i10));
                    }
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        return arrayList;
    }

    public final StringBuilder uYRSwDm(List list) {
        String subReason;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            int i11 = i10 + 1;
            p475pg.XR9Xco xR9Xco = (p475pg.XR9Xco) it2.next();
            if (xR9Xco.getSuccess()) {
                subReason = "success";
            } else {
                subReason = xR9Xco.getSubReason();
                if (subReason == null) {
                    subReason = "unknown_reason";
                }
            }
            sb2.append(xR9Xco.getPspID() + p497q7.SFMiYa.COLON + subReason);
            if (i10 < list.size() - 1) {
                sb2.append(", ");
            }
            i10 = i11;
        }
        sb2.append("}");
        return sb2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    public final void wtGiK9b(boolean z10, String str, p475pg.Lx1jI lx1jI, String str2, List list, String str3, boolean z11, String str4) {
        String strName;
        String string;
        String strJAM6dcNA;
        String strRJCQt16;
        String str5;
        String str6;
        String str7;
        String str8;
        String subscriptionId;
        String subscriptionId2;
        if (StringsKt.equals(str, "NETWORK_INTERNAL", true)) {
            return;
        }
        String strRJCQt17 = OAuthPreferenceHelper.eszJ2B0a.rJCQt16();
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        PSPInfo pSPInfoQLLw0g = jg4Z0Io9.qLLw0g(Ac.RFQ3AA8.GTM_POSTPAID_OCL);
        StringBuilder sbUYRSwDm = uYRSwDm(list);
        if (lx1jI == null || (strName = lx1jI.name()) == null) {
            strName = "success";
        }
        String str9 = str2 == null ? "" : str2;
        String strUYRSwDm = jg4Z0Io9.uYRSwDm("Input");
        String strUTIfLNK0 = jg4Z0Io9.uTIfLNK0("SP");
        if (str4.length() == 0) {
            string = "NA";
        } else {
            string = sbUYRSwDm.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (strRJCQt17 == null || strRJCQt17.length() == 0) {
            strRJCQt17 = "NA";
        }
        z3luKc("check_device_binding_exist", str, strName, str9 + "/" + strUYRSwDm + "/" + strUTIfLNK0 + "/" + str + "/" + str3 + "/pspIds:" + string + "/pspInfoList:" + strRJCQt17, z11);
        if (list.isEmpty()) {
            strJAM6dcNA = z10 ? "pass" : "fail";
        } else {
            strJAM6dcNA = jg4Z0Io9.jAM6dcNA(list);
        }
        String str10 = strJAM6dcNA;
        if (list.isEmpty()) {
            if (lx1jI == null || (strRJCQt16 = lx1jI.name()) == null) {
                str5 = "";
            }
            if (pSPInfoQLLw0g != null || (subscriptionId2 = pSPInfoQLLw0g.getSubscriptionId()) == null) {
                str6 = "";
            } else {
                str6 = subscriptionId2;
            }
            String strIvfTYNl = UjGBKKw.ivfTYNl(null, 1, null);
            if (pSPInfoQLLw0g != null || (subscriptionId = pSPInfoQLLw0g.getSubscriptionId()) == null) {
                str7 = "";
            } else {
                str7 = subscriptionId;
            }
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str10, str5, str6, strIvfTYNl, str7, str + "/" + str3);
            if (list.isEmpty()) {
                str8 = "tp_login";
            } else {
                str8 = "psp_deb";
            }
            gA0EO("device_binding_check_done", arrayListArrayListOf, str8, "");
        }
        strRJCQt16 = jg4Z0Io9.rJCQt16(list);
        str5 = strRJCQt16;
        if (pSPInfoQLLw0g != null) {
            str6 = "";
        } else {
            str6 = "";
        }
        String strIvfTYNl2 = UjGBKKw.ivfTYNl(null, 1, null);
        if (pSPInfoQLLw0g != null) {
            str7 = "";
        } else {
            str7 = "";
        }
        ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(str10, str5, str6, strIvfTYNl2, str7, str + "/" + str3);
        if (list.isEmpty()) {
            str8 = "psp_deb";
        } else {
            str8 = "tp_login";
        }
        gA0EO("device_binding_check_done", arrayListArrayListOf2, str8, "");
    }

    public final void yxejkub(AppCompatActivity appCompatActivity) {
        ProgressView progressView;
        Window window = appCompatActivity.getWindow();
        if ((window != null ? window.getWindowManager() : null) == null || (progressView = zDWsfFRp) == null) {
            return;
        }
        if ((progressView != null ? progressView.getWindowToken() : null) != null) {
            WindowManager windowManager = appCompatActivity.getWindow().getWindowManager();
            if (windowManager != null) {
                windowManager.removeView(zDWsfFRp);
            }
            zDWsfFRp = null;
        }
    }

    public final void z3luKc(String str, String str2, String str3, String str4, boolean z10) {
        String str5;
        if (z10) {
            str5 = "isFromH5:" + z10;
        } else {
            str5 = "";
        }
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("device_binding_service", str4, str2, str3, str, 0, null, null, str5, 224, null));
    }
}
