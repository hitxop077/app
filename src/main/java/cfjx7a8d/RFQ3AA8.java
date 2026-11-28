package cfjx7a8d;

import a4dh7ol.Lx1jI;
import android.content.Context;
import com.google.android.gms.internal.time.B7egvu;
import com.google.android.gms.internal.time.Db8eU7XV;
import com.google.android.gms.internal.time.Kuh1mAB7;
import com.google.android.gms.internal.time.LksRT6;
import com.google.android.gms.internal.time.OQ2mkx;
import com.google.android.gms.internal.time.RkdvoZ;
import com.google.android.gms.internal.time.U080F;
import com.google.android.gms.internal.time.UvR31Td;
import com.google.android.gms.internal.time.VX4rr;
import com.google.android.gms.internal.time.YcfoFJkg;
import com.google.android.gms.internal.time.ZQB7k;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static Task aXYSYCVY(Context context, RkdvoZ rkdvoZ) {
        final Context applicationContext = context.getApplicationContext();
        return rkdvoZ.eszJ2B0a().q1ORKN(OQ2mkx.eszJ2B0a(), new a4dh7ol.RFQ3AA8() { // from class: cfjx7a8d.W7Cnq5
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                if (!task.jAM6dcNA()) {
                    return B7egvu.eszJ2B0a(task);
                }
                Context context2 = applicationContext;
                return Lx1jI.osx7Pl0E(new UvR31Td(new Kuh1mAB7(new VX4rr((LksRT6) task.uYRSwDm()), new YcfoFJkg(fc6oya3h.RFQ3AA8.rjljd6i(context2), Db8eU7XV.eszJ2B0a("TrustedTimeClientAdapter"))), ZQB7k.eszJ2B0a(context2)));
            }
        });
    }

    public static Task eszJ2B0a(Context context) {
        return aXYSYCVY(context, new U080F(context));
    }
}
