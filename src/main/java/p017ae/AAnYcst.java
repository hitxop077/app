package p017ae;

import Zd.MY3jR;
import java.lang.reflect.InvocationTargetException;
import net.one97.paytm.dynamic.module.insurance.InsuranceImplProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class AAnYcst {
    public static AAnYcst aXYSYCVY;
    public MY3jR eszJ2B0a;

    public static MY3jR aXYSYCVY() {
        return eszJ2B0a().eszJ2B0a;
    }

    public static void eLbhX59K(MY3jR mY3jR) {
        if (aXYSYCVY == null) {
            AAnYcst aAnYcst = new AAnYcst();
            aXYSYCVY = aAnYcst;
            aAnYcst.eszJ2B0a = mY3jR;
        }
    }

    public static AAnYcst eszJ2B0a() {
        if (aXYSYCVY == null) {
            synchronized (AAnYcst.class) {
                zDWsfFRp();
            }
        }
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new RuntimeException("getInstance() called before InsuranceImplProvider's init()");
    }

    public static void zDWsfFRp() {
        try {
            InsuranceImplProvider.class.getMethod("init", null).invoke(null, null);
        } catch (ClassNotFoundException e10) {
            e10.getLocalizedMessage();
        } catch (IllegalAccessException e11) {
            e11.getLocalizedMessage();
        } catch (NoSuchMethodException e12) {
            e12.getLocalizedMessage();
        } catch (InvocationTargetException e13) {
            e13.getLocalizedMessage();
        }
    }
}
