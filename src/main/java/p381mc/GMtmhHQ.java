package p381mc;

import Ac.RFQ3AA8;
import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GMtmhHQ {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static Function1 aXYSYCVY = new Function1() { // from class: mc.AliKj1I
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return GMtmhHQ.qLLw0g((Activity) obj);
        }
    };
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements NUIvmoc.MY3jR {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;
        public final /* synthetic */ Function1 ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public MY3jR(Ref.ObjectRef objectRef, Activity activity, String str, String str2, Function1 function1) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = activity;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mc.NUIvmoc.MY3jR
        public void aXYSYCVY(int i10) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.eszJ2B0a.element;
            if (n1vNRFSd != null) {
                n1vNRFSd.osx7Pl0E();
            }
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingUiLauncher", "module install failed with code " + i10);
            this.ivfTYNl.invoke(new RFQ3AA8.AAnYcst("module_install_failed_" + i10));
        }

        @Override // mc.NUIvmoc.MY3jR
        public void eLbhX59K() {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingUiLauncher", "module install parked - awaiting the user's answer to Play's prompt");
            GMtmhHQ.dUI84(this.eszJ2B0a, this.aXYSYCVY).zPJpxWz();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mc.NUIvmoc.MY3jR
        public void eszJ2B0a() {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingUiLauncher", "module installed - registering bridge");
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.eszJ2B0a.element;
            if (n1vNRFSd != null) {
                n1vNRFSd.osx7Pl0E();
            }
            PGzD6265.eszJ2B0a.aXYSYCVY(this.aXYSYCVY);
            GMtmhHQ.eszJ2B0a.ivfTYNl(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mc.NUIvmoc.MY3jR
        public void onCancelled() {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingUiLauncher", "module install cancelled by user");
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.eszJ2B0a.element;
            if (n1vNRFSd != null) {
                n1vNRFSd.osx7Pl0E();
            }
            this.ivfTYNl.invoke(RFQ3AA8.MY3jR.eszJ2B0a);
        }

        @Override // mc.NUIvmoc.MY3jR
        public void zDWsfFRp(int i10) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingUiLauncher", "module downloading - " + i10 + RFQ3AA8.GTM_LABEL_PERCENTAGE);
            GMtmhHQ.dUI84(this.eszJ2B0a, this.aXYSYCVY).rjljd6i(i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, mc.N1vNRFSd] */
    public static final N1vNRFSd dUI84(Ref.ObjectRef objectRef, Activity activity) {
        N1vNRFSd n1vNRFSd = (N1vNRFSd) objectRef.element;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        ?? r10 = (N1vNRFSd) aXYSYCVY.invoke(activity);
        objectRef.element = r10;
        return r10;
    }

    public static final N1vNRFSd qLLw0g(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new N1vNRFSd(activity);
    }

    public static final Unit rjljd6i(Function1 function1, Activity activity, String str, String str2, boolean z10) {
        if (z10) {
            eszJ2B0a.osx7Pl0E(activity, str, str2, function1);
            return Unit.INSTANCE;
        }
        function1.invoke(new RFQ3AA8.AAnYcst("record_audio_denied"));
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(Activity activity, String str, String str2, Function1 function1) {
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        p381mc.MY3jR mY3jREszJ2B0a = o5z56vt6.eszJ2B0a();
        AAnYcst aAnYcst = new AAnYcst(activity, o5z56vt6.dUI84(), o5z56vt6.zDWsfFRp(), o5z56vt6.oZ7qYn(), mY3jREszJ2B0a.eLbhX59K(), o5z56vt6.ivfTYNl(), str2, str, false, false, 768, null);
        zPJpxWz(aAnYcst, mY3jREszJ2B0a);
        AXWzg4r aXWzg4r = AXWzg4r.eszJ2B0a;
        RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
        aXWzg4r.eszJ2B0a("CallingUiLauncher", "handing off to " + rkdvoZ.eszJ2B0a().getClass().getSimpleName());
        rkdvoZ.eszJ2B0a().launchCall(aAnYcst, function1);
    }

    public final void oZ7qYn(final Activity activity, final String callTo, final String str, final Function1 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callTo, "callTo");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AXWzg4r.eszJ2B0a.eszJ2B0a("CallingUiLauncher", "launchCall requested - callTo=" + callTo + ", callerName=" + (str == null ? "<none>" : str));
        XR9Xco.eszJ2B0a.ivfTYNl(activity, new Function1() { // from class: mc.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GMtmhHQ.rjljd6i(onResult, activity, callTo, str, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void osx7Pl0E(Activity activity, String str, String str2, Function1 function1) {
        NUIvmoc.eszJ2B0a.rjljd6i(activity, new MY3jR(new Ref.ObjectRef(), activity, str, str2, function1));
    }

    public final void zPJpxWz(AAnYcst aAnYcst, p381mc.MY3jR mY3jR) {
        AXWzg4r aXWzg4r = AXWzg4r.eszJ2B0a;
        aXWzg4r.eszJ2B0a("CallingUiLauncher", "resolved config - uri=" + aAnYcst.rjljd6i() + ", from=" + aAnYcst.ivfTYNl() + ", tenant=" + mY3jR.rjljd6i() + ", org=" + mY3jR.eLbhX59K() + ", vertical=" + mY3jR.eszJ2B0a() + ", scenario=" + mY3jR.ivfTYNl() + ", channel=" + mY3jR.aXYSYCVY() + ", partner=" + mY3jR.zDWsfFRp() + ", subOrg=" + mY3jR.oZ7qYn() + ", callTo=" + aAnYcst.eLbhX59K() + ", logLevel=" + aAnYcst.osx7Pl0E() + ", ssoToken=" + aXWzg4r.eLbhX59K(aAnYcst.oZ7qYn()));
    }
}
