package net.one97.paytm.oauth.utils.helper;

import M7.U080F;
import android.app.Activity;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.RNKsLmd;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.TPlO3;
import net.one97.paytm.oauth.utils.ZKBAd;
import p475pg.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final QChIE25g aXYSYCVY = new AAnYcst(QChIE25g.mK94T);
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public AAnYcst(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $currentSubscriptionIds;
        final /* synthetic */ boolean $isLoginEvent;
        final /* synthetic */ String $screenName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, boolean z10, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$currentSubscriptionIds = str;
            this.$isLoginEvent = z10;
            this.$screenName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$currentSubscriptionIds, this.$isLoginEvent, this.$screenName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
            String strValueOf = String.valueOf(oAuthPreferenceHelper.wtGiK9b());
            String strNyeBEo = oAuthPreferenceHelper.nyeBEo();
            if (strNyeBEo == null) {
                strNyeBEo = "";
            }
            String str = strNyeBEo;
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            List listSplit$default2 = !TextUtils.isEmpty(this.$currentSubscriptionIds) ? StringsKt.split$default((CharSequence) this.$currentSubscriptionIds, new String[]{","}, false, 0, 6, (Object) null) : new ArrayList();
            boolean z10 = listSplit$default.size() > listSplit$default2.size() ? !listSplit$default2.contains(strValueOf) : false;
            if (this.$isLoginEvent) {
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("sim_detail_login", this.$screenName, str, (String) null, strValueOf, 0, (String) null, 104, (DefaultConstructorMarker) null));
            } else if (z10 && !oAuthPreferenceHelper.ydGaB1bU()) {
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("sim_remove", this.$screenName, this.$currentSubscriptionIds, (String) null, strValueOf, 0, (String) null, 104, (DefaultConstructorMarker) null));
                oAuthPreferenceHelper.ax4dV(true);
            } else {
                if (StringsKt.contains$default((CharSequence) this.$currentSubscriptionIds, (CharSequence) strValueOf, false, 2, (Object) null) || oAuthPreferenceHelper.ydGaB1bU()) {
                    return Unit.INSTANCE;
                }
                OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("sim_change", this.$screenName, this.$currentSubscriptionIds, (String) null, strValueOf, 0, (String) null, 104, (DefaultConstructorMarker) null));
                oAuthPreferenceHelper.ax4dV(true);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(FragmentManager fragmentManager, String str, com.paytm.utility.pds.eventflux.HicDZW pdsResultModel) {
        Intrinsics.checkNotNullParameter(pdsResultModel, "pdsResultModel");
        TPlO3.MY3jR mY3jR = TPlO3.eszJ2B0a;
        String name = RNKsLmd.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        mY3jR.eszJ2B0a(pdsResultModel, fragmentManager, str, name);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void mTWLV(JQAVH jqavh, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        jqavh.yxejkub(str, str2, z10);
    }

    public static final Unit osx7Pl0E(FragmentManager fragmentManager, int i10, int i11) {
        eszJ2B0a.zPJpxWz(fragmentManager, i10, i11);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(Function0 function0, com.paytm.utility.pds.eventflux.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Function1 function1, com.paytm.utility.pds.eventflux.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function1.invoke(it2);
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(final FragmentManager fragmentManager, Activity activity) {
        String strOZ7qYn = oZ7qYn(activity);
        String simpleName = activity != null ? activity.getClass().getSimpleName() : "";
        if (OAuthUtils.fk0tr() && OAuthUtils.eTQUrp()) {
            mTWLV(this, strOZ7qYn, simpleName, false, 4, null);
        }
        final String str = simpleName;
        if (TextUtils.isEmpty(strOZ7qYn)) {
            return;
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (TextUtils.isEmpty(oAuthPreferenceHelper.nyeBEo())) {
            oAuthPreferenceHelper.cNOKsX(strOZ7qYn);
            return;
        }
        if (!rjljd6i(activity) && p261ig.LNd998w.bsO5Vo().mTWLV() && OAuthUtils.fk0tr()) {
            List listSplit$default = StringsKt.split$default((CharSequence) strOZ7qYn, new String[]{","}, false, 0, 6, (Object) null);
            String strNyeBEo = oAuthPreferenceHelper.nyeBEo();
            if (ZKBAd.eszJ2B0a(StringsKt.split$default((CharSequence) (strNyeBEo == null ? "" : strNyeBEo), new String[]{","}, false, 0, 6, (Object) null), listSplit$default)) {
                return;
            }
            rJCQt16();
            String strPIeOLUO0 = p261ig.LNd998w.bsO5Vo().pIeOLUO0();
            Intrinsics.checkNotNullExpressionValue(strPIeOLUO0, "getSimChangedReminderIntervals(...)");
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) strPIeOLUO0, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
            int iMK94T = oAuthPreferenceHelper.mK94T();
            if (iMK94T >= strArr.length) {
                iMK94T = strArr.length - 1;
            }
            int i10 = Integer.parseInt(strArr[iMK94T]);
            final int iK1RnCK1W = p261ig.LNd998w.bsO5Vo().k1RnCK1W();
            final int iEImdmIyv = oAuthPreferenceHelper.eImdmIyv();
            if (System.currentTimeMillis() - oAuthPreferenceHelper.eTQUrp() <= ((long) (i10 * SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000 || iEImdmIyv > iK1RnCK1W || fragmentManager == null || activity == null) {
                return;
            }
            qLLw0g((AppCompatActivity) activity, new Function0() { // from class: net.one97.paytm.oauth.utils.helper.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JQAVH.osx7Pl0E(fragmentManager, iEImdmIyv, iK1RnCK1W);
                }
            }, new Function1() { // from class: net.one97.paytm.oauth.utils.helper.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.dUI84(fragmentManager, str, (com.paytm.utility.pds.eventflux.HicDZW) obj);
                }
            });
        }
    }

    public final String oZ7qYn(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                return "";
            }
            Object systemService = context.getSystemService("telephony_subscription_service");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
            List<SubscriptionInfo> activeSubscriptionInfoList = ((SubscriptionManager) systemService).getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList == null) {
                return "";
            }
            activeSubscriptionInfoList.size();
            StringBuilder sb2 = new StringBuilder();
            int size = activeSubscriptionInfoList.size();
            for (int i10 = 0; i10 < size; i10++) {
                activeSubscriptionInfoList.get(i10).getSubscriptionId();
                sb2.append(activeSubscriptionInfoList.get(i10).getSubscriptionId());
                if (i10 != activeSubscriptionInfoList.size() - 1) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        } catch (NullPointerException e10) {
            e10.getMessage();
            return "";
        } catch (SecurityException e11) {
            e11.getMessage();
            return "";
        }
    }

    public final void qLLw0g(AppCompatActivity appCompatActivity, final Function0 function0, final Function1 function1) {
        U080F.MY3jR mY3jRRjljd6i = new U080F.MY3jR().uYRSwDm(CJRCommonNetworkCall.VerticalId.AUTH).oZ7qYn(M7.JQAVH.AJRMainActivity).qLLw0g(M7.LNd998w.AUTH_SIM_CHANGE).rjljd6i(appCompatActivity);
        String simpleName = appCompatActivity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mY3jRRjljd6i.q1ORKN(simpleName).dUI84(new Function1() { // from class: net.one97.paytm.oauth.utils.helper.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.q1ORKN(function0, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).osx7Pl0E(new Function1() { // from class: net.one97.paytm.oauth.utils.helper.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.uTIfLNK0(function1, (com.paytm.utility.pds.eventflux.HicDZW) obj);
            }
        }).zDWsfFRp();
    }

    public final void rJCQt16() {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        if (Intrinsics.areEqual(oAuthPreferenceHelper.mTWLV(), SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) || Intrinsics.areEqual(oAuthPreferenceHelper.mTWLV(), "device_binding_intervene") || oAuthPreferenceHelper.wtGiK9b() != 0) {
            return;
        }
        oAuthPreferenceHelper.u4hrVG5i(-1);
    }

    public final boolean rjljd6i(Activity activity) {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        String strNyeBEo = oAuthPreferenceHelper.nyeBEo();
        if (strNyeBEo == null || ((String) StringsKt.split$default((CharSequence) strNyeBEo, new String[]{","}, false, 0, 6, (Object) null).get(0)).length() <= 2) {
            return false;
        }
        oAuthPreferenceHelper.cNOKsX(eszJ2B0a.oZ7qYn(activity));
        return true;
    }

    public final void uYRSwDm(Activity activity) {
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.cNOKsX(oZ7qYn(activity));
        oAuthPreferenceHelper.sVizei();
    }

    public final void yxejkub(String currentSubscriptionIds, String screenName, boolean z10) {
        Intrinsics.checkNotNullParameter(currentSubscriptionIds, "currentSubscriptionIds");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY())), aXYSYCVY, null, new MY3jR(currentSubscriptionIds, z10, screenName, null), 2, null);
    }

    public final void zPJpxWz(FragmentManager fragmentManager, int i10, int i11) {
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        RNKsLmd rNKsLmdEszJ2B0a = RNKsLmd.INSTANCE.eszJ2B0a();
        rNKsLmdEszJ2B0a.setCancelable(false);
        uvR31TdRtsRj.ivfTYNl(rNKsLmdEszJ2B0a, RNKsLmd.class.getName());
        uvR31TdRtsRj.uTIfLNK0();
        if (i10 < i11) {
            OAuthPreferenceHelper.eszJ2B0a.asrpyB(i10 + 1);
            return;
        }
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        oAuthPreferenceHelper.pIeOLUO0(System.currentTimeMillis());
        oAuthPreferenceHelper.k1RnCK1W(oAuthPreferenceHelper.mK94T() + 1);
        oAuthPreferenceHelper.asrpyB(1);
    }
}
