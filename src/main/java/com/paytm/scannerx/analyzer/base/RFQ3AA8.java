package com.paytm.scannerx.analyzer.base;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.LNd998w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements LNd998w {
    public final LNd998w njNibPNp;
    public final AtomicBoolean vo5p9AUA;

    public RFQ3AA8(LNd998w imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        this.njNibPNp = imageProxy;
        this.vo5p9AUA = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.LNd998w, java.lang.AutoCloseable
    public void close() {
        if (this.vo5p9AUA.compareAndSet(false, true)) {
            this.njNibPNp.close();
        }
    }

    @Override // androidx.camera.core.LNd998w
    public int getFormat() {
        return this.njNibPNp.getFormat();
    }

    @Override // androidx.camera.core.LNd998w
    public int getHeight() {
        return this.njNibPNp.getHeight();
    }

    @Override // androidx.camera.core.LNd998w
    public int getWidth() {
        return this.njNibPNp.getWidth();
    }

    @Override // androidx.camera.core.LNd998w
    public void mO2eijT(Rect rect) {
        this.njNibPNp.mO2eijT(rect);
    }

    @Override // androidx.camera.core.LNd998w
    public Q5YIo nCkWf() {
        Q5YIo q5YIoNCkWf = this.njNibPNp.nCkWf();
        Intrinsics.checkNotNullExpressionValue(q5YIoNCkWf, "getImageInfo(...)");
        return q5YIoNCkWf;
    }

    @Override // androidx.camera.core.LNd998w
    public LNd998w.MY3jR[] pv6OM() {
        LNd998w.MY3jR[] mY3jRArrPv6OM = this.njNibPNp.pv6OM();
        Intrinsics.checkNotNullExpressionValue(mY3jRArrPv6OM, "getPlanes(...)");
        return mY3jRArrPv6OM;
    }

    @Override // androidx.camera.core.LNd998w
    public Rect rJZoEBN() {
        Rect rectRJZoEBN = this.njNibPNp.rJZoEBN();
        Intrinsics.checkNotNullExpressionValue(rectRJZoEBN, "getCropRect(...)");
        return rectRJZoEBN;
    }

    @Override // androidx.camera.core.LNd998w
    public Image sgXstV() {
        return this.njNibPNp.sgXstV();
    }
}
