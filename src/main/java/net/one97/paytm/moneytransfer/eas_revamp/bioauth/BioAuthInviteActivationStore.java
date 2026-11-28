package net.one97.paytm.moneytransfer.eas_revamp.bioauth;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class BioAuthInviteActivationStore {
    public static final BioAuthInviteActivationStore eszJ2B0a = new BioAuthInviteActivationStore();
    public static final Gson aXYSYCVY = new Gson();
    public static final int eLbhX59K = 8;

    public final List aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(context).bsO5Vo("bio_auth_invite_activation_timestamps", null, true);
        if (strBsO5Vo == null) {
            return CollectionsKt.emptyList();
        }
        try {
            List list = (List) aXYSYCVY.fromJson(strBsO5Vo, new TypeToken<List<? extends Long>>() { // from class: net.one97.paytm.moneytransfer.eas_revamp.bioauth.BioAuthInviteActivationStore$getTimestamps$type$1
            }.getType());
            return list == null ? CollectionsKt.emptyList() : list;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final void eLbhX59K(Context context, List list) {
        QLaNltKD.eszJ2B0a.aXYSYCVY(context).wtGiK9b("bio_auth_invite_activation_timestamps", aXYSYCVY.toJson(list), true);
    }

    public final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listAXYSYCVY = aXYSYCVY(context);
        if (listAXYSYCVY.isEmpty()) {
            return null;
        }
        Gson gson = aXYSYCVY;
        List list = listAXYSYCVY;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Number) it2.next()).longValue()));
        }
        return gson.toJson(arrayList);
    }

    public final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iMam7B = UhFXwfhx.pOWyalWZ.q1ORKN().mam7B();
        List mutableList = CollectionsKt.toMutableList((Collection) aXYSYCVY(context));
        mutableList.add(Long.valueOf(System.currentTimeMillis() / 1000));
        while (mutableList.size() > iMam7B) {
            mutableList.remove(0);
        }
        eLbhX59K(context, mutableList);
    }
}
