package Ga;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import p269io.netty.util.Gyx10a;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eLbhX59K;
    public final Map aXYSYCVY;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public static final Pattern eszJ2B0a = Pattern.compile("[ \t]+");
        public static final p269io.netty.util.internal.logging.LNd998w aXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(MY3jR.class);
        public static final AAnYcst eLbhX59K = new AAnYcst();

        public static File eLbhX59K() {
            if (!U080F.pXVfQS()) {
                return new File("/etc/hosts");
            }
            File file = new File(System.getenv("SystemRoot") + "\\system32\\drivers\\etc\\hosts");
            return !file.exists() ? new File("C:\\Windows\\system32\\drivers\\etc\\hosts") : file;
        }

        @Override // Ga.W7Cnq5.MY3jR
        public W7Cnq5 aXYSYCVY() {
            return osx7Pl0E(eLbhX59K(), Charset.defaultCharset());
        }

        @Override // Ga.W7Cnq5.MY3jR
        public W7Cnq5 eszJ2B0a(Charset... charsetArr) {
            return osx7Pl0E(eLbhX59K(), charsetArr);
        }

        public W7Cnq5 ivfTYNl(Reader reader) {
            byte[] bArrELbhX59K;
            List arrayList;
            p269io.netty.util.internal.VVpVRy.eLbhX59K(reader, "reader");
            BufferedReader bufferedReader = new BufferedReader(reader);
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    int iIndexOf = line.indexOf(35);
                    if (iIndexOf != -1) {
                        line = line.substring(0, iIndexOf);
                    }
                    String strTrim = line.trim();
                    if (!strTrim.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : eszJ2B0a.split(strTrim)) {
                            if (!str.isEmpty()) {
                                arrayList2.add(str);
                            }
                        }
                        if (arrayList2.size() >= 2 && (bArrELbhX59K = Gyx10a.eLbhX59K((String) arrayList2.get(0))) != null) {
                            for (int i10 = 1; i10 < arrayList2.size(); i10++) {
                                String str2 = (String) arrayList2.get(i10);
                                String lowerCase = str2.toLowerCase(Locale.ENGLISH);
                                InetAddress byAddress = InetAddress.getByAddress(str2, bArrELbhX59K);
                                if (byAddress instanceof Inet4Address) {
                                    arrayList = (List) map.get(lowerCase);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map.put(lowerCase, arrayList);
                                    }
                                } else {
                                    arrayList = (List) map2.get(lowerCase);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map2.put(lowerCase, arrayList);
                                    }
                                }
                                arrayList.add(byAddress);
                            }
                        }
                    }
                }
                W7Cnq5 w7Cnq5 = (map.isEmpty() && map2.isEmpty()) ? W7Cnq5.eLbhX59K : new W7Cnq5(map, map2);
                try {
                    bufferedReader.close();
                    return w7Cnq5;
                } catch (IOException e10) {
                    aXYSYCVY.warn("Failed to close a reader", (Throwable) e10);
                    return w7Cnq5;
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (IOException e11) {
                    aXYSYCVY.warn("Failed to close a reader", (Throwable) e11);
                }
                throw th2;
            }
        }

        public W7Cnq5 osx7Pl0E(File file, Charset... charsetArr) {
            try {
                return zDWsfFRp(file, charsetArr);
            } catch (IOException e10) {
                if (aXYSYCVY.isWarnEnabled()) {
                    aXYSYCVY.warn("Failed to load and parse hosts file at " + file.getPath(), (Throwable) e10);
                }
                return W7Cnq5.eLbhX59K;
            }
        }

        public W7Cnq5 zDWsfFRp(File file, Charset... charsetArr) throws IOException {
            p269io.netty.util.internal.VVpVRy.eLbhX59K(file, "file");
            p269io.netty.util.internal.VVpVRy.eLbhX59K(charsetArr, "charsets");
            if (charsetArr.length == 0) {
                charsetArr = new Charset[]{Charset.defaultCharset()};
            }
            if (file.exists() && file.isFile()) {
                for (Charset charset : charsetArr) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
                    try {
                        W7Cnq5 w7Cnq5IvfTYNl = ivfTYNl(bufferedReader);
                        if (w7Cnq5IvfTYNl != W7Cnq5.eLbhX59K) {
                            return w7Cnq5IvfTYNl;
                        }
                        bufferedReader.close();
                    } finally {
                        bufferedReader.close();
                    }
                }
            }
            return W7Cnq5.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        W7Cnq5 aXYSYCVY();

        W7Cnq5 eszJ2B0a(Charset... charsetArr);
    }

    static {
        Map map = Collections.EMPTY_MAP;
        eLbhX59K = new W7Cnq5(map, map);
    }

    public W7Cnq5(Map map, Map map2) {
        this.eszJ2B0a = Collections.unmodifiableMap(new HashMap(map));
        this.aXYSYCVY = Collections.unmodifiableMap(new HashMap(map2));
    }

    public static MY3jR eLbhX59K() {
        return AAnYcst.eLbhX59K;
    }

    public Map aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public Map eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
