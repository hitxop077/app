package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.ContactItemModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class O5Z56VT6 implements androidx.loader.app.MY3jR.InterfaceC0617MY3jR {
    public static boolean zYD7SXW6;
    public static final O5Z56VT6 njNibPNp = new O5Z56VT6();
    public static androidx.lifecycle.AfGFIA vo5p9AUA = new androidx.lifecycle.AfGFIA();
    public static HashMap gmzPK = new HashMap();

    public static final void ivfTYNl(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        synchronized (Boolean.valueOf(zYD7SXW6)) {
            if (!zYD7SXW6) {
                zYD7SXW6 = true;
                try {
                    ArrayList arrayListAXYSYCVY = njNibPNp.aXYSYCVY(cursor, true);
                    if (!arrayListAXYSYCVY.isEmpty()) {
                        vo5p9AUA.postValue(arrayListAXYSYCVY);
                    }
                } catch (Throwable unused) {
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final ArrayList aXYSYCVY(Cursor cursor, boolean z10) {
        ArrayList arrayList = new ArrayList();
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            String string = cursor.getString(cursor.getColumnIndex("display_name"));
            String string2 = cursor.getString(cursor.getColumnIndex("data1"));
            String string3 = cursor.getString(cursor.getColumnIndex("photo_uri"));
            Intrinsics.checkNotNull(string2);
            String strOsx7Pl0E = JQAVH.osx7Pl0E(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null), " ", "", false, 4, (Object) null), "(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null));
            if (strOsx7Pl0E.length() > 10) {
                strOsx7Pl0E = JQAVH.eszJ2B0a(strOsx7Pl0E);
            }
            if (p497q7.Lx1jI.nuVNgEgU(strOsx7Pl0E) && !TextUtils.isEmpty(string)) {
                ContactItemModel contactItemModel = new ContactItemModel(string, strOsx7Pl0E, string3, false);
                if (!arrayList.contains(contactItemModel)) {
                    if (!z10 || gmzPK.containsKey(strOsx7Pl0E)) {
                        arrayList.add(contactItemModel);
                    } else {
                        gmzPK.put(strOsx7Pl0E, contactItemModel);
                        arrayList.add(contactItemModel);
                    }
                }
            }
            cursor.moveToNext();
        }
        cursor.close();
        try {
            Collections.sort(arrayList, new RNKsLmd());
            return arrayList;
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog("Failed to sort phone contact names");
            cJRRechargeUtilities.debugLogExceptions(e10);
            return arrayList;
        }
    }

    public final ContactItemModel eLbhX59K(String rechargeNumber) {
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        if (gmzPK.containsKey(rechargeNumber)) {
            return (ContactItemModel) gmzPK.get(rechargeNumber);
        }
        return null;
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public pefphh2.RFQ3AA8 oG3PNj(int i10, Bundle bundle) {
        Context applicationContext = CJRRechargeUtilities.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return new pefphh2.AAnYcst(applicationContext, ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1", "photo_uri"}, null, null, "display_name");
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public void pYrsb(pefphh2.RFQ3AA8 loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public void ax4dV(pefphh2.RFQ3AA8 loader, final Cursor cursor) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.recharge.common.utils.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                O5Z56VT6.ivfTYNl(cursor);
            }
        });
    }
}
