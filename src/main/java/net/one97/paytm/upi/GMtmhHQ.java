package net.one97.paytm.upi;

import Pj.HawkeyeEventMetaData;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p688wj.UPIHawkEyeDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface GMtmhHQ {
    void aNB31q(Context context, Bundle bundle);

    void aXYSYCVY(Context context, Intent intent);

    boolean bsO5Vo(String str, boolean z10);

    void bzHsCEa(Context context, String str, dp.MY3jR.RFQ3AA8 rfq3aa8, dp.MY3jR.LNd998w lNd998w);

    int c1pvtY(String str, int i10);

    void ceTXybVl(Context context, ScanPaymentModelClass scanPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker);

    void checkDeepLinking(Context context, String str);

    Fragment d3penA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str);

    void dUI84(Activity activity, int i10);

    void dhljW(int i10, Context context, boolean z10);

    void dropBreadCrumb(String str, String str2);

    Zj.MY3jR.AAnYcst eImdmIyv();

    String eLbhX59K(String str, String str2);

    Boolean eTQUrp(String str, String str2, String str3);

    void egsKh(Activity activity, String str);

    boolean eszJ2B0a();

    void f4bPf(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    void fIz14cTt(View view, RecyclerView recyclerView, String str, FragmentActivity fragmentActivity, String str2);

    void fk0tr(Context context, Bundle bundle);

    void gA0EO();

    Ao.W7Cnq5 gOqrBax(Context context, Intent intent, Uri uri, boolean z10);

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    String getLocalizedString(String str);

    Fragment htsFy(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str);

    Boolean isStaging();

    ContextWrapper ivfTYNl(Context context);

    boolean jAM6dcNA(Activity activity);

    void jNLC3lHE(Context context, CollectPaymentModelClass collectPaymentModelClass);

    void jdF33N(PaytmActivity paytmActivity, Zj.RFQ3AA8 rfq3aa8, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6);

    void kOOHmYh(Context context);

    void m7KrVcu(Context context, Bundle bundle, MPCChatSourceTracker mPCChatSourceTracker);

    void mTWLV(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel);

    void myMyVU(Context context, String str, String str2);

    void n84TFkA9(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd);

    void nyeBEo(Context context, UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, String str);

    void oZ7qYn(Context context, HawkeyeEventMetaData hawkeyeEventMetaData);

    Long oqgjooY();

    void osx7Pl0E(ChatEventModel chatEventModel);

    long oyaOvpOs();

    Fragment pXVfQS();

    Map q1ORKN(List list, String str, String str2);

    String qLLw0g(String str, String str2);

    void rJCQt16(String str, String str2, Throwable th2);

    void rjljd6i(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd);

    void rrOpSI(Context context, DeepLinkData deepLinkData);

    void rtsRj(Context context, String str, String str2, String str3, String str4);

    void sMxPLer(Context context, String str, String str2, String str3);

    void sVizei(Context context);

    void sgXstV(Context context, IntentPaymentModelClass intentPaymentModelClass, MPCChatSourceTracker mPCChatSourceTracker);

    void uTIfLNK0(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel);

    void uYRSwDm(FragmentActivity fragmentActivity, String str, String str2, String str3, byte[] bArr, boolean z10, Xj.LNd998w lNd998w);

    void wZvYQ(Activity activity, Object obj, net.one97.paytm.upi.transaction.common.models.N1vNRFSd n1vNRFSd);

    List wtGiK9b(Context context);

    void ydGaB1bU(Activity activity, int i10, int i11, IJRPaytmDataModel iJRPaytmDataModel, boolean z10, p664vo.AAnYcst aAnYcst, HashMap map, MPCChatSourceTracker mPCChatSourceTracker, QLaNltKD qLaNltKD);

    boolean yiLiUsMh(String str);

    void yxejkub(String str, ArrayList arrayList);

    void z3luKc(Activity activity);

    String zDWsfFRp(Context context, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, QLaNltKD qLaNltKD);

    void zPJpxWz(Map map);
}
