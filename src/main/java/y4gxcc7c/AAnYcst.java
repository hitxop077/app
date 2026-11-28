package y4gxcc7c;

import com.facebook.GraphRequest;
import dwu4u.RkdvoZ;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.IMpOqqn;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final void aXYSYCVY() {
        aXYSYCVY = true;
        if (O5Z56VT6.mTWLV()) {
            eszJ2B0a.ivfTYNl();
        }
    }

    public static final void eLbhX59K(Throwable th2) {
        if (!aXYSYCVY || zDWsfFRp() || th2 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th2.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "it.className");
            dwu4u.LNd998w.AAnYcst aAnYcstZDWsfFRp = dwu4u.LNd998w.zDWsfFRp(className);
            if (aAnYcstZDWsfFRp != dwu4u.LNd998w.AAnYcst.Unknown) {
                dwu4u.LNd998w.eLbhX59K(aAnYcstZDWsfFRp);
                hashSet.add(aAnYcstZDWsfFRp.toString());
            }
        }
        if (!O5Z56VT6.mTWLV() || hashSet.isEmpty()) {
            return;
        }
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.MY3jR.eszJ2B0a;
        RFQ3AA8.MY3jR.eLbhX59K(new JSONArray((Collection) hashSet)).dUI84();
    }

    public static final void osx7Pl0E(RFQ3AA8 instrumentData, IMpOqqn response) {
        Intrinsics.checkNotNullParameter(instrumentData, "$instrumentData");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.aXYSYCVY() == null) {
                JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
                if (Intrinsics.areEqual(jSONObjectZDWsfFRp == null ? null : Boolean.valueOf(jSONObjectZDWsfFRp.getBoolean("success")), Boolean.TRUE)) {
                    instrumentData.eszJ2B0a();
                }
            }
        } catch (JSONException unused) {
        }
    }

    public static final boolean zDWsfFRp() {
        return false;
    }

    public final void ivfTYNl() {
        if (RkdvoZ.yiLiUsMh()) {
            return;
        }
        File[] fileArrUYRSwDm = Lx1jI.uYRSwDm();
        ArrayList arrayList = new ArrayList();
        int length = fileArrUYRSwDm.length;
        int i10 = 0;
        while (i10 < length) {
            File file = fileArrUYRSwDm[i10];
            i10++;
            final RFQ3AA8 rfq3aa8ZDWsfFRp = RFQ3AA8.MY3jR.zDWsfFRp(file);
            if (rfq3aa8ZDWsfFRp.osx7Pl0E()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", rfq3aa8ZDWsfFRp.toString());
                    GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{O5Z56VT6.uTIfLNK0()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                    arrayList.add(rfq3aa8.eTQUrp(null, str, jSONObject, new GraphRequest.AAnYcst() { // from class: y4gxcc7c.MY3jR
                        @Override // com.facebook.GraphRequest.AAnYcst
                        public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                            AAnYcst.osx7Pl0E(rfq3aa8ZDWsfFRp, iMpOqqn);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new ui8rywy.RkdvoZ(arrayList).q1ORKN();
    }
}
