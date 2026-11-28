package Kt;

import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.eclipse.paho.mqttv5.client.logging.JSR47Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY = null;
    public static String eLbhX59K = JSR47Logger.class.getName();
    public static final String eszJ2B0a = "Kt.AAnYcst";

    public static MY3jR aXYSYCVY(String str, ResourceBundle resourceBundle, String str2, String str3) {
        try {
            MY3jR mY3jR = (MY3jR) Class.forName(str).newInstance();
            mY3jR.initialise(resourceBundle, str2, str3);
            return mY3jR;
        } catch (ClassNotFoundException | ExceptionInInitializerError | IllegalAccessException | InstantiationException | NoClassDefFoundError | SecurityException unused) {
            return null;
        }
    }

    public static MY3jR eszJ2B0a(String str, String str2) {
        String str3 = aXYSYCVY;
        if (str3 == null) {
            str3 = eLbhX59K;
        }
        MY3jR mY3jRAXYSYCVY = aXYSYCVY(str3, ResourceBundle.getBundle(str), str2, null);
        if (mY3jRAXYSYCVY != null) {
            return mY3jRAXYSYCVY;
        }
        throw new MissingResourceException("Error locating the logging class", eszJ2B0a, str2);
    }
}
