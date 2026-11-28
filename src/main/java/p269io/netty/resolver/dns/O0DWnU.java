package p269io.netty.resolver.dns;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU {
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final O0DWnU eszJ2B0a;

        static {
            O0DWnU o0DWnUEszJ2B0a = null;
            try {
                o0DWnUEszJ2B0a = O0DWnU.eszJ2B0a("/etc/resolv.conf");
            } catch (IOException | SecurityException unused) {
            }
            eszJ2B0a = o0DWnUEszJ2B0a;
        }
    }

    public O0DWnU(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                this.eszJ2B0a = Collections.unmodifiableList(arrayList);
                return;
            }
            String strTrim = line.trim();
            if (!strTrim.isEmpty() && strTrim.startsWith("nameserver")) {
                String strSubstring = strTrim.substring(10);
                int iIndexOf = strSubstring.indexOf(35);
                String strTrim2 = (iIndexOf != -1 ? strSubstring.substring(0, iIndexOf) : strSubstring).trim();
                if (!strTrim2.isEmpty()) {
                    arrayList.add(new InetSocketAddress(strTrim2, 53));
                }
            }
        }
    }

    public static O0DWnU aXYSYCVY(BufferedReader bufferedReader) {
        return new O0DWnU(bufferedReader);
    }

    public static O0DWnU eszJ2B0a(String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new p269io.netty.util.internal.MY3jR(new FileInputStream(str), 1048576)));
        try {
            return aXYSYCVY(bufferedReader);
        } finally {
            bufferedReader.close();
        }
    }

    public static O0DWnU zDWsfFRp() {
        O0DWnU o0DWnU = MY3jR.eszJ2B0a;
        if (o0DWnU != null) {
            return o0DWnU;
        }
        throw new IllegalStateException("/etc/resolv.conf could not be read");
    }

    public List eLbhX59K() {
        return this.eszJ2B0a;
    }
}
