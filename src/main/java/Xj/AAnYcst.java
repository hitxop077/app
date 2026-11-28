package Xj;

import Pj.HawkeyeEventMetaData;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import p688wj.UPIHawkEyeDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst {
    void aXYSYCVY(Context context, Intent intent);

    void ceTXybVl(Context context, ComponentName componentName, Integer num, Integer num2);

    void checkDeepLinking(Context context, String str);

    p053bk.MY3jR d3penA();

    void dUI84(Activity activity, int i10);

    void egsKh(Activity activity, String str);

    boolean eszJ2B0a();

    void f4bPf(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    default boolean fk0tr() {
        return false;
    }

    void gA0EO();

    boolean jAM6dcNA(Activity activity);

    void mTWLV(Context context, UPIHawkEyeDataModel vI3TfJlk);

    void n84TFkA9(Activity activity, String str, N1vNRFSd n1vNRFSd);

    void nyeBEo(Context context, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, String str);

    void oZ7qYn(Context context, HawkeyeEventMetaData hawkeyeEventMetaData);

    void osx7Pl0E(ChatEventModel chatEventModel);

    long oyaOvpOs();

    void rjljd6i(Activity activity, String str, N1vNRFSd n1vNRFSd);

    void rtsRj(Context context, String str, String str2, String str3, String str4);

    void sMxPLer(Context context, String str, String str2, String str3);

    void uTIfLNK0(Context context, UPIHawkEyeDataModel vI3TfJlk);

    void uYRSwDm(FragmentActivity fragmentActivity, String str, String str2, String str3, byte[] bArr, boolean z10, LNd998w lNd998w);

    List wtGiK9b(Context context);

    void yxejkub(String str, ArrayList arrayList);

    void z3luKc(Activity activity);

    String zDWsfFRp(Context context, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, QLaNltKD qLaNltKD);
}
