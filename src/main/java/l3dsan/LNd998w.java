package l3dsan;

import android.media.CamcorderProfile;
import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static List aXYSYCVY(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.audioCodec;
        arrayList.add(OhhnIqrf.MY3jR.eszJ2B0a(i10, OhhnIqrf.dUI84(i10), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, OhhnIqrf.eszJ2B0a(camcorderProfile.audioCodec)));
        return arrayList;
    }

    public static List eLbhX59K(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.videoCodec;
        arrayList.add(OhhnIqrf.RFQ3AA8.eszJ2B0a(i10, OhhnIqrf.osx7Pl0E(i10), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }

    public static OhhnIqrf eszJ2B0a(CamcorderProfile camcorderProfile) {
        return OhhnIqrf.AAnYcst.oZ7qYn(camcorderProfile.duration, camcorderProfile.fileFormat, aXYSYCVY(camcorderProfile), eLbhX59K(camcorderProfile));
    }
}
