package C7;

import android.R;
import android.app.Activity;
import android.content.IntentSender;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.install.InstallState;
import com.paytm.utility.inappupdate.InAppUpdateQueryParameters;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Db8eU7XV;
import p497q7.FtRxP0tp;
import p497q7.Lx1jI;
import p497q7.PGzD6265;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public static ib355ar.AAnYcst aXYSYCVY;
    public static com.google.android.play.core.appupdate.AAnYcst eLbhX59K;
    public static InAppUpdateQueryParameters ivfTYNl;
    public static XbU7b osx7Pl0E;
    public static int zDWsfFRp;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final int dUI84 = 8;

    public static final void jAM6dcNA(AtomicBoolean atomicBoolean, Activity activity, InAppUpdateQueryParameters inAppUpdateQueryParameters, String str, InstallState installState) {
        Intrinsics.checkNotNullParameter(installState, "installState");
        int iELbhX59K = installState.eLbhX59K();
        if (iELbhX59K == 1 || iELbhX59K == 2) {
            if (atomicBoolean.getAndSet(true)) {
                return;
            }
            N1vNRFSd n1vNRFSd = eszJ2B0a;
            n1vNRFSd.uTIfLNK0(activity, inAppUpdateQueryParameters);
            n1vNRFSd.yxejkub(activity, new MY3jR(null, str, null, "update_tapped_on_playstore_popup", 5, null), inAppUpdateQueryParameters);
            return;
        }
        if (iELbhX59K == 4) {
            atomicBoolean.set(false);
            eszJ2B0a.rtsRj();
            return;
        }
        if (iELbhX59K == 11) {
            atomicBoolean.set(false);
            N1vNRFSd n1vNRFSd2 = eszJ2B0a;
            n1vNRFSd2.q1ORKN(activity, inAppUpdateQueryParameters);
            n1vNRFSd2.yxejkub(activity, new MY3jR(null, str, null, "download_completed", 5, null), inAppUpdateQueryParameters);
            return;
        }
        installState.eLbhX59K();
        atomicBoolean.set(false);
        N1vNRFSd n1vNRFSd3 = eszJ2B0a;
        n1vNRFSd3.uYRSwDm("failure", inAppUpdateQueryParameters);
        n1vNRFSd3.yxejkub(activity, new MY3jR("error_install", str, null, null, 12, null), inAppUpdateQueryParameters);
    }

    public static /* synthetic */ void mTWLV(N1vNRFSd n1vNRFSd, Activity activity, MY3jR mY3jR, InAppUpdateQueryParameters inAppUpdateQueryParameters, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            inAppUpdateQueryParameters = ivfTYNl;
        }
        n1vNRFSd.yxejkub(activity, mY3jR, inAppUpdateQueryParameters);
    }

    public static final void qLLw0g(InAppUpdateQueryParameters inAppUpdateQueryParameters, Activity activity, Exception it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.getMessage();
        N1vNRFSd n1vNRFSd = eszJ2B0a;
        n1vNRFSd.uYRSwDm("failure", inAppUpdateQueryParameters);
        n1vNRFSd.yxejkub(activity, new MY3jR("app update failed", String.valueOf(zDWsfFRp), null, null, 12, null), inAppUpdateQueryParameters);
    }

    public static final Unit rjljd6i(Activity activity, InAppUpdateQueryParameters inAppUpdateQueryParameters, com.google.android.play.core.appupdate.MY3jR mY3jR) {
        if (mY3jR != null) {
            if (mY3jR.zDWsfFRp() == 2 || (mY3jR.zDWsfFRp() == 3 && mY3jR.eszJ2B0a() > zDWsfFRp)) {
                N1vNRFSd n1vNRFSd = eszJ2B0a;
                com.google.android.play.core.appupdate.AAnYcst aAnYcst = eLbhX59K;
                if (aAnYcst == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appUpdateManager");
                    aAnYcst = null;
                }
                n1vNRFSd.rJCQt16(aAnYcst, mY3jR, activity, inAppUpdateQueryParameters, String.valueOf(zDWsfFRp));
                n1vNRFSd.yxejkub(activity, new MY3jR(null, String.valueOf(zDWsfFRp), null, "playstore_update_popup_loaded", 5, null), inAppUpdateQueryParameters);
            } else if (mY3jR.zDWsfFRp() == 1) {
                N1vNRFSd n1vNRFSd2 = eszJ2B0a;
                n1vNRFSd2.uYRSwDm("failure", inAppUpdateQueryParameters);
                n1vNRFSd2.yxejkub(activity, new MY3jR("update not available", String.valueOf(zDWsfFRp), null, null, 12, null), inAppUpdateQueryParameters);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final com.google.android.play.core.appupdate.AAnYcst dUI84() {
        com.google.android.play.core.appupdate.AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst == null) {
            return null;
        }
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appUpdateManager");
        return null;
    }

    public final void oZ7qYn(final Activity context, final InAppUpdateQueryParameters queryParameters, XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        ivfTYNl = queryParameters;
        osx7Pl0E = xbU7b;
        eLbhX59K = com.google.android.play.core.appupdate.RFQ3AA8.eszJ2B0a(context.getApplicationContext());
        zDWsfFRp = Lx1jI.fIz14cTt(context.getApplicationContext());
        com.google.android.play.core.appupdate.AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appUpdateManager");
            aAnYcst = null;
        }
        Task taskEszJ2B0a = aAnYcst.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(taskEszJ2B0a, "getAppUpdateInfo(...)");
        final Function1 function1 = new Function1() { // from class: C7.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.rjljd6i(context, queryParameters, (com.google.android.play.core.appupdate.MY3jR) obj);
            }
        };
        taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: C7.AAnYcst
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                N1vNRFSd.zPJpxWz(function1, obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: C7.RFQ3AA8
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                N1vNRFSd.qLLw0g(queryParameters, context, exc);
            }
        });
    }

    public final void osx7Pl0E(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.google.android.play.core.appupdate.AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appUpdateManager");
            aAnYcst = null;
        }
        aAnYcst.zDWsfFRp();
        yxejkub(activity, new MY3jR(null, String.valueOf(zDWsfFRp), null, "refresh_tapped_on_completed_widget", 5, null), ivfTYNl);
    }

    public final void q1ORKN(Activity activity, InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        if (inAppUpdateQueryParameters.getSkipDefaultUi()) {
            uYRSwDm("complete", inAppUpdateQueryParameters);
            return;
        }
        PGzD6265 pGzD6265 = PGzD6265.eszJ2B0a;
        String string = activity.getApplicationContext().getString(Db8eU7XV.inapp_donwloaded_refresh);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pGzD6265.aXYSYCVY(string);
    }

    public final void rJCQt16(com.google.android.play.core.appupdate.AAnYcst aAnYcst, com.google.android.play.core.appupdate.MY3jR mY3jR, final Activity activity, final InAppUpdateQueryParameters inAppUpdateQueryParameters, final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aAnYcst.zDWsfFRp();
        ib355ar.AAnYcst aAnYcst2 = new ib355ar.AAnYcst() { // from class: C7.LNd998w
            @Override // nmla0hp.MY3jR
            public final void eszJ2B0a(Object obj) {
                N1vNRFSd.jAM6dcNA(atomicBoolean, activity, inAppUpdateQueryParameters, str, (InstallState) obj);
            }
        };
        aXYSYCVY = aAnYcst2;
        aAnYcst.ivfTYNl(aAnYcst2);
        try {
            aAnYcst.eLbhX59K(mY3jR, activity, com.google.android.play.core.appupdate.LNd998w.zDWsfFRp(0).eszJ2B0a(), 781);
        } catch (IntentSender.SendIntentException e10) {
            e10.getMessage();
            uYRSwDm("failure", inAppUpdateQueryParameters);
        }
    }

    public final void rtsRj() {
        com.google.android.play.core.appupdate.AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst != null) {
            ib355ar.AAnYcst aAnYcst2 = null;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appUpdateManager");
                aAnYcst = null;
            }
            ib355ar.AAnYcst aAnYcst3 = aXYSYCVY;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateListener");
            } else {
                aAnYcst2 = aAnYcst3;
            }
            aAnYcst.osx7Pl0E(aAnYcst2);
        }
    }

    public final void uTIfLNK0(Activity activity, InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        if (inAppUpdateQueryParameters.getSkipDefaultUi()) {
            uYRSwDm("downloading", inAppUpdateQueryParameters);
            return;
        }
        Toast toastMakeText = Toast.makeText(activity.getApplicationContext(), Db8eU7XV.inapp_downloaded_start, 1);
        View view = toastMakeText.getView();
        if (view != null) {
            view.setBackgroundColor(SFMiYa.QR_KEY_BLACK);
            TextView textView = (TextView) view.findViewById(R.id.message);
            if (textView != null) {
                textView.setTextColor(-1);
            }
        }
        toastMakeText.show();
    }

    public final void uYRSwDm(String str, InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        XbU7b xbU7b;
        if (inAppUpdateQueryParameters.getSkipDefaultUi() && (xbU7b = osx7Pl0E) != null) {
            xbU7b.eszJ2B0a(str);
        }
    }

    public final void yxejkub(Activity activity, MY3jR event, InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        map.put("event_category", "in_app_update");
        map.put("event_action", event.eszJ2B0a());
        map.put("screenName", inAppUpdateQueryParameters != null ? inAppUpdateQueryParameters.getScreenName() : null);
        map.put("event_label", inAppUpdateQueryParameters != null ? inAppUpdateQueryParameters.getUtmSource() : null);
        map.put("event_label3", inAppUpdateQueryParameters != null ? inAppUpdateQueryParameters.getPosition() : null);
        map.put("event_label4", event.aXYSYCVY());
        map.put("event_label5", event.eLbhX59K());
        map.put("event_label6", event.zDWsfFRp());
        map.put("VERTICAL_NAME", "common");
        map.toString();
        FtRxP0tp.eLbhX59K().sendCustomEventWithMap("custom_event", map, activity);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        public MY3jR(String eventLabel4, String eventLabel5, String eventLabel6, String action) {
            Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
            Intrinsics.checkNotNullParameter(eventLabel5, "eventLabel5");
            Intrinsics.checkNotNullParameter(eventLabel6, "eventLabel6");
            Intrinsics.checkNotNullParameter(action, "action");
            this.eszJ2B0a = eventLabel4;
            this.aXYSYCVY = eventLabel5;
            this.eLbhX59K = eventLabel6;
            this.zDWsfFRp = action;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "Event(eventLabel4=" + this.eszJ2B0a + ", eventLabel5=" + this.aXYSYCVY + ", eventLabel6=" + this.eLbhX59K + ", action=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.eLbhX59K;
        }

        public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? String.valueOf(N1vNRFSd.zDWsfFRp) : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
        }
    }
}
