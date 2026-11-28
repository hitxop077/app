package p746yj;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Qq2TyU2J {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void akPTh9t(Context context, Map map);

        void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6);

        void sendNewCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7);

        void sendNewCustomGTMEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

        void sendOpenScreenGTMEventWithMultipleLabels(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

        void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);
    }

    public static final void aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        MY3jR mY3jRPCNha;
        UpiGTMLoader upiGTMLoaderPv6OM = UpiGTMLoader.pv6OM();
        if (upiGTMLoaderPv6OM == null || (mY3jRPCNha = upiGTMLoaderPv6OM.pCNha()) == null) {
            return;
        }
        mY3jRPCNha.sendNewCustomGTMEvents(context, str, str2, str3, str4, str5, str6, str7);
    }

    public static final void dUI84(String str, String str2, Context context) {
        UpiGTMLoader.pv6OM().pCNha().sendOpenScreenWithDeviceInfo(str, str2, context);
    }

    public static final void eszJ2B0a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        UpiGTMLoader.pv6OM().pCNha().sendCustomGTMEvents(context, str, str2, str3, str4, str5, str6);
    }

    public static final void ivfTYNl(Context context, String str, String str2, ArrayList labels, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        UpiGTMLoader.pv6OM().pCNha().sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, labels, str3, str4, str5);
    }

    public static final void zDWsfFRp(Context context, String str, String str2, String label, String label2, String label3, String label4, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        Intrinsics.checkNotNullParameter(label4, "label4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(label);
        arrayList.add(label2);
        arrayList.add(label3);
        arrayList.add(label4);
        UpiGTMLoader.pv6OM().pCNha().sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, str3, str4, str5);
    }

    public final void eLbhX59K(Context context, Map map) {
        UpiGTMLoader.pv6OM().pCNha().akPTh9t(context, map);
    }

    public final void osx7Pl0E(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5) {
        UpiGTMLoader.pv6OM().pCNha().sendOpenScreenGTMEventWithMultipleLabels(context, str, str2, arrayList, str3, str4, str5);
    }
}
