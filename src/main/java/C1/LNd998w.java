package C1;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final WebView aXYSYCVY;
    public final String dUI84;
    public final List eLbhX59K;
    public final Bv3FS eszJ2B0a;
    public final String ivfTYNl;
    public final N1vNRFSd oZ7qYn;
    public final String osx7Pl0E;
    public final Map zDWsfFRp;

    public LNd998w(Bv3FS bv3FS, WebView webView, String str, List list, String str2, String str3, N1vNRFSd n1vNRFSd) {
        ArrayList arrayList = new ArrayList();
        this.eLbhX59K = arrayList;
        this.zDWsfFRp = new HashMap();
        this.eszJ2B0a = bv3FS;
        this.aXYSYCVY = webView;
        this.ivfTYNl = str;
        this.oZ7qYn = n1vNRFSd;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                VVpVRy vVpVRy = (VVpVRy) it2.next();
                this.zDWsfFRp.put(UUID.randomUUID().toString(), vVpVRy);
            }
        }
        this.dUI84 = str2;
        this.osx7Pl0E = str3;
    }

    public static LNd998w aXYSYCVY(Bv3FS bv3FS, String str, List list, String str2, String str3) {
        H1.W7Cnq5.zDWsfFRp(bv3FS, "Partner is null");
        H1.W7Cnq5.zDWsfFRp(str, "OM SDK JS script content is null");
        H1.W7Cnq5.zDWsfFRp(list, "VerificationScriptResources is null");
        if (str3 != null) {
            H1.W7Cnq5.ivfTYNl(str3, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new LNd998w(bv3FS, null, str, list, str2, str3, N1vNRFSd.NATIVE);
    }

    public static LNd998w eszJ2B0a(Bv3FS bv3FS, WebView webView, String str, String str2) {
        H1.W7Cnq5.zDWsfFRp(bv3FS, "Partner is null");
        H1.W7Cnq5.zDWsfFRp(webView, "WebView is null");
        if (str2 != null) {
            H1.W7Cnq5.ivfTYNl(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new LNd998w(bv3FS, webView, null, null, str, str2, N1vNRFSd.HTML);
    }

    public String dUI84() {
        return this.ivfTYNl;
    }

    public N1vNRFSd eLbhX59K() {
        return this.oZ7qYn;
    }

    public String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public Bv3FS oZ7qYn() {
        return this.eszJ2B0a;
    }

    public Map osx7Pl0E() {
        return Collections.unmodifiableMap(this.zDWsfFRp);
    }

    public List rjljd6i() {
        return Collections.unmodifiableList(this.eLbhX59K);
    }

    public String zDWsfFRp() {
        return this.dUI84;
    }

    public WebView zPJpxWz() {
        return this.aXYSYCVY;
    }
}
