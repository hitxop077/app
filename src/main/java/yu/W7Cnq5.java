package yu;

import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W7Cnq5(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new W7Cnq5(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String sourceDir = NVYHbAY.yDLVZ().getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            String strRemoveSuffix = StringsKt.removeSuffix(sourceDir, (CharSequence) "/base.apk");
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String packageName = NVYHbAY.yDLVZ().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String readProcMaps = nativeInteractor.getReadProcMaps(packageName, strRemoveSuffix);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            Iterator<T> it2 = StringsKt.lines(readProcMaps).iterator();
            while (it2.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it2.next(), new String[]{"|"}, false, 2, 2, (Object) null);
                if (listSplit$default.size() == 2) {
                    List listEmptyList = ((CharSequence) listSplit$default.get(1)).length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, false, 0, 6, (Object) null);
                    String str = (String) listSplit$default.get(0);
                    int iHashCode = str.hashCode();
                    if (iHashCode != 2652) {
                        if (iHashCode != 65020) {
                            if (iHashCode == 67575 && str.equals("DEX")) {
                                linkedHashSet3.addAll(listEmptyList);
                            }
                        } else if (str.equals("APK")) {
                            linkedHashSet2.addAll(listEmptyList);
                        }
                    } else if (str.equals("SO")) {
                        linkedHashSet.addAll(listEmptyList);
                    }
                }
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            linkedHashSet2.toString();
            logUtil.getClass();
            if (!linkedHashSet2.isEmpty()) {
                for (String str2 : linkedHashSet2) {
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    Triple tripleEszJ2B0a = RFQ3AA8.eszJ2B0a(NVYHbAY.yDLVZ(), str2);
                    if (Intrinsics.areEqual(tripleEszJ2B0a.getFirst(), NVYHbAY.yDLVZ().getPackageName())) {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        tripleEszJ2B0a.toString();
                        logUtil2.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Rule rule = this.ihueSqAL;
                        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                        Ncz6mJ.xAepMXB(rule, linkedHashSet2 + "|" + ANa7XE.asrpyB(this.zhrt) + "|" + tripleEszJ2B0a + "|" + strRemoveSuffix);
                        return Unit.INSTANCE;
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 30) {
                ArrayList arrayList = new ArrayList();
                ZipFile zipFile = new ZipFile(new File(this.zhrt.getPackageManager().getApplicationInfo(this.zhrt.getPackageName(), 0).sourceDir));
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (StringsKt.endsWith$default(zipEntryNextElement.getName().toString(), ".dex", false, 2, (Object) null) && !arrayList.contains(zipEntryNextElement.getName())) {
                            arrayList.add(zipEntryNextElement.getName());
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipFile, null);
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    arrayList.size();
                    logUtil3.getClass();
                    linkedHashSet3.toString();
                    int size = arrayList.size() + 1;
                    Rule rule2 = this.ihueSqAL;
                    Context context = this.zhrt;
                    Iterator it3 = linkedHashSet3.iterator();
                    while (it3.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) String.valueOf(size), false, 2, (Object) null)) {
                            LogUtil.INSTANCE.getClass();
                            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.xAepMXB(rule2, linkedHashSet3 + "|" + ANa7XE.asrpyB(context) + "DexCount form .apk " + size);
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(zipFile, th2);
                        throw th3;
                    }
                }
            }
            LogUtil logUtil4 = LogUtil.INSTANCE;
            linkedHashSet.toString();
            logUtil4.getClass();
            if (linkedHashSet.isEmpty()) {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
            } else {
                linkedHashSet.toString();
                Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                Rule rule3 = this.ihueSqAL;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                Ncz6mJ.xAepMXB(rule3, linkedHashSet + "|" + ANa7XE.asrpyB(this.zhrt));
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PathChecker", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
