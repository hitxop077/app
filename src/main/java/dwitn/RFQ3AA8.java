package dwitn;

import com.facebook.GraphRequest;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import dwu4u.RkdvoZ;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.IMpOqqn;
import ui8rywy.O5Z56VT6;
import y4gxcc7c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements Thread.UncaughtExceptionHandler {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final String eLbhX59K = RFQ3AA8.class.getCanonicalName();
    public static RFQ3AA8 zDWsfFRp;
    public final Thread.UncaughtExceptionHandler eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final int ivfTYNl(y4gxcc7c.RFQ3AA8 rfq3aa8, y4gxcc7c.RFQ3AA8 o10) {
            Intrinsics.checkNotNullExpressionValue(o10, "o2");
            return rfq3aa8.aXYSYCVY(o10);
        }

        public final synchronized void eLbhX59K() {
            try {
                if (O5Z56VT6.mTWLV()) {
                    zDWsfFRp();
                }
                if (RFQ3AA8.zDWsfFRp != null) {
                    String unused = RFQ3AA8.eLbhX59K;
                } else {
                    RFQ3AA8.zDWsfFRp = new RFQ3AA8(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(RFQ3AA8.zDWsfFRp);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void zDWsfFRp() {
            if (RkdvoZ.yiLiUsMh()) {
                return;
            }
            File[] fileArrMTWLV = Lx1jI.mTWLV();
            ArrayList arrayList = new ArrayList(fileArrMTWLV.length);
            for (File file : fileArrMTWLV) {
                arrayList.add(y4gxcc7c.RFQ3AA8.MY3jR.zDWsfFRp(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((y4gxcc7c.RFQ3AA8) obj).osx7Pl0E()) {
                    arrayList2.add(obj);
                }
            }
            final List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: dwitn.MY3jR
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return RFQ3AA8.MY3jR.ivfTYNl((y4gxcc7c.RFQ3AA8) obj2, (y4gxcc7c.RFQ3AA8) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it2 = RangesKt.until(0, Math.min(listSortedWith.size(), 5)).iterator();
            while (it2.hasNext()) {
                jSONArray.put(listSortedWith.get(((IntIterator) it2).nextInt()));
            }
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Lx1jI.rtsRj("crash_reports", jSONArray, new GraphRequest.AAnYcst() { // from class: dwitn.AAnYcst
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    RFQ3AA8.MY3jR.osx7Pl0E(listSortedWith, iMpOqqn);
                }
            });
        }

        public MY3jR() {
        }

        public static final void osx7Pl0E(List list, IMpOqqn response) {
            Intrinsics.checkNotNullParameter(list, tqdchUKWAvwgVj.CMewEK);
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (response.aXYSYCVY() == null) {
                    JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
                    if (Intrinsics.areEqual(jSONObjectZDWsfFRp == null ? null : Boolean.valueOf(jSONObjectZDWsfFRp.getBoolean("success")), Boolean.TRUE)) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((y4gxcc7c.RFQ3AA8) it2.next()).eszJ2B0a();
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    public /* synthetic */ RFQ3AA8(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, DefaultConstructorMarker defaultConstructorMarker) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t10, Throwable e10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (Lx1jI.zPJpxWz(e10)) {
            y4gxcc7c.AAnYcst.eLbhX59K(e10);
            y4gxcc7c.RFQ3AA8.MY3jR mY3jR = y4gxcc7c.RFQ3AA8.MY3jR.eszJ2B0a;
            y4gxcc7c.RFQ3AA8.MY3jR.aXYSYCVY(e10, y4gxcc7c.RFQ3AA8.EnumC2354RFQ3AA8.CrashReport).dUI84();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.eszJ2B0a;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(t10, e10);
    }

    public RFQ3AA8(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.eszJ2B0a = uncaughtExceptionHandler;
    }
}
