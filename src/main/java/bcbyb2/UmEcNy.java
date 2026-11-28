package bcbyb2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.Rm1daV;
import com.google.android.gms.internal.measurement.Sl9a6Nc;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;
import com.paytm.network.errorlogging.ErrorTracer;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UmEcNy extends IoNC2g6m {
    public static final String[] rjljd6i = {"firebase_", "google_", "ga_"};
    public static final String[] zPJpxWz = {"_err"};
    public Boolean dUI84;
    public SecureRandom eLbhX59K;
    public int ivfTYNl;
    public Integer oZ7qYn;
    public androidx.privacysandbox.ads.adservices.java.measurement.MY3jR osx7Pl0E;
    public final AtomicLong zDWsfFRp;

    public UmEcNy(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.oZ7qYn = null;
        this.zDWsfFRp = new AtomicLong(0L);
    }

    public static boolean aB0u11(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void aNB31q(ZNtCTIY zNtCTIY, Bundle bundle, boolean z10) {
        if (bundle == null || zNtCTIY == null || (bundle.containsKey("_sc") && !z10)) {
            if (bundle != null && zNtCTIY == null && z10) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = zNtCTIY.eszJ2B0a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = zNtCTIY.aXYSYCVY;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", zNtCTIY.eLbhX59K);
    }

    public static boolean ax4dV(Bundle bundle, int i10) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static boolean bJd1xA(String str) {
        for (String str2 : zPJpxWz) {
            if (str2.equals(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean baBvqf(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean cn2fu(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            f5zilcb.VVpVRy.uTIfLNK0(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static void d3penA(Bundle bundle, int i10, String str, Object obj) {
        if (ax4dV(bundle, i10)) {
            bundle.putString("_ev", egsKh(str, 40, true));
            if (obj != null) {
                f5zilcb.VVpVRy.uTIfLNK0(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static boolean dhljW(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || ErrorTracer.url.equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static long eImdmIyv(zzbc zzbcVar) {
        long length = 0;
        if (zzbcVar == null) {
            return 0L;
        }
        Iterator<String> it2 = zzbcVar.iterator();
        while (it2.hasNext()) {
            Object objZlPyDfl = zzbcVar.zlPyDfl(it2.next());
            if (objZlPyDfl instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) objZlPyDfl).length;
            }
        }
        return length;
    }

    public static String egsKh(String str, int i10, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (!z10) {
            return null;
        }
        return str.substring(0, str.offsetByCodePoints(0, i10)) + p497q7.SFMiYa.ELLIPSIZE;
    }

    public static void fIz14cTt(LcwHaE lcwHaE, int i10, String str, String str2, int i11) {
        sVizei(lcwHaE, null, i10, str, str2, i11);
    }

    public static Bundle gA0EO(List list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zzok zzokVar = (zzok) it2.next();
                String str = zzokVar.xINpNt2d;
                if (str != null) {
                    bundle.putString(zzokVar.vo5p9AUA, str);
                } else {
                    Long l10 = zzokVar.zYD7SXW6;
                    if (l10 != null) {
                        bundle.putLong(zzokVar.vo5p9AUA, l10.longValue());
                    } else {
                        Double d10 = zzokVar.vskcqLTQ;
                        if (d10 != null) {
                            bundle.putDouble(zzokVar.vo5p9AUA, d10.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static boolean gGesuy64(String str) {
        return oG3PNj((String) Qq2TyU2J.aB0u11.eszJ2B0a(null), str);
    }

    public static MessageDigest hFmLjv() {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static boolean htsFy(Context context, boolean z10) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        return aB0u11(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    public static Bundle[] k1RnCK1W(Object obj) {
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            return (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        }
        if (!(obj instanceof ArrayList)) {
            return null;
        }
        ArrayList arrayList = (ArrayList) obj;
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final boolean k85yoboL() {
        Integer num;
        if (this.dUI84 == null) {
            androidx.privacysandbox.ads.adservices.java.measurement.MY3jR mY3jRXAepMXB = xAepMXB();
            boolean z10 = false;
            if (mY3jRXAepMXB == null) {
                return false;
            }
            Integer num2 = null;
            try {
                num = (Integer) mY3jRXAepMXB.aXYSYCVY().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z10 = true;
                        }
                    } catch (InterruptedException e10) {
                        e = e10;
                        num2 = num;
                        dUI84().d3penA().aXYSYCVY("Measurement manager api exception", e);
                        this.dUI84 = Boolean.FALSE;
                        num = num2;
                    } catch (CancellationException e11) {
                        e = e11;
                        num2 = num;
                        dUI84().d3penA().aXYSYCVY("Measurement manager api exception", e);
                        this.dUI84 = Boolean.FALSE;
                        num = num2;
                    } catch (ExecutionException e12) {
                        e = e12;
                        num2 = num;
                        dUI84().d3penA().aXYSYCVY("Measurement manager api exception", e);
                        this.dUI84 = Boolean.FALSE;
                        num = num2;
                    } catch (TimeoutException e13) {
                        e = e13;
                        num2 = num;
                        dUI84().d3penA().aXYSYCVY("Measurement manager api exception", e);
                        this.dUI84 = Boolean.FALSE;
                        num = num2;
                    }
                }
                this.dUI84 = Boolean.valueOf(z10);
            } catch (InterruptedException e14) {
                e = e14;
            } catch (CancellationException e15) {
                e = e15;
            } catch (ExecutionException e16) {
                e = e16;
            } catch (TimeoutException e17) {
                e = e17;
            }
            dUI84().ceTXybVl().aXYSYCVY("Measurement manager api status result", num);
        }
        return this.dUI84.booleanValue();
    }

    public static long mK94T(byte[] bArr) {
        f5zilcb.VVpVRy.uTIfLNK0(bArr);
        int i10 = 0;
        f5zilcb.VVpVRy.rJCQt16(bArr.length > 0);
        long j10 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j10 += (((long) bArr[length]) & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    public static Bundle nyeBEo(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle2.keySet()) {
            Object obj = bundle2.get(str);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str, new Bundle((Bundle) obj));
            } else {
                int i10 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i10 < parcelableArr.length) {
                        if (parcelableArr[i10] instanceof Bundle) {
                            parcelableArr[i10] = new Bundle((Bundle) parcelableArr[i10]);
                        }
                        i10++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i10 < list.size()) {
                        Object obj2 = list.get(i10);
                        if (obj2 instanceof Bundle) {
                            list.set(i10, new Bundle((Bundle) obj2));
                        }
                        i10++;
                    }
                }
            }
        }
        return bundle2;
    }

    public static boolean o2Yc6s8(String str) {
        f5zilcb.VVpVRy.dUI84(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean oG3PNj(String str, String str2) {
        return str.equals(ku.XbU7b.ANY_MARKER) || Arrays.asList(str.split(",")).contains(str2);
    }

    public static boolean oqgjooY(Context context) {
        ActivityInfo receiverInfo;
        f5zilcb.VVpVRy.uTIfLNK0(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static ArrayList pGHyP(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzaf zzafVar = (zzaf) it2.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzafVar.njNibPNp);
            bundle.putString("origin", zzafVar.vo5p9AUA);
            bundle.putLong("creation_timestamp", zzafVar.zYD7SXW6);
            bundle.putString("name", zzafVar.gmzPK.vo5p9AUA);
            G3aFYR0.aXYSYCVY(bundle, f5zilcb.VVpVRy.uTIfLNK0(zzafVar.gmzPK.zza()));
            bundle.putBoolean("active", zzafVar.xINpNt2d);
            String str = zzafVar.fdmP9GD;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbh zzbhVar = zzafVar.vskcqLTQ;
            if (zzbhVar != null) {
                bundle.putString("timed_out_event_name", zzbhVar.njNibPNp);
                zzbc zzbcVar = zzbhVar.vo5p9AUA;
                if (zzbcVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbcVar.egsKh());
                }
            }
            bundle.putLong("trigger_timeout", zzafVar.pz7TsV);
            zzbh zzbhVar2 = zzafVar.dNE3s;
            if (zzbhVar2 != null) {
                bundle.putString("triggered_event_name", zzbhVar2.njNibPNp);
                zzbc zzbcVar2 = zzbhVar2.vo5p9AUA;
                if (zzbcVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbcVar2.egsKh());
                }
            }
            bundle.putLong("triggered_timestamp", zzafVar.gmzPK.gmzPK);
            bundle.putLong("time_to_live", zzafVar.i2VlO);
            zzbh zzbhVar3 = zzafVar.zigsCJW;
            if (zzbhVar3 != null) {
                bundle.putString("expired_event_name", zzbhVar3.njNibPNp);
                zzbc zzbcVar3 = zzbhVar3.vo5p9AUA;
                if (zzbcVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbcVar3.egsKh());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static int pIeOLUO0() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static boolean pXVfQS(Bundle bundle, int i10) {
        int i11 = 0;
        if (bundle.size() <= i10) {
            return false;
        }
        for (String str : new TreeSet(bundle.keySet())) {
            i11++;
            if (i11 > i10) {
                bundle.remove(str);
            }
        }
        return true;
    }

    public static boolean pv6OM(String str) {
        return oG3PNj((String) Qq2TyU2J.pXVfQS.eszJ2B0a(null), str);
    }

    public static int pwNLHN6(String str) {
        if ("_ldl".equals(str)) {
            return EmiUtil.EMI_PLAN_REQUEST_CODE;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    public static boolean qCP0O(String str, String[] strArr) {
        f5zilcb.VVpVRy.uTIfLNK0(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r5PETn(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long sMxPLer(long j10, long j11) {
        return (j10 + (j11 * 60000)) / BonusExtensionDefaults.MILLIS_PER_DAY;
    }

    public static void sVizei(LcwHaE lcwHaE, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        ax4dV(bundle, i10);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        lcwHaE.q1ORKN(str, "_err", bundle);
    }

    private static boolean tV9jQB5(String str) {
        f5zilcb.VVpVRy.uTIfLNK0(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    public static byte[] yRhi0ouT(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final boolean ajI4U(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be null. Type", str);
            return false;
        }
        f5zilcb.VVpVRy.uTIfLNK0(str2);
        for (String str3 : rjljd6i) {
            if (str2.startsWith(str3)) {
                dUI84().fk0tr().eLbhX59K("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !qCP0O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && qCP0O(str2, strArr2)) {
            return true;
        }
        dUI84().fk0tr().eLbhX59K("Name is reserved. Type, name", str, str2);
        return false;
    }

    public final boolean akPTh9t(int i10, boolean z10) {
        Boolean boolYiLiUsMh = this.eszJ2B0a.egsKh().yiLiUsMh();
        if (jwHWK() < i10 / 1000) {
            return (boolYiLiUsMh == null || boolYiLiUsMh.booleanValue()) ? false : true;
        }
        return true;
    }

    public final boolean asrpyB(String str, String str2) {
        if (str2 == null) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            dUI84().fk0tr().eLbhX59K("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                dUI84().fk0tr().eLbhX59K("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    public final int bsO5Vo(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z10, boolean z11) {
        int i10;
        int size;
        q1ORKN();
        int i11 = 0;
        if (!baBvqf(obj)) {
            i10 = 0;
        } else {
            if (!z11) {
                return 21;
            }
            if (!qCP0O(str3, L6ItbIS.eLbhX59K)) {
                return 20;
            }
            if (!this.eszJ2B0a.egsKh().baBvqf()) {
                return 25;
            }
            boolean z12 = obj instanceof Parcelable[];
            if (z12) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i10 = 0;
            }
            if (size > 200) {
                dUI84().f4bPf().zDWsfFRp("Parameter array is too long; discarded. Value kind, name, array length", PMConstants.PARAM, str3, Integer.valueOf(size));
                if (z12) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i10 = 17;
            } else {
                i10 = 0;
            }
        }
        if (supclA(PMConstants.PARAM, str3, (r5PETn(str2) || r5PETn(str3)) ? eLbhX59K().c1pvtY(null, false) : eLbhX59K().mTWLV(null, false), obj)) {
            return i10;
        }
        if (!z11) {
            return 4;
        }
        if (obj instanceof Bundle) {
            kOOHmYh(str, str2, str3, (Bundle) obj, list, z10);
            return i10;
        }
        if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    dUI84().f4bPf().eLbhX59K("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                    return 4;
                }
                kOOHmYh(str, str2, str3, (Bundle) parcelable, list, z10);
            }
            return i10;
        }
        if (!(obj instanceof ArrayList)) {
            return 4;
        }
        ArrayList arrayList2 = (ArrayList) obj;
        int size2 = arrayList2.size();
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            int i12 = i11 + 1;
            if (!(obj2 instanceof Bundle)) {
                dUI84().f4bPf().eLbhX59K("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, str3);
                return 4;
            }
            kOOHmYh(str, str2, str3, (Bundle) obj2, list, z10);
            i11 = i12;
        }
        return i10;
    }

    public final void bzHsCEa(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z10);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning boolean value to wrapper", e10);
        }
    }

    public final long c1pvtY(Context context, String str) {
        q1ORKN();
        f5zilcb.VVpVRy.uTIfLNK0(context);
        f5zilcb.VVpVRy.dUI84(str);
        PackageManager packageManager = context.getPackageManager();
        MessageDigest messageDigestHFmLjv = hFmLjv();
        if (messageDigestHFmLjv == null) {
            dUI84().gA0EO().eszJ2B0a("Could not get MD5 instance");
            return -1L;
        }
        if (packageManager == null) {
            return 0L;
        }
        try {
            if (zgyCN88q(context, str)) {
                return 0L;
            }
            Signature[] signatureArr = d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl(zza().getPackageName(), 64).signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                return mK94T(messageDigestHFmLjv.digest(signatureArr[0].toByteArray()));
            }
            dUI84().d3penA().eszJ2B0a("Could not get signatures");
            return -1L;
        } catch (PackageManager.NameNotFoundException e10) {
            dUI84().gA0EO().aXYSYCVY("Package name not found", e10);
            return 0L;
        }
    }

    public final long cNOKsX(String str) {
        if (zza().getPackageManager() == null) {
            return 0L;
        }
        int i10 = 0;
        try {
            ApplicationInfo applicationInfoELbhX59K = d3ujkzn.LNd998w.eszJ2B0a(zza()).eLbhX59K(str, 0);
            if (applicationInfoELbhX59K != null) {
                i10 = applicationInfoELbhX59K.targetSdkVersion;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            dUI84().egsKh().aXYSYCVY("PackageManager failed to find running app: app_id", str);
        }
        return i10;
    }

    public final boolean cSo0B(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = zza().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final URL ceTXybVl(long j10, String str, String str2, long j11, String str3) {
        try {
            f5zilcb.VVpVRy.dUI84(str2);
            f5zilcb.VVpVRy.dUI84(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", Long.valueOf(j10), Integer.valueOf(jwHWK())), str2, str, Long.valueOf(j11));
            if (str.equals(eLbhX59K().yiLiUsMh())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e10) {
            e = e10;
            dUI84().gA0EO().aXYSYCVY("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e11) {
            e = e11;
            dUI84().gA0EO().aXYSYCVY("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final boolean e13FQ6(String str, String[] strArr, String str2) {
        return ajI4U(str, strArr, null, str2);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final Bundle eTQUrp(Uri uri, boolean z10) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter(p497q7.SFMiYa.GCLID);
                queryParameter5 = z10 ? uri.getQueryParameter("gbraid") : null;
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && ((!z10 || TextUtils.isEmpty(queryParameter5)) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString(p497q7.SFMiYa.GCLID, queryParameter4);
            }
            if (z10 && !TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (z10 && !TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e10) {
            dUI84().d3penA().aXYSYCVY("Install referrer url isn't a hierarchical URI", e10);
            return null;
        }
    }

    public final SecureRandom elpzZmY() {
        q1ORKN();
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new SecureRandom();
        }
        return this.eLbhX59K;
    }

    public final void f4bPf(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            dUI84().d3penA().aXYSYCVY("Params already contained engagement", Long.valueOf(j11));
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final zzbh fk0tr(String str, String str2, Bundle bundle, String str3, long j10, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (oyaOvpOs(str2) != 0) {
            dUI84().gA0EO().aXYSYCVY("Invalid conditional property event name", ivfTYNl().dUI84(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleJdF33N = jdF33N(str, str2, bundle2, an89d.W7Cnq5.aXYSYCVY("_o"), true);
        if (z10) {
            bundleJdF33N = wtGiK9b(bundleJdF33N, str);
        }
        f5zilcb.VVpVRy.uTIfLNK0(bundleJdF33N);
        return new zzbh(str2, new zzbc(bundleJdF33N), str3, j10);
    }

    public final void gOqrBax(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning bundle list to wrapper", e10);
        }
    }

    public final boolean gbFHS2(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (tV9jQB5(str)) {
                return true;
            }
            if (this.eszJ2B0a.mTWLV()) {
                dUI84().fk0tr().aXYSYCVY("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", O4dWSEah.oyaOvpOs(str));
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.eszJ2B0a.mTWLV()) {
                dUI84().fk0tr().eszJ2B0a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (tV9jQB5(str2)) {
            return true;
        }
        dUI84().fk0tr().aXYSYCVY("Invalid admob_app_id. Analytics disabled.", O4dWSEah.oyaOvpOs(str2));
        return false;
    }

    public final long h50zL1N() {
        long andIncrement;
        long j10;
        if (this.zDWsfFRp.get() != 0) {
            synchronized (this.zDWsfFRp) {
                this.zDWsfFRp.compareAndSet(-1L, 1L);
                andIncrement = this.zDWsfFRp.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.zDWsfFRp) {
            long jNextLong = new Random(System.nanoTime() ^ zzb().currentTimeMillis()).nextLong();
            int i10 = this.ivfTYNl + 1;
            this.ivfTYNl = i10;
            j10 = jNextLong + ((long) i10);
        }
        return j10;
    }

    public final int iQPti(String str) {
        if (!asrpyB("user property", str)) {
            return 6;
        }
        if (e13FQ6("user property", EIrKRl7y.eszJ2B0a, str)) {
            return !oFBLnx7("user property", 24, str) ? 6 : 0;
        }
        return 15;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.IoNC2g6m
    public final boolean jAM6dcNA() {
        return true;
    }

    public final void jNLC3lHE(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning byte array to wrapper", e10);
        }
    }

    public final boolean jQ1un5PA() {
        try {
            zza().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final Bundle jdF33N(String str, String str2, Bundle bundle, List list, boolean z10) {
        int iRD35B;
        boolean zQCP0O = qCP0O(str2, GYgUjW6.zDWsfFRp);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iCeTXybVl = eLbhX59K().ceTXybVl();
        int i10 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                iRD35B = !z10 ? rD35B(str3) : 0;
                if (iRD35B == 0) {
                    iRD35B = oZuW0(str3);
                }
            } else {
                iRD35B = 0;
            }
            if (iRD35B != 0) {
                d3penA(bundle2, iRD35B, str3, iRD35B == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iBsO5Vo = bsO5Vo(str, str2, str3, bundle.get(str3), bundle2, list, z10, zQCP0O);
                if (iBsO5Vo == 17) {
                    d3penA(bundle2, iBsO5Vo, str3, Boolean.FALSE);
                } else if (iBsO5Vo != 0 && !"_ev".equals(str3)) {
                    d3penA(bundle2, iBsO5Vo, iBsO5Vo == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (o2Yc6s8(str3) && (i10 = i10 + 1) > iCeTXybVl) {
                    dUI84().fk0tr().eLbhX59K("Event can't contain more than " + iCeTXybVl + " params", ivfTYNl().eLbhX59K(str2), ivfTYNl().eszJ2B0a(bundle));
                    ax4dV(bundle2, 5);
                    bundle2.remove(str3);
                }
            }
        }
        return bundle2;
    }

    public final int jwHWK() {
        if (this.oZ7qYn == null) {
            this.oZ7qYn = Integer.valueOf(uchv3v.XbU7b.oZ7qYn().aXYSYCVY(zza()) / 1000);
        }
        return this.oZ7qYn.intValue();
    }

    public final void kOOHmYh(String str, String str2, String str3, Bundle bundle, List list, boolean z10) {
        int iRD35B;
        int iBsO5Vo;
        if (bundle == null) {
            return;
        }
        int iEImdmIyv = eLbhX59K().eImdmIyv();
        int i10 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str4)) {
                iRD35B = !z10 ? rD35B(str4) : 0;
                if (iRD35B == 0) {
                    iRD35B = oZuW0(str4);
                }
            } else {
                iRD35B = 0;
            }
            if (iRD35B != 0) {
                d3penA(bundle, iRD35B, str4, iRD35B == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (baBvqf(bundle.get(str4))) {
                    dUI84().f4bPf().zDWsfFRp("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iBsO5Vo = 22;
                } else {
                    iBsO5Vo = bsO5Vo(str, str2, str4, bundle.get(str4), bundle, list, z10, false);
                }
                if (iBsO5Vo != 0 && !"_ev".equals(str4)) {
                    d3penA(bundle, iBsO5Vo, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (o2Yc6s8(str4) && !qCP0O(str4, L6ItbIS.zDWsfFRp)) {
                    i10++;
                    if (!akPTh9t(231100000, true)) {
                        dUI84().fk0tr().eLbhX59K("Item array not supported on client's version of Google Play Services (Android Only)", ivfTYNl().eLbhX59K(str2), ivfTYNl().eszJ2B0a(bundle));
                        ax4dV(bundle, 23);
                        bundle.remove(str4);
                    } else if (i10 > iEImdmIyv) {
                        if (Rm1daV.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.gGesuy64)) {
                            dUI84().fk0tr().eLbhX59K("Item can't contain more than " + iEImdmIyv + " item-scoped custom params", ivfTYNl().eLbhX59K(str2), ivfTYNl().eszJ2B0a(bundle));
                            ax4dV(bundle, 28);
                            bundle.remove(str4);
                        } else {
                            dUI84().fk0tr().eLbhX59K("Item cannot contain custom parameters", ivfTYNl().eLbhX59K(str2), ivfTYNl().eszJ2B0a(bundle));
                            ax4dV(bundle, 23);
                            bundle.remove(str4);
                        }
                    }
                }
            }
        }
    }

    public final void m7KrVcu(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning int value to wrapper", e10);
        }
    }

    public final void myMyVU(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                oZ7qYn().sgXstV(bundle, str, bundle2.get(str));
            }
        }
    }

    public final int n84TFkA9(String str, Object obj) {
        return "_ldl".equals(str) ? supclA("user property referrer", str, pwNLHN6(str), obj) : supclA("user property", str, pwNLHN6(str), obj) ? 0 : 7;
    }

    public final boolean nZaGFW(String str, String str2) {
        if (Sl9a6Nc.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.u4hrVG5i) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return eLbhX59K().hOK23P5().equals(str);
    }

    public final boolean oFBLnx7(String str, int i10, String str2) {
        if (str2 == null) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        dUI84().fk0tr().zDWsfFRp("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    public final int oZuW0(String str) {
        if (!asrpyB("event param", str)) {
            return 3;
        }
        if (e13FQ6("event param", null, str)) {
            return !oFBLnx7("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final int oyaOvpOs(String str) {
        if (!asrpyB(GAUtil.EVENT, str)) {
            return 2;
        }
        if (ajI4U(GAUtil.EVENT, GYgUjW6.eszJ2B0a, GYgUjW6.aXYSYCVY, str)) {
            return !oFBLnx7(GAUtil.EVENT, 40, str) ? 2 : 0;
        }
        return 13;
    }

    public final long pfHToxF() {
        long j10;
        q1ORKN();
        if (!pv6OM(this.eszJ2B0a.mK94T().jdF33N())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j10 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j10 = 8;
        } else {
            j10 = pIeOLUO0() < ((Integer) Qq2TyU2J.kOOHmYh.eszJ2B0a(null)).intValue() ? 16L : 0L;
        }
        if (!rE2D9ww("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j10 |= 2;
        }
        if (j10 == 0 && !k85yoboL()) {
            j10 |= 64;
        }
        if (j10 == 0) {
            return 1L;
        }
        return j10;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    public final Object rCZ0V(String str, Object obj) {
        if ("_ev".equals(str)) {
            return z3luKc(eLbhX59K().c1pvtY(null, false), obj, true, true, null);
        }
        return z3luKc(r5PETn(str) ? eLbhX59K().c1pvtY(null, false) : eLbhX59K().mTWLV(null, false), obj, false, true, null);
    }

    public final int rD35B(String str) {
        if (!sgCXktTD("event param", str)) {
            return 3;
        }
        if (e13FQ6("event param", null, str)) {
            return !oFBLnx7("event param", 40, str) ? 3 : 0;
        }
        return 14;
    }

    public final boolean rE2D9ww(String str) {
        q1ORKN();
        if (d3ujkzn.LNd998w.eszJ2B0a(zza()).eszJ2B0a(str) == 0) {
            return true;
        }
        dUI84().jdF33N().aXYSYCVY("Permission not granted", str);
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void rrOpSI(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning long value to wrapper", e10);
        }
    }

    public final int rtsRj(int i10) {
        return uchv3v.XbU7b.oZ7qYn().zPJpxWz(zza(), 12451000);
    }

    public final boolean rxiMtKDl() {
        q1ORKN();
        return pfHToxF() == 1;
    }

    public final boolean sgCXktTD(String str, String str2) {
        if (str2 == null) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            dUI84().fk0tr().aXYSYCVY("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            dUI84().fk0tr().eLbhX59K("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                dUI84().fk0tr().eLbhX59K("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final void sgXstV(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            dUI84().f4bPf().eLbhX59K("Not putting event parameter. Invalid value type. name, type", ivfTYNl().osx7Pl0E(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final boolean supclA(String str, String str2, int i10, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i10) {
                dUI84().f4bPf().zDWsfFRp("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final String sxIF4R1() {
        byte[] bArr = new byte[16];
        elpzZmY().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Object u4hrVG5i(String str, Object obj) {
        return "_ldl".equals(str) ? z3luKc(pwNLHN6(str), obj, true, false, null) : z3luKc(pwNLHN6(str), obj, false, false, null);
    }

    @Override // bcbyb2.IoNC2g6m
    public final void uTIfLNK0() {
        q1ORKN();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                dUI84().d3penA().eszJ2B0a("Utils falling back to Random for random id");
            }
        }
        this.zDWsfFRp.set(jNextLong);
    }

    public final void wZvYQ(Parcelable[] parcelableArr, int i10, boolean z10) {
        f5zilcb.VVpVRy.uTIfLNK0(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (o2Yc6s8(str) && !qCP0O(str, L6ItbIS.zDWsfFRp) && (i11 = i11 + 1) > i10) {
                    if (z10) {
                        dUI84().fk0tr().eLbhX59K("Param can't contain more than " + i10 + " item-scoped custom parameters", ivfTYNl().osx7Pl0E(str), ivfTYNl().eszJ2B0a(bundle));
                        ax4dV(bundle, 28);
                    } else {
                        dUI84().fk0tr().eLbhX59K("Param cannot contain item-scoped custom parameters", ivfTYNl().osx7Pl0E(str), ivfTYNl().eszJ2B0a(bundle));
                        ax4dV(bundle, 23);
                    }
                    bundle.remove(str);
                }
            }
        }
    }

    public final Bundle wtGiK9b(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objRCZ0V = rCZ0V(str2, bundle.get(str2));
                if (objRCZ0V == null) {
                    dUI84().f4bPf().aXYSYCVY("Param value can't be null", ivfTYNl().osx7Pl0E(str2));
                } else {
                    sgXstV(bundle2, str2, objRCZ0V);
                }
            }
        }
        return bundle2;
    }

    public final androidx.privacysandbox.ads.adservices.java.measurement.MY3jR xAepMXB() {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = androidx.privacysandbox.ads.adservices.java.measurement.MY3jR.eszJ2B0a(zza());
        }
        return this.osx7Pl0E;
    }

    public final void ydGaB1bU(H2DWl h2DWl, int i10) {
        int i11 = 0;
        for (String str : new TreeSet(h2DWl.zDWsfFRp.keySet())) {
            if (o2Yc6s8(str) && (i11 = i11 + 1) > i10) {
                dUI84().fk0tr().eLbhX59K("Event can't contain more than " + i10 + " params", ivfTYNl().eLbhX59K(h2DWl.eszJ2B0a), ivfTYNl().eszJ2B0a(h2DWl.zDWsfFRp));
                ax4dV(h2DWl.zDWsfFRp, 5);
                h2DWl.zDWsfFRp.remove(str);
            }
        }
    }

    public final void yiLiUsMh(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Error returning string value to wrapper", e10);
        }
    }

    public final Object z3luKc(int i10, Object obj, boolean z10, boolean z11, String str) {
        Bundle bundleWtGiK9b;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return egsKh(String.valueOf(obj), i10, z10);
        }
        if (!z11 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if ((parcelable instanceof Bundle) && (bundleWtGiK9b = wtGiK9b((Bundle) parcelable, null)) != null && !bundleWtGiK9b.isEmpty()) {
                arrayList.add(bundleWtGiK9b);
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    public final boolean zgyCN88q(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoIvfTYNl = d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl(str, 64);
            if (packageInfoIvfTYNl == null || (signatureArr = packageInfoIvfTYNl.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            dUI84().gA0EO().aXYSYCVY("Package name not found", e10);
            return true;
        } catch (CertificateException e11) {
            dUI84().gA0EO().aXYSYCVY("Error obtaining certificate", e11);
            return true;
        }
    }

    public final boolean zlPyDfl(String str, double d10) {
        try {
            SharedPreferences.Editor editorEdit = zza().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d10));
            return editorEdit.commit();
        } catch (RuntimeException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to persist Deferred Deep Link. exception", e10);
            return false;
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }

    public final void hOK23P5(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, Bundle bundle) {
        try {
            mkXy0K3.zPJpxWz(bundle);
        } catch (RemoteException e10) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY(unxpZGuGQEiNMG.RUwMGlfkXbM, e10);
        }
    }
}
