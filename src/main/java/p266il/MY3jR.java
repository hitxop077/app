package p266il;

import Sk.W7Cnq5;
import android.content.Context;
import android.view.View;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.Fit;
import app.rive.runtime.kotlin.core.RendererType;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.p002enum.LiteProcessingAnimType;
import net.one97.paytm.postpaymentsdk.util.RFQ3AA8;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import p205gl.O5Z56VT6;
import p497q7.LNd998w;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: il.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1414MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LiteProcessingAnimType.values().length];
            try {
                iArr[LiteProcessingAnimType.IN_ANIM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LiteProcessingAnimType.LOOPING_ANIM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LiteProcessingAnimType.SUCCESS_TICK_ANIM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ boolean dUI84(MY3jR mY3jR, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mY3jR.osx7Pl0E(context, z10);
    }

    public static /* synthetic */ boolean rjljd6i(MY3jR mY3jR, Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mY3jR.oZ7qYn(context, z10);
    }

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return qLLw0g(context, "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav");
    }

    public final String bsO5Vo(Context context) {
        if (context == null) {
            return "";
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(nyeBEo());
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (IOException e10) {
            e10.getMessage();
            return "";
        }
    }

    public final int c1pvtY(boolean z10, boolean z11) {
        if (z11 && z10) {
            return W7Cnq5.lite_processing_animation_dark_v2;
        }
        if (z11) {
            return W7Cnq5.lite_processing_animation_light_v2;
        }
        return z10 ? W7Cnq5.lite_processing_animation_dark : W7Cnq5.upi_lite_updated_apr_final;
    }

    public final void eImdmIyv(Context context, RiveAnimationView riveView, String url, View parentView) throws wndzh.MY3jR {
        RiveAnimationView riveAnimationView;
        int i10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(riveView, "riveView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        try {
            File file = new File(FilesKt.readBytes(q1ORKN(context, url)), RendererType.Rive, null, 4, null);
            riveView.setVisibility(0);
            i10 = 8;
            try {
                RiveAnimationView.setRiveFile$default(riveView, file, null, null, PostPaymentConstants.RIVE_STATE_MACHINE, true, false, Fit.COVER, null, null, 422, null);
                riveAnimationView = riveView;
                try {
                    if (file.getArtboardCount() != 0) {
                        file.getArtboardCount();
                        return;
                    }
                    riveAnimationView.setVisibility(8);
                    parentView.setVisibility(8);
                    RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Rive File has no artboards so Not Showing Rive Processing state", null, null, null, 48, null);
                } catch (Exception e10) {
                    e = e10;
                    e.toString();
                    net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(context, e, "FileDownloadUtils.loadRiveFileFromStorage", "rive_file_load", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.HIGH);
                    riveAnimationView.setVisibility(i10);
                    parentView.setVisibility(i10);
                    Exception exc = e;
                    RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Error while loading Rive Processing state: " + exc.getLocalizedMessage(), null, null, null, 48, null);
                }
            } catch (Exception e11) {
                e = e11;
                riveAnimationView = riveView;
            }
        } catch (Exception e12) {
            e = e12;
            riveAnimationView = riveView;
            i10 = 8;
        }
    }

    public final boolean eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.IN_ANIM).getFirst()) && qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.LOOPING_ANIM).getFirst()) && qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.SUCCESS_TICK_ANIM).getFirst()) && qLLw0g(context, jAM6dcNA());
    }

    public final int eTQUrp(boolean z10) {
        return z10 ? W7Cnq5.autopay_processing_shield_darkm : W7Cnq5.autopay_processing_shield_lightm;
    }

    public final boolean eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return qLLw0g(context, rtsRj()) && qLLw0g(context, (String) n84TFkA9(context).getFirst());
    }

    public final boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(eTQUrp(O5Z56VT6.eszJ2B0a.z3luKc()));
            try {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamOpenRawResource, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public final String jAM6dcNA() {
        String liteProcessingSplashAnimUrl;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return (ppsListener == null || (liteProcessingSplashAnimUrl = ppsListener.getLiteProcessingSplashAnimUrl()) == null) ? "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_splash_animation.json" : liteProcessingSplashAnimUrl;
    }

    public final void mK94T(Context context, RiveAnimationView riveView, View parentView, Integer num, String str, boolean z10) throws wndzh.MY3jR {
        RiveAnimationView riveAnimationView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(riveView, "riveView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (num != null) {
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(num.intValue());
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                inputStreamOpenRawResource.close();
                File file = new File(bytes, RendererType.Rive, null, 4, null);
                riveView.setVisibility(0);
                RiveAnimationView.setRiveFile$default(riveView, file, null, null, PostPaymentConstants.RIVE_STATE_MACHINE, true, false, Fit.COVER, null, null, 422, null);
                riveAnimationView = riveView;
                try {
                    if (file.getArtboardCount() > 0) {
                        file.getArtboardCount();
                        return;
                    }
                    RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Rive Raw File has no artboards so Not Showing Rive Processing state", null, null, null, 48, null);
                } catch (Exception e10) {
                    e = e10;
                    e.toString();
                    net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(context, e, "FileDownloadUtils.loadRiveFilePreferRaw", "rive_raw_load", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.HIGH);
                    Exception exc = e;
                    RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Error while loading Rive Processing state: " + exc.getLocalizedMessage(), null, null, null, 48, null);
                }
            } catch (Exception e11) {
                e = e11;
                riveAnimationView = riveView;
            }
        } else {
            riveAnimationView = riveView;
        }
        if (z10 && str != null && !StringsKt.isBlank(str)) {
            eImdmIyv(context, riveAnimationView, str, parentView);
            return;
        }
        riveAnimationView.setVisibility(8);
        parentView.setVisibility(8);
        RFQ3AA8.zDWsfFRp(RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Rive Raw loading failed and fallback disabled", null, null, null, 48, null);
    }

    public final String mTWLV(LiteProcessingAnimType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return LNd998w.e13FQ6().booleanValue() ? (String) rJCQt16(type).getSecond() : (String) rJCQt16(type).getFirst();
    }

    public final Pair n84TFkA9(Context context) {
        String paymentSuccessGreenTickUrl;
        String paymentSuccessGreenTickUrlV2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Wk.MY3jR.eszJ2B0a.rtsRj(context)) {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener == null || (paymentSuccessGreenTickUrlV2 = ppsListener.getPaymentSuccessGreenTickUrlV2()) == null) {
                paymentSuccessGreenTickUrlV2 = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success_flower.json";
            }
            return new Pair(paymentSuccessGreenTickUrlV2, "new_tick_animation");
        }
        IPostPaymentListener ppsListener2 = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener2 == null || (paymentSuccessGreenTickUrl = ppsListener2.getPaymentSuccessGreenTickUrl()) == null) {
            paymentSuccessGreenTickUrl = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success_green_bg.json";
        }
        return new Pair(paymentSuccessGreenTickUrl, "");
    }

    public final String nyeBEo() {
        return "json/pps_tick_big_small.json";
    }

    public final boolean oZ7qYn(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(wtGiK9b(O5Z56VT6.eszJ2B0a.z3luKc(), z10));
            try {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamOpenRawResource, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean osx7Pl0E(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(c1pvtY(O5Z56VT6.eszJ2B0a.z3luKc(), z10));
            try {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(inputStreamOpenRawResource, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public final String oyaOvpOs() {
        String paymentSuccessFullScreenAnimUrl;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return (ppsListener == null || (paymentSuccessFullScreenAnimUrl = ppsListener.getPaymentSuccessFullScreenAnimUrl()) == null) ? "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/pps_success_animation_fast.json" : paymentSuccessFullScreenAnimUrl;
    }

    public final java.io.File q1ORKN(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return new java.io.File(uTIfLNK0(context, name));
    }

    public final boolean qLLw0g(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        java.io.File file = new java.io.File(context.getDir("mt", 0).getAbsolutePath());
        if (file.exists()) {
            java.io.File file2 = new java.io.File(uTIfLNK0(context, url));
            return file2.exists() && file2.length() / ((long) RedirectTrail.MAX_SERIALIZED_LEN) > 0;
        }
        file.mkdir();
        return false;
    }

    public final Pair rJCQt16(LiteProcessingAnimType type) {
        Pair<String, String> liteProcessingInAnimUrl;
        Pair<String, String> liteProcessingLoopingAnimUrl;
        Pair<String, String> liteProcessingSuccessTickAnimUrl;
        Intrinsics.checkNotNullParameter(type, "type");
        int i10 = C1414MY3jR.eszJ2B0a[type.ordinal()];
        if (i10 == 1) {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            return (ppsListener == null || (liteProcessingInAnimUrl = ppsListener.getLiteProcessingInAnimUrl()) == null) ? new Pair("https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_in_animation.json", "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_in_anim_ultra.json") : liteProcessingInAnimUrl;
        }
        if (i10 == 2) {
            IPostPaymentListener ppsListener2 = PostPaymentAppCommunicator.getPpsListener();
            return (ppsListener2 == null || (liteProcessingLoopingAnimUrl = ppsListener2.getLiteProcessingLoopingAnimUrl()) == null) ? new Pair("https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_looping_animation.json", "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_looping_anim_ultra.json") : liteProcessingLoopingAnimUrl;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        IPostPaymentListener ppsListener3 = PostPaymentAppCommunicator.getPpsListener();
        return (ppsListener3 == null || (liteProcessingSuccessTickAnimUrl = ppsListener3.getLiteProcessingSuccessTickAnimUrl()) == null) ? new Pair("https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_success_tick_animation.json", "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_success_tick_anim_ultra.json") : liteProcessingSuccessTickAnimUrl;
    }

    public final String rtsRj() {
        String paymentSuccessAudioFileUrl;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return (ppsListener == null || (paymentSuccessAudioFileUrl = ppsListener.getPaymentSuccessAudioFileUrl()) == null) ? "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav" : paymentSuccessAudioFileUrl;
    }

    public final boolean sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LNd998w.e13FQ6().booleanValue() ? zDWsfFRp(context) : eLbhX59K(context);
    }

    public final String uTIfLNK0(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        List listSplit$default = StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
        String str = (String) listSplit$default.get(listSplit$default.size() - 1);
        return context.getDir("mt", 0).getAbsolutePath() + "/" + str;
    }

    public final int wtGiK9b(boolean z10, boolean z11) {
        if (z11 && z10) {
            return W7Cnq5.upi_processing_animation_dark_v2;
        }
        if (z11) {
            return W7Cnq5.upi_processing_animation_light_v2;
        }
        return z10 ? W7Cnq5.upi_processing_animation_dark : W7Cnq5.upi_processing_shiledvthree;
    }

    public final String yxejkub(Context context, LiteProcessingAnimType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return uYRSwDm(context, mTWLV(type));
    }

    public final boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.IN_ANIM).getSecond()) && qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.LOOPING_ANIM).getSecond()) && qLLw0g(context, (String) rJCQt16(LiteProcessingAnimType.SUCCESS_TICK_ANIM).getSecond()) && qLLw0g(context, jAM6dcNA());
    }

    public final void zPJpxWz(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (qLLw0g(context, fileName)) {
            new java.io.File(uTIfLNK0(context, fileName)).delete();
        }
    }

    public final String uYRSwDm(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (context == null) {
            return "";
        }
        java.io.File fileQ1ORKN = eszJ2B0a.q1ORKN(context, url);
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileQ1ORKN));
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
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(context, e10, "FileDownloadUtils.getFileTextAsJsonString", qYkcJkCHDCbfS.vnoSFkZmtH, net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.MEDIUM);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
