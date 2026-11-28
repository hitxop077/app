package yu;

import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import xu.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH extends SuspendLambda implements Function2 {
    public final /* synthetic */ Activity ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(Activity activity, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = activity;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JQAVH(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JQAVH(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(NativeInteractor.INSTANCE.getopenAtINApp(this.ihueSqAL.getPackageResourcePath()));
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(parcelFileDescriptorAdoptFd.getFileDescriptor()));
                        while (true) {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                Intrinsics.checkNotNull(nextEntry);
                                String strELbhX59K = JmXmcSi.eLbhX59K(nextEntry.getLastModifiedTime().toMillis());
                                String name = nextEntry.getName();
                                if (name != null && name.length() != 0) {
                                    String name2 = nextEntry.getName();
                                    Intrinsics.checkNotNull(name2);
                                    map.put(name2, strELbhX59K);
                                }
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(zipInputStream, th2);
                                    throw th3;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(parcelFileDescriptorAdoptFd, th);
                                throw th4;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        CloseableKt.closeFinally(parcelFileDescriptorAdoptFd, null);
                        ZipFile zipFile = new ZipFile(new File(this.ihueSqAL.getPackageManager().getApplicationInfo(this.ihueSqAL.getPackageName(), 0).sourceDir));
                        try {
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                            while (enumerationEntries.hasMoreElements()) {
                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                String name3 = zipEntryNextElement.getName();
                                Intrinsics.checkNotNull(zipEntryNextElement);
                                String strELbhX59K2 = JmXmcSi.eLbhX59K(zipEntryNextElement.getLastModifiedTime().toMillis());
                                if (name3 != null && name3.length() != 0) {
                                    Intrinsics.checkNotNull(name3);
                                    map2.put(name3, strELbhX59K2);
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(zipFile, null);
                            Set setKeySet = map.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : setKeySet) {
                                String str = (String) obj2;
                                Intrinsics.checkNotNull(str);
                                if (StringsKt.endsWith$default(str, ".dex", false, 2, (Object) null)) {
                                    arrayList.add(obj2);
                                }
                            }
                            Set setKeySet2 = map.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : setKeySet2) {
                                String str2 = (String) obj3;
                                Intrinsics.checkNotNull(str2);
                                if (StringsKt.endsWith$default(str2, ".so", false, 2, (Object) null)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            Set setKeySet3 = map2.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : setKeySet3) {
                                String str3 = (String) obj4;
                                Intrinsics.checkNotNull(str3);
                                if (StringsKt.endsWith$default(str3, ".dex", false, 2, (Object) null)) {
                                    arrayList3.add(obj4);
                                }
                            }
                            Set setKeySet4 = map2.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet4, "<get-keys>(...)");
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj5 : setKeySet4) {
                                String str4 = (String) obj5;
                                Intrinsics.checkNotNull(str4);
                                if (StringsKt.endsWith$default(str4, ".so", false, 2, (Object) null)) {
                                    arrayList4.add(obj5);
                                }
                            }
                            boolean z11 = arrayList.size() != arrayList3.size();
                            boolean z12 = arrayList2.size() != arrayList4.size();
                            if (arrayList.isEmpty() || arrayList3.isEmpty() || arrayList2.isEmpty() || arrayList4.isEmpty()) {
                                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                            } else {
                                LogUtil logUtil = LogUtil.INSTANCE;
                                arrayList.size();
                                arrayList3.size();
                                logUtil.getClass();
                                arrayList2.size();
                                arrayList4.size();
                                if (z11 || z12) {
                                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                                    Rule rule = this.zhrt;
                                    String string = map.toString();
                                    ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                                    Ncz6mJ.xAepMXB(rule, string + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ()));
                                } else {
                                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                                    Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                                }
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(zipFile, th5);
                                throw th6;
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                } catch (ZipException e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "PathChecker", e10.toString(), null, 4, null);
                    Set setKeySet5 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet5, "<get-keys>(...)");
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : setKeySet5) {
                        String str5 = (String) obj6;
                        Intrinsics.checkNotNull(str5);
                        if (StringsKt.endsWith$default(str5, ".dex", false, 2, (Object) null)) {
                            arrayList5.add(obj6);
                        }
                    }
                    Set setKeySet6 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet6, "<get-keys>(...)");
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : setKeySet6) {
                        String str6 = (String) obj7;
                        Intrinsics.checkNotNull(str6);
                        if (StringsKt.endsWith$default(str6, ".so", false, 2, (Object) null)) {
                            arrayList6.add(obj7);
                        }
                    }
                    Set setKeySet7 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet7, "<get-keys>(...)");
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj8 : setKeySet7) {
                        String str7 = (String) obj8;
                        Intrinsics.checkNotNull(str7);
                        if (StringsKt.endsWith$default(str7, ".dex", false, 2, (Object) null)) {
                            arrayList7.add(obj8);
                        }
                    }
                    Set setKeySet8 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet8, "<get-keys>(...)");
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj9 : setKeySet8) {
                        String str8 = (String) obj9;
                        Intrinsics.checkNotNull(str8);
                        if (StringsKt.endsWith$default(str8, ".so", false, 2, (Object) null)) {
                            arrayList8.add(obj9);
                        }
                    }
                    boolean z13 = arrayList5.size() != arrayList7.size();
                    z10 = arrayList6.size() != arrayList8.size();
                    if (arrayList5.isEmpty() || arrayList7.isEmpty() || arrayList6.isEmpty() || arrayList8.isEmpty()) {
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                    } else {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        arrayList5.size();
                        arrayList7.size();
                        logUtil2.getClass();
                        arrayList6.size();
                        arrayList8.size();
                        if (z13 || z10) {
                            Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                            Rule rule2 = this.zhrt;
                            String string2 = map.toString();
                            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                            Ncz6mJ.xAepMXB(rule2, string2 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ()));
                        } else {
                            Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                        }
                    }
                } catch (Exception e11) {
                    LogUtil.INSTANCE.error("PathChecker", e11.toString(), e11);
                    Set setKeySet9 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet9, "<get-keys>(...)");
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj10 : setKeySet9) {
                        String str9 = (String) obj10;
                        Intrinsics.checkNotNull(str9);
                        if (StringsKt.endsWith$default(str9, ".dex", false, 2, (Object) null)) {
                            arrayList9.add(obj10);
                        }
                    }
                    Set setKeySet10 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet10, "<get-keys>(...)");
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj11 : setKeySet10) {
                        String str10 = (String) obj11;
                        Intrinsics.checkNotNull(str10);
                        if (StringsKt.endsWith$default(str10, ".so", false, 2, (Object) null)) {
                            arrayList10.add(obj11);
                        }
                    }
                    Set setKeySet11 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet11, "<get-keys>(...)");
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj12 : setKeySet11) {
                        String str11 = (String) obj12;
                        Intrinsics.checkNotNull(str11);
                        if (StringsKt.endsWith$default(str11, ".dex", false, 2, (Object) null)) {
                            arrayList11.add(obj12);
                        }
                    }
                    Set setKeySet12 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet12, "<get-keys>(...)");
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj13 : setKeySet12) {
                        String str12 = (String) obj13;
                        Intrinsics.checkNotNull(str12);
                        if (StringsKt.endsWith$default(str12, ".so", false, 2, (Object) null)) {
                            arrayList12.add(obj13);
                        }
                    }
                    boolean z14 = arrayList9.size() != arrayList11.size();
                    z10 = arrayList10.size() != arrayList12.size();
                    if (arrayList9.isEmpty() || arrayList11.isEmpty() || arrayList10.isEmpty() || arrayList12.isEmpty()) {
                        Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                    } else {
                        LogUtil logUtil3 = LogUtil.INSTANCE;
                        arrayList9.size();
                        arrayList11.size();
                        logUtil3.getClass();
                        arrayList10.size();
                        arrayList12.size();
                        if (z14 || z10) {
                            Ncz6mJ ncz6mJ8 = Ncz6mJ.eszJ2B0a;
                            Rule rule3 = this.zhrt;
                            String string3 = map.toString();
                            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                            Ncz6mJ.xAepMXB(rule3, string3 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ()));
                        } else {
                            Ncz6mJ ncz6mJ9 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                        }
                    }
                }
            } catch (Throwable th8) {
                try {
                    Set setKeySet13 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet13, "<get-keys>(...)");
                    ArrayList arrayList13 = new ArrayList();
                    for (Object obj14 : setKeySet13) {
                        String str13 = (String) obj14;
                        Intrinsics.checkNotNull(str13);
                        if (StringsKt.endsWith$default(str13, ".dex", false, 2, (Object) null)) {
                            arrayList13.add(obj14);
                        }
                    }
                    Set setKeySet14 = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet14, "<get-keys>(...)");
                    ArrayList arrayList14 = new ArrayList();
                    for (Object obj15 : setKeySet14) {
                        String str14 = (String) obj15;
                        Intrinsics.checkNotNull(str14);
                        if (StringsKt.endsWith$default(str14, ".so", false, 2, (Object) null)) {
                            arrayList14.add(obj15);
                        }
                    }
                    Set setKeySet15 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet15, "<get-keys>(...)");
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj16 : setKeySet15) {
                        String str15 = (String) obj16;
                        Intrinsics.checkNotNull(str15);
                        HashMap map3 = map;
                        if (StringsKt.endsWith$default(str15, ".dex", false, 2, (Object) null)) {
                            arrayList15.add(obj16);
                        }
                        map = map3;
                    }
                    HashMap map4 = map;
                    Set setKeySet16 = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet16, "<get-keys>(...)");
                    ArrayList arrayList16 = new ArrayList();
                    for (Object obj17 : setKeySet16) {
                        String str16 = (String) obj17;
                        Intrinsics.checkNotNull(str16);
                        if (StringsKt.endsWith$default(str16, ".so", false, 2, (Object) null)) {
                            arrayList16.add(obj17);
                        }
                    }
                    boolean z15 = arrayList13.size() != arrayList15.size();
                    z10 = arrayList14.size() != arrayList16.size();
                    if (arrayList13.isEmpty() || arrayList15.isEmpty() || arrayList14.isEmpty() || arrayList16.isEmpty()) {
                        Ncz6mJ ncz6mJ10 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                        throw th8;
                    }
                    LogUtil logUtil4 = LogUtil.INSTANCE;
                    arrayList13.size();
                    arrayList15.size();
                    logUtil4.getClass();
                    arrayList14.size();
                    arrayList16.size();
                    if (!z15 && !z10) {
                        Ncz6mJ ncz6mJ11 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                        throw th8;
                    }
                    Ncz6mJ ncz6mJ12 = Ncz6mJ.eszJ2B0a;
                    Rule rule4 = this.zhrt;
                    String string4 = map4.toString();
                    ANa7XE aNa7XE4 = ANa7XE.eszJ2B0a;
                    NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
                    Ncz6mJ.xAepMXB(rule4, string4 + "|" + ANa7XE.asrpyB(NVYHbAY.yDLVZ()));
                    throw th8;
                } catch (Exception e12) {
                    LogUtil.error$default(LogUtil.INSTANCE, "PathChecker", e12.toString(), null, 4, null);
                    throw th8;
                }
            }
        } catch (Exception e13) {
            LogUtil.error$default(LogUtil.INSTANCE, "PathChecker", e13.toString(), null, 4, null);
        }
    }
}
