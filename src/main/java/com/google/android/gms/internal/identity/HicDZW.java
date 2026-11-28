package com.google.android.gms.internal.identity;

import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.W7Cnq5;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import g2e9ul.MY3jR;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jcwfs78.Bv3FS;
import jcwfs78.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements MY3jR {
    public static /* synthetic */ a4dh7ol.HicDZW zDWsfFRp(final LNd998w lNd998w) {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.JQAVH
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                LNd998w lNd998w2 = lNd998w;
                if (task.jAM6dcNA()) {
                    lNd998w2.eszJ2B0a(Status.fdmP9GD);
                    return;
                }
                if (task.mTWLV()) {
                    lNd998w2.aXYSYCVY(Status.i2VlO);
                    return;
                }
                Exception excUTIfLNK0 = task.uTIfLNK0();
                if (excUTIfLNK0 instanceof ApiException) {
                    lNd998w2.aXYSYCVY(((ApiException) excUTIfLNK0).getStatus());
                } else {
                    lNd998w2.aXYSYCVY(Status.pz7TsV);
                }
            }
        });
        return hicDZW;
    }

    @Override // g2e9ul.MY3jR
    public final W7Cnq5 aXYSYCVY(N1vNRFSd n1vNRFSd, LocationRequest locationRequest, g2e9ul.N1vNRFSd n1vNRFSd2) {
        Looper looperMyLooper = Looper.myLooper();
        VVpVRy.uYRSwDm(looperMyLooper, "invalid null looper");
        return n1vNRFSd.oZ7qYn(new LNd998w(this, n1vNRFSd, Bv3FS.eszJ2B0a(n1vNRFSd2, looperMyLooper, g2e9ul.N1vNRFSd.class.getSimpleName()), locationRequest));
    }

    @Override // g2e9ul.MY3jR
    public final Location eLbhX59K(N1vNRFSd n1vNRFSd) {
        VVpVRy.aXYSYCVY(n1vNRFSd != null, "GoogleApiClient parameter is required.");
        CWlPQz9u cWlPQz9u = (CWlPQz9u) n1vNRFSd.zPJpxWz(U080F.qLLw0g);
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        try {
            cWlPQz9u.zgyCN88q(new LastLocationRequest.MY3jR().eszJ2B0a(), hicDZW);
            hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.Lx1jI
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    if (task.jAM6dcNA()) {
                        atomicReference.set((Location) task.uYRSwDm());
                    }
                    countDownLatch.countDown();
                }
            });
            if (PNhZ1c.eszJ2B0a(countDownLatch, 30L, TimeUnit.SECONDS)) {
                return (Location) atomicReference.get();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // g2e9ul.MY3jR
    public final W7Cnq5 eszJ2B0a(N1vNRFSd n1vNRFSd, g2e9ul.N1vNRFSd n1vNRFSd2) {
        return n1vNRFSd.oZ7qYn(new N1vNRFSd(this, n1vNRFSd, n1vNRFSd2));
    }
}
