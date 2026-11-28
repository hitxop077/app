package net.one97.paytm.passbook.utility;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class O0DWnU {
    public static final O0DWnU eszJ2B0a = new O0DWnU();
    public static final String aXYSYCVY = "pb";
    public static final String eLbhX59K = "PassbookFileDownload";

    public final void aXYSYCVY(Context context, String searchString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchString, "searchString");
        File file = new File(context.getDir(aXYSYCVY, 0).getAbsolutePath());
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            File file2 = null;
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.contains$default((CharSequence) name, (CharSequence) searchString, false, 2, (Object) null)) {
                        file2 = file3;
                        break;
                    }
                }
            }
            if (file2 != null) {
                file2.delete();
            }
        }
    }

    public final boolean eLbhX59K(Context context, String url, String appendFileFinderString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appendFileFinderString, "appendFileFinderString");
        File file = new File(context.getDir(aXYSYCVY, 0).getAbsolutePath());
        if (file.exists()) {
            File file2 = new File(ivfTYNl(context, url, appendFileFinderString));
            return file2.exists() && (((file2.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN)) > 0L ? 1 : ((file2.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN)) == 0L ? 0 : -1)) > 0);
        }
        file.mkdir();
        return false;
    }

    public final long eszJ2B0a(InputStream var0, OutputStream var1) {
        Intrinsics.checkNotNullParameter(var0, "var0");
        Intrinsics.checkNotNullParameter(var1, "var1");
        wodoxfe.HicDZW.dUI84(var0);
        wodoxfe.HicDZW.dUI84(var1);
        byte[] bArr = new byte[EmiUtil.EMI_PLAN_REQUEST_CODE];
        long j10 = 0;
        while (true) {
            int i10 = var0.read(bArr);
            if (i10 == -1) {
                return j10;
            }
            var1.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public final String ivfTYNl(Context context, String url, String appendFileFinderString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appendFileFinderString, "appendFileFinderString");
        List listSplit$default = StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
        String str = appendFileFinderString + "$$" + listSplit$default.get(listSplit$default.size() - 1);
        return context.getDir(aXYSYCVY, 0).getAbsolutePath() + "/" + str;
    }

    public final String zDWsfFRp(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        List listSplit$default = StringsKt.split$default((CharSequence) filePath, new String[]{"$$"}, false, 0, 6, (Object) null);
        return (String) listSplit$default.get(listSplit$default.size() - 1);
    }
}
