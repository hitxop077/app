package net.one97.paytm.packageScanner;

import Ac.HicDZW;
import an89d.W7Cnq5;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.packageScanner.view.SecurityAlertActivity;
import net.one97.paytm.utils.PI2oT3rO;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class PackageScanRunnable implements Runnable {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final int vskcqLTQ = 8;
    public final String gmzPK;
    public final Context njNibPNp;
    public final boolean vo5p9AUA;
    public ExclusionInclusionList xINpNt2d;
    public List zYD7SXW6;

    /* JADX INFO: renamed from: net.one97.paytm.packageScanner.PackageScanRunnable$AAnYcst, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/packageScanner/PackageScanRunnable$AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "exclusionList", "inclusionList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lnet/one97/paytm/packageScanner/PackageScanRunnable$AAnYcst;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getExclusionList", "getInclusionList", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExclusionInclusionList implements IJRDataModel {

        @SerializedName("xl")
        private final List<String> exclusionList;

        @SerializedName("il")
        private final List<String> inclusionList;

        public ExclusionInclusionList() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExclusionInclusionList copy$default(ExclusionInclusionList exclusionInclusionList, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = exclusionInclusionList.exclusionList;
            }
            if ((i10 & 2) != 0) {
                list2 = exclusionInclusionList.inclusionList;
            }
            return exclusionInclusionList.copy(list, list2);
        }

        public final List<String> component1() {
            return this.exclusionList;
        }

        public final List<String> component2() {
            return this.inclusionList;
        }

        public final ExclusionInclusionList copy(List<String> exclusionList, List<String> inclusionList) {
            Intrinsics.checkNotNullParameter(exclusionList, "exclusionList");
            Intrinsics.checkNotNullParameter(inclusionList, "inclusionList");
            return new ExclusionInclusionList(exclusionList, inclusionList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExclusionInclusionList)) {
                return false;
            }
            ExclusionInclusionList exclusionInclusionList = (ExclusionInclusionList) other;
            return Intrinsics.areEqual(this.exclusionList, exclusionInclusionList.exclusionList) && Intrinsics.areEqual(this.inclusionList, exclusionInclusionList.inclusionList);
        }

        public final List<String> getExclusionList() {
            return this.exclusionList;
        }

        public final List<String> getInclusionList() {
            return this.inclusionList;
        }

        public int hashCode() {
            return (this.exclusionList.hashCode() * 31) + this.inclusionList.hashCode();
        }

        public String toString() {
            return "ExclusionInclusionList(exclusionList=" + this.exclusionList + ", inclusionList=" + this.inclusionList + ")";
        }

        public ExclusionInclusionList(List<String> exclusionList, List<String> inclusionList) {
            Intrinsics.checkNotNullParameter(exclusionList, "exclusionList");
            Intrinsics.checkNotNullParameter(inclusionList, "inclusionList");
            this.exclusionList = exclusionList;
            this.inclusionList = inclusionList;
        }

        public /* synthetic */ ExclusionInclusionList(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public PackageScanRunnable(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        this.vo5p9AUA = z10;
        this.gmzPK = "harmful_apps_bundle.json";
    }

    public static final void qLLw0g(PackageScanRunnable packageScanRunnable, ArrayList arrayList, Context context) {
        if (!packageScanRunnable.vo5p9AUA || W7Cnq5.eszJ2B0a(arrayList)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SecurityAlertActivity.class);
        intent.putExtra("InstalledAppList", arrayList);
        context.startActivity(intent);
    }

    public final void aXYSYCVY() throws Throwable {
        List<RemoteAppDataModel> listTake;
        try {
            String strOsx7Pl0E = osx7Pl0E(this.gmzPK);
            if (strOsx7Pl0E != null) {
                String string = new JSONObject(strOsx7Pl0E).getJSONArray("remote_apps").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                List list = (List) new Gson().fromJson(string, new TypeToken<List<? extends RemoteAppDataModel>>() { // from class: net.one97.paytm.packageScanner.PackageScanRunnable$buildDangerousAppsList$listType$1
                }.getType());
                this.zYD7SXW6 = list;
                if (list != null) {
                    list.size();
                }
                List list2 = this.zYD7SXW6;
                if (list2 == null || (listTake = CollectionsKt.take(list2, 3)) == null) {
                    return;
                }
                for (RemoteAppDataModel remoteAppDataModel : listTake) {
                    remoteAppDataModel.getPckg_name();
                    remoteAppDataModel.getMode();
                }
            }
        } catch (IOException e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        } catch (Exception e11) {
            e11.getMessage();
            HicDZW.zDWsfFRp(e11);
        }
    }

    public final void dUI84(String str, int i10) {
        try {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.tV9jQB5("harmful_app_detection");
            n1vNRFSd.pIeOLUO0(str);
            n1vNRFSd.aB0u11(i10);
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.HealthLog.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
            StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).size();
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final void eLbhX59K() {
        String str;
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        List<RemoteAppDataModel> list = this.zYD7SXW6;
        if (list != null) {
            List listIvfTYNl = ivfTYNl();
            listIvfTYNl.size();
            list.size();
            HashMap map = new HashMap();
            boolean zRjljd6i = rjljd6i();
            ExclusionInclusionList exclusionInclusionListZDWsfFRp = zDWsfFRp();
            HashMap map2 = new HashMap(list.size());
            for (RemoteAppDataModel remoteAppDataModel : list) {
                map2.put(remoteAppDataModel.getPckg_name(), remoteAppDataModel);
            }
            HashSet hashSet = CollectionsKt.toHashSet(exclusionInclusionListZDWsfFRp.getInclusionList());
            HashSet hashSet2 = CollectionsKt.toHashSet(exclusionInclusionListZDWsfFRp.getExclusionList());
            Iterator it2 = listIvfTYNl.iterator();
            while (true) {
                boolean z12 = false;
                if (!it2.hasNext()) {
                    break;
                }
                ApplicationInfo applicationInfo = (ApplicationInfo) it2.next();
                boolean zContains = hashSet.contains(applicationInfo.packageName);
                boolean zContains2 = hashSet2.contains(applicationInfo.packageName);
                RemoteAppDataModel remoteAppDataModel2 = (RemoteAppDataModel) map2.get(applicationInfo.packageName);
                if (remoteAppDataModel2 != null) {
                    String mode = remoteAppDataModel2.getMode();
                    remoteAppDataModel2.getPckg_name();
                    str = mode;
                    z12 = true;
                    z10 = true;
                    z11 = true;
                } else {
                    str = "";
                    z10 = true;
                    z11 = false;
                }
                if (zContains) {
                    z12 = z10;
                }
                if (z12) {
                    String strEszJ2B0a = net.one97.paytm.packageScanner.MY3jR.eszJ2B0a.eszJ2B0a(zContains, zContains2, zRjljd6i, z11, str);
                    String str2 = applicationInfo.packageName;
                    String packageName = applicationInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    map.put(str2, new RemoteAppDataModel(packageName, strEszJ2B0a));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.areEqual(((RemoteAppDataModel) entry.getValue()).getMode(), "BLOCK")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it3 = linkedHashMap.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList.add(((Map.Entry) it3.next()).getValue());
            }
            map.size();
            linkedHashMap.size();
            map.size();
            linkedHashMap.size();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map.entrySet()) {
                if (Intrinsics.areEqual(((RemoteAppDataModel) entry2.getValue()).getMode(), "LOG")) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (!linkedHashMap2.isEmpty()) {
                String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap2.keySet(), ",", null, null, 0, null, null, 62, null);
                linkedHashMap2.size();
                dUI84(strJoinToString$default, 0);
            }
            if (!linkedHashMap.isEmpty()) {
                String strJoinToString$default2 = CollectionsKt.joinToString$default(linkedHashMap.keySet(), ",", null, null, 0, null, null, 62, null);
                linkedHashMap.size();
                dUI84(strJoinToString$default2, 1);
            }
            map.isEmpty();
        }
        if (arrayList.isEmpty()) {
            oZ7qYn();
        } else {
            arrayList.size();
            zPJpxWz(this.njNibPNp, arrayList);
        }
    }

    public final List ivfTYNl() {
        try {
            return this.njNibPNp.getPackageManager().getInstalledApplications(128);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return new ArrayList();
        }
    }

    public final void oZ7qYn() {
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.njNibPNp);
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        mY3jRAXYSYCVY.zDWsfFRp(new Intent("NoDangerousAppFound"));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    public final String osx7Pl0E(String str) throws Throwable {
        Throwable th2;
        InputStream inputStreamOpen;
        try {
            try {
                inputStreamOpen = this.njNibPNp.getAssets().open(str);
                try {
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str2 = new String(bArr, Charsets.UTF_8);
                    try {
                        inputStreamOpen.close();
                        return str2;
                    } catch (IOException e10) {
                        e10.getMessage();
                        return str2;
                    }
                } catch (IOException e11) {
                    e = e11;
                    e.getMessage();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e12) {
                            e12.getMessage();
                        }
                    }
                    return null;
                } catch (Exception e13) {
                    e = e13;
                    e.getMessage();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e14) {
                            e14.getMessage();
                        }
                    }
                    return null;
                }
            } catch (IOException e15) {
                e = e15;
                inputStreamOpen = null;
            } catch (Exception e16) {
                e = e16;
                inputStreamOpen = null;
            } catch (Throwable th3) {
                th2 = th3;
                str = 0;
                if (str != 0) {
                    try {
                        str.close();
                    } catch (IOException e17) {
                        e17.getMessage();
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            if (str != 0) {
                str.close();
            }
            throw th2;
        }
    }

    public final boolean rjljd6i() {
        return GTMLoader.pGHyP().mK94T("ha_fb", false);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        if (W7Cnq5.eszJ2B0a(this.zYD7SXW6)) {
            aXYSYCVY();
        } else {
            List list = this.zYD7SXW6;
            if (list != null) {
                list.size();
            }
        }
        eLbhX59K();
    }

    public final ExclusionInclusionList zDWsfFRp() {
        ExclusionInclusionList exclusionInclusionList;
        int i10 = 3;
        List list = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        if (this.xINpNt2d == null) {
            try {
                exclusionInclusionList = (ExclusionInclusionList) new Gson().fromJson(GTMLoader.pGHyP().kHUok5hr("ha_xil", "{\"xl\":[],\"il\":[]}"), ExclusionInclusionList.class);
                if (exclusionInclusionList == null) {
                    exclusionInclusionList = new ExclusionInclusionList(b15 == true ? 1 : 0, b14 == true ? 1 : 0, i10, b13 == true ? 1 : 0);
                }
                exclusionInclusionList.getExclusionList().size();
                Objects.toString(exclusionInclusionList.getExclusionList());
                exclusionInclusionList.getInclusionList().size();
                Objects.toString(exclusionInclusionList.getInclusionList());
            } catch (Exception e10) {
                e10.getMessage();
                exclusionInclusionList = new ExclusionInclusionList(b12 == true ? 1 : 0, b11 == true ? 1 : 0, i10, b10 == true ? 1 : 0);
            }
            this.xINpNt2d = exclusionInclusionList;
        }
        ExclusionInclusionList exclusionInclusionList2 = this.xINpNt2d;
        return exclusionInclusionList2 == null ? new ExclusionInclusionList(list, b17 == true ? 1 : 0, i10, b16 == true ? 1 : 0) : exclusionInclusionList2;
    }

    public final void zPJpxWz(final Context context, final ArrayList arrayList) {
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.packageScanner.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                PackageScanRunnable.qLLw0g(this.njNibPNp, arrayList, context);
            }
        });
    }
}
