package Si;

import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.IMpOqqn;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public final String aXYSYCVY;
    public final Oi.MY3jR eszJ2B0a;

    public VVpVRy(Oi.MY3jR uiProvider, String str) {
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        this.eszJ2B0a = uiProvider;
        this.aXYSYCVY = str;
    }

    public final String aXYSYCVY() {
        String strD3penA = PhoenixCommonUtils.eszJ2B0a.d3penA();
        for (Map.Entry entry : IMpOqqn.eszJ2B0a.eszJ2B0a().entrySet()) {
            String str = (String) entry.getKey();
            if (StringsKt.equals((String) entry.getValue(), strD3penA, true)) {
                return str;
            }
        }
        return null;
    }

    public final void eLbhX59K(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, PhoenixCommonUtils.eszJ2B0a.d3penA());
        intent.setFlags(1073741825);
        Intent intentCreateChooser = Intent.createChooser(intent, "Open File");
        try {
            Context contextCa3iT = this.eszJ2B0a.ca3iT();
            if (contextCa3iT != null) {
                contextCa3iT.startActivity(intentCreateChooser);
            }
        } catch (ActivityNotFoundException unused) {
            Context contextCa3iT2 = this.eszJ2B0a.ca3iT();
            if (contextCa3iT2 != null) {
                PhoenixCommonUtils.cSo0B(PhoenixCommonUtils.eszJ2B0a, contextCa3iT2, "You don't have any supported app to view this content.Please install any PDF viewer to open this file.", null, 4, null);
            }
        }
    }

    public final void eszJ2B0a(Ni.MY3jR activityRequestResultHandler) {
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        String strAXYSYCVY = aXYSYCVY();
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(PhoenixCommonUtils.eszJ2B0a.d3penA()).addCategory("android.intent.category.OPENABLE").putExtra("android.intent.extra.TITLE", "Document_" + System.currentTimeMillis() + strAXYSYCVY);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        activityRequestResultHandler.yxejkub(intentPutExtra, 1, "");
    }

    public final void ivfTYNl(Uri uri) {
        zDWsfFRp(uri, PhoenixCommonUtils.eszJ2B0a.kOOHmYh());
    }

    public final void osx7Pl0E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
    }

    public final void zDWsfFRp(Uri uri, String text) {
        ContentResolver contentResolver;
        OutputStream outputStreamOpenOutputStream;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Context contextCa3iT = this.eszJ2B0a.ca3iT();
            if (contextCa3iT != null && (contentResolver = contextCa3iT.getContentResolver()) != null) {
                byte[] bArrDecode = Base64.decode(text, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                if (uri == null || (outputStreamOpenOutputStream = contentResolver.openOutputStream(uri)) == null) {
                    return;
                }
                try {
                    osx7Pl0E(outputStreamOpenOutputStream, bArrDecode);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                        throw th3;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ VVpVRy(Oi.MY3jR mY3jR, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, (i10 & 2) != 0 ? null : str);
    }
}
