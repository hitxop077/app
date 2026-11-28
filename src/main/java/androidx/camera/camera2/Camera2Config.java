package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.impl.B7egvu;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.I1KGSb0S;
import androidx.camera.core.impl.RNKsLmd;
import java.util.Set;
import nuw20tz.JmXmcSi;
import nuw20tz.ROakya;
import nuw20tz.XR9Xco;
import nuw20tz.ZKBAd;
import o6e1e5.VVpVRy;
import w1kfa9.B7jyquGm;
import w1kfa9.C7hy1o;
import w1kfa9.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Camera2Config {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class DefaultProvider implements ZKBAd.AAnYcst {
        @Override // nuw20tz.ZKBAd.AAnYcst
        public ZKBAd getCameraXConfig() {
            return Camera2Config.eLbhX59K();
        }
    }

    public static /* synthetic */ RNKsLmd aXYSYCVY(Context context, Object obj, Set set) throws ROakya {
        try {
            return new C7hy1o(context, obj, set);
        } catch (XR9Xco e10) {
            throw new ROakya(e10);
        }
    }

    public static ZKBAd eLbhX59K() {
        I1KGSb0S.MY3jR mY3jR = new I1KGSb0S.MY3jR() { // from class: z055aw.MY3jR
            @Override // androidx.camera.core.impl.I1KGSb0S.MY3jR
            public final I1KGSb0S eszJ2B0a(Context context, B7egvu b7egvu, JmXmcSi jmXmcSi, long j10, ZKBAd zKBAd, VVpVRy vVpVRy) {
                return new IMpOqqn(context, b7egvu, jmXmcSi, j10, zKBAd, vVpVRy);
            }
        };
        RNKsLmd.MY3jR mY3jR2 = new RNKsLmd.MY3jR() { // from class: z055aw.AAnYcst
            @Override // androidx.camera.core.impl.RNKsLmd.MY3jR
            public final RNKsLmd eszJ2B0a(Context context, Object obj, Set set) {
                return Camera2Config.aXYSYCVY(context, obj, set);
            }
        };
        return new ZKBAd.MY3jR().eLbhX59K(mY3jR).ivfTYNl(mY3jR2).rjljd6i(new CkUmZ9.RFQ3AA8() { // from class: z055aw.RFQ3AA8
            @Override // androidx.camera.core.impl.CkUmZ9.RFQ3AA8
            public final CkUmZ9 eszJ2B0a(Context context) {
                return Camera2Config.eszJ2B0a(context);
            }
        }).zDWsfFRp(0).osx7Pl0E(true).eszJ2B0a();
    }

    public static /* synthetic */ CkUmZ9 eszJ2B0a(Context context) {
        return new B7jyquGm(context);
    }
}
