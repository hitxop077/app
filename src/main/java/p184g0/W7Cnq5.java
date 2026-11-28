package p184g0;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements Callback {
    public final Timer gmzPK;
    public final Callback njNibPNp;
    public final p123e0.W7Cnq5 vo5p9AUA;
    public final long zYD7SXW6;

    public W7Cnq5(Callback callback, Lx1jI lx1jI, Timer timer, long j10) {
        this.njNibPNp = callback;
        this.vo5p9AUA = p123e0.W7Cnq5.eLbhX59K(lx1jI);
        this.zYD7SXW6 = j10;
        this.gmzPK = timer;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Request request = call.request();
        if (request != null) {
            HttpUrl httpUrlUrl = request.url();
            if (httpUrlUrl != null) {
                this.vo5p9AUA.oyaOvpOs(httpUrlUrl.url().toString());
            }
            if (request.method() != null) {
                this.vo5p9AUA.zPJpxWz(request.method());
            }
        }
        this.vo5p9AUA.uYRSwDm(this.zYD7SXW6);
        this.vo5p9AUA.jAM6dcNA(this.gmzPK.eLbhX59K());
        GU39Hcg.zDWsfFRp(this.vo5p9AUA);
        this.njNibPNp.onFailure(call, iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        FirebasePerfOkHttpClient.eszJ2B0a(response, this.vo5p9AUA, this.zYD7SXW6, this.gmzPK.eLbhX59K());
        this.njNibPNp.onResponse(call, response);
    }
}
