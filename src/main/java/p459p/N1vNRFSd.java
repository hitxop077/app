package p459p;

import com.google.android.gms.common.api.Status;
import f5zilcb.VVpVRy;
import p399n.JQAVH;
import p399n.LNd998w;
import p399n.Lx1jI;
import p399n.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static LNd998w eszJ2B0a(Status status, String str) {
        VVpVRy.uTIfLNK0(status);
        String strEgsKh = status.egsKh();
        if (strEgsKh != null && !strEgsKh.isEmpty()) {
            str = strEgsKh;
        }
        switch (status.yxejkub()) {
            case 17510:
                return new p399n.N1vNRFSd(str);
            case 17511:
                return new XbU7b(str);
            case 17512:
            default:
                return new LNd998w(str);
            case 17513:
                return new Lx1jI(str);
            case 17514:
                return new JQAVH(str);
        }
    }
}
