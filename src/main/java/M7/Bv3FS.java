package M7;

import java.util.Objects;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public final String eszJ2B0a = Bv3FS.class.getSimpleName();

    public final boolean aXYSYCVY(AAnYcst aAnYcst) {
        PriorityQueue priorityQueue = (PriorityQueue) U080F.eszJ2B0a.qLLw0g().get(aAnYcst.aXYSYCVY());
        Object obj = null;
        if (priorityQueue != null) {
            for (Object obj2 : priorityQueue) {
                if (((Lx1jI) obj2).osx7Pl0E().eLbhX59K() == aAnYcst.eLbhX59K()) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Lx1jI) obj;
        }
        boolean z10 = obj != null;
        if (z10) {
            HicDZW.MY3jR mY3jR = HicDZW.eszJ2B0a;
            String strIvfTYNl = aAnYcst.ivfTYNl();
            String strName = aAnYcst.osx7Pl0E().name();
            String string = aAnYcst.eLbhX59K().toString();
            String strEszJ2B0a = aAnYcst.eszJ2B0a();
            U080F u080f = U080F.eszJ2B0a;
            HicDZW.MY3jR.dUI84(mY3jR, "pds_popup_prevented", strEszJ2B0a, strIvfTYNl, strName, string, u080f.q1ORKN(), u080f.oZ7qYn(), null, 128, null);
        }
        return z10;
    }

    public final boolean dUI84() {
        U080F u080f = U080F.eszJ2B0a;
        u080f.rjljd6i();
        u080f.q1ORKN();
        return u080f.rjljd6i() == u080f.q1ORKN();
    }

    public final boolean eLbhX59K(AAnYcst aAnYcst) {
        U080F u080f = U080F.eszJ2B0a;
        boolean z10 = u080f.q1ORKN() - 1 >= 2;
        if (z10) {
            u080f.q1ORKN();
            HicDZW.MY3jR.dUI84(HicDZW.eszJ2B0a, "pds_popup_rejected", aAnYcst.eszJ2B0a(), aAnYcst.ivfTYNl(), aAnYcst.osx7Pl0E().name(), aAnYcst.eLbhX59K().toString(), u080f.q1ORKN(), u080f.oZ7qYn(), null, 128, null);
        }
        return z10;
    }

    public final boolean eszJ2B0a(AAnYcst aAnYcst) {
        boolean z10 = aAnYcst.zDWsfFRp() != -1;
        if (!z10) {
            HicDZW.MY3jR mY3jR = HicDZW.eszJ2B0a;
            String strIvfTYNl = aAnYcst.ivfTYNl();
            String strName = aAnYcst.osx7Pl0E().name();
            String string = aAnYcst.eLbhX59K().toString();
            String strEszJ2B0a = aAnYcst.eszJ2B0a();
            U080F u080f = U080F.eszJ2B0a;
            HicDZW.MY3jR.dUI84(mY3jR, "pds_popup_prevented", strEszJ2B0a, strIvfTYNl, strName, string, u080f.q1ORKN(), u080f.oZ7qYn(), null, 128, null);
        }
        return !z10;
    }

    public final boolean ivfTYNl(AAnYcst aAnYcst) {
        LNd998w lNd998wELbhX59K = aAnYcst.eLbhX59K();
        aAnYcst.oZ7qYn();
        U080F u080f = U080F.eszJ2B0a;
        u080f.q1ORKN();
        u080f.oZ7qYn();
        Objects.toString(lNd998wELbhX59K);
        return !aAnYcst.oZ7qYn() && u080f.oZ7qYn() == 1 && u080f.q1ORKN() == 1;
    }

    public final boolean osx7Pl0E(AAnYcst pdsDataModel) {
        Intrinsics.checkNotNullParameter(pdsDataModel, "pdsDataModel");
        return U080F.eszJ2B0a.jAM6dcNA() || eszJ2B0a(pdsDataModel) || eLbhX59K(pdsDataModel) || dUI84() || zDWsfFRp(pdsDataModel) || aXYSYCVY(pdsDataModel);
    }

    public final boolean zDWsfFRp(AAnYcst aAnYcst) {
        return ivfTYNl(aAnYcst);
    }
}
