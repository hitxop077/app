package p184g0;

import com.google.firebase.perf.util.Timer;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b implements ResponseHandler {
    public final Timer aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final ResponseHandler eszJ2B0a;

    public XbU7b(ResponseHandler responseHandler, Timer timer, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = responseHandler;
        this.aXYSYCVY = timer;
        this.eLbhX59K = w7Cnq5;
    }

    @Override // org.apache.http.client.ResponseHandler
    public Object handleResponse(HttpResponse httpResponse) {
        this.eLbhX59K.jAM6dcNA(this.aXYSYCVY.eLbhX59K());
        this.eLbhX59K.qLLw0g(httpResponse.getStatusLine().getStatusCode());
        Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpResponse);
        if (lEszJ2B0a != null) {
            this.eLbhX59K.mTWLV(lEszJ2B0a.longValue());
        }
        String strAXYSYCVY = GU39Hcg.aXYSYCVY(httpResponse);
        if (strAXYSYCVY != null) {
            this.eLbhX59K.yxejkub(strAXYSYCVY);
        }
        this.eLbhX59K.aXYSYCVY();
        return this.eszJ2B0a.handleResponse(httpResponse);
    }
}
