package net.one97.paytm.pluginupi.common.utils.filedownload;

import android.content.Context;
import androidx.work.LksRT6;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.PPSLiteProcessingAnimModel;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final String aXYSYCVY = "https://pwebassets.paytm.com/ocl-upi/upi/images/banner/scan_education.png";
    public static final String eLbhX59K = "https://pwebassets.paytm.com/ocl-upi/upi/images/banner/invite_banner.png";
    public static final String zDWsfFRp = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success_white_bg.json";
    public static final String ivfTYNl = "https://pwebassets.paytm.com/ocl-upi/upi/files/upi_invite_and_earn.json";
    public static final String osx7Pl0E = "mt";
    public static final String dUI84 = BankPPSFileDownloadUtils.TAG;
    public static final String oZ7qYn = "urlArray";
    public static final String rjljd6i = ".wav";
    public static final String zPJpxWz = ".riv";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String liteSuccessTickAnimation;
            String liteLoopingAnimation;
            String liteInAnimation;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            O0DWnU.eszJ2B0a("FileDownload", "StartDownload");
            Context context = this.$context;
            if (context != null) {
                JQAVH jqavh = JQAVH.eszJ2B0a;
                if (!jqavh.qLLw0g(context)) {
                    ArrayList arrayList = new ArrayList();
                    String strSxIF4R1 = UpiGTMLoader.pv6OM().sxIF4R1();
                    O0DWnU.eszJ2B0a("FileDownload", "lottieThinUrl = " + strSxIF4R1);
                    if (strSxIF4R1 != null && !StringsKt.isBlank(strSxIF4R1) && !jqavh.eLbhX59K(context, strSxIF4R1)) {
                        arrayList.add(strSxIF4R1);
                    }
                    String strTV9jQB5 = UpiGTMLoader.pv6OM().tV9jQB5();
                    O0DWnU.eszJ2B0a("FileDownload", "lottieThickUrl = " + strTV9jQB5);
                    if (strTV9jQB5 != null && !StringsKt.isBlank(strTV9jQB5) && !jqavh.eLbhX59K(context, strTV9jQB5)) {
                        arrayList.add(strTV9jQB5);
                    }
                    String strP5ixf7A = UpiGTMLoader.pv6OM().p5ixf7A();
                    O0DWnU.eszJ2B0a("FileDownload", "postPaymentSdkPaymentSuccessAudioFileUrl = " + strP5ixf7A);
                    if (strP5ixf7A != null && !StringsKt.isBlank(strP5ixf7A) && !jqavh.eLbhX59K(context, strP5ixf7A)) {
                        arrayList.add(strP5ixf7A);
                    }
                    String strT6NhO2 = UpiGTMLoader.pv6OM().t6NhO2();
                    O0DWnU.eszJ2B0a("FileDownload", "postPaymentSdkPaymentSuccessGreenTickUrl = " + strT6NhO2);
                    if (strT6NhO2 != null && !StringsKt.isBlank(strT6NhO2) && !jqavh.eLbhX59K(context, strT6NhO2)) {
                        arrayList.add(strT6NhO2);
                    }
                    String strBbHLTg0 = UpiGTMLoader.pv6OM().bbHLTg0();
                    O0DWnU.eszJ2B0a("FileDownload", "postPaymentSdkPaymentSuccessGreenTickUrlV2 = " + strBbHLTg0);
                    if (strBbHLTg0 != null && !StringsKt.isBlank(strBbHLTg0) && !jqavh.eLbhX59K(context, strBbHLTg0)) {
                        arrayList.add(strBbHLTg0);
                    }
                    String strPYrsb = UpiGTMLoader.pv6OM().pYrsb();
                    O0DWnU.eszJ2B0a("FileDownload", "postPaymentSdkPaymentSuccessFullScreenAnimUrl = " + strPYrsb);
                    if (strPYrsb != null && !StringsKt.isBlank(strPYrsb) && !jqavh.eLbhX59K(context, strPYrsb)) {
                        arrayList.add(strPYrsb);
                    }
                    String strKHUok5hr = UpiGTMLoader.pv6OM().kHUok5hr();
                    O0DWnU.eszJ2B0a("FileDownload", "postTxnProcessingBottomThemeUrl = " + strKHUok5hr);
                    if (strKHUok5hr != null && !StringsKt.isBlank(strKHUok5hr) && !jqavh.eLbhX59K(context, strKHUok5hr)) {
                        arrayList.add(strKHUok5hr);
                    }
                    String strH50zL1N = UpiGTMLoader.pv6OM().h50zL1N();
                    O0DWnU.eszJ2B0a("FileDownload", "postTxnProcessingBottomThemeUrl = " + strH50zL1N);
                    if (strH50zL1N != null && !StringsKt.isBlank(strH50zL1N) && !jqavh.eLbhX59K(context, strH50zL1N)) {
                        arrayList.add(strH50zL1N);
                    }
                    UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                    Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
                    Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
                    PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax = upiUtilsKT.gOqrBax(boolE13FQ6.booleanValue());
                    if (pPSLiteProcessingAnimModelGOqrBax != null && (liteInAnimation = pPSLiteProcessingAnimModelGOqrBax.getLiteInAnimation()) != null) {
                        O0DWnU.eszJ2B0a("FileDownload", "getLiteProcessingInAnimUrl = " + liteInAnimation);
                        if (!StringsKt.isBlank(liteInAnimation) && !jqavh.eLbhX59K(context, liteInAnimation)) {
                            arrayList.add(liteInAnimation);
                        }
                    }
                    Boolean boolE13FQ7 = p497q7.LNd998w.e13FQ6();
                    Intrinsics.checkNotNullExpressionValue(boolE13FQ7, "isUltraModeEnabled(...)");
                    PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax2 = upiUtilsKT.gOqrBax(boolE13FQ7.booleanValue());
                    if (pPSLiteProcessingAnimModelGOqrBax2 != null && (liteLoopingAnimation = pPSLiteProcessingAnimModelGOqrBax2.getLiteLoopingAnimation()) != null) {
                        O0DWnU.eszJ2B0a("FileDownload", "getLiteProcessingLoopingAnimUrl = " + liteLoopingAnimation);
                        if (!StringsKt.isBlank(liteLoopingAnimation) && !jqavh.eLbhX59K(context, liteLoopingAnimation)) {
                            arrayList.add(liteLoopingAnimation);
                        }
                    }
                    Boolean boolE13FQ8 = p497q7.LNd998w.e13FQ6();
                    Intrinsics.checkNotNullExpressionValue(boolE13FQ8, "isUltraModeEnabled(...)");
                    PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax3 = upiUtilsKT.gOqrBax(boolE13FQ8.booleanValue());
                    if (pPSLiteProcessingAnimModelGOqrBax3 != null && (liteSuccessTickAnimation = pPSLiteProcessingAnimModelGOqrBax3.getLiteSuccessTickAnimation()) != null) {
                        O0DWnU.eszJ2B0a("FileDownload", "getLiteProcessingSuccessTickAnimUrl = " + liteSuccessTickAnimation);
                        if (!StringsKt.isBlank(liteSuccessTickAnimation) && !jqavh.eLbhX59K(context, liteSuccessTickAnimation)) {
                            arrayList.add(liteSuccessTickAnimation);
                        }
                    }
                    String strRCZ0V = UpiGTMLoader.pv6OM().rCZ0V();
                    O0DWnU.eszJ2B0a("FileDownload", "goldCoinBannerUrl = " + strRCZ0V);
                    if (strRCZ0V != null && !StringsKt.isBlank(strRCZ0V) && !jqavh.eLbhX59K(context, strRCZ0V)) {
                        arrayList.add(strRCZ0V);
                    }
                    O0DWnU.eszJ2B0a("FileDownload", "startDownload url list = " + arrayList);
                    if (!arrayList.isEmpty()) {
                        jqavh.uYRSwDm(arrayList, context);
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String dUI84(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (context == null) {
            return "";
        }
        File fileIvfTYNl = eszJ2B0a.ivfTYNl(context, url);
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileIvfTYNl));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean eLbhX59K(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        File file = new File(context.getDir(osx7Pl0E, 0).getAbsolutePath());
        if (!file.exists()) {
            file.mkdir();
            return false;
        }
        File file2 = new File(osx7Pl0E(context, url));
        boolean z10 = file2.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN) > 0;
        O0DWnU.eszJ2B0a("FileDownload", "fileExists url " + url + " isValidFile " + z10);
        return file2.exists() && z10;
    }

    public final File ivfTYNl(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(osx7Pl0E(context, name));
    }

    public final String oZ7qYn() {
        return oZ7qYn;
    }

    public final String osx7Pl0E(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        List listSplit$default = StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(listSplit$default.size() - 1);
        return context.getDir(osx7Pl0E, 0).getAbsolutePath() + "/" + str;
    }

    public final void q1ORKN(String url, Context context, String stringResponse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stringResponse, "stringResponse");
        try {
            O0DWnU.eszJ2B0a("FileDownload", "saveJsonFile url " + url + "  stringResponse " + stringResponse);
            File file = new File(osx7Pl0E(context, url));
            if (!file.exists()) {
                file.createNewFile();
            }
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.append((CharSequence) stringResponse);
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            O0DWnU.eszJ2B0a("FileDownload", "saveJsonFile url " + url + " Exception " + e10.getMessage());
        }
    }

    public final boolean qLLw0g(Context context) {
        boolean z10 = false;
        try {
            Object obj = com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).qLLw0g(dUI84).get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ArrayList<androidx.work.QLaNltKD> arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (((androidx.work.QLaNltKD) obj2).eLbhX59K() != androidx.work.QLaNltKD.RFQ3AA8.SUCCEEDED) {
                    arrayList.add(obj2);
                }
            }
            while (true) {
                boolean z11 = false;
                for (androidx.work.QLaNltKD qLaNltKD : arrayList) {
                    try {
                        if (!z11) {
                            if (androidx.work.QLaNltKD.RFQ3AA8.RUNNING == qLaNltKD.eLbhX59K() || androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED == qLaNltKD.eLbhX59K()) {
                                z11 = true;
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        z10 = z11;
                        O0DWnU.eszJ2B0a(dUI84, e.getMessage());
                        return z10;
                    }
                }
                return z11;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final String rjljd6i() {
        return zPJpxWz;
    }

    public final void uTIfLNK0(Context context) {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, null), 3, null);
    }

    public final void uYRSwDm(ArrayList arrayList, Context context) {
        int size = arrayList.size();
        String[] strArr = new String[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = "";
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            strArr[i10] = (String) next;
            i10++;
        }
        com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.FILE_DOWNLOAD, p345l7.MY3jR.KEEP, new p437o7.MY3jR.C2138MY3jR(UpiPluginFilesDownloadWorker.class).uYRSwDm(new androidx.work.N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).rJCQt16(new androidx.work.XbU7b.MY3jR().uTIfLNK0(oZ7qYn, strArr).eszJ2B0a()).eszJ2B0a(dUI84).aXYSYCVY());
    }

    public final String zDWsfFRp() {
        return rjljd6i;
    }

    public final String zPJpxWz() {
        return aXYSYCVY;
    }
}
