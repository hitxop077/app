package Ik;

import Oj.UpiPluginServiceActionRequest;
import Oj.UpiPluginServiceActionResponse;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p746yj.LksRT6;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public final String eszJ2B0a = "SERVICE_ACTION";
    public final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Ik.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.oZ7qYn();
        }
    });
    public final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Ik.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.ivfTYNl();
        }
    });
    public final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Ik.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.dUI84();
        }
    });
    public final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: Ik.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.osx7Pl0E();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Jk.XbU7b.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ Function2 eLbhX59K;

        public AAnYcst(Context context, Function2 function2) {
            this.aXYSYCVY = context;
            this.eLbhX59K = function2;
        }

        @Override // Jk.XbU7b.MY3jR
        public void eszJ2B0a(UpiPluginServiceActionResponse upiPluginServiceActionResponse) {
            Oj.LNd998w respDetails;
            O0DWnU.eszJ2B0a(XbU7b.this.eszJ2B0a, "service deactivated successfully");
            ZTkvew3.zlPyDfl(this.aXYSYCVY);
            net.one97.paytm.pluginupi.common.utils.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a;
            mY3jR.eLbhX59K();
            mY3jR.yxejkub(this.aXYSYCVY);
            if (upiPluginServiceActionResponse != null && (respDetails = upiPluginServiceActionResponse.getRespDetails()) != null) {
                O0DWnU.eszJ2B0a(XbU7b.this.eszJ2B0a, "Service active: " + respDetails.isActive());
            }
            Function2 function2 = this.eLbhX59K;
            if (function2 != null) {
                function2.invoke(upiPluginServiceActionResponse, null);
            }
        }

        @Override // Jk.XbU7b.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.aXYSYCVY(XbU7b.this.eszJ2B0a, "Failed to deactivate international service: " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
            Function2 function2 = this.eLbhX59K;
            if (function2 != null) {
                function2.invoke(null, n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Jk.XbU7b.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ Function2 eLbhX59K;

        public MY3jR(Context context, Function2 function2) {
            this.aXYSYCVY = context;
            this.eLbhX59K = function2;
        }

        @Override // Jk.XbU7b.MY3jR
        public void eszJ2B0a(UpiPluginServiceActionResponse upiPluginServiceActionResponse) {
            Oj.LNd998w respDetails;
            O0DWnU.eszJ2B0a(XbU7b.this.eszJ2B0a, "BioAuth service activated successfully");
            ZTkvew3.zlPyDfl(this.aXYSYCVY);
            if (upiPluginServiceActionResponse != null && (respDetails = upiPluginServiceActionResponse.getRespDetails()) != null) {
                O0DWnU.eszJ2B0a(XbU7b.this.eszJ2B0a, "Service active: " + respDetails.isActive());
            }
            Function2 function2 = this.eLbhX59K;
            if (function2 != null) {
                function2.invoke(upiPluginServiceActionResponse, null);
            }
        }

        @Override // Jk.XbU7b.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.aXYSYCVY(XbU7b.this.eszJ2B0a, "Failed to activate BioAuth service: " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
            Function2 function2 = this.eLbhX59K;
            if (function2 != null) {
                function2.invoke(null, n1vNRFSd);
            }
        }
    }

    public static final String dUI84() {
        return "Deregisterall";
    }

    public static final String ivfTYNl() {
        return "Activation";
    }

    public static final String oZ7qYn() {
        return "BIO_AUTH";
    }

    public static final String osx7Pl0E() {
        return "Deactivation";
    }

    public final String q1ORKN() {
        return (String) this.eLbhX59K.getValue();
    }

    public final void qLLw0g(Context context, boolean z10, boolean z11, String str, String str2, String reason, String screenName, Oj.MY3jR mY3jR, Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String strFk0tr = ZTkvew3.fk0tr(context, Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(strFk0tr, "getMobile(...)");
        UpiPluginServiceActionRequest upiPluginServiceActionRequest = new UpiPluginServiceActionRequest(strFk0tr, yxejkub(), z10 ? uYRSwDm() : uTIfLNK0(), str, str2, mY3jR != null ? mY3jR.getValue() : null, null, null, 192, null);
        Qq2TyU2J.ivfTYNl(context, "deregister_bio_auth", LksRT6.eszJ2B0a.yxejkub(), CollectionsKt.arrayListOf(z10 ? "deregister_all" : "deregister_single", reason), null, screenName, "TPAP_UPI");
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().f4bPf(context, "deregister_bio_auth", screenName, "deregister_bio_auth", reason, "TPAP_UPI", z10 ? "deregister_all" : "deregister_single");
        Jk.XbU7b.uTIfLNK0(new Jk.XbU7b(), context, upiPluginServiceActionRequest, z11, new AAnYcst(context, function2), null, 16, null);
    }

    public final String uTIfLNK0() {
        return (String) this.ivfTYNl.getValue();
    }

    public final String uYRSwDm() {
        return (String) this.zDWsfFRp.getValue();
    }

    public final String yxejkub() {
        return (String) this.aXYSYCVY.getValue();
    }

    public final void zPJpxWz(Context context, String accountRefId, String virtualAddress, String verificationData, String bioAuthCred, String screenName, boolean z10, Ik.MY3jR apiOptions, Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountRefId, "accountRefId");
        Intrinsics.checkNotNullParameter(virtualAddress, "virtualAddress");
        Intrinsics.checkNotNullParameter(verificationData, "verificationData");
        Intrinsics.checkNotNullParameter(bioAuthCred, "bioAuthCred");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(apiOptions, "apiOptions");
        String strFk0tr = ZTkvew3.fk0tr(context, Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(strFk0tr, "getMobile(...)");
        new Jk.XbU7b().q1ORKN(context, new UpiPluginServiceActionRequest(strFk0tr, yxejkub(), q1ORKN(), accountRefId, virtualAddress, null, verificationData, bioAuthCred, 32, null), z10, new MY3jR(context, function2), apiOptions);
    }
}
