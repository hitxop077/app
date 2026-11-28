package com.google.android.gms.internal.identity;

import a4dh7ol.HicDZW;
import a4dh7ol.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.LNd998w;
import com.google.android.gms.common.api.MY3jR;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import g2e9ul.AAnYcst;
import java.util.concurrent.Executor;
import jcwfs78.Bv3FS;
import jcwfs78.Gyx10a;
import jcwfs78.JmXmcSi;
import jcwfs78.Lx1jI;
import jcwfs78.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends LNd998w implements AAnYcst {
    public static final MY3jR q1ORKN;
    public static final MY3jR.W7Cnq5 qLLw0g;
    public static final Object uTIfLNK0;

    static {
        MY3jR.W7Cnq5 w7Cnq5 = new MY3jR.W7Cnq5();
        qLLw0g = w7Cnq5;
        q1ORKN = new MY3jR("LocationServices.API", new Bv3FS(), w7Cnq5);
        uTIfLNK0 = new Object();
    }

    public U080F(Activity activity) {
        super(activity, q1ORKN, (MY3jR.LNd998w) MY3jR.LNd998w.yxejkub, LNd998w.MY3jR.eLbhX59K);
    }

    @Override // g2e9ul.AAnYcst
    public final Task aXYSYCVY(LocationRequest locationRequest, g2e9ul.LNd998w lNd998w, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            VVpVRy.uYRSwDm(looper, "invalid null looper");
        }
        return z3luKc(locationRequest, Bv3FS.eszJ2B0a(lNd998w, looper, g2e9ul.LNd998w.class.getSimpleName()));
    }

    @Override // com.google.android.gms.common.api.LNd998w
    public final String n84TFkA9(Context context) {
        return null;
    }

    @Override // g2e9ul.AAnYcst
    public final Task qLLw0g() {
        return mTWLV(JmXmcSi.eLbhX59K().aXYSYCVY(new Gyx10a() { // from class: com.google.android.gms.internal.location.NUIvmoc
            @Override // jcwfs78.Gyx10a
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                ((CWlPQz9u) obj).zgyCN88q(new LastLocationRequest.MY3jR().eszJ2B0a(), (HicDZW) obj2);
            }
        }).ivfTYNl(2414).eszJ2B0a());
    }

    public final Task z3luKc(final LocationRequest locationRequest, Lx1jI lx1jI) {
        final SFMiYa sFMiYa = new SFMiYa(this, lx1jI, new VVpVRy() { // from class: com.google.android.gms.internal.location.O5Z56VT6
            @Override // com.google.android.gms.internal.identity.VVpVRy
            public final /* synthetic */ void eszJ2B0a(CWlPQz9u cWlPQz9u, Lx1jI.MY3jR mY3jR, boolean z10, HicDZW hicDZW) {
                cWlPQz9u.pIeOLUO0(mY3jR, z10, hicDZW);
            }
        });
        return rJCQt16(VI3TfJlk.eszJ2B0a().aXYSYCVY(new Gyx10a() { // from class: com.google.android.gms.internal.location.VI3TfJlk
            @Override // jcwfs78.Gyx10a
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                MY3jR.W7Cnq5 w7Cnq5 = U080F.qLLw0g;
                ((CWlPQz9u) obj).asrpyB(sFMiYa, locationRequest, (HicDZW) obj2);
            }
        }).osx7Pl0E(sFMiYa).dUI84(lx1jI).ivfTYNl(2436).eszJ2B0a());
    }

    @Override // g2e9ul.AAnYcst
    public final Task zDWsfFRp(g2e9ul.LNd998w lNd998w) {
        return jAM6dcNA(Bv3FS.eLbhX59K(lNd998w, g2e9ul.LNd998w.class.getSimpleName()), 2418).qLLw0g(new Executor() { // from class: com.google.android.gms.internal.location.JmXmcSi
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                runnable.run();
            }
        }, new RFQ3AA8() { // from class: com.google.android.gms.internal.location.Gyx10a
            @Override // a4dh7ol.RFQ3AA8
            public final /* synthetic */ Object eszJ2B0a(Task task) {
                MY3jR.W7Cnq5 w7Cnq5 = U080F.qLLw0g;
                return null;
            }
        });
    }

    public U080F(Context context) {
        super(context, q1ORKN, MY3jR.LNd998w.yxejkub, LNd998w.MY3jR.eLbhX59K);
    }
}
