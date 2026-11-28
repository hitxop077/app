package net.one97.paytm.app.init;

import android.content.Context;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.NetworkModule;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.chat.Gyx10a;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.S9Hj6Bxi;
import net.one97.storefront.ads.AdsSDK;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public final QLaNltKD aXYSYCVY;
    public final String eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements t5.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // t5.AAnYcst.MY3jR
        public void eszJ2B0a(String eventCategory, String label, String label2, String label3, String version) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(label2, "label2");
            Intrinsics.checkNotNullParameter(label3, "label3");
            Intrinsics.checkNotNullParameter(version, "version");
            HashMap map = new HashMap();
            map.put("event_category", eventCategory);
            map.put("event_label", label);
            map.put("event_label2", label2);
            map.put("event_label3", label3);
            map.put("event_label4", version);
            map.put("vertical_name", CJRCommonNetworkCall.VerticalId.JARVIS.toString());
            String unused = N1vNRFSd.this.eLbhX59K;
            net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY(eventCategory, label, label2, label3, 0, 0L);
            net.one97.paytm.gtm.XbU7b.eszJ2B0a("DeviceIntegrity", map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StandardIntegrity.Companion companion = StandardIntegrity.eszJ2B0a;
            Context applicationContext = N1vNRFSd.this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            boolean zOZ7qYn = companion.getInstance(applicationContext).oZ7qYn();
            net.one97.paytm.integrity.Bv3FS.eszJ2B0a.oZ7qYn();
            if (zOZ7qYn) {
                NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(N1vNRFSd.this.eszJ2B0a));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
        this.eLbhX59K = "CJRJarvisApplication";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void eLbhX59K() {
        if (this.eszJ2B0a.getIsBackgroundLaunch()) {
            net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.hOK23P5(this.eszJ2B0a, false);
        }
        O0DWnU.uYRSwDm(this.eszJ2B0a);
        AdsSDK.Companion companion = AdsSDK.INSTANCE;
        CJRJarvisApplication cJRJarvisApplication = this.eszJ2B0a;
        companion.init(cJRJarvisApplication, "10.86.13", cJRJarvisApplication.getIsBackgroundLaunch());
        companion.setAdsSDKSignalEventListener(new Qb.MY3jR());
        StandardIntegrity.Companion companion2 = StandardIntegrity.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion2.getInstance(applicationContext).osx7Pl0E(Long.parseLong("376438028045"), net.one97.paytm.integrity.MY3jR.eszJ2B0a);
        Context applicationContext2 = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        companion2.getInstance(applicationContext2).aXYSYCVY(P5.MY3jR.APP_LAUNCH);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
        net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.eszJ2B0a(this.eszJ2B0a);
        Gyx10a.eszJ2B0a.oZ7qYn();
    }

    public final void zDWsfFRp() {
        String[] strArr;
        try {
            net.one97.paytm.integrity.Bv3FS bv3FS = net.one97.paytm.integrity.Bv3FS.eszJ2B0a;
            Context applicationContext = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            bv3FS.yxejkub(applicationContext);
            String strGOqrBax = p497q7.LNd998w.gOqrBax(this.eszJ2B0a.getApplicationContext());
            if (strGOqrBax == null) {
                strGOqrBax = "";
            }
            String str = strGOqrBax;
            p585t5.AAnYcst aAnYcst = p585t5.AAnYcst.eszJ2B0a;
            Context applicationContext2 = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            Context applicationContext3 = this.eszJ2B0a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            p585t5.AAnYcst.sMxPLer(aAnYcst, applicationContext2, bv3FS.yxejkub(applicationContext3), str, new AAnYcst(), null, 16, null);
            p497q7.LNd998w.sgCXktTD(GTMLoader.pGHyP().mO2eijT(SFMiYa.NATIVE_ROOT_PATH), GTMLoader.pGHyP().mO2eijT(SFMiYa.NATIVE_ROOT_BINARY));
            if (p497q7.Lx1jI.m8rcW6()) {
                String strIqeJCB = GTMLoader.pGHyP().iqeJCB();
                Intrinsics.checkNotNullExpressionValue(strIqeJCB, "getPlayIntegrityConfigHTTP3(...)");
                strArr = (String[]) new Regex(",").split(strIqeJCB, 0).toArray(new String[0]);
            } else {
                String strPe41HzYS = GTMLoader.pGHyP().pe41HzYS();
                Intrinsics.checkNotNullExpressionValue(strPe41HzYS, "getPlayIntegrityConfig(...)");
                strArr = (String[]) new Regex(",").split(strPe41HzYS, 0).toArray(new String[0]);
            }
            p585t5.RFQ3AA8 rfq3aa8 = p585t5.RFQ3AA8.eszJ2B0a;
            t5.W7Cnq5.MY3jR mY3jRRtsRj = new t5.W7Cnq5.MY3jR().yxejkub(strArr[0]).rtsRj(strArr[1]);
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT(SFMiYa.NATIVE_ROOT_PATH);
            Intrinsics.checkNotNullExpressionValue(strMO2eijT, "getString(...)");
            t5.W7Cnq5.MY3jR mY3jRJAM6dcNA = mY3jRRtsRj.jAM6dcNA(strMO2eijT);
            String strMO2eijT2 = GTMLoader.pGHyP().mO2eijT(SFMiYa.NATIVE_ROOT_BINARY);
            Intrinsics.checkNotNullExpressionValue(strMO2eijT2, "getString(...)");
            t5.W7Cnq5.MY3jR mY3jRRJCQt16 = mY3jRJAM6dcNA.rJCQt16(strMO2eijT2);
            List listZPJpxWz = GTMLoader.pGHyP().zPJpxWz();
            Intrinsics.checkNotNullExpressionValue(listZPJpxWz, "getAppTemperShaKeyList(...)");
            rfq3aa8.rJCQt16(mY3jRRJCQt16.oyaOvpOs(listZPJpxWz).uTIfLNK0(Integer.parseInt(strArr[2])).uYRSwDm(Integer.parseInt(strArr[3])).n84TFkA9(Integer.parseInt(strArr[4])).bsO5Vo(Integer.parseInt(strArr[5])).mTWLV(Long.parseLong(strArr[6])).eszJ2B0a());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }
}
