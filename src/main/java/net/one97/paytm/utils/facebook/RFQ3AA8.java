package net.one97.paytm.utils.facebook;

import Ac.HicDZW;
import android.content.Context;
import android.os.Bundle;
import besgcl9a.U080F;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, Bundle bundle, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventName = str;
            this.$bundle = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$eventName, this.$bundle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!O5Z56VT6.wtGiK9b()) {
                O5Z56VT6.rrOpSI(this.$context.getString(R.string.fb_access_token));
                Context applicationContext = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                O5Z56VT6.d3penA(applicationContext);
            }
            U080F u080fOsx7Pl0E = U080F.aXYSYCVY.osx7Pl0E(this.$context);
            if (u080fOsx7Pl0E != null) {
                u080fOsx7Pl0E.eLbhX59K(this.$eventName, this.$bundle);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void aXYSYCVY(Context context, String eventName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        eLbhX59K(context, eventName, bundle);
    }

    public final void dUI84(Context context, String str, Map map, String str2) {
        if (str2 == null || str2.length() == 0 || str == null || str.length() == 0) {
            return;
        }
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("fbVerticleList");
        Intrinsics.checkNotNullExpressionValue(strMO2eijT, "getString(...)");
        if (strMO2eijT.length() == 0 || !StringsKt.split$default((CharSequence) strMO2eijT, new String[]{","}, false, 0, 6, (Object) null).contains(str2) || context == null) {
            return;
        }
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        rfq3aa8.eLbhX59K(context, str, rfq3aa8.eszJ2B0a(map));
    }

    public final void eLbhX59K(Context context, String str, Bundle bundle) {
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, str, bundle, null), 3, null);
        } catch (Exception e10) {
            e10.toString();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final Bundle eszJ2B0a(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return bundle;
    }

    public final void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        aXYSYCVY(context, "FB_Paytm_Login", null);
    }

    public final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        aXYSYCVY(context, "FB_Paytm_App_Launch", null);
    }

    public final void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        aXYSYCVY(context, fhlIYZ.BUeYsYgT, null);
    }
}
