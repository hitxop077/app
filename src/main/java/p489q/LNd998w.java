package p489q;

import Q.AAnYcst;
import Q.MY3jR;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface LNd998w {
    MY3jR aXYSYCVY(GMtmhHQ gMtmhHQ);

    default AAnYcst dUI84(Class cls) {
        return oZ7qYn(GMtmhHQ.aXYSYCVY(cls));
    }

    AAnYcst eLbhX59K(GMtmhHQ gMtmhHQ);

    default Object eszJ2B0a(Class cls) {
        return ivfTYNl(GMtmhHQ.aXYSYCVY(cls));
    }

    default Object ivfTYNl(GMtmhHQ gMtmhHQ) {
        AAnYcst aAnYcstOZ7qYn = oZ7qYn(gMtmhHQ);
        if (aAnYcstOZ7qYn == null) {
            return null;
        }
        return aAnYcstOZ7qYn.get();
    }

    AAnYcst oZ7qYn(GMtmhHQ gMtmhHQ);

    default Set osx7Pl0E(GMtmhHQ gMtmhHQ) {
        return (Set) eLbhX59K(gMtmhHQ).get();
    }

    default MY3jR rjljd6i(Class cls) {
        return aXYSYCVY(GMtmhHQ.aXYSYCVY(cls));
    }

    default Set zDWsfFRp(Class cls) {
        return osx7Pl0E(GMtmhHQ.aXYSYCVY(cls));
    }
}
