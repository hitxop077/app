package djth7;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.IMpOqqn;
import ui8rywy.ItX6BnZf;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public static Bv3FS dUI84;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final String osx7Pl0E;
    public final WeakReference aXYSYCVY;
    public Timer eLbhX59K;
    public final Handler eszJ2B0a;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements Callable {
        public final WeakReference njNibPNp;

        public AAnYcst(View rootView) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            this.njNibPNp = new WeakReference(rootView);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = (View) this.njNibPNp.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void eLbhX59K(IMpOqqn it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, Bv3FS.zDWsfFRp(), "App index sent to FB!");
        }

        public final GraphRequest aXYSYCVY(String str, AccessToken accessToken, String str2, String requestType) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            if (str == null) {
                return null;
            }
            GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
            GraphRequest graphRequestETQUrp = rfq3aa8.eTQUrp(accessToken, str3, null, null);
            Bundle bundleN84TFkA9 = graphRequestETQUrp.n84TFkA9();
            if (bundleN84TFkA9 == null) {
                bundleN84TFkA9 = new Bundle();
            }
            bundleN84TFkA9.putString(SFMiYa.FILTER_TYPE_TREE, str);
            bundleN84TFkA9.putString(SFMiYa.COUNTLY_KEY_APP_VERSION, hby71.W7Cnq5.zDWsfFRp());
            bundleN84TFkA9.putString(PayUtility.PLATFORM, "android");
            bundleN84TFkA9.putString("request_type", requestType);
            if (Intrinsics.areEqual(requestType, "app_indexing")) {
                bundleN84TFkA9.putString("device_session_id", N1vNRFSd.dUI84());
            }
            graphRequestETQUrp.egsKh(bundleN84TFkA9);
            graphRequestETQUrp.jdF33N(new GraphRequest.AAnYcst() { // from class: djth7.Lx1jI
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    Bv3FS.MY3jR.eLbhX59K(iMpOqqn);
                }
            });
            return graphRequestETQUrp;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends TimerTask {
        public RFQ3AA8() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) Bv3FS.eLbhX59K(Bv3FS.this).get();
                View viewIvfTYNl = hby71.W7Cnq5.ivfTYNl(activity);
                if (activity != null && viewIvfTYNl != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (N1vNRFSd.oZ7qYn()) {
                        if (dwu4u.SFMiYa.aXYSYCVY()) {
                            yowbxd6.N1vNRFSd.eszJ2B0a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new AAnYcst(viewIvfTYNl));
                        Bv3FS.ivfTYNl(Bv3FS.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception unused) {
                            Bv3FS.zDWsfFRp();
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(SFMiYa.KEY_OB_SCREENNAME, simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(yowbxd6.XbU7b.zDWsfFRp(viewIvfTYNl));
                            jSONObject.put(SFConstants.VIEW, jSONArray);
                        } catch (JSONException unused2) {
                            Bv3FS.zDWsfFRp();
                        }
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                        Bv3FS.osx7Pl0E(Bv3FS.this, string);
                    }
                }
            } catch (Exception unused3) {
                Bv3FS.zDWsfFRp();
            }
        }
    }

    static {
        String canonicalName = Bv3FS.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        osx7Pl0E = canonicalName;
    }

    public Bv3FS(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.aXYSYCVY = new WeakReference(activity);
        this.zDWsfFRp = null;
        this.eszJ2B0a = new Handler(Looper.getMainLooper());
        dUI84 = this;
    }

    public static final /* synthetic */ WeakReference eLbhX59K(Bv3FS bv3FS) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return null;
        }
        try {
            return bv3FS.aXYSYCVY;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
            return null;
        }
    }

    public static final /* synthetic */ Handler ivfTYNl(Bv3FS bv3FS) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return null;
        }
        try {
            return bv3FS.eszJ2B0a;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
            return null;
        }
    }

    public static final /* synthetic */ void osx7Pl0E(Bv3FS bv3FS, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return;
        }
        try {
            bv3FS.zPJpxWz(str);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
        }
    }

    public static final void qLLw0g(String tree, Bv3FS this$0) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(tree, "$tree");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            String strDhljW = RkdvoZ.dhljW(tree);
            AccessToken accessTokenIvfTYNl = AccessToken.INSTANCE.ivfTYNl();
            if (strDhljW == null || !Intrinsics.areEqual(strDhljW, this$0.zDWsfFRp)) {
                this$0.dUI84(ivfTYNl.aXYSYCVY(tree, accessTokenIvfTYNl, O5Z56VT6.uTIfLNK0(), "app_indexing"), strDhljW);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
        }
    }

    public static final void rjljd6i(Bv3FS this$0, TimerTask indexingTask) {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.eLbhX59K;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.zDWsfFRp = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.eLbhX59K = timer2;
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
        }
    }

    public static final /* synthetic */ String zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(Bv3FS.class)) {
            return null;
        }
        try {
            return osx7Pl0E;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Bv3FS.class);
            return null;
        }
    }

    public final void dUI84(GraphRequest graphRequest, String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this) || graphRequest == null) {
            return;
        }
        try {
            IMpOqqn iMpOqqnQLLw0g = graphRequest.qLLw0g();
            try {
                JSONObject jSONObjectELbhX59K = iMpOqqnQLLw0g.eLbhX59K();
                if (jSONObjectELbhX59K == null) {
                    Intrinsics.stringPlus("Error sending UI component tree to Facebook: ", iMpOqqnQLLw0g.aXYSYCVY());
                    return;
                }
                if (Intrinsics.areEqual("true", jSONObjectELbhX59K.optString("success"))) {
                    Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, osx7Pl0E, "Successfully send UI component tree to server");
                    this.zDWsfFRp = str;
                }
                if (jSONObjectELbhX59K.has("is_app_indexing_enabled")) {
                    N1vNRFSd.uYRSwDm(jSONObjectELbhX59K.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            final RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            try {
                O5Z56VT6.rtsRj().execute(new Runnable() { // from class: djth7.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bv3FS.rjljd6i(this.njNibPNp, rfq3aa8);
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void q1ORKN() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (((Activity) this.aXYSYCVY.get()) == null) {
                return;
            }
            try {
                Timer timer = this.eLbhX59K;
                if (timer != null) {
                    timer.cancel();
                }
                this.eLbhX59K = null;
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void zPJpxWz(final String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            O5Z56VT6.rtsRj().execute(new Runnable() { // from class: djth7.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.qLLw0g(str, this);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
