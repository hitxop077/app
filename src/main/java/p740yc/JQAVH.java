package p740yc;

import Qk.RFQ3AA8;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRCatalog;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutSharedViewModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.paytm.notification.N1vNRFSd;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static CJRCatalog ivfTYNl;
    public boolean aXYSYCVY;
    public boolean eszJ2B0a;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(CJRCatalog cJRCatalog) {
            JQAVH.ivfTYNl = cJRCatalog;
        }

        public final CJRCatalog eszJ2B0a() {
            return JQAVH.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public JQAVH() {
        Kc.MY3jR.eszJ2B0a.aXYSYCVY(new RFQ3AA8());
        this.aXYSYCVY = true;
    }

    public static final void mK94T(JQAVH jqavh, Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th2) {
        try {
            boolean z10 = jqavh.eszJ2B0a;
            Objects.toString(Thread.currentThread());
            if (jqavh.eszJ2B0a) {
                Qq2TyU2J qq2TyU2J = Qq2TyU2J.eszJ2B0a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                boolean zOZ7qYn = qq2TyU2J.oZ7qYn(qq2TyU2J.osx7Pl0E(applicationContext, "crash_time_in_ms"));
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                if (qq2TyU2J.zDWsfFRp(applicationContext2, "exception_count") < 1 || !zOZ7qYn) {
                    new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                    Context applicationContext3 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                    qq2TyU2J.rjljd6i(applicationContext3, "exception_count", 1);
                    qq2TyU2J.zPJpxWz(context, "crash_time_in_ms", System.currentTimeMillis());
                } else {
                    Lx1jI lx1jI = new Lx1jI(-1, "", "");
                    Context applicationContext4 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                    lx1jI.d3penA(applicationContext4, "clearcachestatus", false);
                    qq2TyU2J.rjljd6i(context, "exception_count", 0);
                    ItX6BnZf itX6BnZfRjljd6i = jqavh.rjljd6i();
                    if (itX6BnZfRjljd6i != null) {
                        itX6BnZfRjljd6i.nyeBEo("corrupted_cache_marked");
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
        }
    }

    public static final Unit rJCQt16(Boolean bool) {
        if (bool.booleanValue()) {
            new Lx1jI(-1, "", "").z3luKc(SFMiYa.URL_TYPE_FLYOUT);
        }
        return Unit.INSTANCE;
    }

    public static final void rtsRj(boolean z10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", "bottom_tab_cache_not_ready");
        map.put(GAUtil.EVENT, "custom_event");
        if (z10) {
            map.put("event_label", "fall_back_case");
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public static final Unit uTIfLNK0(Boolean bool) {
        if (bool.booleanValue()) {
            new Lx1jI(-1, "", "").z3luKc(SFMiYa.URL_TYPE_FLYOUT);
        }
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Boolean bool) {
        if (bool.booleanValue()) {
            new Lx1jI(-1, "", "").z3luKc(SFMiYa.URL_TYPE_FLYOUT);
        }
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final void c1pvtY(Q5YIo viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (viewModel instanceof LeftFlyoutSharedViewModel) {
            ((LeftFlyoutSharedViewModel) viewModel).vY04b(z10);
        }
    }

    public final void eImdmIyv(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!GTMLoader.pGHyP().mK94T("clear_corrupted_cache", false)) {
            ItX6BnZf itX6BnZfRjljd6i = rjljd6i();
            if (itX6BnZfRjljd6i != null) {
                itX6BnZfRjljd6i.nyeBEo("clear_cache_feature_disabled_user");
                return;
            }
            return;
        }
        ItX6BnZf itX6BnZfRjljd6i2 = rjljd6i();
        if (itX6BnZfRjljd6i2 != null) {
            itX6BnZfRjljd6i2.nyeBEo("clear_cache_feature_enabled_user");
        }
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: yc.N1vNRFSd
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th2) {
                JQAVH.mK94T(this.eszJ2B0a, context, defaultUncaughtExceptionHandler, thread, th2);
            }
        });
    }

    public final void jAM6dcNA(final boolean z10) {
        Task.runOnIOThread(new Runnable() { // from class: yc.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.rtsRj(z10);
            }
        });
    }

    public final void mTWLV(Q5YIo viewModel, RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (viewModel instanceof LeftFlyoutSharedViewModel) {
            ((LeftFlyoutSharedViewModel) viewModel).getImageUpdateLiveData().observe(lifecycleOwner, new AAnYcst(new Function1() { // from class: yc.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.rJCQt16((Boolean) obj);
                }
            }));
        }
    }

    public final void n84TFkA9(Q5YIo viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ((LeftFlyoutSharedViewModel) viewModel).n40GqHTQ(z10);
    }

    public final androidx.viewpager.widget.MY3jR oZ7qYn(FragmentManager supportFragmentManager, Context context, ArrayList pages) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pages, "pages");
        return new Jd.AAnYcst(supportFragmentManager, context, pages);
    }

    public final void oyaOvpOs(Context context, String category, String eventAction, String eventLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        p574sp.AAnYcst.aXYSYCVY(context, category, eventAction, eventLabel);
    }

    public final void q1ORKN(Q5YIo viewModel, RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (viewModel instanceof LeftFlyoutSharedViewModel) {
            ((LeftFlyoutSharedViewModel) viewModel).getAppLockEnableLiveData().observe(lifecycleOwner, new AAnYcst(new Function1() { // from class: yc.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.uTIfLNK0((Boolean) obj);
                }
            }));
        }
    }

    public final boolean qLLw0g() {
        return this.aXYSYCVY;
    }

    public final ItX6BnZf rjljd6i() {
        return Jg4Z0Io9.eszJ2B0a.f4bPf();
    }

    public final void sMxPLer(boolean z10) {
        this.aXYSYCVY = z10;
        if (z10) {
            return;
        }
        N1vNRFSd.eszJ2B0a.eszJ2B0a();
    }

    public final void uYRSwDm(Q5YIo viewModel, RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (viewModel instanceof LeftFlyoutSharedViewModel) {
            ((LeftFlyoutSharedViewModel) viewModel).getEmailUpdateLiveData().observe(lifecycleOwner, new AAnYcst(new Function1() { // from class: yc.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.yxejkub((Boolean) obj);
                }
            }));
        }
    }

    public final Q5YIo zPJpxWz(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return net.one97.paytm.flyout.viewmodel.AAnYcst.eszJ2B0a.eszJ2B0a(activity);
    }
}
