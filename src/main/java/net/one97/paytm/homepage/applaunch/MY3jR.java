package net.one97.paytm.homepage.applaunch;

import D7.GU39Hcg;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.homepage.utils.Lx1jI;
import net.one97.storefront.listeners.IHomeTraceListener;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001f¨\u0006%"}, d2 = {"Lnet/one97/paytm/homepage/applaunch/MY3jR;", "Lnet/one97/paytm/homepage/fragment/MY3jR;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "mEx3H", "k1LND7E1", "fNlKEW8", "LD7/RFQ3AA8;", "trace", "ekiPo", "(LD7/RFQ3AA8;)V", "", "njNibPNp", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "Lnet/one97/storefront/listeners/IHomeTraceListener;", "vo5p9AUA", "Lnet/one97/storefront/listeners/IHomeTraceListener;", "getHomeListener", "()Lnet/one97/storefront/listeners/IHomeTraceListener;", "catQJwg", "(Lnet/one97/storefront/listeners/IHomeTraceListener;)V", "homeListener", "gmzPK", "LD7/RFQ3AA8;", "launchRenderTrace", "zYD7SXW6", "homeInitToHomeSettle", "xINpNt2d", "homeSettleToRender", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MY3jR extends net.one97.paytm.homepage.fragment.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public D7.RFQ3AA8 launchRenderTrace;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = "BaseTracingFragment";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public IHomeTraceListener homeListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public D7.RFQ3AA8 homeSettleToRender;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public D7.RFQ3AA8 homeInitToHomeSettle;

    public final void catQJwg(IHomeTraceListener iHomeTraceListener) {
        this.homeListener = iHomeTraceListener;
    }

    public final void ekiPo(D7.RFQ3AA8 trace) {
        if (p740yc.RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(getContext())) {
            if (trace != null) {
                trace.aXYSYCVY("subFlow", SFConstants.UI_TYPE_DARK);
            }
        } else if (trace != null) {
            trace.aXYSYCVY("subFlow", "normal");
        }
    }

    public final void fNlKEW8() {
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("launch_trace", "home_launch_flow", CollectionsKt.arrayListOf(D7.MY3jR.PULSE, D7.MY3jR.HAWKEYE), "/"));
        this.homeSettleToRender = rfq3aa8AXYSYCVY;
        ekiPo(rfq3aa8AXYSYCVY);
        D7.RFQ3AA8 rfq3aa8 = this.homeSettleToRender;
        if (rfq3aa8 != null) {
            rfq3aa8.uYRSwDm("homesettle_to_render", 1000L);
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void k1LND7E1() {
        D7.RFQ3AA8 rfq3aa8 = this.homeSettleToRender;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        this.homeSettleToRender = null;
    }

    public final void mEx3H() {
        D7.RFQ3AA8 rfq3aa8 = this.launchRenderTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        this.launchRenderTrace = null;
        D7.RFQ3AA8 rfq3aa9 = this.homeInitToHomeSettle;
        if (rfq3aa9 != null) {
            rfq3aa9.eszJ2B0a(true);
            fNlKEW8();
        }
        this.homeInitToHomeSettle = null;
        Lx1jI.MY3jR.osx7Pl0E(Lx1jI.ivfTYNl, "Render complete. :)", false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        IHomeTraceListener iHomeTraceListener;
        Lx1jI.MY3jR.osx7Pl0E(Lx1jI.ivfTYNl, "Starting home render", false, 2, null);
        FragmentActivity activity = getActivity();
        if (activity != null && (iHomeTraceListener = this.homeListener) != null) {
            iHomeTraceListener.stopMainActivityTrace(activity);
        }
        if (this.homeListener != null) {
            D7.RFQ3AA8.MY3jR mY3jR = D7.RFQ3AA8.rjljd6i;
            this.launchRenderTrace = mY3jR.aXYSYCVY(new GU39Hcg("home_launch_home_render_trace", "home_launch_home_render_flow", CollectionsKt.arrayListOf(D7.MY3jR.FIREBASE), "/"));
            D7.RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(new GU39Hcg("launch_trace", "home_launch_flow", CollectionsKt.arrayListOf(D7.MY3jR.PULSE, D7.MY3jR.HAWKEYE), "/"));
            this.homeInitToHomeSettle = rfq3aa8AXYSYCVY;
            ekiPo(rfq3aa8AXYSYCVY);
            D7.RFQ3AA8 rfq3aa8 = this.launchRenderTrace;
            if (rfq3aa8 != null) {
                rfq3aa8.uTIfLNK0("home_launch_home_render_trace");
            }
            D7.RFQ3AA8 rfq3aa9 = this.homeInitToHomeSettle;
            if (rfq3aa9 != null) {
                rfq3aa9.uYRSwDm("home_init_to_homesettle", 2000L);
            }
        }
        super.onCreate(savedInstanceState);
    }
}
