package com.paytmbank.erroranalytics.data.datasource.dao.sqlite;

import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import p254i8.ZnYtB8l;
import p284j8.MY3jR;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PBHawkEyeAppDataBase extends Qq2TyU2J {
    public static final Integer aXYSYCVY = Integer.valueOf(Lx1jI.iqeJCB());
    public static PBHawkEyeAppDataBase eszJ2B0a;

    public static synchronized PBHawkEyeAppDataBase rJCQt16(Context context) {
        try {
            if (eszJ2B0a == null) {
                eszJ2B0a = (PBHawkEyeAppDataBase) H8UuVVi.eszJ2B0a(context.getApplicationContext(), PBHawkEyeAppDataBase.class, "paytmbank_error_analytics").eszJ2B0a(new MY3jR()).zDWsfFRp();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }

    public abstract ZnYtB8l jAM6dcNA();
}
