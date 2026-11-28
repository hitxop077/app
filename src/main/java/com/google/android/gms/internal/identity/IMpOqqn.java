package com.google.android.gms.internal.identity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.LNd998w;
import com.google.android.gms.common.api.MY3jR;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import g2e9ul.HicDZW;
import jcwfs78.Gyx10a;
import jcwfs78.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends LNd998w implements HicDZW {
    public IMpOqqn(Activity activity) {
        super(activity, U080F.q1ORKN, (MY3jR.LNd998w) MY3jR.LNd998w.yxejkub, LNd998w.MY3jR.eLbhX59K);
    }

    @Override // g2e9ul.HicDZW
    public final Task dUI84(final LocationSettingsRequest locationSettingsRequest) {
        return mTWLV(JmXmcSi.eLbhX59K().aXYSYCVY(new Gyx10a() { // from class: com.google.android.gms.internal.location.PGzD6265
            @Override // jcwfs78.Gyx10a
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                a4dh7ol.HicDZW hicDZW = (a4dh7ol.HicDZW) obj2;
                CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
                LocationSettingsRequest locationSettingsRequest2 = locationSettingsRequest;
                VVpVRy.aXYSYCVY(locationSettingsRequest2 != null, "locationSettingsRequest can't be null");
                ((FjjWA4N) cWlPQz9u.ceTXybVl()).r5PETn(locationSettingsRequest2, new ItX6BnZf(hicDZW), null);
            }
        }).ivfTYNl(2426).eszJ2B0a());
    }

    public IMpOqqn(Context context) {
        super(context, U080F.q1ORKN, MY3jR.LNd998w.yxejkub, LNd998w.MY3jR.eLbhX59K);
    }
}
