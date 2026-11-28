package T9;

import Z9.ANa7XE;
import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import tf9n8a5.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ AAnYcst zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(File file, AAnYcst aAnYcst, String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = file;
        this.zhrt = aAnYcst;
        this.yDLVZ = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W7Cnq5(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((W7Cnq5) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            ZipFile zipFile = new ZipFile(this.ihueSqAL);
            AAnYcst aAnYcst = this.zhrt;
            String str = this.yDLVZ;
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                int i10 = 0;
                for (Object obj2 : SequencesKt.filter(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)), HicDZW.ihueSqAL)) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ZipEntry zipEntry = (ZipEntry) obj2;
                    String name = zipEntry.getName();
                    long millis = zipEntry.getLastModifiedTime().toMillis();
                    Intrinsics.checkNotNull(name);
                    if (StringsKt.endsWith$default(name, ".dex", false, 2, (Object) null) || StringsKt.startsWith$default(name, "lib/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "AndroidManifest", false, 2, (Object) null)) {
                        aAnYcst.getClass();
                        Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(str);
                        if (date != null && millis > date.getTime()) {
                            LogUtil.INSTANCE.getClass();
                            String strRE2D9ww = ANa7XE.rE2D9ww();
                            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
                            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                            String packageName = NVYHbAY.yDLVZ().getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                            ArrayList arrayListEszJ2B0a = AAnYcst.eszJ2B0a(packageManager, packageName);
                            Intrinsics.checkNotNull(arrayListEszJ2B0a);
                            String strValueOf = String.valueOf(arrayListEszJ2B0a.get(0));
                            if (strRE2D9ww.length() == 0) {
                                StringsKt.reversed((CharSequence) "detcetorp").toString();
                                StringsKt.reversed((CharSequence) "830-e").toString();
                                Context context = NVYHbAY.yDLVZ();
                                Intrinsics.checkNotNullParameter(context, "context");
                                B7egvu.eszJ2B0a();
                            } else if (!StringsKt.contains$default((CharSequence) strRE2D9ww, (CharSequence) strValueOf, false, 2, (Object) null)) {
                                StringsKt.reversed((CharSequence) "detcetorp").toString();
                                StringsKt.reversed((CharSequence) "830-e").toString();
                                Context context2 = NVYHbAY.yDLVZ();
                                Intrinsics.checkNotNullParameter(context2, "context");
                                B7egvu.eszJ2B0a();
                            }
                        }
                    }
                    i10 = i11;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipFile, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(zipFile, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            this.zhrt.getClass();
            LogUtil.error$default(logUtil, "AppSignature", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
