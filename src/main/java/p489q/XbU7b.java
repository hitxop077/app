package p489q;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final RFQ3AA8 aXYSYCVY;
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        public final Class eszJ2B0a;

        public final Bundle aXYSYCVY(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.eszJ2B0a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Objects.toString(this.eszJ2B0a);
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @Override // q.XbU7b.RFQ3AA8
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public List eszJ2B0a(Context context) {
            Bundle bundleAXYSYCVY = aXYSYCVY(context);
            if (bundleAXYSYCVY == null) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleAXYSYCVY.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleAXYSYCVY.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        public AAnYcst(Class cls) {
            this.eszJ2B0a = cls;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        List eszJ2B0a(Object obj);
    }

    public XbU7b(Object obj, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = rfq3aa8;
    }

    public static XbU7b eLbhX59K(Context context, Class cls) {
        return new XbU7b(context, new AAnYcst(cls));
    }

    public static ComponentRegistrar zDWsfFRp(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new Jg4Z0Io9(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            String.format("Class %s is not an found.", str);
            return null;
        } catch (IllegalAccessException e10) {
            throw new Jg4Z0Io9(String.format("Could not instantiate %s.", str), e10);
        } catch (InstantiationException e11) {
            throw new Jg4Z0Io9(String.format("Could not instantiate %s.", str), e11);
        } catch (NoSuchMethodException e12) {
            throw new Jg4Z0Io9(String.format("Could not instantiate %s", str), e12);
        } catch (InvocationTargetException e13) {
            throw new Jg4Z0Io9(String.format("Could not instantiate %s", str), e13);
        }
    }

    public List aXYSYCVY() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.aXYSYCVY.eszJ2B0a(this.eszJ2B0a)) {
            arrayList.add(new Q.AAnYcst() { // from class: q.N1vNRFSd
                @Override // Q.AAnYcst
                public final Object get() {
                    return XbU7b.zDWsfFRp(str);
                }
            });
        }
        return arrayList;
    }
}
