package l0cqwz;

import androidx.camera.core.ImageProcessingUtil;
import java.util.Objects;
import nuw20tz.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZKBAd implements nhyo99.LksRT6 {
    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nhyo99.RkdvoZ apply(nhyo99.RkdvoZ rkdvoZ) {
        androidx.camera.core.XbU7b xbU7b = new androidx.camera.core.XbU7b(PNhZ1c.eszJ2B0a(rkdvoZ.oZ7qYn().getWidth(), rkdvoZ.oZ7qYn().getHeight(), 256, 2));
        androidx.camera.core.LNd998w lNd998wIvfTYNl = ImageProcessingUtil.ivfTYNl(xbU7b, (byte[]) rkdvoZ.eLbhX59K());
        xbU7b.zPJpxWz();
        Objects.requireNonNull(lNd998wIvfTYNl);
        irvr1b.XbU7b xbU7bZDWsfFRp = rkdvoZ.zDWsfFRp();
        Objects.requireNonNull(xbU7bZDWsfFRp);
        return nhyo99.RkdvoZ.qLLw0g(lNd998wIvfTYNl, xbU7bZDWsfFRp, rkdvoZ.aXYSYCVY(), rkdvoZ.osx7Pl0E(), rkdvoZ.dUI84(), rkdvoZ.eszJ2B0a());
    }
}
