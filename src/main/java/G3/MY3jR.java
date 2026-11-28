package G3;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public static final C0053MY3jR eLbhX59K = new C0053MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final O3.RFQ3AA8 aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: G3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C0053MY3jR {
        public /* synthetic */ C0053MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0053MY3jR() {
        }
    }

    public MY3jR(Context context, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = communicator;
    }

    public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, String str, LNd998w lNd998w, String str2, String[] strArr, String[] strArr2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            strArr2 = new String[0];
        }
        mY3jR.eszJ2B0a(str, lNd998w, str2, strArr, strArr2);
    }

    public static /* synthetic */ void zDWsfFRp(MY3jR mY3jR, String str, String str2, String str3, String[] strArr, String[] strArr2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            strArr2 = new String[0];
        }
        mY3jR.aXYSYCVY(str, str2, str3, strArr, strArr2);
    }

    public final void eszJ2B0a(String eventCategory, LNd998w eventAction, String screenName, String[] eventLabels, String[] eventValues) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        Intrinsics.checkNotNullParameter(eventValues, "eventValues");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.aXYSYCVY.pv6OM(this.eszJ2B0a, eventCategory, eventAction.getValue(), screenName, "moneytransfer_discovery", eventLabels, eventValues);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void ivfTYNl(XbU7b pulse) {
        Intrinsics.checkNotNullParameter(pulse, "pulse");
        String strELbhX59K = pulse.eLbhX59K();
        String str = strELbhX59K == null ? "" : strELbhX59K;
        String strZDWsfFRp = pulse.zDWsfFRp();
        String str2 = strZDWsfFRp == null ? "" : strZDWsfFRp;
        String strIvfTYNl = pulse.ivfTYNl();
        String str3 = strIvfTYNl == null ? "" : strIvfTYNl;
        String strOsx7Pl0E = pulse.osx7Pl0E();
        String str4 = strOsx7Pl0E == null ? "" : strOsx7Pl0E;
        String strDUI84 = pulse.dUI84();
        String str5 = strDUI84 == null ? "" : strDUI84;
        String strOZ7qYn = pulse.oZ7qYn();
        String[] strArr = {str, str2, str3, str4, str5, strOZ7qYn == null ? "" : strOZ7qYn};
        String strZPJpxWz = pulse.zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = "";
        }
        String strQLLw0g = pulse.qLLw0g();
        if (strQLLw0g == null) {
            strQLLw0g = "";
        }
        String strQ1ORKN = pulse.q1ORKN();
        String[] strArr2 = {strZPJpxWz, strQLLw0g, strQ1ORKN != null ? strQ1ORKN : ""};
        try {
            Result.Companion companion = Result.INSTANCE;
            this.aXYSYCVY.pv6OM(this.eszJ2B0a, pulse.aXYSYCVY(), pulse.eszJ2B0a(), pulse.rjljd6i(), "moneytransfer_discovery", strArr, strArr2);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void aXYSYCVY(String eventCategory, String eventAction, String screenName, String[] strArr, String[] eventValues) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(strArr, YiyAhAFssd.APWHMSSylIGljf);
        Intrinsics.checkNotNullParameter(eventValues, "eventValues");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.aXYSYCVY.pv6OM(this.eszJ2B0a, eventCategory, eventAction, screenName, "moneytransfer_discovery", strArr, eventValues);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
