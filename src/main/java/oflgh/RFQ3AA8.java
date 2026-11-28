package oflgh;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 extends com.google.android.gms.common.api.LNd998w {
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR q1ORKN;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 qLLw0g;
    public static final com.google.android.gms.common.api.MY3jR uTIfLNK0;

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        qLLw0g = w7Cnq5;
        XbU7b xbU7b = new XbU7b();
        q1ORKN = xbU7b;
        uTIfLNK0 = new com.google.android.gms.common.api.MY3jR("SmsRetriever.API", xbU7b, w7Cnq5);
    }

    public RFQ3AA8(Activity activity) {
        super(activity, uTIfLNK0, (com.google.android.gms.common.api.MY3jR.LNd998w) com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
    }

    public abstract Task egsKh(String str);

    public abstract Task z3luKc();

    public RFQ3AA8(Context context) {
        super(context, uTIfLNK0, com.google.android.gms.common.api.MY3jR.LNd998w.yxejkub, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
    }
}
