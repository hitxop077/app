package net.one97.paytm.nativesdk.widget;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/OnDelayClickListener;", "Landroid/view/View$OnClickListener;", "delay", "", "<init>", "(J)V", "startTime", "onClick", "", "v", "Landroid/view/View;", "onDelayClick", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class OnDelayClickListener implements View.OnClickListener {
    public static final int $stable = 8;
    private long delay;
    private long startTime;

    public OnDelayClickListener() {
        this(0L, 1, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.startTime < this.delay) {
            return;
        }
        this.startTime = jCurrentTimeMillis;
        onDelayClick(v10);
    }

    public abstract void onDelayClick(View v10);

    public OnDelayClickListener(long j10) {
        this.delay = j10;
    }

    public /* synthetic */ OnDelayClickListener(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 600L : j10);
    }
}
