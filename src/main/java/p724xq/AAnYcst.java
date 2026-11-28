package p724xq;

import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst {
    public static String aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static int eLbhX59K = 8;
    public static int zDWsfFRp = 60000;
    public static final MediaType ivfTYNl = MediaType.INSTANCE.get("application/json; charset=utf-8");
    public static final Lazy osx7Pl0E = LazyKt.lazy(MY3jR.INSTANCE);

    /* JADX INFO: renamed from: xq.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2343AAnYcst implements Callback {
        public final /* synthetic */ LNd998w njNibPNp;

        public C2343AAnYcst(LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            this.njNibPNp.eszJ2B0a();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.code() == 204 || response.code() == 200) {
                this.njNibPNp.aXYSYCVY();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final OkHttpClient invoke() {
            OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return builderNewBuilder.connectTimeout(15L, timeUnit).writeTimeout(30L, timeUnit).readTimeout(30L, timeUnit).build();
        }
    }

    public final int aXYSYCVY() {
        return zDWsfFRp;
    }

    public final void dUI84(String str) {
        aXYSYCVY = str;
    }

    public final OkHttpClient eLbhX59K() {
        return (OkHttpClient) osx7Pl0E.getValue();
    }

    public final int eszJ2B0a() {
        return eLbhX59K;
    }

    public final void ivfTYNl(int i10) {
        eLbhX59K = i10;
    }

    public final void osx7Pl0E(int i10) {
        zDWsfFRp = i10;
    }

    public final void zDWsfFRp(JSONArray jsonArray, LNd998w callbackListener) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        try {
            if (aXYSYCVY == null) {
                callbackListener.eszJ2B0a();
                return;
            }
            URL url = new URL(aXYSYCVY);
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String string = jsonArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
            eLbhX59K().newCall(new Request.Builder().url(url).post(companion.create(string, ivfTYNl)).build()).enqueue(new C2343AAnYcst(callbackListener));
        } catch (Exception e10) {
            e10.printStackTrace();
            callbackListener.eszJ2B0a();
        }
    }
}
