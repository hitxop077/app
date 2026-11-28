package p477pi;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.uthlisting.ui.view.MY3jR;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements MY3jR {
    public final int aXYSYCVY;
    public MY3jR eLbhX59K;
    public final Bh.MY3jR eszJ2B0a;

    public AAnYcst(Bh.MY3jR rolloutManager) {
        Intrinsics.checkNotNullParameter(rolloutManager, "rolloutManager");
        this.eszJ2B0a = rolloutManager;
        this.aXYSYCVY = GTMLoader.eszJ2B0a.dQccS3();
        this.eLbhX59K = MY3jR.PASSBOOK_HOME;
    }

    @Override // p477pi.MY3jR
    public void aXYSYCVY(MY3jR screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.eLbhX59K = screen;
    }

    @Override // p477pi.MY3jR
    public boolean eLbhX59K() {
        if (!this.eszJ2B0a.aXYSYCVY("MapperEntry") || this.eLbhX59K != MY3jR.PASSBOOK_HOME) {
            return false;
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        String strOZ7qYn = hicDZW.oZ7qYn();
        long jDUI84 = hicDZW.dUI84();
        if (Intrinsics.areEqual(strOZ7qYn, "ACTIVE")) {
            return false;
        }
        if (jDUI84 == -1) {
            return true;
        }
        long jEszJ2B0a = BgOcqi.eszJ2B0a.eszJ2B0a() - jDUI84;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.toMillis(this.aXYSYCVY);
        return jEszJ2B0a > timeUnit.toMillis((long) this.aXYSYCVY);
    }

    @Override // p477pi.MY3jR
    public void eszJ2B0a(long j10) {
        HicDZW.eszJ2B0a.wtGiK9b(j10);
    }
}
