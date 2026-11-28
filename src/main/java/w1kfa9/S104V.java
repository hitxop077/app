package w1kfa9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class S104V {
    public static nuw20tz.XR9Xco eszJ2B0a(androidx.camera.camera2.internal.compat.GU39Hcg gU39Hcg) {
        int reason = gU39Hcg.getReason();
        int i10 = 1;
        if (reason != 1) {
            i10 = 2;
            if (reason != 2) {
                i10 = 3;
                if (reason != 3) {
                    i10 = 4;
                    if (reason != 4) {
                        i10 = 5;
                        if (reason != 5) {
                            i10 = reason != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new nuw20tz.XR9Xco(i10, gU39Hcg);
    }
}
