package f5zilcb;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public uchv3v.XbU7b aXYSYCVY;
    public final SparseIntArray eszJ2B0a = new SparseIntArray();

    public GMtmhHQ(uchv3v.XbU7b xbU7b) {
        VVpVRy.uTIfLNK0(xbU7b);
        this.aXYSYCVY = xbU7b;
    }

    public final int aXYSYCVY(Context context, com.google.android.gms.common.api.MY3jR.XbU7b xbU7b) {
        VVpVRy.uTIfLNK0(context);
        VVpVRy.uTIfLNK0(xbU7b);
        int iZPJpxWz = 0;
        if (!xbU7b.jAM6dcNA()) {
            return 0;
        }
        int iQ1ORKN = xbU7b.q1ORKN();
        int iEszJ2B0a = eszJ2B0a(context, iQ1ORKN);
        if (iEszJ2B0a != -1) {
            return iEszJ2B0a;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.eszJ2B0a.size()) {
                iZPJpxWz = -1;
                break;
            }
            int iKeyAt = this.eszJ2B0a.keyAt(i10);
            if (iKeyAt > iQ1ORKN && this.eszJ2B0a.get(iKeyAt) == 0) {
                break;
            }
            i10++;
        }
        if (iZPJpxWz == -1) {
            iZPJpxWz = this.aXYSYCVY.zPJpxWz(context, iQ1ORKN);
        }
        this.eszJ2B0a.put(iQ1ORKN, iZPJpxWz);
        return iZPJpxWz;
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.clear();
    }

    public final int eszJ2B0a(Context context, int i10) {
        return this.eszJ2B0a.get(i10, -1);
    }
}
