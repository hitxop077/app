package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AAnYcst aAnYcst) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.eszJ2B0a = (IconCompat) aAnYcst.bsO5Vo(remoteActionCompat.eszJ2B0a, 1);
        remoteActionCompat.aXYSYCVY = aAnYcst.q1ORKN(remoteActionCompat.aXYSYCVY, 2);
        remoteActionCompat.eLbhX59K = aAnYcst.q1ORKN(remoteActionCompat.eLbhX59K, 3);
        remoteActionCompat.zDWsfFRp = (PendingIntent) aAnYcst.jAM6dcNA(remoteActionCompat.zDWsfFRp, 4);
        remoteActionCompat.ivfTYNl = aAnYcst.oZ7qYn(remoteActionCompat.ivfTYNl, 5);
        remoteActionCompat.osx7Pl0E = aAnYcst.oZ7qYn(remoteActionCompat.osx7Pl0E, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(false, false);
        aAnYcst.sgXstV(remoteActionCompat.eszJ2B0a, 1);
        aAnYcst.jdF33N(remoteActionCompat.aXYSYCVY, 2);
        aAnYcst.jdF33N(remoteActionCompat.eLbhX59K, 3);
        aAnYcst.egsKh(remoteActionCompat.zDWsfFRp, 4);
        aAnYcst.mK94T(remoteActionCompat.ivfTYNl, 5);
        aAnYcst.mK94T(remoteActionCompat.osx7Pl0E, 6);
    }
}
