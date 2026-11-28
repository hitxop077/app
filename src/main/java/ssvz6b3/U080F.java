package ssvz6b3;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public static final Pattern aXYSYCVY = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    public final XbU7b eszJ2B0a;

    public U080F(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    public static /* bridge */ /* synthetic */ Set eszJ2B0a(U080F u080f, Set set, JmXmcSi jmXmcSi, ZipFile zipFile) {
        HashSet hashSet = new HashSet();
        u080f.osx7Pl0E(jmXmcSi, set, new Lx1jI(u080f, hashSet, jmXmcSi, zipFile));
        return hashSet;
    }

    public static void ivfTYNl(JmXmcSi jmXmcSi, Bv3FS bv3FS) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(jmXmcSi.eszJ2B0a());
            try {
                String strAXYSYCVY = jmXmcSi.aXYSYCVY();
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = aXYSYCVY.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strAXYSYCVY, strGroup2, strGroup);
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new SFMiYa(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str);
                        for (SFMiYa sFMiYa : (Set) map.get(str)) {
                            if (map2.containsKey(sFMiYa.eszJ2B0a)) {
                                String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", sFMiYa.eszJ2B0a, str);
                            } else {
                                map2.put(sFMiYa.eszJ2B0a, sFMiYa);
                                String.format("NativeLibraryExtractor: using library %s for ABI %s", sFMiYa.eszJ2B0a, str);
                            }
                        }
                    } else {
                        String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str);
                    }
                }
                bv3FS.eszJ2B0a(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e10) {
                e = e10;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e11) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e11);
                    }
                }
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            zipFile = null;
        }
    }

    public final Set aXYSYCVY(JmXmcSi jmXmcSi) throws IllegalAccessException, IOException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        ivfTYNl(jmXmcSi, new HicDZW(this, jmXmcSi, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    public final Set eLbhX59K() throws IllegalAccessException, IOException, InvocationTargetException {
        Set<JmXmcSi> setZPJpxWz = this.eszJ2B0a.zPJpxWz();
        for (String str : this.eszJ2B0a.oZ7qYn()) {
            Iterator it2 = setZPJpxWz.iterator();
            do {
                if (!it2.hasNext()) {
                    String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str);
                    this.eszJ2B0a.uYRSwDm(str);
                    break;
                }
            } while (!((JmXmcSi) it2.next()).aXYSYCVY().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (JmXmcSi jmXmcSi : setZPJpxWz) {
            HashSet hashSet2 = new HashSet();
            ivfTYNl(jmXmcSi, new JQAVH(this, hashSet2, jmXmcSi));
            for (File file : this.eszJ2B0a.rjljd6i(jmXmcSi.aXYSYCVY())) {
                if (!hashSet2.contains(file)) {
                    String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), jmXmcSi.aXYSYCVY(), jmXmcSi.eszJ2B0a().getAbsolutePath());
                    this.eszJ2B0a.yxejkub(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public final void osx7Pl0E(JmXmcSi jmXmcSi, Set set, VVpVRy vVpVRy) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            SFMiYa sFMiYa = (SFMiYa) it2.next();
            File fileELbhX59K = this.eszJ2B0a.eLbhX59K(jmXmcSi.aXYSYCVY(), sFMiYa.eszJ2B0a);
            boolean z10 = false;
            if (fileELbhX59K.exists() && fileELbhX59K.length() == sFMiYa.aXYSYCVY.getSize() && XbU7b.mTWLV(fileELbhX59K)) {
                z10 = true;
            }
            vVpVRy.eszJ2B0a(sFMiYa, fileELbhX59K, z10);
        }
    }
}
