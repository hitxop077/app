package net.one97.paytm.dynamic.module.cashback;

import android.content.Context;
import java.lang.ref.WeakReference;
import net.one97.paytm.deeplink.RFQ3AA8;
import p411nc.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashbackDataProvider implements RFQ3AA8.MY3jR {
    private static CashbackDataProvider instance;
    private WeakReference<VI3TfJlk> cashbackListener;

    private CashbackDataProvider() {
        RFQ3AA8.oZ7qYn(this);
    }

    public static CashbackDataProvider getInstance() {
        if (instance == null) {
            instance = new CashbackDataProvider();
        }
        return instance;
    }

    public static void initCashbackModule(Context context) {
        CashbackJarvisHelper.init();
    }

    public void loadCashbackData() {
        WeakReference<VI3TfJlk> weakReference = this.cashbackListener;
        if (weakReference != null) {
            weakReference.get().loadData();
        }
    }

    public void registerCashbackListener(VI3TfJlk vI3TfJlk) {
        this.cashbackListener = new WeakReference<>(vI3TfJlk);
    }

    @Override // net.one97.paytm.deeplink.RFQ3AA8.MY3jR
    public void clearCashbackPreferences() {
    }
}
