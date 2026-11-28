package M7;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p497q7.FtRxP0tp;
import p497q7.KpPYc30;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public int dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Lazy ivfTYNl;
    public int osx7Pl0E;
    public final Lazy zDWsfFRp;

    public W7Cnq5(String priorityConfigKey, String fallbackConfig) {
        Intrinsics.checkNotNullParameter(priorityConfigKey, "priorityConfigKey");
        Intrinsics.checkNotNullParameter(fallbackConfig, "fallbackConfig");
        this.eszJ2B0a = priorityConfigKey;
        this.aXYSYCVY = fallbackConfig;
        String name = W7Cnq5.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.eLbhX59K = name;
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: M7.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.osx7Pl0E();
            }
        });
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: M7.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.rjljd6i(this.njNibPNp);
            }
        });
    }

    public static final Gson osx7Pl0E() {
        return new Gson();
    }

    public static final PriorityConfig rjljd6i(W7Cnq5 w7Cnq5) {
        return w7Cnq5.dUI84();
    }

    public final PriorityConfig dUI84() {
        KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
        return kpPYc30ELbhX59K != null ? oZ7qYn(kpPYc30ELbhX59K.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY)) : oZ7qYn(this.aXYSYCVY);
    }

    public final Gson eLbhX59K() {
        return (Gson) this.zDWsfFRp.getValue();
    }

    public final PriorityConfig ivfTYNl() {
        return (PriorityConfig) this.ivfTYNl.getValue();
    }

    public final PriorityConfig oZ7qYn(String str) {
        ArrayList<String> mandatory;
        ArrayList<String> overruled;
        try {
            PriorityConfig priorityConfig = (PriorityConfig) eLbhX59K().fromJson(str, PriorityConfig.class);
            LandingScreen landingScreen = priorityConfig.getLandingScreen();
            int size = 0;
            this.dUI84 = (landingScreen == null || (overruled = landingScreen.getOverruled()) == null) ? 0 : overruled.size();
            LandingScreen landingScreen2 = priorityConfig.getLandingScreen();
            if (landingScreen2 != null && (mandatory = landingScreen2.getMandatory()) != null) {
                size = mandatory.size();
            }
            this.osx7Pl0E = size;
            priorityConfig.toString();
            return priorityConfig;
        } catch (Exception unused) {
            PriorityConfig priorityConfig2 = (PriorityConfig) eLbhX59K().fromJson(this.aXYSYCVY, PriorityConfig.class);
            Objects.toString(priorityConfig2);
            return priorityConfig2;
        }
    }

    public final Pair zDWsfFRp(LNd998w popupName) {
        ArrayList<String> normal;
        ArrayList<String> mandatory;
        ArrayList<String> overruled;
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        VI3TfJlk vI3TfJlk = VI3TfJlk.NORMAL;
        Pair pair = new Pair(-1, vI3TfJlk);
        PriorityConfig priorityConfigIvfTYNl = ivfTYNl();
        LandingScreen landingScreen = priorityConfigIvfTYNl.getLandingScreen();
        int iIndexOf = (landingScreen == null || (overruled = landingScreen.getOverruled()) == null) ? -1 : overruled.indexOf(popupName.toString());
        if (iIndexOf != -1) {
            pair = new Pair(Integer.valueOf(iIndexOf), VI3TfJlk.OVERRULED);
        } else {
            LandingScreen landingScreen2 = priorityConfigIvfTYNl.getLandingScreen();
            int iIndexOf2 = (landingScreen2 == null || (mandatory = landingScreen2.getMandatory()) == null) ? -1 : mandatory.indexOf(popupName.toString());
            if (iIndexOf2 != -1) {
                pair = new Pair(Integer.valueOf(iIndexOf2 + this.dUI84), VI3TfJlk.MANDATORY);
            } else {
                LandingScreen landingScreen3 = priorityConfigIvfTYNl.getLandingScreen();
                int iIndexOf3 = (landingScreen3 == null || (normal = landingScreen3.getNormal()) == null) ? -1 : normal.indexOf(popupName.toString());
                if (iIndexOf3 != -1) {
                    pair = new Pair(Integer.valueOf(iIndexOf3 + this.osx7Pl0E + this.dUI84), vI3TfJlk);
                }
            }
        }
        Objects.toString(popupName);
        return pair;
    }
}
