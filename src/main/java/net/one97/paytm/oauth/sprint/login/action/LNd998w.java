package net.one97.paytm.oauth.sprint.login.action;

import androidx.fragment.app.FragmentActivity;
import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p261ig.NUIvmoc;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w implements SprintCustomActionables {
    public final String aXYSYCVY;
    public final Map eLbhX59K;
    public final Function0 eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{SFMiYa.PUSH_GOLD_PROCEED, "skip", "changeLanguage", "countrySelected", "consentChanged", "referralReturned", "consentBureauLink", "footerTermsLink", "footerPrivacyLink", SDKConstants.CTA_ID_NEED_HELP, "addReferralCode", "mobileChanged", "openCountryPicker", "countryPickerOpened", "countryPickerClosed", "countryPickerNeedHelp", "consentUpsExpand", "consentUpsCollapse"});
        public static final int eLbhX59K = 8;

        public final Set eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ Function2<FragmentActivity, Map<String, String>, Unit> $block;
            final /* synthetic */ Function0<FragmentActivity> $hostActivity;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function0<? extends FragmentActivity> function0, Function2<? super FragmentActivity, ? super Map<String, String>, Unit> function2, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.$hostActivity = function0;
                this.$block = function2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$hostActivity, this.$block, continuation);
                aAnYcst.L$0 = map;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Map<String, String> map = (Map) this.L$0;
                FragmentActivity fragmentActivityInvoke = this.$hostActivity.invoke();
                if (fragmentActivityInvoke == null) {
                    return ResponseResult.INSTANCE.success(null);
                }
                this.$block.invoke(fragmentActivityInvoke, map);
                return ResponseResult.INSTANCE.success(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.action.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1705MY3jR extends SuspendLambda implements Function3 {
            final /* synthetic */ String $anchor;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1705MY3jR(String str, Continuation<? super C1705MY3jR> continuation) {
                super(3, continuation);
                this.$anchor = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(PlatformContext platformContext, Map<String, String> map, Continuation<? super ResponseResult<? extends Object>> continuation) {
                return new C1705MY3jR(this.$anchor, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ResponseResult.INSTANCE.success(null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit dUI84(FragmentActivity activity, Map map) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(map, "<unused var>");
            N1vNRFSd.eszJ2B0a.rtsRj();
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            String string = activity.getString(NUIvmoc.oauth_privacy_txt_login_new);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            lx1jI.eLbhX59K(activity, string);
            return Unit.INSTANCE;
        }

        public static final Unit oZ7qYn(FragmentActivity activity, Map map) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(map, "<unused var>");
            N1vNRFSd.eszJ2B0a.rjljd6i();
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            String string = activity.getString(NUIvmoc.lbl_tnc_credit_consent_hyperlink);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            lx1jI.aXYSYCVY(activity, string);
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(FragmentActivity activity, Map map) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(map, "<unused var>");
            N1vNRFSd.eszJ2B0a.mK94T();
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            String string = activity.getString(NUIvmoc.oauth_tnc_txt_login_new);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            lx1jI.zDWsfFRp(activity, string);
            return Unit.INSTANCE;
        }

        public final Map ivfTYNl(Function0 hostActivity) {
            Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
            return MapsKt.mapOf(TuplesKt.to("footerTermsLink", rjljd6i(hostActivity, new Function2() { // from class: net.one97.paytm.oauth.sprint.login.action.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.MY3jR.osx7Pl0E((FragmentActivity) obj, (Map) obj2);
                }
            })), TuplesKt.to("footerPrivacyLink", rjljd6i(hostActivity, new Function2() { // from class: net.one97.paytm.oauth.sprint.login.action.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.MY3jR.dUI84((FragmentActivity) obj, (Map) obj2);
                }
            })), TuplesKt.to("consentBureauLink", rjljd6i(hostActivity, new Function2() { // from class: net.one97.paytm.oauth.sprint.login.action.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.MY3jR.oZ7qYn((FragmentActivity) obj, (Map) obj2);
                }
            })), TuplesKt.to(SDKConstants.CTA_ID_NEED_HELP, zDWsfFRp(SDKConstants.CTA_ID_NEED_HELP)), TuplesKt.to("addReferralCode", zDWsfFRp("addReferralCode")), TuplesKt.to("skip", zDWsfFRp("skip")), TuplesKt.to("changeLanguage", zDWsfFRp("changeLanguage")), TuplesKt.to(SFMiYa.PUSH_GOLD_PROCEED, zDWsfFRp(SFMiYa.PUSH_GOLD_PROCEED)));
        }

        public final Function3 rjljd6i(Function0 function0, Function2 function2) {
            return new AAnYcst(function0, function2, null);
        }

        public final Function3 zDWsfFRp(String str) {
            return new C1705MY3jR(str, null);
        }

        public MY3jR() {
        }
    }

    public LNd998w(Function0 hostActivity, Map extraHandlers) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(extraHandlers, "extraHandlers");
        this.eszJ2B0a = hostActivity;
        this.aXYSYCVY = "oauthLogin";
        this.eLbhX59K = MapsKt.plus(zDWsfFRp.ivfTYNl(hostActivity), extraHandlers);
        Set setMinus = SetsKt.minus(extraHandlers.keySet(), (Iterable) AAnYcst.eszJ2B0a.eszJ2B0a());
        if (setMinus.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException(("Unknown oauthLogin methods " + setMinus + "; add them to Methods so iOS mirrors them").toString());
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public String getDelegateKey() {
        return this.aXYSYCVY;
    }

    @Override // com.paytm.sprint.sdk.delegates.SprintCustomActionables
    public Map getMethodHandlers() {
        return this.eLbhX59K;
    }
}
