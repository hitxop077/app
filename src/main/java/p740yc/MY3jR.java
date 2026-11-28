package p740yc;

import C6.AAnYcst;
import Nd.N1vNRFSd;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.homepage.fragment.RNKsLmd;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {
    boolean aXYSYCVY(Context context);

    Context attachBaseContext(Context context);

    boolean bsO5Vo();

    ITabFragment c1pvtY(N1vNRFSd n1vNRFSd, int i10);

    void checkDeepLinking(Context context, String str);

    AAnYcst dUI84(Context context);

    void eImdmIyv(IVerticalCallbackListener iVerticalCallbackListener);

    Boolean eLbhX59K(Context context);

    boolean eszJ2B0a();

    Context getApplicationContext();

    boolean getIsMinKyc(Context context);

    boolean isDarkThemeEnabled(Context context);

    void ivfTYNl(Context context, p421nl.MY3jR mY3jR);

    void jAM6dcNA();

    RNKsLmd mK94T(Context context);

    void mTWLV(Activity activity);

    Fragment n84TFkA9(Item item);

    String oZ7qYn(Context context, String str);

    void osx7Pl0E(boolean z10);

    void oyaOvpOs(Context context);

    void q1ORKN(FragmentActivity fragmentActivity);

    void qLLw0g();

    String rJCQt16(Context context, String str, String str2);

    void rjljd6i();

    RNKsLmd rtsRj();

    boolean sMxPLer(Context context, String str, boolean z10);

    void sendCustomEventWithMap(String str, HashMap map, Context context);

    void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    void uTIfLNK0(AppCompatActivity appCompatActivity);

    void uYRSwDm(FragmentActivity fragmentActivity, Item item);

    void yxejkub(FragmentActivity fragmentActivity);

    void zDWsfFRp(FragmentActivity fragmentActivity);

    void zPJpxWz();
}
