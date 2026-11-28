package net.one97.paytm.nativesdk.NetworkHandler;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.BaseHttpStack;
import com.android.volley.toolbox.HurlStack;
import com.android.volley.toolbox.Volley;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import net.one97.paytm.nativesdk.Utils.LogUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class VolleyRequestQueue {
    private static final String TAG = "VolleyRequestQueue";
    private static Context mCtx;
    private static VolleyRequestQueue mInstance;
    private RequestQueue mRequestQueue;

    private VolleyRequestQueue(Context context) {
        mCtx = context;
        this.mRequestQueue = getRequestQueue();
    }

    public static void destroyInstance() {
        synchronized (VolleyRequestQueue.class) {
            mCtx = null;
            mInstance = null;
        }
    }

    public static synchronized VolleyRequestQueue getInstance(Context context) {
        try {
            if (mInstance == null) {
                synchronized (VolleyRequestQueue.class) {
                    mInstance = new VolleyRequestQueue(context);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public <T> void addToRequestQueue(Request<T> request) {
        getRequestQueue().add(request);
    }

    public RequestQueue getRequestQueue() {
        if (this.mRequestQueue == null) {
            HurlStack hurlStack = null;
            try {
                hurlStack = new HurlStack(null, new TLSSocketFactory());
            } catch (KeyManagementException e10) {
                LogUtility.printStackTrace(TAG, e10);
            } catch (NoSuchAlgorithmException e11) {
                LogUtility.printStackTrace(TAG, e11);
            }
            this.mRequestQueue = Volley.newRequestQueue(mCtx.getApplicationContext(), (BaseHttpStack) hurlStack);
        }
        return this.mRequestQueue;
    }
}
