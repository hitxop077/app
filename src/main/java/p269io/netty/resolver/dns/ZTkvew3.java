package p269io.netty.resolver.dns;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p269io.netty.util.Gyx10a;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.XR9Xco;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZTkvew3 implements ItX6BnZf {
    public final Map aXYSYCVY;
    public final ZKBAd eszJ2B0a;
    public static final LNd998w eLbhX59K = N1vNRFSd.aXYSYCVY(ZTkvew3.class);
    public static final Pattern zDWsfFRp = Pattern.compile("\\s+");
    public static final String ivfTYNl = System.getenv("RES_OPTIONS");

    public ZTkvew3(File file, File... fileArr) throws Throwable {
        Map mapELbhX59K = eLbhX59K((File) VVpVRy.eLbhX59K(file, "etcResolvConf"));
        boolean z10 = (fileArr == null || fileArr.length == 0) ? false : true;
        Map mapELbhX59K2 = z10 ? eLbhX59K(fileArr) : mapELbhX59K;
        this.aXYSYCVY = mapELbhX59K2;
        ZKBAd zKBAd = (ZKBAd) mapELbhX59K.get(file.getName());
        if (zKBAd == null) {
            Collection collectionValues = mapELbhX59K.values();
            if (collectionValues.isEmpty()) {
                throw new IllegalArgumentException(file + " didn't provide any name servers");
            }
            this.eszJ2B0a = (ZKBAd) collectionValues.iterator().next();
        } else {
            this.eszJ2B0a = zKBAd;
        }
        if (z10) {
            mapELbhX59K2.putAll(mapELbhX59K);
        }
    }

    public static List dUI84(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        int iIvfTYNl;
        ArrayList arrayList = new ArrayList();
        FileReader fileReader = new FileReader(file);
        String strSubstring = null;
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (strSubstring == null && line.startsWith(CJRConstants.KEY_DOMAIN)) {
                        int iIvfTYNl2 = H8UuVVi.ivfTYNl(line, 6);
                        if (iIvfTYNl2 >= 0) {
                            strSubstring = line.substring(iIvfTYNl2);
                        }
                    } else if (line.startsWith("search") && (iIvfTYNl = H8UuVVi.ivfTYNl(line, 6)) >= 0) {
                        Collections.addAll(arrayList, zDWsfFRp.split(line.substring(iIvfTYNl)));
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader == null) {
                        fileReader.close();
                        throw th2;
                    }
                    bufferedReader.close();
                    throw th2;
                }
            }
            bufferedReader.close();
            return (strSubstring == null || !arrayList.isEmpty()) ? arrayList : Collections.singletonList(strSubstring);
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[PHI: r11
  0x0079: PHI (r11v7 boolean) = (r11v5 boolean), (r11v5 boolean), (r11v5 boolean), (r11v8 boolean) binds: [B:20:0x005a, B:24:0x0063, B:26:0x0067, B:31:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    public static Map eLbhX59K(File... fileArr) throws Throwable {
        boolean z10;
        String str;
        int i10;
        int i11;
        boolean z11;
        String str2;
        int i12;
        String strSubstring;
        File[] fileArr2 = fileArr;
        HashMap map = new HashMap(fileArr2.length << 1);
        String str3 = ivfTYNl;
        String str4 = "rotate";
        boolean z12 = str3 != null && str3.contains("rotate");
        int length = fileArr2.length;
        int i13 = 0;
        while (i13 < length) {
            File file = fileArr2[i13];
            if (file.isFile()) {
                FileReader fileReader = new FileReader(file);
                BufferedReader bufferedReader = null;
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                    try {
                        ArrayList arrayList = new ArrayList(2);
                        boolean zContains = z12;
                        int i14 = 53;
                        String name = file.getName();
                        ArrayList arrayList2 = arrayList;
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                z10 = z12;
                                str = str4;
                                i10 = length;
                                i11 = i13;
                                if (!arrayList2.isEmpty()) {
                                    q1ORKN(map, name, arrayList2, zContains);
                                }
                                bufferedReader2.close();
                                break;
                            }
                            String strTrim = line.trim();
                            try {
                                if (strTrim.isEmpty()) {
                                    z11 = z12;
                                    str2 = str4;
                                    i12 = length;
                                    i13 = i13;
                                } else {
                                    try {
                                        char cCharAt = strTrim.charAt(0);
                                        if (cCharAt == '#' || cCharAt == ';') {
                                            z11 = z12;
                                            str2 = str4;
                                            i12 = length;
                                            i13 = i13;
                                        } else if (!zContains && strTrim.startsWith("options ")) {
                                            zContains = strTrim.contains(str4);
                                            z11 = z12;
                                            str2 = str4;
                                            i12 = length;
                                            i13 = i13;
                                        } else if (strTrim.startsWith("nameserver")) {
                                            try {
                                                int iIvfTYNl = H8UuVVi.ivfTYNl(strTrim, 10);
                                                z11 = z12;
                                                if (iIvfTYNl < 0) {
                                                    throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". value: " + strTrim);
                                                }
                                                str2 = str4;
                                                try {
                                                    int iOsx7Pl0E = H8UuVVi.osx7Pl0E(strTrim, iIvfTYNl);
                                                    i12 = length;
                                                    if (iOsx7Pl0E == -1) {
                                                        try {
                                                            strSubstring = strTrim.substring(iIvfTYNl);
                                                        } catch (IllegalArgumentException e10) {
                                                            e = e10;
                                                            i13 = i13;
                                                            eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        }
                                                    } else {
                                                        int iIvfTYNl2 = H8UuVVi.ivfTYNl(strTrim, iOsx7Pl0E);
                                                        if (iIvfTYNl2 == -1 || strTrim.charAt(iIvfTYNl2) != '#') {
                                                            throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". value: " + strTrim);
                                                        }
                                                        strSubstring = strTrim.substring(iIvfTYNl, iOsx7Pl0E);
                                                    }
                                                    try {
                                                        if (!Gyx10a.mTWLV(strSubstring) && !Gyx10a.n84TFkA9(strSubstring)) {
                                                            int iLastIndexOf = strSubstring.lastIndexOf(46);
                                                            int i15 = iLastIndexOf + 1;
                                                            if (i15 >= strSubstring.length()) {
                                                                throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". invalid IP value: " + strTrim);
                                                            }
                                                            i14 = Integer.parseInt(strSubstring.substring(i15));
                                                            try {
                                                                strSubstring = strSubstring.substring(0, iLastIndexOf);
                                                            } catch (IllegalArgumentException e11) {
                                                                e = e11;
                                                                eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                            }
                                                        }
                                                        InetSocketAddress inetSocketAddressDUI84 = XR9Xco.dUI84(strSubstring, i14);
                                                        if (!inetSocketAddressDUI84.isUnresolved()) {
                                                            arrayList2.add(inetSocketAddressDUI84);
                                                        }
                                                    } catch (IllegalArgumentException e12) {
                                                        e = e12;
                                                        eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        z12 = z11;
                                                        str4 = str2;
                                                        length = i12;
                                                        i13 = i13;
                                                    }
                                                } catch (IllegalArgumentException e13) {
                                                    e = e13;
                                                    i12 = length;
                                                    i13 = i13;
                                                    eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                    z12 = z11;
                                                    str4 = str2;
                                                    length = i12;
                                                    i13 = i13;
                                                }
                                            } catch (IllegalArgumentException e14) {
                                                e = e14;
                                                z11 = z12;
                                                str2 = str4;
                                            }
                                        } else {
                                            z11 = z12;
                                            str2 = str4;
                                            i12 = length;
                                            i13 = i13;
                                            if (strTrim.startsWith(CJRConstants.KEY_DOMAIN)) {
                                                int iIvfTYNl3 = H8UuVVi.ivfTYNl(strTrim, 6);
                                                if (iIvfTYNl3 < 0) {
                                                    throw new IllegalArgumentException("error parsing label domain in file " + file + " value: " + strTrim);
                                                }
                                                String strSubstring2 = strTrim.substring(iIvfTYNl3);
                                                try {
                                                    if (!arrayList2.isEmpty()) {
                                                        try {
                                                            q1ORKN(map, strSubstring2, arrayList2, zContains);
                                                        } catch (IllegalArgumentException e15) {
                                                            e = e15;
                                                            name = strSubstring2;
                                                            eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        }
                                                    }
                                                    try {
                                                        arrayList2 = new ArrayList(2);
                                                        name = strSubstring2;
                                                    } catch (IllegalArgumentException e16) {
                                                        e = e16;
                                                        name = strSubstring2;
                                                        eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                    }
                                                } catch (IllegalArgumentException e17) {
                                                    e = e17;
                                                }
                                            } else {
                                                try {
                                                    if (strTrim.startsWith("port")) {
                                                        int iIvfTYNl4 = H8UuVVi.ivfTYNl(strTrim, 4);
                                                        if (iIvfTYNl4 < 0) {
                                                            throw new IllegalArgumentException("error parsing label port in file " + file + " value: " + strTrim);
                                                        }
                                                        i14 = Integer.parseInt(strTrim.substring(iIvfTYNl4));
                                                    } else if (strTrim.startsWith("sortlist")) {
                                                        eLbhX59K.info("row type {} not supported. Ignoring line: {}", "sortlist", strTrim);
                                                    }
                                                } catch (IllegalArgumentException e18) {
                                                    e = e18;
                                                    eLbhX59K.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                }
                                            }
                                        }
                                    } catch (IllegalArgumentException e19) {
                                        e = e19;
                                        z11 = z12;
                                        str2 = str4;
                                        i12 = length;
                                        i13 = i13;
                                    }
                                }
                            } catch (IllegalArgumentException e20) {
                                e = e20;
                                z11 = z12;
                                str2 = str4;
                                i12 = length;
                            }
                            z12 = z11;
                            str4 = str2;
                            length = i12;
                            i13 = i13;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader == null) {
                            fileReader.close();
                        } else {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                z10 = z12;
                str = str4;
                i10 = length;
                i11 = i13;
            }
            i13 = i11 + 1;
            fileArr2 = fileArr;
            z12 = z10;
            str4 = str;
            length = i10;
        }
        return map;
    }

    public static ZQB7k ivfTYNl(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        ZQB7k.AAnYcst aAnYcstELbhX59K = ZQB7k.eLbhX59K();
        FileReader fileReader = new FileReader(file);
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith("options ")) {
                        rjljd6i(line.substring(8), aAnYcstELbhX59K);
                        break;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader == null) {
                        fileReader.close();
                    } else {
                        bufferedReader.close();
                    }
                    throw th2;
                }
            }
            bufferedReader.close();
            String str = ivfTYNl;
            if (str != null) {
                rjljd6i(str, aAnYcstELbhX59K);
            }
            return aAnYcstELbhX59K.eszJ2B0a();
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
    }

    public static int oZ7qYn(String str, String str2) {
        return Integer.parseInt(str.substring(str2.length()));
    }

    public static List osx7Pl0E() {
        return dUI84(new File("/etc/resolv.conf"));
    }

    public static void q1ORKN(Map map, String str, List list, boolean z10) {
        qLLw0g(map, str, z10 ? ZKBAd.eszJ2B0a(list) : ZKBAd.zDWsfFRp(list));
    }

    public static void qLLw0g(Map map, String str, ZKBAd zKBAd) {
        ZKBAd zKBAd2 = (ZKBAd) map.put(str, zKBAd);
        if (zKBAd2 != null) {
            map.put(str, zKBAd2);
            LNd998w lNd998w = eLbhX59K;
            if (lNd998w.isDebugEnabled()) {
                lNd998w.debug("Domain name {} already maps to addresses {} so new addresses {} will be discarded", str, zKBAd2, zKBAd);
            }
        }
    }

    public static void rjljd6i(String str, ZQB7k.AAnYcst aAnYcst) {
        for (String str2 : zDWsfFRp.split(str)) {
            try {
                if (str2.startsWith("ndots:")) {
                    aAnYcst.eLbhX59K(oZ7qYn(str2, "ndots:"));
                } else if (str2.startsWith("attempts:")) {
                    aAnYcst.aXYSYCVY(oZ7qYn(str2, "attempts:"));
                } else if (str2.startsWith("timeout:")) {
                    aAnYcst.zDWsfFRp(oZ7qYn(str2, "timeout:"));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static ZQB7k zDWsfFRp() {
        return ivfTYNl(new File("/etc/resolv.conf"));
    }

    public static ItX6BnZf zPJpxWz() {
        try {
            ZTkvew3 zTkvew3 = new ZTkvew3("/etc/resolv.conf", "/etc/resolver");
            return zTkvew3.aXYSYCVY() ? zTkvew3 : JQAVH.aXYSYCVY;
        } catch (Exception e10) {
            LNd998w lNd998w = eLbhX59K;
            if (lNd998w.isDebugEnabled()) {
                lNd998w.debug("failed to parse {} and/or {}", "/etc/resolv.conf", "/etc/resolver", e10);
            }
            return JQAVH.aXYSYCVY;
        }
    }

    public final boolean aXYSYCVY() {
        return (this.aXYSYCVY.isEmpty() && this.eszJ2B0a.dUI84().next() == null) ? false : true;
    }

    @Override // p269io.netty.resolver.dns.ItX6BnZf
    public AliKj1I eszJ2B0a(String str) {
        while (true) {
            int iIndexOf = str.indexOf(46, 1);
            if (iIndexOf < 0 || iIndexOf == str.length() - 1) {
                break;
            }
            ZKBAd zKBAd = (ZKBAd) this.aXYSYCVY.get(str);
            if (zKBAd != null) {
                return zKBAd.dUI84();
            }
            str = str.substring(iIndexOf + 1);
        }
        return this.eszJ2B0a.dUI84();
    }

    public ZTkvew3(String str, String str2) {
        this(str == null ? null : new File(str), str2 != null ? new File(str2).listFiles() : null);
    }
}
