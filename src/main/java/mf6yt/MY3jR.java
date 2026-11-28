package mf6yt;

import hd07qwtb.W7Cnq5;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements W7Cnq5 {
    public static final MY3jR dUI84;
    public static final String eLbhX59K;
    public static final String ivfTYNl;
    public static final MY3jR oZ7qYn;
    public static final Set osx7Pl0E;
    public static final String zDWsfFRp;
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    static {
        String strEszJ2B0a = N1vNRFSd.eszJ2B0a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        eLbhX59K = strEszJ2B0a;
        String strEszJ2B0a2 = N1vNRFSd.eszJ2B0a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        zDWsfFRp = strEszJ2B0a2;
        String strEszJ2B0a3 = N1vNRFSd.eszJ2B0a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        ivfTYNl = strEszJ2B0a3;
        osx7Pl0E = Collections.unmodifiableSet(new HashSet(Arrays.asList(qszy7qz.RFQ3AA8.aXYSYCVY("proto"), qszy7qz.RFQ3AA8.aXYSYCVY("json"))));
        dUI84 = new MY3jR(strEszJ2B0a, null);
        oZ7qYn = new MY3jR(strEszJ2B0a2, strEszJ2B0a3);
    }

    public MY3jR(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }

    public static MY3jR eLbhX59K(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new MY3jR(str2, str3);
    }

    public byte[] aXYSYCVY() {
        String str = this.aXYSYCVY;
        if (str == null && this.eszJ2B0a == null) {
            return null;
        }
        String str2 = this.eszJ2B0a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    @Override // hd07qwtb.W7Cnq5
    public Set eszJ2B0a() {
        return osx7Pl0E;
    }

    @Override // hd07qwtb.XbU7b
    public byte[] getExtras() {
        return aXYSYCVY();
    }

    @Override // hd07qwtb.XbU7b
    public String getName() {
        return "cct";
    }

    public String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
