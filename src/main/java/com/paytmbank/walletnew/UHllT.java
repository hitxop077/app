package com.paytmbank.walletnew;

import android.app.Activity;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface UHllT {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(UHllT uHllT, String str, String str2, ArrayList arrayList, Map map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGAEventWithLabel");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                arrayList = new ArrayList();
            }
            if ((i10 & 8) != 0) {
                map = null;
            }
            uHllT.eS7gMnr(str, str2, arrayList, map);
        }
    }

    Activity a();

    void a(String str);

    void a(boolean z10);

    void aJzbOa5L(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg);

    InternationalUserConfig b();

    void b(String str);

    void b(boolean z10);

    void c(String str);

    void c(boolean z10);

    boolean c();

    void d(String str);

    boolean d();

    List e();

    void e(String str);

    boolean eLbhX59K();

    void eS7gMnr(String str, String str2, ArrayList arrayList, Map map);

    void f(String str);

    boolean f();

    String g();

    String getAmount();

    boolean h();

    void h8vFiYqL(boolean z10);

    void handlePromoClick(String str);

    boolean i();

    J7jXoCx j();

    boolean k();

    void ksKCnVS(List list, AMSubWallet aMSubWallet);

    boolean l();

    boolean m();

    boolean n();

    void n40GqHTQ(AmCta amCta);

    void nCkWf(Activity activity);

    boolean o();

    void p();

    void pIeOLUO0(boolean z10);

    void pXVfQS(boolean z10);

    void q();

    void qCP0O(boolean z10);

    String s();

    String t();

    String u();

    List v();

    InactiveType w();

    void xINpNt2d(String str, String str2, ArrayList arrayList);

    XnqFbJkM yTRok27e(String str, List list);

    void ytgMq(String str, String str2, String str3, String str4);
}
