package d3ujkzn;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final LNd998w aXYSYCVY = new LNd998w();
    public RFQ3AA8 eszJ2B0a = null;

    public static RFQ3AA8 eszJ2B0a(Context context) {
        return aXYSYCVY.aXYSYCVY(context);
    }

    public final synchronized RFQ3AA8 aXYSYCVY(Context context) {
        try {
            if (this.eszJ2B0a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.eszJ2B0a = new RFQ3AA8(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.eszJ2B0a;
    }
}
