package net.one97.paytm.profilecard.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.B7egvu;
import com.paytm.network.utils.RedirectTrail;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import n61oxo9k.LksRT6;
import net.one97.paytm.profilecard.entity.GU39Hcg;
import net.one97.storefront.utils.SFUtils;
import p229he.JQAVH;
import p229he.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.profilecard.utils.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C1942AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Bitmap $image;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1942AAnYcst(Context context, Bitmap bitmap, Continuation<? super C1942AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$image = bitmap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(Context context) {
            Toast.makeText(context, JQAVH.jr_download_completed, 1).show();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1942AAnYcst(this.$context, this.$image, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OutputStream outputStreamOpenOutputStream;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                OutputStream byteArrayOutputStream = new ByteArrayOutputStream(RedirectTrail.MAX_SERIALIZED_LEN);
                if (29 <= Build.VERSION.SDK_INT) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", "Paytm_QRcode_" + System.currentTimeMillis());
                    contentValues.put("mime_type", "image/png");
                    contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                    ContentResolver contentResolver = this.$context.getContentResolver();
                    Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null && (outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert)) != null) {
                        byteArrayOutputStream = outputStreamOpenOutputStream;
                    }
                } else {
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                    externalStoragePublicDirectory.mkdir();
                    byteArrayOutputStream = new FileOutputStream(new File(externalStoragePublicDirectory.getPath() + File.separator + "Paytm_QRcode_" + System.currentTimeMillis() + ".png"));
                }
                this.$image.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                Handler handler = new Handler(Looper.getMainLooper());
                final Context context = this.$context;
                handler.post(new Runnable() { // from class: net.one97.paytm.profilecard.utils.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        AAnYcst.C1942AAnYcst.invokeSuspend$lambda$1(context);
                    }
                });
                byteArrayOutputStream.close();
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1942AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;
        public final /* synthetic */ Bitmap zDWsfFRp;

        public LNd998w(Context context, AAnYcst aAnYcst, Context context2, Bitmap bitmap) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = context2;
            this.zDWsfFRp = bitmap;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            if (net.one97.paytm.profilecard.utils.MY3jR.eszJ2B0a.eszJ2B0a((Activity) this.eszJ2B0a)) {
                this.aXYSYCVY.aXYSYCVY(this.eLbhX59K, this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.core.view.MY3jR {
        public final /* synthetic */ CharSequence eszJ2B0a;

        public MY3jR(CharSequence charSequence) {
            this.eszJ2B0a = charSequence;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.aXYSYCVY(new LksRT6.MY3jR(16, this.eszJ2B0a));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 extends ImageSpan {
        public WeakReference njNibPNp;

        public RFQ3AA8(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawableEszJ2B0a = eszJ2B0a();
            if (drawableEszJ2B0a == null) {
                return;
            }
            canvas.save();
            canvas.translate(f10, (i14 - drawableEszJ2B0a.getBounds().bottom) + (((drawableEszJ2B0a.getIntrinsicHeight() - paint.getFontMetricsInt().descent) + paint.getFontMetricsInt().ascent) / 2));
            drawableEszJ2B0a.draw(canvas);
            canvas.restore();
        }

        public final Drawable eszJ2B0a() {
            WeakReference weakReference = this.njNibPNp;
            Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable drawable2 = getDrawable();
            this.njNibPNp = new WeakReference(drawable2);
            return drawable2;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawableEszJ2B0a = eszJ2B0a();
            if (drawableEszJ2B0a == null) {
                return 0;
            }
            Rect bounds = drawableEszJ2B0a.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                Intrinsics.checkNotNullExpressionValue(fontMetricsInt2, "getFontMetricsInt(...)");
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
            }
            return bounds.right;
        }
    }

    public static /* synthetic */ Drawable rjljd6i(AAnYcst aAnYcst, Context context, int i10, int i11, int i12, Integer num, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            num = null;
        }
        return aAnYcst.dUI84(context, i10, i11, i12, num);
    }

    public static /* synthetic */ GradientDrawable zDWsfFRp(AAnYcst aAnYcst, Context context, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i10 = fc6oya3h.RFQ3AA8.eLbhX59K(context, p229he.LNd998w.transparent);
        }
        int i15 = i10;
        int i16 = (i14 & 4) != 0 ? 0 : i11;
        if ((i14 & 8) != 0) {
            i12 = fc6oya3h.RFQ3AA8.eLbhX59K(context, p229he.LNd998w.transparent);
        }
        return aAnYcst.eLbhX59K(context, i15, i16, i12, (i14 & 16) != 0 ? 0 : i13);
    }

    public static /* synthetic */ Drawable zPJpxWz(AAnYcst aAnYcst, Context context, Drawable drawable, int i10, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            num = null;
        }
        return aAnYcst.oZ7qYn(context, drawable, i10, i11, num);
    }

    public final void aXYSYCVY(Context context, Bitmap image) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(image, "image");
        net.one97.paytm.profilecard.utils.MY3jR.C1943MY3jR c1943MY3jR = net.one97.paytm.profilecard.utils.MY3jR.eszJ2B0a;
        if (c1943MY3jR.aXYSYCVY() && c1943MY3jR.eLbhX59K() && !c1943MY3jR.eszJ2B0a((Activity) context)) {
            qLLw0g(context, image);
        } else if (c1943MY3jR.eLbhX59K() || c1943MY3jR.eszJ2B0a((Activity) context)) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new C1942AAnYcst(context, image, null), 3, null);
        } else {
            qLLw0g(context, image);
        }
    }

    public final Drawable dUI84(Context context, int i10, int i11, int i12, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.getResources().getResourceName(i10);
            if (i10 > 0) {
                Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, i10);
                if (drawableAXYSYCVY != null) {
                    drawableAXYSYCVY.setBounds(0, 0, i11, i12);
                }
                if (num != null && drawableAXYSYCVY != null) {
                    drawableAXYSYCVY.setTint(num.intValue());
                }
                return drawableAXYSYCVY;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final GradientDrawable eLbhX59K(Context context, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i10);
        gradientDrawable.setStroke(i13, i12);
        gradientDrawable.setCornerRadius(i11);
        return gradientDrawable;
    }

    public final void eszJ2B0a(View view, CharSequence description) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        B7egvu.iQPti(view, new MY3jR(description));
    }

    public final ImageSpan ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RFQ3AA8(context, XbU7b.home_badge_success);
    }

    public final Drawable oZ7qYn(Context context, Drawable drawable, int i10, int i11, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (drawable != null) {
            drawable.setBounds(0, 0, i10, i11);
        }
        if (num != null && drawable != null) {
            drawable.setTint(fc6oya3h.RFQ3AA8.eLbhX59K(context, num.intValue()));
        }
        return drawable;
    }

    public final boolean osx7Pl0E(GU39Hcg userData) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        if (userData.oZ7qYn()) {
            return false;
        }
        if (userData.rjljd6i()) {
            return userData.dUI84();
        }
        userData.zPJpxWz();
        return false;
    }

    public final void q1ORKN(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        if (context != null) {
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            HashMap map = new HashMap();
            if (str != null) {
                map.put("event_category", str);
            }
            if (str2 != null) {
                map.put("event_action", str2);
            }
            if (str3 != null) {
                map.put("event_label", str3);
            }
            if (str4 != null) {
                map.put("screenName", str4);
            }
            if (str5 != null) {
                map.put("vertical_name", str5);
            }
            if (str6 == null) {
                str6 = SFUtils.INSTANCE.getDefaultStorefrontUiType();
            }
            map.put("storefront_ui_type", str6);
            map.put("is_dark", Boolean.valueOf(z10));
            Unit unit = Unit.INSTANCE;
            mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, context);
        }
    }

    public final void qLLw0g(Context context, Bitmap bitmap) {
        net.one97.paytm.profilecard.utils.MY3jR.C1943MY3jR c1943MY3jR = net.one97.paytm.profilecard.utils.MY3jR.eszJ2B0a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1943MY3jR.ivfTYNl((Activity) context, "", new LNd998w(context, this, context, bitmap));
    }
}
