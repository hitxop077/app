package net.one97.paytm.profilecard.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.webkit.URLUtil;
import androidx.lifecycle.O5Z56VT6;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.homepage.utils.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public final String eszJ2B0a = N1vNRFSd.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new MY3jR(this.$url, this.$context, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000f, B:21:0x0047, B:23:0x004e, B:25:0x006c, B:28:0x0074, B:13:0x0020, B:15:0x0034, B:17:0x0038), top: B:33:0x0007 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            String str;
            File file;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Bitmap bitmapZDWsfFRp = N1vNRFSd.this.zDWsfFRp(this.$url);
                    if (StringsKt.equals(Environment.getExternalStorageState(), "mounted", true)) {
                        Context context = this.$context;
                        if (context != null) {
                            Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
                            this.L$0 = bitmapZDWsfFRp;
                            this.label = 1;
                            Object objRJCQt16 = mY3jR.rJCQt16(context, this);
                            if (objRJCQt16 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bitmap = bitmapZDWsfFRp;
                            obj = objRJCQt16;
                        } else {
                            bitmap = bitmapZDWsfFRp;
                            str = null;
                        }
                        Lx1jI.MY3jR mY3jR2 = Lx1jI.ivfTYNl;
                        Context applicationContext = p740yc.RFQ3AA8.aXYSYCVY().getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        file = new File(mY3jR2.yxejkub(applicationContext));
                        if ((file.exists() ? true : file.mkdirs()) && str != null) {
                            N1vNRFSd.this.ivfTYNl(bitmap, str);
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap = (Bitmap) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = (String) obj;
                Lx1jI.MY3jR mY3jR3 = Lx1jI.ivfTYNl;
                Context applicationContext2 = p740yc.RFQ3AA8.aXYSYCVY().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                file = new File(mY3jR3.yxejkub(applicationContext2));
                if (file.exists() ? true : file.mkdirs()) {
                    N1vNRFSd.this.ivfTYNl(bitmap, str);
                }
            } catch (Exception e10) {
                String unused = N1vNRFSd.this.eszJ2B0a;
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void ivfTYNl(Bitmap bitmap, String str) {
        if (bitmap != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    bitmap.recycle();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final void osx7Pl0E(String url, O5Z56VT6 lifecycle, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lifecycle, Q5YIo.aXYSYCVY(), null, new MY3jR(url, context, null), 2, null);
    }

    public final Bitmap zDWsfFRp(String str) {
        try {
            if (!URLUtil.isHttpUrl(str)) {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
                Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                return BitmapFactory.decodeStream(inputStream);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
