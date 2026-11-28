package dpyz18;

import android.util.Log;
import com.bumptech.glide.GU39Hcg;
import com.bumptech.glide.load.data.LNd998w;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import wjevkne.AAnYcst;
import wjvz9nzo.Lx1jI;
import wjvz9nzo.RFQ3AA8;
import wtq3v5k.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements LNd998w, Callback {
    public volatile Call fdmP9GD;
    public InputStream gmzPK;
    public final Call.Factory njNibPNp;
    public final AAnYcst vo5p9AUA;
    public LNd998w.MY3jR xINpNt2d;
    public ResponseBody zYD7SXW6;

    public MY3jR(Call.Factory factory, AAnYcst aAnYcst) {
        this.njNibPNp = factory;
        this.vo5p9AUA = aAnYcst;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public wtq3v5k.MY3jR aXYSYCVY() {
        return wtq3v5k.MY3jR.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
        Call call = this.fdmP9GD;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        try {
            InputStream inputStream = this.gmzPK;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.zYD7SXW6;
        if (responseBody != null) {
            responseBody.close();
        }
        this.xINpNt2d = null;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void eLbhX59K(GU39Hcg gU39Hcg, LNd998w.MY3jR mY3jR) {
        Request.Builder builderUrl = new Request.Builder().url(this.vo5p9AUA.oZ7qYn());
        for (Map.Entry entry : this.vo5p9AUA.ivfTYNl().entrySet()) {
            builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        Request requestBuild = builderUrl.build();
        this.xINpNt2d = mY3jR;
        this.fdmP9GD = this.njNibPNp.newCall(requestBuild);
        FirebasePerfOkHttpClient.enqueue(this.fdmP9GD, this);
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Log.isLoggable("OkHttpFetcher", 3);
        this.xINpNt2d.ivfTYNl(iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        this.zYD7SXW6 = response.body();
        if (!response.getIsSuccessful()) {
            this.xINpNt2d.ivfTYNl(new N1vNRFSd(response.message(), response.code()));
            return;
        }
        InputStream inputStreamIvfTYNl = RFQ3AA8.ivfTYNl(this.zYD7SXW6.byteStream(), ((ResponseBody) Lx1jI.zDWsfFRp(this.zYD7SXW6)).get$contentLength());
        this.gmzPK = inputStreamIvfTYNl;
        this.xINpNt2d.zDWsfFRp(inputStreamIvfTYNl);
    }
}
