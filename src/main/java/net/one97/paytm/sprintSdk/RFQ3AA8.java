package net.one97.paytm.sprintSdk;

import android.app.Activity;
import android.os.Bundle;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.ResponseResult;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.h5.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements XR9Xco {
        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void eszJ2B0a(Bundle bundle) {
            if (bundle != null) {
                bundle.getString("logout_action");
            }
            if (bundle != null) {
                bundle.getString("reason");
            }
            if (bundle != null) {
                bundle.getInt("status");
            }
        }

        @Override // net.one97.paytm.oauth.h5.XR9Xco
        public void onSuccess(Bundle bundle) {
            if (bundle != null) {
                bundle.getString("logout_action");
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.sprintSdk.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2036RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa vo5p9AUA;

        public C2036RFQ3AA8(Activity activity, kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = activity;
            this.vo5p9AUA = sFMiYa;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.vo5p9AUA;
            Result.Companion companion = Result.INSTANCE;
            ResponseResult.Companion companion2 = ResponseResult.INSTANCE;
            Exception exc = networkCustomError;
            if (networkCustomError == null) {
                exc = new Exception("Logout failed");
            }
            sFMiYa.resumeWith(Result.m429constructorimpl(companion2.failure(exc)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                new OAuthDataProviderImpl().h5SignoutAndLogin(this.njNibPNp, new Bundle());
                kotlinx.coroutines.SFMiYa sFMiYa = this.vo5p9AUA;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.success(Unit.INSTANCE)));
            } catch (Exception e10) {
                kotlinx.coroutines.SFMiYa sFMiYa2 = this.vo5p9AUA;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(ResponseResult.INSTANCE.failure(e10)));
            }
        }
    }

    public static final Object aXYSYCVY(Activity activity, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        OauthModule.osx7Pl0E(null, new C2036RFQ3AA8(activity, vI3TfJlk), Boxing.boxBoolean(true));
        vI3TfJlk.wtGiK9b(LNd998w.njNibPNp);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object eszJ2B0a(Activity activity, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        net.one97.paytm.oauth.h5.Jg4Z0Io9 jg4Z0Io9EszJ2B0a = new net.one97.paytm.oauth.h5.Jg4Z0Io9.MY3jR("softLogout", new AAnYcst()).eszJ2B0a();
        Bundle bundle = new Bundle();
        bundle.putString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, p497q7.Lx1jI.iQPti(activity));
        net.one97.paytm.oauth.h5.SFMiYa.eszJ2B0a.gA0EO(activity, jg4Z0Io9EszJ2B0a, bundle);
        vI3TfJlk.wtGiK9b(MY3jR.njNibPNp);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function1 {
        public static final LNd998w njNibPNp = new LNd998w();

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void eszJ2B0a(Throwable th2) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public static final MY3jR njNibPNp = new MY3jR();

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void eszJ2B0a(Throwable th2) {
        }
    }
}
