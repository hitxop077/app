package n71byuu;

import androidx.camera.core.impl.AfGFIA;
import androidx.camera.core.impl.CuakH3s9;
import androidx.camera.core.impl.HUwff;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VI3TfJlk extends HUwff {
    public final W7Cnq5.MY3jR eLbhX59K;

    public VI3TfJlk(AfGFIA afGFIA, W7Cnq5.MY3jR mY3jR) {
        super(afGFIA);
        this.eLbhX59K = mY3jR;
    }

    @Override // androidx.camera.core.impl.HUwff, androidx.camera.core.impl.AfGFIA
    public kh5243.N1vNRFSd ivfTYNl(final List list, int i10, int i11) {
        wodoxfe.HicDZW.aXYSYCVY(list.size() == 1, "Only support one capture config.");
        final kh5243.N1vNRFSd n1vNRFSdUTIfLNK0 = uTIfLNK0(i10, 1);
        return z4yzqcs.SFMiYa.qLLw0g(Collections.singletonList(z4yzqcs.LNd998w.aXYSYCVY(n1vNRFSdUTIfLNK0).mTWLV(new z4yzqcs.MY3jR() { // from class: n71byuu.VVpVRy
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                return ((l0cqwz.Bv3FS) n1vNRFSdUTIfLNK0.get()).eszJ2B0a();
            }
        }, dqrdahh.MY3jR.eszJ2B0a()).mTWLV(new z4yzqcs.MY3jR() { // from class: n71byuu.SFMiYa
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                VI3TfJlk vI3TfJlk = this.eszJ2B0a;
                List list2 = list;
                return vI3TfJlk.eLbhX59K.eszJ2B0a(vI3TfJlk.rtsRj((CuakH3s9) list2.get(0)), vI3TfJlk.oyaOvpOs((CuakH3s9) list2.get(0)));
            }
        }, dqrdahh.MY3jR.eszJ2B0a()).mTWLV(new z4yzqcs.MY3jR() { // from class: n71byuu.U080F
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                return ((l0cqwz.Bv3FS) n1vNRFSdUTIfLNK0.get()).aXYSYCVY();
            }
        }, dqrdahh.MY3jR.eszJ2B0a())));
    }

    public final int oyaOvpOs(CuakH3s9 cuakH3s9) {
        Integer num = (Integer) cuakH3s9.dUI84().zDWsfFRp(CuakH3s9.rjljd6i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int rtsRj(CuakH3s9 cuakH3s9) {
        Integer num = (Integer) cuakH3s9.dUI84().zDWsfFRp(CuakH3s9.zPJpxWz, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
