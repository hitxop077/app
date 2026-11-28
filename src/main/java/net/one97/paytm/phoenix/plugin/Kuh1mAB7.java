package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Kuh1mAB7 extends net.one97.paytm.phoenix.core.AAnYcst {
    public String dNE3s;
    public String fdmP9GD;
    public int gmzPK;
    public final String i2VlO;
    public Fi.RFQ3AA8 njNibPNp;
    public String pz7TsV;
    public H5Event vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;
    public final String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ String[] aXYSYCVY;
        public final /* synthetic */ Kuh1mAB7 eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;

        public MY3jR(Activity activity, String[] strArr, Kuh1mAB7 kuh1mAB7) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = strArr;
            this.eLbhX59K = kuh1mAB7;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (Si.W7Cnq5.dUI84(this.eszJ2B0a, new Si.Bv3FS(this.aXYSYCVY, Si.XbU7b.ALL_MANDATORY)) == 1) {
                this.eLbhX59K.rtsRj(this.eszJ2B0a);
            } else {
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.eLbhX59K.vo5p9AUA, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), this.eLbhX59K.i2VlO, this.eLbhX59K.njNibPNp, null, null, 48, null);
            }
        }
    }

    public Kuh1mAB7() {
        super("paytmFetchContacts");
        this.zYD7SXW6 = "id";
        this.xINpNt2d = "name";
        this.fdmP9GD = Ac.RFQ3AA8.GTM_KEY_PAGE;
        this.vskcqLTQ = "phoneNumbers";
        this.pz7TsV = "contacts";
        this.dNE3s = "totalContacts";
        this.i2VlO = "Unable to process your request";
        this.zigsCJW = "mandatory_permission";
    }

    private final void n84TFkA9(Activity activity, H5Event h5Event, String[] strArr) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        PhoenixPermissionProviderImpl phoenixPermissionProviderImpl = new PhoenixPermissionProviderImpl();
        MY3jR mY3jR = new MY3jR(activity, strArr, this);
        boolean zSMxPLer = sMxPLer(h5Event);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        phoenixPermissionProviderImpl.requestPermission(activity, strArr, zSMxPLer, phoenixCommonUtils.gOqrBax(h5Event, (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI84.q1ORKN()), "Bridge Analytics", mY3jR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rtsRj(Activity activity) throws JSONException {
        JSONObject params;
        Object obj;
        Object obj2;
        Object obj3;
        H5Event h5Event = this.vo5p9AUA;
        int iIntValue = 1;
        int iIntValue2 = 25;
        Object obj4 = null;
        if (h5Event != null && (params = h5Event.getParams()) != null) {
            if (params.has(Ac.RFQ3AA8.GTM_KEY_PAGE) && (obj3 = params.get(Ac.RFQ3AA8.GTM_KEY_PAGE)) != null) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj3).intValue();
            }
            if (params.has(CJRConstants.PAGE_SIZE) && (obj2 = params.get(CJRConstants.PAGE_SIZE)) != null && (obj2 instanceof Integer)) {
                iIntValue2 = ((Number) obj2).intValue();
            }
            if (params.has("searchTerm") && (obj = params.get("searchTerm")) != null) {
                obj4 = obj;
            }
        }
        if (PaytmPhoenixCommonUtil.eszJ2B0a.ivfTYNl(this.vo5p9AUA, getArchServiceProviderImpl(), activity, "whitelisted_aids_contacts", true)) {
            return;
        }
        bsO5Vo(activity, iIntValue, iIntValue2, obj4);
    }

    private final boolean sMxPLer(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.zigsCJW, false);
    }

    public final void bsO5Vo(Activity activity, int i10, int i11, Object obj) throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        List<Vi.AAnYcst> listOyaOvpOs = oyaOvpOs(activity, i10, i11, obj);
        jSONObject.put(this.fdmP9GD, i10);
        jSONObject.put(this.dNE3s, this.gmzPK);
        if (listOyaOvpOs != null) {
            jSONArray = new JSONArray();
            for (Vi.AAnYcst aAnYcst : listOyaOvpOs) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(this.zYD7SXW6, aAnYcst.eszJ2B0a());
                jSONObject2.put(this.xINpNt2d, aAnYcst.eLbhX59K());
                jSONObject2.put(this.vskcqLTQ, aAnYcst.aXYSYCVY());
                jSONArray.put(jSONObject2);
            }
        } else {
            jSONArray = null;
        }
        jSONObject.put(this.pz7TsV, jSONArray);
        H5Event h5Event = this.vo5p9AUA;
        if (h5Event != null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
        }
    }

    public final void c1pvtY(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            arrayList.add(str);
            return;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        boolean z10 = false;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (PhoneNumberUtils.compare(str, (String) next)) {
                z10 = true;
            }
        }
        if (z10) {
            return;
        }
        arrayList.add(str);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return true;
        }
        this.njNibPNp = bridgeContext;
        this.vo5p9AUA = event;
        Activity activity = event.getActivity();
        if (activity == null || !Intrinsics.areEqual(event.getBridgeName(), "paytmFetchContacts")) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_CONTACTS");
        if (PaytmPhoenixCommonUtil.eszJ2B0a.eLbhX59K(arrayList, activity)) {
            rtsRj(activity);
            return true;
        }
        n84TFkA9(activity, event, (String[]) arrayList.toArray(new String[0]));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011f A[PHI: r8 r16 r17 r19
  0x011f: PHI (r8v4 Vi.AAnYcst) = (r8v2 Vi.AAnYcst), (r8v2 Vi.AAnYcst), (r8v7 Vi.AAnYcst) binds: [B:29:0x00ec, B:31:0x00f2, B:26:0x00cf] A[DONT_GENERATE, DONT_INLINE]
  0x011f: PHI (r16v2 android.content.ContentResolver) = 
  (r16v0 android.content.ContentResolver)
  (r16v0 android.content.ContentResolver)
  (r16v4 android.content.ContentResolver)
 binds: [B:29:0x00ec, B:31:0x00f2, B:26:0x00cf] A[DONT_GENERATE, DONT_INLINE]
  0x011f: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v0 java.lang.String), (r17v4 java.lang.String) binds: [B:29:0x00ec, B:31:0x00f2, B:26:0x00cf] A[DONT_GENERATE, DONT_INLINE]
  0x011f: PHI (r19v4 android.database.Cursor) = (r19v2 android.database.Cursor), (r19v2 android.database.Cursor), (r19v6 android.database.Cursor) binds: [B:29:0x00ec, B:31:0x00f2, B:26:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    public final List oyaOvpOs(Activity activity, int i10, int i11, Object obj) {
        ContentResolver contentResolver;
        String str;
        Cursor cursor;
        Vi.AAnYcst aAnYcst;
        Vi.AAnYcst aAnYcst2;
        boolean zContains;
        boolean z10;
        obj = obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        List arrayList = new ArrayList();
        ContentResolver contentResolver2 = activity.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver2, "getContentResolver(...)");
        String str2 = "display_name ASC";
        Cursor cursorQuery = contentResolver2.query(ContactsContract.Contacts.CONTENT_URI, null, null, null, "display_name ASC");
        int i12 = (i10 - 1) * i11;
        int i13 = i10 * i11;
        int i14 = i13 - 1;
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                if (cursorQuery.getInt(cursorQuery.getColumnIndex("has_phone_number")) > 0) {
                    Cursor cursorQuery2 = contentResolver2.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = ?", new String[]{string}, str2);
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                    if (obj != null) {
                        if (obj instanceof String) {
                            Intrinsics.checkNotNull(string2);
                            zContains = StringsKt.contains((CharSequence) string2, (CharSequence) ((String) obj).toString(), true);
                        } else {
                            zContains = false;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        while (true) {
                            if (cursorQuery2 == null || !cursorQuery2.moveToNext()) {
                                contentResolver = contentResolver2;
                                str = str2;
                                cursor = cursorQuery;
                                aAnYcst = null;
                                z10 = false;
                                break;
                            }
                            String string3 = cursorQuery2.getString(cursorQuery2.getColumnIndex("data1"));
                            Intrinsics.checkNotNull(string3);
                            contentResolver = contentResolver2;
                            str = str2;
                            cursor = cursorQuery;
                            aAnYcst = null;
                            if (StringsKt.contains$default((CharSequence) string3, (CharSequence) obj.toString(), false, 2, (Object) null)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(string3);
                                z10 = true;
                                break;
                            }
                            Intrinsics.checkNotNull(string3);
                            c1pvtY(string3, arrayList2);
                            cursorQuery = cursor;
                            contentResolver2 = contentResolver;
                            str2 = str;
                        }
                        if (zContains || z10) {
                            Vi.AAnYcst aAnYcst3 = new Vi.AAnYcst();
                            aAnYcst3.zDWsfFRp(string);
                            aAnYcst3.osx7Pl0E(string2);
                            aAnYcst3.ivfTYNl(arrayList2);
                            aAnYcst2 = aAnYcst3;
                        } else {
                            aAnYcst2 = aAnYcst;
                        }
                    } else {
                        contentResolver = contentResolver2;
                        str = str2;
                        cursor = cursorQuery;
                        aAnYcst = null;
                        if (cursor.getPosition() < i12 || cursor.getPosition() > i14) {
                            aAnYcst2 = aAnYcst;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            while (cursorQuery2 != null && cursorQuery2.moveToNext()) {
                                String string4 = cursorQuery2.getString(cursorQuery2.getColumnIndex("data1"));
                                Intrinsics.checkNotNull(string4);
                                c1pvtY(string4, arrayList3);
                            }
                            aAnYcst2 = new Vi.AAnYcst();
                            aAnYcst2.zDWsfFRp(string);
                            aAnYcst2.osx7Pl0E(string2);
                            aAnYcst2.ivfTYNl(arrayList3);
                        }
                    }
                    if (aAnYcst2 != null) {
                        arrayList.add(aAnYcst2);
                    }
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
                    }
                    cursorQuery = cursor;
                    contentResolver2 = contentResolver;
                    str2 = str;
                }
            }
            cursorQuery.close();
        }
        int size = arrayList.size();
        this.gmzPK = size;
        if (obj != null && size > i12) {
            if (i13 >= size) {
                i13 = size;
            }
            arrayList = arrayList.subList(i12, i13);
        }
        return arrayList;
    }
}
