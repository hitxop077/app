package ui8rywy;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.GraphRequest;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LksRT6 extends AsyncTask {
    public final RkdvoZ aXYSYCVY;
    public Exception eLbhX59K;
    public final HttpURLConnection eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final String ivfTYNl = LksRT6.class.getCanonicalName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LksRT6(HttpURLConnection httpURLConnection, RkdvoZ requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.eszJ2B0a = httpURLConnection;
        this.aXYSYCVY = requests;
    }

    public void aXYSYCVY(List result) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(result, "result");
            super.onPostExecute(result);
            Exception exc = this.eLbhX59K;
            if (exc != null) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                String str = ivfTYNl;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                dwu4u.RkdvoZ.akPTh9t(str, str2);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return eszJ2B0a((Void[]) objArr);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public List eszJ2B0a(Void... params) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                HttpURLConnection httpURLConnection = this.eszJ2B0a;
                return httpURLConnection == null ? this.aXYSYCVY.dUI84() : GraphRequest.uYRSwDm.yxejkub(httpURLConnection, this.aXYSYCVY);
            } catch (Exception e10) {
                this.eLbhX59K = e10;
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            aXYSYCVY((List) obj);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            super.onPreExecute();
            if (O5Z56VT6.eTQUrp()) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                String str = ivfTYNl;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                dwu4u.RkdvoZ.akPTh9t(str, str2);
            }
            if (this.aXYSYCVY.c1pvtY() == null) {
                this.aXYSYCVY.fIz14cTt(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public String toString() {
        String str = "{RequestAsyncTask:  connection: " + this.eszJ2B0a + ", requests: " + this.aXYSYCVY + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LksRT6(RkdvoZ requests) {
        this(null, requests);
        Intrinsics.checkNotNullParameter(requests, "requests");
    }
}
