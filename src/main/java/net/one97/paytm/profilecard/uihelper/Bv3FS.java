package net.one97.paytm.profilecard.uihelper;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.flyout.utils.ShareUPIReceiver;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutShareBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS {
    public final ProfileContainerLayoutBinding aXYSYCVY;
    public final Handler dUI84;
    public final Activity eLbhX59K;
    public final Context eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public final Function2 osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ PendingIntent $pi;
        final /* synthetic */ String $shareText;
        int label;
        final /* synthetic */ Bv3FS this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Bitmap bitmap, Bv3FS bv3FS, PendingIntent pendingIntent, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.this$0 = bv3FS;
            this.$pi = pendingIntent;
            this.$shareText = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(PendingIntent pendingIntent, Bv3FS bv3FS, String str, Uri uri) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", str);
            if (uri != null) {
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.setType("image/*");
            } else {
                intent.setType("text/plain");
            }
            Intent intentCreateChooser = Intent.createChooser(intent, null, pendingIntent.getIntentSender());
            if (intentCreateChooser.resolveActivity(bv3FS.eszJ2B0a.getPackageManager()) != null) {
                bv3FS.eszJ2B0a.startActivity(intentCreateChooser, null);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$bitmap, this.this$0, this.$pi, this.$shareText, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final Uri uri;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$bitmap;
                if (bitmap != null) {
                    Bv3FS bv3FS = this.this$0;
                    this.label = 1;
                    obj = bv3FS.q1ORKN(bitmap, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    uri = null;
                }
                Handler handler = this.this$0.dUI84;
                final PendingIntent pendingIntent = this.$pi;
                final Bv3FS bv3FS2 = this.this$0;
                final String str = this.$shareText;
                handler.post(new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        Bv3FS.MY3jR.invokeSuspend$lambda$2(pendingIntent, bv3FS2, str, uri);
                    }
                });
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            uri = (Uri) obj;
            Handler handler2 = this.this$0.dUI84;
            final PendingIntent pendingIntent2 = this.$pi;
            final Bv3FS bv3FS3 = this.this$0;
            final String str2 = this.$shareText;
            handler2.post(new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.MY3jR.invokeSuspend$lambda$2(pendingIntent2, bv3FS3, str2, uri);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Bv3FS(Context context, ProfileContainerLayoutBinding binding, Activity activity, String eventCategory, GU39Hcg imageHelper, Function2 onShareCardReady) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(imageHelper, "imageHelper");
        Intrinsics.checkNotNullParameter(onShareCardReady, "onShareCardReady");
        this.eszJ2B0a = context;
        this.aXYSYCVY = binding;
        this.eLbhX59K = activity;
        this.zDWsfFRp = eventCategory;
        this.ivfTYNl = imageHelper;
        this.osx7Pl0E = onShareCardReady;
        this.dUI84 = new Handler(Looper.getMainLooper());
    }

    public static final Unit dUI84(LinearLayout linearLayout, boolean z10, final Bv3FS bv3FS, net.one97.paytm.profilecard.entity.LNd998w lNd998w, CustomAction customAction, final String str, String str2, String str3) {
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.layout(0, 0, linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight());
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(linearLayout.getMeasuredWidth(), linearLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        linearLayout.draw(new Canvas(bitmapCreateBitmap));
        if (z10) {
            new net.one97.paytm.profilecard.utils.AAnYcst().aXYSYCVY(bv3FS.eszJ2B0a, bitmapCreateBitmap);
            new net.one97.paytm.profilecard.utils.AAnYcst().q1ORKN(bv3FS.eszJ2B0a, bv3FS.zDWsfFRp, "qr_download_clicked", str, lNd998w.zPJpxWz(), str2, str3, CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction));
        } else {
            bv3FS.dUI84.post(new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.oZ7qYn(this.njNibPNp, bitmapCreateBitmap, str);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(Bv3FS bv3FS, Bitmap bitmap, String str) {
        bv3FS.osx7Pl0E.invoke(bitmap, str);
    }

    public final void osx7Pl0E(final boolean z10, final String str, final net.one97.paytm.profilecard.entity.LNd998w lNd998w, androidx.lifecycle.O5Z56VT6 o5z56vt6, final String str2, final String str3, final CustomAction customAction) {
        if (lNd998w.oZ7qYn() != net.one97.paytm.profilecard.entity.RFQ3AA8.SHOW_QR) {
            return;
        }
        ProfileContainerLayoutShareBinding profileContainerLayoutShareBindingBind = ProfileContainerLayoutShareBinding.bind(LayoutInflater.from(this.eszJ2B0a).inflate(p229he.GU39Hcg.profile_container_layout_share, (ViewGroup) null));
        GU39Hcg gU39Hcg = this.ivfTYNl;
        Intrinsics.checkNotNull(profileContainerLayoutShareBindingBind);
        gU39Hcg.dUI84(profileContainerLayoutShareBindingBind);
        final LinearLayout profileContainerNew = profileContainerLayoutShareBindingBind.profileContainerNew;
        Intrinsics.checkNotNullExpressionValue(profileContainerNew, "profileContainerNew");
        net.one97.paytm.profilecard.utils.AAnYcst aAnYcst = new net.one97.paytm.profilecard.utils.AAnYcst();
        Context context = this.eszJ2B0a;
        int i10 = p229he.LNd998w.color_F4F5F7;
        profileContainerNew.setBackground(net.one97.paytm.profilecard.utils.AAnYcst.zDWsfFRp(aAnYcst, context, fc6oya3h.RFQ3AA8.eLbhX59K(context, i10), p497q7.LNd998w.osx7Pl0E(24), 0, 0, 24, null));
        profileContainerLayoutShareBindingBind.profileContainer.getLayoutParams().width = Resources.getSystem().getDisplayMetrics().widthPixels - ViewUtils.convertDpToPixel(32.0f, this.eszJ2B0a);
        profileContainerLayoutShareBindingBind.upiIdTv.setText(lNd998w.qLLw0g());
        profileContainerLayoutShareBindingBind.lnNameTv.setText(lNd998w.osx7Pl0E());
        if (lNd998w.osx7Pl0E().length() > 0 && lNd998w.dUI84() == yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.getValue()) {
            String str4 = lNd998w.osx7Pl0E() + " * ";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
            spannableStringBuilder.setSpan(new net.one97.paytm.profilecard.utils.AAnYcst().ivfTYNl(this.eszJ2B0a), str4.length() - 2, str4.length() - 1, 18);
            profileContainerLayoutShareBindingBind.lnNameTv.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
        profileContainerLayoutShareBindingBind.qrCodeImageViewShare.setImageBitmap(lNd998w.rjljd6i());
        if (p502qd.N1vNRFSd.eszJ2B0a.eszJ2B0a()) {
            profileContainerLayoutShareBindingBind.qrCodeImageViewBg.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.home_qr_bg_dark));
            profileContainerLayoutShareBindingBind.ivPaytmLogo.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.home_paytm_upi_logo_dark));
            profileContainerLayoutShareBindingBind.infoTvIv.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.payment_apps_dark));
        } else {
            profileContainerLayoutShareBindingBind.qrCodeImageViewBg.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.home_qr_bg));
            profileContainerLayoutShareBindingBind.ivPaytmLogo.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.home_paytm_upi_logo));
            profileContainerLayoutShareBindingBind.infoTvIv.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(this.eszJ2B0a, p229he.XbU7b.payment_apps));
        }
        profileContainerNew.setBackgroundColor(ROakya.SURFACE_4.resolveColor(this.eszJ2B0a, i10, null, false));
        AppCompatTextView appCompatTextView = profileContainerLayoutShareBindingBind.lnNameTv;
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context2 = this.eszJ2B0a;
        int i11 = p229he.LNd998w.color_101010;
        appCompatTextView.setTextColor(rOakya.resolveColor(context2, i11, null, false));
        profileContainerLayoutShareBindingBind.upiIdTv.setTextColor(rOakya.resolveColor(this.eszJ2B0a, i11, null, false));
        profileContainerLayoutShareBindingBind.infoTv.setTextColor(rOakya.resolveColor(this.eszJ2B0a, i11, null, false));
        this.ivfTYNl.uYRSwDm(Intrinsics.areEqual(lNd998w.osx7Pl0E(), lNd998w.q1ORKN()) ? "" : lNd998w.osx7Pl0E(), true, new Function0() { // from class: net.one97.paytm.profilecard.uihelper.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.dUI84(profileContainerNew, z10, this, lNd998w, customAction, str, str2, str3);
            }
        }, o5z56vt6);
    }

    public final Object q1ORKN(Bitmap bitmap, Continuation continuation) {
        try {
            File file = new File(this.eszJ2B0a.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_image_" + System.currentTimeMillis() + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                Context context = this.eszJ2B0a;
                return FileProvider.oZ7qYn(context, context.getPackageName() + ".provider", file);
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
            return null;
        }
    }

    public final void rjljd6i(Bitmap bitmap, String str, net.one97.paytm.profilecard.entity.LNd998w profileData, String verticalName, String storefrontUiType, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        Context context = this.eszJ2B0a;
        int i10 = p229he.JQAVH.upi_id_share_without_link;
        String strOsx7Pl0E = profileData.osx7Pl0E();
        if (strOsx7Pl0E == null) {
            strOsx7Pl0E = "";
        }
        String strQLLw0g = profileData.qLLw0g();
        if (strQLLw0g == null) {
            strQLLw0g = "";
        }
        String string = context.getString(i10, strOsx7Pl0E, strQLLw0g);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intent intent = new Intent(this.eszJ2B0a, (Class<?>) ShareUPIReceiver.class);
        intent.putExtra("UPI_ID", profileData.qLLw0g());
        intent.putExtra(p497q7.SFMiYa.KEY_OB_SCREENNAME, profileData.zPJpxWz());
        intent.putExtra("verticalname", verticalName);
        intent.putExtra("eventcategory", this.zDWsfFRp);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.eszJ2B0a, 5557, intent, 201326592);
        this.aXYSYCVY.shareProgressBar.setVisibility(8);
        HashMap map = new HashMap();
        map.put("af_dp", "paytmmp://cash_wallet?featuretype=sendmoneymobile$recipient=" + p497q7.LNd998w.fk0tr(this.eszJ2B0a) + "$amount=$comment=");
        map.put("af_scheme", "paytmmp://cash_wallet");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("featuretype", "sendmoneymobile");
            jSONObject.put("recipient", p497q7.LNd998w.fk0tr(this.eszJ2B0a));
            jSONObject.put("amount", "");
            jSONObject.put("comment", "");
            Unit unit = Unit.INSTANCE;
            map.put("af_scheme_parameter", jSONObject.toString());
        } catch (JSONException e10) {
            e10.getMessage();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(bitmap, this, broadcast, string, null), 3, null);
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map2 = new HashMap();
        map2.put("event_category", this.zDWsfFRp);
        map2.put("event_action", "Sharing_UPI");
        map2.put("screenName", profileData.zPJpxWz());
        map2.put("vertical_name", verticalName);
        map2.put("event_label", str != null ? str : "");
        map2.put("storefront_ui_type", storefrontUiType);
        map2.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction)));
        Unit unit2 = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map2, this.eszJ2B0a);
    }

    public final void zPJpxWz(String str, net.one97.paytm.profilecard.entity.LNd998w profileData, androidx.lifecycle.O5Z56VT6 lifecycleScope, String verticalName, String storefrontUiType, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        osx7Pl0E(true, str, profileData, lifecycleScope, verticalName, storefrontUiType, customAction);
    }

    public final void qLLw0g(String str, net.one97.paytm.profilecard.entity.LNd998w lNd998w, androidx.lifecycle.O5Z56VT6 lifecycleScope, String verticalName, String storefrontUiType, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(lNd998w, lOwuPvixBgDWa.AVgQYlzckF);
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        osx7Pl0E(false, str, lNd998w, lifecycleScope, verticalName, storefrontUiType, customAction);
    }
}
