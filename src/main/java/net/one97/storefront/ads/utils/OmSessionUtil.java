package net.one97.storefront.ads.utils;

import android.content.Context;
import android.content.res.AssetManager;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.SFConstants;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/ads/utils/OmSessionUtil;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "jsData", "", "JS_FILE", "JS_FILE_TEST", "jsLoadRetries", "", "init", "", "getJsData", "readJsFile", "inStream", "Ljava/io/InputStream;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmSessionUtil {
    public static final int $stable = 8;
    private final String JS_FILE = "omsdk_v1.js";
    private final String JS_FILE_TEST = "paytm-omsdk.js";
    private final Context context;
    private String jsData;
    private int jsLoadRetries;

    public OmSessionUtil(Context context) {
        this.context = context;
    }

    private final String readJsFile(InputStream inStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inStream, Charsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            char[] cArr = new char[8192];
            for (int i10 = bufferedReader.read(cArr, 0, 8192); i10 > 0; i10 = bufferedReader.read(cArr, 0, 8192)) {
                sb2.append(cArr, 0, i10);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CloseableKt.closeFinally(inStream, null);
            return string;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(inStream, th2);
                throw th3;
            }
        }
    }

    public final String getJsData() {
        if (this.jsData == null && this.jsLoadRetries < 5) {
            init();
        }
        return this.jsData;
    }

    public final boolean init() {
        boolean zQ1ORKN;
        AssetManager assets;
        AssetManager assets2;
        try {
            Context context = this.context;
            InputStream inputStreamOpen = null;
            InputStream inputStreamOpen2 = (context == null || (assets2 = context.getAssets()) == null) ? null : assets2.open(this.JS_FILE);
            if (StringsKt.equals(SFArtifact.getInstance().getCommunicationListener().getBuildType(), "release", true)) {
                zQ1ORKN = false;
            } else {
                C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
                Context context2 = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                zQ1ORKN = C6.AAnYcst.q1ORKN(mY3jR.dUI84(context2, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH), SFConstants.IGNORE_JS_FILE_IN_OM_SDK, false, false, 4, null);
            }
            if (zQ1ORKN) {
                this.jsData = readJsFile(inputStreamOpen2);
            } else {
                Context context3 = this.context;
                if (context3 != null && (assets = context3.getAssets()) != null) {
                    inputStreamOpen = assets.open(this.JS_FILE_TEST);
                }
                this.jsData = readJsFile(inputStreamOpen2) + readJsFile(inputStreamOpen);
            }
            this.jsLoadRetries++;
            return true;
        } catch (IOException unused) {
            this.jsLoadRetries++;
            return false;
        }
    }
}
