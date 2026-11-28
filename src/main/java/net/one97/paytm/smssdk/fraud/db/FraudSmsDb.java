package net.one97.paytm.smssdk.fraud.db;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import p497q7.Lx1jI;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FraudSmsDb extends Qq2TyU2J {
    public static volatile FraudSmsDb eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Qq2TyU2J.AAnYcst {
        @Override // androidx.room.Qq2TyU2J.AAnYcst
        public void onOpen(AAnYcst aAnYcst) {
            try {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA busy_timeout = " + Lx1jI.iqeJCB());
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public static FraudSmsDb jAM6dcNA(Context context) {
        if (eszJ2B0a == null) {
            synchronized (FraudSmsDb.class) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = (FraudSmsDb) H8UuVVi.eszJ2B0a(context.getApplicationContext(), FraudSmsDb.class, "FraudSmsDb").eszJ2B0a(new MY3jR()).zDWsfFRp();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public abstract p423nn.AAnYcst rJCQt16();
}
