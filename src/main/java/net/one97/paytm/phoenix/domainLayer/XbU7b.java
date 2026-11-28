package net.one97.paytm.phoenix.domainLayer;

import Yi.O5Z56VT6;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.channels.JQAVH;
import kotlinx.coroutines.channels.W7Cnq5;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.provider.TitleBarImageProvider;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b {
    public final QLaNltKD aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final O5Z56VT6.MY3jR eszJ2B0a;
    public final HicDZW zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ PhoenixTitleBarPluginEvent $titleBarEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$titleBarEvent = phoenixTitleBarPluginEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new MY3jR(this.$titleBarEvent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = XbU7b.this.eLbhX59K;
                PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent = this.$titleBarEvent;
                this.label = 1;
                if (w7Cnq5.nyeBEo(phoenixTitleBarPluginEvent, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public XbU7b(O5Z56VT6.MY3jR mY3jR, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = coroutineScope;
        W7Cnq5 w7Cnq5AXYSYCVY = JQAVH.aXYSYCVY(0, null, null, 7, null);
        this.eLbhX59K = w7Cnq5AXYSYCVY;
        this.zDWsfFRp = Lx1jI.gOqrBax(w7Cnq5AXYSYCVY);
    }

    public final HicDZW aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void eLbhX59K(PhoenixTitleBarPluginEvent titleBarEvent) {
        Intrinsics.checkNotNullParameter(titleBarEvent, "titleBarEvent");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new MY3jR(titleBarEvent, null), 3, null);
    }

    public final void zDWsfFRp(int i10, int i11, String imageUrl, AppCompatImageView verticalIvToolbarLogo) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(verticalIvToolbarLogo, "verticalIvToolbarLogo");
        TitleBarImageProvider titleBarImageProvider = (TitleBarImageProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(TitleBarImageProvider.class.getName());
        if (titleBarImageProvider != null) {
            titleBarImageProvider.setTitleBarImage(i10, i11, verticalIvToolbarLogo, imageUrl);
        }
    }

    public final void ivfTYNl() {
        JSONObject jSONObject;
        Pair pair;
        Pair pair2;
        O5Z56VT6.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null || (jSONObject = mY3jR.bzHsCEa()) == null) {
            jSONObject = new JSONObject();
        }
        boolean zOptBoolean = jSONObject.optBoolean("showBackButton");
        String strOptString = jSONObject.optString("paytmChangeStatusBarColor");
        String strOptString2 = jSONObject.optString("paytmChangeBackButtonColor");
        String strOptString3 = jSONObject.optString("titleColor");
        String strOptString4 = jSONObject.optString("titleBarColor");
        String strOptString5 = jSONObject.optString(aOrlEQzSQza.unLegqtVHoChV);
        String strOptString6 = jSONObject.optString("defaultTitle");
        int iOptInt = jSONObject.optInt("statusBarStyle");
        boolean zOptBoolean2 = jSONObject.optBoolean("showMenuButton");
        boolean zOptBoolean3 = jSONObject.optBoolean("appTypeMerchant");
        boolean zOptBoolean4 = jSONObject.optBoolean("showStatusBar");
        boolean zOptBoolean5 = jSONObject.optBoolean("overrideCrossToBack");
        String strOptString7 = jSONObject.optString("landscape");
        eLbhX59K(new PhoenixTitleBarPluginEvent.ShowTitleBar(jSONObject.optBoolean("showTitleBar")));
        if (strOptString5 != null && !StringsKt.isBlank(strOptString5)) {
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleBarImage(strOptString5));
        } else if (strOptString6 != null && !StringsKt.isBlank(strOptString6)) {
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleBarText(strOptString6));
        }
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetOrientation(strOptString7));
        eLbhX59K(new PhoenixTitleBarPluginEvent.ShowStatusBar(zOptBoolean4));
        if (!zOptBoolean3) {
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetBackButton(zOptBoolean ? "show" : "hide"));
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetStatusBarColor(Si.MY3jR.mTWLV(strOptString), Integer.valueOf(iOptInt)));
            Integer numMTWLV = Si.MY3jR.mTWLV(strOptString2);
            if (numMTWLV != null && numMTWLV.intValue() == -1) {
                numMTWLV = null;
            }
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetBackButtonColor(numMTWLV, false));
            Integer numMTWLV2 = Si.MY3jR.mTWLV(strOptString3);
            if (numMTWLV2 != null && numMTWLV2.intValue() == -1) {
                numMTWLV2 = null;
            }
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleTextColor(numMTWLV2));
            Integer numMTWLV3 = Si.MY3jR.mTWLV(strOptString4);
            eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleBarColor((numMTWLV3 == null || numMTWLV3.intValue() != -1) ? numMTWLV3 : null));
            return;
        }
        O5Z56VT6.MY3jR mY3jR2 = this.eszJ2B0a;
        if (mY3jR2 == null || (pair = mY3jR2.egsKh()) == null) {
            pair = new Pair(null, null);
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        O5Z56VT6.MY3jR mY3jR3 = this.eszJ2B0a;
        if (mY3jR3 == null || (pair2 = mY3jR3.ceTXybVl()) == null) {
            pair2 = new Pair(null, null);
        }
        String str3 = (String) pair2.component1();
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetStatusBarColor(str2 != null ? Si.MY3jR.mTWLV(str2) : null, (Integer) pair2.component2()));
        Integer numMTWLV4 = Si.MY3jR.mTWLV(str3);
        if (numMTWLV4 != null && numMTWLV4.intValue() == -1) {
            numMTWLV4 = null;
        }
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleTextColor(numMTWLV4));
        Integer numMTWLV5 = Si.MY3jR.mTWLV(str);
        if (numMTWLV5 != null && numMTWLV5.intValue() == -1) {
            numMTWLV5 = null;
        }
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetTitleBarColor(numMTWLV5));
        eLbhX59K(new PhoenixTitleBarPluginEvent.ShowMenuButton(zOptBoolean2));
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetBackButton("enable"));
        Integer numMTWLV6 = Si.MY3jR.mTWLV(strOptString2);
        eLbhX59K(new PhoenixTitleBarPluginEvent.SetBackButtonColor((numMTWLV6 == null || numMTWLV6.intValue() != -1) ? numMTWLV6 : null, zOptBoolean5));
        eLbhX59K(new PhoenixTitleBarPluginEvent.OverrideCrossToBack(zOptBoolean5));
    }
}
