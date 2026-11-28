package n6gcj6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.cast.framework.CastOptions;
import java.lang.reflect.InvocationTargetException;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final mo6arccs.AAnYcst eszJ2B0a = new mo6arccs.AAnYcst(jGfEYZZVjlBl.tFTNPDFUVBl);
    public static final Object aXYSYCVY = new Object();

    public static RFQ3AA8 dUI84(Context context) {
        try {
            Bundle bundle = d3ujkzn.LNd998w.eszJ2B0a(context).eLbhX59K(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                eszJ2B0a.eLbhX59K("Bundle is null", new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string == null) {
                throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
            }
            android.support.v4.media.MY3jR.eszJ2B0a(Class.forName(string).asSubclass(RFQ3AA8.class).getDeclaredConstructor(null).newInstance(null));
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            throw new IllegalStateException("Failed to initialize CastContext.", e10);
        }
    }

    public static MY3jR eLbhX59K(Context context) {
        f5zilcb.VVpVRy.osx7Pl0E("Must be called from the main thread.");
        synchronized (aXYSYCVY) {
            dUI84(context.getApplicationContext());
            context.getApplicationContext();
            throw null;
        }
    }

    public static MY3jR zDWsfFRp(Context context) {
        f5zilcb.VVpVRy.osx7Pl0E("Must be called from the main thread.");
        try {
            return eLbhX59K(context);
        } catch (RuntimeException e10) {
            eszJ2B0a.eLbhX59K("Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently.", e10);
            return null;
        }
    }

    public abstract U080F aXYSYCVY();

    public abstract CastOptions eszJ2B0a();

    public abstract Jg4Z0Io9 ivfTYNl();

    public abstract boolean osx7Pl0E();
}
