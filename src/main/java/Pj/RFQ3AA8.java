package Pj;

import android.content.Context;
import com.google.gson.GsonBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static Stack aXYSYCVY = new Stack();
    public static Stack eLbhX59K = new Stack();
    public static final int zDWsfFRp = 8;

    public final ArrayList aXYSYCVY(Stack stack) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = stack.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            Object obj = aAnYcst.getEventsMap().get("screenName");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            long traceTime = aAnYcst.getTraceTime();
            Object obj2 = aAnYcst.getEventsMap().get("actionEvent");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(new LayerItem((String) obj, traceTime, (String) obj2));
        }
        return arrayList;
    }

    public final void dUI84() {
        aXYSYCVY.clear();
        eLbhX59K.clear();
    }

    public final void eLbhX59K(Context context, String payMode, int i10, String category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            if (aXYSYCVY.isEmpty()) {
                return;
            }
            new GsonBuilder().setPrettyPrinting().create().toJson(aXYSYCVY);
            N1vNRFSd n1vNRFSd = (N1vNRFSd) aXYSYCVY.elementAt(0);
            Stack stack = aXYSYCVY;
            N1vNRFSd n1vNRFSd2 = (N1vNRFSd) stack.elementAt(stack.size() - 1);
            long currentTraceStartResumeTime = n1vNRFSd.getCurrentTraceStartResumeTime();
            if (currentTraceStartResumeTime == 0) {
                return;
            }
            long traceEndTime = n1vNRFSd2.getTraceEndTime();
            HawkeyeEventMetaData hawkeyeEventMetaData = new HawkeyeEventMetaData(payMode, category, currentTraceStartResumeTime, traceEndTime, traceEndTime - currentTraceStartResumeTime, i10, eszJ2B0a(aXYSYCVY));
            new GsonBuilder().setPrettyPrinting().create().toJson(hawkeyeEventMetaData);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().oZ7qYn(context, hawkeyeEventMetaData);
            dUI84();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final ArrayList eszJ2B0a(Stack stack) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = stack.iterator();
        while (it2.hasNext()) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) it2.next();
            Object obj = n1vNRFSd.getEventsMap().get("screenName");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            long traceTime = n1vNRFSd.getTraceTime();
            Object obj2 = n1vNRFSd.getEventsMap().get("actionEvent");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(new LayerItem((String) obj, traceTime, (String) obj2));
        }
        return arrayList;
    }

    public final void ivfTYNl(N1vNRFSd upiHawKeyeTrace) {
        Intrinsics.checkNotNullParameter(upiHawKeyeTrace, "upiHawKeyeTrace");
        try {
            if (!(upiHawKeyeTrace.getEventsMap().get("screenName") instanceof String)) {
                throw new NoSuchFieldException("screenName is null");
            }
            if (!(upiHawKeyeTrace.getEventsMap().get("actionEvent") instanceof String)) {
                throw new NoSuchFieldException("actionEvent is null");
            }
            if (!(upiHawKeyeTrace.getEventsMap().get("category") instanceof String)) {
                throw new NoSuchFieldException("category is null");
            }
            if (!aXYSYCVY.isEmpty() && aXYSYCVY.contains(upiHawKeyeTrace)) {
                aXYSYCVY.remove(upiHawKeyeTrace);
            }
            aXYSYCVY.push(upiHawKeyeTrace);
            if (FtRxP0tp.dUI84()) {
                new GsonBuilder().setPrettyPrinting().create().toJson(aXYSYCVY);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void osx7Pl0E(AAnYcst instrumentationTrace) {
        Intrinsics.checkNotNullParameter(instrumentationTrace, "instrumentationTrace");
        try {
            if ((instrumentationTrace.getEventsMap().get("screenName") instanceof String) && (instrumentationTrace.getEventsMap().get("actionEvent") instanceof String) && (instrumentationTrace.getEventsMap().get("category") instanceof String)) {
                if (!eLbhX59K.isEmpty() && eLbhX59K.contains(instrumentationTrace)) {
                    eLbhX59K.remove(instrumentationTrace);
                }
                eLbhX59K.push(instrumentationTrace);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void zDWsfFRp(Context context, String payMode, int i10, String category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            if (eLbhX59K.isEmpty()) {
                return;
            }
            new GsonBuilder().setPrettyPrinting().create().toJson(eLbhX59K);
            AAnYcst aAnYcst = (AAnYcst) eLbhX59K.elementAt(0);
            Stack stack = eLbhX59K;
            AAnYcst aAnYcst2 = (AAnYcst) stack.elementAt(stack.size() - 1);
            long traceStartTime = aAnYcst.getTraceStartTime();
            if (traceStartTime == 0) {
                return;
            }
            long traceEndTime = aAnYcst2.getTraceEndTime();
            HawkeyeEventMetaData hawkeyeEventMetaData = new HawkeyeEventMetaData(payMode, category, traceStartTime, traceEndTime, traceEndTime - traceStartTime, i10, aXYSYCVY(eLbhX59K));
            new GsonBuilder().setPrettyPrinting().create().toJson(hawkeyeEventMetaData);
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().oZ7qYn(context, hawkeyeEventMetaData);
            dUI84();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }
}
