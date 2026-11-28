package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O4dWSEah extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixPermissionCallback {
        public final /* synthetic */ O4dWSEah aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;
        public final /* synthetic */ List eszJ2B0a;
        public final /* synthetic */ Activity ivfTYNl;
        public final /* synthetic */ String[] osx7Pl0E;
        public final /* synthetic */ PhoenixPermissionProvider zDWsfFRp;

        public MY3jR(List list, O4dWSEah o4dWSEah, H5Event h5Event, PhoenixPermissionProvider phoenixPermissionProvider, Activity activity, String[] strArr) {
            this.eszJ2B0a = list;
            this.aXYSYCVY = o4dWSEah;
            this.eLbhX59K = h5Event;
            this.zDWsfFRp = phoenixPermissionProvider;
            this.ivfTYNl = activity;
            this.osx7Pl0E = strArr;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            if (!this.eszJ2B0a.isEmpty()) {
                this.aXYSYCVY.nyeBEo(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, CollectionsKt.toMutableList((Collection) this.eszJ2B0a), this.osx7Pl0E);
                return;
            }
            String strBsO5Vo = this.aXYSYCVY.bsO5Vo(this.eLbhX59K);
            List listN84TFkA9 = strBsO5Vo != null ? this.aXYSYCVY.n84TFkA9(strBsO5Vo) : null;
            if (listN84TFkA9 != null) {
                Pair pairRjljd6i = Si.W7Cnq5.rjljd6i(this.ivfTYNl, listN84TFkA9);
                this.aXYSYCVY.mK94T(this.eLbhX59K, this.ivfTYNl, (String[]) pairRjljd6i.getFirst(), (int[]) pairRjljd6i.getSecond());
            }
        }
    }

    public O4dWSEah() {
        super("paytmCheckPermission", "paytmRequestPermission");
        this.njNibPNp = "permission";
        this.vo5p9AUA = "mandatory_permission";
        this.gmzPK = "keys_dont_ask_again";
        this.zYD7SXW6 = "invalid params";
    }

    public static final void z3luKc(O4dWSEah o4dWSEah, H5Event h5Event, Activity activity, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object first = pair.getFirst();
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.IntArray");
            o4dWSEah.mK94T(h5Event, activity, (String[]) first, (int[]) second);
            Pi.MY3jR archServiceProviderImpl = o4dWSEah.getArchServiceProviderImpl();
            if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) == null) {
                return;
            }
            observableRJCQt16.deleteObservers();
        }
    }

    public final String bsO5Vo(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        if (params != null) {
            return params.optString(this.njNibPNp);
        }
        return null;
    }

    public final String c1pvtY(String str, Si.Bv3FS bv3FS) {
        return bv3FS.eszJ2B0a().length == 1 ? Si.W7Cnq5.zPJpxWz((String) ArraysKt.first(bv3FS.eszJ2B0a())) : str;
    }

    public final boolean eImdmIyv(H5Event h5Event, Activity activity, List list) throws JSONException {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Si.Bv3FS bv3FSIvfTYNl = Si.W7Cnq5.ivfTYNl(str);
            String[] strArrEszJ2B0a = bv3FSIvfTYNl != null ? bv3FSIvfTYNl.eszJ2B0a() : null;
            if (bv3FSIvfTYNl == null || strArrEszJ2B0a == null || strArrEszJ2B0a.length == 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return false;
            }
            String strC1pvtY = c1pvtY(str, bv3FSIvfTYNl);
            if (strC1pvtY != null) {
                addDataInResult(strC1pvtY, Integer.valueOf(Si.W7Cnq5.dUI84(activity, bv3FSIvfTYNl)));
            }
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        jdF33N(bsO5Vo(h5Event), "paytmCheckPermission");
        return true;
    }

    public final boolean eTQUrp(H5Event h5Event, Activity activity, List list) throws JSONException {
        PhoenixPermissionProvider phoenixPermissionProviderSMxPLer = sMxPLer();
        if (phoenixPermissionProviderSMxPLer != null) {
            if (!egsKh(h5Event, list)) {
                return false;
            }
            boolean zNyeBEo = nyeBEo(h5Event, phoenixPermissionProviderSMxPLer, activity, CollectionsKt.toMutableList((Collection) list), oyaOvpOs(h5Event));
            jdF33N(bsO5Vo(h5Event), "paytmRequestPermission");
            return zNyeBEo;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.length() <= 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return false;
            }
            String[] strArrZDWsfFRp = Si.W7Cnq5.zDWsfFRp(StringsKt.trim((CharSequence) str).toString());
            if (strArrZDWsfFRp == null) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return false;
            }
            CollectionsKt.addAll(arrayList, strArrZDWsfFRp);
        }
        fk0tr(h5Event, activity, (String[]) arrayList.toArray(new String[0]));
        jdF33N(bsO5Vo(h5Event), "paytmRequestPermission");
        return true;
    }

    public final boolean egsKh(H5Event h5Event, List list) throws JSONException {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.length() <= 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return false;
            }
            if (Si.W7Cnq5.zDWsfFRp(StringsKt.trim((CharSequence) str).toString()) == null) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return false;
            }
        }
        return true;
    }

    public final void fk0tr(final H5Event h5Event, final Activity activity, String[] strArr) {
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) != null) {
            observableRJCQt16.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.Xz7dCg
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    O4dWSEah.z3luKc(this.eszJ2B0a, h5Event, activity, observable, obj);
                }
            });
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (mY3jREszJ2B0a = archServiceProviderImpl2.eszJ2B0a()) == null) {
            return;
        }
        Ni.MY3jR.qLLw0g(mY3jREszJ2B0a, strArr, 0, 2, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event) || !isValidUIContext(event)) {
            return false;
        }
        String strBsO5Vo = bsO5Vo(event);
        List listN84TFkA9 = strBsO5Vo != null ? n84TFkA9(strBsO5Vo) : null;
        boolean z10 = true;
        boolean z11 = strBsO5Vo == null || strBsO5Vo.length() == 0;
        List list = listN84TFkA9;
        if (list != null && !list.isEmpty()) {
            z10 = false;
        }
        if (z11 || z10) {
            sendError(event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            String action$phoenix_release = event.getAction$phoenix_release();
            if (Intrinsics.areEqual(action$phoenix_release, "paytmCheckPermission")) {
                if (listN84TFkA9 != null) {
                    return eImdmIyv(event, containerActivity, listN84TFkA9);
                }
                return false;
            }
            if (Intrinsics.areEqual(action$phoenix_release, "paytmRequestPermission") && listN84TFkA9 != null) {
                return eTQUrp(event, containerActivity, listN84TFkA9);
            }
        }
        return false;
    }

    public final void jdF33N(String str, String str2) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        List listN84TFkA9 = str != null ? n84TFkA9(str) : null;
        if (listN84TFkA9 != null) {
            int size = listN84TFkA9.size();
            for (int i10 = 0; i10 < size; i10++) {
                linkedHashSet.add(listN84TFkA9.get(i10));
            }
        }
        String str3 = "";
        for (String str4 : linkedHashSet) {
            str3 = (str3 == null || str3.length() == 0) ? str4 : ((Object) str3) + "," + str4;
        }
        PhoenixCommonUtils.eszJ2B0a.uYRSwDm(str2, str3);
    }

    public final void mK94T(H5Event h5Event, Activity activity, String[] strArr, int[] iArr) throws JSONException {
        Integer num;
        HashMap map = new HashMap();
        String strBsO5Vo = bsO5Vo(h5Event);
        if (strBsO5Vo == null) {
            return;
        }
        for (String str : n84TFkA9(strBsO5Vo)) {
            Si.Bv3FS bv3FSIvfTYNl = Si.W7Cnq5.ivfTYNl(str);
            String[] strArrEszJ2B0a = bv3FSIvfTYNl != null ? bv3FSIvfTYNl.eszJ2B0a() : null;
            if (bv3FSIvfTYNl == null || strArrEszJ2B0a == null || strArrEszJ2B0a.length == 0) {
                sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
                return;
            } else {
                String strC1pvtY = c1pvtY(str, bv3FSIvfTYNl);
                if (strC1pvtY != null) {
                    map.put(strC1pvtY, Integer.valueOf(Si.W7Cnq5.oZ7qYn(activity, str, strArr, iArr)));
                }
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str2 = strArr[i10];
            int i12 = i11 + 1;
            String strZPJpxWz = Si.W7Cnq5.zPJpxWz(str2);
            if (strZPJpxWz != null && Si.W7Cnq5.qLLw0g(activity, str2, iArr[i11]) && ((num = (Integer) map.get(strZPJpxWz)) == null || num.intValue() != 1)) {
                linkedHashSet.add(strZPJpxWz);
            }
            i10++;
            i11 = i12;
        }
        JSONObject jSONObject = new JSONObject(map);
        if (linkedHashSet.size() > 0) {
            jSONObject.put(this.gmzPK, linkedHashSet);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, jSONObject, false, 4, null);
    }

    public final List n84TFkA9(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return arrayList;
    }

    public final boolean nyeBEo(H5Event h5Event, PhoenixPermissionProvider phoenixPermissionProvider, Activity activity, List list, String[] strArr) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        if (list.isEmpty()) {
            return false;
        }
        String str = (String) list.remove(0);
        String[] strArrZDWsfFRp = Si.W7Cnq5.zDWsfFRp(StringsKt.trim((CharSequence) str).toString());
        if (strArrZDWsfFRp == null) {
            return false;
        }
        MY3jR mY3jR = new MY3jR(list, this, h5Event, phoenixPermissionProvider, activity, strArr);
        boolean zWtGiK9b = wtGiK9b(oyaOvpOs(h5Event), str);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        phoenixPermissionProvider.requestPermission(activity, strArrZDWsfFRp, zWtGiK9b, phoenixCommonUtils.gOqrBax(h5Event, (archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) ? null : mY3jRDUI84.q1ORKN()), "Bridge Analytics", mY3jR);
        return true;
    }

    public final String[] oyaOvpOs(H5Event event) {
        String strOptString;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject params = event.getParams();
            if (params != null && (strOptString = params.optString(this.vo5p9AUA)) != null && (listSplit$default = StringsKt.split$default((CharSequence) strOptString, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                }
                return (String[]) arrayList.toArray(new String[0]);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final PhoenixPermissionProvider sMxPLer() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixPermissionProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixPermissionProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final boolean wtGiK9b(String[] strArr, String str) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        return ArraysKt.contains(strArr, str);
    }
}
