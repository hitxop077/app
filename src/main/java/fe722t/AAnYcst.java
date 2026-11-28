package fe722t;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AAnYcst {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final AAnYcst eszJ2B0a(Context context, String str) {
            RNKsLmd rNKsLmd;
            SFMiYa sFMiYa = RNKsLmd.zPJpxWz;
            RNKsLmd rNKsLmd2 = RNKsLmd.qLLw0g;
            if (rNKsLmd2 != null) {
                return rNKsLmd2;
            }
            synchronized (sFMiYa) {
                rNKsLmd = RNKsLmd.qLLw0g;
                if (rNKsLmd == null) {
                    rNKsLmd = new RNKsLmd(context.getApplicationContext(), str);
                    RNKsLmd.qLLw0g = rNKsLmd;
                }
            }
            return rNKsLmd;
        }
    }

    Object aXYSYCVY(String str, String str2, String str3, String str4, String str5, Continuation continuation);

    Object eLbhX59K(Continuation continuation);

    Object eszJ2B0a(Continuation continuation);

    Object ivfTYNl(GAJbYy gAJbYy, Continuation continuation);

    Object osx7Pl0E(String str, Continuation continuation);

    Object zDWsfFRp(Continuation continuation);
}
