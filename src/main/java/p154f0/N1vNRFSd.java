package p154f0;

import android.content.Context;
import com.google.firebase.perf.util.AAnYcst;
import com.google.firebase.perf.util.RFQ3AA8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p094d0.MY3jR;
import p307k0.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static boolean aXYSYCVY(HicDZW hicDZW, Context context) {
        List listEszJ2B0a = eszJ2B0a(hicDZW, context);
        if (listEszJ2B0a.isEmpty()) {
            MY3jR.ivfTYNl().eszJ2B0a("No validators found for PerfMetric.");
            return false;
        }
        Iterator it2 = listEszJ2B0a.iterator();
        while (it2.hasNext()) {
            if (!((N1vNRFSd) it2.next()).eLbhX59K()) {
                return false;
            }
        }
        return true;
    }

    public static List eszJ2B0a(HicDZW hicDZW, Context context) {
        ArrayList arrayList = new ArrayList();
        if (hicDZW.zPJpxWz()) {
            arrayList.add(new LNd998w(hicDZW.uTIfLNK0()));
        }
        if (hicDZW.rjljd6i()) {
            arrayList.add(new RFQ3AA8(hicDZW.zDWsfFRp(), context));
        }
        if (hicDZW.pXVfQS()) {
            arrayList.add(new MY3jR(hicDZW.dhljW()));
        }
        if (hicDZW.oZ7qYn()) {
            arrayList.add(new AAnYcst(hicDZW.osx7Pl0E()));
        }
        return arrayList;
    }

    public static String ivfTYNl(String str) {
        if (str == null) {
            return "Metric name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Metric name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (AAnYcst aAnYcst : AAnYcst.values()) {
            if (aAnYcst.toString().equals(str)) {
                return null;
            }
        }
        return "Metric name must not start with '_'";
    }

    public static String osx7Pl0E(String str) {
        if (str == null) {
            return "Trace name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (RFQ3AA8 rfq3aa8 : RFQ3AA8.values()) {
            if (rfq3aa8.toString().equals(str)) {
                return null;
            }
        }
        if (str.startsWith("_st_")) {
            return null;
        }
        return "Trace name must not start with '_'";
    }

    public static void zDWsfFRp(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Attribute key must not be null or empty");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("Attribute value must not be null or empty");
        }
        if (str.length() > 40) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute key length must not exceed %d characters", 40));
        }
        if (str2.length() > 100) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute value length must not exceed %d characters", 100));
        }
        if (!str.matches("^(?!(firebase_|google_|ga_))[A-Za-z][A-Za-z_0-9]*")) {
            throw new IllegalArgumentException("Attribute key must start with letter, must only contain alphanumeric characters and underscore and must not start with \"firebase_\", \"google_\" and \"ga_");
        }
    }

    public abstract boolean eLbhX59K();
}
