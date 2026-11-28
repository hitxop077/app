package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.WRf.SMGb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class QLaNltKD extends net.one97.paytm.phoenix.core.AAnYcst implements androidx.loader.app.MY3jR.InterfaceC0617MY3jR {
    public final String dNE3s;
    public String fdmP9GD;
    public Activity gmzPK;
    public Fi.RFQ3AA8 njNibPNp;
    public final int pz7TsV;
    public H5Event vo5p9AUA;
    public String vskcqLTQ;
    public Integer xINpNt2d;
    public Integer zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ Ref.BooleanRef eLbhX59K;
        public final /* synthetic */ FragmentActivity eszJ2B0a;
        public final /* synthetic */ H5Event ivfTYNl;
        public final /* synthetic */ Fi.RFQ3AA8 osx7Pl0E;
        public final /* synthetic */ QLaNltKD zDWsfFRp;

        public MY3jR(FragmentActivity fragmentActivity, String[] strArr, Ref.BooleanRef booleanRef, QLaNltKD qLaNltKD, H5Event h5Event, Fi.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = fragmentActivity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = booleanRef;
            this.zDWsfFRp = qLaNltKD;
            this.ivfTYNl = h5Event;
            this.osx7Pl0E = rfq3aa8;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ALL_MANDATORY)) == 1) {
                this.eLbhX59K.element = true;
                this.zDWsfFRp.sMxPLer(this.eszJ2B0a);
            } else {
                this.eLbhX59K.element = false;
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.ivfTYNl, 2, "Permission not granted", this.osx7Pl0E, null, null, 48, null);
            }
        }
    }

    public QLaNltKD() {
        super("paytmFetchAllContacts");
        this.dNE3s = "mandatory_permission";
    }

    public static final Unit c1pvtY(ComponentActivity componentActivity, QLaNltKD qLaNltKD) {
        if (androidx.loader.app.MY3jR.aXYSYCVY(componentActivity).eLbhX59K(qLaNltKD.pz7TsV) == null) {
            androidx.loader.app.MY3jR.aXYSYCVY(componentActivity).zDWsfFRp(qLaNltKD.pz7TsV, null, qLaNltKD);
        } else {
            androidx.loader.app.MY3jR.aXYSYCVY(componentActivity).osx7Pl0E(qLaNltKD.pz7TsV, null, qLaNltKD);
        }
        return Unit.INSTANCE;
    }

    public static final void eTQUrp(Cursor cursor, final QLaNltKD qLaNltKD) {
        if (cursor == null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    QLaNltKD.nyeBEo(this.njNibPNp);
                }
            });
            return;
        }
        try {
            if (qLaNltKD.vo5p9AUA == null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.QChIE25g
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        QLaNltKD.jdF33N(this.njNibPNp);
                    }
                });
            } else {
                final Collection collectionBsO5Vo = qLaNltKD.bsO5Vo(cursor);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.UjGBKKw
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        QLaNltKD.wtGiK9b(this.njNibPNp, collectionBsO5Vo);
                    }
                });
            }
        } catch (Exception e10) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.UvR31Td
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    QLaNltKD.fk0tr(e10, qLaNltKD);
                }
            });
        }
    }

    public static final void fk0tr(Exception exc, QLaNltKD qLaNltKD) throws JSONException {
        exc.getMessage();
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, qLaNltKD.vo5p9AUA, 2, "Exception in parsing " + exc.getMessage(), qLaNltKD.njNibPNp, null, null, 48, null);
    }

    public static final void jdF33N(QLaNltKD qLaNltKD) throws JSONException {
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, qLaNltKD.vo5p9AUA, 2, "Event not available, try again", qLaNltKD.njNibPNp, null, null, 48, null);
    }

    public static final void nyeBEo(QLaNltKD qLaNltKD) throws JSONException {
        PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, qLaNltKD.vo5p9AUA, 2, "Connect with system not successful, try again", qLaNltKD.njNibPNp, null, null, 48, null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static final void wtGiK9b(QLaNltKD qLaNltKD, Collection collection) throws JSONException {
        QLaNltKD qLaNltKD2;
        Exception exc;
        String string;
        try {
            HashMap map = new HashMap(3);
            Integer num = qLaNltKD.zYD7SXW6;
            if (num != null) {
                try {
                    string = num.toString();
                    if (string == null) {
                        string = "0";
                    }
                } catch (Exception e10) {
                    exc = e10;
                    qLaNltKD2 = qLaNltKD;
                    exc.getMessage();
                    QLaNltKD qLaNltKD3 = qLaNltKD2;
                    PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, qLaNltKD3.vo5p9AUA, 2, "Exception in parsing " + exc.getMessage(), qLaNltKD3.njNibPNp, null, null, 48, null);
                }
            } else {
                string = "0";
            }
            map.put(Ac.RFQ3AA8.GTM_KEY_PAGE, string);
            map.put("totalContacts", Integer.valueOf(collection.size()));
            map.put("contacts", collection);
            H5Event h5Event = qLaNltKD.vo5p9AUA;
            Intrinsics.checkNotNull(h5Event);
            qLaNltKD2 = qLaNltKD;
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(qLaNltKD2, h5Event, map, false, 4, null);
            } catch (Exception e11) {
                e = e11;
                exc = e;
                exc.getMessage();
                QLaNltKD qLaNltKD4 = qLaNltKD2;
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, qLaNltKD4.vo5p9AUA, 2, "Exception in parsing " + exc.getMessage(), qLaNltKD4.njNibPNp, null, null, 48, null);
            }
        } catch (Exception e12) {
            e = e12;
            qLaNltKD2 = qLaNltKD;
        }
    }

    public final boolean eImdmIyv(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.dNE3s, false);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            this.njNibPNp = bridgeContext;
            this.vo5p9AUA = event;
            JSONObject params = event.getParams();
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2 = null;
            if (params != null && params.has(Ac.RFQ3AA8.GTM_KEY_PAGE)) {
                JSONObject params2 = event.getParams();
                this.zYD7SXW6 = params2 != null ? Integer.valueOf(params2.getInt(Ac.RFQ3AA8.GTM_KEY_PAGE)) : null;
            }
            JSONObject params3 = event.getParams();
            if (params3 != null && params3.has("count")) {
                JSONObject params4 = event.getParams();
                this.xINpNt2d = params4 != null ? Integer.valueOf(params4.getInt("count")) : null;
            }
            JSONObject params5 = event.getParams();
            if (params5 != null && params5.has("name")) {
                JSONObject params6 = event.getParams();
                this.fdmP9GD = params6 != null ? params6.getString("name") : null;
            }
            JSONObject params7 = event.getParams();
            if (params7 != null && params7.has("number")) {
                JSONObject params8 = event.getParams();
                this.vskcqLTQ = params8 != null ? params8.getString("number") : null;
            }
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, event, 2, "Activity is NULL", bridgeContext, null, null, 48, null);
            } else {
                if (!Intrinsics.areEqual(event.getBridgeName(), "paytmFetchAllContacts")) {
                    event.getBridgeName();
                    PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
                    String bridgeName = event.getBridgeName();
                    PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion, event, 2, "Event not handled " + (bridgeName != null ? bridgeName : ""), bridgeContext, null, null, 48, null);
                    return true;
                }
                this.gmzPK = containerActivity;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (p497q7.VX4rr.dUI84() && fc6oya3h.RFQ3AA8.eszJ2B0a(containerActivity, "android.permission.READ_CONTACTS") != 0) {
                    booleanRef.element = false;
                }
                if (booleanRef.element) {
                    sMxPLer(containerActivity);
                } else {
                    String[] strArr = {"android.permission.READ_CONTACTS"};
                    PhoenixPermissionProviderImpl phoenixPermissionProviderImpl = new PhoenixPermissionProviderImpl();
                    MY3jR mY3jR = new MY3jR(containerActivity, strArr, booleanRef, this, event, bridgeContext);
                    boolean zEImdmIyv = eImdmIyv(event);
                    PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                    Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                    if (archServiceProviderImpl2 != null && (mY3jRDUI84 = archServiceProviderImpl2.dUI84()) != null) {
                        mY3jRQ1ORKN2 = mY3jRDUI84.q1ORKN();
                    }
                    phoenixPermissionProviderImpl.requestPermission(containerActivity, strArr, zEImdmIyv, phoenixCommonUtils.gOqrBax(event, mY3jRQ1ORKN2), "Bridge Analytics", mY3jR);
                }
            }
        } else {
            event.getBridgeName();
            PaytmPhoenixCommonUtil.Companion companion2 = PaytmPhoenixCommonUtil.eszJ2B0a;
            H5Event h5Event = this.vo5p9AUA;
            String bridgeName2 = event.getBridgeName();
            PaytmPhoenixCommonUtil.Companion.eImdmIyv(companion2, h5Event, 2, "Invalid Event " + (bridgeName2 != null ? bridgeName2 : ""), bridgeContext, null, null, 48, null);
        }
        return true;
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public void ax4dV(pefphh2.RFQ3AA8 loader, final Cursor cursor) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.phoenix.plugin.RNKsLmd
            @Override // java.lang.Runnable
            public final void run() {
                QLaNltKD.eTQUrp(cursor, this);
            }
        });
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public pefphh2.RFQ3AA8 oG3PNj(int i10, Bundle bundle) {
        Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
        String[] strArr = {"_id", "display_name", "data1", "photo_uri"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("data1 IS NOT NULL AND data1 != \"\"");
        String str = this.fdmP9GD;
        if (str != null && !StringsKt.isBlank(str)) {
            sb2.append(" AND display_name LIKE '%" + this.fdmP9GD + "%' COLLATE NOCASE");
        }
        String str2 = this.vskcqLTQ;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            sb2.append(" AND data1 LIKE '%" + this.vskcqLTQ + "%' COLLATE NOCASE");
        }
        Integer num = this.zYD7SXW6;
        Integer num2 = this.xINpNt2d;
        String str3 = "display_name ASC";
        if (num != null && num.intValue() >= 0 && num2 != null && num2.intValue() >= 0) {
            str3 = "display_name ASC LIMIT " + (num.intValue() * num2.intValue()) + "," + num2;
        }
        String str4 = str3;
        Activity activity = this.gmzPK;
        Intrinsics.checkNotNull(activity);
        return new pefphh2.AAnYcst(activity, uri, strArr, sb2.toString(), null, str4);
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public void pYrsb(pefphh2.RFQ3AA8 loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
    }

    public final void sMxPLer(final ComponentActivity componentActivity) {
        net.one97.paytm.phoenix.MY3jR.eszJ2B0a.zDWsfFRp(new Function0() { // from class: net.one97.paytm.phoenix.plugin.O0DWnU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QLaNltKD.c1pvtY(componentActivity, this);
            }
        });
    }

    public final Collection bsO5Vo(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            String string = cursor.getString(cursor.getColumnIndex(SMGb.MsXgmkywrqT));
            String string2 = cursor.getString(cursor.getColumnIndex(aOrlEQzSQza.ZEwKnU));
            String string3 = cursor.getString(cursor.getColumnIndex("data1"));
            String string4 = cursor.getString(cursor.getColumnIndex("photo_uri"));
            if (!TextUtils.isEmpty(string3)) {
                if (TextUtils.isEmpty(string2)) {
                    string2 = string3;
                }
                HashMap map = new HashMap(4);
                map.put("id", string);
                map.put("name", string2);
                map.put("phoneNumber", string3);
                map.put("photoUri", string4);
                arrayList.add(map);
            }
            cursor.moveToNext();
        }
        cursor.close();
        return arrayList;
    }
}
