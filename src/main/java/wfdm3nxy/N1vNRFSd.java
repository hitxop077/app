package wfdm3nxy;

import com.facebook.GraphRequest;
import dwu4u.RkdvoZ;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.IMpOqqn;
import ui8rywy.O5Z56VT6;
import y4gxcc7c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public static final void dUI84(String str) {
        try {
            new MY3jR(str).ivfTYNl();
        } catch (Exception unused) {
        }
    }

    public static final File[] ivfTYNl() {
        File fileOsx7Pl0E = Lx1jI.osx7Pl0E();
        if (fileOsx7Pl0E == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileOsx7Pl0E.listFiles(new FilenameFilter() { // from class: wfdm3nxy.LNd998w
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return N1vNRFSd.osx7Pl0E(file, str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
        return fileArrListFiles;
    }

    public static final void oZ7qYn() {
        if (RkdvoZ.yiLiUsMh()) {
            return;
        }
        File[] fileArrIvfTYNl = ivfTYNl();
        final ArrayList arrayList = new ArrayList();
        int length = fileArrIvfTYNl.length;
        int i10 = 0;
        while (i10 < length) {
            File file = fileArrIvfTYNl[i10];
            i10++;
            MY3jR mY3jR = new MY3jR(file);
            if (mY3jR.zDWsfFRp()) {
                arrayList.add(mY3jR);
            }
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: wfdm3nxy.AAnYcst
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return N1vNRFSd.rjljd6i((MY3jR) obj, (MY3jR) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < arrayList.size() && i11 < 1000; i11++) {
            jSONArray.put(arrayList.get(i11));
        }
        Lx1jI lx1jI = Lx1jI.eszJ2B0a;
        Lx1jI.rtsRj("error_reports", jSONArray, new GraphRequest.AAnYcst() { // from class: wfdm3nxy.RFQ3AA8
            @Override // com.facebook.GraphRequest.AAnYcst
            public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                N1vNRFSd.zPJpxWz(arrayList, iMpOqqn);
            }
        });
    }

    public static final boolean osx7Pl0E(File file, String name) {
        Intrinsics.checkNotNullExpressionValue(name, "name");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return new Regex(str).matches(name);
    }

    public static final int rjljd6i(MY3jR mY3jR, MY3jR o10) {
        Intrinsics.checkNotNullExpressionValue(o10, "o2");
        return mY3jR.aXYSYCVY(o10);
    }

    public static final void zDWsfFRp() {
        if (O5Z56VT6.mTWLV()) {
            oZ7qYn();
        }
    }

    public static final void zPJpxWz(ArrayList validReports, IMpOqqn response) {
        Intrinsics.checkNotNullParameter(validReports, "$validReports");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.aXYSYCVY() == null) {
                JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
                if (Intrinsics.areEqual(jSONObjectZDWsfFRp == null ? null : Boolean.valueOf(jSONObjectZDWsfFRp.getBoolean("success")), Boolean.TRUE)) {
                    Iterator it2 = validReports.iterator();
                    while (it2.hasNext()) {
                        ((MY3jR) it2.next()).eszJ2B0a();
                    }
                }
            }
        } catch (JSONException unused) {
        }
    }
}
