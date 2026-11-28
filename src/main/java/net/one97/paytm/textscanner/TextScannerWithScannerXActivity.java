package net.one97.paytm.textscanner;

import G6.XR9Xco;
import Kn.N1vNRFSd;
import Kn.W7Cnq5;
import Kn.XbU7b;
import N6.MY3jR;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.camera.view.PreviewView;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.scannpay.BR;
import net.one97.paytm.textscanner.TextScannerWithScannerXActivity;
import net.one97.paytm.textscanner.view.UpDownAnimatingImageView;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONObject;
import p497q7.SFMiYa;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\u0005\u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u0002:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$JS\u0010-\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u0010\u001bJ\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u0010\u001bJ\u001b\u00105\u001a\u00020\u00052\n\u00104\u001a\u000602j\u0002`3H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0005H\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010;\u001a\u00020:H\u0014¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0014¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0014¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0014¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004R\u0014\u0010L\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010X\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010SR\u0016\u0010`\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010[R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010n\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u0016\u0010q\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010KR\u0016\u0010u\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010KR\u0016\u0010v\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010KR\u0016\u0010w\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010KR\u0016\u0010y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010KR\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010KR\u0016\u0010|\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010KR\"\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010~¨\u0006\u0082\u0001"}, d2 = {"Lnet/one97/paytm/textscanner/TextScannerWithScannerXActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "LN6/AAnYcst;", "<init>", "()V", "", "initializeViews", "gWHlGdCk", "vuQglJb", "wF4dOnYr", "j22Ow9vN", "jac3rpKK", "e6J7pX", "rNBr2J6", "LM6/LNd998w;", "nhkrxQ", "()LM6/LNd998w;", "LM6/MY3jR;", "qLTwSRg", "()LM6/MY3jR;", "", "vzUOf", "()Ljava/lang/String;", "tEbMphw", "fuOP47Cb", "jsonString", "pJRO5", "(Ljava/lang/String;)V", "Lorg/json/JSONObject;", "json", "LM6/RFQ3AA8;", "c7YX1WU9", "(Lorg/json/JSONObject;)LM6/RFQ3AA8;", "confidenceLevelStr", "", "lMYBjm1Z", "(Ljava/lang/String;)F", "confidenceLevel", "customRegex", "", "customProcessingInterval", "", "customMinSampleCount", "customMaxSampleCount", "customFrequencyAnalysisTimeout", "unpHX", "(FLjava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)LM6/RFQ3AA8;", "qfNLGfG", "label", "iKLSkMU1", "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "tsE7SX", "(Ljava/lang/Exception;)V", "t6vEnjR", "ytgMq", "sRtu3PUY", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "LJ6/N1vNRFSd;", "data", "bsO5Vo", "(LJ6/N1vNRFSd;)V", "eLbhX59K", "onPause", "onResume", "onDestroy", "onBackPressed", "njNibPNp", "Ljava/lang/String;", "className", "Landroidx/camera/view/PreviewView;", "vo5p9AUA", "Landroidx/camera/view/PreviewView;", "previewView", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "titleTextView", "zYD7SXW6", "helpTitleTextView", "xINpNt2d", "helpSubtitleTextView", "Landroid/widget/ImageView;", "fdmP9GD", "Landroid/widget/ImageView;", "helpImageView", "vskcqLTQ", "knowMoreTextView", "pz7TsV", "torchButton", "Lnet/one97/paytm/textscanner/view/UpDownAnimatingImageView;", "dNE3s", "Lnet/one97/paytm/textscanner/view/UpDownAnimatingImageView;", "netAnimationView", "LN6/MY3jR;", "i2VlO", "LN6/MY3jR;", "textScanner", "", "zigsCJW", "Z", "isTorchAvailable", "ca3iT", "isTorchOn", "bBHqyf", "LM6/RFQ3AA8;", "dynamicTextScannerConfig", "xnFvJEz", "titleText", "cOkM2", "subtitleText", "helpTitle", "helpSubtitle", "lw3QOa", "helpImageUrl", "knowMoreLink", "kEFka3", "lastValidText", "", "Ljava/util/Map;", "eventMap", "gzG2nSGx", "MY3jR", "textscanner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextScannerWithScannerXActivity extends PaytmActivity implements N6.AAnYcst {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isTorchOn;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public UpDownAnimatingImageView netAnimationView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ImageView helpImageView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView titleTextView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MY3jR textScanner;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView torchButton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PreviewView previewView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView knowMoreTextView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView helpSubtitleTextView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView helpTitleTextView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isTorchAvailable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String className = "TextScannerWithScannerXActivity";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public M6.RFQ3AA8 dynamicTextScannerConfig = M6.RFQ3AA8.nyeBEo.eszJ2B0a();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String titleText = "Text Scanner";

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String subtitleText = "Scan the text";

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String helpTitle = "Where to find the code?";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String helpSubtitle = "Codes can only be found inside bottle wrapper with the Paytm logo.";

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String helpImageUrl = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String knowMoreLink = "";

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String lastValidText = "";

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Map eventMap = MapsKt.emptyMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements M6.MY3jR {
        public final Size aXYSYCVY = new Size(1280, 720);
        public final M6.MY3jR.RFQ3AA8 eLbhX59K = new M6.MY3jR.RFQ3AA8.C0120MY3jR(20.0f);
        public final Size eszJ2B0a;
        public final M6.MY3jR.AAnYcst zDWsfFRp;

        @Override // M6.MY3jR, p011a7.MY3jR
        public Size aXYSYCVY() {
            return this.aXYSYCVY;
        }

        @Override // M6.MY3jR
        public Size eLbhX59K() {
            return this.eszJ2B0a;
        }

        @Override // M6.MY3jR, p011a7.MY3jR
        public M6.MY3jR.RFQ3AA8 eszJ2B0a() {
            return this.eLbhX59K;
        }

        @Override // M6.MY3jR
        public M6.MY3jR.AAnYcst zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends JQAVH {
        public LNd998w() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            XbU7b.eszJ2B0a.eszJ2B0a(TextScannerWithScannerXActivity.this.className, "onRequestPermissionsResult", "Camera permission granted");
            TextScannerWithScannerXActivity.this.j22Ow9vN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements M6.LNd998w {
        public M6.LNd998w.RFQ3AA8 eszJ2B0a = M6.LNd998w.RFQ3AA8.QR_CODE;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements M6.LNd998w.AAnYcst {
            public final boolean aXYSYCVY;
            public final ItX6BnZf eszJ2B0a = FsJiNjAN.eszJ2B0a(Boolean.FALSE);

            @Override // M6.LNd998w.AAnYcst
            public boolean aXYSYCVY() {
                return this.aXYSYCVY;
            }

            @Override // M6.LNd998w.AAnYcst
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public ItX6BnZf eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements M6.LNd998w.MY3jR {
            public final boolean eLbhX59K;
            public final ItX6BnZf eszJ2B0a = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
            public final long aXYSYCVY = 2000;
            public final float zDWsfFRp = 0.88f;

            @Override // M6.LNd998w.MY3jR
            public boolean aXYSYCVY() {
                return this.eLbhX59K;
            }

            @Override // M6.LNd998w.MY3jR
            public long eLbhX59K() {
                return this.aXYSYCVY;
            }

            @Override // M6.LNd998w.MY3jR
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public ItX6BnZf eszJ2B0a() {
                return this.eszJ2B0a;
            }

            @Override // M6.LNd998w.MY3jR
            public float zDWsfFRp() {
                return this.zDWsfFRp;
            }
        }

        public RFQ3AA8() {
        }

        @Override // M6.LNd998w
        public M6.LNd998w.AAnYcst aXYSYCVY() {
            return new AAnYcst();
        }

        @Override // M6.LNd998w
        public M6.LNd998w.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        @Override // M6.LNd998w
        public M6.LNd998w.MY3jR zDWsfFRp() {
            return new MY3jR();
        }
    }

    public static final void dUMDR3(TextScannerWithScannerXActivity textScannerWithScannerXActivity) {
        Toast.makeText(textScannerWithScannerXActivity, "Camera preview started", 0).show();
        UpDownAnimatingImageView upDownAnimatingImageView = textScannerWithScannerXActivity.netAnimationView;
        if (upDownAnimatingImageView != null) {
            upDownAnimatingImageView.playAnimation();
        }
    }

    public static final void fUgw8K(TextScannerWithScannerXActivity textScannerWithScannerXActivity) {
        try {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            xbU7b.eszJ2B0a(textScannerWithScannerXActivity.className, "startTextScanningWithDelay", "Starting text scanning with lifecycle owner: " + textScannerWithScannerXActivity);
            MY3jR mY3jR = textScannerWithScannerXActivity.textScanner;
            PreviewView previewView = null;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textScanner");
                mY3jR = null;
            }
            PreviewView previewView2 = textScannerWithScannerXActivity.previewView;
            if (previewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
            } else {
                previewView = previewView2;
            }
            mY3jR.eLbhX59K(textScannerWithScannerXActivity, previewView);
            UpDownAnimatingImageView upDownAnimatingImageView = textScannerWithScannerXActivity.netAnimationView;
            if (upDownAnimatingImageView != null) {
                upDownAnimatingImageView.playAnimation();
            }
            xbU7b.eszJ2B0a(textScannerWithScannerXActivity.className, "startTextScanningWithDelay", "Text scanning started successfully");
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(textScannerWithScannerXActivity.className, "startTextScanningWithDelay", "Error starting text scanning: " + e10.getMessage(), e10);
            Toast.makeText(textScannerWithScannerXActivity, "Error starting camera. Please try again.", 1).show();
        }
    }

    private final void fuOP47Cb() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "setupBottomSheet", "Setting up bottom sheet with help data");
        try {
            TextView textView = this.titleTextView;
            if (textView == null) {
                XbU7b.eLbhX59K(xbU7b, this.className, "setupBottomSheet", "titleTextView not initialized", null, 8, null);
                return;
            }
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                textView = null;
            }
            textView.setText(this.subtitleText);
            TextView textView3 = this.helpTitleTextView;
            if (textView3 != null) {
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("helpTitleTextView");
                    textView3 = null;
                }
                textView3.setText(this.helpTitle);
            }
            TextView textView4 = this.helpSubtitleTextView;
            if (textView4 != null) {
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("helpSubtitleTextView");
                    textView4 = null;
                }
                textView4.setText(this.helpSubtitle);
            }
            final N1vNRFSd n1vNRFSdEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a();
            if (this.helpImageUrl.length() > 0 && this.helpImageView != null) {
                xbU7b.eszJ2B0a(this.className, "setupBottomSheet", "Loading help image from URL: " + this.helpImageUrl);
                if (n1vNRFSdEszJ2B0a != null) {
                    try {
                        ImageView imageView = this.helpImageView;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("helpImageView");
                            imageView = null;
                        }
                        n1vNRFSdEszJ2B0a.loadImage(this, imageView, this.helpImageUrl);
                        xbU7b.zDWsfFRp(this.className, "setupBottomSheet", "Image loaded via communication interface: " + this.helpImageUrl);
                    } catch (Exception e10) {
                        XbU7b.eszJ2B0a.aXYSYCVY(this.className, "setupBottomSheet", "Error loading image via communication interface", e10);
                    }
                } else {
                    XbU7b.osx7Pl0E(xbU7b, this.className, "setupBottomSheet", "Communication interface not set, using placeholder image", null, 8, null);
                }
            }
            if (this.knowMoreTextView != null) {
                String str = this.knowMoreLink;
                if (str == null || str.length() == 0) {
                    TextView textView5 = this.knowMoreTextView;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("knowMoreTextView");
                    } else {
                        textView2 = textView5;
                    }
                    textView2.setVisibility(8);
                } else {
                    TextView textView6 = this.knowMoreTextView;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("knowMoreTextView");
                        textView6 = null;
                    }
                    textView6.setVisibility(0);
                    TextView textView7 = this.knowMoreTextView;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("knowMoreTextView");
                    } else {
                        textView2 = textView7;
                    }
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: Kn.NUIvmoc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            TextScannerWithScannerXActivity.rpQQ1bZ(this.njNibPNp, n1vNRFSdEszJ2B0a, view);
                        }
                    });
                }
            }
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "setupBottomSheet", "Bottom sheet setup completed");
        } catch (Exception e11) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "setupBottomSheet", "Error setting up bottom sheet", e11);
        }
    }

    private final void initializeViews() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "initializeViews", "Initializing UI components");
        try {
            this.previewView = (PreviewView) findViewById(Kn.AAnYcst.viewFinder);
            this.titleTextView = (TextView) findViewById(Kn.AAnYcst.titleTextView);
            this.helpTitleTextView = (TextView) findViewById(Kn.AAnYcst.helpTitleTextView);
            this.helpSubtitleTextView = (TextView) findViewById(Kn.AAnYcst.helpSubtitleTextView);
            this.helpImageView = (ImageView) findViewById(Kn.AAnYcst.helpImageView);
            this.knowMoreTextView = (TextView) findViewById(Kn.AAnYcst.knowMoreTextView);
            this.torchButton = (ImageView) findViewById(Kn.AAnYcst.torchButton);
            gWHlGdCk();
            ((ImageView) findViewById(Kn.AAnYcst.closeButton)).setOnClickListener(new View.OnClickListener() { // from class: Kn.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextScannerWithScannerXActivity.xDFeab8G(this.njNibPNp, view);
                }
            });
            xbU7b.eszJ2B0a(this.className, "initializeViews", "UI components initialized successfully");
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "initializeViews", "Error initializing views", e10);
            throw new RuntimeException("Failed to initialize views. Make sure the layout contains all required view IDs.", e10);
        }
    }

    public static final void jjhZYMmG(TextScannerWithScannerXActivity textScannerWithScannerXActivity, View view) {
        textScannerWithScannerXActivity.vuQglJb();
    }

    public static final void pLwVUFgf(TextScannerWithScannerXActivity textScannerWithScannerXActivity) {
        textScannerWithScannerXActivity.finish();
    }

    public static final void rIHX3(TextScannerWithScannerXActivity textScannerWithScannerXActivity) {
        textScannerWithScannerXActivity.finish();
    }

    public static final void rVVCuD(final TextScannerWithScannerXActivity textScannerWithScannerXActivity, String str) {
        Intent intent = new Intent();
        intent.putExtra("scanned_text", str);
        intent.putExtra("result_length", str.length());
        intent.putExtra("validation_method", textScannerWithScannerXActivity.vzUOf());
        textScannerWithScannerXActivity.setResult(-1, intent);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Kn.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                TextScannerWithScannerXActivity.pLwVUFgf(this.njNibPNp);
            }
        }, 200L);
    }

    public static final void rpQQ1bZ(TextScannerWithScannerXActivity textScannerWithScannerXActivity, N1vNRFSd n1vNRFSd, View view) {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(textScannerWithScannerXActivity.className, "setupBottomSheet", "Know More clicked: " + textScannerWithScannerXActivity.knowMoreLink);
        if (n1vNRFSd == null) {
            try {
                textScannerWithScannerXActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(textScannerWithScannerXActivity.knowMoreLink)));
                xbU7b.zDWsfFRp(textScannerWithScannerXActivity.className, "setupBottomSheet", "Successfully opened know more link: " + textScannerWithScannerXActivity.knowMoreLink);
                return;
            } catch (Exception e10) {
                XbU7b.eszJ2B0a.aXYSYCVY(textScannerWithScannerXActivity.className, "setupBottomSheet", "Error opening know more link: " + textScannerWithScannerXActivity.knowMoreLink, e10);
                Toast.makeText(textScannerWithScannerXActivity, "Unable to open link", 0).show();
                return;
            }
        }
        try {
            n1vNRFSd.openDeeplink(textScannerWithScannerXActivity, textScannerWithScannerXActivity.knowMoreLink, null);
            xbU7b.zDWsfFRp(textScannerWithScannerXActivity.className, "setupBottomSheet", "Successfully opened know more link via communication interface: " + textScannerWithScannerXActivity.knowMoreLink);
        } catch (Exception e11) {
            XbU7b.eszJ2B0a.aXYSYCVY(textScannerWithScannerXActivity.className, "setupBottomSheet", "Error opening know more link via communication interface: " + textScannerWithScannerXActivity.knowMoreLink, e11);
            try {
                textScannerWithScannerXActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(textScannerWithScannerXActivity.knowMoreLink)));
            } catch (Exception unused) {
                Toast.makeText(textScannerWithScannerXActivity, "Unable to open link", 0).show();
            }
        }
    }

    private final void t6vEnjR() {
        VVpVRy.dUI84(this, "android.permission.CAMERA", VVpVRy.MY3jR.CAMERA, "WALLET", Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN_WIDGET, Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, new LNd998w(), Boolean.FALSE);
    }

    public static final void utI2b6(final TextScannerWithScannerXActivity textScannerWithScannerXActivity, String str) {
        Intent intent = new Intent();
        intent.putExtra("scanned_text", str);
        intent.putExtra("result_length", str != null ? Integer.valueOf(str.length()) : null);
        intent.putExtra("validation_method", "timeout");
        intent.putExtra("timeout_reason", "No text detected within timeout period");
        textScannerWithScannerXActivity.setResult(-1, intent);
        XbU7b.eszJ2B0a.eszJ2B0a(textScannerWithScannerXActivity.className, "onTextRecognized", "Timeout result sent to calling activity");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: Kn.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                TextScannerWithScannerXActivity.rIHX3(this.njNibPNp);
            }
        }, 200L);
    }

    private final void vuQglJb() {
        if (!this.isTorchAvailable || this.textScanner == null) {
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "toggleTorch", "Cannot toggle torch - not available or scanner not initialized");
            return;
        }
        try {
            this.isTorchOn = !this.isTorchOn;
            D6.MY3jR.eszJ2B0a.eszJ2B0a().eszJ2B0a().qLLw0g(this.isTorchOn);
            wF4dOnYr();
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "toggleTorch", "Torch toggled to: " + this.isTorchOn);
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "toggleTorch", "Error toggling torch", e10);
            Toast.makeText(this, "Failed to toggle flash", 0).show();
        }
    }

    public static final void xDFeab8G(TextScannerWithScannerXActivity textScannerWithScannerXActivity, View view) {
        textScannerWithScannerXActivity.iKLSkMU1("cross button clicked");
        textScannerWithScannerXActivity.finish();
    }

    @Override // N6.AAnYcst
    public void bsO5Vo(J6.N1vNRFSd data) {
        final String str;
        Intrinsics.checkNotNullParameter(data, "data");
        final String strELbhX59K = data.eLbhX59K();
        if (Intrinsics.areEqual(strELbhX59K, "::SCANNER_ANALYSIS_TIMEOUT::")) {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "=== NO TEXT DETECTED MESSAGE ===");
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "Case 2: Timeout elapsed but insufficient samples for analysis");
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "Recommendation: Improve lighting, focus, or text clarity");
            N1vNRFSd n1vNRFSdEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a();
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "=== LOGGING SIGNAL EVENT: scan_failed ===");
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "Category: fmcg_scan, Action: scan_failed, Screen: scanning_text, VerticalId: TSC");
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "Label: Scan timeout - No text detected");
            xbU7b.eszJ2B0a(this.className, "onTextRecognized", "Event Map: " + this.eventMap);
            if (n1vNRFSdEszJ2B0a != null) {
                int iAXYSYCVY = data.aXYSYCVY();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iAXYSYCVY);
                n1vNRFSdEszJ2B0a.logSigEvent(this, "fmcg_scan", "scan_failed", "11", "", "", sb2.toString(), "scanning_text", "TSC", this.eventMap);
                xbU7b.zDWsfFRp(this.className, "onTextRecognized", "Signal Event logged: scan_failed (timeout)");
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("category", "fmcg_scan"), TuplesKt.to("action", "scan_failed"), TuplesKt.to("label", "11"), TuplesKt.to("label2", ""), TuplesKt.to("label3", ""), TuplesKt.to("value", "1"), TuplesKt.to("screenName", "scanning_text"), TuplesKt.to(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "TSC"));
                xbU7b.eszJ2B0a(this.className, "onTextRecognized", "=== LOGGING HE EVENT: scan_failed ===");
                xbU7b.eszJ2B0a(this.className, "onTextRecognized", "HE Event Map: " + mapMapOf);
                xbU7b.eszJ2B0a(this.className, "onTextRecognized", "HE Secondary Map: " + this.eventMap);
                n1vNRFSdEszJ2B0a.logHEEvent(mapMapOf, this.eventMap);
                xbU7b.zDWsfFRp(this.className, "onTextRecognized", "HE Event logged: scan_failed (timeout)");
            } else {
                XbU7b.osx7Pl0E(xbU7b, this.className, "onTextRecognized", "Communication interface is null, cannot log scan_failed events", null, 8, null);
            }
            runOnUiThread(new Runnable() { // from class: Kn.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    TextScannerWithScannerXActivity.utI2b6(this.njNibPNp, strELbhX59K);
                }
            });
            return;
        }
        String strReplace = this.dynamicTextScannerConfig.osx7Pl0E() ? strELbhX59K : new Regex("\\s").replace(strELbhX59K, "");
        this.lastValidText = strReplace;
        XbU7b xbU7b2 = XbU7b.eszJ2B0a;
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "=== FINAL OUTPUT TO CONSUMER ===");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Original text: '" + strELbhX59K + "'");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Cleaned text (final): '" + strReplace + "'");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Final text length: " + strReplace.length());
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Validation method: " + vzUOf());
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "=== END FINAL OUTPUT ===");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "=== AUTO-CAPTURE TRIGGERED ===");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Valid text found, automatically returning to caller");
        N1vNRFSd n1vNRFSdEszJ2B0a2 = W7Cnq5.eszJ2B0a.eszJ2B0a();
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "=== LOGGING SIGNAL EVENT: scan_completed ===");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Category: fmcg_scan, Action: scan_completed, Screen: scanning_text, VerticalId: TSC");
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Label: " + strReplace);
        xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "Event Map: " + this.eventMap);
        if (n1vNRFSdEszJ2B0a2 != null) {
            Float fEszJ2B0a = data.eszJ2B0a();
            String str2 = (fEszJ2B0a != null ? fEszJ2B0a.toString() : null);
            int iAXYSYCVY2 = data.aXYSYCVY();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(iAXYSYCVY2);
            str = strReplace;
            n1vNRFSdEszJ2B0a2.logSigEvent(this, "fmcg_scan", "scan_completed", str2, "", "", sb3.toString(), "scanning_text", "TSC", this.eventMap);
            xbU7b2.zDWsfFRp(this.className, "onTextRecognized", "Signal Event logged: scan_completed with text: '" + str + "'");
            Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("category", "fmcg_scan"), TuplesKt.to("action", "scan_completed"), TuplesKt.to("label", str), TuplesKt.to("label2", ""), TuplesKt.to("label3", ""), TuplesKt.to("value", "1"), TuplesKt.to("screenName", "scanning_text"), TuplesKt.to(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "TSC"));
            xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "=== LOGGING HE EVENT: scan_completed ===");
            xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "HE Event Map: " + mapMapOf2);
            xbU7b2.eszJ2B0a(this.className, "onTextRecognized", "HE Secondary Map: " + this.eventMap);
            n1vNRFSdEszJ2B0a2.logHEEvent(mapMapOf2, this.eventMap);
            xbU7b2.zDWsfFRp(this.className, "onTextRecognized", "HE Event logged: scan_completed with text: '" + str + "'");
        } else {
            str = strReplace;
            XbU7b.osx7Pl0E(xbU7b2, this.className, "onTextRecognized", "Communication interface is null, cannot log scan_completed events", null, 8, null);
        }
        runOnUiThread(new Runnable() { // from class: Kn.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                TextScannerWithScannerXActivity.rVVCuD(this.njNibPNp, str);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0122  */
    /* JADX WARN: Code duplicated, block: B:17:0x0125  */
    /* JADX WARN: Code duplicated, block: B:20:0x013e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0141  */
    /* JADX WARN: Code duplicated, block: B:24:0x015a  */
    /* JADX WARN: Code duplicated, block: B:26:0x016f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0190  */
    /* JADX WARN: Code duplicated, block: B:31:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:33:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:35:0x024c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0254  */
    /* JADX WARN: Code duplicated, block: B:39:0x02aa  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x015a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0190, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x01f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0254, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x02aa, please report this as an issue */
    public final M6.RFQ3AA8 c7YX1WU9(JSONObject json) {
        Long l10;
        String str;
        Object obj;
        Object obj2;
        String str2;
        Long l11;
        String strOptString = json.optString("length", AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strOptString);
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 16;
        String strOptString2 = json.optString("scannerType", "ALPHANUMERIC");
        String strOptString3 = json.optString("regex", "");
        String strOptString4 = json.optString("confidenceLevel", "0.85");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        float fLMYBjm1Z = lMYBjm1Z(strOptString4);
        String strOptString5 = json.optString("processingIntervalMs", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        Long longOrNull = StringsKt.toLongOrNull(strOptString5);
        String strOptString6 = json.optString("minSampleCount", "");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        Integer intOrNull2 = StringsKt.toIntOrNull(strOptString6);
        String strOptString7 = json.optString("maxSampleCount", "");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        Integer intOrNull3 = StringsKt.toIntOrNull(strOptString7);
        String strOptString8 = json.optString("frequencyAnalysisTimeoutMs", "");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        Long longOrNull2 = StringsKt.toLongOrNull(strOptString8);
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "=== Creating Dynamic Configuration ===");
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Exact Length: " + iIntValue);
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Scanner Type: " + strOptString2);
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Regex: " + strOptString3);
        int i10 = (int) (((float) 100) * fLMYBjm1Z);
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Confidence Level: " + fLMYBjm1Z + " (" + i10 + "%)");
        String str3 = this.className;
        if (longOrNull != null) {
            l10 = longOrNull2;
            str = longOrNull.longValue() + "ms";
            if (str == null) {
            }
            xbU7b.eszJ2B0a(str3, "createConfigFromJson", "Custom Processing Interval: " + str);
            String str4 = this.className;
            if (intOrNull2 == null) {
                obj = "default (5)";
            } else {
                obj = intOrNull2;
            }
            xbU7b.eszJ2B0a(str4, "createConfigFromJson", "Custom Min Sample Count: " + obj);
            String str5 = this.className;
            if (intOrNull3 == null) {
                obj2 = "default (50)";
            } else {
                obj2 = intOrNull3;
            }
            xbU7b.eszJ2B0a(str5, "createConfigFromJson", "Custom Max Sample Count: " + obj2);
            String str6 = this.className;
            if (l10 != null) {
                str2 = l10.longValue() + "ms";
                if (str2 == null) {
                    str2 = "default (4000ms)";
                }
            } else {
                str2 = "default (4000ms)";
            }
            xbU7b.eszJ2B0a(str6, "createConfigFromJson", "Custom Frequency Analysis Timeout: " + str2);
            Intrinsics.checkNotNull(strOptString3);
            if (strOptString3.length() > 0) {
                xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using custom regex configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
                return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, strOptString3, longOrNull, intOrNull2, intOrNull3, l10), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108862, null);
            }
            l11 = l10;
            if (StringsKt.equals(strOptString2, "NUMERIC", true)) {
                xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using NUMERIC ONLY configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
                return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, "^[0-9]+$", longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108836, null);
            }
            if (StringsKt.equals(strOptString2, "ALPHABETIC", true)) {
                xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using ALPHABETIC ONLY configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
                return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, "^[A-Za-z]+$", longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108836, null);
            }
            xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using ALPHANUMERIC configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, null, longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108862, null);
        }
        l10 = longOrNull2;
        str = "auto-calculated";
        xbU7b.eszJ2B0a(str3, "createConfigFromJson", "Custom Processing Interval: " + str);
        String str7 = this.className;
        if (intOrNull2 == null) {
            obj = "default (5)";
        } else {
            obj = intOrNull2;
        }
        xbU7b.eszJ2B0a(str7, "createConfigFromJson", "Custom Min Sample Count: " + obj);
        String str8 = this.className;
        if (intOrNull3 == null) {
            obj2 = "default (50)";
        } else {
            obj2 = intOrNull3;
        }
        xbU7b.eszJ2B0a(str8, "createConfigFromJson", "Custom Max Sample Count: " + obj2);
        String str9 = this.className;
        if (l10 != null) {
            str2 = l10.longValue() + "ms";
            if (str2 == null) {
                str2 = "default (4000ms)";
            }
        } else {
            str2 = "default (4000ms)";
        }
        xbU7b.eszJ2B0a(str9, "createConfigFromJson", "Custom Frequency Analysis Timeout: " + str2);
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() > 0) {
            xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using custom regex configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, strOptString3, longOrNull, intOrNull2, intOrNull3, l10), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108862, null);
        }
        l11 = l10;
        if (StringsKt.equals(strOptString2, "NUMERIC", true)) {
            xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using NUMERIC ONLY configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, "^[0-9]+$", longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108836, null);
        }
        if (StringsKt.equals(strOptString2, "ALPHABETIC", true)) {
            xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using ALPHABETIC ONLY configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, "^[A-Za-z]+$", longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108836, null);
        }
        xbU7b.eszJ2B0a(this.className, "createConfigFromJson", "Using ALPHANUMERIC configuration with confidence: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        return M6.RFQ3AA8.ivfTYNl(unpHX(fLMYBjm1Z, null, longOrNull, intOrNull2, intOrNull3, l11), iIntValue, false, null, false, false, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f, 0L, 0, false, 0L, 0, 0, 0, 0, 0, 0, 0, false, false, false, 67108862, null);
    }

    public final void e6J7pX() {
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "startTextScanningWithDelay", "=== STARTING TEXT SCANNING WITH DELAY ===");
        new Handler(getMainLooper()).postDelayed(new Runnable() { // from class: Kn.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                TextScannerWithScannerXActivity.fUgw8K(this.njNibPNp);
            }
        }, 200L);
    }

    @Override // N6.AAnYcst
    public void eLbhX59K() {
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onCameraPreviewStreamingStarted", "Camera preview started successfully");
        runOnUiThread(new Runnable() { // from class: Kn.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                TextScannerWithScannerXActivity.dUMDR3(this.njNibPNp);
            }
        });
    }

    public final void gWHlGdCk() {
        boolean zHasSystemFeature = getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        this.isTorchAvailable = zHasSystemFeature;
        ImageView imageView = null;
        if (zHasSystemFeature) {
            ImageView imageView2 = this.torchButton;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("torchButton");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            ImageView imageView3 = this.torchButton;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("torchButton");
            } else {
                imageView = imageView3;
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: Kn.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextScannerWithScannerXActivity.jjhZYMmG(this.njNibPNp, view);
                }
            });
            wF4dOnYr();
        } else {
            ImageView imageView4 = this.torchButton;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("torchButton");
            } else {
                imageView = imageView4;
            }
            imageView.setVisibility(8);
        }
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "initializeTorchButton", "Torch button initialized, available: " + this.isTorchAvailable);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public final void iKLSkMU1(String label) {
        N1vNRFSd n1vNRFSdEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a();
        if (n1vNRFSdEszJ2B0a == null) {
            XbU7b.osx7Pl0E(XbU7b.eszJ2B0a, this.className, "logScreenCloseEvent", "Communication interface is null, cannot log screen_close events", null, 8, null);
            return;
        }
        n1vNRFSdEszJ2B0a.logSigEvent(this, "fmcg_scan", "screen_close", label, "", "", "0", "scanning_text", "TSC", this.eventMap);
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.zDWsfFRp(this.className, "logScreenCloseEvent", "Signal Event logged: screen_close, label: " + label);
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("category", "fmcg_scan"), TuplesKt.to("action", "screen_close"), TuplesKt.to("label", label), TuplesKt.to("label2", ""), TuplesKt.to("label3", ""), TuplesKt.to("value", "0"), TuplesKt.to("screenName", "scanning_text"), TuplesKt.to(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "TSC"));
        xbU7b.eszJ2B0a(this.className, "logScreenCloseEvent", "=== LOGGING HE EVENT: screen_close ===");
        xbU7b.eszJ2B0a(this.className, "logScreenCloseEvent", "HE Event Map: " + mapMapOf);
        xbU7b.eszJ2B0a(this.className, "logScreenCloseEvent", "HE Secondary Map: " + this.eventMap);
        n1vNRFSdEszJ2B0a.logHEEvent(mapMapOf, this.eventMap);
        xbU7b.zDWsfFRp(this.className, "logScreenCloseEvent", "HE Event logged: screen_close, label: " + label);
    }

    public final void j22Ow9vN() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "setupTextScanner", "Setting up ScannerX text scanning");
        try {
            if (this.previewView == null) {
                XbU7b.eLbhX59K(xbU7b, this.className, "setupTextScanner", "previewView not initialized", null, 8, null);
                Toast.makeText(this, "Error: Camera preview not available", 1).show();
                return;
            }
            rNBr2J6();
            MY3jR mY3jRAXYSYCVY = N6.RFQ3AA8.aXYSYCVY(N6.RFQ3AA8.eszJ2B0a, this, this.dynamicTextScannerConfig, null, null, null, 28, null);
            this.textScanner = mY3jRAXYSYCVY;
            if (mY3jRAXYSYCVY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textScanner");
                mY3jRAXYSYCVY = null;
            }
            mY3jRAXYSYCVY.aXYSYCVY(this);
            xbU7b.eszJ2B0a(this.className, "setupTextScanner", "TextScanner created with dynamic config");
            jac3rpKK();
            e6J7pX();
            xbU7b.zDWsfFRp(this.className, "setupTextScanner", "ScannerX text scanning setup completed");
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "setupTextScanner", "Error setting up text scanner", e10);
            tsE7SX(e10);
        }
    }

    public final void jac3rpKK() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "ensureCameraResourcesAreReleased", "=== ENSURING CAMERA RESOURCES ARE RELEASED ===");
        try {
            D6.MY3jR mY3jREszJ2B0a = D6.MY3jR.eszJ2B0a.eszJ2B0a();
            mY3jREszJ2B0a.eLbhX59K();
            xbU7b.eszJ2B0a(this.className, "ensureCameraResourcesAreReleased", "Stopped existing barcode scanning");
            mY3jREszJ2B0a.eszJ2B0a().wtGiK9b();
            xbU7b.eszJ2B0a(this.className, "ensureCameraResourcesAreReleased", "Unbound camera from previous scanner");
            Thread.sleep(100L);
        } catch (Exception e10) {
            XbU7b.osx7Pl0E(XbU7b.eszJ2B0a, this.className, "ensureCameraResourcesAreReleased", "Error during camera resource cleanup (this is usually safe to ignore): " + e10.getMessage(), null, 8, null);
        }
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "ensureCameraResourcesAreReleased", "=== CAMERA RESOURCES CLEANUP COMPLETE ===");
    }

    public final float lMYBjm1Z(String confidenceLevelStr) {
        if (StringsKt.toFloatOrNull(confidenceLevelStr) != null) {
            return Math.max(0.0f, Math.min(1.0f, Float.parseFloat(confidenceLevelStr)));
        }
        if (StringsKt.equals(confidenceLevelStr, "high", true)) {
            return 0.75f;
        }
        if (StringsKt.equals(confidenceLevelStr, "balanced", true)) {
            return 0.5f;
        }
        if (StringsKt.equals(confidenceLevelStr, "permissive", true)) {
            return 0.25f;
        }
        return StringsKt.equals(confidenceLevelStr, "ultra", true) ? 0.1f : 0.85f;
    }

    public final M6.LNd998w nhkrxQ() {
        return new RFQ3AA8();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "onBackPressed", "onBackPressed called");
        iKLSkMU1("back button clicked");
        setResult(0);
        xbU7b.eszJ2B0a(this.className, "onBackPressed", "Result set to CANCELED, finishing activity");
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        TextScannerWithScannerXActivity textScannerWithScannerXActivity;
        XbU7b xbU7b;
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onCreate", "Activity starting");
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 16);
        }
        setContentView(Kn.RFQ3AA8.ts_activity);
        try {
            if (p763z6.AAnYcst.Provider.eszJ2B0a() == p763z6.AAnYcst.HIGH) {
                sRtu3PUY();
            }
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.ivfTYNl(this.className, "onCreate", "Unable to determine device performance class, skipping animation", e10);
        }
        String stringExtra = getIntent().getStringExtra("config_json");
        if (stringExtra != null) {
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onCreate", "JSON configuration provided");
            qfNLGfG(stringExtra);
            pJRO5(stringExtra);
        } else {
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onCreate", "No JSON configuration provided, using default settings");
        }
        initializeViews();
        fuOP47Cb();
        ytgMq();
        N1vNRFSd n1vNRFSdEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a();
        XbU7b xbU7b2 = XbU7b.eszJ2B0a;
        xbU7b2.eszJ2B0a(this.className, "onCreate", "=== LOGGING SIGNAL EVENT: screen_open ===");
        xbU7b2.eszJ2B0a(this.className, "onCreate", "Category: fmcg_scan, Action: screen_open, Screen: scanning_text, VerticalId: TSC");
        xbU7b2.eszJ2B0a(this.className, "onCreate", "Event Map: " + this.eventMap);
        if (n1vNRFSdEszJ2B0a != null) {
            n1vNRFSdEszJ2B0a.logSigEvent(this, "fmcg_scan", "screen_open", "Text scanner opened", "", "", "", "scanning_text", "TSC", this.eventMap);
            textScannerWithScannerXActivity = this;
            xbU7b2.zDWsfFRp(textScannerWithScannerXActivity.className, "onCreate", "Signal Event logged: screen_open");
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("category", "fmcg_scan"), TuplesKt.to("action", "screen_open"), TuplesKt.to("label", "Text scanner opened"), TuplesKt.to("label2", ""), TuplesKt.to("label3", ""), TuplesKt.to("value", ""), TuplesKt.to("screenName", "scanning_text"), TuplesKt.to(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "TSC"));
            xbU7b2.eszJ2B0a(textScannerWithScannerXActivity.className, "onCreate", "=== LOGGING HE EVENT: screen_open ===");
            xbU7b2.eszJ2B0a(textScannerWithScannerXActivity.className, "onCreate", "HE Event Map: " + mapMapOf);
            xbU7b2.eszJ2B0a(textScannerWithScannerXActivity.className, "onCreate", "HE Secondary Map: " + textScannerWithScannerXActivity.eventMap);
            n1vNRFSdEszJ2B0a.logHEEvent(mapMapOf, textScannerWithScannerXActivity.eventMap);
            xbU7b2.zDWsfFRp(textScannerWithScannerXActivity.className, "onCreate", "HE Event logged: screen_open");
            xbU7b = xbU7b2;
        } else {
            textScannerWithScannerXActivity = this;
            xbU7b = xbU7b2;
            XbU7b.osx7Pl0E(xbU7b, textScannerWithScannerXActivity.className, "onCreate", "Communication interface is null, cannot log screen_open events", null, 8, null);
        }
        xbU7b.zDWsfFRp(textScannerWithScannerXActivity.className, "onCreate", "Activity setup completed");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "onDestroy", "Activity being destroyed");
        super.onDestroy();
        MY3jR mY3jR = this.textScanner;
        if (mY3jR != null) {
            if (mY3jR == null) {
                try {
                    Intrinsics.throwUninitializedPropertyAccessException("textScanner");
                    mY3jR = null;
                } catch (Exception e10) {
                    XbU7b.eszJ2B0a.ivfTYNl(this.className, "onDestroy", "Error stopping text scanner", e10);
                }
            }
            mY3jR.eszJ2B0a();
            xbU7b.eszJ2B0a(this.className, "onDestroy", "Text scanning stopped");
        }
        try {
            PreviewView previewView = this.previewView;
            if (previewView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                previewView = null;
            }
            previewView.setController(null);
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onDestroy", "Camera controller cleared from preview view");
        } catch (Exception e11) {
            XbU7b.eszJ2B0a.ivfTYNl(this.className, "onDestroy", "Error clearing camera controller", e11);
        }
        UpDownAnimatingImageView upDownAnimatingImageView = this.netAnimationView;
        if (upDownAnimatingImageView != null) {
            upDownAnimatingImageView.clearAnimation();
        }
        XbU7b xbU7b2 = XbU7b.eszJ2B0a;
        xbU7b2.zDWsfFRp(this.className, "onDestroy", "=== TEXTSCANNER LIFECYCLE SUMMARY ===");
        xbU7b2.zDWsfFRp(this.className, "onDestroy", "Signal Events logged: screen_open → scan_completed/scan_failed → screen_close");
        xbU7b2.zDWsfFRp(this.className, "onDestroy", "HE Events logged: screen_open → scan_completed/scan_failed → screen_close");
        xbU7b2.zDWsfFRp(this.className, "onDestroy", "Event configuration used: " + this.eventMap);
        xbU7b2.zDWsfFRp(this.className, "onDestroy", "Activity destruction completed");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "onPause", "Activity pausing");
        super.onPause();
        if (this.isTorchOn) {
            try {
                D6.MY3jR.eszJ2B0a.eszJ2B0a().eszJ2B0a().qLLw0g(false);
                this.isTorchOn = false;
                wF4dOnYr();
                xbU7b.eszJ2B0a(this.className, "onPause", "Torch turned off");
            } catch (Exception e10) {
                XbU7b.eszJ2B0a.ivfTYNl(this.className, "onPause", "Error turning off torch", e10);
            }
        }
        if (this.textScanner != null) {
            try {
                XbU7b.eszJ2B0a.eszJ2B0a(this.className, "onPause", "Text scanning paused");
            } catch (Exception e11) {
                XbU7b.eszJ2B0a.ivfTYNl(this.className, "onPause", "Error pausing text scanner", e11);
            }
        }
        UpDownAnimatingImageView upDownAnimatingImageView = this.netAnimationView;
        if (upDownAnimatingImageView != null) {
            upDownAnimatingImageView.clearAnimation();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "onResume", "Activity resuming");
        super.onResume();
        if (this.textScanner != null) {
            try {
                xbU7b.eszJ2B0a(this.className, "onResume", "Text scanning resumed");
            } catch (Exception e10) {
                XbU7b.eszJ2B0a.ivfTYNl(this.className, "onResume", "Error resuming text scanner", e10);
            }
        }
    }

    public final M6.MY3jR qLTwSRg() {
        return new AAnYcst();
    }

    public final void qfNLGfG(String jsonString) {
        String str;
        try {
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== JSON Configuration Received ===");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Raw JSON: " + jsonString);
            JSONObject jSONObject = new JSONObject(jsonString);
            String strOptString = jSONObject.optString("length", "Not specified");
            String strOptString2 = jSONObject.optString("scannerType", "Not specified");
            String strOptString3 = jSONObject.optString("title", "Not specified");
            String strOptString4 = jSONObject.optString("subTitle", "Not specified");
            String strOptString5 = jSONObject.optString("regex", "Not specified");
            String strOptString6 = jSONObject.optString("confidenceLevel", "Not specified");
            String strOptString7 = jSONObject.optString("processingIntervalMs", "Not specified");
            String strOptString8 = jSONObject.optString("minSampleCount", "Not specified");
            String strOptString9 = jSONObject.optString("maxSampleCount", "Not specified");
            String strOptString10 = jSONObject.optString("frequencyAnalysisTimeoutMs", "Not specified");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== Mandatory Parameters ===");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Length: " + strOptString);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Scanner Type: " + strOptString2);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== Optional Parameters ===");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Confidence Level: " + strOptString6);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Processing Interval: " + strOptString7 + "ms");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Min Sample Count: " + strOptString8);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Max Sample Count: " + strOptString9);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Frequency Analysis Timeout: " + strOptString10 + "ms");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== UI Parameters ===");
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Title: " + strOptString3);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Sub Title: " + strOptString4);
            xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Regex Pattern: " + strOptString5);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("help");
            if (jSONObjectOptJSONObject != null) {
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== Help Information ===");
                str = "Not specified";
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Image URL: " + jSONObjectOptJSONObject.optString("image_url", str));
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Help Title: " + jSONObjectOptJSONObject.optString("title", str));
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Help Subtitle: " + jSONObjectOptJSONObject.optString("subtitle", str));
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "Know More Link: " + jSONObjectOptJSONObject.optString("knowmorelink", str));
            } else {
                str = "Not specified";
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "No help information provided");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(GAUtil.EVENT);
            if (jSONObjectOptJSONObject2 != null) {
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "=== Event Information ===");
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString11 = jSONObjectOptJSONObject2.optString(next, str);
                    XbU7b.eszJ2B0a.eszJ2B0a(this.className, "logJsonConfiguration", "Event Key '" + next + "': " + strOptString11);
                }
            } else {
                xbU7b.eszJ2B0a(this.className, "logJsonConfiguration", "No event information provided");
            }
            XbU7b.eszJ2B0a.eszJ2B0a(this.className, "logJsonConfiguration", "=== End Configuration ===");
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "logJsonConfiguration", "Error parsing JSON configuration", e10);
        }
    }

    public final void rNBr2J6() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "initializePaytmScannerIfNeeded", "Initializing PaytmScanner with custom specifications");
        try {
            XR9Xco.MY3jR mY3jR = XR9Xco.MY3jR.eszJ2B0a;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            D6.MY3jR.eszJ2B0a.aXYSYCVY(mY3jR.eszJ2B0a(applicationContext, nhkrxQ(), qLTwSRg()));
            xbU7b.zDWsfFRp(this.className, "initializePaytmScannerIfNeeded", "PaytmScanner initialized with custom specifications");
            jac3rpKK();
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "initializePaytmScannerIfNeeded", "Error initializing PaytmScanner", e10);
            throw new RuntimeException("Failed to initialize camera resources for text scanning", e10);
        }
    }

    public final void sRtu3PUY() {
        ViewGroup viewGroup = (ViewGroup) findViewById(Kn.AAnYcst.viewFinder);
        UpDownAnimatingImageView upDownAnimatingImageView = new UpDownAnimatingImageView(this, null, 0, 6, null);
        if (Build.VERSION.SDK_INT >= 26) {
            upDownAnimatingImageView.setFocusable(0);
        }
        upDownAnimatingImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        upDownAnimatingImageView.setImageResource(Kn.MY3jR.ts_scan_animation_pattern);
        upDownAnimatingImageView.setVisibility(8);
        this.netAnimationView = upDownAnimatingImageView;
        viewGroup.addView(upDownAnimatingImageView, new ViewGroup.LayoutParams(-1, Ln.MY3jR.eszJ2B0a(BR.viewModel)));
    }

    public final String tEbMphw() {
        if (Intrinsics.areEqual(this.dynamicTextScannerConfig.oZ7qYn(), "^[0-9]+$")) {
            return "NUMERIC";
        }
        if (Intrinsics.areEqual(this.dynamicTextScannerConfig.oZ7qYn(), "^[A-Za-z]+$")) {
            return "ALPHABETIC";
        }
        return this.dynamicTextScannerConfig.dUI84() ? "ALPHANUMERIC" : "CUSTOM";
    }

    public final void tsE7SX(Exception error) {
        String str;
        XbU7b.eszJ2B0a.aXYSYCVY(this.className, "handleTextScannerSetupError", "Handling text scanner setup error", error);
        String message = error.getMessage();
        if (message == null || !StringsKt.contains((CharSequence) message, (CharSequence) "camera", true)) {
            String message2 = error.getMessage();
            if (message2 == null || !StringsKt.contains((CharSequence) message2, (CharSequence) "permission", true)) {
                String message3 = error.getMessage();
                if (message3 == null || !StringsKt.contains((CharSequence) message3, (CharSequence) "lifecycle", true)) {
                    str = "Error initializing text scanner: " + error.getMessage();
                } else {
                    str = "Camera is busy. Please close other scanner apps and try again.";
                }
            } else {
                str = "Camera permission required. Please grant camera permission and try again.";
            }
        } else {
            str = "Camera initialization failed. Please check camera permissions and try again.";
        }
        Toast.makeText(this, str, 1).show();
        setResult(0);
        finish();
    }

    public final M6.RFQ3AA8 unpHX(float confidenceLevel, String customRegex, Long customProcessingInterval, Integer customMinSampleCount, Integer customMaxSampleCount, Long customFrequencyAnalysisTimeout) {
        long jLongValue;
        float f10 = confidenceLevel - 0.05f;
        float fMax = Math.max(0.05f, f10);
        float fMax2 = Math.max(0.01f, confidenceLevel - 0.15f);
        float fMax3 = Math.max(0.03f, confidenceLevel - 0.1f);
        float fMax4 = Math.max(0.05f, f10);
        float fMax5 = Math.max(0.01f, confidenceLevel - 0.2f);
        if (customProcessingInterval != null) {
            jLongValue = customProcessingInterval.longValue();
        } else if (confidenceLevel <= 0.2f) {
            jLongValue = 25;
        } else if (confidenceLevel <= 0.4f) {
            jLongValue = 50;
        } else {
            jLongValue = confidenceLevel <= 0.6f ? 75L : 100L;
        }
        int iIntValue = customMinSampleCount != null ? customMinSampleCount.intValue() : 5;
        int iIntValue2 = customMaxSampleCount != null ? customMaxSampleCount.intValue() : 50;
        long jLongValue2 = customFrequencyAnalysisTimeout != null ? customFrequencyAnalysisTimeout.longValue() : 4000L;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        float f11 = 100;
        xbU7b.eszJ2B0a(this.className, "createConfigWithConfidence", "Confidence thresholds - Line: " + ((int) (fMax * f11)) + "%, Element: " + ((int) (confidenceLevel * f11)) + "%, Min: " + ((int) (fMax2 * f11)) + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        String str = this.className;
        int i10 = (int) (fMax3 * f11);
        int i11 = (int) (fMax5 * f11);
        StringBuilder sb2 = new StringBuilder();
        long j10 = jLongValue2;
        sb2.append("Dot-matrix thresholds - Line: ");
        sb2.append(i10);
        sb2.append("%, Element: ");
        sb2.append(i10);
        sb2.append("%, Min: ");
        sb2.append(i11);
        sb2.append(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        xbU7b.eszJ2B0a(str, "createConfigWithConfidence", sb2.toString());
        xbU7b.eszJ2B0a(this.className, "createConfigWithConfidence", "Processing interval: " + jLongValue + "ms " + (customProcessingInterval != null ? "(custom)" : "(auto-calculated)"));
        xbU7b.eszJ2B0a(this.className, "createConfigWithConfidence", "Bayesian analysis - Min samples: " + iIntValue + " " + (customMinSampleCount != null ? "(custom)" : "(default)"));
        xbU7b.eszJ2B0a(this.className, "createConfigWithConfidence", "Bayesian analysis - Max samples: " + iIntValue2 + " " + (customMaxSampleCount != null ? "(custom)" : "(default)"));
        xbU7b.eszJ2B0a(this.className, "createConfigWithConfidence", "Bayesian analysis - Timeout: " + j10 + "ms " + (customFrequencyAnalysisTimeout == null ? "(default)" : "(custom)"));
        return new M6.RFQ3AA8(16, customRegex == null, customRegex, false, false, fMax, confidenceLevel, fMax2, true, fMax3, fMax4, fMax5, jLongValue, 999, confidenceLevel > 0.6f, j10, iIntValue, iIntValue2, 640, 480, confidenceLevel <= 0.3f ? 8 : 12, 1280, 720, true, true, true);
    }

    public final String vzUOf() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.dynamicTextScannerConfig.rjljd6i())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int iRjljd6i = (int) (this.dynamicTextScannerConfig.rjljd6i() * 100);
        if (this.dynamicTextScannerConfig.oZ7qYn() != null) {
            return "regex: " + this.dynamicTextScannerConfig.oZ7qYn() + " + exact length: " + this.dynamicTextScannerConfig.jAM6dcNA() + " + confidence: " + str + " (" + iRjljd6i + "%)";
        }
        return "exact length: " + this.dynamicTextScannerConfig.jAM6dcNA() + " + scanner type: " + tEbMphw() + " + confidence: " + str + " (" + iRjljd6i + "%)";
    }

    public final void wF4dOnYr() {
        ImageView imageView = this.torchButton;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("torchButton");
            imageView = null;
        }
        imageView.setImageResource(this.isTorchOn ? Kn.MY3jR.ts_ic_torch_on : Kn.MY3jR.ts_ic_torch_off);
        ImageView imageView3 = this.torchButton;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("torchButton");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setContentDescription(getString(this.isTorchOn ? Kn.LNd998w.tb_flash_on : Kn.LNd998w.flash_off));
    }

    public final void ytgMq() {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.eszJ2B0a(this.className, "checkAndRequestCameraPermission", "Checking camera permission");
        if (checkSelfPermission("android.permission.CAMERA") == 0) {
            xbU7b.eszJ2B0a(this.className, "checkAndRequestCameraPermission", "Camera permission already granted");
            j22Ow9vN();
        } else if (shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            xbU7b.eszJ2B0a(this.className, "checkAndRequestCameraPermission", "Should show camera permission rationale");
            t6vEnjR();
        } else {
            xbU7b.eszJ2B0a(this.className, "checkAndRequestCameraPermission", "Requesting camera permission");
            t6vEnjR();
        }
    }

    public final void pJRO5(String jsonString) {
        XbU7b.eszJ2B0a.eszJ2B0a(this.className, "parseConfiguration", "Starting configuration parsing");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            this.dynamicTextScannerConfig = c7YX1WU9(jSONObject);
            this.titleText = jSONObject.optString("title", "Text Scanner");
            this.subtitleText = jSONObject.optString("subTitle", "Scan the text");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("help");
            if (jSONObjectOptJSONObject != null) {
                this.helpTitle = jSONObjectOptJSONObject.optString("title", "Where to find the code?");
                this.helpSubtitle = jSONObjectOptJSONObject.optString("subtitle", "Codes can only be found inside bottle wrapper with the Paytm logo.");
                this.helpImageUrl = jSONObjectOptJSONObject.optString("image_url", "");
                this.knowMoreLink = jSONObjectOptJSONObject.optString("knowmorelink", "");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(GAUtil.EVENT);
            if (jSONObjectOptJSONObject2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObjectOptJSONObject2.optString(next, "");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        linkedHashMap.put(next, strOptString);
                    }
                }
                this.eventMap = MapsKt.toMap(linkedHashMap);
            }
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            xbU7b.eszJ2B0a(this.className, "parseConfiguration", "Configuration parsed successfully");
            xbU7b.eszJ2B0a(this.className, "parseConfiguration", "Dynamic Config: " + this.dynamicTextScannerConfig);
            xbU7b.eszJ2B0a(this.className, "parseConfiguration", "UI Config - Title: " + this.titleText + ", Subtitle: " + this.subtitleText);
            xbU7b.eszJ2B0a(this.className, "parseConfiguration", "Help Config - Title: " + this.helpTitle + ", Subtitle: " + this.helpSubtitle + ", ImageURL: " + this.helpImageUrl + ", KnowMore: " + this.knowMoreLink);
            String str = this.className;
            Map map = this.eventMap;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Event Config - EventMap: ");
            sb2.append(map);
            xbU7b.eszJ2B0a(str, "parseConfiguration", sb2.toString());
        } catch (Exception e10) {
            XbU7b.eszJ2B0a.aXYSYCVY(this.className, "parseConfiguration", HKdYpEQOaC.okwptH, e10);
            this.dynamicTextScannerConfig = M6.RFQ3AA8.nyeBEo.eszJ2B0a();
        }
    }
}
