package net.one97.paytm.oauth.sprint.login.handoff;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.net.URI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.h5.AliKj1I;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public boolean aXYSYCVY;
    public WeakReference eLbhX59K;
    public final ItX6BnZf eszJ2B0a = FsJiNjAN.eszJ2B0a(null);
    public static final C1706MY3jR zDWsfFRp = new C1706MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.osx7Pl0E(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.handoff.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1706MY3jR {
        public /* synthetic */ C1706MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str) {
            Object objM429constructorimpl;
            String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
            if (string == null) {
                string = "";
            }
            if (!AliKj1I.uTIfLNK0(string)) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(new URI(string));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            URI uri = (URI) objM429constructorimpl;
            if (uri == null) {
                return null;
            }
            String fragment = uri.getFragment();
            if (fragment == null) {
                fragment = "";
            }
            if (!StringsKt.split$default((CharSequence) StringsKt.substringAfter(fragment, '?', ""), new char[]{Typography.amp}, false, 0, 6, (Object) null).contains("warmup=1")) {
                return null;
            }
            if (!StringsKt.startsWith$default(fragment, "/", false, 2, (Object) null)) {
                fragment = "/" + fragment;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("showTitleBar", false);
            String strOsx7Pl0E = AliKj1I.osx7Pl0E(bundle, "/#" + fragment);
            if (strOsx7Pl0E.length() == 0) {
                return null;
            }
            String scheme = uri.getScheme();
            String authority = uri.getAuthority();
            String path = uri.getPath();
            String strTrimEnd = StringsKt.trimEnd(StringsKt.removeSuffix(scheme + "://" + authority + (path != null ? path : ""), (CharSequence) "index.html"), '/');
            return AliKj1I.zDWsfFRp(strOsx7Pl0E) + "&url=" + strTrimEnd;
        }

        public final void eszJ2B0a(FragmentActivity fragmentActivity) {
            Object objM429constructorimpl;
            FragmentManager supportFragmentManager;
            Fragment fragmentIQPti;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && !supportFragmentManager.tV9jQB5() && (fragmentIQPti = supportFragmentManager.iQPti("oauth_login_h5_warmup")) != null) {
                    supportFragmentManager.rtsRj().rtsRj(fragmentIQPti).qLLw0g();
                    p535rg.RFQ3AA8.eLbhX59K(Ac.RFQ3AA8.GTM_KEY_PDP_OFFER_REMOVED, null, false, 6, null);
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null) {
                        String simpleName = thM432exceptionOrNullimpl.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        p535rg.RFQ3AA8.aXYSYCVY("remove_failed", simpleName, true);
                    }
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        public C1706MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HicDZW hicDZWEImdmIyv = Lx1jI.eImdmIyv(MY3jR.this.eszJ2B0a);
            this.label = 1;
            Object objMK94T = Lx1jI.mK94T(hicDZWEImdmIyv, this);
            return objMK94T == coroutine_suspended ? coroutine_suspended : objMK94T;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ Object dUI84(MY3jR mY3jR, FragmentActivity fragmentActivity, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = SFMiYa.ANIM_VIEWPAGER_DELAY;
        }
        return mY3jR.osx7Pl0E(fragmentActivity, j10, continuation);
    }

    public final void aXYSYCVY(int i10) {
        this.eszJ2B0a.setValue(Integer.valueOf(i10));
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.setValue(null);
        WeakReference weakReference = this.eLbhX59K;
        zDWsfFRp(weakReference != null ? (FragmentActivity) weakReference.get() : null);
    }

    public final void ivfTYNl(String str) {
        p535rg.RFQ3AA8.eLbhX59K("skip", "reason=" + str, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object osx7Pl0E(FragmentActivity fragmentActivity, long j10, Continuation continuation) {
        AAnYcst aAnYcst;
        Object objM429constructorimpl;
        MY3jR mY3jR;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objIvfTYNl = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objIvfTYNl);
                if (this.aXYSYCVY) {
                    return Unit.INSTANCE;
                }
                this.aXYSYCVY = true;
                this.eLbhX59K = new WeakReference(fragmentActivity);
                Result.Companion companion = Result.INSTANCE;
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(null);
                aAnYcst.L$0 = fragmentActivity;
                aAnYcst.L$1 = this;
                aAnYcst.label = 1;
                objIvfTYNl = PxxW8Q1.ivfTYNl(j10, rfq3aa8, aAnYcst);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MY3jR mY3jR2 = (MY3jR) aAnYcst.L$1;
                FragmentActivity fragmentActivity2 = (FragmentActivity) aAnYcst.L$0;
                ResultKt.throwOnFailure(objIvfTYNl);
                mY3jR = mY3jR2;
                fragmentActivity = fragmentActivity2;
            }
            Integer num = (Integer) objIvfTYNl;
            if (num == null) {
                mY3jR.ivfTYNl("host_missing");
                return Unit.INSTANCE;
            }
            Context applicationContext = fragmentActivity.getApplicationContext();
            if (!p497q7.Lx1jI.eGN7m5(applicationContext)) {
                mY3jR.ivfTYNl(SFMiYa.CASE_NETWORK_ISSUE);
                return Unit.INSTANCE;
            }
            String strOFBLnx7 = p261ig.LNd998w.bsO5Vo().oFBLnx7();
            if (strOFBLnx7 == null) {
                strOFBLnx7 = "";
            }
            if (StringsKt.isBlank(strOFBLnx7)) {
                strOFBLnx7 = "999.0.0";
            }
            if (!Intrinsics.areEqual(strOFBLnx7, "999.0.0") && OAuthUtils.nyeBEo(applicationContext, strOFBLnx7)) {
                String strAXYSYCVY = zDWsfFRp.aXYSYCVY(p261ig.LNd998w.bsO5Vo().htsFy());
                if (strAXYSYCVY == null) {
                    mY3jR.ivfTYNl("invalid_url");
                    return Unit.INSTANCE;
                }
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (!fragmentActivity.isFinishing() && !supportFragmentManager.ixFdeR() && !supportFragmentManager.tV9jQB5()) {
                    if (supportFragmentManager.iQPti("oauth_login_h5_warmup") != null) {
                        mY3jR.ivfTYNl("already_attached");
                        return Unit.INSTANCE;
                    }
                    Fragment fragmentCreateNativeLandingWarmupFragment = OauthModule.uTIfLNK0().createNativeLandingWarmupFragment(strAXYSYCVY);
                    if (fragmentCreateNativeLandingWarmupFragment == null) {
                        mY3jR.ivfTYNl("provider_null");
                        return Unit.INSTANCE;
                    }
                    supportFragmentManager.rtsRj().eLbhX59K(num.intValue(), fragmentCreateNativeLandingWarmupFragment, "oauth_login_h5_warmup").zPJpxWz();
                    p535rg.RFQ3AA8.eLbhX59K("attached", null, false, 6, null);
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                    if (thM432exceptionOrNullimpl != null) {
                        String simpleName = thM432exceptionOrNullimpl.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        p535rg.RFQ3AA8.aXYSYCVY("failed", simpleName, true);
                    }
                    return Unit.INSTANCE;
                }
                mY3jR.ivfTYNl("activity_state");
                return Unit.INSTANCE;
            }
            mY3jR.ivfTYNl("min_version");
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void zDWsfFRp(FragmentActivity fragmentActivity) {
        zDWsfFRp.eszJ2B0a(fragmentActivity);
    }
}
