package p036b2;

import T1.LNd998w;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.exoplayer2.ANdw3bYe;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.PGzD6265;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements ANdw3bYe.AAnYcst {
    public static final MY3jR bBHqyf = new MY3jR(null);
    public final C0756AAnYcst ca3iT;
    public V1.MY3jR.LNd998w dNE3s;
    public List fdmP9GD;
    public ArrayList gmzPK;
    public List i2VlO;
    public final PGzD6265 njNibPNp;
    public final LNd998w pz7TsV;
    public final WeakReference vo5p9AUA;
    public String vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;
    public Map zigsCJW;

    /* JADX INFO: renamed from: b2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0756AAnYcst implements MHwrO.LNd998w {
        public C0756AAnYcst() {
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
            if (AAnYcst.this.zYD7SXW6) {
                return;
            }
            AAnYcst.this.eImdmIyv(z10);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlaybackStateChanged(int i10) {
            super.onPlaybackStateChanged(i10);
            if (i10 == 2) {
                AAnYcst.this.zYD7SXW6 = true;
                AAnYcst.this.z3luKc();
            } else {
                if (i10 != 3) {
                    return;
                }
                AAnYcst.this.nyeBEo();
                if (AAnYcst.this.zYD7SXW6) {
                    AAnYcst.this.jdF33N();
                }
                AAnYcst.this.zYD7SXW6 = false;
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onVolumeChanged(float f10) {
            super.onVolumeChanged(f10);
            AAnYcst.this.ceTXybVl(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public final void eszJ2B0a(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public MY3jR() {
        }
    }

    public AAnYcst(PGzD6265 player, WeakReference weakView) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(weakView, "weakView");
        this.njNibPNp = player;
        this.vo5p9AUA = weakView;
        this.gmzPK = new ArrayList();
        this.fdmP9GD = new ArrayList();
        this.pz7TsV = LNd998w.eLbhX59K.eszJ2B0a();
        this.i2VlO = CollectionsKt.emptyList();
        this.zigsCJW = new HashMap();
        this.ca3iT = new C0756AAnYcst();
    }

    public static final void c1pvtY(AAnYcst aAnYcst) {
        aAnYcst.egsKh();
    }

    public final void aNB31q(List signalEvents) {
        Intrinsics.checkNotNullParameter(signalEvents, "signalEvents");
        this.i2VlO = signalEvents;
    }

    public final p006a2.MY3jR bsO5Vo() {
        String str = this.vskcqLTQ;
        if (str != null) {
            this.pz7TsV.zPJpxWz(str);
        }
        return null;
    }

    public final void ceTXybVl(float f10) {
        bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Video volume changed to " + f10);
        bsO5Vo();
    }

    public final void d3penA() {
        f4bPf();
        myMyVU();
    }

    public final void eImdmIyv(boolean z10) {
        try {
            if (z10) {
                bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Player resumed");
                bsO5Vo();
            } else {
                bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Player paused");
                bsO5Vo();
            }
        } catch (Exception e10) {
            bBHqyf.aXYSYCVY("Ad_SDK:OMSDK - Exception in OM event: " + e10.getMessage());
        }
    }

    public final void egsKh() {
        float fAkPTh9t = this.njNibPNp.akPTh9t();
        long jAXYSYCVY = this.njNibPNp.aXYSYCVY();
        bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Video Started, Duration: " + jAXYSYCVY + "; Volume: " + fAkPTh9t + ".");
        bsO5Vo();
    }

    public final void f4bPf() {
        this.njNibPNp.dhljW(this.ca3iT);
    }

    public final void fIz14cTt() {
        LNd998w.AAnYcst aAnYcst;
        try {
            U1.AAnYcst.eszJ2B0a.eszJ2B0a();
        } catch (Exception e10) {
            bBHqyf.aXYSYCVY("Ad_SDK:OMSDK - setupAdSession failed - " + e10.getMessage());
        }
        V1.MY3jR.RFQ3AA8 rfq3aa8 = V1.MY3jR.RFQ3AA8.VIDEO_IMPRESSION;
        if (this.i2VlO.contains("omsdk_video")) {
            String strValueOf = String.valueOf(this.zigsCJW.get("screen_name"));
            Object obj = this.zigsCJW.get("view_id");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            aAnYcst = new LNd998w.AAnYcst(rfq3aa8, null, new LNd998w.RFQ3AA8(strValueOf, ((Integer) obj).intValue(), String.valueOf(this.zigsCJW.get("banner_id")), String.valueOf(this.zigsCJW.get("ads_selection_id")), String.valueOf(this.zigsCJW.get(SFConstants.VIEW_POSITION))));
        } else {
            aAnYcst = new LNd998w.AAnYcst(rfq3aa8, null, null);
        }
        String str = this.vskcqLTQ;
        if (str != null) {
            this.pz7TsV.q1ORKN(str, aAnYcst);
        }
        bsO5Vo();
        if (((View) this.vo5p9AUA.get()) == null) {
            return;
        }
        bsO5Vo();
        MY3jR mY3jR = bBHqyf;
        String str2 = this.vskcqLTQ;
        bsO5Vo();
        mY3jR.eszJ2B0a("Ad_SDK:OMSDK -[omid] createSession() -> omid.start() Video adId : " + str2 + " adSessionId: " + ((String) null));
        bsO5Vo();
        V1.MY3jR.LNd998w lNd998w = this.dNE3s;
        if (lNd998w != null) {
            bsO5Vo();
            lNd998w.eszJ2B0a(null, AdsSignalEventLogger.OM_SESSION_START);
        }
        Iterator it2 = this.fdmP9GD.iterator();
        while (it2.hasNext()) {
            if (((View) ((WeakReference) it2.next()).get()) != null) {
                bsO5Vo();
            }
        }
    }

    public final void jdF33N() {
        bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Video Buffering stop");
        bsO5Vo();
    }

    public final void myMyVU() {
        this.njNibPNp.gbFHS2(this).mTWLV(50L).yxejkub(145678).q1ORKN();
    }

    public final void nyeBEo() {
        if (this.xINpNt2d) {
            return;
        }
        bsO5Vo();
        this.xINpNt2d = true;
        V1.MY3jR.LNd998w lNd998w = this.dNE3s;
        if (lNd998w != null) {
            bsO5Vo();
            lNd998w.eszJ2B0a(null, "om_ad_load");
        }
    }

    @Override // com.google.android.exoplayer2.ANdw3bYe.AAnYcst
    public void q1ORKN(int i10, Object obj) {
        if (Intrinsics.areEqual(obj, (Object) 145678)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b2.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.c1pvtY(this.njNibPNp);
                }
            });
        }
    }

    public final void sVizei(ArrayList verificationResources) {
        Intrinsics.checkNotNullParameter(verificationResources, "verificationResources");
        String str = this.vskcqLTQ;
        if (str != null && str.length() != 0 && !this.pz7TsV.qLLw0g(String.valueOf(this.vskcqLTQ))) {
            this.gmzPK = verificationResources;
            fIz14cTt();
            d3penA();
            return;
        }
        bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - startSession() adId: " + this.vskcqLTQ + ", adId is null or session already started");
    }

    public final void sgXstV(String str, V1.MY3jR.LNd998w videoAdOMEventsCallback) {
        Intrinsics.checkNotNullParameter(videoAdOMEventsCallback, "videoAdOMEventsCallback");
        this.vskcqLTQ = str;
        this.dNE3s = videoAdOMEventsCallback;
    }

    public final void ydGaB1bU(Map commonMapDetails) {
        Intrinsics.checkNotNullParameter(commonMapDetails, "commonMapDetails");
        this.zigsCJW = commonMapDetails;
    }

    public final void z3luKc() {
        bBHqyf.eszJ2B0a("Ad_SDK:OMSDK - Video Buffering start");
        bsO5Vo();
    }
}
