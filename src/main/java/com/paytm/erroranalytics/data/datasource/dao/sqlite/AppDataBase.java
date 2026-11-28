package com.paytm.erroranalytics.data.datasource.dao.sqlite;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppDataBase extends Qq2TyU2J {
    public static AppDataBase eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Qq2TyU2J.AAnYcst {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // androidx.room.Qq2TyU2J.AAnYcst
        public void onOpen(AAnYcst aAnYcst) {
            super.onOpen(aAnYcst);
            try {
                p465p5.MY3jR.njNibPNp.eszJ2B0a(aAnYcst, "PRAGMA busy_timeout = " + this.eszJ2B0a);
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
    }

    public static synchronized AppDataBase jAM6dcNA(Context context, int i10) {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = (AppDataBase) H8UuVVi.eszJ2B0a(context.getApplicationContext(), AppDataBase.class, "paytm_error_analytics").eszJ2B0a(new MY3jR(i10)).zDWsfFRp();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    public abstract p009a5.MY3jR rJCQt16();
}
