package J1;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst extends AsyncTask {
    public final InterfaceC0087AAnYcst aXYSYCVY;
    public MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: J1.AAnYcst$AAnYcst, reason: collision with other inner class name */
    public interface InterfaceC0087AAnYcst {
        JSONObject a();

        void eszJ2B0a(JSONObject jSONObject);
    }

    public interface MY3jR {
        void eszJ2B0a(AAnYcst aAnYcst);
    }

    public AAnYcst(InterfaceC0087AAnYcst interfaceC0087AAnYcst) {
        this.aXYSYCVY = interfaceC0087AAnYcst;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(this);
        }
    }

    public void eLbhX59K(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
