package net.one97.paytm;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface PEHS84h {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public static /* synthetic */ void aXYSYCVY(PEHS84h pEHS84h, Activity activity, int i10, String str, Boolean bool, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeAppLockVerifyActivity");
            }
            if ((i11 & 4) != 0) {
                str = "";
            }
            if ((i11 & 8) != 0) {
                bool = Boolean.FALSE;
            }
            pEHS84h.egsKh(activity, i10, str, bool);
        }

        public static /* synthetic */ void eszJ2B0a(PEHS84h pEHS84h, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initHomeRequiredLibrary");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            pEHS84h.eTQUrp(z10);
        }
    }

    int aNB31q(String str, int i10);

    void aXYSYCVY(String str);

    boolean bsO5Vo(Context context);

    int c1pvtY();

    void ceTXybVl();

    void d3penA(Activity activity, FragmentManager fragmentManager);

    void dUI84(Activity activity, String str, String str2, String str3);

    boolean eImdmIyv();

    boolean eLbhX59K(Context context);

    void eTQUrp(boolean z10);

    void egsKh(Activity activity, int i10, String str, Boolean bool);

    void eszJ2B0a(Context context);

    void f4bPf();

    boolean fIz14cTt(Context context);

    void fk0tr(String str);

    boolean gA0EO();

    void gOqrBax(Activity activity, String str);

    boolean hOK23P5(Activity activity, boolean z10);

    boolean isDebugOrQaBuild();

    String ivfTYNl(Context context, boolean z10);

    void jAM6dcNA();

    void jdF33N(int i10, Activity activity);

    String m7KrVcu();

    boolean mK94T();

    String mTWLV(Context context);

    boolean myMyVU(Context context);

    void n84TFkA9();

    void nyeBEo(Application application);

    String oZ7qYn(Context context);

    void osx7Pl0E(Activity activity, String str, Map map, boolean z10);

    void oyaOvpOs(WeakReference weakReference, int i10, String str, Intent intent);

    String q1ORKN(Context context);

    boolean qLLw0g();

    void rJCQt16();

    String rjljd6i(Context context);

    boolean rrOpSI();

    void rtsRj();

    String sMxPLer();

    boolean sVizei();

    void sgXstV(String str);

    List uTIfLNK0();

    boolean uYRSwDm();

    void wtGiK9b(Context context);

    String ydGaB1bU(Context context);

    void yiLiUsMh(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);

    void yxejkub(String str, String str2, String str3);

    void z3luKc();

    void zDWsfFRp(Context context);

    boolean zPJpxWz();
}
