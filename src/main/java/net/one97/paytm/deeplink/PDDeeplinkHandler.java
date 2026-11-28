package net.one97.paytm.deeplink;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.paytm.android.ebd.view.EBDActivity;
import com.paytm.android.pd.common.activities.APDSearchSheet;
import com.paytm.android.pd.scanner.ui.UhFXwfhx;
import com.paytm.android.pd.tobank.activity.APDToBankLanding;
import com.paytm.android.pd.tomobilenew.activities.APDFullToMobile;
import com.paytm.android.receivemoney.activity.APDReceiveMoneyLanding;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pd.PDCommunicatorImpl;
import net.one97.paytm.pd.search.DiscoverySearchProvider;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PDDeeplinkHandler {
    public static MY3jR aXYSYCVY;
    public static BroadcastReceiver eLbhX59K;
    public static final PDDeeplinkHandler eszJ2B0a = new PDDeeplinkHandler();
    public static final kotlinx.coroutines.flow.CWlPQz9u ivfTYNl;
    public static final int osx7Pl0E;
    public static final kotlinx.coroutines.flow.ItX6BnZf zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst {
        public final long aXYSYCVY;
        public final Am.RFQ3AA8 eLbhX59K;
        public final long eszJ2B0a;

        public AAnYcst(long j10, long j11, Am.RFQ3AA8 container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
            this.eLbhX59K = container;
        }

        public final long aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final long eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final Am.RFQ3AA8 eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((Long.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "ScannerUIContainerWithTimeValue(moduleInitTime=" + this.eszJ2B0a + ", containerCreationTime=" + this.aXYSYCVY + ", container=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PDDeeplinkHandler.this.uTIfLNK0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface MY3jR {
        Object q1ORKN(MPCChatChannel mPCChatChannel, Continuation continuation);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.reminders.usecase.LNd998w lNd998wGA0EO = p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().gA0EO();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(1);
                jSONArray.put(2);
                this.label = 1;
                if (lNd998wGA0EO.eszJ2B0a(jSONArray, "paytm_home", this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeepLinkData $deepLinkData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(DeepLinkData deepLinkData, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$deepLinkData = deepLinkData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$deepLinkData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String queryParameter;
            String queryParameter2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Uri mDeepLinkUri = this.$deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("recPayId")) == null) {
                    return Unit.INSTANCE;
                }
                Uri mDeepLinkUri2 = this.$deepLinkData.getMDeepLinkUri();
                if (mDeepLinkUri2 == null || (queryParameter2 = mDeepLinkUri2.getQueryParameter("source")) == null) {
                    queryParameter2 = "no_source_deeplink";
                }
                com.paytm.android.pd.tomobilenew.reminders.usecase.U080F u080fRjljd6i = p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().rjljd6i();
                this.label = 1;
                if (u080fRjljd6i.eszJ2B0a(queryParameter, queryParameter2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/deeplink/PDDeeplinkHandler$ReceiveMoneyManagerVM;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "q621agW", "()Z", "Lcom/paytm/android/receivemoney/MY3jR;", "njNibPNp", "Lcom/paytm/android/receivemoney/MY3jR;", "hdY4U1I", "()Lcom/paytm/android/receivemoney/MY3jR;", "wsnPLH", "(Lcom/paytm/android/receivemoney/MY3jR;)V", "receiveMoneyManager", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReceiveMoneyManagerVM extends androidx.lifecycle.Q5YIo {

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
        public com.paytm.android.receivemoney.MY3jR receiveMoneyManager;

        public final com.paytm.android.receivemoney.MY3jR hdY4U1I() {
            com.paytm.android.receivemoney.MY3jR mY3jR = this.receiveMoneyManager;
            if (mY3jR != null) {
                return mY3jR;
            }
            Intrinsics.throwUninitializedPropertyAccessException("receiveMoneyManager");
            return null;
        }

        public final boolean q621agW() {
            return this.receiveMoneyManager != null;
        }

        public final void wsnPLH(com.paytm.android.receivemoney.MY3jR mY3jR) {
            Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
            this.receiveMoneyManager = mY3jR;
        }
    }

    static {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(F4.MY3jR.ALREADY_LOGGED_IN);
        zDWsfFRp = itX6BnZfEszJ2B0a;
        ivfTYNl = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        osx7Pl0E = 8;
    }

    public final boolean aXYSYCVY(DeepLinkData deepLinkData) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            lowerCase = urlType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -121207376) {
                if (iHashCode != 1213267551) {
                    if (iHashCode == 1686595205 && lowerCase.equals("cash_wallet")) {
                        return StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_enter_bankaccount", true) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "receive_money_qr", false, 2, null);
                    }
                } else if (lowerCase.equals("scan_tomobile")) {
                    return true;
                }
            } else if (lowerCase.equals("discovery")) {
                return StringsKt.equals(deepLinkData.getMFeatureType(), "standalone_tomobile", true) || StringsKt.equals(deepLinkData.getMFeatureType(), "tabbed_tomobile", true) || StringsKt.equals(deepLinkData.getMFeatureType(), "reminderMarkAsPaid", true) || StringsKt.equals$default(deepLinkData.getMFeatureType(), "discovery_reminders", false, 2, null);
            }
        }
        return false;
    }

    public final void bsO5Vo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().z3luKc().invoke();
    }

    public final void c1pvtY(Context context, MPDSearchConfig searchConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
        qLLw0g(context);
        APDSearchSheet.Companion.aXYSYCVY(APDSearchSheet.INSTANCE, context, searchConfig, false, false, 12, null);
    }

    public final com.paytm.android.receivemoney.MY3jR dUI84(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        qLLw0g(applicationContext);
        return osx7Pl0E(activity);
    }

    public final void eImdmIyv(Context context, MPCChatChannel channel, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(source, "source");
        qLLw0g(context);
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().eImdmIyv().eLbhX59K(context, channel, source);
    }

    public final DiscoverySearchProvider eLbhX59K(Context context, kotlinx.coroutines.QLaNltKD scope, MPCChatSourceTracker sourceTracker, net.one97.paytm.pd.search.MY3jR callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        qLLw0g(context);
        z3.AAnYcst.MY3jR mY3jR = p760z3.AAnYcst.zDWsfFRp;
        O3.RFQ3AA8 rfq3aa8OyaOvpOs = mY3jR.eszJ2B0a().eLbhX59K().oyaOvpOs();
        Intrinsics.checkNotNull(rfq3aa8OyaOvpOs, "null cannot be cast to non-null type net.one97.paytm.pd.PDCommunicatorImpl");
        return new DiscoverySearchProvider(context, sourceTracker, callBack, (PDCommunicatorImpl) rfq3aa8OyaOvpOs, ChatDeepLinkHandler.eszJ2B0a, ChatDeepLinkHandler.uTIfLNK0(context), new net.one97.paytm.pd.search.W7Cnq5(), mY3jR.eszJ2B0a().eLbhX59K().eTQUrp(), mY3jR.eszJ2B0a().eLbhX59K().ceTXybVl(), mY3jR.eszJ2B0a().eLbhX59K().uYRSwDm(), mY3jR.eszJ2B0a().eLbhX59K().oZ7qYn(), null, EmiUtil.EMI_PLAN_REQUEST_CODE, null);
    }

    public final void eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().q1ORKN().invoke();
    }

    public final kotlinx.coroutines.flow.CWlPQz9u ivfTYNl() {
        return ivfTYNl;
    }

    public final void jAM6dcNA(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Integer intOrNull;
        String queryParameter4;
        Integer intOrNull2;
        String queryParameter5;
        qLLw0g(context);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String str = "";
        String str2 = (mDeepLinkUri == null || (queryParameter5 = mDeepLinkUri.getQueryParameter("url")) == null) ? "" : queryParameter5;
        if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("source")) == null) {
            queryParameter = "no_source_deeplink";
        }
        String str3 = queryParameter;
        int iIntValue = 0;
        int iIntValue2 = (mDeepLinkUri == null || (queryParameter4 = mDeepLinkUri.getQueryParameter("keyboard_state")) == null || (intOrNull2 = StringsKt.toIntOrNull(queryParameter4)) == null) ? 0 : intOrNull2.intValue();
        if (mDeepLinkUri != null && (queryParameter3 = mDeepLinkUri.getQueryParameter("keyboard_type")) != null && (intOrNull = StringsKt.toIntOrNull(queryParameter3)) != null) {
            iIntValue = intOrNull.intValue();
        }
        if (mDeepLinkUri != null && (queryParameter2 = mDeepLinkUri.getQueryParameter("filter_type")) != null) {
            str = queryParameter2;
        }
        APDFullToMobile.INSTANCE.eszJ2B0a(context, new p524r4.Jg4Z0Io9(str2, str3, new MPCChatSourceTracker(str3, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, null, zDWsfFRp(mDeepLinkUri), 4, null), p524r4.JQAVH.Companion.eszJ2B0a(Integer.valueOf(iIntValue2)), p524r4.Lx1jI.Companion.eszJ2B0a(Integer.valueOf(iIntValue)), p524r4.GU39Hcg.Companion.eszJ2B0a(str)));
    }

    public final boolean mK94T(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        return z3.LNd998w.AAnYcst.eszJ2B0a.osx7Pl0E(context, str);
    }

    public final void mTWLV(Context context) {
        qLLw0g(context);
        EBDActivity.Companion.aXYSYCVY(EBDActivity.INSTANCE, "money_transfer_enter_bankaccount", context, null, null, null, 28, null);
    }

    public final void n84TFkA9(Context context) {
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (qLaNltKDEszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity)) == null) {
            qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new N1vNRFSd(null), 2, null);
    }

    public final void nyeBEo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        if (eLbhX59K == null) {
            eLbhX59K = new BroadcastReceiver() { // from class: net.one97.paytm.deeplink.PDDeeplinkHandler$registerBroadcast$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (p497q7.Lx1jI.ywA25jds(context2)) {
                        PDDeeplinkHandler.zDWsfFRp.eLbhX59K(F4.MY3jR.NEW_LOGIN);
                    } else {
                        PDDeeplinkHandler.zDWsfFRp.eLbhX59K(F4.MY3jR.LOGOUT);
                    }
                }
            };
        }
        BroadcastReceiver broadcastReceiver = eLbhX59K;
        if (broadcastReceiver != null) {
            aedbszp.MY3jR.aXYSYCVY(context).eLbhX59K(broadcastReceiver, new IntentFilter("action_update_login_status"));
        }
    }

    public final AAnYcst oZ7qYn(AppCompatActivity activity, com.paytm.android.pd.databinding.RFQ3AA8 binding, Am.N1vNRFSd scanConfig, Am.LNd998w controller, W3.Gyx10a scannerSFInterface) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(scannerSFInterface, "scannerSFInterface");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PDDeeplinkHandler pDDeeplinkHandler = eszJ2B0a;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        pDDeeplinkHandler.qLLw0g(applicationContext);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        TimedValue timedValue = new TimedValue(UhFXwfhx.sVizei.eszJ2B0a(activity, binding, scanConfig, controller, scannerSFInterface), TimeSource.Monotonic.ValueTimeMark.m1926elapsedNowUwyO8pc(TimeSource.Monotonic.INSTANCE.m1921markNowz9LOYto()), null);
        return new AAnYcst(jCurrentTimeMillis2, Duration.m1820getInWholeMillisecondsimpl(timedValue.getDuration()), (Am.RFQ3AA8) timedValue.component1());
    }

    public final com.paytm.android.receivemoney.MY3jR osx7Pl0E(FragmentActivity fragmentActivity) {
        ReceiveMoneyManagerVM receiveMoneyManagerVM = (ReceiveMoneyManagerVM) new androidx.lifecycle.KpPYc30(fragmentActivity).eszJ2B0a(ReceiveMoneyManagerVM.class);
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nyeBEo(applicationContext);
        if (receiveMoneyManagerVM.q621agW()) {
            return receiveMoneyManagerVM.hdY4U1I();
        }
        receiveMoneyManagerVM.wsnPLH(p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().egsKh().eszJ2B0a(fragmentActivity));
        return receiveMoneyManagerVM.hdY4U1I();
    }

    public final void oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        qLLw0g(context);
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().mTWLV().eszJ2B0a();
    }

    public final void q1ORKN(Context context, DeepLinkData deepLinkData) {
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        qLLw0g(context);
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || (qLaNltKDEszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(fragmentActivity)) == null) {
            qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new RFQ3AA8(deepLinkData, null), 2, null);
    }

    public final void qLLw0g(Context context) {
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            PDCommunicatorImpl.INSTANCE.aXYSYCVY(application);
        }
    }

    public final void rJCQt16(Context context, DeepLinkData deepLinkData) {
        Intent intent = new Intent(context, (Class<?>) APDReceiveMoneyLanding.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
        context.startActivity(intent);
    }

    public final Object rjljd6i(Context context, String str, int i10, Continuation continuation) {
        qLLw0g(context);
        return p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().uTIfLNK0().eszJ2B0a(str, i10, continuation);
    }

    public final void rtsRj(Context context, DeepLinkData deeplinkData) {
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        qLLw0g(context);
        Uri mDeepLinkUri = deeplinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter(p497q7.SFMiYa.INSURANCE_VARIENT)) == null) {
            queryParameter = AddMoneyDeepLinkConstant.DESTINATION_TO_BANK;
        }
        Uri mDeepLinkUri2 = deeplinkData.getMDeepLinkUri();
        if (mDeepLinkUri2 == null || (queryParameter2 = mDeepLinkUri2.getQueryParameter("source")) == null) {
            queryParameter2 = "";
        }
        APDToBankLanding.INSTANCE.eszJ2B0a(context, queryParameter, queryParameter2);
    }

    public final void sMxPLer(FragmentActivity activity, MPCChatChannel channel, String name, String pulseCategory, String screenName, Function1 onFavourite) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onFavourite, "onFavourite");
        qLLw0g(activity);
        p760z3.LNd998w.aXYSYCVY(p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().eImdmIyv(), activity, channel, name, pulseCategory, screenName, null, onFavourite, 32, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(Context context, MPCChatChannel mPCChatChannel, Continuation continuation) {
        LNd998w lNd998w;
        boolean zBooleanValue;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objQ1ORKN = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQ1ORKN);
            qLLw0g(context);
            MY3jR mY3jR = aXYSYCVY;
            if (mY3jR != null) {
                lNd998w.label = 1;
                objQ1ORKN = mY3jR.q1ORKN(mPCChatChannel, lNd998w);
                if (objQ1ORKN == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objQ1ORKN);
        zBooleanValue = ((Boolean) objQ1ORKN).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final boolean uYRSwDm(DeepLinkData deepLinkData) {
        String lowerCase;
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            lowerCase = urlType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.areEqual("scan_tomobile", lowerCase) || Intrinsics.areEqual("tabbed_tomobile", deepLinkData.getMFeatureType());
    }

    public final void wtGiK9b(MY3jR bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        aXYSYCVY = bridge;
    }

    public final boolean yxejkub(DeepLinkData deepLinkData) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            lowerCase = urlType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "discovery")) {
            return StringsKt.equals(deepLinkData.getMFeatureType(), "standalone_tomobile", true) || StringsKt.equals(deepLinkData.getMFeatureType(), "tabbed_tomobile", true);
        }
        return false;
    }

    public final HashMap zDWsfFRp(Uri uri) {
        Set<String> queryParameterNames;
        String queryParameter;
        HashMap map = new HashMap();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                Intrinsics.checkNotNull(str);
                if (StringsKt.startsWith$default(str, "p2mt_", false, 2, (Object) null) && (queryParameter = uri.getQueryParameter(str)) != null) {
                    map.put(str, queryParameter);
                }
            }
        }
        return map;
    }

    public final JmXmcSi zPJpxWz(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (uYRSwDm(deepLinkData)) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            if (mK94T(context, mDeepLinkUri != null ? mDeepLinkUri.toString() : null)) {
                return JmXmcSi.AAnYcst.eszJ2B0a;
            }
        }
        if (Intrinsics.areEqual("money_transfer_enter_bankaccount", deepLinkData.getMFeatureType())) {
            mTWLV(context);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual("receive_money_qr", deepLinkData.getMFeatureType())) {
            rJCQt16(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (Intrinsics.areEqual("standalone_tomobile", deepLinkData.getMFeatureType())) {
            jAM6dcNA(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals("reminderMarkAsPaid", deepLinkData.getMFeatureType(), true)) {
            q1ORKN(context, deepLinkData);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals("discovery_reminders", deepLinkData.getMFeatureType(), true)) {
            return new JmXmcSi.MY3jR("Url type:" + deepLinkData.getUrlType() + " not supported");
        }
        qLLw0g(context);
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri2 == null || (queryParameter = mDeepLinkUri2.getQueryParameter("source")) == null) {
            queryParameter = "no_source_deeplink";
        }
        p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().eLbhX59K().eImdmIyv().ivfTYNl(context, queryParameter);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
