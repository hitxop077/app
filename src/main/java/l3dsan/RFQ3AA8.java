package l3dsan;

import android.media.EncoderProfiles;
import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static List aXYSYCVY(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            EncoderProfiles.AudioProfile audioProfile = (EncoderProfiles.AudioProfile) it2.next();
            arrayList.add(OhhnIqrf.MY3jR.eszJ2B0a(audioProfile.getCodec(), audioProfile.getMediaType(), audioProfile.getBitrate(), audioProfile.getSampleRate(), audioProfile.getChannels(), audioProfile.getProfile()));
        }
        return arrayList;
    }

    public static List eLbhX59K(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            EncoderProfiles.VideoProfile videoProfile = (EncoderProfiles.VideoProfile) it2.next();
            arrayList.add(OhhnIqrf.RFQ3AA8.eszJ2B0a(videoProfile.getCodec(), videoProfile.getMediaType(), videoProfile.getBitrate(), videoProfile.getFrameRate(), videoProfile.getWidth(), videoProfile.getHeight(), videoProfile.getProfile(), videoProfile.getBitDepth(), videoProfile.getChromaSubsampling(), videoProfile.getHdrFormat()));
        }
        return arrayList;
    }

    public static OhhnIqrf eszJ2B0a(EncoderProfiles encoderProfiles) {
        return OhhnIqrf.AAnYcst.oZ7qYn(encoderProfiles.getDefaultDurationSeconds(), encoderProfiles.getRecommendedFileFormat(), aXYSYCVY(encoderProfiles.getAudioProfiles()), eLbhX59K(encoderProfiles.getVideoProfiles()));
    }
}
