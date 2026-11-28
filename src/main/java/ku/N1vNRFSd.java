package ku;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.Bv3FS;
import org.slf4j.helpers.Gyx10a;
import org.slf4j.helpers.HicDZW;
import org.slf4j.helpers.U080F;
import org.slf4j.helpers.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static volatile int eszJ2B0a;
    public static volatile lu.N1vNRFSd ivfTYNl;
    public static final U080F aXYSYCVY = new U080F();
    public static final HicDZW eLbhX59K = new HicDZW();
    public static boolean zDWsfFRp = Gyx10a.zDWsfFRp("slf4j.detectLoggerNameMismatch");
    public static final String[] osx7Pl0E = {"2.0"};

    public static final void aXYSYCVY() {
        try {
            List listOZ7qYn = oZ7qYn();
            c1pvtY(listOZ7qYn);
            if (listOZ7qYn == null || listOZ7qYn.isEmpty()) {
                eszJ2B0a = 4;
                Bv3FS.rjljd6i("No SLF4J providers were found.");
                Bv3FS.rjljd6i("Defaulting to no-operation (NOP) logger implementation");
                Bv3FS.rjljd6i("See https://www.slf4j.org/codes.html#noProviders for further details.");
                sMxPLer(dUI84());
            } else {
                ivfTYNl = (lu.N1vNRFSd) listOZ7qYn.get(0);
                ivfTYNl.initialize();
                eszJ2B0a = 3;
                bsO5Vo(listOZ7qYn);
            }
            rtsRj();
        } catch (Exception e10) {
            osx7Pl0E(e10);
            throw new IllegalStateException("Unexpected initialization failure", e10);
        }
    }

    public static void bsO5Vo(List list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (yxejkub(list)) {
            Bv3FS.osx7Pl0E("Actual provider is of type [" + list.get(0) + "]");
            return;
        }
        Bv3FS.eszJ2B0a("Connected with provider of type [" + ((lu.N1vNRFSd) list.get(0)).getClass().getName() + "]");
    }

    public static void c1pvtY(List list) {
        if (yxejkub(list)) {
            Bv3FS.rjljd6i("Class path contains multiple SLF4J providers.");
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Bv3FS.rjljd6i("Found provider [" + ((lu.N1vNRFSd) it2.next()) + "]");
            }
            Bv3FS.rjljd6i("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static Set dUI84() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = N1vNRFSd.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e10) {
            Bv3FS.eLbhX59K("Error getting resources from path", e10);
        }
        return linkedHashSet;
    }

    public static void eImdmIyv(List list, Iterator it2) {
        try {
            list.add((lu.N1vNRFSd) it2.next());
        } catch (ServiceConfigurationError e10) {
            Bv3FS.aXYSYCVY("A service provider failed to instantiate:\n" + e10.getMessage());
        }
    }

    public static void eLbhX59K(org.slf4j.event.N1vNRFSd n1vNRFSd, int i10) {
        if (n1vNRFSd.eLbhX59K().eLbhX59K()) {
            zDWsfFRp(i10);
        } else {
            if (n1vNRFSd.eLbhX59K().zDWsfFRp()) {
                return;
            }
            ivfTYNl();
        }
    }

    public static void ivfTYNl() {
        Bv3FS.rjljd6i("The following set of substitute loggers may have been accessed");
        Bv3FS.rjljd6i("during the initialization phase. Logging calls during this");
        Bv3FS.rjljd6i("phase were not honored. However, subsequent logging calls to these");
        Bv3FS.rjljd6i("loggers will work as normally expected.");
        Bv3FS.rjljd6i("See also https://www.slf4j.org/codes.html#substituteLogger");
    }

    public static final void jAM6dcNA() {
        aXYSYCVY();
        if (eszJ2B0a == 3) {
            mK94T();
        }
    }

    public static final void mK94T() {
        try {
            String strAXYSYCVY = ivfTYNl.aXYSYCVY();
            boolean z10 = false;
            for (String str : osx7Pl0E) {
                if (strAXYSYCVY.startsWith(str)) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            Bv3FS.rjljd6i("The requested version " + strAXYSYCVY + " by your slf4j provider is not compatible with " + Arrays.asList(osx7Pl0E).toString());
            Bv3FS.rjljd6i("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (Throwable th2) {
            Bv3FS.eLbhX59K("Unexpected problem occurred during version sanity check", th2);
        }
    }

    public static lu.N1vNRFSd mTWLV(ClassLoader classLoader) {
        String property = System.getProperty("slf4j.provider");
        if (property != null && !property.isEmpty()) {
            try {
                Bv3FS.osx7Pl0E(String.format("Attempting to load provider \"%s\" specified via \"%s\" system property", property, "slf4j.provider"));
                return (lu.N1vNRFSd) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e10) {
                Bv3FS.eLbhX59K(String.format("Specified SLF4JServiceProvider (%s) does not implement SLF4JServiceProvider interface", property), e10);
                return null;
            } catch (ClassNotFoundException e11) {
                e = e11;
                Bv3FS.eLbhX59K(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (IllegalAccessException e12) {
                e = e12;
                Bv3FS.eLbhX59K(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (InstantiationException e13) {
                e = e13;
                Bv3FS.eLbhX59K(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (NoSuchMethodException e14) {
                e = e14;
                Bv3FS.eLbhX59K(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (InvocationTargetException e15) {
                e = e15;
                Bv3FS.eLbhX59K(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            }
        }
        return null;
    }

    public static void n84TFkA9(org.slf4j.event.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            return;
        }
        VVpVRy vVpVRyELbhX59K = n1vNRFSd.eLbhX59K();
        String name = vVpVRyELbhX59K.getName();
        if (vVpVRyELbhX59K.ivfTYNl()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (vVpVRyELbhX59K.zDWsfFRp()) {
            return;
        }
        if (!vVpVRyELbhX59K.eLbhX59K()) {
            Bv3FS.rjljd6i(name);
        } else if (vVpVRyELbhX59K.isEnabledForLevel(n1vNRFSd.aXYSYCVY())) {
            vVpVRyELbhX59K.osx7Pl0E(n1vNRFSd);
        }
    }

    public static List oZ7qYn() {
        ArrayList arrayList = new ArrayList();
        ClassLoader classLoader = N1vNRFSd.class.getClassLoader();
        lu.N1vNRFSd n1vNRFSdMTWLV = mTWLV(classLoader);
        if (n1vNRFSdMTWLV != null) {
            arrayList.add(n1vNRFSdMTWLV);
            return arrayList;
        }
        Iterator it2 = uYRSwDm(classLoader).iterator();
        while (it2.hasNext()) {
            eImdmIyv(arrayList, it2);
        }
        return arrayList;
    }

    public static void osx7Pl0E(Throwable th2) {
        eszJ2B0a = 2;
        Bv3FS.eLbhX59K("Failed to instantiate SLF4J LoggerFactory", th2);
    }

    public static void oyaOvpOs() {
        LinkedBlockingQueue linkedBlockingQueueELbhX59K = aXYSYCVY.eLbhX59K().eLbhX59K();
        int size = linkedBlockingQueueELbhX59K.size();
        ArrayList<org.slf4j.event.N1vNRFSd> arrayList = new ArrayList(128);
        int i10 = 0;
        while (linkedBlockingQueueELbhX59K.drainTo(arrayList, 128) != 0) {
            for (org.slf4j.event.N1vNRFSd n1vNRFSd : arrayList) {
                n84TFkA9(n1vNRFSd);
                int i11 = i10 + 1;
                if (i10 == 0) {
                    eLbhX59K(n1vNRFSd, size);
                }
                i10 = i11;
            }
            arrayList.clear();
        }
    }

    public static RFQ3AA8 q1ORKN(String str) {
        return zPJpxWz().eszJ2B0a(str);
    }

    public static RFQ3AA8 qLLw0g(Class cls) {
        Class clsEszJ2B0a;
        RFQ3AA8 rfq3aa8Q1ORKN = q1ORKN(cls.getName());
        if (zDWsfFRp && (clsEszJ2B0a = Gyx10a.eszJ2B0a()) != null && rJCQt16(cls, clsEszJ2B0a)) {
            Bv3FS.rjljd6i(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", rfq3aa8Q1ORKN.getName(), clsEszJ2B0a.getName()));
            Bv3FS.rjljd6i("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return rfq3aa8Q1ORKN;
    }

    public static boolean rJCQt16(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    public static void rjljd6i() {
        U080F u080f = aXYSYCVY;
        synchronized (u080f) {
            try {
                u080f.eLbhX59K().ivfTYNl();
                for (VVpVRy vVpVRy : u080f.eLbhX59K().zDWsfFRp()) {
                    vVpVRy.dUI84(q1ORKN(vVpVRy.getName()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void rtsRj() {
        rjljd6i();
        oyaOvpOs();
        aXYSYCVY.eLbhX59K().aXYSYCVY();
    }

    public static void sMxPLer(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Bv3FS.rjljd6i("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Bv3FS.rjljd6i("Ignoring binding found at [" + ((URL) it2.next()) + "]");
        }
        Bv3FS.rjljd6i("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static lu.N1vNRFSd uTIfLNK0() {
        if (eszJ2B0a == 0) {
            synchronized (N1vNRFSd.class) {
                try {
                    if (eszJ2B0a == 0) {
                        eszJ2B0a = 1;
                        jAM6dcNA();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i10 = eszJ2B0a;
        if (i10 == 1) {
            return aXYSYCVY;
        }
        if (i10 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i10 == 3) {
            return ivfTYNl;
        }
        if (i10 == 4) {
            return eLbhX59K;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static ServiceLoader uYRSwDm(final ClassLoader classLoader) {
        return System.getSecurityManager() == null ? ServiceLoader.load(lu.N1vNRFSd.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: ku.LNd998w
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(lu.N1vNRFSd.class, classLoader);
            }
        });
    }

    public static boolean yxejkub(List list) {
        return list.size() > 1;
    }

    public static void zDWsfFRp(int i10) {
        Bv3FS.rjljd6i("A number (" + i10 + ") of logging calls during the initialization phase have been intercepted and are");
        Bv3FS.rjljd6i("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Bv3FS.rjljd6i("See also https://www.slf4j.org/codes.html#replay");
    }

    public static MY3jR zPJpxWz() {
        return uTIfLNK0().eszJ2B0a();
    }
}
