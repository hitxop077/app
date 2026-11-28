package cfd8oos;

import android.content.Context;
import androidx.lifecycle.RkdvoZ;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.AXWzg4r;
import nuw20tz.Bv3FS;
import nuw20tz.JmXmcSi;
import nuw20tz.Sk4GIh;
import nuw20tz.UhFXwfhx;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final Lx1jI eLbhX59K = new Lx1jI(new W7Cnq5());
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Lx1jI ivfTYNl(Function1 function1, Object obj) {
            return (Lx1jI) function1.invoke(obj);
        }

        public static final Lx1jI zDWsfFRp(Void r10) {
            return Lx1jI.eLbhX59K;
        }

        public final kh5243.N1vNRFSd eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            wodoxfe.HicDZW.dUI84(context);
            kh5243.N1vNRFSd n1vNRFSdOsx7Pl0E = Lx1jI.eLbhX59K.osx7Pl0E(context);
            final Function1 function1 = new Function1() { // from class: cfd8oos.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.MY3jR.zDWsfFRp((Void) obj);
                }
            };
            kh5243.N1vNRFSd n1vNRFSdC1pvtY = SFMiYa.c1pvtY(n1vNRFSdOsx7Pl0E, new cep38wc.MY3jR() { // from class: cfd8oos.JQAVH
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return Lx1jI.MY3jR.ivfTYNl(function1, obj);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdC1pvtY, "transform(...)");
            return n1vNRFSdC1pvtY;
        }

        public MY3jR() {
        }
    }

    public Lx1jI(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public static final kh5243.N1vNRFSd ivfTYNl(Context context) {
        return aXYSYCVY.eLbhX59K(context);
    }

    public final void dUI84(Sk4GIh... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        this.eszJ2B0a.jdF33N((Sk4GIh[]) Arrays.copyOf(useCases, useCases.length));
    }

    public final Bv3FS eLbhX59K(RkdvoZ lifecycleOwner, JmXmcSi cameraSelector, UhFXwfhx useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        return this.eszJ2B0a.uTIfLNK0(lifecycleOwner, cameraSelector, useCaseGroup);
    }

    public final void oZ7qYn() {
        this.eszJ2B0a.gA0EO();
    }

    public final kh5243.N1vNRFSd osx7Pl0E(Context context) {
        return this.eszJ2B0a.n84TFkA9(context, null);
    }

    public AXWzg4r zDWsfFRp(JmXmcSi cameraSelector) {
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        return this.eszJ2B0a.jAM6dcNA(cameraSelector);
    }
}
